package androidx.recyclerview.widget;

import android.view.View;
import i.d32;
import i.e32;
import i.f32;
import i.mw;
import i.r32;
import i.w22;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class n {
    public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
    public static final int FLAG_CHANGED = 2;
    public static final int FLAG_INVALIDATED = 4;
    public static final int FLAG_MOVED = 2048;
    public static final int FLAG_REMOVED = 8;
    private e32 mListener = null;
    private ArrayList<d32> mFinishedListeners = new ArrayList<>();
    private long mAddDuration = 120;
    private long mRemoveDuration = 120;
    private long mMoveDuration = 250;
    private long mChangeDuration = 250;

    public static int buildAdapterChangeFlagsForAnimations(y yVar) {
        int i2 = yVar.mFlags;
        int i3 = i2 & 14;
        if (yVar.isInvalid()) {
            return 4;
        }
        if ((i2 & 4) != 0) {
            return i3;
        }
        int oldPosition = yVar.getOldPosition();
        int absoluteAdapterPosition = yVar.getAbsoluteAdapterPosition();
        return (oldPosition == -1 || absoluteAdapterPosition == -1 || oldPosition == absoluteAdapterPosition) ? i3 : i3 | 2048;
    }

    public abstract boolean animateAppearance(y yVar, f32 f32Var, f32 f32Var2);

    public abstract boolean animateChange(y yVar, y yVar2, f32 f32Var, f32 f32Var2);

    public abstract boolean animateDisappearance(y yVar, f32 f32Var, f32 f32Var2);

    public abstract boolean animatePersistence(y yVar, f32 f32Var, f32 f32Var2);

    public abstract boolean canReuseUpdatedViewHolder(y yVar);

    public boolean canReuseUpdatedViewHolder(y yVar, List<Object> list) {
        return canReuseUpdatedViewHolder(yVar);
    }

    public final void dispatchAnimationFinished(y yVar) {
        onAnimationFinished(yVar);
        e32 e32Var = this.mListener;
        if (e32Var != null) {
            RecyclerView recyclerView = ((w22) e32Var).f15532;
            yVar.setIsRecyclable(true);
            if (yVar.mShadowedHolder != null && yVar.mShadowingHolder == null) {
                yVar.mShadowedHolder = null;
            }
            yVar.mShadowingHolder = null;
            if (yVar.shouldBeKeptAsChild() || recyclerView.removeAnimatingView(yVar.itemView) || !yVar.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(yVar.itemView, false);
        }
    }

    public final void dispatchAnimationStarted(y yVar) {
        onAnimationStarted(yVar);
    }

    public final void dispatchAnimationsFinished() {
        int size = this.mFinishedListeners.size();
        ArrayList<d32> arrayList = this.mFinishedListeners;
        if (size <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            mw.m7332();
        }
    }

    public abstract void endAnimation(y yVar);

    public abstract void endAnimations();

    public long getAddDuration() {
        return this.mAddDuration;
    }

    public long getChangeDuration() {
        return this.mChangeDuration;
    }

    public long getMoveDuration() {
        return this.mMoveDuration;
    }

    public long getRemoveDuration() {
        return this.mRemoveDuration;
    }

    public abstract boolean isRunning();

    public final boolean isRunning(d32 d32Var) {
        boolean isRunning = isRunning();
        if (d32Var != null) {
            if (isRunning) {
                this.mFinishedListeners.add(d32Var);
            } else {
                d32Var.m4199();
            }
        }
        return isRunning;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.f32] */
    public f32 obtainHolderInfo() {
        return new Object();
    }

    public void onAnimationFinished(y yVar) {
    }

    public void onAnimationStarted(y yVar) {
    }

    public f32 recordPostLayoutInformation(r32 r32Var, y yVar) {
        f32 obtainHolderInfo = obtainHolderInfo();
        obtainHolderInfo.getClass();
        View view = yVar.itemView;
        obtainHolderInfo.f5358 = view.getLeft();
        obtainHolderInfo.f5357 = view.getTop();
        view.getRight();
        view.getBottom();
        return obtainHolderInfo;
    }

    public f32 recordPreLayoutInformation(r32 r32Var, y yVar, int i2, List<Object> list) {
        f32 obtainHolderInfo = obtainHolderInfo();
        obtainHolderInfo.getClass();
        View view = yVar.itemView;
        obtainHolderInfo.f5358 = view.getLeft();
        obtainHolderInfo.f5357 = view.getTop();
        view.getRight();
        view.getBottom();
        return obtainHolderInfo;
    }

    public abstract void runPendingAnimations();

    public void setAddDuration(long j) {
        this.mAddDuration = j;
    }

    public void setChangeDuration(long j) {
        this.mChangeDuration = j;
    }

    public void setListener(e32 e32Var) {
        this.mListener = e32Var;
    }

    public void setMoveDuration(long j) {
        this.mMoveDuration = j;
    }

    public void setRemoveDuration(long j) {
        this.mRemoveDuration = j;
    }
}
