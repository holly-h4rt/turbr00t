package i;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class if0 extends xe0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final WeakReference f7239;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final WeakReference f7240;

    public if0(TextView textView, jf0 jf0Var) {
        this.f7240 = new WeakReference(textView);
        this.f7239 = new WeakReference(jf0Var);
    }

    @Override // i.xe0
    public final void onInitialized() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f7240.get();
        InputFilter inputFilter = (InputFilter) this.f7239.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    af0 m3466 = af0.m3466();
                    if (text == null) {
                        length = 0;
                    } else {
                        m3466.getClass();
                        length = text.length();
                    }
                    CharSequence m3467 = m3466.m3467(text, 0, length);
                    if (text != m3467) {
                        int selectionStart = Selection.getSelectionStart(m3467);
                        int selectionEnd = Selection.getSelectionEnd(m3467);
                        textView.setText(m3467);
                        if (m3467 instanceof Spannable) {
                            Spannable spannable = (Spannable) m3467;
                            if (selectionStart < 0) {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            } else if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }
}
