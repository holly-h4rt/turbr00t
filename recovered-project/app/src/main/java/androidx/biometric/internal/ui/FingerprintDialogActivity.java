package androidx.biometric.internal.ui;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.biometric.internal.ui.FingerprintDialogActivity;
import com.turbr00t.idm.R;
import i.a42;
import i.b42;
import i.bx;
import i.e10;
import i.fh;
import i.ga;
import i.gk0;
import i.ik0;
import i.jh2;
import i.jk0;
import i.lr;
import i.lt2;
import i.mk0;
import i.mn;
import i.mw;
import i.nb;
import i.p12;
import i.pk0;
import i.qb;
import i.qe3;
import i.qk0;
import i.rr;
import i.sn;
import i.tb;
import i.tk0;
import i.tn;
import i.tt;
import i.uv2;
import i.xf0;
import i.zb;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/biometric/internal/ui/FingerprintDialogActivity;", "Li/tt;", "<init>", "()V", "biometric"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FingerprintDialogActivity extends tt {

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ int f623 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f624;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f625;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final rr f626;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public AlertDialog f627;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public jh2 f628;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public TextView f629;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ImageView f630;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final rr f631;

    public FingerprintDialogActivity() {
        int i2 = 3;
        ga gaVar = new ga(this, i2);
        b42 b42Var = a42.f2510;
        this.f626 = new rr(b42Var.getOrCreateKotlinClass(pk0.class), new jk0(this, 0), gaVar, new jk0(this, 1));
        this.f631 = new rr(b42Var.getOrCreateKotlinClass(zb.class), new jk0(this, 2), new qb(2), new jk0(this, i2));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final void m2122(FingerprintDialogActivity fingerprintDialogActivity, CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = fingerprintDialogActivity.getString(R.string.default_error_msg);
            charSequence.getClass();
        }
        fingerprintDialogActivity.m2125().m8215(mk0.f9680, charSequence);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [i.sn, java.lang.Object] */
    @Override // i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        this.f624 = e10.m5032(this, R.attr.colorError);
        this.f625 = e10.m5032(this, android.R.attr.textColorSecondary);
        String str2 = Build.MODEL;
        int i2 = 0;
        int i3 = 3;
        bx bxVar = null;
        if (!e10.m5052(this)) {
            qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, 11), 3);
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            m2124().f17228.getClass();
            builder.setTitle((CharSequence) null);
            View inflate = LayoutInflater.from(builder.getContext()).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
            if (textView != null) {
                m2124().f17228.getClass();
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
            if (textView2 != null) {
                m2124().f17228.getClass();
                textView2.setVisibility(8);
            }
            this.f630 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
            this.f629 = (TextView) inflate.findViewById(R.id.fingerprint_error);
            m2124().f17228.getClass();
            if (qk0.m8567(0)) {
                str = getString(R.string.confirm_device_credential_password);
            } else {
                m2124().f17228.getClass();
                if (lr.m6833(xf0.f16260) != null) {
                    mw.m7332();
                    return;
                }
                str = null;
            }
            builder.setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: i.fk0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i4) {
                    int i5 = FingerprintDialogActivity.f623;
                    zb m2124 = FingerprintDialogActivity.this.m2124();
                    m2124.getClass();
                    qe3.m8504(gi.m5594(m2124), null, null, new yb(m2124, null, 1), 3);
                }
            });
            builder.setView(inflate);
            AlertDialog create = builder.create();
            this.f627 = create;
            if (create != null) {
                create.setCanceledOnTouchOutside(false);
                create.setOnCancelListener(new gk0(this, 0));
                create.show();
            }
            pk0 m2125 = m2125();
            String string = getString(R.string.fingerprint_dialog_touch_sensor);
            string.getClass();
            m2125.getClass();
            m2125.f11723 = mk0.f9677;
            m2125.m8215(mk0.f9678, string);
        }
        qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, i2), 3);
        qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, 2), 3);
        qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, i3), 3);
        qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, 4), 3);
        qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, 5), 3);
        qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, 6), 3);
        qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, 7), 3);
        qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, 9), 3);
        qe3.m8504(uv2.m9580(this), null, null, new ik0(this, bxVar, 10), 3);
        if (bundle == null) {
            tk0 tk0Var = new tk0(getApplicationContext());
            int intValue = ((Number) m2125().f11729.invoke(tk0Var)).intValue();
            if (intValue != 0) {
                m2124().m10346(new fh(intValue, lt2.m6890(getApplicationContext(), intValue)));
                return;
            }
            m2125().f11730 = true;
            getApplicationContext().getClass();
            m2124().f17228.getClass();
            tn tnVar = (tn) ((tb) m2124().f17229).f13916.getValue();
            sn snVar = tnVar.f14197;
            sn snVar2 = snVar;
            if (snVar == null) {
                ?? obj = new Object();
                tnVar.f14197 = obj;
                snVar2 = obj;
            }
            try {
                nb nbVar = (nb) m2124().f17227.getValue();
                if (nbVar.f10166 == null) {
                    nbVar.f10166 = new p12(20);
                }
                tk0Var.m9339(null, snVar2);
            } catch (NullPointerException unused) {
                m2124().m10346(new fh(1, getString(R.string.fingerprint_error_hw_not_available)));
            }
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AlertDialog alertDialog = this.f627;
        if (alertDialog != null) {
            try {
                alertDialog.dismiss();
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f627 = null;
                throw th;
            }
            this.f627 = null;
        }
        m2125().f11730 = true;
        if (isChangingConfigurations()) {
            return;
        }
        m2123(mn.f9706);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2123(mn mnVar) {
        if (mnVar == mn.f9707) {
            m2124().m10346(new fh(10, lt2.m6890(this, 10)));
        }
        ((tn) ((tb) m2124().f17229).f13916.getValue()).m9363();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final zb m2124() {
        return (zb) this.f631.getValue();
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final pk0 m2125() {
        return (pk0) this.f626.getValue();
    }
}
