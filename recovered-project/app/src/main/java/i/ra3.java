package i;

import android.text.Html;
import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.turbr00t.idm.R;
import idm.internet.download.manager.WebsiteDownloadLimit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ra3 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ sa3 f12842;

    public ra3(sa3 sa3Var) {
        this.f12842 = sa3Var;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        sa3 sa3Var = this.f12842;
        WebsiteLimit websiteLimit = sa3Var.f13417;
        mg1 mg1Var = sa3Var.f13418;
        if (menuItem.getItemId() == R.id.action_update) {
            ((WebsiteDownloadLimit) mg1Var.f9625).m10842(websiteLimit);
            return true;
        }
        if (menuItem.getItemId() != R.id.action_delete) {
            return true;
        }
        new ei1((WebsiteDownloadLimit) mg1Var.f9625).title(R.string.confirm).canceledOnTouchOutside(false).content(Html.fromHtml(((WebsiteDownloadLimit) mg1Var.f9625).getString(R.string.delete_limit_site, "\"<b>" + websiteLimit.getDomain() + "</b>\""))).positiveText(((WebsiteDownloadLimit) mg1Var.f9625).getString(R.string.action_yes)).negativeText(((WebsiteDownloadLimit) mg1Var.f9625).getString(R.string.action_no)).onPositive(new y93(this, 6)).show();
        return true;
    }
}
