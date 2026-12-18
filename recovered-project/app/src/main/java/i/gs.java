package i;

import acr.browser.lightning.view.ESearchView;
import androidx.appcompat.widget.SearchView;
import idm.internet.download.manager.ColorSelection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gs implements SearchView.OnQueryTextListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ColorSelection f6291;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ESearchView f6292;

    public gs(ColorSelection colorSelection, ESearchView eSearchView) {
        this.f6291 = colorSelection;
        this.f6292 = eSearchView;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextChange(String str) {
        if (!this.f6292.isProgrammaticCollapse()) {
            ColorSelection colorSelection = this.f6291;
            if (!d43.m4681(str, colorSelection.f17591)) {
                colorSelection.f17591 = str;
                colorSelection.f17593.search(str);
            }
        }
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextSubmit(String str) {
        if (!this.f6292.isProgrammaticCollapse()) {
            ColorSelection colorSelection = this.f6291;
            if (!d43.m4681(str, colorSelection.f17591)) {
                colorSelection.f17591 = str;
                colorSelection.f17593.search(str);
            }
        }
        return true;
    }
}
