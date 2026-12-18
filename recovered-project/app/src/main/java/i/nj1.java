package i;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nj1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long f10276;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final List f10277;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f10278;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final j11 f10279;

    static {
        vs1.m9751(0, 1, 2, 3, 4);
        q23.m8333(5);
        q23.m8333(6);
        q23.m8333(7);
    }

    public nj1(j11 j11Var) {
        Uri uri = Uri.EMPTY;
        List list = Collections.EMPTY_LIST;
        int i2 = am1.f2786;
        this.f10278 = null;
        this.f10277 = list;
        this.f10279 = j11Var;
        g11 g11Var = j11.f7510;
        bd3.m3741(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = 0;
        int i4 = 0;
        while (i3 < j11Var.size()) {
            ((pj1) j11Var.get(i3)).getClass();
            Object obj = new Object();
            int length = objArr.length;
            int i5 = i4 + 1;
            int m5028 = e10.m5028(length, i5);
            if (m5028 > length) {
                objArr = Arrays.copyOf(objArr, m5028);
            }
            objArr[i4] = obj;
            i3++;
            i4 = i5;
        }
        j11.m6183(i4, objArr);
        this.f10276 = -9223372036854775807L;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nj1) {
                nj1 nj1Var = (nj1) obj;
                Uri uri = Uri.EMPTY;
                if (!uri.equals(uri) || !Objects.equals(this.f10278, nj1Var.f10278) || !this.f10277.equals(nj1Var.f10277) || !this.f10279.equals(nj1Var.f10279) || this.f10276 != nj1Var.f10276) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = Uri.EMPTY.hashCode() * 31;
        return (int) (((this.f10279.hashCode() + ((this.f10277.hashCode() + ((hashCode + (this.f10278 == null ? 0 : r1.hashCode())) * 29791)) * 961)) * 31 * 31) + this.f10276);
    }
}
