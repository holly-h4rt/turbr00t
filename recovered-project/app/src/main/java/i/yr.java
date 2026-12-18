package i;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.rengwuxian.materialedittext.MaterialAutoCompleteTextView;
import com.rengwuxian.materialedittext.MaterialMultiAutoCompleteTextView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class yr implements View.OnFocusChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16941;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f16942;

    public /* synthetic */ yr(Object obj, int i2) {
        this.f16941 = i2;
        this.f16942 = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        View.OnFocusChangeListener onFocusChangeListener;
        yq1 labelFocusAnimator;
        int i2 = this.f16941;
        Object obj = this.f16942;
        if (i2 == 0) {
            bs bsVar = (bs) obj;
            if (z) {
                ((InputMethodManager) bsVar.getActivity().getSystemService("input_method")).showSoftInput(bsVar.O, 1);
                return;
            }
            return;
        }
        if (i2 != 1) {
            MaterialMultiAutoCompleteTextView materialMultiAutoCompleteTextView = (MaterialMultiAutoCompleteTextView) obj;
            if (materialMultiAutoCompleteTextView.f2396 && materialMultiAutoCompleteTextView.f2394) {
                yq1 m3288 = MaterialMultiAutoCompleteTextView.m3288(materialMultiAutoCompleteTextView);
                if (z) {
                    m3288.m6477(false);
                } else {
                    m3288.m6474();
                }
            }
            onFocusChangeListener = materialMultiAutoCompleteTextView.f2439;
            if (onFocusChangeListener == null) {
                return;
            }
        } else {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) obj;
            if (materialAutoCompleteTextView.f2331 && materialAutoCompleteTextView.f2329) {
                labelFocusAnimator = materialAutoCompleteTextView.getLabelFocusAnimator();
                if (z) {
                    labelFocusAnimator.m6477(false);
                } else {
                    labelFocusAnimator.m6474();
                }
            }
            onFocusChangeListener = materialAutoCompleteTextView.f2374;
            if (onFocusChangeListener == null) {
                return;
            }
        }
        onFocusChangeListener.onFocusChange(view, z);
    }
}
