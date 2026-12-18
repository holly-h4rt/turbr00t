package androidx.recyclerview.widget;

import android.database.Observable;
import android.os.Trace;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import i.hs2;
import i.jk;
import i.jw0;
import i.x22;
import i.y22;
import i.z22;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class m {
    private final y22 mObservable = new Observable();
    private boolean mHasStableIds = false;
    private x22 mStateRestorationPolicy = x22.f16037;

    public final void bindViewHolder(y yVar, int i2) {
        boolean z = yVar.mBindingAdapter == null;
        if (z) {
            yVar.mPosition = i2;
            if (hasStableIds()) {
                yVar.mItemId = getItemId(i2);
            }
            yVar.setFlags(1, 519);
            if (hs2.m5928()) {
                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(yVar.mItemViewType)));
            }
        }
        yVar.mBindingAdapter = this;
        if (RecyclerView.sDebugAssertionsEnabled) {
            if (yVar.itemView.getParent() == null && yVar.itemView.isAttachedToWindow() != yVar.isTmpDetached()) {
                throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + yVar.isTmpDetached() + ", attached to window: " + yVar.itemView.isAttachedToWindow() + ", holder: " + yVar);
            }
            if (yVar.itemView.getParent() == null && yVar.itemView.isAttachedToWindow()) {
                jw0.m6364(yVar, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                return;
            }
        }
        onBindViewHolder(yVar, i2, yVar.getUnmodifiedPayloads());
        if (z) {
            yVar.clearPayload();
            ViewGroup.LayoutParams layoutParams = yVar.itemView.getLayoutParams();
            if (layoutParams instanceof RecyclerView.LayoutParams) {
                ((RecyclerView.LayoutParams) layoutParams).mInsetsDirty = true;
            }
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int ordinal = this.mStateRestorationPolicy.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                return false;
            }
        } else if (getItemCount() <= 0) {
            return false;
        }
        return true;
    }

    public final y createViewHolder(ViewGroup viewGroup, int i2) {
        try {
            if (hs2.m5928()) {
                Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(i2)));
            }
            y onCreateViewHolder = onCreateViewHolder(viewGroup, i2);
            if (onCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            onCreateViewHolder.mItemViewType = i2;
            return onCreateViewHolder;
        } finally {
            Trace.endSection();
        }
    }

    public int findRelativeAdapterPositionIn(m mVar, y yVar, int i2) {
        if (mVar != this) {
            return -1;
        }
        return i2;
    }

    public abstract int getItemCount();

    public long getItemId(int i2) {
        return -1L;
    }

    public int getItemViewType(int i2) {
        return 0;
    }

    public final x22 getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.m10029();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.m10028();
    }

    public final void notifyItemChanged(int i2) {
        this.mObservable.m10026(i2, 1, null);
    }

    public final void notifyItemChanged(int i2, Object obj) {
        this.mObservable.m10026(i2, 1, obj);
    }

    public final void notifyItemInserted(int i2) {
        this.mObservable.m10024(i2, 1);
    }

    public final void notifyItemMoved(int i2, int i3) {
        this.mObservable.m10030(i2, i3);
    }

    public final void notifyItemRangeChanged(int i2, int i3) {
        this.mObservable.m10026(i2, i3, null);
    }

    public final void notifyItemRangeChanged(int i2, int i3, Object obj) {
        this.mObservable.m10026(i2, i3, obj);
    }

    public final void notifyItemRangeInserted(int i2, int i3) {
        this.mObservable.m10024(i2, i3);
    }

    public final void notifyItemRangeRemoved(int i2, int i3) {
        this.mObservable.m10025(i2, i3);
    }

    public final void notifyItemRemoved(int i2) {
        this.mObservable.m10025(i2, 1);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(y yVar, int i2);

    public void onBindViewHolder(y yVar, int i2, List<Object> list) {
        onBindViewHolder(yVar, i2);
    }

    public abstract y onCreateViewHolder(ViewGroup viewGroup, int i2);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(y yVar) {
        return false;
    }

    public void onViewAttachedToWindow(y yVar) {
    }

    public void onViewDetachedFromWindow(y yVar) {
    }

    public void onViewRecycled(y yVar) {
    }

    public void registerAdapterDataObserver(z22 z22Var) {
        this.mObservable.registerObserver(z22Var);
    }

    public void setHasStableIds(boolean z) {
        if (hasObservers()) {
            jk.m6318("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.mHasStableIds = z;
        }
    }

    public void setStateRestorationPolicy(x22 x22Var) {
        this.mStateRestorationPolicy = x22Var;
        this.mObservable.m10027();
    }

    public void unregisterAdapterDataObserver(z22 z22Var) {
        this.mObservable.unregisterObserver(z22Var);
    }
}
