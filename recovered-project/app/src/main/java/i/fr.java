package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class fr {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public lq f5718;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f5719;

    /* renamed from: ۥۡ۬ۗ */
    public abstract int mo4873();

    /* renamed from: ۦۖۖ */
    public abstract long mo4874();

    /* renamed from: ۦۖۗ */
    public abstract String mo4875();

    /* renamed from: ۦۖۘ */
    public abstract int mo4876();

    /* renamed from: ۦۖۙ */
    public abstract long mo4877();

    /* renamed from: ۦۖۚ */
    public abstract long mo4878();

    /* renamed from: ۦۖۛ */
    public abstract float mo4879();

    /* renamed from: ۦۖۜ */
    public abstract long mo4880();

    /* renamed from: ۦۖ۟ */
    public abstract int mo4881();

    /* renamed from: ۦۖ۠ */
    public abstract int mo4882(int i2);

    /* renamed from: ۦۖۡ */
    public abstract boolean mo4883();

    /* renamed from: ۦۖۢ */
    public abstract void mo4884(int i2);

    /* renamed from: ۦۖۤ */
    public abstract int mo4885();

    /* renamed from: ۦۖۥ */
    public abstract int mo4886();

    /* renamed from: ۦۖۦ */
    public abstract wl mo4887();

    /* renamed from: ۦۖۧ */
    public abstract double mo4888();

    /* renamed from: ۦۖۨ */
    public abstract int mo4889();

    /* renamed from: ۦۖ۫ */
    public abstract void mo4890(int i2);

    /* renamed from: ۦۖ۬ */
    public abstract boolean mo4891();

    /* renamed from: ۦۗۡ */
    public abstract long mo4895();

    /* renamed from: ۦۗۢ */
    public abstract boolean mo4896(int i2);

    /* renamed from: ۦۗۤ */
    public abstract int mo4897();

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m5430() {
        int mo4902;
        do {
            mo4902 = mo4902();
            if (mo4902 == 0) {
                return;
            }
            int i2 = this.f5719;
            if (i2 >= 100) {
                throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f5719 = i2 + 1;
            this.f5719--;
        } while (mo4896(mo4902));
    }

    /* renamed from: ۦۗ۫ */
    public abstract String mo4901();

    /* renamed from: ۦۗ۬ */
    public abstract int mo4902();
}
