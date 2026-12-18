package i;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class i40 implements InputFilter {
    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
        String str = spanned.subSequence(0, i4).toString() + ((Object) charSequence.subSequence(i2, i3)) + ((Object) spanned.subSequence(i5, spanned.length()));
        if (!TextUtils.isEmpty(str)) {
            if (Integer.parseInt(str) > 200) {
                return "";
            }
        }
        return null;
    }
}
