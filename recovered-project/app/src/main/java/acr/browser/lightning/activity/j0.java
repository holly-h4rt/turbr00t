package acr.browser.lightning.activity;

import acr.browser.lightning.activity.ManualFilterSourceActivity;
import acr.browser.lightning.activity.WebsiteSettingsListActivity;
import acr.browser.lightning.utils.PageTranslator;
import acr.browser.lightning.view.LightningView;
import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import i.li1;
import i.m30;
import i.mi1;
import idm.internet.download.manager.adblocker.ManualFilterInfo;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class j0 implements li1, PageTranslator.TranslationStatusCallback, PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f95;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f96;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f97;

    public /* synthetic */ j0(int i2, Object obj, Object obj2) {
        this.f96 = obj;
        this.f97 = obj2;
        this.f95 = i2;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ((ManualFilterSourceActivity.FilterListAdapter.ViewHolder) this.f96).lambda$new$4((ManualFilterInfo) this.f97, this.f95, mi1Var, m30Var);
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$new$0;
        lambda$new$0 = ((WebsiteSettingsListActivity.SiteAdapter.ViewHolder) this.f96).lambda$new$0((WebsiteSettingsInfo) this.f97, this.f95, menuItem);
        return lambda$new$0;
    }

    @Override // acr.browser.lightning.utils.PageTranslator.TranslationStatusCallback
    public void onStatus(boolean z, String str) {
        ((TranslationBarController) this.f96).lambda$translateCurrentPage$6((LightningView) this.f97, this.f95, z, str);
    }
}
