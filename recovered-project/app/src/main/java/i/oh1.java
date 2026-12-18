package i;

import android.text.Editable;
import android.text.TextWatcher;
import com.rengwuxian.materialedittext.MaterialAutoCompleteTextView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class oh1 implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10730;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialAutoCompleteTextView f10731;

    public /* synthetic */ oh1(MaterialAutoCompleteTextView materialAutoCompleteTextView, int i2) {
        this.f10730 = i2;
        this.f10731 = materialAutoCompleteTextView;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m7666(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m7667(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m7668(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m7669(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        yq1 labelAnimator;
        yq1 labelAnimator2;
        int i2 = this.f10730;
        MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f10731;
        if (i2 == 0) {
            int i3 = MaterialAutoCompleteTextView.f2312;
            materialAutoCompleteTextView.m3264();
            if (!materialAutoCompleteTextView.f2347) {
                materialAutoCompleteTextView.setError(null);
            }
            materialAutoCompleteTextView.postInvalidate();
            return;
        }
        if (materialAutoCompleteTextView.f2331) {
            int length = editable.length();
            boolean z = materialAutoCompleteTextView.f2351;
            if (length == 0) {
                if (z) {
                    materialAutoCompleteTextView.f2351 = false;
                    labelAnimator2 = materialAutoCompleteTextView.getLabelAnimator();
                    labelAnimator2.m6474();
                    return;
                }
                return;
            }
            if (z) {
                return;
            }
            materialAutoCompleteTextView.f2351 = true;
            labelAnimator = materialAutoCompleteTextView.getLabelAnimator();
            labelAnimator.m6477(false);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
