package i;

import acr.browser.lightning.utils.AdBlock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hm2 {

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final AdBlock.Delegate f6753;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public volatile boolean f6752 = false;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final CopyOnWriteArrayList f6755 = new CopyOnWriteArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f6754 = new CopyOnWriteArrayList();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final CopyOnWriteArrayList f6756 = new CopyOnWriteArrayList();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f6751 = new CopyOnWriteArrayList();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final CopyOnWriteArrayList f6749 = new CopyOnWriteArrayList();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f6750 = new CopyOnWriteArrayList();

    public hm2(AdBlock.Delegate delegate) {
        this.f6753 = delegate;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ai m5865(a52 a52Var, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        ArrayList m5867;
        ArrayList arrayList3;
        AdBlock.Delegate delegate;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6751;
        if (arrayList2 != null) {
            m5867 = new ArrayList();
            arrayList3 = new ArrayList();
            int i2 = u02.other.f14362;
            int i3 = u02.script.f14362;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                cp1 cp1Var = (cp1) it.next();
                int m4045 = cp1Var.m4045(a52Var, i2 | i3);
                if (m4045 != 0 && ((delegate = this.f6753) == null || !delegate.isBadFilter(cp1Var.m4042()))) {
                    if ((m4045 & i2) != 0) {
                        m5867.add(cp1Var);
                    }
                    if ((m4045 & i3) != 0) {
                        arrayList3.add(cp1Var);
                    }
                }
            }
            arrayList2.addAll(arrayList3);
        } else {
            m5867 = m5867(copyOnWriteArrayList, a52Var);
            arrayList3 = null;
        }
        arrayList.addAll(m5867);
        ai aiVar = new ai();
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.f6756;
        boolean z2 = false;
        if (z) {
            m5866(copyOnWriteArrayList2, a52Var, aiVar, false);
        } else {
            aiVar.f2739 = m5870(copyOnWriteArrayList2, a52Var);
        }
        if (aiVar.f2739 == null) {
            boolean z3 = aiVar.f2733 != null;
            cp1 m7223 = mg0.m7223(m5867);
            if (z && !z3) {
                aiVar.f2733 = mg0.m7223(arrayList3);
            }
            if (m7223 == null) {
                CopyOnWriteArrayList copyOnWriteArrayList3 = this.f6749;
                if (z && aiVar.f2733 == null) {
                    m5866(copyOnWriteArrayList3, a52Var, aiVar, false);
                    m7223 = aiVar.f2739;
                } else {
                    m7223 = m5870(copyOnWriteArrayList3, a52Var);
                }
            }
            if (m7223 != null) {
                aiVar.f2739 = m7223;
            }
            CopyOnWriteArrayList copyOnWriteArrayList4 = this.f6754;
            if (z && aiVar.f2739 == null && !z3) {
                m5866(copyOnWriteArrayList4, a52Var, aiVar, true);
            } else {
                aiVar.f2737 = m5870(copyOnWriteArrayList4, a52Var);
            }
        }
        if (aiVar.f2737 == null && aiVar.f2739 != null) {
            z2 = true;
        }
        aiVar.f2738 = z2;
        return aiVar;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m5866(CopyOnWriteArrayList copyOnWriteArrayList, a52 a52Var, ai aiVar, boolean z) {
        AdBlock.Delegate delegate;
        int i2 = u02.other.f14362;
        int i3 = u02.script.f14362;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            cp1 cp1Var = (cp1) it.next();
            int m4045 = cp1Var.m4045(a52Var, (z ? aiVar.f2734 : aiVar.f2733) != null ? i2 : i2 | i3);
            if (m4045 != 0 && ((delegate = this.f6753) == null || !delegate.isBadFilter(cp1Var.m4042()))) {
                if ((m4045 & i2) != 0) {
                    if (z) {
                        aiVar.f2737 = cp1Var;
                        return;
                    } else {
                        aiVar.f2739 = cp1Var;
                        return;
                    }
                }
                if (z) {
                    aiVar.f2734 = cp1Var;
                } else {
                    aiVar.f2733 = cp1Var;
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList m5867(CopyOnWriteArrayList copyOnWriteArrayList, a52 a52Var) {
        AdBlock.Delegate delegate;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            cp1 cp1Var = (cp1) it.next();
            if (cp1Var.m4047(a52Var) && ((delegate = this.f6753) == null || !delegate.isBadFilter(cp1Var.m4042()))) {
                arrayList.add(cp1Var);
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5868() {
        this.f6755.clear();
        this.f6754.clear();
        this.f6756.clear();
        this.f6751.clear();
        this.f6749.clear();
        this.f6750.clear();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5869(cp1 cp1Var) {
        int m7222 = mg0.m7222(cp1Var);
        (m7222 != 0 ? m7222 != 1 ? m7222 != 2 ? m7222 != 3 ? m7222 != 5 ? this.f6749 : this.f6750 : this.f6751 : this.f6756 : this.f6754 : this.f6755).add(cp1Var);
        if (e.m4993(cp1Var.f3823, 2048)) {
            this.f6752 = true;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final cp1 m5870(CopyOnWriteArrayList copyOnWriteArrayList, a52 a52Var) {
        AdBlock.Delegate delegate;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            cp1 cp1Var = (cp1) it.next();
            if (cp1Var.m4047(a52Var) && ((delegate = this.f6753) == null || !delegate.isBadFilter(cp1Var.m4042()))) {
                return cp1Var;
            }
        }
        return null;
    }
}
