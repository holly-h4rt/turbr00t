package i;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jf0 implements InputFilter {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public if0 f7785;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final TextView f7786;

    public jf0(TextView textView) {
        this.f7786 = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
        TextView textView = this.f7786;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int m3470 = af0.m3466().m3470();
        if (m3470 != 0) {
            if (m3470 == 1) {
                if ((i5 == 0 && i4 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i2 != 0 || i3 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i2, i3);
                }
                return af0.m3466().m3467(charSequence, 0, charSequence.length());
            }
            if (m3470 != 3) {
                return charSequence;
            }
        }
        af0 m3466 = af0.m3466();
        if0 if0Var = this.f7785;
        if (if0Var == null) {
            if0Var = new if0(textView, this);
            this.f7785 = if0Var;
        }
        m3466.m3468(if0Var);
        return charSequence;
    }
}
