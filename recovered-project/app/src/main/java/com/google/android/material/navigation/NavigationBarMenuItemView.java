package com.google.android.material.navigation;

import android.graphics.drawable.Drawable;
import i.jl1;
import i.zk1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface NavigationBarMenuItemView extends jl1 {
    @Override // i.jl1
    /* synthetic */ zk1 getItemData();

    @Override // i.jl1
    /* synthetic */ void initialize(zk1 zk1Var, int i2);

    boolean isExpanded();

    boolean isOnlyVisibleWhenExpanded();

    /* synthetic */ boolean prefersCondensedTitle();

    /* synthetic */ void setCheckable(boolean z);

    /* synthetic */ void setChecked(boolean z);

    /* synthetic */ void setEnabled(boolean z);

    void setExpanded(boolean z);

    /* synthetic */ void setIcon(Drawable drawable);

    void setOnlyShowWhenExpanded(boolean z);

    /* synthetic */ void setShortcut(boolean z, char c);

    /* synthetic */ void setTitle(CharSequence charSequence);

    /* synthetic */ boolean showsIcon();
}
