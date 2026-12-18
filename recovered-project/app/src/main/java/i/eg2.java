package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eg2 implements Comparable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f5030;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f5033;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f5038;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f5034 = -1;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f5036 = -1;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f5035 = 0;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f5031 = false;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final float[] f5032 = new float[9];

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final float[] f5040 = new float[9];

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public ba[] f5041 = new ba[16];

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f5039 = 0;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f5037 = 0;

    public eg2(int i2) {
        this.f5038 = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f5034 - ((eg2) obj).f5034;
    }

    public final String toString() {
        return String.valueOf(this.f5034);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m5127(r91 r91Var, ba baVar) {
        int i2 = this.f5039;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f5041[i3].mo3713(r91Var, baVar, false);
        }
        this.f5039 = 0;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5128(r91 r91Var, float f) {
        this.f5030 = f;
        this.f5031 = true;
        int i2 = this.f5039;
        this.f5036 = -1;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f5041[i3].m3715(r91Var, this, false);
        }
        this.f5039 = 0;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5129(ba baVar) {
        int i2 = this.f5039;
        int i3 = 0;
        while (i3 < i2) {
            if (this.f5041[i3] == baVar) {
                while (i3 < i2 - 1) {
                    ba[] baVarArr = this.f5041;
                    int i4 = i3 + 1;
                    baVarArr[i3] = baVarArr[i4];
                    i3 = i4;
                }
                this.f5039--;
                return;
            }
            i3++;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5130(ba baVar) {
        int i2 = 0;
        while (true) {
            int i3 = this.f5039;
            ba[] baVarArr = this.f5041;
            if (i2 >= i3) {
                int length = baVarArr.length;
                if (i3 >= length) {
                    baVarArr = (ba[]) Arrays.copyOf(baVarArr, length << 1);
                    this.f5041 = baVarArr;
                }
                int i4 = this.f5039;
                baVarArr[i4] = baVar;
                this.f5039 = i4 + 1;
                return;
            }
            if (baVarArr[i2] == baVar) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5131() {
        this.f5038 = 5;
        this.f5035 = 0;
        this.f5034 = -1;
        this.f5036 = -1;
        this.f5030 = 0.0f;
        this.f5031 = false;
        int i2 = this.f5039;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f5041[i3] = null;
        }
        this.f5039 = 0;
        this.f5037 = 0;
        this.f5033 = false;
        Arrays.fill(this.f5040, 0.0f);
    }
}
