package i;

import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jd1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7697;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ j60 f7698;

    public /* synthetic */ jd1(j60 j60Var, int i2) {
        this.f7697 = i2;
        this.f7698 = j60Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        ?? r2 = this.f7697;
        j60 j60Var = this.f7698;
        try {
            if (r2 != 0) {
                MainActivity mainActivity = (MainActivity) j60Var.f7611;
                d43.m4304(mainActivity, ((lx0) j60Var.f7607).f9191.getAbsolutePath());
                r2 = mainActivity;
            } else {
                MainActivity mainActivity2 = (MainActivity) j60Var.f7611;
                d43.m4236(mainActivity2, mainActivity2.getString(R.string.share_app_log, mainActivity2.getString(R.string.my_app_name)), null, ((lx0) j60Var.f7607).f9191.getAbsolutePath());
                r2 = mainActivity2;
            }
        } catch (Throwable th) {
            d43.m4315(r2.getApplicationContext(), th.getMessage(), 1);
        }
    }
}
