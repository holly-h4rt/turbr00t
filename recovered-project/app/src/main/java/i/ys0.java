package i;

import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import android.provider.Settings;
import androidx.fragment.app.FragmentActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ys0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f16960;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public long f16961;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f16962;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final xs0 f16963 = new xs0(this);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f16964;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Vibrator f16965;

    public ys0(FragmentActivity fragmentActivity) {
        this.f16964 = fragmentActivity;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10216() {
        if (this.f16965 != null && this.f16962 && this.f16960) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (uptimeMillis - this.f16961 >= 125) {
                this.f16965.vibrate(5L);
                this.f16961 = uptimeMillis;
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10217() {
        Context context = this.f16964;
        this.f16965 = (Vibrator) context.getSystemService("vibrator");
        this.f16962 = Settings.System.getInt(context.getContentResolver(), "haptic_feedback_enabled", 0) == 1;
        this.f16960 = context.checkCallingOrSelfPermission("android.permission.VIBRATE") == 0;
        context.getContentResolver().registerContentObserver(Settings.System.getUriFor("haptic_feedback_enabled"), false, this.f16963);
    }
}
