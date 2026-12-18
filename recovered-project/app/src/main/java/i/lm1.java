package i;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.MotionLabel;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lm1 extends ViewOutlineProvider {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ MotionLabel f9045;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9046;

    public /* synthetic */ lm1(MotionLabel motionLabel, int i2) {
        this.f9046 = i2;
        this.f9045 = motionLabel;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int width;
        int height;
        float min;
        int i2 = this.f9046;
        MotionLabel motionLabel = this.f9045;
        if (i2 != 0) {
            width = motionLabel.getWidth();
            height = motionLabel.getHeight();
            min = motionLabel.f816;
        } else {
            width = motionLabel.getWidth();
            height = motionLabel.getHeight();
            min = (Math.min(width, height) * motionLabel.f815) / 2.0f;
        }
        outline.setRoundRect(0, 0, width, height, min);
    }
}
