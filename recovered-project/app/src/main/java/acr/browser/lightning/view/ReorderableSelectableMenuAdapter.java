package acr.browser.lightning.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;
import i.r60;
import i.zw1;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ReorderableSelectableMenuAdapter extends androidx.recyclerview.widget.m implements ItemTouchHelperAdapter {
    private final boolean darkTheme;
    private final List<IDMMenuItem> mValues;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ViewHolder extends androidx.recyclerview.widget.y implements ItemTouchHelperViewHolder {
        public CardView contentView;
        public CheckBox selection;

        public ViewHolder(View view) {
            super(view);
            this.contentView = (CardView) view.findViewById(R.id.contentView);
            this.selection = (CheckBox) view.findViewById(R.id.selection);
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperViewHolder
        public void onItemClear() {
            this.contentView.setForeground(null);
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperViewHolder
        public void onItemSelected() {
            CardView cardView = this.contentView;
            cardView.setForeground(ContextCompat.getDrawable(cardView.getContext(), ReorderableSelectableMenuAdapter.this.darkTheme ? R.color.selection_overlay_dark : R.color.selection_overlay_light));
        }
    }

    public ReorderableSelectableMenuAdapter(List<IDMMenuItem> list, boolean z) {
        this.mValues = list;
        this.darkTheme = z;
    }

    public /* synthetic */ void lambda$onCreateViewHolder$0(ViewHolder viewHolder, View view) {
        int adapterPosition = viewHolder.getAdapterPosition();
        this.mValues.get(adapterPosition).setSelected(!r3.isSelected());
        notifyItemChanged(adapterPosition);
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ void m2056(ReorderableSelectableMenuAdapter reorderableSelectableMenuAdapter, ViewHolder viewHolder, View view) {
        reorderableSelectableMenuAdapter.lambda$onCreateViewHolder$0(viewHolder, view);
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemCount() {
        return this.mValues.size();
    }

    public List<IDMMenuItem> getItems() {
        return this.mValues;
    }

    public boolean hasSelection() {
        Iterator<IDMMenuItem> it = this.mValues.iterator();
        while (it.hasNext()) {
            if (it.next().isSelected()) {
                return true;
            }
        }
        return false;
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public boolean isLongPressDragEnabled() {
        return true;
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public boolean isMovable(int i2) {
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public void onBindViewHolder(ViewHolder viewHolder, int i2) {
        IDMMenuItem iDMMenuItem = this.mValues.get(i2);
        viewHolder.selection.setChecked(iDMMenuItem.isSelected());
        viewHolder.selection.setText(iDMMenuItem.getTitleForSelectionWindow());
    }

    @Override // androidx.recyclerview.widget.m
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        ViewHolder viewHolder = new ViewHolder(zw1.m10442(viewGroup, R.layout.row_settings_selection, viewGroup, false));
        viewHolder.itemView.setOnClickListener(new r60(27, this, viewHolder));
        return viewHolder;
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public void onItemDismiss(int i2) {
        this.mValues.remove(i2);
        notifyItemRemoved(i2);
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public void onItemIdle() {
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public boolean onItemMove(int i2, int i3) {
        IDMMenuItem iDMMenuItem = this.mValues.get(i2);
        IDMMenuItem iDMMenuItem2 = this.mValues.get(i3);
        int index = iDMMenuItem.getIndex();
        iDMMenuItem.setIndex(iDMMenuItem2.getIndex());
        iDMMenuItem2.setIndex(index);
        Collections.swap(this.mValues, i2, i3);
        notifyItemMoved(i2, i3);
        return true;
    }

    public void setOrder() {
        for (int i2 = 0; i2 < this.mValues.size(); i2++) {
            this.mValues.get(i2).setIndex(i2);
        }
    }
}
