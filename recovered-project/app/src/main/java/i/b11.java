package i;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.ImageFilterButton;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class b11 extends ViewOutlineProvider {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ImageFilterButton f2949;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2950;

    public /* synthetic */ b11(ImageFilterButton imageFilterButton, int i2) {
        this.f2950 = i2;
        this.f2949 = imageFilterButton;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int width;
        int height;
        float min;
        int i2 = this.f2950;
        ImageFilterButton imageFilterButton = this.f2949;
        if (i2 != 0) {
            width = imageFilterButton.getWidth();
            height = imageFilterButton.getHeight();
            min = imageFilterButton.f773;
        } else {
            width = imageFilterButton.getWidth();
            height = imageFilterButton.getHeight();
            min = (Math.min(width, height) * imageFilterButton.f774) / 2.0f;
        }
        outline.setRoundRect(0, 0, width, height, min);
    }
}
