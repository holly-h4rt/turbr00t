package i;

import android.graphics.Rect;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class up0 extends rs2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Rect f14804;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14805;

    public /* synthetic */ up0(int i2, Rect rect) {
        this.f14805 = i2;
        this.f14804 = rect;
    }

    @Override // i.rs2
    /* renamed from: ۦۖ۫ */
    public final Rect mo8898() {
        int i2 = this.f14805;
        Rect rect = this.f14804;
        if (i2 == 0 || !rect.isEmpty()) {
            return rect;
        }
        return null;
    }
}
