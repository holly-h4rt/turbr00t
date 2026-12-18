package i;

import acr.browser.lightning.fragment.BookmarksFragment;
import android.os.Parcel;
import android.view.View;
import com.aspsine.multithreaddownload.StringPair;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class rf implements uf, ki1, fg0, y1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12901;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f12902;

    public /* synthetic */ rf(int i2, Object obj) {
        this.f12901 = i2;
        this.f12902 = obj;
    }

    public /* synthetic */ rf(Object obj, int i2) {
        this.f12902 = obj;
        this.f12901 = i2;
    }

    @Override // i.y1
    public boolean perform(View view, q1 q1Var) {
        boolean lambda$createAccessibilityViewCommandForState$2;
        lambda$createAccessibilityViewCommandForState$2 = ((SideSheetBehavior) this.f12902).lambda$createAccessibilityViewCommandForState$2(this.f12901, view, null);
        return lambda$createAccessibilityViewCommandForState$2;
    }

    @Override // i.fg0
    /* renamed from: ۦۖۦ */
    public void mo3961(cy cyVar) {
        eg0 eg0Var = (eg0) this.f12902;
        if (mg0.m7224(cyVar) == this.f12901) {
            eg0Var.f5026++;
            int[][] mo3577 = cyVar.mo3577();
            eg0Var.f5021 = eg0Var.f5021 + mo3577.length;
            for (int[] iArr : mo3577) {
                eg0Var.f5023 = eg0Var.f5023 + iArr.length;
                for (int i2 : iArr) {
                    ((lg0) eg0Var.f5022).m6768((i2 % eg0Var.f5025) + eg0Var.f5024);
                }
            }
            cyVar.f3920 = null;
        }
    }

    @Override // i.uf
    /* renamed from: ۦۖۨ */
    public void mo3793(Parcel parcel) {
        StringPair stringPair = (StringPair) this.f12902;
        parcel.writeInt(this.f12901);
        parcel.writeString(stringPair.getKey());
        parcel.writeString(stringPair.getVal());
        parcel.writeInt(stringPair.isBol() ? 1 : 0);
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$onCreateView$2;
        lambda$onCreateView$2 = ((BookmarksFragment) this.f12902).lambda$onCreateView$2(this.f12901, mi1Var, view, i2, charSequence);
        return lambda$onCreateView$2;
    }
}
