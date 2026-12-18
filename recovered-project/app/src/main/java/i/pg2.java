package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pg2 implements Iterator {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f11688;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ int f11689;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f11691;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final qk0 f11692;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final CharSequence f11693;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f11694;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f11690 = 2;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f11687 = 0;

    public pg2(ct ctVar, CharSequence charSequence, Object obj, int i2) {
        this.f11689 = i2;
        this.f11694 = obj;
        this.f11692 = (qk0) ctVar.f3843;
        this.f11688 = ctVar.f3841;
        this.f11693 = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        int length;
        qk0 qk0Var;
        y21.m9970(this.f11690 != 4);
        int m9748 = vs1.m9748(this.f11690);
        if (m9748 != 0) {
            if (m9748 == 2) {
                return false;
            }
            this.f11690 = 4;
            int i2 = this.f11687;
            while (true) {
                int i3 = this.f11687;
                if (i3 == -1) {
                    this.f11690 = 3;
                    str = null;
                    break;
                }
                int i4 = this.f11689;
                Object obj = this.f11694;
                CharSequence charSequence = this.f11693;
                if (i4 != 0) {
                    String str2 = (String) obj;
                    int length2 = str2.length();
                    int length3 = charSequence.length() - length2;
                    while (true) {
                        if (i3 > length3) {
                            i3 = -1;
                            break;
                        }
                        for (int i5 = 0; i5 < length2; i5++) {
                            if (charSequence.charAt(i5 + i3) != str2.charAt(i5)) {
                                break;
                            }
                        }
                        break;
                        i3++;
                    }
                } else {
                    i3 = ((qp) obj).mo7561(charSequence, i3);
                }
                if (i3 == -1) {
                    i3 = charSequence.length();
                    this.f11687 = -1;
                    length = -1;
                } else {
                    length = i4 != 0 ? ((String) obj).length() + i3 : i3 + 1;
                    this.f11687 = length;
                }
                if (length == i2) {
                    int i6 = length + 1;
                    this.f11687 = i6;
                    if (i6 > charSequence.length()) {
                        this.f11687 = -1;
                    }
                } else {
                    while (true) {
                        qk0Var = this.f11692;
                        if (i2 >= i3 || !qk0Var.mo7308(charSequence.charAt(i2))) {
                            break;
                        }
                        i2++;
                    }
                    while (i3 > i2) {
                        int i7 = i3 - 1;
                        if (!qk0Var.mo7308(charSequence.charAt(i7))) {
                            break;
                        }
                        i3 = i7;
                    }
                    int i8 = this.f11688;
                    if (i8 == 1) {
                        i3 = charSequence.length();
                        this.f11687 = -1;
                        while (i3 > i2) {
                            int i9 = i3 - 1;
                            if (!qk0Var.mo7308(charSequence.charAt(i9))) {
                                break;
                            }
                            i3 = i9;
                        }
                    } else {
                        this.f11688 = i8 - 1;
                    }
                    str = charSequence.subSequence(i2, i3).toString();
                }
            }
            this.f11691 = str;
            if (this.f11690 == 3) {
                return false;
            }
            this.f11690 = 1;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            jw0.m6360();
            return null;
        }
        this.f11690 = 2;
        String str = this.f11691;
        this.f11691 = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
