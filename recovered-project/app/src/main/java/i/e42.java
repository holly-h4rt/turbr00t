package i;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class e42 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ji f4843;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [i.ji] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    static {
        ?? r0;
        try {
            r0 = new d42();
        } catch (ReflectiveOperationException unused) {
            r0 = new Object();
        }
        f4843 = r0;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static String m5071(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        String message = exc.getMessage();
        return "\nSee ".concat("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson"));
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m5072(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e) {
            StringBuilder m9758 = vs1.m9758("Failed making ", m5073(accessibleObject, false), " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.");
            m9758.append(m5071(e));
            throw new RuntimeException(m9758.toString(), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0078  */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m5073(AccessibleObject accessibleObject, boolean z) {
        StringBuilder sb;
        String m5074;
        String str;
        if (accessibleObject instanceof Field) {
            sb = new StringBuilder("field '");
            m5074 = m5076((Field) accessibleObject);
        } else {
            if (accessibleObject instanceof Method) {
                Method method = (Method) accessibleObject;
                StringBuilder sb2 = new StringBuilder(method.getName());
                m5075(method, sb2);
                str = "method '" + method.getDeclaringClass().getName() + "#" + sb2.toString() + "'";
                if (z && Character.isLowerCase(str.charAt(0))) {
                    return Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            }
            if (!(accessibleObject instanceof Constructor)) {
                sb = new StringBuilder("<unknown AccessibleObject> ");
                sb.append(accessibleObject.toString());
                str = sb.toString();
                return z ? str : str;
            }
            sb = new StringBuilder("constructor '");
            m5074 = m5074((Constructor) accessibleObject);
        }
        sb.append(m5074);
        sb.append("'");
        str = sb.toString();
        if (z) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m5074(Constructor constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        m5075(constructor, sb);
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m5075(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i2].getSimpleName());
        }
        sb.append(')');
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m5076(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }
}
