package com.rengwuxian.materialedittext;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import i.d43;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class EButton extends AppCompatButton {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final AtomicBoolean f2285;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final int[] f2282 = {R.attr.state_enabled};

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final int[] f2284 = {-16842910};

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final int[] f2283 = new int[0];

    public EButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2285 = new AtomicBoolean(false);
        m3232(context);
    }

    public EButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2285 = new AtomicBoolean(false);
        m3232(context);
    }

    public void setFlipped(boolean z) {
        this.f2285.set(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[Catch: all -> 0x007f, TryCatch #0 {all -> 0x007f, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x0022, B:8:0x0026, B:9:0x002d, B:12:0x003c, B:14:0x0042, B:16:0x0050, B:19:0x0071, B:21:0x007b, B:24:0x002b), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050 A[Catch: all -> 0x007f, TryCatch #0 {all -> 0x007f, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x0022, B:8:0x0026, B:9:0x002d, B:12:0x003c, B:14:0x0042, B:16:0x0050, B:19:0x0071, B:21:0x007b, B:24:0x002b), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071 A[Catch: all -> 0x007f, TryCatch #0 {all -> 0x007f, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x0022, B:8:0x0026, B:9:0x002d, B:12:0x003c, B:14:0x0042, B:16:0x0050, B:19:0x0071, B:21:0x007b, B:24:0x002b), top: B:1:0x0000 }] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3232(Context context) {
        boolean z;
        Drawable background;
        try {
            Integer m7844 = d43.m4567(context).m7844(null);
            if (m7844 == null) {
                return;
            }
            ColorStateList textColors = getTextColors();
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(com.turbr00t.idm.R.attr.colorAccent, typedValue, true)) {
                int i2 = typedValue.resourceId;
                if (textColors.getColorForState(f2282, textColors.getDefaultColor()) == (i2 != 0 ? ContextCompat.getColor(context, i2) : typedValue.data)) {
                    z = true;
                    background = getBackground();
                    if (background != null) {
                        background.setColorFilter(m7844.intValue(), PorterDuff.Mode.SRC_IN);
                        setBackgroundDrawable(background);
                    }
                    if (z) {
                        if (d43.m4712(m7844.intValue(), true)) {
                            setTextColor(-1);
                            return;
                        }
                        return;
                    } else {
                        int intValue = m7844.intValue();
                        int[] iArr = f2284;
                        setTextColor(new ColorStateList(new int[][]{iArr, f2283}, new int[]{textColors.getColorForState(iArr, textColors.getDefaultColor()), intValue}));
                        return;
                    }
                }
            }
            z = false;
            background = getBackground();
            if (background != null) {
            }
            if (z) {
            }
        } catch (Throwable unused) {
        }
    }
}
