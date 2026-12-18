package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class w {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static bu0 f15497;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Set f15501 = Collections.synchronizedSet(new HashSet());

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Set f15500 = Collections.synchronizedSet(new HashSet());

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Set f15502 = Collections.synchronizedSet(new HashSet());

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Set f15499 = Collections.synchronizedSet(new HashSet());

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final boolean f15498 = true;

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0151 A[LOOP:5: B:88:0x014f->B:89:0x0151, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0171  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m9765(vm2 vm2Var, String str, boolean z, boolean z2, Set set, Set set2, Set set3, boolean z3) {
        String str2;
        String str3;
        vm2[] vm2VarArr;
        vm2 vm2Var2;
        String str4;
        String str5;
        StringBuilder sb = new StringBuilder();
        if (vm2Var == null) {
            return "";
        }
        String str6 = vm2Var.f15372;
        ed1[] ed1VarArr = vm2Var.f15369;
        String str7 = vm2Var.f15373;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = ed1VarArr.length;
        int i2 = 0;
        while (true) {
            str2 = null;
            if (i2 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = (StackTraceElement) ed1VarArr[i2].f4996;
            String className = stackTraceElement.getClassName();
            if (className != null && className.trim().length() != 0) {
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str5 = null;
                        break;
                    }
                    str5 = (String) it.next();
                    if (className.startsWith(str5)) {
                        break;
                    }
                }
                if (str5 != null) {
                    arrayList.addAll(arrayList2);
                    arrayList.add(stackTraceElement);
                } else {
                    Iterator it2 = set3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        String str8 = (String) it2.next();
                        if (className.startsWith(str8)) {
                            str2 = str8;
                            break;
                        }
                    }
                    if (str2 == null) {
                        arrayList2.add(stackTraceElement);
                    }
                }
            }
            i2++;
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(arrayList2);
        }
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]);
        if (str6 != null) {
            str6.trim().getClass();
        }
        if (!z) {
            if (z2) {
                sb.append(System.lineSeparator());
                sb.append(str);
                str3 = "Suppressed: ";
            }
            sb.append(str7);
            if (str6 != null && str6.trim().length() != 0) {
                sb.append(": ");
                sb.append(str6);
            }
            int i3 = 0;
            String str9 = null;
            StackTraceElement stackTraceElement2 = null;
            for (StackTraceElement stackTraceElement3 : stackTraceElementArr) {
                String className2 = stackTraceElement3.getClassName();
                Iterator it3 = set2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        str4 = null;
                        break;
                    }
                    str4 = (String) it3.next();
                    if (className2.startsWith(str4)) {
                        break;
                    }
                }
                if (str4 == null) {
                    m9766(sb, str9, i3, stackTraceElement2, str);
                    sb.append(System.lineSeparator());
                    sb.append(str);
                    sb.append("\tat ");
                    if (f15497 == null) {
                        jk.m6316("Stack trace element serializer not initialized.");
                        return null;
                    }
                    sb.append(str);
                    f15497.getClass();
                    sb.append(bu0.m3834(stackTraceElement3));
                    i3 = 0;
                    str9 = null;
                } else if (str4.equals(str9)) {
                    i3++;
                } else {
                    m9766(sb, str9, i3, stackTraceElement2, str);
                    sb.append(System.lineSeparator());
                    sb.append(str);
                    sb.append("\tat ");
                    i3 = 1;
                    stackTraceElement2 = stackTraceElement3;
                    str9 = str4;
                }
            }
            m9766(sb, str9, i3, stackTraceElement2, str);
            vm2VarArr = vm2Var.f15370;
            if (vm2VarArr != null && (vm2VarArr.length) > 0 && z3) {
                for (vm2 vm2Var3 : vm2VarArr) {
                    sb.append(m9765(vm2Var3, str.concat("\t"), false, true, set, set2, set3, z3));
                }
            }
            vm2Var2 = vm2Var.f15371;
            if (vm2Var2 != null) {
                Iterator it4 = f15499.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    String str10 = (String) it4.next();
                    if (str7.startsWith(str10)) {
                        str2 = str10;
                        break;
                    }
                }
                if (str2 == null) {
                    sb.append(m9765(vm2Var2, str, true, false, set, set2, set3, z3));
                }
            }
            return sb.toString();
        }
        sb.append(System.lineSeparator());
        sb.append(str);
        str3 = "Caused by: ";
        sb.append(str3);
        sb.append(str7);
        if (str6 != null) {
            sb.append(": ");
            sb.append(str6);
        }
        int i32 = 0;
        String str92 = null;
        StackTraceElement stackTraceElement22 = null;
        while (r5 < r2) {
        }
        m9766(sb, str92, i32, stackTraceElement22, str);
        vm2VarArr = vm2Var.f15370;
        if (vm2VarArr != null) {
            while (r9 < r3) {
            }
        }
        vm2Var2 = vm2Var.f15371;
        if (vm2Var2 != null) {
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9766(StringBuilder sb, String str, int i2, StackTraceElement stackTraceElement, String str2) {
        if (i2 > 0) {
            if (f15497 == null) {
                jk.m6316("Stack trace element serializer not initialized.");
                return;
            }
            sb.append(str2);
            f15497.getClass();
            sb.append(i2 == 1 ? bu0.m3834(stackTraceElement) : String.format("%s%s ... %d more", "", str, Integer.valueOf(i2 - 1)));
        }
    }
}
