package i;

import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsSourceManagement;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class du0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ eu0 f4614;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ fu0 f4615;

    public du0(fu0 fu0Var, eu0 eu0Var) {
        this.f4615 = fu0Var;
        this.f4614 = eu0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        HostsSourceManagement hostsSourceManagement = (HostsSourceManagement) this.f4615.f5779;
        if (this.f4614.getAdapterPosition() != -1) {
            PopupMenu popupMenu = new PopupMenu(hostsSourceManagement, view);
            hostsSourceManagement.getMenuInflater().inflate(R.menu.menu_hosts_source_row, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(new cu0(this));
            popupMenu.show();
        }
    }
}
