package i;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.anthonycr.progress.AnimatedProgressBar;
import java.util.ArrayDeque;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k6 extends Animation {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f8217;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f8218;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ AnimatedProgressBar f8219;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f8220;

    public k6(AnimatedProgressBar animatedProgressBar, int i2, int i3, int i4) {
        this.f8219 = animatedProgressBar;
        this.f8217 = i2;
        this.f8218 = i3;
        this.f8220 = i4;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        AnimatedProgressBar animatedProgressBar = this.f8219;
        ArrayDeque arrayDeque = animatedProgressBar.f1771;
        int i2 = this.f8217 + ((int) (this.f8218 * f));
        if (i2 <= this.f8220) {
            animatedProgressBar.f1775 = i2;
            animatedProgressBar.invalidate();
        }
        if (Math.abs(1.0f - f) < 1.0E-5d) {
            if (animatedProgressBar.f1772 >= 100) {
                animatedProgressBar.animate().alpha(0.0f).setDuration(200L).setInterpolator(animatedProgressBar.f1769).start();
            }
            if (arrayDeque.isEmpty()) {
                return;
            }
            animatedProgressBar.startAnimation((Animation) arrayDeque.poll());
        }
    }

    @Override // android.view.animation.Animation
    public final boolean willChangeBounds() {
        return false;
    }

    @Override // android.view.animation.Animation
    public final boolean willChangeTransformationMatrix() {
        return false;
    }
}
