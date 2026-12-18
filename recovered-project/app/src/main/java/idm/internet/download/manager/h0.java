package idm.internet.download.manager;

import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.turbr00t.idm.R;
import i.d43;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h0 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ i0 f18179;

    public h0(i0 i0Var) {
        this.f18179 = i0Var;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        i0 i0Var = this.f18179;
        MainActivity.a aVar = i0Var.f18184;
        if (menuItem.getItemId() == 1) {
            if (d43.m4371(aVar.getActivity().getApplicationContext(), i0Var.f18183.getDir(), false)) {
                d43.m4244(aVar.getActivity(), aVar.getString(R.string.copy_path_clipboard_success), 1);
            } else {
                d43.m4315(aVar.getActivity(), aVar.getString(R.string.copy_path_clipboard_failure), 1);
            }
        }
        return true;
    }
}
