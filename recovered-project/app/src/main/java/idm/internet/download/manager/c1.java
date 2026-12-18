package idm.internet.download.manager;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import i.d43;
import i.kr0;
import i.mi1;
import i.ng1;
import i.rz0;
import i.t80;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f18148;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f18149;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ d1 f18150;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(d1 d1Var, FragmentActivity fragmentActivity, mi1 mi1Var) {
        super(fragmentActivity);
        this.f18150 = d1Var;
        this.f18149 = mi1Var;
        this.f18148 = true;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        mi1 mi1Var = this.f18149;
        d1 d1Var = this.f18150;
        MainActivity.a aVar = d1Var.f18157;
        ArrayList arrayList = d1Var.f18156;
        Context applicationContext = aVar.getActivity() != null ? aVar.getActivity().getApplicationContext() : null;
        if (applicationContext != null) {
            try {
                HashMap hashMap = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                MainActivity mainActivity = aVar.getActivity() instanceof MainActivity ? (MainActivity) aVar.getActivity() : null;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    DownloadInfo downloadInfo = (DownloadInfo) it.next();
                    DownloadInfo downloadInfo2 = mainActivity != null ? (DownloadInfo) mainActivity.f17892.get(downloadInfo.getUUID()) : null;
                    if (downloadInfo2 == null) {
                        arrayList2.add(downloadInfo);
                    } else if (downloadInfo2.isInProgressTorrentWithoutQueued() || (downloadInfo2.isSystemDownload() && !downloadInfo2.isFinished())) {
                        arrayList2.add(downloadInfo2);
                    } else {
                        arrayList3.add(downloadInfo2);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = DownloadService.m10546(applicationContext, aVar.getActivity() instanceof MainActivity ? ((MainActivity) aVar.getActivity()).f17930 : null, arrayList3, mi1Var.m7287() != null && mi1Var.m7287().length > 0).iterator();
                while (it2.hasNext()) {
                    DownloadInfo downloadInfo3 = (DownloadInfo) it2.next();
                    arrayList4.add(downloadInfo3.getUUID());
                    if (!TextUtils.isEmpty(downloadInfo3.getHash())) {
                        hashMap.put(downloadInfo3.getUUID(), downloadInfo3.getHash());
                    }
                }
                if (arrayList2.size() > 0) {
                    DownloadService.m10562(applicationContext, arrayList2, mi1Var.m7287() != null && mi1Var.m7287().length > 0);
                }
                if (hashMap.size() > 0) {
                    DownloadService.m10567(applicationContext, hashMap);
                }
                this.f18148 = t80.m9252().m9257().m7370(arrayList4);
                if (arrayList2.size() > 0) {
                    SystemClock.sleep(2000L);
                }
            } catch (Throwable unused) {
                this.f18148 = false;
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                rz0.m9051(applicationContext, (DownloadInfo) it3.next());
            }
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r6) {
        d1 d1Var = this.f18150;
        MainActivity.a aVar = d1Var.f18157;
        try {
            if (aVar.getActivity() instanceof MainActivity) {
                if (this.f18148) {
                    MainActivity.m10762((MainActivity) aVar.getActivity(), d1Var.f18156);
                } else {
                    d43.m4315(aVar.getActivity(), aVar.getString(R.string.some_error_occurred), 1);
                    MainActivity mainActivity = (MainActivity) aVar.getActivity();
                    Objects.requireNonNull(mainActivity);
                    new ng1(mainActivity, false, 0).execute();
                }
            }
        } catch (Exception unused) {
        }
        aVar.m10806(false, true);
        super.onPostExecute(r6);
    }
}
