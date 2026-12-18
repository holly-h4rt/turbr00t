package acr.browser.lightning.activity;

import android.content.Context;
import android.os.Bundle;
import com.turbr00t.idm.R;
import i.d43;
import i.p7;
import i.t8;
import i.v7;
import i.y7;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DisableIncognitoActivityLauncher extends v7 {
    public static void lambda$onCreate$0(Context context) {
        try {
            t8.m9250(context);
            d43.m4244(context, context.getString(R.string.success_action), 1);
        } catch (Throwable th) {
            d43.m4315(context, th.getMessage(), 1);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Context applicationContext = getApplicationContext();
            d43.m4567(applicationContext).m7971(0);
            p7.m8078().m8122(new y7(applicationContext, 5));
        } finally {
            try {
            } finally {
            }
        }
    }
}
