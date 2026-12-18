package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements li1, PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f76;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f77;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f78;

    public /* synthetic */ h(int i2, Object obj, Object obj2) {
        this.f76 = i2;
        this.f77 = obj;
        this.f78 = obj2;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f76;
        Object obj = this.f78;
        Object obj2 = this.f77;
        if (i2 != 0) {
            ((VideoPlayerOverlay) obj2).lambda$showSubtitleDelayDialog$53((VideoPlayerOverlay.LoadedSubtitle) obj, mi1Var, m30Var);
        } else {
            ((BrowserActivity) obj2).lambda$showDownloadDialogList$55((BrowserActivity.AnonymousClass25) obj, mi1Var, m30Var);
        }
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$showGroupItemActionsPopup$3;
        lambda$showGroupItemActionsPopup$3 = ((PasswordManagerActivity.PasswordListAdapter.ViewHolder) this.f77).lambda$showGroupItemActionsPopup$3((PasswordManagerActivity.PasswordListAdapter.PasswordRow) this.f78, menuItem);
        return lambda$showGroupItemActionsPopup$3;
    }
}
