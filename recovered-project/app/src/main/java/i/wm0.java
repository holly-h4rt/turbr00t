package i;

import android.graphics.Rect;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wm0 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Rect f15814 = new Rect();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Rect f15815 = new Rect();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final um0 f15816;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f15817;

    public wm0(boolean z, um0 um0Var) {
        this.f15817 = z;
        this.f15816 = um0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ((hq) this.f15816).getClass();
        Rect rect = this.f15814;
        ((f1) obj).m5237(rect);
        Rect rect2 = this.f15815;
        ((f1) obj2).m5237(rect2);
        int i2 = rect.top;
        int i3 = rect2.top;
        if (i2 >= i3) {
            if (i2 <= i3) {
                int i4 = rect.left;
                int i5 = rect2.left;
                boolean z = this.f15817;
                if (i4 < i5) {
                    if (z) {
                    }
                } else if (i4 <= i5) {
                    int i6 = rect.bottom;
                    int i7 = rect2.bottom;
                    if (i6 >= i7) {
                        if (i6 <= i7) {
                            int i8 = rect.right;
                            int i9 = rect2.right;
                            if (i8 < i9) {
                                if (z) {
                                }
                            } else {
                                if (i8 <= i9) {
                                    return 0;
                                }
                                if (z) {
                                }
                            }
                        }
                    }
                } else if (z) {
                }
            }
            return 1;
        }
        return -1;
    }
}
