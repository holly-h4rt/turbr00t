package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q83 extends u83 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final /* synthetic */ int f12123;

    @Override // i.u83
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean mo8373(float f, long j, View view, zf zfVar) {
        int i2 = this.f12123;
        float m9452 = m9452(f, j, view, zfVar);
        switch (i2) {
            case 0:
                view.setAlpha(m9452);
                break;
            case 1:
                view.setElevation(m9452);
                break;
            case 2:
                view.setRotation(m9452);
                break;
            case 3:
                view.setRotationX(m9452);
                break;
            case 4:
                view.setRotationY(m9452);
                break;
            case 5:
                view.setScaleX(m9452);
                break;
            case 6:
                view.setScaleY(m9452);
                break;
            case 7:
                view.setTranslationX(m9452);
                break;
            case 8:
                view.setTranslationY(m9452);
                break;
            default:
                view.setTranslationZ(m9452);
                break;
        }
        return this.f14496;
    }
}
