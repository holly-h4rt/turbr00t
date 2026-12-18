package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wi2 implements CharSequence {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public char[] f15793;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f15794;

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return this.f15793[i2];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f15793.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        return new String(this.f15793, i2, i3 - i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.f15794;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f15793);
        this.f15794 = str2;
        return str2;
    }
}
