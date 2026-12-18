package androidx.cardview.widget;

import android.graphics.Rect;
import i.b72;
import i.zn;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class a implements zn {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ CardView f634;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public b72 f635;

    public a(CardView cardView) {
        this.f634 = cardView;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2126(int i2, int i3, int i4, int i5) {
        CardView cardView = this.f634;
        cardView.mShadowBounds.set(i2, i3, i4, i5);
        Rect rect = cardView.mContentPadding;
        super/*android.view.View*/.setPadding(i2 + rect.left, i3 + rect.top, i4 + rect.right, i5 + rect.bottom);
    }
}
