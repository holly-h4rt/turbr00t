package i;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import java.util.Calendar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i8 extends k8 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Object f7075;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ n8 f7076;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ int f7077 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(n8 n8Var, Context context) {
        super(n8Var);
        this.f7076 = n8Var;
        this.f7075 = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(n8 n8Var, t80 t80Var) {
        super(n8Var);
        this.f7076 = n8Var;
        this.f7075 = t80Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // i.k8
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo6075() {
        ?? r0;
        Location location;
        long j;
        int i2 = this.f7077;
        Object obj = this.f7075;
        if (i2 != 0) {
            t80 t80Var = (t80) obj;
            oa0 oa0Var = (oa0) t80Var.f13864;
            LocationManager locationManager = (LocationManager) t80Var.f13865;
            if (oa0Var.f10638 > System.currentTimeMillis()) {
                r0 = oa0Var.f10639;
            } else {
                Context context = (Context) t80Var.f13863;
                Location location2 = null;
                if (ji.m6277(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    if (locationManager.isProviderEnabled("network")) {
                        location = locationManager.getLastKnownLocation("network");
                        if (ji.m6277(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                            try {
                                if (locationManager.isProviderEnabled("gps")) {
                                    location2 = locationManager.getLastKnownLocation("gps");
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (location2 != null && (location == null || location2.getTime() > location.getTime())) {
                            location = location2;
                        }
                        r0 = 0;
                        if (location == null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            iu2 iu2Var = iu2.f7432;
                            if (iu2Var == null) {
                                iu2Var = new iu2();
                                iu2.f7432 = iu2Var;
                            }
                            iu2 iu2Var2 = iu2Var;
                            iu2Var2.m6160(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                            iu2Var2.m6160(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                            boolean z = iu2Var2.f7434 == 1;
                            long j2 = iu2Var2.f7433;
                            long j3 = iu2Var2.f7436;
                            iu2Var2.m6160(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                            long j4 = iu2Var2.f7433;
                            if (j2 == -1 || j3 == -1) {
                                j = currentTimeMillis + 43200000;
                            } else {
                                if (currentTimeMillis > j3) {
                                    j2 = j4;
                                } else if (currentTimeMillis > j2) {
                                    j2 = j3;
                                }
                                j = j2 + 60000;
                            }
                            oa0Var.f10639 = z;
                            oa0Var.f10638 = j;
                            r0 = z;
                        } else {
                            int i3 = Calendar.getInstance().get(11);
                            if (i3 < 6 || i3 >= 22) {
                                r0 = 1;
                            }
                        }
                    }
                }
                location = null;
                if (ji.m6277(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                }
                if (location2 != null) {
                    location = location2;
                }
                r0 = 0;
                if (location == null) {
                }
            }
        } else {
            r0 = ((PowerManager) obj).isPowerSaveMode();
        }
        return 1 << r0;
    }

    @Override // i.k8
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final IntentFilter mo6076() {
        IntentFilter intentFilter;
        String str;
        if (this.f7077 != 0) {
            intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            str = "android.intent.action.TIME_TICK";
        } else {
            intentFilter = new IntentFilter();
            str = "android.os.action.POWER_SAVE_MODE_CHANGED";
        }
        intentFilter.addAction(str);
        return intentFilter;
    }

    @Override // i.k8
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void mo6077() {
        this.f7076.m7498(true, true);
    }
}
