package i;

import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kk0 implements nr1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8451;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ lk0 f8452;

    public /* synthetic */ kk0(lk0 lk0Var, int i2) {
        this.f8451 = i2;
        this.f8452 = lk0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0043, code lost:
    
        if (r2 == 1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0048, code lost:
    
        if (r2 == 3) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    @Override // i.nr1
    /* renamed from: ۦۖ۫ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo6107(Object obj) {
        Handler handler;
        zh1 zh1Var;
        Drawable drawable;
        int i2;
        int i3 = this.f8451;
        lk0 lk0Var = this.f8452;
        if (i3 != 0) {
            CharSequence charSequence = (CharSequence) obj;
            handler = lk0Var.f9017;
            zh1Var = lk0Var.f9018;
            handler.removeCallbacks(zh1Var);
            TextView textView = lk0Var.f9016;
            if (textView != null) {
                textView.setText(charSequence);
            }
        } else {
            Integer num = (Integer) obj;
            handler = lk0Var.f9017;
            zh1Var = lk0Var.f9018;
            handler.removeCallbacks(zh1Var);
            int intValue = num.intValue();
            if (lk0Var.f9015 != null) {
                int i4 = lk0Var.f9020.f15775;
                Context context = lk0Var.getContext();
                if (context != null) {
                    if (i4 != 0 || intValue != 1) {
                        if (i4 == 1 && intValue == 2) {
                            i2 = R.drawable.fingerprint_dialog_error;
                            drawable = ContextCompat.getDrawable(context, i2);
                            if (drawable != null) {
                                lk0Var.f9015.setImageDrawable(drawable);
                                if ((i4 != 0 || intValue != 1) && (((i4 == 1 && intValue == 2) || (i4 == 2 && intValue == 1)) && (drawable instanceof AnimatedVectorDrawable))) {
                                    ((AnimatedVectorDrawable) drawable).start();
                                }
                                lk0Var.f9020.f15775 = intValue;
                            }
                        } else {
                            if (i4 == 2) {
                            }
                            if (i4 == 1) {
                            }
                        }
                    }
                    i2 = R.drawable.fingerprint_dialog_fp_icon;
                    drawable = ContextCompat.getDrawable(context, i2);
                    if (drawable != null) {
                    }
                }
                drawable = null;
                if (drawable != null) {
                }
            }
            int intValue2 = num.intValue();
            TextView textView2 = lk0Var.f9016;
            if (textView2 != null) {
                textView2.setTextColor(intValue2 == 2 ? lk0Var.f9019 : lk0Var.f9014);
            }
        }
        handler.postDelayed(zh1Var, 2000L);
    }
}
