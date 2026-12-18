package idm.internet.download.manager;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.ii1;
import i.mi1;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b1 implements ii1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18073;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18074;

    public b1(MainActivity.a aVar, DownloadInfo downloadInfo) {
        this.f18074 = aVar;
        this.f18073 = downloadInfo;
    }

    @Override // i.ii1
    /* renamed from: ۦۖ۬ */
    public final void mo5475(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        FragmentActivity activity;
        Intent putExtra;
        int i3;
        DownloadInfo downloadInfo = this.f18073;
        MainActivity.a aVar = this.f18074;
        if (i2 == 0) {
            activity = aVar.getActivity();
            putExtra = new Intent(aVar.getActivity(), (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("extra_data", downloadInfo.getUUID());
            i3 = 133;
        } else if (i2 != 1) {
            if (i2 == 2) {
                aVar.m10805(downloadInfo);
            }
            aVar.m10806(false, true);
        } else {
            activity = aVar.getActivity();
            putExtra = new Intent(aVar.getActivity(), (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("extra_data", downloadInfo.getUUID());
            i3 = 134;
        }
        activity.startActivityForResult(putExtra, i3);
        aVar.m10806(false, true);
    }
}
