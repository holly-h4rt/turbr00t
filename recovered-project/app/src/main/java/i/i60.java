package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.app.Activity;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i60 extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Activity f7036;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i60(MyAppCompatActivity myAppCompatActivity, Activity activity) {
        super(myAppCompatActivity);
        this.f7036 = activity;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        try {
            return Boolean.valueOf(rz0.m9007());
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            return;
        }
        Activity activity = this.f7036;
        new ei1(activity).canceledOnTouchOutside(false).title(R.string.information).content(d43.m4451(activity, R.string.userscript_injected_menu_enabled_use_settings, activity.getString(R.string.settings))).neutralText(R.string.settings).positiveText(R.string.close).onNeutral(new b40(activity, 3)).show();
    }
}
