package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hm {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f6725;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static boolean m5856(fm fmVar, int i2, ArrayList arrayList, int i3) {
        gm gmVar = (gm) fmVar.f5668.get(i2);
        w82 w82Var = (w82) arrayList.get(i3);
        if (m5857(gmVar, arrayList, i3, w82Var)) {
            int i4 = gmVar.f6240;
            if (i4 == 1) {
                if (i2 == 0) {
                    return true;
                }
                while (i3 > 0) {
                    i3--;
                    if (m5856(fmVar, i2 - 1, arrayList, i3)) {
                        return true;
                    }
                }
            } else {
                if (i4 == 2) {
                    return m5856(fmVar, i2 - 1, arrayList, i3 - 1);
                }
                int m5860 = m5860(arrayList, i3, w82Var);
                if (m5860 > 0) {
                    return m5858(fmVar, i2 - 1, arrayList, i3, (w82) w82Var.f16636.mo7634().get(m5860 - 1));
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static boolean m5857(gm gmVar, ArrayList arrayList, int i2, w82 w82Var) {
        ArrayList arrayList2;
        String str = gmVar.f6239;
        if (str == null || (!str.equalsIgnoreCase("G") ? gmVar.f6239.equals(w82Var.getClass().getSimpleName().toLowerCase(Locale.US)) : (w82Var instanceof z72))) {
            ArrayList arrayList3 = gmVar.f6241;
            if (arrayList3 != null) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    am amVar = (am) it.next();
                    String str2 = amVar.f2781;
                    String str3 = amVar.f2782;
                    if (!str2.equals("id")) {
                        if (!amVar.f2781.equals("class") || (arrayList2 = w82Var.f15608) == null || !arrayList2.contains(str3)) {
                            break;
                        }
                    } else if (!str3.equals(w82Var.f15609)) {
                        break;
                    }
                }
            }
            ArrayList arrayList4 = gmVar.f6238;
            if (arrayList4 != null) {
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    if (((String) it2.next()).equals("first-child") && m5860(arrayList, i2, w82Var) == 0) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m5858(fm fmVar, int i2, ArrayList arrayList, int i3, w82 w82Var) {
        gm gmVar = (gm) fmVar.f5668.get(i2);
        if (m5857(gmVar, arrayList, i3, w82Var)) {
            int i4 = gmVar.f6240;
            if (i4 == 1) {
                if (i2 == 0) {
                    return true;
                }
                while (i3 >= 0) {
                    if (m5856(fmVar, i2 - 1, arrayList, i3)) {
                        return true;
                    }
                    i3--;
                }
            } else {
                if (i4 == 2) {
                    return m5856(fmVar, i2 - 1, arrayList, i3);
                }
                int m5860 = m5860(arrayList, i3, w82Var);
                if (m5860 > 0) {
                    return m5858(fmVar, i2 - 1, arrayList, i3, (w82) w82Var.f16636.mo7634().get(m5860 - 1));
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static ArrayList m5859(bm bmVar) {
        ArrayList arrayList = new ArrayList();
        while (!bmVar.m5545()) {
            try {
                arrayList.add(cm.valueOf(bmVar.m5569(',')));
                if (!bmVar.O()) {
                    return arrayList;
                }
            } catch (IllegalArgumentException unused) {
                jk.m6314("Invalid @media type list");
                return null;
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m5860(ArrayList arrayList, int i2, w82 w82Var) {
        if (i2 >= 0) {
            Object obj = arrayList.get(i2);
            u82 u82Var = w82Var.f16636;
            if (obj == u82Var) {
                Iterator it = u82Var.mo7634().iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    if (((y82) it.next()) == w82Var) {
                        return i3;
                    }
                    i3++;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:223:0x01f3, code lost:
    
        i.jk.m6314("Invalid attribute selector in <style> element");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0367 A[EDGE_INSN: B:143:0x0367->B:120:0x0367 BREAK  A[LOOP:3: B:79:0x0290->B:121:?, LOOP_LABEL: LOOP:0: B:2:0x000a->B:31:0x0371], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0241 A[EDGE_INSN: B:267:0x0241->B:248:0x0241 BREAK  A[LOOP:8: B:175:0x012b->B:185:0x01ef], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0117  */
    /* JADX WARN: Type inference failed for: r2v2, types: [i.em] */
    /* JADX WARN: Type inference failed for: r3v30, types: [int] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [int] */
    /* JADX WARN: Type inference failed for: r4v15, types: [int] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [int] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object, i.dm] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13, types: [i.gm] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [i.gm] */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final em m5861(bm bmVar) {
        ArrayList<fm> arrayList;
        boolean z;
        int i2;
        ?? r7;
        String m5565;
        String str;
        String str2;
        String str3;
        int intValue;
        boolean z2 = false;
        em emVar = new em(0, (byte) 0);
        loop0: while (!bmVar.m5545()) {
            if (!bmVar.m5552("<!--") && !bmVar.m5552("-->")) {
                boolean z3 = true;
                String str4 = null;
                if (!bmVar.m5548('@')) {
                    boolean m5545 = bmVar.m5545();
                    String str5 = (String) bmVar.f6172;
                    if (m5545) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(1);
                        fm fmVar = new fm();
                        while (!bmVar.m5545() && !bmVar.m5545()) {
                            int i3 = bmVar.f6173;
                            ArrayList arrayList2 = fmVar.f5668;
                            int i4 = 2;
                            if (!(arrayList2 == null ? z3 : arrayList2.isEmpty())) {
                                if (bmVar.m5548('>')) {
                                    bmVar.m5568();
                                    i2 = 2;
                                    z = z3;
                                } else if (bmVar.m5548('+')) {
                                    bmVar.m5568();
                                    z = z3;
                                    i2 = 3;
                                }
                                if (bmVar.m5548('*')) {
                                    String m3798 = bmVar.m3798();
                                    if (m3798 != null) {
                                        gm gmVar = new gm(i2, m3798);
                                        fmVar.f5667++;
                                        r7 = gmVar;
                                    } else {
                                        r7 = str4;
                                    }
                                } else {
                                    r7 = new gm(i2, str4);
                                }
                                while (true) {
                                    if (!bmVar.m5545()) {
                                        break;
                                    }
                                    r7 = r7;
                                    if (bmVar.m5548('.')) {
                                        if (r7 == 0) {
                                            r7 = new gm(i2, str4);
                                        }
                                        String m37982 = bmVar.m3798();
                                        if (m37982 == null) {
                                            str = "Invalid \".class\" selector in <style> element";
                                            break loop0;
                                        }
                                        r7.m5680(i4, "class", m37982);
                                        fmVar.f5667 += 100;
                                        i4 = 2;
                                        str4 = null;
                                    } else {
                                        gm gmVar2 = r7;
                                        r7 = r7;
                                        if (bmVar.m5548('#')) {
                                            if (r7 == 0) {
                                                gmVar2 = new gm(i2, str4);
                                            }
                                            String m37983 = bmVar.m3798();
                                            if (m37983 == null) {
                                                str = "Invalid \"#id\" selector in <style> element";
                                                break loop0;
                                            }
                                            gmVar2.m5680(i4, "id", m37983);
                                            fmVar.f5667 += 10000;
                                            r7 = gmVar2;
                                        }
                                        if (r7 == 0) {
                                            break;
                                        }
                                        if (bmVar.m5548('[')) {
                                            bmVar.m5568();
                                            String m37984 = bmVar.m3798();
                                            if (m37984 == null) {
                                                break loop0;
                                            }
                                            bmVar.m5568();
                                            char c = bmVar.m5548('=') ? (char) 2 : bmVar.m5552("~=") ? (char) 3 : bmVar.m5552("|=") ? (char) 4 : (char) 0;
                                            if (c != 0) {
                                                bmVar.m5568();
                                                if (bmVar.m5545()) {
                                                    m5565 = str4;
                                                } else {
                                                    m5565 = bmVar.m5565();
                                                    if (m5565 == null) {
                                                        m5565 = bmVar.m3798();
                                                    }
                                                }
                                                if (m5565 == null) {
                                                    jk.m6314("Invalid attribute selector in <style> element");
                                                    break loop0;
                                                }
                                                bmVar.m5568();
                                                str4 = m5565;
                                            }
                                            ?? r3 = c;
                                            if (!bmVar.m5548(']')) {
                                                break loop0;
                                            }
                                            if (c == 0) {
                                                r3 = z;
                                            }
                                            r7.m5680(r3, m37984, str4);
                                            fmVar.f5667 += 100;
                                            i4 = 2;
                                            str4 = null;
                                        } else if (bmVar.m5548(':')) {
                                            int i5 = bmVar.f6173;
                                            if (bmVar.m3798() != null) {
                                                if (bmVar.m5548('(')) {
                                                    bmVar.m5568();
                                                    if (bmVar.m3798() != null) {
                                                        bmVar.m5568();
                                                        if (!bmVar.m5548(')')) {
                                                            bmVar.f6173 = i5 - 1;
                                                        }
                                                    }
                                                }
                                                String substring = str5.substring(i5, bmVar.f6173);
                                                ArrayList arrayList3 = r7.f6238;
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                    r7.f6238 = arrayList3;
                                                }
                                                arrayList3.add(substring);
                                                fmVar.f5667 += 100;
                                            }
                                        }
                                    }
                                }
                                if (r7 != 0) {
                                    bmVar.f6173 = i3;
                                    break;
                                }
                                ArrayList arrayList4 = fmVar.f5668;
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                    fmVar.f5668 = arrayList4;
                                }
                                arrayList4.add(r7);
                                if (bmVar.O()) {
                                    arrayList.add(fmVar);
                                    fmVar = new fm();
                                }
                                z3 = z;
                                str4 = null;
                            }
                            z = z3;
                            i2 = 0;
                            if (bmVar.m5548('*')) {
                            }
                            while (true) {
                                if (!bmVar.m5545()) {
                                }
                                i4 = 2;
                                str4 = null;
                            }
                            if (r7 != 0) {
                            }
                        }
                        z = z3;
                        ArrayList arrayList5 = fmVar.f5668;
                        if (!(arrayList5 == null ? z : arrayList5.isEmpty())) {
                            arrayList.add(fmVar);
                        }
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        return emVar;
                    }
                    if (bmVar.m5548('{')) {
                        bmVar.m5568();
                        q82 q82Var = new q82();
                        do {
                            String m37985 = bmVar.m3798();
                            bmVar.m5568();
                            if (!bmVar.m5548(':')) {
                                break loop0;
                            }
                            bmVar.m5568();
                            if (!bmVar.m5545()) {
                                int i6 = bmVar.f6173;
                                int charAt = str5.charAt(i6);
                                int i7 = i6;
                                while (charAt != -1 && charAt != 59 && charAt != 125 && charAt != 33 && charAt != 10 && charAt != 13) {
                                    if (!gg0.m5543(charAt)) {
                                        i7 = bmVar.f6173 + 1;
                                    }
                                    charAt = bmVar.m5557();
                                }
                                if (bmVar.f6173 > i6) {
                                    str3 = str5.substring(i6, i7);
                                    if (str3 != null) {
                                        break loop0;
                                    }
                                    bmVar.m5568();
                                    if (bmVar.m5548('!')) {
                                        bmVar.m5568();
                                        if (!bmVar.m5552("important")) {
                                            str2 = "Malformed rule set in <style> element: found unexpected '!'";
                                            break loop0;
                                        }
                                        bmVar.m5568();
                                    }
                                    bmVar.m5548(';');
                                    ha2.m5785(q82Var, m37985, str3);
                                    bmVar.m5568();
                                    if (bmVar.m5548('}')) {
                                        bmVar.m5568();
                                        for (fm fmVar2 : arrayList) {
                                            ?? obj = new Object();
                                            obj.f4524 = fmVar2;
                                            obj.f4523 = q82Var;
                                            if (emVar.f5091 == null) {
                                                emVar.f5091 = new ArrayList();
                                            }
                                            int i8 = 0;
                                            while (true) {
                                                int size = emVar.f5091.size();
                                                ArrayList arrayList6 = emVar.f5091;
                                                if (i8 >= size) {
                                                    arrayList6.add(obj);
                                                    break;
                                                }
                                                if (((dm) arrayList6.get(i8)).f4524.f5667 > obj.f4524.f5667) {
                                                    emVar.f5091.add(i8, obj);
                                                    break;
                                                }
                                                i8++;
                                            }
                                        }
                                    }
                                } else {
                                    bmVar.f6173 = i6;
                                }
                            }
                            str3 = null;
                            if (str3 != null) {
                            }
                        } while (!bmVar.m5545());
                        str2 = "Malformed rule set in <style> element";
                    } else {
                        str2 = "Malformed rule block in <style> element: missing '{'";
                    }
                    jk.m6314(str2);
                    return null;
                }
                String m37986 = bmVar.m3798();
                bmVar.m5568();
                if (m37986 != null) {
                    if (this.f6725 || !m37986.equals("media")) {
                        ?? r4 = z2;
                        while (!bmVar.m5545() && ((intValue = bmVar.m5571().intValue()) != 59 || r4 != 0)) {
                            if (intValue == 123) {
                                r4++;
                            } else if (intValue == 125 && r4 > 0 && r4 - 1 == 0) {
                                break;
                            }
                        }
                    } else {
                        ArrayList m5859 = m5859(bmVar);
                        if (bmVar.m5548('{')) {
                            bmVar.m5568();
                            Iterator it = m5859.iterator();
                            while (it.hasNext()) {
                                cm cmVar = (cm) it.next();
                                if (cmVar == cm.f3782 || cmVar == cm.f3783) {
                                    this.f6725 = true;
                                    emVar.m5170(m5861(bmVar));
                                    this.f6725 = z2;
                                    break;
                                }
                            }
                            m5861(bmVar);
                            if (!bmVar.m5548('}')) {
                                str = "Invalid @media rule: expected '}' at end of rule set";
                            }
                        } else {
                            str = "Invalid @media rule: missing rule set";
                        }
                    }
                    bmVar.m5568();
                } else {
                    str = "Invalid '@' rule in <style> element";
                }
                jk.m6314(str);
                return str4;
            }
            z2 = false;
        }
        return emVar;
    }
}
