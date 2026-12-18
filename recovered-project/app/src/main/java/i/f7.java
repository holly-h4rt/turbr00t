package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f7 implements Cloneable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public a7 f5418;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ArrayList f5419 = null;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ArrayList f5421 = null;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ArrayList f5420 = null;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public ArrayList f5416 = null;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f5417 = false;

    public f7(a7 a7Var) {
        this.f5418 = a7Var;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final f7 clone() {
        try {
            f7 f7Var = (f7) super.clone();
            f7Var.f5418 = this.f5418.mo3349();
            return f7Var;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5325(d7 d7Var) {
        if (this.f5419 == null) {
            this.f5419 = new ArrayList();
            this.f5420 = new ArrayList();
        }
        this.f5419.add(d7Var);
        ArrayList arrayList = this.f5420;
        f7 f7Var = d7Var.f4241;
        if (!arrayList.contains(f7Var)) {
            this.f5420.add(f7Var);
        }
        ArrayList arrayList2 = f7Var.f5416;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
            f7Var.f5416 = arrayList2;
        }
        arrayList2.add(this);
    }
}
