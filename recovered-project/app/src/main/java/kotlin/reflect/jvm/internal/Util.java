package kotlin.reflect.jvm.internal;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
class Util {
    public static Object getEnumConstantByName(Class<? extends Enum<?>> cls, String str) {
        return Enum.valueOf(cls, str);
    }
}
