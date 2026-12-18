package i;

import android.app.Activity;
import android.content.Intent;
import com.aspsine.multithreaddownload.core.TileInfo;
import com.turbr00t.idm.R;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e50 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f4850;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Class f4851;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ int f4852;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f4853;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f4854;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f4855;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Activity f4856;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Runnable f4857;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e50(mi1 mi1Var, ArrayList arrayList, mi1 mi1Var2, Activity activity, String str, AtomicReference atomicReference, Class cls, int i2, Runnable runnable) {
        super(mi1Var);
        this.f4853 = arrayList;
        this.f4854 = mi1Var2;
        this.f4856 = activity;
        this.f4855 = str;
        this.f4850 = atomicReference;
        this.f4851 = cls;
        this.f4852 = i2;
        this.f4857 = runnable;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        nx0 m4566;
        String str;
        int i2 = ((xm2) this.f4853.get(this.f4854.m7286())).f16339;
        String str2 = this.f4855;
        Activity activity = this.f4856;
        try {
            if (i2 == 16) {
                d43.m4566(activity).m7609(str2);
            } else {
                TileInfo tileInfo = (TileInfo) this.f4850.get();
                if (tileInfo != null) {
                    String absolutePath = new File(activity.getFilesDir(), "icons").getAbsolutePath();
                    String absolutePath2 = new File(activity.getFilesDir(), "icons/.tmp").getAbsolutePath();
                    if (tileInfo.getIconBitmap() == null) {
                        d43.m4407(absolutePath, tileInfo.getIconKey() + ".png");
                    } else {
                        File file = new File(absolutePath2, tileInfo.getIconKey() + ".png");
                        if (file.exists()) {
                            d43.m4375(file, new File(absolutePath, tileInfo.getIconKey() + ".png"));
                            d43.m4407(absolutePath2, tileInfo.getIconKey() + ".png");
                        }
                    }
                    d43.m4566(activity).m7590(str2, ((y92) p7.m8078().f11545).m10100(tileInfo));
                }
            }
        } catch (Throwable unused) {
        }
        boolean m9083 = rz0.m9083(activity, this.f4851, i2 != 16);
        ox0 m4567 = d43.m4567(activity);
        int i3 = this.f4852;
        if (i3 == 4) {
            m4567.f11316 = i2;
            m4566 = d43.m4566(d43.f4112);
            str = "tile_action_s";
        } else if (i3 == 5) {
            m4567.f11317 = i2;
            m4566 = d43.m4566(d43.f4112);
            str = "tile_action_t";
        } else if (i3 != 6) {
            m4567.f11272 = i2;
            m4566 = d43.m4566(d43.f4112);
            str = "tile_action_p";
        } else {
            m4567.f11313 = i2;
            m4566 = d43.m4566(d43.f4112);
            str = "tile_action_q";
        }
        m4566.m7594(i2, str);
        return Boolean.valueOf(m9083);
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        this.f4857.run();
        boolean m4706 = d43.m4706((Boolean) obj);
        Activity activity = this.f4856;
        if (m4706) {
            d43.m4244(activity, activity.getString(R.string.device_restart_required_message), 1);
        }
        try {
            activity.sendBroadcast(new Intent("com.turbr00t.idm:action_tile_update"));
        } catch (Throwable unused) {
        }
        this.f4854.dismiss();
    }
}
