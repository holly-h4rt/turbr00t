package i;

import android.text.Html;
import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsManagement;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wt0 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ xt0 f15902;

    public wt0(xt0 xt0Var) {
        this.f15902 = xt0Var;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        ut0 ut0Var;
        xt0 xt0Var = this.f15902;
        qt0 qt0Var = xt0Var.f16383;
        f5 f5Var = xt0Var.f16384;
        try {
        } catch (Exception e) {
            d43.m4315(((HostsManagement) f5Var.f5395).getApplicationContext(), e.getMessage(), 1);
        }
        if (menuItem.getItemId() == R.id.action_edit) {
            d43.m4304((HostsManagement) f5Var.f5395, new lx0(((HostsManagement) f5Var.f5395).getFilesDir(), qt0Var.f12510).f9191.getAbsolutePath());
            return true;
        }
        if (menuItem.getItemId() != R.id.action_view) {
            if (menuItem.getItemId() == R.id.action_share) {
                if (qt0Var.f12506 == 2) {
                    ut0Var = new ut0(this, (HostsManagement) f5Var.f5395, 1);
                } else {
                    d43.m4236((HostsManagement) f5Var.f5395, "Checkout " + qt0Var.f12508, "", new lx0(((HostsManagement) f5Var.f5395).getFilesDir(), qt0Var.f12510).f9191.getAbsolutePath());
                }
            } else if (menuItem.getItemId() == R.id.action_delete) {
                new ei1((HostsManagement) f5Var.f5395).title(R.string.confirm).content(Html.fromHtml(((HostsManagement) f5Var.f5395).getString(R.string.delete_hosts_file, vs1.m9757(new StringBuilder("\"<b>"), qt0Var.f12508, "</b>\"")))).positiveText(((HostsManagement) f5Var.f5395).getString(R.string.action_yes)).negativeText(((HostsManagement) f5Var.f5395).getString(R.string.action_no)).onPositive(new mz(this, 25)).show();
            }
            return true;
        }
        if (qt0Var.f12506 != 2) {
            d43.m4304((HostsManagement) f5Var.f5395, new lx0(((HostsManagement) f5Var.f5395).getFilesDir(), qt0Var.f12510).f9191.getAbsolutePath());
            return true;
        }
        ut0Var = new ut0(this, (HostsManagement) f5Var.f5395, 0);
        ut0Var.execute();
        return true;
    }
}
