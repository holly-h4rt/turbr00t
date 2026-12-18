package com.google.android.material.listitem;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface RevealableListItem {
    public static final int PRIMARY_ACTION_SWIPE_DIRECT = 2;
    public static final int PRIMARY_ACTION_SWIPE_DISABLED = 0;
    public static final int PRIMARY_ACTION_SWIPE_INDIRECT = 1;

    /* compiled from: RBMods */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface PrimaryActionSwipeMode {
    }

    /* compiled from: RBMods */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface RevealGravity {
    }

    int getIntrinsicWidth();

    int getPrimaryActionSwipeMode();

    void setPrimaryActionSwipeMode(int i2);

    void setRevealedWidth(int i2);
}
