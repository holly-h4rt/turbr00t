package i;

import android.text.Editable;
import android.text.TextWatcher;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class ti1 implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14121;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f14122;

    public /* synthetic */ ti1(MaterialEditText materialEditText, int i2) {
        this.f14121 = i2;
        this.f14122 = materialEditText;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m9333(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m9334(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m9335(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m9336(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m9337(Editable editable) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m9338(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        boolean z3;
        yq1 labelAnimator;
        boolean z4;
        yq1 labelAnimator2;
        int i2 = this.f14121;
        MaterialEditText materialEditText = this.f14122;
        if (i2 != 0) {
            if (i2 == 1) {
                materialEditText.m3286();
                z = materialEditText.autoValidate;
                if (z) {
                    materialEditText.validate();
                } else {
                    materialEditText.setError(null);
                }
                materialEditText.postInvalidate();
                return;
            }
            z2 = materialEditText.floatingLabelEnabled;
            if (z2) {
                if (editable.length() == 0) {
                    z4 = materialEditText.floatingLabelShown;
                    if (z4) {
                        materialEditText.floatingLabelShown = false;
                        labelAnimator2 = materialEditText.getLabelAnimator();
                        labelAnimator2.m6474();
                        return;
                    }
                    return;
                }
                z3 = materialEditText.floatingLabelShown;
                if (z3) {
                    return;
                }
                materialEditText.floatingLabelShown = true;
                labelAnimator = materialEditText.getLabelAnimator();
                labelAnimator.m6477(false);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        if (this.f14121 == 0) {
            this.f14122.highlightExtension();
        }
    }
}
