package idm.internet.download.manager;

import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.turbr00t.idm.R;
import i.d43;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d0 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ e0 f18155;

    public d0(e0 e0Var) {
        this.f18155 = e0Var;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        e0 e0Var = this.f18155;
        MainActivity.a aVar = e0Var.f18167;
        if (menuItem.getItemId() == 1) {
            if (d43.m4371(aVar.getActivity().getApplicationContext(), e0Var.f18166.getName(), false)) {
                d43.m4244(aVar.getActivity(), aVar.getString(R.string.copy_filename_clipboard_success), 1);
            } else {
                d43.m4315(aVar.getActivity(), aVar.getString(R.string.copy_filename_clipboard_failure), 1);
            }
        }
        return true;
    }
}
