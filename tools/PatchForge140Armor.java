import java.nio.file.Files;
import java.nio.file.Path;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.InsnNode;

public final class PatchForge140Armor {
    private static final String ARMOR = "net/rev/darkermagic/item/WardenMageArmorItem";
    private static final String FACTORY = "net/rev/darkermagic/client/renderer/armor/WardenMageArmorFactory";
    private static final String RENDERER = "()Lsoftware/bernie/geckolib/renderer/GeoArmorRenderer;";

    public static void main(String[] args) throws Exception {
        if (args.length != 2) throw new IllegalArgumentException("Usage: PatchForge140Armor input.jar output.jar");
        Path input = Path.of(args[0]);
        Path output = Path.of(args[1]);
        if (input.toAbsolutePath().normalize().equals(output.toAbsolutePath().normalize())) {
            throw new IllegalArgumentException("Choose a separate output JAR");
        }
        try (var original = new JarFile(input.toFile())) {
            String version = original.getManifest().getMainAttributes().getValue("Implementation-Version");
            if (!"1.4.0-1.20.1".equals(version) || original.getJarEntry(FACTORY + ".class") != null) {
                throw new IllegalArgumentException("Expected the original Forge 1.20.1 release, version 1.4.0");
            }
            var item = new ClassNode();
            try (var bytes = original.getInputStream(original.getJarEntry(ARMOR + ".class"))) {
                new ClassReader(bytes).accept(item, 0);
            }
            MethodNode renderer = item.methods.stream()
                    .filter(method -> method.name.equals("supplyRenderer") && method.desc.equals(RENDERER))
                    .findFirst().orElseThrow();
            if (renderer.tryCatchBlocks.size() != 0 || renderer.maxLocals != 1
                    || java.util.Arrays.stream(renderer.instructions.toArray())
                            .anyMatch(node -> node instanceof org.objectweb.asm.tree.VarInsnNode)) {
                throw new IllegalArgumentException("Unexpected renderer method in the input JAR");
            }

            var factory = new ClassNode();
            factory.version = item.version;
            factory.access = Opcodes.ACC_PUBLIC | Opcodes.ACC_FINAL | Opcodes.ACC_SUPER;
            factory.name = FACTORY;
            factory.superName = "java/lang/Object";
            var create = new MethodNode(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, "create", RENDERER, renderer.signature, null);
            create.instructions = renderer.instructions;
            create.maxStack = renderer.maxStack;
            factory.methods.add(create);

            renderer.instructions = new org.objectweb.asm.tree.InsnList();
            renderer.instructions.add(new MethodInsnNode(Opcodes.INVOKESTATIC, FACTORY, "create", RENDERER, false));
            renderer.instructions.add(new InsnNode(Opcodes.ARETURN));
            renderer.localVariables = null;
            renderer.maxStack = 1;

            try (var patched = new JarOutputStream(Files.newOutputStream(output, java.nio.file.StandardOpenOption.CREATE_NEW))) {
                var entries = original.entries();
                while (entries.hasMoreElements()) {
                    var entry = entries.nextElement();
                    if (entry.getName().equals(ARMOR + ".class")) {
                        write(patched, entry.getName(), encode(item));
                    } else {
                        try (var bytes = original.getInputStream(entry)) {
                            write(patched, entry.getName(), bytes.readAllBytes());
                        }
                    }
                }
                write(patched, FACTORY + ".class", encode(factory));
            }
        }
    }

    private static byte[] encode(ClassNode node) {
        var writer = new ClassWriter(0);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static void write(JarOutputStream archive, String name, byte[] bytes) throws Exception {
        archive.putNextEntry(new JarEntry(name));
        archive.write(bytes);
        archive.closeEntry();
    }
}
