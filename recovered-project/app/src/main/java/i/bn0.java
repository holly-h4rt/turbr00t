package i;

import acr.browser.lightning.view.ESearchView;
import androidx.appcompat.widget.SearchView;
import idm.internet.download.manager.FolderPicker;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bn0 implements SearchView.OnQueryTextListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ FolderPicker f3333;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ESearchView f3334;

    public bn0(FolderPicker folderPicker, ESearchView eSearchView) {
        this.f3333 = folderPicker;
        this.f3334 = eSearchView;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextChange(String str) {
        if (!this.f3334.isProgrammaticCollapse()) {
            FolderPicker folderPicker = this.f3333;
            if (!d43.m4681(str, folderPicker.f17801)) {
                folderPicker.f17801 = str;
                folderPicker.f17792.m5682(str);
            }
        }
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextSubmit(String str) {
        if (!this.f3334.isProgrammaticCollapse()) {
            FolderPicker folderPicker = this.f3333;
            if (!d43.m4681(str, folderPicker.f17801)) {
                folderPicker.f17801 = str;
                folderPicker.f17792.m5682(str);
            }
        }
        return true;
    }
}
