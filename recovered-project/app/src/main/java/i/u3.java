package i;

import acr.browser.lightning.view.ESearchView;
import androidx.appcompat.widget.SearchView;
import idm.internet.download.manager.AdblockWhitelistActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u3 implements SearchView.OnQueryTextListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ AdblockWhitelistActivity f14401;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ESearchView f14402;

    public u3(AdblockWhitelistActivity adblockWhitelistActivity, ESearchView eSearchView) {
        this.f14401 = adblockWhitelistActivity;
        this.f14402 = eSearchView;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextChange(String str) {
        if (!this.f14402.isProgrammaticCollapse()) {
            AdblockWhitelistActivity adblockWhitelistActivity = this.f14401;
            if (!d43.m4681(str, adblockWhitelistActivity.f17535)) {
                adblockWhitelistActivity.f17535 = str;
                adblockWhitelistActivity.f17537.search(str);
            }
        }
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextSubmit(String str) {
        if (!this.f14402.isProgrammaticCollapse()) {
            AdblockWhitelistActivity adblockWhitelistActivity = this.f14401;
            if (!d43.m4681(str, adblockWhitelistActivity.f17535)) {
                adblockWhitelistActivity.f17535 = str;
                adblockWhitelistActivity.f17537.search(str);
            }
        }
        return true;
    }
}
