package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k83 extends o83 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ int f8274;

    @Override // i.o83
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo6485(float f, View view) {
        int i2 = this.f8274;
        float m7635 = m7635(f);
        switch (i2) {
            case 0:
                view.setAlpha(m7635);
                return;
            case 1:
                view.setElevation(m7635);
                return;
            case 2:
                view.setPivotX(m7635);
                return;
            case 3:
                view.setPivotY(m7635);
                return;
            case 4:
                view.setRotation(m7635);
                return;
            case 5:
                view.setRotationX(m7635);
                return;
            case 6:
                view.setRotationY(m7635);
                return;
            case 7:
                view.setScaleX(m7635);
                return;
            case 8:
                view.setScaleY(m7635);
                return;
            case 9:
                view.setTranslationX(m7635);
                return;
            case 10:
                view.setTranslationY(m7635);
                return;
            default:
                view.setTranslationZ(m7635);
                return;
        }
    }
}
