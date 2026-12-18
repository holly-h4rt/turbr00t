package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s91 implements Iterator, t61 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f13398;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f13399;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f13400;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f13401;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f13402;

    public s91(String str) {
        this.f13399 = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2;
        int i3;
        int i4 = this.f13400;
        if (i4 == 0) {
            if (this.f13398 < 0) {
                this.f13400 = 2;
                return false;
            }
            String str = this.f13399;
            int length = str.length();
            int length2 = str.length();
            for (int i5 = this.f13402; i5 < length2; i5++) {
                char charAt = str.charAt(i5);
                if (charAt == '\n' || charAt == '\r') {
                    i2 = (charAt == '\r' && (i3 = i5 + 1) < str.length() && str.charAt(i3) == '\n') ? 2 : 1;
                    length = i5;
                    this.f13400 = 1;
                    this.f13398 = i2;
                    this.f13401 = length;
                }
            }
            i2 = -1;
            this.f13400 = 1;
            this.f13398 = i2;
            this.f13401 = length;
        } else if (i4 != 1) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            jw0.m6360();
            return null;
        }
        this.f13400 = 0;
        int i2 = this.f13401;
        int i3 = this.f13402;
        this.f13402 = this.f13398 + i2;
        return this.f13399.subSequence(i3, i2).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
