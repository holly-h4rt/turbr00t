package i;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class s52 {
    public static Handler getHandler(Handler handler) {
        return handler == null ? new Handler(Looper.getMainLooper()) : handler;
    }

    public final void callbackFailAsync(int i2, Handler handler) {
        getHandler(handler).post(new h3(i2, 6, this));
    }

    public final void callbackSuccessAsync(Typeface typeface, Handler handler) {
        getHandler(handler).post(new bt1(9, this, typeface));
    }

    public abstract void onFontRetrievalFailed(int i2);

    public abstract void onFontRetrieved(Typeface typeface);
}
