package androidx.recyclerview.widget;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import i.a32;
import i.i63;
import i.u53;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class x implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f1524;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f1525;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ RecyclerView f1526;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f1527;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f1528;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Interpolator f1529;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public OverScroller f1530;

    public x(RecyclerView recyclerView) {
        this.f1526 = recyclerView;
        Interpolator interpolator = RecyclerView.sQuinticInterpolator;
        this.f1529 = interpolator;
        this.f1524 = false;
        this.f1525 = false;
        this.f1530 = new OverScroller(recyclerView.getContext(), interpolator);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean awakenScrollBars;
        RecyclerView recyclerView = this.f1526;
        if (recyclerView.mLayout == null) {
            recyclerView.removeCallbacks(this);
            this.f1530.abortAnimation();
            return;
        }
        this.f1525 = false;
        this.f1524 = true;
        recyclerView.consumePendingUpdateOperations();
        OverScroller overScroller = this.f1530;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.f1527;
            int i7 = currY - this.f1528;
            this.f1527 = currX;
            this.f1528 = currY;
            int consumeFlingInHorizontalStretch = recyclerView.consumeFlingInHorizontalStretch(i6);
            int consumeFlingInVerticalStretch = recyclerView.consumeFlingInVerticalStretch(i7);
            int[] iArr = recyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView.dispatchNestedPreScroll(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch, iArr, null, 1)) {
                int[] iArr2 = recyclerView.mReusableIntPair;
                consumeFlingInHorizontalStretch -= iArr2[0];
                consumeFlingInVerticalStretch -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.considerReleasingGlowsOnScroll(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch);
            }
            if (recyclerView.mAdapter != null) {
                int[] iArr3 = recyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.scrollStep(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch, iArr3);
                int[] iArr4 = recyclerView.mReusableIntPair;
                int i8 = iArr4[0];
                int i9 = iArr4[1];
                int i10 = consumeFlingInHorizontalStretch - i8;
                int i11 = consumeFlingInVerticalStretch - i9;
                w wVar = recyclerView.mLayout.mSmoothScroller;
                if (wVar != null && !wVar.isPendingInitialRun() && wVar.isRunning()) {
                    int m8759 = recyclerView.mState.m8759();
                    if (m8759 == 0) {
                        wVar.stop();
                    } else {
                        if (wVar.getTargetPosition() >= m8759) {
                            wVar.setTargetPosition(m8759 - 1);
                        }
                        wVar.onAnimation(i8, i9);
                    }
                }
                i2 = i10;
                i4 = i8;
                i3 = i11;
                i5 = i9;
            } else {
                i2 = consumeFlingInHorizontalStretch;
                i3 = consumeFlingInVerticalStretch;
                i4 = 0;
                i5 = 0;
            }
            if (!recyclerView.mItemDecorations.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr5 = recyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView.dispatchNestedScroll(i4, i5, i2, i3, null, 1, iArr5);
            int[] iArr6 = recyclerView.mReusableIntPair;
            int i12 = i2 - iArr6[0];
            int i13 = i3 - iArr6[1];
            if (i4 != 0 || i5 != 0) {
                recyclerView.dispatchOnScrolled(i4, i5);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i12 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i13 != 0));
            w wVar2 = recyclerView.mLayout.mSmoothScroller;
            if ((wVar2 == null || !wVar2.isPendingInitialRun()) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i14 = i12 < 0 ? -currVelocity : i12 > 0 ? currVelocity : 0;
                    if (i13 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i13 <= 0) {
                        currVelocity = 0;
                    }
                    recyclerView.absorbGlows(i14, currVelocity);
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    c cVar = recyclerView.mPrefetchRegistry;
                    int[] iArr7 = cVar.f1473;
                    if (iArr7 != null) {
                        Arrays.fill(iArr7, -1);
                    }
                    cVar.f1470 = 0;
                }
            } else {
                m2547();
                d dVar = recyclerView.mGapWorker;
                if (dVar != null) {
                    dVar.m2497(recyclerView, i4, i5);
                }
            }
            if (Build.VERSION.SDK_INT >= 35) {
                a32.m3325(recyclerView, Math.abs(overScroller.getCurrVelocity()));
            }
        }
        w wVar3 = recyclerView.mLayout.mSmoothScroller;
        if (wVar3 != null && wVar3.isPendingInitialRun()) {
            wVar3.onAnimation(0, 0);
        }
        this.f1524 = false;
        if (!this.f1525) {
            recyclerView.setScrollState(0);
            recyclerView.stopNestedScroll(1);
        } else {
            recyclerView.removeCallbacks(this);
            u53 u53Var = i63.f7043;
            recyclerView.postOnAnimation(this);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2547() {
        if (this.f1524) {
            this.f1525 = true;
            return;
        }
        RecyclerView recyclerView = this.f1526;
        recyclerView.removeCallbacks(this);
        u53 u53Var = i63.f7043;
        recyclerView.postOnAnimation(this);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2548(int i2, int i3) {
        RecyclerView recyclerView = this.f1526;
        recyclerView.setScrollState(2);
        this.f1528 = 0;
        this.f1527 = 0;
        Interpolator interpolator = this.f1529;
        Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
        if (interpolator != interpolator2) {
            this.f1529 = interpolator2;
            this.f1530 = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.f1530.fling(0, 0, i2, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        m2547();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2549(int i2, int i3, Interpolator interpolator, int i4) {
        int height;
        RecyclerView recyclerView = this.f1526;
        if (i4 == Integer.MIN_VALUE) {
            int abs = Math.abs(i2);
            int abs2 = Math.abs(i3);
            if (abs > abs2) {
                height = recyclerView.getWidth();
            } else {
                height = recyclerView.getHeight();
                abs = abs2;
            }
            i4 = Math.min((int) (((abs / height) + 1.0f) * 300.0f), 2000);
        }
        int i5 = i4;
        if (interpolator == null) {
            interpolator = RecyclerView.sQuinticInterpolator;
        }
        if (this.f1529 != interpolator) {
            this.f1529 = interpolator;
            this.f1530 = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f1528 = 0;
        this.f1527 = 0;
        recyclerView.setScrollState(2);
        this.f1530.startScroll(0, 0, i2, i3, i5);
        m2547();
    }
}
