package i;

import android.graphics.Rect;
import android.transition.Transition;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class np0 extends Transition.EpicenterCallback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Rect f10335;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f10336;

    public /* synthetic */ np0(int i2, Rect rect) {
        this.f10336 = i2;
        this.f10335 = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public final Rect onGetEpicenter(Transition transition) {
        int i2 = this.f10336;
        Rect rect = this.f10335;
        if (i2 == 0 || !rect.isEmpty()) {
            return rect;
        }
        return null;
    }
}
