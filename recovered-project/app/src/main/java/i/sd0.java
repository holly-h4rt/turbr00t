package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sd0 extends jl0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13432;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sd0(String str, int i2) {
        super(str);
        this.f13432 = i2;
    }

    @Override // i.jl0
    public final float getValue(Object obj) {
        View view = (View) obj;
        switch (this.f13432) {
            case 0:
                return view.getAlpha();
            case 1:
                return view.getTranslationX();
            case 2:
                return view.getTranslationY();
            case 3:
                return view.getScaleX();
            case 4:
                return view.getScaleY();
            case 5:
                return view.getRotation();
            case 6:
                return view.getRotationX();
            default:
                return view.getRotationY();
        }
    }

    @Override // i.jl0
    public final void setValue(Object obj, float f) {
        View view = (View) obj;
        switch (this.f13432) {
            case 0:
                view.setAlpha(f);
                return;
            case 1:
                view.setTranslationX(f);
                return;
            case 2:
                view.setTranslationY(f);
                return;
            case 3:
                view.setScaleX(f);
                return;
            case 4:
                view.setScaleY(f);
                return;
            case 5:
                view.setRotation(f);
                return;
            case 6:
                view.setRotationX(f);
                return;
            default:
                view.setRotationY(f);
                return;
        }
    }
}
