package i;

import acr.browser.lightning.view.ESearchView;
import android.text.TextUtils;
import android.view.MenuItem;
import idm.internet.download.manager.AdblockWhitelistActivity;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.ColorSelection;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v3 implements MenuItem.OnActionExpandListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f14964;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14965;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f14966;

    public /* synthetic */ v3(int i2, Object obj, Object obj2) {
        this.f14965 = i2;
        this.f14966 = obj;
        this.f14964 = obj2;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        e4 e4Var;
        int i2 = this.f14965;
        Object obj = this.f14964;
        Object obj2 = this.f14966;
        if (i2 == 0) {
            AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) obj2;
            if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(adblockWhitelistActivity.f17535)) {
                return true;
            }
            adblockWhitelistActivity.f17535 = "";
            e4Var = adblockWhitelistActivity.f17537;
        } else if (i2 == 1) {
            BadFiltersManagement badFiltersManagement = (BadFiltersManagement) obj2;
            if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(badFiltersManagement.f17567)) {
                return true;
            }
            badFiltersManagement.f17567 = "";
            e4Var = badFiltersManagement.f17565;
        } else {
            if (i2 == 2) {
                ColorSelection colorSelection = (ColorSelection) obj2;
                if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(colorSelection.f17591)) {
                    return true;
                }
                colorSelection.f17591 = "";
                colorSelection.f17593.search("");
                return true;
            }
            if (i2 == 3) {
                FolderPicker folderPicker = (FolderPicker) obj2;
                if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(folderPicker.f17801)) {
                    return true;
                }
                folderPicker.f17801 = "";
                folderPicker.f17792.m5682("");
                return true;
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    return ((MenuItem.OnActionExpandListener) obj).onMenuItemActionCollapse(((cl1) obj2).m6482(menuItem));
                }
                UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) obj2;
                if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(userScriptLogActivity.f18293)) {
                    return true;
                }
                userScriptLogActivity.f18293 = "";
                userScriptLogActivity.f18300.m6662();
                return true;
            }
            HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj2;
            if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(hostsWhitelistManagement.f17836)) {
                return true;
            }
            hostsWhitelistManagement.f17836 = "";
            e4Var = hostsWhitelistManagement.f17839;
        }
        e4Var.search("");
        return true;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        e4 e4Var;
        int i2 = this.f14965;
        Object obj = this.f14964;
        Object obj2 = this.f14966;
        if (i2 == 0) {
            AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) obj2;
            if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(adblockWhitelistActivity.f17535)) {
                return true;
            }
            adblockWhitelistActivity.f17535 = "";
            e4Var = adblockWhitelistActivity.f17537;
        } else if (i2 == 1) {
            BadFiltersManagement badFiltersManagement = (BadFiltersManagement) obj2;
            if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(badFiltersManagement.f17567)) {
                return true;
            }
            badFiltersManagement.f17567 = "";
            e4Var = badFiltersManagement.f17565;
        } else {
            if (i2 == 2) {
                ColorSelection colorSelection = (ColorSelection) obj2;
                if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(colorSelection.f17591)) {
                    return true;
                }
                colorSelection.f17591 = "";
                colorSelection.f17593.search("");
                return true;
            }
            if (i2 == 3) {
                FolderPicker folderPicker = (FolderPicker) obj2;
                if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(folderPicker.f17801)) {
                    return true;
                }
                folderPicker.f17801 = "";
                folderPicker.f17792.m5682("");
                return true;
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    return ((MenuItem.OnActionExpandListener) obj).onMenuItemActionExpand(((cl1) obj2).m6482(menuItem));
                }
                UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) obj2;
                if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(userScriptLogActivity.f18293)) {
                    return true;
                }
                userScriptLogActivity.f18293 = "";
                userScriptLogActivity.f18300.m6662();
                return true;
            }
            HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj2;
            if (((ESearchView) obj).isProgrammaticCollapse() || TextUtils.isEmpty(hostsWhitelistManagement.f17836)) {
                return true;
            }
            hostsWhitelistManagement.f17836 = "";
            e4Var = hostsWhitelistManagement.f17839;
        }
        e4Var.search("");
        return true;
    }
}
