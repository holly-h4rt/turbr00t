package acr.browser.lightning.activity;

import acr.browser.lightning.activity.TextViewerActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class a1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TextViewerActivity.QueryTextListener f8;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f9;

    public /* synthetic */ a1(TextViewerActivity.QueryTextListener queryTextListener, int i2, int i3) {
        this.f7 = i3;
        this.f8 = queryTextListener;
        this.f9 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f7;
        int i3 = this.f9;
        TextViewerActivity.QueryTextListener queryTextListener = this.f8;
        if (i2 == 0) {
            TextViewerActivity.QueryTextListener.m916(queryTextListener, i3);
        } else if (i2 != 1) {
            TextViewerActivity.QueryTextListener.m917(queryTextListener, i3);
        } else {
            TextViewerActivity.QueryTextListener.m918(queryTextListener, i3);
        }
    }
}
