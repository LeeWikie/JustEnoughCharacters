package me.towdium.jecharacters.asm;

import org.junit.jupiter.api.Test;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.MethodNode;

import static org.junit.jupiter.api.Assertions.*;

class TransformTargetTest {

    @Test
    void testExactMatch() {
        TransformTarget target = TransformTarget.of("com/example/Owner:methodName(I)V");
        MethodNode method = new MethodNode(Opcodes.ACC_PUBLIC, "methodName", "(I)V", null, null);
        assertTrue(target.matches("com/example/Owner", method));
    }

    @Test
    void testExactMismatch() {
        TransformTarget target = TransformTarget.of("com/example/Owner:methodName(I)V");
        MethodNode method = new MethodNode(Opcodes.ACC_PUBLIC, "otherMethod", "(I)V", null, null);
        assertFalse(target.matches("com/example/Owner", method));
    }

    @Test
    void testWildcardMatchLambda15() {
        TransformTarget target = TransformTarget.of(
                "com/example/Owner:lambda$updateSearch$*"
                        + "(Ljava/util/regex/Pattern;Lcom/tom/storagemod/inventory/StoredItemStack;)Z");
        MethodNode method = new MethodNode(Opcodes.ACC_PUBLIC, "lambda$updateSearch$15",
                "(Ljava/util/regex/Pattern;Lcom/tom/storagemod/inventory/StoredItemStack;)Z", null, null);
        assertTrue(target.matches("com/example/Owner", method));
    }

    @Test
    void testWildcardMatchLambda16() {
        TransformTarget target = TransformTarget.of(
                "com/example/Owner:lambda$updateSearch$*"
                        + "(Ljava/util/regex/Pattern;Lcom/tom/storagemod/inventory/StoredItemStack;)Z");
        MethodNode method = new MethodNode(Opcodes.ACC_PUBLIC, "lambda$updateSearch$16",
                "(Ljava/util/regex/Pattern;Lcom/tom/storagemod/inventory/StoredItemStack;)Z", null, null);
        assertTrue(target.matches("com/example/Owner", method));
    }

    @Test
    void testWildcardWrongPrefix() {
        TransformTarget target = TransformTarget.of(
                "com/example/Owner:lambda$updateSearch$*"
                        + "(Ljava/util/regex/Pattern;Lcom/tom/storagemod/inventory/StoredItemStack;)Z");
        MethodNode method = new MethodNode(Opcodes.ACC_PUBLIC, "lambda$other$15",
                "(Ljava/util/regex/Pattern;Lcom/tom/storagemod/inventory/StoredItemStack;)Z", null, null);
        assertFalse(target.matches("com/example/Owner", method));
    }

    @Test
    void testWildcardDescriptorMismatch() {
        TransformTarget target = TransformTarget.of(
                "com/example/Owner:lambda$updateSearch$*"
                        + "(Ljava/util/regex/Pattern;Lcom/tom/storagemod/inventory/StoredItemStack;)Z");
        MethodNode method = new MethodNode(Opcodes.ACC_PUBLIC, "lambda$updateSearch$15",
                "(Ljava/lang/String;)V", null, null);
        assertFalse(target.matches("com/example/Owner", method));
    }
}
