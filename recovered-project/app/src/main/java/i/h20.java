package i;

import acr.browser.lightning.view.JSInterface;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class h20 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6418;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f6419;

    public /* synthetic */ h20(int i2, ArrayList arrayList) {
        this.f6418 = i2;
        this.f6419 = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6418;
        ArrayList arrayList = this.f6419;
        if (i2 != 0) {
            JSInterface.lambda$pageStarted$2(arrayList);
        } else {
            mp0.m7309(4, arrayList);
        }
    }
}
