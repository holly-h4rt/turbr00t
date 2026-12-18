package i;

import android.os.DeadObjectException;
import android.os.RemoteException;
import idm.internet.download.manager.BannerView;
import idm.internet.download.manager.MainActivity;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fg extends TimerTask {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5585;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5586;

    public /* synthetic */ fg(Object obj, int i2) {
        this.f5585 = i2;
        this.f5586 = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        int i2 = this.f5585;
        Object obj = this.f5586;
        if (i2 == 0) {
            BannerView bannerView = (BannerView) obj;
            if (bannerView.getVisibility() == 8) {
                bannerView.f17569.cancel();
            }
            bannerView.f17576.post(new zh1(this, 2));
            return;
        }
        if (i2 == 1) {
            ((rq2) ((yy) obj).f17017).run();
            return;
        }
        MainActivity mainActivity = (MainActivity) obj;
        AtomicBoolean atomicBoolean = mainActivity.f17939;
        try {
            a01 a01Var = mainActivity.f17930;
            if (a01Var != null) {
                try {
                    MainActivity.m10764(mainActivity, a01Var.mo3309());
                } catch (DeadObjectException unused) {
                    mainActivity.f17930 = null;
                } catch (RemoteException | Exception unused2) {
                }
            } else if (rz0.m9012(mainActivity.getApplicationContext())) {
                MainActivity.m10769(mainActivity);
            } else if (atomicBoolean.get()) {
                atomicBoolean.set(false);
                new rg1(mainActivity).execute();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
