package idm.internet.download.manager;

import android.content.Context;
import android.util.AttributeSet;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SummaryTextView extends MyTextView {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Integer f18009;

    public SummaryTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SummaryTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public final void setEnabled(boolean z, int i2) {
        super.setEnabled(z);
        try {
            if (z) {
                Integer num = this.f18009;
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
            int m4723 = d43.m4723(0.7f, 0.2f, m7879 != null ? m7879.intValue() : getTextColors().getDefaultColor());
            this.f18009 = Integer.valueOf(m4723);
            setTextColor(m4723);
        } catch (Throwable unused) {
        }
    }
}
