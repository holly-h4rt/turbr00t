package idm.internet.download.manager;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.ii1;
import i.mi1;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q0 implements ii1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18244;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18245;

    public q0(MainActivity.a aVar, DownloadInfo downloadInfo) {
        this.f18245 = aVar;
        this.f18244 = downloadInfo;
    }

    @Override // i.ii1
    /* renamed from: ۦۖ۬ */
    public final void mo5475(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        FragmentActivity activity;
        Intent putExtra;
        int i3;
        MainActivity.a aVar = this.f18245;
        if (i2 == 0) {
            activity = aVar.getActivity();
            Intent putExtra2 = new Intent(aVar.getActivity(), (Class<?>) FolderPicker.class).putExtra("type", 140);
            c2 c2Var = aVar.f17957;
            c2Var.getClass();
            putExtra = putExtra2.putExtra("extra_return_object", new ArrayList(c2Var.f18151.keySet()));
            i3 = 133;
        } else if (i2 != 1) {
            if (i2 == 2) {
                aVar.m10805(this.f18244);
            }
            aVar.m10806(false, true);
        } else {
            activity = aVar.getActivity();
            Intent putExtra3 = new Intent(aVar.getActivity(), (Class<?>) FolderPicker.class).putExtra("type", 140);
            c2 c2Var2 = aVar.f17957;
            c2Var2.getClass();
            putExtra = putExtra3.putExtra("extra_return_object", new ArrayList(c2Var2.f18151.keySet()));
            i3 = 134;
        }
        activity.startActivityForResult(putExtra, i3);
        aVar.m10806(false, true);
    }
}
