package i;

import android.window.OnBackInvokedCallback;
import com.google.android.material.motion.MaterialBackHandler;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class g8 implements OnBackInvokedCallback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f5994;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f5995;

    public /* synthetic */ g8(Object obj, int i2) {
        this.f5995 = i2;
        this.f5994 = obj;
    }

    public final void onBackInvoked() {
        int i2 = this.f5995;
        Object obj = this.f5994;
        if (i2 == 0) {
            ((n8) obj).m7503();
            return;
        }
        if (i2 == 1) {
            ((MaterialBackHandler) obj).handleBackInvoked();
        } else if (i2 != 2) {
            ((Runnable) obj).run();
        } else {
            ((lq0) obj).invoke();
        }
    }
}
