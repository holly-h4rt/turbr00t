package i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n90 extends BroadcastReceiver {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f10114;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ long f10115;

    public n90(DownloadService downloadService, long j) {
        this.f10114 = downloadService;
        this.f10115 = j;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        kr2 kr2Var = DownloadService.f17625;
        DownloadService downloadService = this.f10114;
        long j = this.f10115;
        if (downloadService.m10617(j)) {
            try {
                if (getResultCode() != 0) {
                    downloadService.m10587();
                    return;
                }
                AtomicBoolean atomicBoolean = downloadService.f17654;
                ArrayList arrayList = downloadService.f17664;
                atomicBoolean.set(arrayList != null && arrayList.size() > 0);
                downloadService.m10686(j);
            } catch (Exception unused) {
            }
        }
    }
}
