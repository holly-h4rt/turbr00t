package i;

import android.text.Editable;
import android.widget.EditText;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ef0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final yy f5011;

    /* JADX WARN: Type inference failed for: r0v1, types: [i.yy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.text.Editable$Factory, i.ff0] */
    public ef0(EditText editText) {
        lt2.m6865(editText, "editText cannot be null");
        ?? obj = new Object();
        obj.f17017 = editText;
        rf0 rf0Var = new rf0(editText);
        obj.f17018 = rf0Var;
        editText.addTextChangedListener(rf0Var);
        if (ff0.f5582 == null) {
            synchronized (ff0.f5583) {
                if (ff0.f5582 == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        ff0.f5584 = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, ff0.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    ff0.f5582 = factory;
                }
            }
        }
        editText.setEditableFactory(ff0.f5582);
        this.f5011 = obj;
    }
}
