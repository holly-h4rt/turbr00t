package com.google.android.material.listitem;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListItemViewHolder extends y {
    private final ListItemLayout listItemLayout;

    public ListItemViewHolder(View view) {
        super(view);
        this.listItemLayout = findListItemLayout();
    }

    private ListItemLayout findListItemLayout() {
        View view = this.itemView;
        if (view instanceof ListItemLayout) {
            return (ListItemLayout) view;
        }
        if (view instanceof ViewGroup) {
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ((ViewGroup) this.itemView).getChildAt(i2);
                if (childAt instanceof ListItemLayout) {
                    return (ListItemLayout) childAt;
                }
            }
        }
        jk.m6318("Didn't find ListItemLayout in root itemView or among itemView's children.");
        return null;
    }

    public void bind() {
        bind(getBindingAdapterPosition(), getBindingAdapter().getItemCount());
    }

    public void bind(int i2) {
        this.listItemLayout.updateAppearance(i2);
    }

    public void bind(int i2, int i3) {
        if (i2 == -1 || i3 == 0) {
            return;
        }
        this.listItemLayout.updateAppearance(i2, i3);
    }
}
