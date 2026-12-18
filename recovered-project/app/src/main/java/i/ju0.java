package i;

import acr.browser.lightning.view.ESearchView;
import androidx.appcompat.widget.SearchView;
import idm.internet.download.manager.HostsWhitelistManagement;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ju0 implements SearchView.OnQueryTextListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ HostsWhitelistManagement f7999;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ESearchView f8000;

    public ju0(HostsWhitelistManagement hostsWhitelistManagement, ESearchView eSearchView) {
        this.f7999 = hostsWhitelistManagement;
        this.f8000 = eSearchView;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextChange(String str) {
        if (!this.f8000.isProgrammaticCollapse()) {
            HostsWhitelistManagement hostsWhitelistManagement = this.f7999;
            if (!d43.m4681(str, hostsWhitelistManagement.f17836)) {
                hostsWhitelistManagement.f17836 = str;
                hostsWhitelistManagement.f17839.search(str);
            }
        }
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextSubmit(String str) {
        if (!this.f8000.isProgrammaticCollapse()) {
            HostsWhitelistManagement hostsWhitelistManagement = this.f7999;
            if (!d43.m4681(str, hostsWhitelistManagement.f17836)) {
                hostsWhitelistManagement.f17836 = str;
                hostsWhitelistManagement.f17839.search(str);
            }
        }
        return true;
    }
}
