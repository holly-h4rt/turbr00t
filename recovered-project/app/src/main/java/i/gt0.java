package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class gt0 {
    private dt0 mType;
    private final ht0 mViewHolder;

    public gt0(View view) {
        this.mViewHolder = new ht0(this, view);
    }

    public static gt0 access$300(gt0 gt0Var, dt0 dt0Var) {
        gt0Var.mType = dt0Var;
        return gt0Var;
    }

    public final int getAdapterPosition() {
        int adapterPosition = this.mViewHolder.getAdapterPosition();
        if (adapterPosition == -1) {
            return adapterPosition;
        }
        dt0 dt0Var = this.mType;
        return (dt0Var == dt0.f4602 || dt0Var == dt0.f4603) ? adapterPosition - 1 : adapterPosition;
    }

    public View getItemView() {
        return this.mViewHolder.itemView;
    }
}
