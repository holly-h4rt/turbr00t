package i;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.MotionButton;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class gm1 extends ViewOutlineProvider {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ MotionButton f6246;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f6247;

    public /* synthetic */ gm1(MotionButton motionButton, int i2) {
        this.f6247 = i2;
        this.f6246 = motionButton;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int width;
        int height;
        float min;
        int i2 = this.f6247;
        MotionButton motionButton = this.f6246;
        if (i2 != 0) {
            width = motionButton.getWidth();
            height = motionButton.getHeight();
            min = motionButton.f811;
        } else {
            width = motionButton.getWidth();
            height = motionButton.getHeight();
            min = (Math.min(width, height) * motionButton.f810) / 2.0f;
        }
        outline.setRoundRect(0, 0, width, height, min);
    }
}
