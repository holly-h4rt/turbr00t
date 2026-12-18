package com.afollestad.materialdialogs.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.turbr00t.idm.R;
import i.hs0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MDButton extends AppCompatTextView {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Drawable f1745;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f1746;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public hs0 f1747;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Drawable f1748;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f1749;

    public MDButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1746 = false;
        this.f1749 = context.getResources().getDimensionPixelSize(R.dimen.md_dialog_frame_margin);
        this.f1747 = hs0.f6837;
    }

    public MDButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1746 = false;
        this.f1749 = context.getResources().getDimensionPixelSize(R.dimen.md_dialog_frame_margin);
        this.f1747 = hs0.f6837;
    }

    public void setAllCapsCompat(boolean z) {
        setAllCaps(z);
    }

    public void setDefaultSelector(Drawable drawable) {
        this.f1745 = drawable;
        if (this.f1746) {
            return;
        }
        m2628(false, true);
    }

    public void setStackedGravity(hs0 hs0Var) {
        this.f1747 = hs0Var;
    }

    public void setStackedSelector(Drawable drawable) {
        this.f1748 = drawable;
        if (this.f1746) {
            m2628(true, true);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2628(boolean z, boolean z2) {
        int ordinal;
        if (this.f1746 != z || z2) {
            setGravity(z ? this.f1747.m5927() | 16 : 17);
            setTextAlignment((!z || (ordinal = this.f1747.ordinal()) == 1) ? 4 : ordinal != 2 ? 5 : 6);
            setBackground(z ? this.f1748 : this.f1745);
            if (z) {
                setPadding(this.f1749, getPaddingTop(), this.f1749, getPaddingBottom());
            }
            this.f1746 = z;
        }
    }
}
