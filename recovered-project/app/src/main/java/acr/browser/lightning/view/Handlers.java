package acr.browser.lightning.view;

import android.os.Handler;
import android.os.Looper;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class Handlers {
    public static final Handler MAIN;

    static {
        if (Looper.getMainLooper() == null) {
            Looper.prepareMainLooper();
        }
        MAIN = new Handler(Looper.getMainLooper());
    }

    private Handlers() {
    }
}
