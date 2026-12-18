package idm.internet.download.manager;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.google.android.material.tabs.TabLayout;
import com.turbr00t.idm.R;
import i.rg1;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m implements TabLayout.OnTabSelectedListener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f18212;

    public m(MainActivity mainActivity) {
        this.f18212 = mainActivity;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        MainActivity.a m10974;
        MainActivity mainActivity = this.f18212;
        try {
            int i2 = MainActivity.f17890;
            mainActivity.m10779(R.id.action_search).collapseActionView();
        } catch (Exception unused) {
        }
        int i3 = MainActivity.f17890;
        mainActivity.m10780();
        mainActivity.m10796(tab.getPosition());
        mainActivity.f17908.m11201(true);
        mainActivity.f17894.setCurrentItem(tab.getPosition());
        mainActivity.f17895.m10969();
        try {
            if (mainActivity.f17929.get() || (m10974 = mainActivity.f17895.m10974(tab.getPosition())) == null || !mainActivity.f17895.m10968(tab.getPosition()).equals(HomeTabInfo.MISSING_FILES_FRAG_POS)) {
                return;
            }
            try {
                SwipeRefreshLayout swipeRefreshLayout = m10974.f17955;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(true);
                }
            } catch (Throwable unused2) {
            }
            new rg1(mainActivity).execute();
        } catch (Throwable unused3) {
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
    }
}
