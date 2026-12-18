package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import com.google.android.gms.common.util.DeviceProperties;
import i.jk;
import i.vs1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zaad extends Button {
    public zaad(Context context, AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    private static final int zab(int i2, int i3, int i4, int i5) {
        if (i2 == 0) {
            return i3;
        }
        if (i2 == 1) {
            return i4;
        }
        if (i2 == 2) {
            return i5;
        }
        jk.m6318(vs1.m9732(new StringBuilder(String.valueOf(i2).length() + 22), "Unknown color scheme: ", i2));
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zaa(Resources resources, int i2, int i3) {
        int i4;
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i5 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i5);
        setMinWidth(i5);
        int i6 = com.google.android.gms.base.R.drawable.common_google_signin_btn_icon_dark;
        int i7 = com.google.android.gms.base.R.drawable.common_google_signin_btn_icon_light;
        int zab = zab(i3, i6, i7, i7);
        int i8 = com.google.android.gms.base.R.drawable.common_google_signin_btn_text_dark;
        int i9 = com.google.android.gms.base.R.drawable.common_google_signin_btn_text_light;
        int zab2 = zab(i3, i8, i9, i9);
        if (i2 == 0 || i2 == 1) {
            zab = zab2;
        } else if (i2 != 2) {
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 21);
            sb.append("Unknown button size: ");
            sb.append(i2);
            throw new IllegalStateException(sb.toString());
        }
        Drawable drawable = resources.getDrawable(zab);
        drawable.setTintList(resources.getColorStateList(com.google.android.gms.base.R.color.common_google_signin_btn_tint));
        drawable.setTintMode(PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawable);
        int i10 = com.google.android.gms.base.R.color.common_google_signin_btn_text_dark;
        int i11 = com.google.android.gms.base.R.color.common_google_signin_btn_text_light;
        setTextColor((ColorStateList) Preconditions.checkNotNull(resources.getColorStateList(zab(i3, i10, i11, i11))));
        if (i2 == 0) {
            i4 = com.google.android.gms.base.R.string.common_signin_button_text;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 21);
                    sb2.append("Unknown button size: ");
                    sb2.append(i2);
                    throw new IllegalStateException(sb2.toString());
                }
                setText((CharSequence) null);
                setTransformationMethod(null);
                if (DeviceProperties.isWearable(getContext())) {
                    return;
                }
                setGravity(19);
                return;
            }
            i4 = com.google.android.gms.base.R.string.common_signin_button_text_long;
        }
        setText(resources.getString(i4));
        setTransformationMethod(null);
        if (DeviceProperties.isWearable(getContext())) {
        }
    }
}
