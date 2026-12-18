package i;

import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.webkit.ValueCallback;
import com.aspsine.multithreaddownload.core.Pair;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class sy0 implements ValueCallback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f13667;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13668;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f13669;

    public /* synthetic */ sy0(int i2, Object obj, Object obj2) {
        this.f13668 = i2;
        this.f13667 = obj;
        this.f13669 = obj2;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.f13668;
        Object obj2 = this.f13669;
        Object obj3 = this.f13667;
        if (i2 == 0) {
            ((vy0) obj3).mo1159(new Pair((mi1) obj2, (String) obj));
        } else if (i2 != 1) {
            ((VideoPlayerOverlay) obj3).lambda$toggleLoop$32((boolean[]) obj2, (String) obj);
        } else {
            ((MediaController) obj3).lambda$evaluateFullMediaJs$24((Runnable) obj2, (String) obj);
        }
    }
}
