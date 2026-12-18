package i;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h6 {
    Animatable2.AnimationCallback mPlatformCallback;

    public Animatable2.AnimationCallback getPlatformCallback() {
        if (this.mPlatformCallback == null) {
            this.mPlatformCallback = new g6(this);
        }
        return this.mPlatformCallback;
    }

    public abstract void onAnimationEnd(Drawable drawable);

    public void onAnimationStart(Drawable drawable) {
    }
}
