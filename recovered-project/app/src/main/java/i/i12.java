package i;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import androidx.fragment.app.FragmentActivity;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i12 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f6958;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public String f6959;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String f6960;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f6961;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f6962;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f6963;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public String f6964;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f6965;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public SharedPreferences f6966;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public FragmentActivity f6967;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String f6968;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5972() {
        Boolean bool;
        String str;
        FragmentActivity fragmentActivity = this.f6967;
        SharedPreferences sharedPreferences = this.f6966;
        if (sharedPreferences.getBoolean("PREF_DONT_SHOW_AGAIN", false) || d43.m4567(fragmentActivity).f11150) {
            if (d43.m4567(fragmentActivity).f11150) {
                return;
            }
            d43.m4567(fragmentActivity).m7964(fragmentActivity);
            return;
        }
        try {
            fragmentActivity.getPackageManager().getApplicationInfo("com.android.vending", 0);
            bool = Boolean.TRUE;
        } catch (PackageManager.NameNotFoundException unused) {
            bool = Boolean.FALSE;
        }
        if (bool.booleanValue()) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            int i2 = sharedPreferences.getInt("PREF_TOTAL_LAUNCH_COUNT", 0) + 1;
            edit.putInt("PREF_TOTAL_LAUNCH_COUNT", i2);
            long currentTimeMillis = System.currentTimeMillis();
            long j = sharedPreferences.getLong("PREF_TIME_OF_ABSOLUTE_FIRST_LAUNCH", 0L);
            if (j == 0) {
                edit.putLong("PREF_TIME_OF_ABSOLUTE_FIRST_LAUNCH", currentTimeMillis);
                j = currentTimeMillis;
            }
            long j2 = sharedPreferences.getLong("PREF_TIME_OF_LAST_PROMPT", 0L);
            int i3 = sharedPreferences.getInt("PREF_LAUNCHES_SINCE_LAST_PROMPT", 0) + 1;
            edit.putInt("PREF_LAUNCHES_SINCE_LAST_PROMPT", i3);
            if (i2 < this.f6965 || currentTimeMillis - j < this.f6962 * 86400000 || (j2 != 0 && (i3 < this.f6963 || currentTimeMillis - j2 < this.f6958 * 86400000))) {
                edit.commit();
                return;
            }
            edit.putLong("PREF_TIME_OF_LAST_PROMPT", currentTimeMillis);
            edit.putInt("PREF_LAUNCHES_SINCE_LAST_PROMPT", 0);
            edit.commit();
            if (fragmentActivity.getSupportFragmentManager().findFragmentByTag("rmmFragment") == null) {
                l12 l12Var = new l12();
                l12Var.setCancelable(false);
                String str2 = this.f6968;
                if (str2 == null) {
                    PackageManager packageManager = fragmentActivity.getApplicationContext().getPackageManager();
                    try {
                        str = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(fragmentActivity.getPackageName(), 0));
                    } catch (PackageManager.NameNotFoundException unused2) {
                        str = "(" + fragmentActivity.getString(R.string.unknown) + ")";
                    }
                    str2 = fragmentActivity.getString(R.string.rate, str);
                }
                String str3 = this.f6961;
                String string = str3 == null ? fragmentActivity.getString(R.string.rating_desc) : str3.replace("%totalLaunchCount%", String.valueOf(sharedPreferences.getInt("PREF_TOTAL_LAUNCH_COUNT", 0)));
                String str4 = this.f6959;
                if (str4 == null) {
                    str4 = fragmentActivity.getString(R.string.sure);
                }
                String str5 = this.f6960;
                if (str5 == null) {
                    str5 = fragmentActivity.getString(R.string.later);
                }
                String str6 = this.f6964;
                if (str6 == null) {
                    str6 = fragmentActivity.getString(R.string.never);
                }
                l12Var.f8764 = str2;
                l12Var.f8766 = string;
                l12Var.f8765 = str4;
                l12Var.f8761 = str5;
                l12Var.f8762 = str6;
                l12Var.f8763 = this;
                l12Var.show(fragmentActivity.getSupportFragmentManager(), "rmmFragment");
            }
        }
    }
}
