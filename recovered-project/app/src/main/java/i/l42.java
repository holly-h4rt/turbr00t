package i;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l42 implements lu2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final List f8799;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final nw f8800;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f8801;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final l51 f8802;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ph0 f8803;

    public l42(nw nwVar, int i2, ph0 ph0Var, l51 l51Var, List list) {
        this.f8800 = nwVar;
        this.f8801 = i2;
        this.f8803 = ph0Var;
        this.f8802 = l51Var;
        this.f8799 = list;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m6668(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + e42.m5076(field) + " and " + e42.m5076(field2) + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#duplicate-fields");
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m6669(Field field, boolean z) {
        boolean z2;
        xh0 xh0Var;
        ph0 ph0Var = this.f8803;
        ph0Var.getClass();
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || ((ph0Var.f11696 && ((xh0Var = (xh0) field.getAnnotation(xh0.class)) == null || (!z ? xh0Var.deserialize() : xh0Var.serialize()))) || ph0Var.m8213(field.getType(), z))) {
            z2 = true;
        } else {
            List list = z ? ph0Var.f11697 : ph0Var.f11698;
            z2 = false;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    mw.m7332();
                    return false;
                }
            }
        }
        return !z2;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, i.ku2] */
    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        Class rawType = yv2Var.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        ji jiVar = e42.f4843;
        if (!Modifier.isStatic(rawType.getModifiers()) && (rawType.isAnonymousClass() || rawType.isLocalClass())) {
            return new Object();
        }
        gi.m5598(this.f8799);
        return e42.f4843.mo3911(rawType) ? new k42(rawType, m6670(y92Var, yv2Var, rawType, true)) : new i42(this.f8800.m7578(yv2Var, true), m6670(y92Var, yv2Var, rawType, false));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x00a2. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010b  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j42 m6670(y92 y92Var, yv2 yv2Var, Class cls, boolean z) {
        Method method;
        boolean z2;
        md2 md2Var;
        List asList;
        String str;
        boolean z3;
        List list;
        String str2;
        j51 j51Var;
        y92 y92Var2;
        boolean z4;
        Field field;
        List<String> list2;
        ku2 ku2Var;
        boolean z5;
        Field field2;
        g42 g42Var;
        String name;
        String name2;
        if (cls.isInterface()) {
            return j42.f7558;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        yv2 yv2Var2 = yv2Var;
        Class cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            if (cls2 != cls && declaredFields.length > 0) {
                gi.m5598(this.f8799);
            }
            int length = declaredFields.length;
            ?? r14 = 0;
            int i2 = 0;
            while (i2 < length) {
                Field field3 = declaredFields[i2];
                boolean m6669 = m6669(field3, true);
                boolean m66692 = m6669(field3, r14);
                if (m6669 || m66692) {
                    if (z) {
                        if (Modifier.isStatic(field3.getModifiers())) {
                            m66692 = r14;
                        } else {
                            Method mo3909 = e42.f4843.mo3909(cls2, field3);
                            e42.m5072(mo3909);
                            if (mo3909.getAnnotation(md2.class) != null && field3.getAnnotation(md2.class) == null) {
                                throw new RuntimeException(f30.m5288("@SerializedName on ", e42.m5073(mo3909, r14), " is not supported"));
                            }
                            method = mo3909;
                            z2 = m66692;
                            if (method == null) {
                                e42.m5072(field3);
                            }
                            Type m6909 = lt2.m6909(yv2Var2.getType(), cls2, field3.getGenericType(), new HashMap());
                            md2Var = (md2) field3.getAnnotation(md2.class);
                            if (md2Var != null) {
                                char c = '_';
                                switch (this.f8801) {
                                    case 1:
                                        str = field3.getName();
                                        break;
                                    case 2:
                                        name = field3.getName();
                                        str = f30.m5279(name);
                                        break;
                                    case 3:
                                        name = f30.m5278(' ', field3.getName());
                                        str = f30.m5279(name);
                                        break;
                                    case 4:
                                        str = f30.m5278('_', field3.getName()).toUpperCase(Locale.ENGLISH);
                                        break;
                                    case 5:
                                        name2 = field3.getName();
                                        str = f30.m5278(c, name2).toLowerCase(Locale.ENGLISH);
                                        break;
                                    case 6:
                                        name2 = field3.getName();
                                        c = '-';
                                        str = f30.m5278(c, name2).toLowerCase(Locale.ENGLISH);
                                        break;
                                    default:
                                        name2 = field3.getName();
                                        c = '.';
                                        str = f30.m5278(c, name2).toLowerCase(Locale.ENGLISH);
                                        break;
                                }
                                asList = Collections.EMPTY_LIST;
                            } else {
                                String value = md2Var.value();
                                asList = Arrays.asList(md2Var.alternate());
                                str = value;
                            }
                            if (asList.isEmpty()) {
                                z3 = true;
                                ArrayList arrayList = new ArrayList(asList.size() + 1);
                                arrayList.add(str);
                                arrayList.addAll(asList);
                                list = arrayList;
                            } else {
                                z3 = true;
                                list = Collections.singletonList(str);
                            }
                            str2 = (String) list.get(r14);
                            yv2<?> yv2Var3 = yv2.get(m6909);
                            Class<? super Object> rawType = yv2Var3.getRawType();
                            boolean z6 = (rawType == null && rawType.isPrimitive()) ? z3 : r14;
                            int modifiers = field3.getModifiers();
                            boolean z7 = (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) ? r14 : z3;
                            j51Var = (j51) field3.getAnnotation(j51.class);
                            if (j51Var == null) {
                                field = field3;
                                z4 = z3;
                                list2 = list;
                                y92Var2 = y92Var;
                                ku2Var = this.f8802.m6679(this.f8800, y92Var2, yv2Var3, j51Var, false);
                            } else {
                                y92Var2 = y92Var;
                                z4 = z3;
                                field = field3;
                                list2 = list;
                                ku2Var = null;
                            }
                            if (ku2Var == null) {
                                z5 = z4;
                            } else {
                                ku2Var = y92Var2.m10088(yv2Var3);
                                z5 = r14;
                            }
                            g42 g42Var2 = new g42(str2, field, method, m6669 ? ku2Var : z5 ? ku2Var : new v41(y92Var2, ku2Var, yv2Var3.getType(), 2), ku2Var, z6, z7);
                            field2 = field;
                            if (z2) {
                                for (String str3 : list2) {
                                    g42 g42Var3 = (g42) linkedHashMap.put(str3, g42Var2);
                                    if (g42Var3 != null) {
                                        m6668(cls, str3, g42Var3.f5939, field2);
                                        throw null;
                                    }
                                }
                            }
                            if (m6669 && (g42Var = (g42) linkedHashMap2.put(str2, g42Var2)) != null) {
                                m6668(cls, str2, g42Var.f5939, field2);
                                throw null;
                            }
                        }
                    }
                    method = null;
                    z2 = m66692;
                    if (method == null) {
                    }
                    Type m69092 = lt2.m6909(yv2Var2.getType(), cls2, field3.getGenericType(), new HashMap());
                    md2Var = (md2) field3.getAnnotation(md2.class);
                    if (md2Var != null) {
                    }
                    if (asList.isEmpty()) {
                    }
                    str2 = (String) list.get(r14);
                    yv2<?> yv2Var32 = yv2.get(m69092);
                    Class<? super Object> rawType2 = yv2Var32.getRawType();
                    if (rawType2 == null) {
                    }
                    int modifiers2 = field3.getModifiers();
                    if (Modifier.isStatic(modifiers2)) {
                    }
                    j51Var = (j51) field3.getAnnotation(j51.class);
                    if (j51Var == null) {
                    }
                    if (ku2Var == null) {
                    }
                    if (m6669) {
                    }
                    g42 g42Var22 = new g42(str2, field, method, m6669 ? ku2Var : z5 ? ku2Var : new v41(y92Var2, ku2Var, yv2Var32.getType(), 2), ku2Var, z6, z7);
                    field2 = field;
                    if (z2) {
                    }
                    if (m6669) {
                        m6668(cls, str2, g42Var.f5939, field2);
                        throw null;
                    }
                    continue;
                }
                i2++;
                r14 = 0;
            }
            yv2Var2 = yv2.get(lt2.m6909(yv2Var2.getType(), cls2, cls2.getGenericSuperclass(), new HashMap()));
            cls2 = yv2Var2.getRawType();
        }
        return new j42(new ArrayList(linkedHashMap2.values()), linkedHashMap);
    }
}
