package idm.internet.download.manager;

import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18183;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18184;

    public i0(MainActivity.a aVar, DownloadInfo downloadInfo) {
        this.f18184 = aVar;
        this.f18183 = downloadInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MainActivity.a aVar = this.f18184;
        PopupMenu popupMenu = new PopupMenu(aVar.getActivity(), view);
        popupMenu.getMenu().add(1, 1, 1, aVar.getString(R.string.copy_path_clipboard));
        popupMenu.setOnMenuItemClickListener(new h0(this));
        popupMenu.show();
    }
}
