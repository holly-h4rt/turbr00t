package i;

import android.net.Uri;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l3 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int[] f8777;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final long[] f8778;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final qj1[] f8779;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final String[] f8780;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final m3[] f8781;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f8782;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f8783;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Uri[] f8784;

    static {
        vs1.m9751(0, 1, 2, 3, 4);
        vs1.m9751(5, 6, 7, 8, 9);
        q23.m8333(10);
        q23.m8333(11);
    }

    public l3(int i2, int i3, int[] iArr, qj1[] qj1VarArr, long[] jArr, String[] strArr, m3[] m3VarArr) {
        Uri uri;
        int length = iArr.length;
        int length2 = qj1VarArr.length;
        int i4 = 0;
        y21.m9975(length == length2);
        y21.m9975(length == m3VarArr.length);
        this.f8783 = i2;
        this.f8782 = i3;
        this.f8777 = iArr;
        this.f8779 = qj1VarArr;
        this.f8778 = jArr;
        this.f8784 = new Uri[length2];
        while (true) {
            Uri[] uriArr = this.f8784;
            if (i4 >= uriArr.length) {
                this.f8780 = strArr;
                this.f8781 = m3VarArr;
                return;
            }
            qj1 qj1Var = qj1VarArr[i4];
            if (qj1Var == null) {
                uri = null;
            } else {
                qj1Var.f12339.getClass();
                uri = Uri.EMPTY;
            }
            uriArr[i4] = uri;
            i4++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l3.class == obj.getClass()) {
            l3 l3Var = (l3) obj;
            if (this.f8783 == l3Var.f8783 && this.f8782 == l3Var.f8782 && Arrays.equals(this.f8779, l3Var.f8779) && Arrays.equals(this.f8777, l3Var.f8777) && Arrays.equals(this.f8778, l3Var.f8778) && Arrays.equals(this.f8780, l3Var.f8780) && Arrays.equals(this.f8781, l3Var.f8781)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f8781) + ((((Arrays.hashCode(this.f8778) + ((Arrays.hashCode(this.f8777) + ((Arrays.hashCode(this.f8779) + (((this.f8783 * 31) + this.f8782) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f8780)) * 31)) * 31;
    }
}
