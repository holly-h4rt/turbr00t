package idm.internet.download.manager;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class EFloatingActionButton extends FloatingActionButton {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f17760;

    public EFloatingActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m10714(context);
    }

    public EFloatingActionButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m10714(context);
    }

    public int getData() {
        return this.f17760;
    }

    public void setData(int i2) {
        this.f17760 = i2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10714(Context context) {
        ColorStateList valueOf;
        try {
            Integer m7866 = d43.m4567(context).m7866(d43.m4567(context).m7844(null));
            if (m7866 != null) {
                float alpha = Color.alpha(m7866.intValue());
                if (alpha <= 0.0f || alpha >= 255.0f) {
                    valueOf = ColorStateList.valueOf(m7866.intValue());
                } else {
                    setAlpha(alpha / 255.0f);
                    valueOf = ColorStateList.valueOf(m7866.intValue() | (-16777216));
                }
                setBackgroundTintList(valueOf);
            }
        } catch (Throwable unused) {
        }
    }
}
