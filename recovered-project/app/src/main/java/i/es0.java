package i;

import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.utils.RemoteFile;
import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class es0 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5201;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ GrabberActivity.LinkAdapter.ViewHolder f5202;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ RemoteFile f5203;

    public /* synthetic */ es0(GrabberActivity.LinkAdapter.ViewHolder viewHolder, RemoteFile remoteFile, int i2) {
        this.f5201 = i2;
        this.f5202 = viewHolder;
        this.f5203 = remoteFile;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$new$3;
        boolean lambda$new$1;
        int i2 = this.f5201;
        RemoteFile remoteFile = this.f5203;
        GrabberActivity.LinkAdapter.ViewHolder viewHolder = this.f5202;
        if (i2 != 0) {
            lambda$new$1 = viewHolder.lambda$new$1(remoteFile, menuItem);
            return lambda$new$1;
        }
        lambda$new$3 = viewHolder.lambda$new$3(remoteFile, menuItem);
        return lambda$new$3;
    }
}
