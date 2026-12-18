package com.google.android.material.carousel;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.v;
import androidx.recyclerview.widget.w;
import i.q32;
import i.r32;
import i.yf2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class CarouselSnapHelper extends yf2 {
    private static final float HORIZONTAL_SNAP_SPEED = 100.0f;
    private static final float VERTICAL_SNAP_SPEED = 50.0f;
    private final boolean disableFling;
    private RecyclerView recyclerView;

    public CarouselSnapHelper() {
        this(true);
    }

    public CarouselSnapHelper(boolean z) {
        this.disableFling = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] calculateDistanceToSnap(r rVar, View view, boolean z) {
        if (!(rVar instanceof CarouselLayoutManager)) {
            return new int[]{0, 0};
        }
        int distanceToFirstFocalKeyline = distanceToFirstFocalKeyline(view, (CarouselLayoutManager) rVar, z);
        return rVar.canScrollHorizontally() ? new int[]{distanceToFirstFocalKeyline, 0} : rVar.canScrollVertically() ? new int[]{0, distanceToFirstFocalKeyline} : new int[]{0, 0};
    }

    private int distanceToFirstFocalKeyline(View view, CarouselLayoutManager carouselLayoutManager, boolean z) {
        return carouselLayoutManager.getOffsetToScrollToPositionForSnap(carouselLayoutManager.getPosition(view), z);
    }

    private View findViewNearestFirstKeyline(r rVar) {
        int childCount = rVar.getChildCount();
        View view = null;
        if (childCount != 0 && (rVar instanceof CarouselLayoutManager)) {
            CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) rVar;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = rVar.getChildAt(i3);
                int abs = Math.abs(carouselLayoutManager.getOffsetToScrollToPositionForSnap(rVar.getPosition(childAt), false));
                if (abs < i2) {
                    view = childAt;
                    i2 = abs;
                }
            }
        }
        return view;
    }

    private boolean isForwardFling(r rVar, int i2, int i3) {
        if (rVar.canScrollHorizontally()) {
            if (i2 <= 0) {
                return false;
            }
        } else if (i3 <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean isReverseLayout(r rVar) {
        PointF computeScrollVectorForPosition;
        int itemCount = rVar.getItemCount();
        if (!(rVar instanceof q32) || (computeScrollVectorForPosition = ((q32) rVar).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f;
    }

    @Override // i.yf2
    public void attachToRecyclerView(RecyclerView recyclerView) {
        super.attachToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }

    @Override // i.yf2
    public int[] calculateDistanceToFinalSnap(r rVar, View view) {
        return calculateDistanceToSnap(rVar, view, false);
    }

    @Override // i.yf2
    public w createScroller(final r rVar) {
        if (rVar instanceof q32) {
            return new h(this.recyclerView.getContext()) { // from class: com.google.android.material.carousel.CarouselSnapHelper.1
                @Override // androidx.recyclerview.widget.h
                public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    float f;
                    float f2;
                    if (rVar.canScrollVertically()) {
                        f = displayMetrics.densityDpi;
                        f2 = CarouselSnapHelper.VERTICAL_SNAP_SPEED;
                    } else {
                        f = displayMetrics.densityDpi;
                        f2 = CarouselSnapHelper.HORIZONTAL_SNAP_SPEED;
                    }
                    return f2 / f;
                }

                @Override // androidx.recyclerview.widget.h, androidx.recyclerview.widget.w
                public void onTargetFound(View view, r32 r32Var, v vVar) {
                    if (CarouselSnapHelper.this.recyclerView != null) {
                        CarouselSnapHelper carouselSnapHelper = CarouselSnapHelper.this;
                        int[] calculateDistanceToSnap = carouselSnapHelper.calculateDistanceToSnap(carouselSnapHelper.recyclerView.getLayoutManager(), view, true);
                        int i2 = calculateDistanceToSnap[0];
                        int i3 = calculateDistanceToSnap[1];
                        int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i2), Math.abs(i3)));
                        if (calculateTimeForDeceleration > 0) {
                            vVar.m2545(i2, i3, this.mDecelerateInterpolator, calculateTimeForDeceleration);
                        }
                    }
                }
            };
        }
        return null;
    }

    @Override // i.yf2
    public View findSnapView(r rVar) {
        return findViewNearestFirstKeyline(rVar);
    }

    @Override // i.yf2
    public int findTargetSnapPosition(r rVar, int i2, int i3) {
        int itemCount;
        if (!this.disableFling || (itemCount = rVar.getItemCount()) == 0) {
            return -1;
        }
        int childCount = rVar.getChildCount();
        View view = null;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = rVar.getChildAt(i6);
            if (childAt != null) {
                int distanceToFirstFocalKeyline = distanceToFirstFocalKeyline(childAt, (CarouselLayoutManager) rVar, false);
                if (distanceToFirstFocalKeyline <= 0 && distanceToFirstFocalKeyline > i5) {
                    view = childAt;
                    i5 = distanceToFirstFocalKeyline;
                }
                if (distanceToFirstFocalKeyline >= 0 && distanceToFirstFocalKeyline < i4) {
                    view2 = childAt;
                    i4 = distanceToFirstFocalKeyline;
                }
            }
        }
        boolean isForwardFling = isForwardFling(rVar, i2, i3);
        if (!isForwardFling) {
            if (view != null) {
                return rVar.getPosition(view);
            }
            view = view2;
        } else if (view2 != null) {
            return rVar.getPosition(view2);
        }
        if (view == null) {
            return -1;
        }
        int position = rVar.getPosition(view) + (isReverseLayout(rVar) == isForwardFling ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }
}
