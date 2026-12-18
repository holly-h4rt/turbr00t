package i;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsManagement;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xt0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ qt0 f16383;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ f5 f16384;

    public xt0(f5 f5Var, qt0 qt0Var) {
        this.f16384 = f5Var;
        this.f16383 = qt0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MenuItem findItem;
        HostsManagement hostsManagement = (HostsManagement) this.f16384.f5395;
        PopupMenu popupMenu = new PopupMenu(hostsManagement, view);
        hostsManagement.getMenuInflater().inflate(R.menu.menu_hosts_row, popupMenu.getMenu());
        int i2 = this.f16383.f12506;
        if (i2 != 2) {
            if (i2 == 3) {
                findItem = popupMenu.getMenu().findItem(R.id.action_edit);
            }
            popupMenu.setOnMenuItemClickListener(new wt0(this));
            popupMenu.show();
        }
        popupMenu.getMenu().findItem(R.id.action_edit).setVisible(false);
        findItem = popupMenu.getMenu().findItem(R.id.action_delete);
        findItem.setVisible(false);
        popupMenu.setOnMenuItemClickListener(new wt0(this));
        popupMenu.show();
    }
}
