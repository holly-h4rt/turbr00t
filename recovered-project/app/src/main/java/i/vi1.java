package i;

import android.text.Editable;
import android.text.TextWatcher;
import com.rengwuxian.materialedittext.MaterialMultiAutoCompleteTextView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class vi1 implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15266;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialMultiAutoCompleteTextView f15267;

    public /* synthetic */ vi1(MaterialMultiAutoCompleteTextView materialMultiAutoCompleteTextView, int i2) {
        this.f15266 = i2;
        this.f15267 = materialMultiAutoCompleteTextView;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m9698(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m9699(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m9700(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m9701(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = this.f15266;
        MaterialMultiAutoCompleteTextView materialMultiAutoCompleteTextView = this.f15267;
        if (i2 == 0) {
            int i3 = MaterialMultiAutoCompleteTextView.f2377;
            materialMultiAutoCompleteTextView.m3299();
            if (!materialMultiAutoCompleteTextView.f2412) {
                materialMultiAutoCompleteTextView.setError(null);
            }
            materialMultiAutoCompleteTextView.postInvalidate();
            return;
        }
        if (materialMultiAutoCompleteTextView.f2396) {
            int length = editable.length();
            boolean z = materialMultiAutoCompleteTextView.f2416;
            if (length == 0) {
                if (z) {
                    materialMultiAutoCompleteTextView.f2416 = false;
                    MaterialMultiAutoCompleteTextView.m3289(materialMultiAutoCompleteTextView).m6474();
                    return;
                }
                return;
            }
            if (z) {
                return;
            }
            materialMultiAutoCompleteTextView.f2416 = true;
            MaterialMultiAutoCompleteTextView.m3289(materialMultiAutoCompleteTextView).m6477(false);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
