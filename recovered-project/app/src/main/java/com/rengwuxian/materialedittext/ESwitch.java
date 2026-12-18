package com.rengwuxian.materialedittext;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import i.d43;
import i.ox0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ESwitch extends SwitchCompat {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Integer f2293;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int[][] f2294;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int[] f2295;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f2296;

    public ESwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2294 = new int[][]{new int[]{-16842912}, new int[]{R.attr.state_checked}};
        m3246(context);
    }

    public ESwitch(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2294 = new int[][]{new int[]{-16842912}, new int[]{R.attr.state_checked}};
        m3246(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0043 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:3:0x0003, B:6:0x000f, B:7:0x003e, B:9:0x0043, B:11:0x0047, B:14:0x004b, B:17:0x0025, B:19:0x0029, B:21:0x002d), top: B:2:0x0003 }] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3243(int i2, boolean z) {
        ColorStateList colorStateList;
        super.setEnabled(z);
        try {
            Drawable thumbDrawable = getThumbDrawable();
            Drawable trackDrawable = getTrackDrawable();
            int[][] iArr = this.f2294;
            if (z) {
                if (this.f2296 != null && this.f2295 != null) {
                    thumbDrawable.setTintList(new ColorStateList(iArr, this.f2296));
                    colorStateList = new ColorStateList(iArr, this.f2295);
                }
                if (z) {
                    Integer num = this.f2293;
                    if (num == null) {
                        return;
                    } else {
                        i2 = num.intValue();
                    }
                }
                setTextColor(i2);
            }
            thumbDrawable.setTintList(new ColorStateList(iArr, new int[]{i2, i2}));
            colorStateList = new ColorStateList(iArr, new int[]{i2, i2});
            trackDrawable.setTintList(colorStateList);
            if (z) {
            }
            setTextColor(i2);
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Integer mo3244(Context context) {
        return d43.m4567(context).m7879(null);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Integer mo3245(Context context) {
        ox0 m4567 = d43.m4567(context);
        getContext();
        return m4567.m7837(getParent());
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3246(Context context) {
        int[][] iArr = this.f2294;
        try {
            Integer m7844 = d43.m4567(context).m7844(null);
            if (m7844 != null) {
                Integer mo3245 = mo3245(context);
                int i2 = -1250068;
                if (mo3245 != null && mo3245.intValue() == -1250068) {
                    i2 = d43.m4418(1.2f, 0.2f, -1250068);
                }
                boolean m4712 = mo3245 != null ? d43.m4712(mo3245.intValue(), true) : d43.m4716(context);
                int i3 = m4712 ? 1356059603 : -3618616;
                if (mo3245 != null && mo3245.intValue() == i3) {
                    i3 = m4712 ? d43.m4723(0.8f, 0.2f, i3) : d43.m4418(1.2f, 0.2f, i3);
                }
                this.f2296 = new int[]{i2, m7844.intValue()};
                this.f2295 = new int[]{i3, d43.m4723(0.7f, 0.2f, m7844.intValue())};
                getThumbDrawable().setTintList(new ColorStateList(iArr, this.f2296));
                getTrackDrawable().setTintList(new ColorStateList(iArr, this.f2295));
            }
        } catch (Throwable unused) {
        }
        try {
            Integer mo3244 = mo3244(context);
            this.f2293 = mo3244;
            if (mo3244 != null) {
                setTextColor(mo3244.intValue());
            } else {
                this.f2293 = Integer.valueOf(getTextColors().getDefaultColor());
            }
        } catch (Throwable unused2) {
        }
    }
}
