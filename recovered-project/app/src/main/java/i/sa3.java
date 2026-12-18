package i;

import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.turbr00t.idm.R;
import idm.internet.download.manager.WebsiteDownloadLimit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sa3 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ WebsiteLimit f13417;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mg1 f13418;

    public sa3(mg1 mg1Var, WebsiteLimit websiteLimit) {
        this.f13418 = mg1Var;
        this.f13417 = websiteLimit;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WebsiteDownloadLimit websiteDownloadLimit = (WebsiteDownloadLimit) this.f13418.f9625;
        PopupMenu popupMenu = new PopupMenu(websiteDownloadLimit, view);
        websiteDownloadLimit.getMenuInflater().inflate(R.menu.menu_password_row, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new ra3(this));
        popupMenu.show();
    }
}
