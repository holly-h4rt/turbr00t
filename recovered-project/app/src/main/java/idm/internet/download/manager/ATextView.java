package idm.internet.download.manager;

import android.content.Context;
import android.util.AttributeSet;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ATextView extends MyTextView {
    public ATextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ATextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // idm.internet.download.manager.MyTextView
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo10461(Context context, AttributeSet attributeSet) {
        try {
            Integer m7844 = d43.m4567(context).m7844(null);
            if (m7844 != null) {
                setTextColor(m7844.intValue());
            }
        } catch (Throwable unused) {
        }
    }
}
