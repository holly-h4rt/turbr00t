package i;

import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.HostSource;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsSourceManagement;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cu0 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ du0 f3852;

    public cu0(du0 du0Var) {
        this.f3852 = du0Var;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        du0 du0Var = this.f3852;
        fu0 fu0Var = du0Var.f4615;
        int adapterPosition = du0Var.f4614.getAdapterPosition();
        if (adapterPosition == -1) {
            return true;
        }
        HostSource hostSource = (HostSource) fu0Var.f5778.get(adapterPosition);
        if (menuItem.getItemId() == R.id.action_edit) {
            HostsSourceManagement hostsSourceManagement = (HostsSourceManagement) fu0Var.f5779;
            int i2 = HostsSourceManagement.f17829;
            hostsSourceManagement.m10725(adapterPosition, hostSource, false);
            return true;
        }
        if (menuItem.getItemId() != R.id.action_delete) {
            return true;
        }
        new ei1((HostsSourceManagement) fu0Var.f5779).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.delete_record).positiveText(((HostsSourceManagement) fu0Var.f5779).getString(R.string.action_yes)).negativeText(((HostsSourceManagement) fu0Var.f5779).getString(R.string.action_no)).onPositive(new ct(this, hostSource, adapterPosition)).show();
        return true;
    }
}
