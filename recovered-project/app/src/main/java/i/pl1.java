package i;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class pl1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final char[] f11738;

    static {
        char[] cArr = new char[80];
        f11738 = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m8222(StringBuilder sb, int i2, String str, Object obj) {
        String m3761;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m8222(sb, i2, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m8222(sb, i2, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m8223(i2, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i3 = 1; i3 < str.length(); i3++) {
                char charAt = str.charAt(i3);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            wl wlVar = yl.f16823;
            m3761 = bd3.m3761(new wl(((String) obj).getBytes(w21.f15531)));
        } else {
            if (!(obj instanceof yl)) {
                if (obj instanceof fr0) {
                    sb.append(" {");
                    m8224((fr0) obj, sb, i2 + 2);
                } else if (!(obj instanceof Map.Entry)) {
                    sb.append(": ");
                    sb.append(obj);
                    return;
                } else {
                    sb.append(" {");
                    Map.Entry entry = (Map.Entry) obj;
                    int i4 = i2 + 2;
                    m8222(sb, i4, "key", entry.getKey());
                    m8222(sb, i4, "value", entry.getValue());
                }
                sb.append("\n");
                m8223(i2, sb);
                sb.append("}");
                return;
            }
            sb.append(": \"");
            m3761 = bd3.m3761((yl) obj);
        }
        sb.append(m3761);
        sb.append('\"');
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8223(int i2, StringBuilder sb) {
        while (i2 > 0) {
            int i3 = 80;
            if (i2 <= 80) {
                i3 = i2;
            }
            sb.append(f11738, 0, i3);
            i2 -= i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x017a, code lost:
    
        if (((java.lang.Integer) r7).intValue() == 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01d7, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018c, code lost:
    
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a2, code lost:
    
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L95;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m8224(fr0 fr0Var, StringBuilder sb, int i2) {
        int i3;
        boolean booleanValue;
        Object obj;
        boolean equals;
        Method method;
        String m5277;
        Object m5431;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = fr0Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i3 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i3);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                m5277 = f30.m5277(4, 0, substring);
                m5431 = fr0.m5431(method2, fr0Var, new Object[0]);
            } else if (!substring.endsWith("Map") || substring.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(substring.substring(0, substring.length() - 5))))) {
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has".concat(substring));
                    if (method4 != null) {
                        Object m54312 = fr0.m5431(method4, fr0Var, new Object[0]);
                        if (method5 == null) {
                            booleanValue = true;
                            if (m54312 instanceof Boolean) {
                                equals = !((Boolean) m54312).booleanValue();
                            } else if (!(m54312 instanceof Integer)) {
                                if (!(m54312 instanceof Float)) {
                                    if (!(m54312 instanceof Double)) {
                                        if (m54312 instanceof String) {
                                            obj = "";
                                        } else if (m54312 instanceof yl) {
                                            obj = yl.f16823;
                                        } else {
                                            equals = !(m54312 instanceof e0) ? false : false;
                                        }
                                        equals = m54312.equals(obj);
                                    }
                                }
                            }
                            if (equals) {
                                booleanValue = false;
                            }
                        } else {
                            booleanValue = ((Boolean) fr0.m5431(method5, fr0Var, new Object[0])).booleanValue();
                        }
                        if (booleanValue) {
                            m8222(sb, i2, substring, m54312);
                        }
                    }
                }
                i3 = 3;
            } else {
                m5277 = f30.m5277(3, 0, substring);
                m5431 = fr0.m5431(method, fr0Var, new Object[0]);
            }
            m8222(sb, i2, m5277, m5431);
            i3 = 3;
        }
        ax2 ax2Var = fr0Var.unknownFields;
        if (ax2Var != null) {
            for (int i5 = 0; i5 < ax2Var.f2897; i5++) {
                m8222(sb, i2, String.valueOf(ax2Var.f2896[i5] >>> 3), ax2Var.f2898[i5]);
            }
        }
    }
}
