package idm.internet.download.manager;

import android.content.Context;
import android.util.AttributeSet;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TitleTextView extends MyTextView {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Integer f18017;

    public TitleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TitleTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public final void setEnabled(boolean z, int i2) {
        super.setEnabled(z);
        try {
            if (z) {
                Integer num = this.f18017;
                if (num != null) {
                    setTextColor(num.intValue());
                }
            } else {
                setTextColor(i2);
            }
        } catch (Exception unused) {
        }
    }

    @Override // idm.internet.download.manager.MyTextView
    /* renamed from: ۦۖۨ */
    public final void mo10461(Context context, AttributeSet attributeSet) {
        try {
            Integer m7879 = d43.m4567(context).m7879(null);
            this.f18017 = m7879;
            if (m7879 != null) {
                setTextColor(m7879.intValue());
            } else {
                this.f18017 = Integer.valueOf(getTextColors().getDefaultColor());
            }
        } catch (Throwable unused) {
        }
    }
}
