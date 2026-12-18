package i;

import acr.browser.lightning.view.ESearchView;
import androidx.appcompat.widget.SearchView;
import idm.internet.download.manager.BadFiltersManagement;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ag implements SearchView.OnQueryTextListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ BadFiltersManagement f2708;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ESearchView f2709;

    public ag(BadFiltersManagement badFiltersManagement, ESearchView eSearchView) {
        this.f2708 = badFiltersManagement;
        this.f2709 = eSearchView;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextChange(String str) {
        if (!this.f2709.isProgrammaticCollapse()) {
            BadFiltersManagement badFiltersManagement = this.f2708;
            if (!d43.m4681(str, badFiltersManagement.f17567)) {
                badFiltersManagement.f17567 = str;
                badFiltersManagement.f17565.search(str);
            }
        }
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextSubmit(String str) {
        if (!this.f2709.isProgrammaticCollapse()) {
            BadFiltersManagement badFiltersManagement = this.f2708;
            if (!d43.m4681(str, badFiltersManagement.f17567)) {
                badFiltersManagement.f17567 = str;
                badFiltersManagement.f17565.search(str);
            }
        }
        return true;
    }
}
