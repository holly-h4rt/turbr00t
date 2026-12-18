package acr.browser.lightning.activity;

import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import i.li1;
import i.m30;
import i.mi1;
import idm.internet.download.manager.adblocker.HideElementInfo;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements li1, PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ HideElementFilterSourceActivity.FilterListAdapter.ViewHolder f66;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f67;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ HideElementInfo f68;

    public /* synthetic */ g0(HideElementFilterSourceActivity.FilterListAdapter.ViewHolder viewHolder, int i2, HideElementInfo hideElementInfo) {
        this.f66 = viewHolder;
        this.f67 = i2;
        this.f68 = hideElementInfo;
    }

    public /* synthetic */ g0(HideElementFilterSourceActivity.FilterListAdapter.ViewHolder viewHolder, HideElementInfo hideElementInfo, int i2) {
        this.f66 = viewHolder;
        this.f68 = hideElementInfo;
        this.f67 = i2;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        this.f66.lambda$editRecord$6(this.f68, this.f67, mi1Var, m30Var);
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$new$2;
        lambda$new$2 = this.f66.lambda$new$2(this.f67, this.f68, menuItem);
        return lambda$new$2;
    }
}
