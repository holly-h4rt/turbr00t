package i;

import acr.browser.lightning.activity.GrabberActivity;
import android.app.Activity;
import android.view.View;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class t30 implements ki1, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13785;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Activity f13786;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f13787;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f13788;

    public /* synthetic */ t30(int i2, Activity activity, Object obj, Object obj2) {
        this.f13786 = activity;
        this.f13785 = i2;
        this.f13788 = obj;
        this.f13787 = obj2;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ((GrabberActivity) this.f13786).lambda$setupHeaderView$14(this.f13785, (CheckBox) this.f13788, (mi1) this.f13787, mi1Var, m30Var);
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        StringBuilder sb = (StringBuilder) this.f13788;
        ok okVar = (ok) this.f13787;
        if (i2 == 3) {
            Activity activity = this.f13786;
            new ei1(activity).autoDismiss(false).title(activity.getString(R.string.agent_custom)).input((CharSequence) activity.getString(R.string.title_user_agent), (CharSequence) (this.f13785 == 3 ? sb.toString() : null), true, (hi1) new mw(20)).positiveText(activity.getString(R.string.action_ok)).negativeText(activity.getString(R.string.action_cancel)).onPositive(new m1(okVar, mi1Var, activity, 12)).onNegative(new a40(mi1Var, 0)).show();
        } else {
            okVar.mo1159(String.valueOf(i2));
            mi1Var.dismiss();
        }
        return true;
    }
}
