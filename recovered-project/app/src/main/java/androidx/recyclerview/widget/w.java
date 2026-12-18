package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import i.jk;
import i.q32;
import i.r32;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class w {
    private r mLayoutManager;
    private boolean mPendingInitialRun;
    private RecyclerView mRecyclerView;
    private final v mRecyclingAction;
    private boolean mRunning;
    private boolean mStarted;
    private int mTargetPosition = -1;
    private View mTargetView;

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.recyclerview.widget.v, java.lang.Object] */
    public w() {
        ?? obj = new Object();
        obj.f1519 = -1;
        obj.f1518 = false;
        obj.f1520 = 0;
        obj.f1522 = 0;
        obj.f1521 = 0;
        obj.f1523 = Integer.MIN_VALUE;
        obj.f1517 = null;
        this.mRecyclingAction = obj;
    }

    public PointF computeScrollVectorForPosition(int i2) {
        Object layoutManager = getLayoutManager();
        if (layoutManager instanceof q32) {
            return ((q32) layoutManager).computeScrollVectorForPosition(i2);
        }
        return null;
    }

    public View findViewByPosition(int i2) {
        return this.mRecyclerView.mLayout.findViewByPosition(i2);
    }

    public int getChildCount() {
        return this.mRecyclerView.mLayout.getChildCount();
    }

    public int getChildPosition(View view) {
        return this.mRecyclerView.getChildLayoutPosition(view);
    }

    public r getLayoutManager() {
        return this.mLayoutManager;
    }

    public int getTargetPosition() {
        return this.mTargetPosition;
    }

    public void instantScrollToPosition(int i2) {
        this.mRecyclerView.scrollToPosition(i2);
    }

    public boolean isPendingInitialRun() {
        return this.mPendingInitialRun;
    }

    public boolean isRunning() {
        return this.mRunning;
    }

    public void normalize(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public void onAnimation(int i2, int i3) {
        PointF computeScrollVectorForPosition;
        RecyclerView recyclerView = this.mRecyclerView;
        if (this.mTargetPosition == -1 || recyclerView == null) {
            stop();
        }
        if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (computeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) != null) {
            float f = computeScrollVectorForPosition.x;
            if (f != 0.0f || computeScrollVectorForPosition.y != 0.0f) {
                recyclerView.scrollStep((int) Math.signum(f), (int) Math.signum(computeScrollVectorForPosition.y), null);
            }
        }
        this.mPendingInitialRun = false;
        View view = this.mTargetView;
        if (view != null) {
            if (getChildPosition(view) == this.mTargetPosition) {
                onTargetFound(this.mTargetView, recyclerView.mState, this.mRecyclingAction);
                this.mRecyclingAction.m2546(recyclerView);
                stop();
            } else {
                this.mTargetView = null;
            }
        }
        if (this.mRunning) {
            onSeekTargetStep(i2, i3, recyclerView.mState, this.mRecyclingAction);
            v vVar = this.mRecyclingAction;
            int i4 = vVar.f1519;
            vVar.m2546(recyclerView);
            if (i4 < 0 || !this.mRunning) {
                return;
            }
            this.mPendingInitialRun = true;
            recyclerView.mViewFlinger.m2547();
        }
    }

    public void onChildAttachedToWindow(View view) {
        if (getChildPosition(view) == getTargetPosition()) {
            this.mTargetView = view;
            int i2 = RecyclerView.HORIZONTAL;
        }
    }

    public abstract void onSeekTargetStep(int i2, int i3, r32 r32Var, v vVar);

    public abstract void onStart();

    public abstract void onStop();

    public abstract void onTargetFound(View view, r32 r32Var, v vVar);

    public void setTargetPosition(int i2) {
        this.mTargetPosition = i2;
    }

    public void start(RecyclerView recyclerView, r rVar) {
        x xVar = recyclerView.mViewFlinger;
        xVar.f1526.removeCallbacks(xVar);
        xVar.f1530.abortAnimation();
        this.mRecyclerView = recyclerView;
        this.mLayoutManager = rVar;
        int i2 = this.mTargetPosition;
        if (i2 == -1) {
            jk.m6316("Invalid target position");
            return;
        }
        recyclerView.mState.f12704 = i2;
        this.mRunning = true;
        this.mPendingInitialRun = true;
        this.mTargetView = findViewByPosition(getTargetPosition());
        onStart();
        this.mRecyclerView.mViewFlinger.m2547();
        this.mStarted = true;
    }

    public final void stop() {
        if (this.mRunning) {
            this.mRunning = false;
            onStop();
            this.mRecyclerView.mState.f12704 = -1;
            this.mTargetView = null;
            this.mTargetPosition = -1;
            this.mPendingInitialRun = false;
            this.mLayoutManager.onSmoothScrollerStopped(this);
            this.mLayoutManager = null;
            this.mRecyclerView = null;
        }
    }
}
