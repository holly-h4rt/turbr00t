package i;

import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class re implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12894;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f12895;

    public /* synthetic */ re(mi1 mi1Var, int i2) {
        this.f12894 = i2;
        this.f12895 = mi1Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f12894;
        mi1 mi1Var = this.f12895;
        switch (i2) {
            case 0:
            case 1:
                mi1Var.dismiss();
                return;
            case 2:
                qk0.m8569(mi1Var);
                return;
            case 3:
                int i3 = Downloader.f17708;
                break;
            case 4:
                qk0.m8569(mi1Var);
                return;
            case 5:
                break;
            case 6:
                int i4 = MainActivity.f17890;
                break;
            default:
                if (!mi1Var.isShowing()) {
                    return;
                }
                mi1Var.dismiss();
                return;
        }
        qk0.m8569(mi1Var);
    }
}
