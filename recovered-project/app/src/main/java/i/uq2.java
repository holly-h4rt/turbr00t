package i;

import com.google.android.material.tabs.TabLayout;
import idm.internet.download.manager.TorrentDetails;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uq2 implements TabLayout.OnTabSelectedListener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ vq2 f14812;

    public uq2(vq2 vq2Var) {
        this.f14812 = vq2Var;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        TorrentDetails torrentDetails = this.f14812.f15399;
        torrentDetails.f18023.setCurrentItem(tab.getPosition());
        torrentDetails.m10838();
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
    }
}
