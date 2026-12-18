package acr.browser.lightning.view;

import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import i.m31;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SimpleItemTouchHelperCallback extends m31 {
    public static final float ALPHA_FULL = 1.0f;
    private final ItemTouchHelperAdapter mAdapter;

    public SimpleItemTouchHelperCallback(ItemTouchHelperAdapter itemTouchHelperAdapter) {
        this.mAdapter = itemTouchHelperAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.m31
    public void clearView(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        super.clearView(recyclerView, yVar);
        yVar.itemView.setAlpha(1.0f);
        if (yVar instanceof ItemTouchHelperViewHolder) {
            ((ItemTouchHelperViewHolder) yVar).onItemClear();
        }
        this.mAdapter.onItemClear(yVar.getAdapterPosition());
    }

    @Override // i.m31
    public int getMovementFlags(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar) {
        return !this.mAdapter.isMovable(yVar.getAdapterPosition()) ? m31.makeMovementFlags(0, 0) : recyclerView.getLayoutManager() instanceof GridLayoutManager ? m31.makeMovementFlags(15, 0) : m31.makeMovementFlags(3, 48);
    }

    @Override // i.m31
    public boolean isItemViewSwipeEnabled() {
        return this.mAdapter.isItemViewSwipeEnabled();
    }

    @Override // i.m31
    public boolean isLongPressDragEnabled() {
        return this.mAdapter.isLongPressDragEnabled();
    }

    @Override // i.m31
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, float f, float f2, int i2, boolean z) {
        if (i2 == 1) {
            yVar.itemView.setAlpha(1.0f - (Math.abs(f) / yVar.itemView.getWidth()));
            yVar.itemView.setTranslationX(f);
        } else {
            if (i2 == 2 && z) {
                this.mAdapter.onItemDragMoved(yVar.getAdapterPosition(), f, f2);
            }
            super.onChildDraw(canvas, recyclerView, yVar, f, f2, i2, z);
        }
    }

    @Override // i.m31
    public boolean onMove(RecyclerView recyclerView, androidx.recyclerview.widget.y yVar, androidx.recyclerview.widget.y yVar2) {
        if (yVar.getItemViewType() != yVar2.getItemViewType()) {
            return false;
        }
        return this.mAdapter.onItemMove(yVar.getAdapterPosition(), yVar2.getAdapterPosition());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.m31
    public void onSelectedChanged(androidx.recyclerview.widget.y yVar, int i2) {
        super.onSelectedChanged(yVar, i2);
        if (i2 == 0) {
            this.mAdapter.onItemIdle();
            return;
        }
        if (i2 == 2 && yVar != 0) {
            this.mAdapter.onItemDragStarted(yVar.getAdapterPosition());
        }
        if (yVar instanceof ItemTouchHelperViewHolder) {
            ((ItemTouchHelperViewHolder) yVar).onItemSelected();
        }
    }

    @Override // i.m31
    public void onSwiped(androidx.recyclerview.widget.y yVar, int i2) {
        this.mAdapter.onItemDismiss(yVar.getAdapterPosition());
    }
}
