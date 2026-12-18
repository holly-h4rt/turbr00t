package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import i.af0;
import i.ef0;
import i.hf0;
import i.kf0;
import i.lt2;
import i.qf0;
import i.rf0;
import i.t02;
import i.yy;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AppCompatEmojiEditTextHelper {
    private final ef0 mEmojiEditTextHelper;
    private final EditText mView;

    public AppCompatEmojiEditTextHelper(EditText editText) {
        this.mView = editText;
        this.mEmojiEditTextHelper = new ef0(editText);
    }

    public KeyListener getKeyListener(KeyListener keyListener) {
        if (!isEmojiCapableKeyListener(keyListener)) {
            return keyListener;
        }
        this.mEmojiEditTextHelper.f5011.getClass();
        if (keyListener instanceof kf0) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return !(keyListener instanceof NumberKeyListener) ? new kf0(keyListener) : keyListener;
    }

    public boolean isEmojiCapableKeyListener(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    public boolean isEnabled() {
        return ((rf0) this.mEmojiEditTextHelper.f5011.f17018).f12905;
    }

    public void loadFromAttributes(AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = this.mView.getContext().obtainStyledAttributes(attributeSet, t02.f13749, i2, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            setEnabled(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public InputConnection onCreateInputConnection(InputConnection inputConnection, EditorInfo editorInfo) {
        ef0 ef0Var = this.mEmojiEditTextHelper;
        if (inputConnection == null) {
            ef0Var.getClass();
            return null;
        }
        yy yyVar = ef0Var.f5011;
        yyVar.getClass();
        return !(inputConnection instanceof hf0) ? new hf0((EditText) yyVar.f17017, inputConnection, editorInfo) : inputConnection;
    }

    public void setEnabled(boolean z) {
        rf0 rf0Var = (rf0) this.mEmojiEditTextHelper.f5011.f17018;
        if (rf0Var.f12905 != z) {
            if (rf0Var.f12904 != null) {
                af0 m3466 = af0.m3466();
                qf0 qf0Var = rf0Var.f12904;
                m3466.getClass();
                lt2.m6865(qf0Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = m3466.f2705;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    m3466.f2704.remove(qf0Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            rf0Var.f12905 = z;
            if (z) {
                rf0.m8832(rf0Var.f12903, af0.m3466().m3470());
            }
        }
    }
}
