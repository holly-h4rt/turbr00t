package i;

import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Collections;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ig1 implements li1, di1, PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7251;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ idm.internet.download.manager.b2 f7252;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f7253;

    public /* synthetic */ ig1(idm.internet.download.manager.b2 b2Var, DownloadInfo downloadInfo, int i2) {
        this.f7251 = i2;
        this.f7252 = b2Var;
        this.f7253 = downloadInfo;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ei1 negativeText;
        ig1 ig1Var;
        int i2 = this.f7251;
        DownloadInfo downloadInfo = this.f7253;
        idm.internet.download.manager.b2 b2Var = this.f7252;
        if (i2 == 0) {
            MainActivity.a aVar = b2Var.f18083.f18153;
            aVar.getActivity().startActivityForResult(new Intent(aVar.getActivity(), (Class<?>) rz0.m8960(aVar.getActivity(), false)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(131072).putExtra("extra_download_info_list", new ArrayList(Collections.singletonList(downloadInfo.clone(true)))), R.styleable.AppCompatTheme_windowFixedHeightMajor);
            return;
        }
        if (i2 == 12 || i2 == 2) {
            b2Var.f18083.f18153.m10814(downloadInfo, false);
            return;
        }
        int i3 = 7;
        if (i2 != 3) {
            if (i2 == 6) {
                DownloadService.m10556(b2Var.f18083.f18153.getActivity().getApplicationContext(), downloadInfo);
                return;
            }
            if (i2 != 7) {
                int i4 = 8;
                if (i2 != 8) {
                    MainActivity.a aVar2 = b2Var.f18083.f18153;
                    negativeText = new ei1(aVar2.getActivity()).canceledOnTouchOutside(false).title(aVar2.getString(com.turbr00t.idm.R.string.confirm)).content(aVar2.getString(com.turbr00t.idm.R.string.q_redownload_selected_files)).positiveText(aVar2.getString(com.turbr00t.idm.R.string.action_yes)).negativeText(aVar2.getString(com.turbr00t.idm.R.string.action_no));
                    ig1Var = new ig1(b2Var, downloadInfo, i4);
                }
            }
            b2Var.f18083.f18153.m10814(downloadInfo, true);
            return;
        }
        MainActivity.a aVar3 = b2Var.f18083.f18153;
        negativeText = new ei1(aVar3.getActivity()).canceledOnTouchOutside(false).title(aVar3.getString(com.turbr00t.idm.R.string.confirm)).content(aVar3.getString(com.turbr00t.idm.R.string.q_redownload_selected_files)).positiveText(aVar3.getString(com.turbr00t.idm.R.string.action_yes)).negativeText(aVar3.getString(com.turbr00t.idm.R.string.action_no));
        ig1Var = new ig1(b2Var, downloadInfo, i3);
        negativeText.onPositive(ig1Var).show();
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f7252.f18083.f18153.m10817(this.f7253, menuItem);
        return true;
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        int i2 = this.f7251;
        DownloadInfo downloadInfo = this.f7253;
        idm.internet.download.manager.b2 b2Var = this.f7252;
        if (i2 == 1 || i2 != 5) {
            b2Var.f18083.f18153.m10812(downloadInfo, true);
        } else {
            b2Var.f18083.f18153.m10812(downloadInfo, false);
        }
    }
}
