package i;

import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sg1 extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean f13470;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f13471;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f13472;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ArrayList f13473;

    public sg1(MainActivity mainActivity, boolean z, boolean z2) {
        this.f13472 = mainActivity;
        this.f13470 = z;
        this.f13471 = z2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        MainActivity mainActivity = this.f13472;
        try {
            zf m4562 = d43.m4562(mainActivity.getApplicationContext());
            rz0.m9059(mainActivity.getApplicationContext(), m4562.f17300);
            if (this.f13470) {
                d43.m4567(mainActivity.getApplicationContext()).m7976(mainActivity.getApplicationContext(), m4562);
            }
            if (!this.f13471) {
                return null;
            }
            this.f13473 = rz0.m8999(mainActivity, m4562);
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        MainActivity mainActivity = this.f13472;
        try {
            if (this.f13471) {
                to1 to1Var = mainActivity.f17923;
                ArrayList arrayList = this.f13473;
                ArrayList arrayList2 = to1Var.f14206;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                mainActivity.m10794(false, true, null);
                mainActivity.m10797(true);
                mainActivity.f17895.m10970(false);
                mainActivity.m10796(mainActivity.f17894.getCurrentItem());
            }
        } catch (Throwable unused) {
        }
    }
}
