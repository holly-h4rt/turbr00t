package i;

import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.UserScriptWebsiteSource;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nz2 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ sz2 f10468;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ UserScriptWebsiteSource f10469;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f10470;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f10471;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f10472;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz2(sz2 sz2Var, c01 c01Var, UserScriptWebsiteSource userScriptWebsiteSource, boolean z, boolean z2, mi1 mi1Var) {
        super(c01Var, false);
        this.f10468 = sz2Var;
        this.f10469 = userScriptWebsiteSource;
        this.f10470 = z;
        this.f10472 = z2;
        this.f10471 = mi1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        k13 m6389 = k13.m6389(this.f10468.getSheetContext().f11923);
        UserScriptWebsiteSource userScriptWebsiteSource = this.f10469;
        m6389.m6458(userScriptWebsiteSource);
        return userScriptWebsiteSource;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        UserScriptWebsiteSource userScriptWebsiteSource = (UserScriptWebsiteSource) obj;
        sz2 sz2Var = this.f10468;
        ArrayList arrayList = sz2Var.f13693;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList.size()) {
                arrayList.add(userScriptWebsiteSource);
                break;
            } else {
                if (((UserScriptWebsiteSource) arrayList.get(i3)).getId() == userScriptWebsiteSource.getId()) {
                    arrayList.set(i3, userScriptWebsiteSource);
                    break;
                }
                i3++;
            }
        }
        fd1 fd1Var = sz2Var.f13689;
        if (fd1Var != null) {
            ArrayList arrayList2 = ((UserScriptListActivity) fd1Var.f5531).f18280;
            while (true) {
                if (i2 >= arrayList2.size()) {
                    arrayList2.add(userScriptWebsiteSource);
                    break;
                } else {
                    if (((UserScriptWebsiteSource) arrayList2.get(i2)).getId() == userScriptWebsiteSource.getId()) {
                        arrayList2.set(i2, userScriptWebsiteSource);
                        break;
                    }
                    i2++;
                }
            }
        }
        d43.m4244(sz2Var.getSheetContext().f11923, sz2Var.getString(this.f10470 ? R.string.record_updated : R.string.record_added), 1);
        boolean z = this.f10472;
        mi1 mi1Var = this.f10471;
        sz2.m9212(sz2Var);
        if (!z) {
            if (mi1Var != null) {
                rz0.m9019(mi1Var.getWindow());
                mi1Var.dismiss();
                return;
            }
            return;
        }
        if (mi1Var == null) {
            sz2Var.m9214(userScriptWebsiteSource.getUrl());
            return;
        }
        String url = userScriptWebsiteSource.getUrl();
        rz0.m9019(mi1Var.getWindow());
        sz2Var.m9214(url);
        sz2Var.f13690.postDelayed(new re(mi1Var, 7), 2000L);
    }
}
