package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class ff2 extends androidx.recyclerview.widget.n {
    private static final boolean DEBUG = false;
    private static final String TAG = "SimpleItemAnimator";
    boolean mSupportsChangeAnimations = true;

    public abstract boolean animateAdd(androidx.recyclerview.widget.y yVar);

    @Override // androidx.recyclerview.widget.n
    public boolean animateAppearance(androidx.recyclerview.widget.y yVar, f32 f32Var, f32 f32Var2) {
        int i2;
        int i3;
        return (f32Var == null || ((i2 = f32Var.f5358) == (i3 = f32Var2.f5358) && f32Var.f5357 == f32Var2.f5357)) ? animateAdd(yVar) : animateMove(yVar, i2, f32Var.f5357, i3, f32Var2.f5357);
    }

    public abstract boolean animateChange(androidx.recyclerview.widget.y yVar, androidx.recyclerview.widget.y yVar2, int i2, int i3, int i4, int i5);

    @Override // androidx.recyclerview.widget.n
    public boolean animateChange(androidx.recyclerview.widget.y yVar, androidx.recyclerview.widget.y yVar2, f32 f32Var, f32 f32Var2) {
        int i2;
        int i3 = f32Var.f5358;
        int i4 = f32Var.f5357;
        if (yVar2.shouldIgnore()) {
            i2 = f32Var.f5358;
        } else {
            i2 = f32Var2.f5358;
            f32Var = f32Var2;
        }
        return animateChange(yVar, yVar2, i3, i4, i2, f32Var.f5357);
    }

    @Override // androidx.recyclerview.widget.n
    public boolean animateDisappearance(androidx.recyclerview.widget.y yVar, f32 f32Var, f32 f32Var2) {
        int i2;
        int i3;
        int i4 = f32Var.f5358;
        int i5 = f32Var.f5357;
        View view = yVar.itemView;
        if (f32Var2 == null) {
            i3 = view.getLeft();
            i2 = view.getTop();
        } else {
            int i6 = f32Var2.f5358;
            i2 = f32Var2.f5357;
            i3 = i6;
        }
        if (yVar.isRemoved() || (i4 == i3 && i5 == i2)) {
            return animateRemove(yVar);
        }
        view.layout(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
        return animateMove(yVar, i4, i5, i3, i2);
    }

    public abstract boolean animateMove(androidx.recyclerview.widget.y yVar, int i2, int i3, int i4, int i5);

    @Override // androidx.recyclerview.widget.n
    public boolean animatePersistence(androidx.recyclerview.widget.y yVar, f32 f32Var, f32 f32Var2) {
        int i2 = f32Var.f5358;
        int i3 = f32Var2.f5358;
        if (i2 != i3 || f32Var.f5357 != f32Var2.f5357) {
            return animateMove(yVar, i2, f32Var.f5357, i3, f32Var2.f5357);
        }
        dispatchMoveFinished(yVar);
        return false;
    }

    public abstract boolean animateRemove(androidx.recyclerview.widget.y yVar);

    @Override // androidx.recyclerview.widget.n
    public boolean canReuseUpdatedViewHolder(androidx.recyclerview.widget.y yVar) {
        return !this.mSupportsChangeAnimations || yVar.isInvalid();
    }

    public final void dispatchAddFinished(androidx.recyclerview.widget.y yVar) {
        onAddFinished(yVar);
        dispatchAnimationFinished(yVar);
    }

    public final void dispatchAddStarting(androidx.recyclerview.widget.y yVar) {
        onAddStarting(yVar);
    }

    public final void dispatchChangeFinished(androidx.recyclerview.widget.y yVar, boolean z) {
        onChangeFinished(yVar, z);
        dispatchAnimationFinished(yVar);
    }

    public final void dispatchChangeStarting(androidx.recyclerview.widget.y yVar, boolean z) {
        onChangeStarting(yVar, z);
    }

    public final void dispatchMoveFinished(androidx.recyclerview.widget.y yVar) {
        onMoveFinished(yVar);
        dispatchAnimationFinished(yVar);
    }

    public final void dispatchMoveStarting(androidx.recyclerview.widget.y yVar) {
        onMoveStarting(yVar);
    }

    public final void dispatchRemoveFinished(androidx.recyclerview.widget.y yVar) {
        onRemoveFinished(yVar);
        dispatchAnimationFinished(yVar);
    }

    public final void dispatchRemoveStarting(androidx.recyclerview.widget.y yVar) {
        onRemoveStarting(yVar);
    }

    public boolean getSupportsChangeAnimations() {
        return this.mSupportsChangeAnimations;
    }

    public void onAddFinished(androidx.recyclerview.widget.y yVar) {
    }

    public void onAddStarting(androidx.recyclerview.widget.y yVar) {
    }

    public void onChangeFinished(androidx.recyclerview.widget.y yVar, boolean z) {
    }

    public void onChangeStarting(androidx.recyclerview.widget.y yVar, boolean z) {
    }

    public void onMoveFinished(androidx.recyclerview.widget.y yVar) {
    }

    public void onMoveStarting(androidx.recyclerview.widget.y yVar) {
    }

    public void onRemoveFinished(androidx.recyclerview.widget.y yVar) {
    }

    public void onRemoveStarting(androidx.recyclerview.widget.y yVar) {
    }

    public void setSupportsChangeAnimations(boolean z) {
        this.mSupportsChangeAnimations = z;
    }
}
