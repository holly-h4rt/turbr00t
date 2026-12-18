package i;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class yf2 extends j32 {
    static final float MILLISECONDS_PER_INCH = 100.0f;
    private Scroller mGravityScroller;
    RecyclerView mRecyclerView;
    private final l32 mScrollListener = new xf2(this);

    public void attachToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.removeOnScrollListener(this.mScrollListener);
                this.mRecyclerView.setOnFlingListener(null);
            }
            this.mRecyclerView = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    jk.m6318("An instance of OnFlingListener already set.");
                    return;
                }
                this.mRecyclerView.addOnScrollListener(this.mScrollListener);
                this.mRecyclerView.setOnFlingListener(this);
                this.mGravityScroller = new Scroller(this.mRecyclerView.getContext(), new DecelerateInterpolator());
                snapToTargetExistingView();
            }
        }
    }

    public abstract int[] calculateDistanceToFinalSnap(androidx.recyclerview.widget.r rVar, View view);

    public int[] calculateScrollDistance(int i2, int i3) {
        this.mGravityScroller.fling(0, 0, i2, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.mGravityScroller.getFinalX(), this.mGravityScroller.getFinalY()};
    }

    public abstract androidx.recyclerview.widget.w createScroller(androidx.recyclerview.widget.r rVar);

    public androidx.recyclerview.widget.h createSnapScroller(androidx.recyclerview.widget.r rVar) {
        if (rVar instanceof q32) {
            return new ot1(this, this.mRecyclerView.getContext(), 1);
        }
        return null;
    }

    public abstract View findSnapView(androidx.recyclerview.widget.r rVar);

    public abstract int findTargetSnapPosition(androidx.recyclerview.widget.r rVar, int i2, int i3);

    @Override // i.j32
    public boolean onFling(int i2, int i3) {
        int minFlingVelocity;
        androidx.recyclerview.widget.w createScroller;
        int findTargetSnapPosition;
        androidx.recyclerview.widget.r layoutManager = this.mRecyclerView.getLayoutManager();
        if (layoutManager == null || this.mRecyclerView.getAdapter() == null || ((Math.abs(i3) <= (minFlingVelocity = this.mRecyclerView.getMinFlingVelocity()) && Math.abs(i2) <= minFlingVelocity) || !(layoutManager instanceof q32) || (createScroller = createScroller(layoutManager)) == null || (findTargetSnapPosition = findTargetSnapPosition(layoutManager, i2, i3)) == -1)) {
            return false;
        }
        createScroller.setTargetPosition(findTargetSnapPosition);
        layoutManager.startSmoothScroll(createScroller);
        return true;
    }

    public void snapToTargetExistingView() {
        androidx.recyclerview.widget.r layoutManager;
        View findSnapView;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (findSnapView = findSnapView(layoutManager)) == null) {
            return;
        }
        int[] calculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, findSnapView);
        int i2 = calculateDistanceToFinalSnap[0];
        if (i2 == 0 && calculateDistanceToFinalSnap[1] == 0) {
            return;
        }
        this.mRecyclerView.smoothScrollBy(i2, calculateDistanceToFinalSnap[1]);
    }
}
