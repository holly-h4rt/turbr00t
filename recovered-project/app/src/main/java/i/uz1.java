package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uz1 implements CharSequence {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final j11 f14931;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f14932;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f14933 = 8191;

    public uz1(j11 j11Var) {
        this.f14931 = j11Var;
        int i2 = 0;
        g11 listIterator = j11Var.listIterator(0);
        while (listIterator.hasNext()) {
            i2 += ((CharSequence) listIterator.next()).length();
        }
        this.f14932 = i2;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return ((CharSequence) this.f14931.get(i2 >> 13)).charAt(this.f14933 & i2);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f14932;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        StringBuilder sb = new StringBuilder(this.f14932);
        g11 listIterator = this.f14931.listIterator(0);
        while (listIterator.hasNext()) {
            sb.append((CharSequence) listIterator.next());
        }
        return sb.toString();
    }
}
