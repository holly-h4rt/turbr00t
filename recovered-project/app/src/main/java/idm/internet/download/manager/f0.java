package idm.internet.download.manager;

import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.turbr00t.idm.R;
import i.d43;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f0 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ g0 f18171;

    public f0(g0 g0Var) {
        this.f18171 = g0Var;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        g0 g0Var = this.f18171;
        MainActivity.a aVar = g0Var.f18175;
        if (menuItem.getItemId() == 1) {
            if (d43.m4371(aVar.getActivity().getApplicationContext(), g0Var.f18174.getUri(), false)) {
                d43.m4244(aVar.getActivity(), aVar.getString(R.string.download_link_copied), 1);
            } else {
                d43.m4315(aVar.getActivity(), aVar.getString(R.string.download_link_not_copied), 1);
            }
        }
        return true;
    }
}
