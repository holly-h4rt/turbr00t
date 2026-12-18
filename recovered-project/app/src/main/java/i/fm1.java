package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fm1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f5672;

    public fm1(e72 e72Var, e72 e72Var2) {
        Throwable th;
        ut1 ut1Var;
        ut1 ut1Var2;
        e72Var.getClass();
        e72Var2.getClass();
        bj1 m10021 = y21.m10021(new f6(e72Var.f4902, e72Var.f4904), e72Var);
        bj1 m100212 = y21.m10021(new f6(e72Var2.f4902, e72Var2.f4904), e72Var2);
        List list = m10021.f3301;
        List list2 = m100212.f3301;
        list.getClass();
        list2.getClass();
        da1 m8490 = qe3.m8490();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((vy1) list.get(i2)).f15487 instanceof wi0) {
                m8490.add(list.get(i2));
            }
        }
        da1 m8497 = qe3.m8497(m8490);
        da1 m84902 = qe3.m8490();
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (((vy1) list2.get(i3)).f15487 instanceof wi0) {
                m84902.add(list2.get(i3));
            }
        }
        da1 m84972 = qe3.m8497(m84902);
        ut1 ut1Var3 = m8497.mo3951() > m84972.mo3951() ? new ut1(ji.m6276(m84972, m8497), m84972) : new ut1(m8497, ji.m6276(m8497, m84972));
        List list3 = (List) ut1Var3.f14851;
        List list4 = (List) ut1Var3.f14852;
        da1 m84903 = qe3.m8490();
        int size3 = list3.size();
        for (int i4 = 0; i4 < size3 && i4 != list4.size(); i4++) {
            m84903.add(new ut1(Float.valueOf(((vy1) list3.get(i4)).f15488), Float.valueOf(((vy1) list4.get(i4)).f15488)));
        }
        ut1[] ut1VarArr = (ut1[]) qe3.m8497(m84903).toArray(new ut1[0]);
        n80 n80Var = new n80((ut1[]) Arrays.copyOf(ut1VarArr, ut1VarArr.length));
        qn1 qn1Var = n80Var.f10097;
        qn1 qn1Var2 = n80Var.f10096;
        float m8587 = qk0.m8587(qn1Var, qn1Var2, 0.0f);
        ArrayList arrayList = m100212.f3300;
        if (0.0f > m8587 || m8587 > 1.0f) {
            jk.m6316("Cutting point is expected to be between 0 and 1");
            throw null;
        }
        if (m8587 < 1.0E-4f) {
            th = null;
        } else {
            Iterator it = arrayList.iterator();
            int i5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i5 = -1;
                    break;
                }
                aj1 aj1Var = (aj1) it.next();
                float f = aj1Var.f2755;
                if (m8587 <= aj1Var.f2752 && f <= m8587) {
                    break;
                } else {
                    i5++;
                }
            }
            ut1 m3511 = ((aj1) arrayList.get(i5)).m3511(m8587);
            aj1 aj1Var2 = (aj1) m3511.f14851;
            ArrayList m7315 = mr.m7315(((aj1) m3511.f14852).f2754);
            int size4 = arrayList.size();
            for (int i6 = 1; i6 < size4; i6++) {
                m7315.add(((aj1) arrayList.get((i6 + i5) % arrayList.size())).f2754);
            }
            th = null;
            m7315.add(aj1Var2.f2754);
            qn1 qn1Var3 = new qn1(arrayList.size() + 2);
            int size5 = arrayList.size() + 2;
            int i7 = 0;
            while (i7 < size5) {
                qn1Var3.m8686(i7 == 0 ? 0.0f : i7 == arrayList.size() + 1 ? 1.0f : f43.m5303(((aj1) arrayList.get(((i5 + i7) - 1) % arrayList.size())).f2752 - m8587, 1.0f));
                i7++;
            }
            da1 m84904 = qe3.m8490();
            int size6 = list2.size();
            for (int i8 = 0; i8 < size6; i8++) {
                m84904.add(new vy1(f43.m5303(((vy1) list2.get(i8)).f15488 - m8587, 1.0f), ((vy1) list2.get(i8)).f15487));
            }
            m100212 = new bj1(m100212.f3299, qe3.m8497(m84904), m7315, qn1Var3);
        }
        ArrayList arrayList2 = new ArrayList();
        aj1 aj1Var3 = (aj1) lr.m6816(0, m10021);
        aj1 aj1Var4 = (aj1) lr.m6816(0, m100212);
        int i9 = 1;
        int i10 = 1;
        while (true) {
            if (aj1Var3 != null) {
                if (aj1Var4 == null) {
                    break;
                }
                float f2 = i10 == m10021.f3300.size() ? 1.0f : aj1Var3.f2752;
                float m85872 = i9 == m100212.f3300.size() ? 1.0f : qk0.m8587(qn1Var2, qn1Var, f43.m5303(aj1Var4.f2752 + m8587, 1.0f));
                float min = Math.min(f2, m85872);
                float f3 = 1.0E-6f + min;
                if (f2 > f3) {
                    ut1Var = aj1Var3.m3511(min);
                } else {
                    ut1 ut1Var4 = new ut1(aj1Var3, lr.m6816(i10, m10021));
                    i10++;
                    ut1Var = ut1Var4;
                }
                aj1 aj1Var5 = (aj1) ut1Var.f14851;
                aj1Var3 = (aj1) ut1Var.f14852;
                if (m85872 > f3) {
                    ut1Var2 = aj1Var4.m3511(f43.m5303(qk0.m8587(qn1Var, qn1Var2, min) - m8587, 1.0f));
                } else {
                    ut1 ut1Var5 = new ut1(aj1Var4, lr.m6816(i9, m100212));
                    i9++;
                    ut1Var2 = ut1Var5;
                }
                aj1 aj1Var6 = (aj1) ut1Var2.f14851;
                aj1Var4 = (aj1) ut1Var2.f14852;
                arrayList2.add(new ut1(aj1Var5.f2754, aj1Var6.f2754));
            } else if (aj1Var4 == null) {
                this.f5672 = arrayList2;
                return;
            }
        }
        jk.m6316("Expected both Polygon's Cubic to be fully matched");
        throw th;
    }
}
