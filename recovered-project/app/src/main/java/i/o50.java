package i;

import android.app.Activity;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o50 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f10549;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Activity f10550;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f10551;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ List f10552;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f10553;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(mi1 mi1Var, Activity activity, DownloadInfo downloadInfo, boolean z, List list, mi1 mi1Var2) {
        super(mi1Var);
        this.f10550 = activity;
        this.f10551 = downloadInfo;
        this.f10553 = z;
        this.f10552 = list;
        this.f10549 = mi1Var2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        oc2 oc2Var;
        ArrayList m7394 = mz.m7342(this.f10550).m7394();
        ArrayList arrayList = new ArrayList(m7394.size());
        Iterator it = m7394.iterator();
        while (it.hasNext()) {
            DownloadInfo downloadInfo = (DownloadInfo) it.next();
            if (downloadInfo.isSecureUri() && !downloadInfo.isFinished() && !downloadInfo.isTorrent()) {
                DownloadInfo downloadInfo2 = this.f10551;
                if (!d43.m4339(downloadInfo2.getUUID(), downloadInfo.getUUID())) {
                    if (!this.f10553) {
                        if (downloadInfo2.getLength() <= 0 || downloadInfo.getLength() <= 0 || downloadInfo2.isM3u8() || downloadInfo.isM3u8()) {
                            oc2Var = new oc2(downloadInfo, downloadInfo.getName());
                        } else if (downloadInfo2.getLength() == downloadInfo.getLength()) {
                            oc2Var = new oc2(downloadInfo, downloadInfo.getName());
                        }
                        arrayList.add(oc2Var);
                    } else if (downloadInfo2.isM3u8() && downloadInfo.isM3u8()) {
                        if (TextUtils.isEmpty(downloadInfo.getIdentifier())) {
                            oc2Var = new oc2(downloadInfo, downloadInfo.getName());
                        } else if (d43.m4321(downloadInfo.getIdentifier(), downloadInfo2.getIdentifier())) {
                            oc2Var = new oc2(downloadInfo, downloadInfo.getName());
                        }
                        arrayList.add(oc2Var);
                    } else {
                        if (downloadInfo2.getLength() <= 0 || downloadInfo.getLength() <= 0 || downloadInfo2.isM3u8()) {
                            oc2Var = new oc2(downloadInfo, downloadInfo.getName());
                        } else if (downloadInfo2.getLength() == downloadInfo.getLength()) {
                            oc2Var = new oc2(downloadInfo, downloadInfo.getName());
                        }
                        arrayList.add(oc2Var);
                    }
                }
            }
        }
        Collections.sort(arrayList, new k1(13));
        return arrayList;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        List<? extends gi1> list = (List) obj;
        int size = list.size();
        Activity activity = this.f10550;
        (size == 0 ? new ei1(activity).title(R.string.information).content(R.string.no_matching_link_found).positiveText(R.string.action_ok) : new ei1(activity).autoDismiss(false).title(R.string.refresh_link).canceledOnTouchOutside(false).itemObjects(list).itemsCallbackSingleChoice(-1, new l50(0)).negativeText(R.string.action_cancel).positiveText(R.string.update).onNegative(new l50(1)).onPositive(new ti(this, list, activity, this.f10551, this.f10552, this.f10549, 5))).show();
    }
}
