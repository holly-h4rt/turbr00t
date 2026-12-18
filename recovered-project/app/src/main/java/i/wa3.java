package i;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wa3 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int f15681;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f15682;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public ArrayList f15683;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f15684;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ArrayList f15685;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f15686;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i2 = this.f15686;
        sb.append(i2 == 0 ? "Horizontal" : i2 == 1 ? "Vertical" : i2 == 2 ? "Both" : "Unknown");
        sb.append(" [");
        String m9731 = vs1.m9731(sb, this.f15684, "] <");
        Iterator it = this.f15685.iterator();
        while (it.hasNext()) {
            dw dwVar = (dw) it.next();
            StringBuilder m5294 = f30.m5294(m9731, " ");
            m5294.append(dwVar.f4699);
            m9731 = m5294.toString();
        }
        return m9731.concat(" >");
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m9787(r91 r91Var, int i2) {
        int m8774;
        dv dvVar;
        ArrayList arrayList = this.f15685;
        if (arrayList.size() == 0) {
            return 0;
        }
        ew ewVar = (ew) ((dw) arrayList.get(0)).f4672;
        r91Var.m8793();
        ewVar.mo4954(r91Var, false);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((dw) arrayList.get(i3)).mo4954(r91Var, false);
        }
        if (i2 == 0 && ewVar.f5235 > 0) {
            gi.m5583(ewVar, r91Var, arrayList, 0);
        }
        if (i2 == 1 && ewVar.f5234 > 0) {
            gi.m5583(ewVar, r91Var, arrayList, 1);
        }
        try {
            r91Var.m8781();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f15683 = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            dw dwVar = (dw) arrayList.get(i4);
            fc2 fc2Var = new fc2(18);
            new WeakReference(dwVar);
            r91.m8774(dwVar.f4651);
            r91.m8774(dwVar.f4652);
            r91.m8774(dwVar.f4650);
            r91.m8774(dwVar.f4685);
            r91.m8774(dwVar.f4684);
            this.f15683.add(fc2Var);
        }
        if (i2 == 0) {
            m8774 = r91.m8774(ewVar.f4651);
            dvVar = ewVar.f4650;
        } else {
            m8774 = r91.m8774(ewVar.f4652);
            dvVar = ewVar.f4685;
        }
        int m87742 = r91.m8774(dvVar);
        r91Var.m8793();
        return m87742 - m8774;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9788(ArrayList arrayList) {
        int size = this.f15685.size();
        if (this.f15682 != -1 && size > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                wa3 wa3Var = (wa3) arrayList.get(i2);
                if (this.f15682 == wa3Var.f15684) {
                    m9789(this.f15686, wa3Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9789(int i2, wa3 wa3Var) {
        int i3 = wa3Var.f15684;
        Iterator it = this.f15685.iterator();
        while (it.hasNext()) {
            dw dwVar = (dw) it.next();
            ArrayList arrayList = wa3Var.f15685;
            if (!arrayList.contains(dwVar)) {
                arrayList.add(dwVar);
            }
            if (i2 == 0) {
                dwVar.f4687 = i3;
            } else {
                dwVar.f4688 = i3;
            }
        }
        this.f15682 = i3;
    }
}
