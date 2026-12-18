package acr.browser.lightning.activity;

import acr.browser.lightning.activity.ReadingActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class y0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f223;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ReadingActivity.QueryTextListener f224;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f225;

    public /* synthetic */ y0(ReadingActivity.QueryTextListener queryTextListener, int i2, int i3) {
        this.f223 = i3;
        this.f224 = queryTextListener;
        this.f225 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f223;
        int i3 = this.f225;
        ReadingActivity.QueryTextListener queryTextListener = this.f224;
        if (i2 == 0) {
            ReadingActivity.QueryTextListener.m861(queryTextListener, i3);
        } else if (i2 != 1) {
            ReadingActivity.QueryTextListener.m860(queryTextListener, i3);
        } else {
            ReadingActivity.QueryTextListener.m859(queryTextListener, i3);
        }
    }
}
