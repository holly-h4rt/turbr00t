package i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.concurrent.CountDownLatch;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t33 extends BroadcastReceiver {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ CountDownLatch f13790;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ long[] f13791;

    public t33(long[] jArr, CountDownLatch countDownLatch) {
        this.f13791 = jArr;
        this.f13790 = countDownLatch;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (getResultCode() == -1) {
            Bundle resultExtras = getResultExtras(true);
            long j = resultExtras.getLong("vpn_network");
            long[] jArr = this.f13791;
            jArr[0] = j;
            jArr[1] = resultExtras.getLong("underlying_network");
        }
        this.f13790.countDown();
    }
}
