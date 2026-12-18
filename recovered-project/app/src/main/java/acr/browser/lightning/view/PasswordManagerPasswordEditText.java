package acr.browser.lightning.view;

import android.content.Context;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordManagerPasswordEditText extends MaterialEditText {
    private SensitiveClipboardHandler sensitiveClipboardHandler;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface SensitiveClipboardHandler {
        boolean copy(String str);
    }

    public PasswordManagerPasswordEditText(Context context) {
        super(context);
    }

    public PasswordManagerPasswordEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PasswordManagerPasswordEditText(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i2) {
        boolean z = i2 == 16908320;
        if (!z && i2 != 16908321) {
            return super.onTextContextMenuItem(i2);
        }
        Editable text = getText();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (text != null && ((!z || getKeyListener() != null) && !(getTransformationMethod() instanceof PasswordTransformationMethod) && selectionStart >= 0 && selectionEnd >= 0 && selectionStart != selectionEnd)) {
            int min = Math.min(selectionStart, selectionEnd);
            int max = Math.max(selectionStart, selectionEnd);
            SensitiveClipboardHandler sensitiveClipboardHandler = this.sensitiveClipboardHandler;
            if (sensitiveClipboardHandler != null && sensitiveClipboardHandler.copy(text.subSequence(min, max).toString())) {
                if (!z) {
                    return true;
                }
                text.delete(min, max);
                setSelection(Math.min(min, text.length()));
                return true;
            }
        }
        return false;
    }

    public void setSensitiveClipboardHandler(SensitiveClipboardHandler sensitiveClipboardHandler) {
        this.sensitiveClipboardHandler = sensitiveClipboardHandler;
    }
}
