package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import i.a1;
import i.f1;
import i.y0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class ClickActionDelegate extends y0 {
    private final a1 clickAction;

    public ClickActionDelegate(Context context, int i2) {
        this.clickAction = new a1(16, context.getString(i2));
    }

    @Override // i.y0
    public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
        super.onInitializeAccessibilityNodeInfo(view, f1Var);
        f1Var.m5242(this.clickAction);
    }
}
