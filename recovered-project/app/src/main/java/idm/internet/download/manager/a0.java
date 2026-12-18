package idm.internet.download.manager;

import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.turbr00t.idm.R;
import i.d43;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a0 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ b0 f18049;

    public a0(b0 b0Var) {
        this.f18049 = b0Var;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        b0 b0Var = this.f18049;
        MainActivity.a aVar = b0Var.f18072;
        if (menuItem.getItemId() == 1) {
            if (d43.m4371(aVar.getActivity().getApplicationContext(), b0Var.f18071.getHash(), false)) {
                d43.m4244(aVar.getActivity(), aVar.getString(R.string.copy_hash_clipboard_success), 1);
            } else {
                d43.m4315(aVar.getActivity(), aVar.getString(R.string.copy_hash_clipboard_failure), 1);
            }
        }
        return true;
    }
}
