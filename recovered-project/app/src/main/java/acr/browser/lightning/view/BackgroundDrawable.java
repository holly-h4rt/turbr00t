package acr.browser.lightning.view;

import acr.browser.lightning.utils.ThemeUtils;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import androidx.core.content.ContextCompat;
import com.turbr00t.idm.R;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BackgroundDrawable extends TransitionDrawable {
    private boolean mSelected;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BackgroundDrawable(Context context, Integer num, boolean z) {
        super(new Drawable[]{r0, new ColorDrawable(r3)});
        int color;
        ColorDrawable colorDrawable = new ColorDrawable(ContextCompat.getColor(context, R.color.transparent));
        if (num != null) {
            color = num.intValue();
            if (!z) {
                color = d43.m4418(1.2f, 0.2f, color);
            }
        } else {
            color = ThemeUtils.getColor(context, R.attr.selectedBackground);
        }
    }

    @Override // android.graphics.drawable.TransitionDrawable
    public void resetTransition() {
        if (this.mSelected) {
            super.resetTransition();
        }
        this.mSelected = false;
    }

    @Override // android.graphics.drawable.TransitionDrawable
    public void reverseTransition(int i2) {
        if (this.mSelected) {
            super.reverseTransition(i2);
        }
        this.mSelected = false;
    }

    public void setBaseColor(int i2) {
        ((ColorDrawable) getDrawable(0)).setColor(i2);
    }

    @Override // android.graphics.drawable.TransitionDrawable
    public void startTransition(int i2) {
        if (!this.mSelected) {
            super.startTransition(i2);
        }
        this.mSelected = true;
    }
}
