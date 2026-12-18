package i;

import android.text.Html;
import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DomainPartLimitActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class i80 implements PopupMenu.OnMenuItemClickListener, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ j80 f7078;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DomainPartLimit f7079;

    public /* synthetic */ i80(j80 j80Var, DomainPartLimit domainPartLimit) {
        this.f7078 = j80Var;
        this.f7079 = domainPartLimit;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        DomainPartLimit domainPartLimit = this.f7079;
        DomainPartLimitActivity domainPartLimitActivity = this.f7078.f7635;
        try {
            new d60(domainPartLimitActivity, new qf(domainPartLimit)).execute();
        } catch (Exception e) {
            d43.m4315(domainPartLimitActivity.getApplicationContext(), e.getMessage(), 1);
        }
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        j80 j80Var = this.f7078;
        DomainPartLimitActivity domainPartLimitActivity = j80Var.f7635;
        int itemId = menuItem.getItemId();
        DomainPartLimit domainPartLimit = this.f7079;
        if (itemId == R.id.action_update) {
            domainPartLimitActivity.m10506(domainPartLimit);
            return true;
        }
        if (menuItem.getItemId() != R.id.action_delete) {
            return true;
        }
        new ei1(domainPartLimitActivity).title(R.string.confirm).canceledOnTouchOutside(false).content(Html.fromHtml(domainPartLimitActivity.getString(R.string.delete_limit_site, "\"<b>" + domainPartLimit.getDomain() + "</b>\""))).positiveText(domainPartLimitActivity.getString(R.string.action_yes)).negativeText(domainPartLimitActivity.getString(R.string.action_no)).onPositive(new i80(j80Var, domainPartLimit)).show();
        return true;
    }
}
