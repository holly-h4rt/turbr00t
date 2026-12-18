package i;

import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.biometric.internal.ui.FingerprintDialogActivity;
import androidx.core.content.ContextCompat;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hk0 implements wl0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6682;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ FingerprintDialogActivity f6683;

    public /* synthetic */ hk0(FingerprintDialogActivity fingerprintDialogActivity, int i2) {
        this.f6682 = i2;
        this.f6683 = fingerprintDialogActivity;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.wl0
    /* renamed from: ۦۖ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3371(Object obj, bx bxVar) {
        CharSequence charSequence;
        int i2 = this.f6682;
        zw2 zw2Var = zw2.f17509;
        FingerprintDialogActivity fingerprintDialogActivity = this.f6683;
        int i3 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (i2) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    int i4 = FingerprintDialogActivity.f623;
                    fingerprintDialogActivity.m2123(mn.f9707);
                    fingerprintDialogActivity.finish();
                }
                return zw2Var;
            case 1:
                mk0 mk0Var = (mk0) obj;
                int i5 = FingerprintDialogActivity.f623;
                if (fingerprintDialogActivity.m2125().f11723 != mk0.f9677 || mk0Var != mk0.f9678) {
                    jh2 jh2Var = fingerprintDialogActivity.f628;
                    if (jh2Var != null) {
                        jh2Var.mo3328(null);
                    }
                    fingerprintDialogActivity.f628 = qe3.m8504(uv2.m9580(fingerprintDialogActivity), null, null, new ik0(fingerprintDialogActivity, objArr == true ? 1 : 0, i3), 3);
                }
                return zw2Var;
            case 2:
                int intValue = ((Number) obj).intValue();
                if (intValue != 0) {
                    Drawable drawable = ContextCompat.getDrawable(fingerprintDialogActivity, intValue);
                    ImageView imageView = fingerprintDialogActivity.f630;
                    if (imageView != null) {
                        imageView.setImageDrawable(drawable);
                    }
                    if (((Boolean) fingerprintDialogActivity.m2125().f11719.m10365()).booleanValue() && drawable != null && (drawable instanceof AnimatedVectorDrawable)) {
                        ((AnimatedVectorDrawable) drawable).start();
                    }
                }
                return zw2Var;
            case 3:
                ut1 ut1Var = (ut1) obj;
                CharSequence charSequence2 = (CharSequence) ut1Var.f14851;
                boolean booleanValue = ((Boolean) ut1Var.f14852).booleanValue();
                TextView textView = fingerprintDialogActivity.f629;
                if (!y21.m9980(textView != null ? textView.getText() : null, charSequence2)) {
                    TextView textView2 = fingerprintDialogActivity.f629;
                    if (textView2 != null) {
                        textView2.setText(charSequence2);
                    }
                    TextView textView3 = fingerprintDialogActivity.f629;
                    if (textView3 != null) {
                        textView3.setTextColor(booleanValue ? fingerprintDialogActivity.f624 : fingerprintDialogActivity.f625);
                    }
                }
                return zw2Var;
            case 4:
                charSequence = (CharSequence) obj;
                break;
            case 5:
                fingerprintDialogActivity.finish();
                return zw2Var;
            case 6:
                fingerprintDialogActivity.finish();
                return zw2Var;
            case 7:
                fh fhVar = (fh) obj;
                int i6 = fhVar.f5603;
                int i7 = 8;
                switch (i6) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 20:
                    case 22:
                        i3 = i6;
                        break;
                    case 6:
                    case 16:
                    case 17:
                    case 19:
                    default:
                        i3 = 8;
                        break;
                    case 18:
                    case 21:
                        break;
                }
                if (i3 == 7 || i3 == 9) {
                    int i8 = FingerprintDialogActivity.f623;
                    fingerprintDialogActivity.m2124().f17228.getClass();
                    if (lr.m6833(xf0.f16260) != null) {
                        mw.m7332();
                        return null;
                    }
                }
                if (i3 != 5) {
                    int i9 = FingerprintDialogActivity.f623;
                    if (!fingerprintDialogActivity.m2125().f11730) {
                        FingerprintDialogActivity.m2122(fingerprintDialogActivity, fhVar.f5602);
                        qe3.m8504(uv2.m9580(fingerprintDialogActivity), null, null, new ik0(fingerprintDialogActivity, objArr2 == true ? 1 : 0, i7), 3);
                        return zw2Var;
                    }
                }
                fingerprintDialogActivity.finish();
                return zw2Var;
            default:
                charSequence = fingerprintDialogActivity.getString(R.string.fingerprint_not_recognized);
                FingerprintDialogActivity.m2122(fingerprintDialogActivity, charSequence);
                return zw2Var;
        }
    }
}
