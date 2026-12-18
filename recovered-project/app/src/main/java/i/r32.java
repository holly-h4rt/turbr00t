package i;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class r32 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public long f12692;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f12693;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f12694;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f12695;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f12696;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f12697;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f12698;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f12699;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f12700;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f12701;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f12702;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f12703;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f12704;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f12705;

    public final String toString() {
        return "State{mTargetPosition=" + this.f12704 + ", mData=null, mItemCount=" + this.f12696 + ", mIsMeasuring=" + this.f12699 + ", mPreviousLayoutItemCount=" + this.f12703 + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f12705 + ", mStructureChanged=" + this.f12697 + ", mInPreLayout=" + this.f12701 + ", mRunSimpleAnimations=" + this.f12700 + ", mRunPredictiveAnimations=" + this.f12694 + '}';
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m8759() {
        return this.f12701 ? this.f12703 - this.f12705 : this.f12696;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8760(int i2) {
        if ((this.f12698 & i2) == 0) {
            ao1.m3526("Layout state should be one of ", Integer.toBinaryString(i2), " but it is ", Integer.toBinaryString(this.f12698));
        }
    }
}
