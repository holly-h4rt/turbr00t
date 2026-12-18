package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n3 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final n3 f9972 = new n3(new l3[0]);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final l3[] f9973;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f9974;

    static {
        l3 l3Var = new l3(-1, -1, new int[0], new qj1[0], new long[0], new String[0], new m3[0]);
        int[] iArr = l3Var.f8777;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = l3Var.f8778;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        qj1[] qj1VarArr = (qj1[]) Arrays.copyOf(l3Var.f8779, 0);
        String[] strArr = (String[]) Arrays.copyOf(l3Var.f8780, 0);
        m3[] m3VarArr = l3Var.f8781;
        new l3(0, l3Var.f8782, copyOf, qj1VarArr, copyOf2, strArr, (m3[]) Arrays.copyOf(m3VarArr, Math.max(0, m3VarArr.length)));
        q23.m8333(1);
        q23.m8333(2);
        q23.m8333(3);
        q23.m8333(4);
    }

    public n3(l3[] l3VarArr) {
        this.f9974 = l3VarArr.length;
        this.f9973 = l3VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && n3.class == obj.getClass()) {
                n3 n3Var = (n3) obj;
                if (this.f9974 != n3Var.f9974 || !Arrays.equals(this.f9973, n3Var.f9973)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9973) + (((this.f9974 * 29791) + 1) * 961);
    }

    public final String toString() {
        return f30.m5292("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[", "])");
    }
}
