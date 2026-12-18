package i;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rf0 implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final EditText f12903;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public qf0 f12904;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f12905 = true;

    public rf0(EditText editText) {
        this.f12903 = editText;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8832(EditText editText, int i2) {
        int length;
        if (i2 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            af0 m3466 = af0.m3466();
            if (editableText == null) {
                length = 0;
            } else {
                m3466.getClass();
                length = editableText.length();
            }
            m3466.m3467(editableText, 0, length);
            if (selectionStart < 0) {
                if (selectionEnd >= 0) {
                    Selection.setSelection(editableText, selectionEnd);
                }
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else {
                Selection.setSelection(editableText, selectionStart);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        EditText editText = this.f12903;
        if (editText.isInEditMode() || !this.f12905 || af0.f2696 == null || i3 > i4 || !(charSequence instanceof Spannable)) {
            return;
        }
        int m3470 = af0.m3466().m3470();
        if (m3470 != 0) {
            if (m3470 == 1) {
                af0.m3466().m3467((Spannable) charSequence, i2, i4 + i2);
                return;
            } else if (m3470 != 3) {
                return;
            }
        }
        af0 m3466 = af0.m3466();
        qf0 qf0Var = this.f12904;
        if (qf0Var == null) {
            qf0Var = new qf0(editText);
            this.f12904 = qf0Var;
        }
        m3466.m3468(qf0Var);
    }
}
