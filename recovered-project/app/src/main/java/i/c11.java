package i;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.ImageFilterView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class c11 extends ViewOutlineProvider {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ImageFilterView f3525;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3526;

    public /* synthetic */ c11(ImageFilterView imageFilterView, int i2) {
        this.f3526 = i2;
        this.f3525 = imageFilterView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int width;
        int height;
        float min;
        int i2 = this.f3526;
        ImageFilterView imageFilterView = this.f3525;
        if (i2 != 0) {
            width = imageFilterView.getWidth();
            height = imageFilterView.getHeight();
            min = imageFilterView.f785;
        } else {
            width = imageFilterView.getWidth();
            height = imageFilterView.getHeight();
            min = (Math.min(width, height) * imageFilterView.f784) / 2.0f;
        }
        outline.setRoundRect(0, 0, width, height, min);
    }
}
