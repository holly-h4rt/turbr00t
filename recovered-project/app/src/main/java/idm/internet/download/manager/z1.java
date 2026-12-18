package idm.internet.download.manager;

import androidx.fragment.app.FragmentActivity;
import i.d43;
import i.kr0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f18369;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ a2 f18370;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(a2 a2Var, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f18370 = a2Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        a2 a2Var = this.f18370;
        try {
            DownloadService.m10555(a2Var.f18052.f18083.f18153.getActivity(), a2Var.f18051, false, false);
            return null;
        } catch (Throwable th) {
            this.f18369 = th.getMessage();
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r5) {
        b2 b2Var = this.f18370.f18052;
        b2Var.f18083.f18153.m10806(false, true);
        super.onPostExecute(r5);
        if (d43.m4749(this.f18369)) {
            return;
        }
        d43.m4315(b2Var.f18083.f18153.getActivity(), this.f18369, 1);
    }
}
