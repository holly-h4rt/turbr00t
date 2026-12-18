package i;

import android.text.Html;
import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.util.Credential;
import com.turbr00t.idm.R;
import idm.internet.download.manager.SavedPasswords;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bb2 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ cb2 f3117;

    public bb2(cb2 cb2Var) {
        this.f3117 = cb2Var;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        cb2 cb2Var = this.f3117;
        Credential credential = cb2Var.f3639;
        mg1 mg1Var = cb2Var.f3640;
        if (menuItem.getItemId() == R.id.action_update) {
            ((SavedPasswords) mg1Var.f9625).m10827(credential);
            return true;
        }
        if (menuItem.getItemId() != R.id.action_delete) {
            return true;
        }
        new ei1((SavedPasswords) mg1Var.f9625).title(R.string.confirm).canceledOnTouchOutside(false).content(Html.fromHtml(((SavedPasswords) mg1Var.f9625).getString(R.string.delete_password_site, "\"<b>" + credential.getDomain() + "</b>\""))).positiveText(((SavedPasswords) mg1Var.f9625).getString(R.string.action_yes)).negativeText(((SavedPasswords) mg1Var.f9625).getString(R.string.action_no)).onPositive(new ed1(this, 16)).show();
        return true;
    }
}
