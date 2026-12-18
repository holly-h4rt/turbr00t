package com.aspsine.multithreaddownload.core;

import i.d43;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class ObjectCrudInfo {
    private boolean selected;

    public abstract long getId();

    public abstract CharSequence getName();

    public String getNameForComparison() {
        return d43.m4429(getName());
    }

    public abstract boolean isMatch(Pattern pattern);

    public boolean isSelected() {
        return this.selected;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }
}
