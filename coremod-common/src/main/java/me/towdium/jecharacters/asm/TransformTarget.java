package me.towdium.jecharacters.asm;

import org.objectweb.asm.tree.MethodNode;

import java.util.regex.Pattern;

public class TransformTarget {

    private final String owner;
    private final String methodName;
    private final String methodDesc;
    private final Pattern methodPattern;

    public TransformTarget(String owner, String methodName, String methodDesc) {
        this.owner = owner;
        this.methodName = methodName;
        this.methodDesc = methodDesc;
        this.methodPattern = methodName.contains("*") ? compileWildcard(methodName) : null;
    }

    private static Pattern compileWildcard(String methodName) {
        String[] parts = methodName.split("\\*", -1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) sb.append(".*");
            sb.append(Pattern.quote(parts[i]));
        }
        return Pattern.compile(sb.toString());
    }

    public static TransformTarget of(String target) {
        target = target.replace(".", "/");
        String[] split = target.split(":", 2);
        String owner = split[0];
        String methodName = split[1].substring(0, split[1].indexOf("("));
        String methodDesc = split[1].substring(split[1].indexOf("("));
        return new TransformTarget(owner, methodName, methodDesc);
    }

    public String getOwner() {
        return owner;
    }

    public String getMethodName() {
        return methodName;
    }

    public String getMethodDesc() {
        return methodDesc;
    }

    public boolean matches(String owner, MethodNode methodNode) {
        if (!this.owner.equals(owner)) return false;
        if (methodPattern != null) {
            if (!methodPattern.matcher(methodNode.name).matches()) return false;
        } else {
            if (!methodNode.name.equals(methodName)) return false;
        }
        return methodNode.desc.equals(methodDesc);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        TransformTarget that = (TransformTarget) o;

        if (!owner.equals(that.owner)) return false;
        if (!methodName.equals(that.methodName)) return false;
        return methodDesc.equals(that.methodDesc);
    }

    @Override
    public int hashCode() {
        int result = owner.hashCode();
        result = 31 * result + methodName.hashCode();
        result = 31 * result + methodDesc.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "TransformTarget{"
                + "owner='"
                + owner
                + '\''
                + ", methodName='"
                + methodName
                + '\''
                + ", methodDesc='"
                + methodDesc
                + '\''
                + '}';
    }
}
