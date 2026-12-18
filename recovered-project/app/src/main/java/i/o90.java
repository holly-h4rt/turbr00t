package i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o90 extends BroadcastReceiver {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ boolean f10614;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ long f10615;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f10616;

    public o90(DownloadService downloadService, long j, boolean z) {
        this.f10616 = downloadService;
        this.f10615 = j;
        this.f10614 = z;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ArrayList arrayList;
        kr2 kr2Var = DownloadService.f17625;
        DownloadService downloadService = this.f10616;
        long j = this.f10615;
        if (downloadService.m10617(j)) {
            try {
                if (getResultCode() != 0) {
                    downloadService.m10587();
                } else {
                    downloadService.f17654.set(!this.f10614 || ((arrayList = downloadService.f17664) != null && arrayList.size() > 0));
                    downloadService.m10686(j);
                }
            } catch (Exception unused) {
            }
        }
    }
}
