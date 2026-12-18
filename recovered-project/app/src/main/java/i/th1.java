package i;

import android.graphics.drawable.Drawable;
import com.google.android.material.button.MaterialButton;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class th1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14081;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialButton f14082;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Drawable f14083;

    public /* synthetic */ th1(MaterialButton materialButton, Drawable drawable, int i2) {
        this.f14081 = i2;
        this.f14082 = materialButton;
        this.f14083 = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14081;
        Drawable drawable = this.f14083;
        MaterialButton materialButton = this.f14082;
        if (i2 != 0) {
            MaterialButton.m2836(materialButton, drawable);
        } else {
            MaterialButton.m2834(materialButton, drawable);
        }
    }
}
