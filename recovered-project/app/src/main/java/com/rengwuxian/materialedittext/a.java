package com.rengwuxian.materialedittext;

import android.view.View;
import i.yq1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class a implements View.OnFocusChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2444;

    public a(MaterialEditText materialEditText) {
        this.f2444 = materialEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        yq1 labelFocusAnimator;
        MaterialEditText materialEditText = this.f2444;
        z2 = materialEditText.floatingLabelEnabled;
        if (z2) {
            z4 = materialEditText.highlightFloatingLabel;
            if (z4) {
                labelFocusAnimator = materialEditText.getLabelFocusAnimator();
                if (z) {
                    labelFocusAnimator.m6477(false);
                } else {
                    labelFocusAnimator.m6474();
                }
            }
        }
        z3 = materialEditText.validateOnFocusLost;
        if (z3 && !z) {
            materialEditText.validate();
        }
        View.OnFocusChangeListener onFocusChangeListener = materialEditText.outerFocusChangeListener;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
    }
}
