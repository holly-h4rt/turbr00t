package i;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class lk0 extends androidx.fragment.app.g {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f9014;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public ImageView f9015;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public TextView f9016;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Handler f9017 = new Handler(Looper.getMainLooper());

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final zh1 f9018 = new zh1(this, 9);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f9019;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public wh f9020;

    /* JADX WARN: Type inference failed for: r1v3, types: [i.wa1, i.rn1] */
    @Override // androidx.fragment.app.g, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        wh whVar = this.f9020;
        rn1 rn1Var = whVar.f15778;
        rn1 rn1Var2 = rn1Var;
        if (rn1Var == null) {
            ?? wa1Var = new wa1();
            whVar.f15778 = wa1Var;
            rn1Var2 = wa1Var;
        }
        wh.m9796(rn1Var2, Boolean.TRUE);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [i.wa1, i.rn1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [i.wa1, i.rn1] */
    @Override // androidx.fragment.app.g, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i2 = 1;
        wh m9489 = uh.m9489(this, getArguments().getBoolean("host_activity", true));
        this.f9020 = m9489;
        rn1 rn1Var = m9489.O;
        rn1 rn1Var2 = rn1Var;
        if (rn1Var == null) {
            ?? wa1Var = new wa1();
            m9489.O = wa1Var;
            rn1Var2 = wa1Var;
        }
        rn1Var2.m9783(this, new kk0(this, 0));
        wh whVar = this.f9020;
        rn1 rn1Var3 = whVar.f15776;
        rn1 rn1Var4 = rn1Var3;
        if (rn1Var3 == null) {
            ?? wa1Var2 = new wa1();
            whVar.f15776 = wa1Var2;
            rn1Var4 = wa1Var2;
        }
        rn1Var4.m9783(this, new kk0(this, i2));
        this.f9019 = m6770(R.attr.colorError);
        this.f9014 = m6770(android.R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.g
    public final Dialog onCreateDialog(Bundle bundle) {
        n5 n5Var = new n5(requireContext());
        t80 t80Var = this.f9020.f15765;
        CharSequence charSequence = null;
        n5Var.setTitle(t80Var != null ? (CharSequence) t80Var.f13863 : null);
        View inflate = LayoutInflater.from(n5Var.getContext()).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            t80 t80Var2 = this.f9020.f15765;
            CharSequence charSequence2 = t80Var2 != null ? (CharSequence) t80Var2.f13865 : null;
            if (TextUtils.isEmpty(charSequence2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence2);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            t80 t80Var3 = this.f9020.f15765;
            textView2.setVisibility(8);
        }
        this.f9015 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.f9016 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (qk0.m8567(this.f9020.f15755)) {
            charSequence = getString(R.string.confirm_device_credential_password);
        } else {
            wh whVar = this.f9020;
            String str = whVar.f15767;
            if (str != null) {
                charSequence = str;
            } else {
                t80 t80Var4 = whVar.f15765;
                if (t80Var4 != null && (charSequence = (CharSequence) t80Var4.f13864) == null) {
                    charSequence = "";
                }
            }
        }
        n5Var.setNegativeButton(charSequence, new wb(this));
        n5Var.setView(inflate);
        o5 create = n5Var.create();
        create.setCanceledOnTouchOutside(false);
        return create;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f9017.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        wh whVar = this.f9020;
        whVar.f15775 = 0;
        whVar.m9800(1);
        this.f9020.m9798(getString(R.string.fingerprint_dialog_touch_sensor));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m6770(int i2) {
        Context context = getContext();
        if (context == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(typedValue.data, new int[]{i2});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }
}
