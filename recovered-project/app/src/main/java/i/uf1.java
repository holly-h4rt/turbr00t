package i;

import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class uf1 implements yk2, zk2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f14635;

    public /* synthetic */ uf1(MainActivity.a aVar) {
        this.f14635 = aVar;
    }

    @Override // i.zk2
    /* renamed from: ۦۖۨ */
    public void mo7545() {
        MainActivity.a aVar = this.f14635;
        try {
            aVar.f17955.setRefreshing(true);
            MainActivity mainActivity = (MainActivity) aVar.getActivity();
            int i2 = MainActivity.f17890;
            mainActivity.getClass();
            new rg1(mainActivity).execute();
        } catch (Throwable unused) {
        }
    }

    @Override // i.yk2
    /* renamed from: ۦۖ۫ */
    public boolean mo3794(SwipeRefreshLayout swipeRefreshLayout, View view) {
        MainActivity.a aVar = this.f14635;
        try {
            if (!d43.m4567(aVar.getActivity()).f11090) {
                return aVar.f17949.canScrollVertically(-1);
            }
        } catch (Throwable unused) {
        }
        return true;
    }
}
