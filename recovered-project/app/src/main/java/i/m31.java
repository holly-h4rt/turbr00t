package i;

import android.graphics.Canvas;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.turbr00t.idm.R;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class m31 {
    private static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;
    public static final int DEFAULT_DRAG_ANIMATION_DURATION = 200;
    public static final int DEFAULT_SWIPE_ANIMATION_DURATION = 250;
    private static final long DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS = 2000;
    static final int RELATIVE_DIR_FLAGS = 3158064;
    private static final Interpolator sDragScrollInterpolator = new l31(0);
    private static final Interpolator sDragViewScrollCapInterpolator = new l31(1);
    private int mCachedMaxScrollSpeed = -1;

    public static int convertToRelativeDirection(int i2, int i3) {
        int i4 = ABS_HORIZONTAL_DIR_FLAGS & i2;
        if (i4 == 0) {
            return i2;
        }
        int i5 = i2 & (~i4);
        if (i3 != 0) {
            int i6 = i4 << 1;
            i5 |= 1052688 & i6;
            i4 = i6 & 526344;
        }
        return i5 | (i4 << 2);
    }

    public static r31 getDefaultUIUtil() {
        return p12.f11459;
    }

    public static int makeFlag(int i2, int i3) {
        return i3 << (i2 << 3);
    }

    public static int makeMovementFlags(int i2, int i3) {
        return makeFlag(2, i2) | makeFlag(1, i3) | makeFlag(0, i3 | i2);
    }

    public boolean canDropOver(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, androidx.recyclerview.widget.y yVar2) {
        return true;
    }

    public androidx.recyclerview.widget.y chooseDropTarget(androidx.recyclerview.widget.y yVar, List<androidx.recyclerview.widget.y> list, int i2, int i3) {
        int bottom;
        int abs;
        int top;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        int width = yVar.itemView.getWidth() + i2;
        int height = yVar.itemView.getHeight() + i3;
        int left2 = i2 - yVar.itemView.getLeft();
        int top2 = i3 - yVar.itemView.getTop();
        int size = list.size();
        androidx.recyclerview.widget.y yVar2 = null;
        int i4 = -1;
        for (int i5 = 0; i5 < size; i5++) {
            androidx.recyclerview.widget.y yVar3 = list.get(i5);
            if (left2 > 0 && (right = yVar3.itemView.getRight() - width) < 0 && yVar3.itemView.getRight() > yVar.itemView.getRight() && (abs4 = Math.abs(right)) > i4) {
                yVar2 = yVar3;
                i4 = abs4;
            }
            if (left2 < 0 && (left = yVar3.itemView.getLeft() - i2) > 0 && yVar3.itemView.getLeft() < yVar.itemView.getLeft() && (abs3 = Math.abs(left)) > i4) {
                yVar2 = yVar3;
                i4 = abs3;
            }
            if (top2 < 0 && (top = yVar3.itemView.getTop() - i3) > 0 && yVar3.itemView.getTop() < yVar.itemView.getTop() && (abs2 = Math.abs(top)) > i4) {
                yVar2 = yVar3;
                i4 = abs2;
            }
            if (top2 > 0 && (bottom = yVar3.itemView.getBottom() - height) < 0 && yVar3.itemView.getBottom() > yVar.itemView.getBottom() && (abs = Math.abs(bottom)) > i4) {
                yVar2 = yVar3;
                i4 = abs;
            }
        }
        return yVar2;
    }

    public void clearView(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        View view = yVar.itemView;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float floatValue = ((Float) tag).floatValue();
            u53 u53Var = i63.f7043;
            z53.m10318(view, floatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public int convertToAbsoluteDirection(int i2, int i3) {
        int i4 = RELATIVE_DIR_FLAGS & i2;
        if (i4 == 0) {
            return i2;
        }
        int i5 = i2 & (~i4);
        if (i3 != 0) {
            int i6 = i4 >> 1;
            i5 |= 526344 & i6;
            i4 = i6 & 1052688;
        }
        return i5 | (i4 >> 2);
    }

    public final int getAbsoluteMovementFlags(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        return convertToAbsoluteDirection(getMovementFlags(recyclerView, yVar), recyclerView.getLayoutDirection());
    }

    public long getAnimationDuration(RecyclerView recyclerView, int i2, float f, float f2) {
        androidx.recyclerview.widget.n itemAnimator = recyclerView.getItemAnimator();
        return itemAnimator == null ? i2 == 8 ? 200L : 250L : i2 == 8 ? itemAnimator.getMoveDuration() : itemAnimator.getRemoveDuration();
    }

    public int getBoundingBoxMargin() {
        return 0;
    }

    public float getMoveThreshold(androidx.recyclerview.widget.y yVar) {
        return 0.5f;
    }

    public abstract int getMovementFlags(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar);

    public float getSwipeEscapeVelocity(float f) {
        return f;
    }

    public float getSwipeThreshold(androidx.recyclerview.widget.y yVar) {
        return 0.5f;
    }

    public float getSwipeVelocityThreshold(float f) {
        return f;
    }

    public boolean hasDragFlag(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        return (getAbsoluteMovementFlags(recyclerView, yVar) & 16711680) != 0;
    }

    public boolean hasSwipeFlag(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        return (getAbsoluteMovementFlags(recyclerView, yVar) & 65280) != 0;
    }

    public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i2, int i3, int i4, long j) {
        int i5 = this.mCachedMaxScrollSpeed;
        if (i5 == -1) {
            i5 = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            this.mCachedMaxScrollSpeed = i5;
        }
        int interpolation = (int) (sDragScrollInterpolator.getInterpolation(j <= DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS ? ((float) j) / 2000.0f : 1.0f) * ((int) (sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i3) * 1.0f) / i2)) * ((int) Math.signum(i3)) * i5)));
        return interpolation == 0 ? i3 > 0 ? 1 : -1 : interpolation;
    }

    public boolean isItemViewSwipeEnabled() {
        return true;
    }

    public boolean isLongPressDragEnabled() {
        return true;
    }

    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, float f, float f2, int i2, boolean z) {
        View view = yVar.itemView;
        if (z && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            u53 u53Var = i63.f7043;
            Float valueOf = Float.valueOf(z53.m10321(view));
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = recyclerView.getChildAt(i3);
                if (childAt != view) {
                    u53 u53Var2 = i63.f7043;
                    float m10321 = z53.m10321(childAt);
                    if (m10321 > f3) {
                        f3 = m10321;
                    }
                }
            }
            z53.m10318(view, f3 + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, valueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, float f, float f2, int i2, boolean z) {
        View view = yVar.itemView;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, List<k31> list, int i2, float f, float f2) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            k31 k31Var = list.get(i3);
            androidx.recyclerview.widget.y yVar2 = k31Var.f8155;
            float f3 = k31Var.f8163;
            float f4 = k31Var.f8164;
            k31Var.f8158 = f3 == f4 ? yVar2.itemView.getTranslationX() : f30.m5282(f4, f3, k31Var.f8149, f3);
            float f5 = k31Var.f8162;
            float f6 = k31Var.f8157;
            k31Var.f8159 = f5 == f6 ? yVar2.itemView.getTranslationY() : f30.m5282(f6, f5, k31Var.f8149, f5);
            int save = canvas.save();
            onChildDraw(canvas, recyclerView, k31Var.f8155, k31Var.f8158, k31Var.f8159, k31Var.f8156, false);
            canvas.restoreToCount(save);
        }
        if (yVar != null) {
            int save2 = canvas.save();
            onChildDraw(canvas, recyclerView, yVar, f, f2, i2, true);
            canvas.restoreToCount(save2);
        }
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, List<k31> list, int i2, float f, float f2) {
        int size = list.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            k31 k31Var = list.get(i3);
            int save = canvas.save();
            onChildDrawOver(canvas, recyclerView, k31Var.f8155, k31Var.f8158, k31Var.f8159, k31Var.f8156, false);
            canvas.restoreToCount(save);
        }
        if (yVar != null) {
            int save2 = canvas.save();
            onChildDrawOver(canvas, recyclerView, yVar, f, f2, i2, true);
            canvas.restoreToCount(save2);
        }
        for (int i4 = size - 1; i4 >= 0; i4--) {
            k31 k31Var2 = list.get(i4);
            if (!k31Var2.f8152) {
                z = true;
            } else if (!k31Var2.f8161) {
                list.remove(i4);
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public abstract boolean onMove(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, androidx.recyclerview.widget.y yVar2);

    /* JADX WARN: Multi-variable type inference failed */
    public void onMoved(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, int i2, androidx.recyclerview.widget.y yVar2, int i3, int i4, int i5) {
        androidx.recyclerview.widget.r layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof p31) {
            ((p31) layoutManager).prepareForDrop(yVar.itemView, yVar2.itemView, i4, i5);
            return;
        }
        if (layoutManager.canScrollHorizontally()) {
            if (layoutManager.getDecoratedLeft(yVar2.itemView) <= recyclerView.getPaddingLeft()) {
                recyclerView.scrollToPosition(i3);
            }
            if (layoutManager.getDecoratedRight(yVar2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                recyclerView.scrollToPosition(i3);
            }
        }
        if (layoutManager.canScrollVertically()) {
            if (layoutManager.getDecoratedTop(yVar2.itemView) <= recyclerView.getPaddingTop()) {
                recyclerView.scrollToPosition(i3);
            }
            if (layoutManager.getDecoratedBottom(yVar2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                recyclerView.scrollToPosition(i3);
            }
        }
    }

    public void onSelectedChanged(androidx.recyclerview.widget.y yVar, int i2) {
    }

    public abstract void onSwiped(androidx.recyclerview.widget.y yVar, int i2);
}
