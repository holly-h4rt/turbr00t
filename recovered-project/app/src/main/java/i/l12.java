package i;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Html;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class l12 extends androidx.fragment.app.g {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f8761;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String f8762;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public i12 f8763;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f8764;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f8765;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public String f8766;

    @Override // androidx.fragment.app.g, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.DialogInterface$OnCancelListener, java.lang.Object] */
    @Override // androidx.fragment.app.g
    public final Dialog onCreateDialog(Bundle bundle) {
        ei1 ei1Var = new ei1(getActivity());
        ei1Var.title(this.f8764);
        boolean m4749 = d43.m4749(this.f8766);
        String str = this.f8766;
        if (m4749) {
            ei1Var.content(str);
        } else {
            ei1Var.content(Html.fromHtml(str));
        }
        ei1Var.positiveText(this.f8765).negativeText(this.f8762).neutralText(this.f8761);
        ei1Var.onPositive(new j12(this, 0));
        ei1Var.onNeutral(new bu0(this));
        ei1Var.onNegative(new j12(this, 1));
        ei1Var.cancelListener(new Object());
        return ei1Var.build();
    }

    @Override // androidx.fragment.app.g, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }
}
