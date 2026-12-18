package i;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import i.ab2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ng0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f10238 = qb1.m8389("EnqueueRunnable");

    /* JADX WARN: Removed duplicated region for block: B:61:0x01da  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m7542(pc3 pc3Var) {
        boolean z;
        boolean z2;
        boolean z3;
        String[] strArr;
        boolean z4;
        WorkDatabase workDatabase;
        String[] strArr2;
        boolean z5;
        boolean z6;
        pc3 pc3Var2 = pc3Var;
        HashSet m8170 = pc3.m8170(pc3Var2);
        zc3 zc3Var = pc3Var2.f11646;
        zc3Var.getClass();
        List list = pc3Var2.f11642;
        list.getClass();
        String[] strArr3 = (String[]) m8170.toArray(new String[0]);
        String str = pc3Var2.f11645;
        uh0 uh0Var = pc3Var2.f11647;
        uh0Var.getClass();
        gu guVar = zc3Var.f17251;
        guVar.getClass();
        zc3Var.f17246.getClass();
        guVar.f6312.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase2 = zc3Var.f17253;
        workDatabase2.getClass();
        int length = strArr3.length;
        boolean z7 = length == 0;
        boolean z8 = !z7;
        yc3 yc3Var = yc3.f16705;
        yc3 yc3Var2 = yc3.f16700;
        yc3 yc3Var3 = yc3.f16704;
        if (!z7) {
            int i2 = 0;
            z = false;
            z2 = false;
            z3 = true;
            while (true) {
                strArr = strArr3;
                if (i2 >= length) {
                    break;
                }
                String str2 = strArr[i2];
                List list2 = list;
                jd3 m7538 = workDatabase2.mo2603().m7538(str2);
                if (m7538 == null) {
                    qb1.m8390().m8394(f10238, ab2.AnonymousClass0.m("Prerequisite ", str2, " doesn't exist; not enqueuing"));
                    break;
                }
                yc3 yc3Var4 = m7538.f7715;
                z3 &= yc3Var4 == yc3Var;
                if (yc3Var4 == yc3Var3) {
                    z2 = true;
                } else if (yc3Var4 == yc3Var2) {
                    z = true;
                }
                i2++;
                strArr3 = strArr;
                list = list2;
            }
            z6 = false;
            pc3Var2.f11643 = true;
            return z6;
        }
        z = false;
        z2 = false;
        z3 = true;
        strArr = strArr3;
        List<hd3> list3 = list;
        boolean isEmpty = TextUtils.isEmpty(str);
        yc3 yc3Var5 = yc3.f16702;
        if (!isEmpty && z7) {
            nd3 mo2603 = workDatabase2.mo2603();
            str.getClass();
            List m7532 = mo2603.m7532(str);
            if (!m7532.isEmpty()) {
                uh0 uh0Var2 = uh0.f14696;
                uh0 uh0Var3 = uh0.f14695;
                if (uh0Var != uh0Var2 && uh0Var != uh0Var3) {
                    if (uh0Var == uh0.f14694) {
                        Iterator it = m7532.iterator();
                        while (it.hasNext()) {
                            yc3 yc3Var6 = ((id3) it.next()).f7225;
                            if (yc3Var6 != yc3Var5 && yc3Var6 != yc3.f16703) {
                            }
                            z6 = false;
                        }
                    }
                    workDatabase2.m3364(new o7(workDatabase2, str, zc3Var, 17));
                    nd3 mo26032 = workDatabase2.mo2603();
                    Iterator it2 = m7532.iterator();
                    while (it2.hasNext()) {
                        mo26032.m7537(((id3) it2.next()).f7226);
                    }
                    z4 = isEmpty;
                    workDatabase = workDatabase2;
                    strArr2 = strArr;
                    z5 = true;
                    while (r6.hasNext()) {
                    }
                    z6 = z5;
                    pc3Var2 = pc3Var;
                    pc3Var2.f11643 = true;
                    return z6;
                }
                b30 mo2601 = workDatabase2.mo2601();
                ArrayList arrayList = new ArrayList();
                Iterator it3 = m7532.iterator();
                while (it3.hasNext()) {
                    boolean z9 = isEmpty;
                    id3 id3Var = (id3) it3.next();
                    WorkDatabase workDatabase3 = workDatabase2;
                    String str3 = id3Var.f7226;
                    mo2601.getClass();
                    str3.getClass();
                    Iterator it4 = it3;
                    b30 b30Var = mo2601;
                    if (!((Boolean) lt2.m6906(mo2601.f2973, true, false, new y20(str3, 1))).booleanValue()) {
                        yc3 yc3Var7 = id3Var.f7225;
                        z3 &= yc3Var7 == yc3Var;
                        if (yc3Var7 == yc3Var3) {
                            z2 = true;
                        } else if (yc3Var7 == yc3Var2) {
                            z = true;
                        }
                        arrayList.add(id3Var.f7226);
                    }
                    it3 = it4;
                    isEmpty = z9;
                    workDatabase2 = workDatabase3;
                    mo2601 = b30Var;
                }
                z4 = isEmpty;
                workDatabase = workDatabase2;
                if (uh0Var == uh0Var3 && (z || z2)) {
                    nd3 mo26033 = workDatabase.mo2603();
                    List m75322 = mo26033.m7532(str);
                    ArrayList arrayList2 = new ArrayList(nr.m7566(m75322, 10));
                    Iterator it5 = m75322.iterator();
                    while (it5.hasNext()) {
                        arrayList2.add(((id3) it5.next()).f7226);
                    }
                    Iterator it6 = m75322.iterator();
                    while (it6.hasNext()) {
                        mo26033.m7537(((id3) it6.next()).f7226);
                    }
                    arrayList = new ArrayList();
                    z = false;
                    z2 = false;
                }
                strArr2 = (String[]) arrayList.toArray(new String[0]);
                z8 = strArr2.length > 0;
                z5 = false;
                for (hd3 hd3Var : list3) {
                    jd3 jd3Var = hd3Var.f6592;
                    UUID uuid = hd3Var.f6593;
                    if (!z8 || z3) {
                        jd3Var.f7703 = currentTimeMillis;
                    } else if (z2) {
                        jd3Var.f7715 = yc3Var3;
                    } else if (z) {
                        jd3Var.f7715 = yc3Var2;
                    } else {
                        jd3Var.f7715 = yc3.f16699;
                    }
                    if (jd3Var.f7715 == yc3Var5) {
                        z5 = true;
                    }
                    nd3 mo26034 = workDatabase.mo2603();
                    List list4 = zc3Var.f17244;
                    list4.getClass();
                    jd3 m5050 = e10.m5050(list4, jd3Var);
                    mo26034.getClass();
                    boolean z10 = z5;
                    zc3 zc3Var2 = zc3Var;
                    lt2.m6906(mo26034.f10214, false, true, new z20(9, mo26034, m5050));
                    if (z8) {
                        int length2 = strArr2.length;
                        int i3 = 0;
                        while (i3 < length2) {
                            String str4 = strArr2[i3];
                            String uuid2 = uuid.toString();
                            uuid2.getClass();
                            w20 w20Var = new w20(uuid2, str4);
                            b30 mo26012 = workDatabase.mo2601();
                            mo26012.getClass();
                            lt2.m6906(mo26012.f2973, false, true, new z20(0, mo26012, w20Var));
                            i3++;
                            length2 = length2;
                            strArr2 = strArr2;
                        }
                    }
                    String[] strArr4 = strArr2;
                    pd3 mo2604 = workDatabase.mo2604();
                    String uuid3 = uuid.toString();
                    uuid3.getClass();
                    mo2604.m8178(uuid3, hd3Var.f6594);
                    if (!z4) {
                        dd3 mo2607 = workDatabase.mo2607();
                        str.getClass();
                        String uuid4 = uuid.toString();
                        uuid4.getClass();
                        cd3 cd3Var = new cd3(str, uuid4);
                        mo2607.getClass();
                        lt2.m6906(mo2607.f4371, false, true, new z20(6, mo2607, cd3Var));
                    }
                    z5 = z10;
                    zc3Var = zc3Var2;
                    strArr2 = strArr4;
                }
                z6 = z5;
                pc3Var2 = pc3Var;
                pc3Var2.f11643 = true;
                return z6;
            }
        }
        z4 = isEmpty;
        workDatabase = workDatabase2;
        strArr2 = strArr;
        z5 = false;
        while (r6.hasNext()) {
        }
        z6 = z5;
        pc3Var2 = pc3Var;
        pc3Var2.f11643 = true;
        return z6;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final void m7543(pc3 pc3Var) {
        zc3 zc3Var = pc3Var.f11646;
        HashSet hashSet = new HashSet();
        hashSet.addAll(pc3Var.f11640);
        HashSet m8170 = pc3.m8170(pc3Var);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (m8170.contains((String) it.next())) {
                l50.m6676(pc3Var, "WorkContinuation has cycles (", ")");
                return;
            }
        }
        hashSet.removeAll(pc3Var.f11640);
        zc3Var.getClass();
        gu guVar = zc3Var.f17251;
        WorkDatabase workDatabase = zc3Var.f17253;
        workDatabase.getClass();
        workDatabase.m3368();
        try {
            guVar.getClass();
            e10.m5027(workDatabase, guVar, pc3Var);
            boolean m7542 = m7542(pc3Var);
            workDatabase.m3363();
            if (m7542) {
                wb2.m9790(guVar, workDatabase, zc3Var.f17244);
            }
        } finally {
            workDatabase.m3362();
        }
    }
}
