package i;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j12 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7511;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ l12 f7512;

    public /* synthetic */ j12(l12 l12Var, int i2) {
        this.f7511 = i2;
        this.f7512 = l12Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f7511;
        i12 i12Var = this.f7512.f8763;
        if (i2 != 0) {
            if (i12Var != null) {
                SharedPreferences.Editor edit = i12Var.f6966.edit();
                edit.putBoolean("PREF_DONT_SHOW_AGAIN", true);
                edit.commit();
                return;
            }
            return;
        }
        if (i12Var != null) {
            SharedPreferences.Editor edit2 = i12Var.f6966.edit();
            edit2.putBoolean("PREF_DONT_SHOW_AGAIN", true);
            edit2.commit();
            FragmentActivity fragmentActivity = i12Var.f6967;
            d43.m4567(fragmentActivity).m7964(fragmentActivity);
            try {
                d43.m4240(fragmentActivity, new Intent("android.intent.action.VIEW", Uri.parse(d43.m4341("acnshd://whdcbjq?bw=") + fragmentActivity.getPackageName())));
            } catch (Exception unused) {
                Toast.makeText(fragmentActivity, "Could not launch Play Store", 1).show();
            }
        }
    }
}
