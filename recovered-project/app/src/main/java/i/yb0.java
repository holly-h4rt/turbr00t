package i;

import android.app.Activity;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yb0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16684;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f16685;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ t80 f16686;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb0(t80 t80Var, Activity activity, mi1 mi1Var, int i2) {
        super(activity, false, -1);
        this.f16684 = i2;
        this.f16686 = t80Var;
        this.f16685 = mi1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f16684;
        t80 t80Var = this.f16686;
        if (i2 != 0) {
            mz m9257 = t80.m9252().m9257();
            tb0 tb0Var = (tb0) t80Var.f13864;
            m9257.m7447(tb0Var.f13919.f17336, tb0Var.f13942, tb0Var.f13950);
            DownloadService.m10557(((bc0) tb0Var.f13947).f3147.getApplicationContext(), tb0Var.f13919.f17336, null);
            return null;
        }
        tb0 tb0Var2 = (tb0) t80Var.f13864;
        mi1 mi1Var = this.f16685;
        if (mi1Var.m7286() == 2) {
            t80.m9252().m9257().m7369(tb0Var2.f13942.getDir(), tb0Var2.f13942.getName());
        }
        if (mi1Var.m7286() == 2 || d43.m4520(tb0Var2.f13942)) {
            d43.m4405(((bc0) tb0Var2.f13947).f3147.getApplicationContext(), tb0Var2.f13942, true);
        }
        try {
            t80.m9252().m9258(tb0Var2.f13942.getUUID());
        } catch (Throwable unused) {
        }
        try {
            if (tb0Var2.f13943.isChecked() && tb0Var2.f13948.isChecked()) {
                t80.m9252().m9257().m7437(0L, d43.m4508(tb0Var2.f13942.getUri()), tb0Var2.f13942.getUser(), tb0Var2.f13942.getPass(), tb0Var2.f13946.isChecked());
            }
        } catch (Exception unused2) {
        }
        boolean m7422 = t80.m9252().m9257().m7422(tb0Var2.f13942, tb0Var2.f13950);
        bc0 bc0Var = (bc0) tb0Var2.f13947;
        if (m7422) {
            DownloadService.m10560(bc0Var.f3147.getApplicationContext(), tb0Var2.f13942, false);
        } else {
            jk.m6318(bc0Var.f3147.getString(R.string.some_error_occurred));
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r6) {
        int i2 = this.f16684;
        mi1 mi1Var = this.f16685;
        t80 t80Var = this.f16686;
        super.onPostExecute(r6);
        tb0 tb0Var = (tb0) t80Var.f13864;
        boolean z = d43.m4567(((bc0) tb0Var.f13947).f3147.getApplicationContext()).f11030;
        if (i2 != 0) {
            if (!z) {
                d43.m4244(((bc0) tb0Var.f13947).f3147.getApplicationContext(), ((bc0) tb0Var.f13947).f3147.getString(R.string.downloading_file, tb0Var.f13942.getName()), 1);
            }
            idm.internet.download.manager.a.m10855(((bc0) tb0Var.f13947).f3147.getApplicationContext(), tb0Var.f13942, false);
        } else if (!z) {
            d43.m4244(((bc0) tb0Var.f13947).f3147.getApplicationContext(), ((bc0) tb0Var.f13947).f3147.getString(R.string.downloading_file, tb0Var.f13942.getName()), 1);
        }
        mi1Var.dismiss();
        tb0Var.f13945.dismiss();
    }
}
