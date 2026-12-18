package i;

import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class rc1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12865;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f12866;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f12867;

    public /* synthetic */ rc1(MainActivity mainActivity, int i2, int i3) {
        this.f12865 = i3;
        this.f12866 = mainActivity;
        this.f12867 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f12865;
        int i3 = this.f12867;
        MainActivity mainActivity = this.f12866;
        if (i2 != 0) {
            int i4 = MainActivity.f17890;
            mainActivity.setRequestedOrientation(i3);
        } else {
            int i5 = MainActivity.f17890;
            mainActivity.m10782(false, i3 == 149);
        }
    }
}
