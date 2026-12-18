package i;

import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kd0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f8343;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f8344;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f8345;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f8346;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f8347;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        if ((((r1 > r5 ? 1 : r1 == r5 ? 2 : 4) << 4) & r0) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0042, code lost:
    
        if ((((r1 > r5 ? 1 : r1 == r5 ? 2 : 4) << 8) & r0) != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (((r1 > r5 ? 1 : r1 == r5 ? 2 : 4) & r0) != 0) goto L12;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m6526() {
        int i2 = this.f8346;
        int i3 = 2;
        if ((i2 & 7) != 0) {
            int i4 = this.f8344;
            int i5 = this.f8345;
        }
        if ((i2 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != 0) {
            int i6 = this.f8344;
            int i7 = this.f8347;
        }
        if ((i2 & 1792) != 0) {
            int i8 = this.f8343;
            int i9 = this.f8345;
        }
        if ((i2 & 28672) == 0) {
            return true;
        }
        int i10 = this.f8343;
        int i11 = this.f8347;
        if (i10 > i11) {
            i3 = 1;
        } else if (i10 != i11) {
            i3 = 4;
        }
        return ((i3 << 12) & i2) != 0;
    }
}
