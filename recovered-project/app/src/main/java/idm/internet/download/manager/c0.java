package idm.internet.download.manager;

import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import i.hu0;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18146;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18147;

    public c0(MainActivity.a aVar, DownloadInfo downloadInfo) {
        this.f18147 = aVar;
        this.f18146 = downloadInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MainActivity.a aVar = this.f18147;
        PopupMenu popupMenu = new PopupMenu(aVar.getActivity(), view);
        popupMenu.getMenu().add(1, 1, 1, aVar.getString(R.string.open_link_browser));
        popupMenu.getMenu().add(1, 2, 1, aVar.getString(R.string.copy_page_url_clipboard));
        popupMenu.setOnMenuItemClickListener(new hu0(18, this, this.f18146));
        popupMenu.show();
    }
}
