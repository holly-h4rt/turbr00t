package i;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qf0 extends xe0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final WeakReference f12294;

    public qf0(EditText editText) {
        this.f12294 = new WeakReference(editText);
    }

    @Override // i.xe0
    public final void onInitialized() {
        rf0.m8832((EditText) this.f12294.get(), 1);
    }
}
