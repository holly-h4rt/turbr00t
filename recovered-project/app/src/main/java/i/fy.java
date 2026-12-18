package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fy {

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final ir0 f5802 = new ir0("", Collections.EMPTY_LIST);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final m62 f5803;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final m62 f5804;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final m62 f5805;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public volatile ir0 f5806;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final m62 f5807;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public volatile List f5808;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final m62 f5809;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f5810;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final m62 f5811;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r1 != false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fy(ArrayList arrayList, m62 m62Var, m62 m62Var2, m62 m62Var3, m62 m62Var4, m62 m62Var5, m62 m62Var6, ArrayList arrayList2) {
        this.f5810 = arrayList;
        this.f5809 = m62Var;
        this.f5811 = m62Var2;
        this.f5805 = m62Var3;
        this.f5803 = m62Var4;
        this.f5804 = m62Var5;
        this.f5807 = m62Var6;
        ArrayList arrayList3 = arrayList2;
        if (arrayList2 == null) {
            ArrayList<cy> arrayList4 = m62Var6.f9449;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                for (cy cyVar : arrayList4) {
                    if (cyVar.m4142()) {
                        arrayList5.add(cyVar);
                    }
                }
                boolean isEmpty = arrayList5.isEmpty();
                arrayList3 = arrayList5;
            }
            arrayList3 = Collections.EMPTY_LIST;
        }
        this.f5808 = arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    public fy(ArrayList arrayList, xw0 xw0Var) {
        m62 m62Var;
        if (arrayList.size() == 0) {
            this.f5810 = new ArrayList();
            this.f5809 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            this.f5811 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            this.f5805 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            this.f5803 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            this.f5804 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            m62Var = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
        } else {
            this.f5810 = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                cy cyVar = (cy) it.next();
                if (xw0Var.isCancelled()) {
                    break;
                }
                if (cyVar.m4141()) {
                    if (cyVar.m4142()) {
                        arrayList3.add(cyVar);
                    } else {
                        arrayList2.add(cyVar);
                    }
                } else if (e.m4993(cyVar.f3924, 64)) {
                    arrayList4.add(cyVar);
                } else {
                    l80 l80Var = cyVar.f3925;
                    if (l80Var != null ? true ^ l80Var.m6718() : true) {
                        this.f5810.add(cyVar);
                    } else {
                        arrayList8.add(cyVar);
                    }
                }
            }
            if (!xw0Var.isCancelled()) {
                this.f5809 = new m62(arrayList5, new ArrayList(0), xw0Var);
                this.f5811 = new m62(arrayList8, new ArrayList(0), xw0Var);
                this.f5805 = new m62(arrayList7, new ArrayList(0), xw0Var);
                this.f5803 = new m62(arrayList4, new ArrayList(0), xw0Var);
                this.f5804 = new m62(arrayList6, new ArrayList(0), xw0Var);
                this.f5807 = new m62(arrayList2, new ArrayList(0), xw0Var);
                this.f5808 = arrayList3.isEmpty() ? Collections.EMPTY_LIST : arrayList3;
                return;
            }
            this.f5810.clear();
            this.f5809 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            this.f5811 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            this.f5805 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            this.f5803 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            this.f5804 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
            m62Var = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
        }
        this.f5807 = m62Var;
        this.f5808 = Collections.EMPTY_LIST;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static fy m5457(gb gbVar, final boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        i62 i62Var = new i62() { // from class: i.ey
            @Override // i.i62
            /* renamed from: ۦۖ۠ */
            public final b01 mo3538(gb gbVar2) {
                return cy.m4130(gbVar2, z);
            }
        };
        int m5514 = gbVar.m5514();
        if ((m5514 & 1) == 1) {
            int m5510 = gbVar.m5510();
            arrayList = new ArrayList(m5510);
            for (int i2 = 0; i2 < m5510; i2++) {
                arrayList.add(cy.m4130(gbVar, z));
            }
        } else {
            arrayList = new ArrayList(0);
        }
        ArrayList arrayList3 = arrayList;
        mw mwVar = new mw(3);
        m62 m7175 = (m5514 & 2) == 2 ? m62.m7175(gbVar, i62Var) : new m62(new ArrayList(0), new ArrayList(0), mwVar);
        m62 m71752 = (m5514 & 4) == 4 ? m62.m7175(gbVar, i62Var) : new m62(new ArrayList(0), new ArrayList(0), mwVar);
        m62 m71753 = (m5514 & 8) == 8 ? m62.m7175(gbVar, i62Var) : new m62(new ArrayList(0), new ArrayList(0), mwVar);
        m62 m71754 = (m5514 & 16) == 16 ? m62.m7175(gbVar, i62Var) : new m62(new ArrayList(0), new ArrayList(0), mwVar);
        m62 m71755 = (m5514 & 32) == 32 ? m62.m7175(gbVar, i62Var) : new m62(new ArrayList(0), new ArrayList(0), mwVar);
        m62 m71756 = (m5514 & 64) == 64 ? m62.m7175(gbVar, i62Var) : new m62(new ArrayList(0), new ArrayList(0), mwVar);
        if ((m5514 & 128) == 128) {
            int m55102 = gbVar.m5510();
            arrayList2 = new ArrayList(m55102);
            for (int i3 = 0; i3 < m55102; i3++) {
                arrayList2.add(cy.m4130(gbVar, z));
            }
        } else {
            arrayList2 = null;
        }
        return new fy(arrayList3, m7175, m71752, m71753, m71754, m71755, m71756, arrayList2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m5458(List list, rr rrVar, boolean z, ArrayList arrayList) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cy cyVar = (cy) it.next();
                if (z || (cyVar.m4144() && !cyVar.m4143())) {
                    if (cyVar.m4147(rrVar)) {
                        arrayList.add(cyVar);
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ir0 m5459() {
        ir0 ir0Var = this.f5806;
        if (ir0Var == null) {
            synchronized (this) {
                ir0Var = this.f5806;
                if (ir0Var == null) {
                    ArrayList arrayList = this.f5807.f9449;
                    HashSet hashSet = new HashSet(arrayList != null ? arrayList.size() : 0);
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            hashSet.add(((cy) it.next()).f3923);
                        }
                    }
                    Iterator it2 = this.f5808.iterator();
                    while (it2.hasNext()) {
                        hashSet.add(((cy) it2.next()).f3923);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList<cy> arrayList4 = this.f5810;
                    if (arrayList4 != null) {
                        for (cy cyVar : arrayList4) {
                            if (cyVar.f3919 != null || cyVar.m4144() || cyVar.f3925 != null || hashSet.contains(cyVar.f3923)) {
                                arrayList3.add(cyVar);
                            } else {
                                arrayList2.add(cyVar);
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    e.m4995(arrayList2, sb);
                    ir0Var = new ir0(sb.toString(), arrayList3);
                    this.f5806 = ir0Var;
                }
            }
        }
        return ir0Var;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5460() {
        try {
            synchronized (this) {
                this.f5806 = f5802;
                ArrayList arrayList = this.f5810;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
            m62 m62Var = this.f5809;
            if (m62Var != null) {
                m62Var.m7180();
            }
            m62 m62Var2 = this.f5811;
            if (m62Var2 != null) {
                m62Var2.m7180();
            }
            m62 m62Var3 = this.f5805;
            if (m62Var3 != null) {
                m62Var3.m7180();
            }
            m62 m62Var4 = this.f5803;
            if (m62Var4 != null) {
                m62Var4.m7180();
            }
            m62 m62Var5 = this.f5804;
            if (m62Var5 != null) {
                m62Var5.m7180();
            }
            m62 m62Var6 = this.f5807;
            if (m62Var6 != null) {
                m62Var6.m7180();
            }
            this.f5808 = Collections.EMPTY_LIST;
        } catch (Throwable unused) {
        }
    }
}
