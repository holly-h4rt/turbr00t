package i;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g7 extends a7 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ArrayList f5970 = new ArrayList();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public HashMap f5972 = new HashMap();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ArrayList f5971 = new ArrayList();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public ArrayList f5967 = new ArrayList();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f5968 = true;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public c7 f5969 = null;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f5973 = false;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f5974 = false;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final g7 m5491(long j) {
        if (j < 0) {
            jk.m6316("duration must be a value of zero or greater");
            return null;
        }
        Iterator it = this.f5971.iterator();
        while (it.hasNext()) {
            ((f7) it.next()).f5418.mo3345(j);
        }
        return this;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m5492() {
        if (!this.f5968) {
            int size = this.f5971.size();
            for (int i2 = 0; i2 < size; i2++) {
                f7 f7Var = (f7) this.f5971.get(i2);
                ArrayList arrayList = f7Var.f5419;
                if (arrayList != null && arrayList.size() > 0) {
                    int size2 = f7Var.f5419.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        d7 d7Var = (d7) f7Var.f5419.get(i3);
                        ArrayList arrayList2 = f7Var.f5420;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            f7Var.f5420 = arrayList2;
                        }
                        if (!arrayList2.contains(d7Var.f4241)) {
                            f7Var.f5420.add(d7Var.f4241);
                        }
                    }
                }
                f7Var.f5417 = false;
            }
            return;
        }
        this.f5967.clear();
        ArrayList arrayList3 = new ArrayList();
        int size3 = this.f5971.size();
        for (int i4 = 0; i4 < size3; i4++) {
            f7 f7Var2 = (f7) this.f5971.get(i4);
            ArrayList arrayList4 = f7Var2.f5419;
            if (arrayList4 == null || arrayList4.size() == 0) {
                arrayList3.add(f7Var2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        while (arrayList3.size() > 0) {
            int size4 = arrayList3.size();
            for (int i5 = 0; i5 < size4; i5++) {
                f7 f7Var3 = (f7) arrayList3.get(i5);
                this.f5967.add(f7Var3);
                ArrayList arrayList6 = f7Var3.f5416;
                if (arrayList6 != null) {
                    int size5 = arrayList6.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        f7 f7Var4 = (f7) f7Var3.f5416.get(i6);
                        f7Var4.f5420.remove(f7Var3);
                        if (f7Var4.f5420.size() == 0) {
                            arrayList5.add(f7Var4);
                        }
                    }
                }
            }
            arrayList3.clear();
            arrayList3.addAll(arrayList5);
            arrayList5.clear();
        }
        this.f5968 = false;
        if (this.f5967.size() != this.f5971.size()) {
            jk.m6318("Circular dependencies cannot exist in AnimatorSet");
        }
    }

    @Override // i.a7
    /* renamed from: ۦۖ۠ */
    public final boolean mo3342() {
        Iterator it = this.f5971.iterator();
        while (it.hasNext()) {
            if (((f7) it.next()).f5418.mo3342()) {
                return true;
            }
        }
        return false;
    }

    @Override // i.a7
    /* renamed from: ۦۖۢ */
    public final void mo3344() {
        this.f5973 = true;
        if (this.f5974) {
            if (this.f5967.size() != this.f5971.size()) {
                m5492();
                Iterator it = this.f5967.iterator();
                while (it.hasNext()) {
                    f7 f7Var = (f7) it.next();
                    c7 c7Var = this.f5969;
                    if (c7Var == null) {
                        c7Var = new c7(this, this);
                        this.f5969 = c7Var;
                    }
                    f7Var.f5418.m3348(c7Var);
                }
            }
            if (this.f5967.size() > 0) {
                Iterator it2 = this.f5967.iterator();
                while (it2.hasNext()) {
                    ((f7) it2.next()).f5418.mo3344();
                }
            }
            ArrayList arrayList = this.f2560;
            if (arrayList != null) {
                Iterator it3 = ((ArrayList) arrayList.clone()).iterator();
                while (it3.hasNext()) {
                    ((z6) it3.next()).mo3377(this);
                }
            }
            this.f5974 = false;
        }
    }

    @Override // i.a7
    /* renamed from: ۦۖۤ, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final g7 mo3349() {
        g7 g7Var = (g7) super.mo3349();
        g7Var.f5968 = true;
        g7Var.f5973 = false;
        g7Var.f5974 = false;
        g7Var.f5970 = new ArrayList();
        g7Var.f5972 = new HashMap();
        g7Var.f5971 = new ArrayList();
        g7Var.f5967 = new ArrayList();
        HashMap hashMap = new HashMap();
        Iterator it = this.f5971.iterator();
        while (it.hasNext()) {
            f7 f7Var = (f7) it.next();
            f7 clone = f7Var.clone();
            hashMap.put(f7Var, clone);
            g7Var.f5971.add(clone);
            g7Var.f5972.put(clone.f5418, clone);
            ArrayList arrayList = null;
            clone.f5419 = null;
            clone.f5421 = null;
            clone.f5416 = null;
            clone.f5420 = null;
            ArrayList arrayList2 = clone.f5418.f2560;
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    z6 z6Var = (z6) it2.next();
                    if (z6Var instanceof c7) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(z6Var);
                    }
                }
                if (arrayList != null) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        arrayList2.remove((z6) it3.next());
                    }
                }
            }
        }
        Iterator it4 = this.f5971.iterator();
        while (it4.hasNext()) {
            f7 f7Var2 = (f7) it4.next();
            f7 f7Var3 = (f7) hashMap.get(f7Var2);
            ArrayList arrayList3 = f7Var2.f5419;
            if (arrayList3 != null) {
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    f7Var3.m5325(new d7((f7) hashMap.get(((d7) it5.next()).f4241)));
                }
            }
        }
        return g7Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [i.yy, java.lang.Object] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final yy m5494(a7 a7Var) {
        if (a7Var == null) {
            return null;
        }
        this.f5968 = true;
        ?? obj = new Object();
        obj.f17018 = this;
        f7 f7Var = (f7) this.f5972.get(a7Var);
        obj.f17017 = f7Var;
        if (f7Var != null) {
            return obj;
        }
        f7 f7Var2 = new f7(a7Var);
        obj.f17017 = f7Var2;
        this.f5972.put(a7Var, f7Var2);
        this.f5971.add(f7Var2);
        return obj;
    }

    @Override // i.a7
    /* renamed from: ۦۖۦ */
    public final /* bridge */ /* synthetic */ a7 mo3345(long j) {
        m5491(j);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [i.z6, i.e7, java.lang.Object] */
    @Override // i.a7
    /* renamed from: ۦۖۧ */
    public final void mo3346() {
        ArrayList arrayList;
        this.f5973 = false;
        this.f5974 = true;
        m5492();
        int size = this.f5967.size();
        for (int i2 = 0; i2 < size; i2++) {
            f7 f7Var = (f7) this.f5967.get(i2);
            ArrayList arrayList2 = f7Var.f5418.f2560;
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = new ArrayList(arrayList2).iterator();
                while (it.hasNext()) {
                    z6 z6Var = (z6) it.next();
                    if ((z6Var instanceof e7) || (z6Var instanceof c7)) {
                        f7Var.f5418.m3343(z6Var);
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < size; i3++) {
            f7 f7Var2 = (f7) this.f5967.get(i3);
            if (this.f5969 == null) {
                this.f5969 = new c7(this, this);
            }
            ArrayList arrayList4 = f7Var2.f5419;
            if (arrayList4 == null || arrayList4.size() == 0) {
                arrayList3.add(f7Var2);
            } else {
                int size2 = f7Var2.f5419.size();
                int i4 = 0;
                while (true) {
                    arrayList = f7Var2.f5419;
                    if (i4 >= size2) {
                        break;
                    }
                    a7 a7Var = ((d7) arrayList.get(i4)).f4241.f5418;
                    ?? obj = new Object();
                    obj.f4897 = this;
                    obj.f4896 = f7Var2;
                    a7Var.m3348(obj);
                    i4++;
                }
                f7Var2.f5421 = (ArrayList) arrayList.clone();
            }
            f7Var2.f5418.m3348(this.f5969);
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            f7 f7Var3 = (f7) it2.next();
            f7Var3.f5418.mo3346();
            this.f5970.add(f7Var3.f5418);
        }
        ArrayList arrayList5 = this.f2560;
        if (arrayList5 != null) {
            ArrayList arrayList6 = (ArrayList) arrayList5.clone();
            int size3 = arrayList6.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((z6) arrayList6.get(i5)).mo3381(this);
            }
        }
        if (this.f5971.size() == 0) {
            this.f5974 = false;
            ArrayList arrayList7 = this.f2560;
            if (arrayList7 != null) {
                ArrayList arrayList8 = (ArrayList) arrayList7.clone();
                int size4 = arrayList8.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    ((z6) arrayList8.get(i6)).mo3377(this);
                }
            }
        }
    }

    @Override // i.a7
    /* renamed from: ۦۖۨ */
    public final void mo3347() {
        ArrayList arrayList;
        this.f5973 = true;
        if (this.f5974) {
            ArrayList arrayList2 = this.f2560;
            if (arrayList2 != null) {
                arrayList = (ArrayList) arrayList2.clone();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((z6) it.next()).mo3379(this);
                }
            } else {
                arrayList = null;
            }
            if (this.f5967.size() > 0) {
                Iterator it2 = this.f5967.iterator();
                while (it2.hasNext()) {
                    ((f7) it2.next()).f5418.mo3347();
                }
            }
            if (arrayList != null) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((z6) it3.next()).mo3377(this);
                }
            }
            this.f5974 = false;
        }
    }
}
