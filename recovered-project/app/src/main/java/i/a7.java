package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class a7 implements Cloneable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ArrayList f2560 = null;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public abstract boolean mo3342();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m3343(z6 z6Var) {
        ArrayList arrayList = this.f2560;
        if (arrayList != null) {
            arrayList.remove(z6Var);
            if (this.f2560.size() == 0) {
                this.f2560 = null;
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public abstract void mo3344();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public abstract a7 mo3345(long j);

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public abstract void mo3346();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public abstract void mo3347();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3348(z6 z6Var) {
        ArrayList arrayList = this.f2560;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f2560 = arrayList;
        }
        arrayList.add(z6Var);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public a7 mo3349() {
        try {
            a7 a7Var = (a7) super.clone();
            ArrayList arrayList = this.f2560;
            if (arrayList != null) {
                a7Var.f2560 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    a7Var.f2560.add(arrayList.get(i2));
                }
            }
            return a7Var;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
