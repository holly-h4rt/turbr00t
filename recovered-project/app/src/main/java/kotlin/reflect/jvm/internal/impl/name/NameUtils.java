package kotlin.reflect.jvm.internal.impl.name;

import i.n42;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class NameUtils {
    public static final NameUtils INSTANCE = new NameUtils();
    private static final n42 SANITIZE_AS_JAVA_INVALID_CHARACTERS = new n42("[^\\p{L}\\p{Digit}]");
    private static final String CONTEXT_RECEIVER_PREFIX = "$context_receiver";

    private NameUtils() {
    }

    public static final Name contextReceiverName(int i2) {
        Name identifier = Name.identifier(CONTEXT_RECEIVER_PREFIX + '_' + i2);
        identifier.getClass();
        return identifier;
    }

    public static final String sanitizeAsJavaIdentifier(String str) {
        str.getClass();
        n42 n42Var = SANITIZE_AS_JAVA_INVALID_CHARACTERS;
        n42Var.getClass();
        String replaceAll = n42Var.f9992.matcher(str).replaceAll("_");
        replaceAll.getClass();
        return replaceAll;
    }
}
