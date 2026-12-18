package androidx.fragment.app;

import i.cp0;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class t implements cp0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ FragmentManager f1170;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f1171;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f1172;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f1173;

    public t(FragmentManager fragmentManager, String str, int i2, int i3) {
        this.f1170 = fragmentManager;
        this.f1172 = str;
        this.f1171 = i2;
        this.f1173 = i3;
    }

    @Override // i.cp0
    /* renamed from: ۦۖ۫ */
    public final boolean mo2293(ArrayList arrayList, ArrayList arrayList2) {
        FragmentManager fragmentManager = this.f1170;
        Fragment fragment = fragmentManager.mPrimaryNav;
        if (fragment != null && this.f1171 < 0 && this.f1172 == null && fragment.getChildFragmentManager().popBackStackImmediate()) {
            return false;
        }
        return fragmentManager.popBackStackState(arrayList, arrayList2, this.f1172, this.f1171, this.f1173);
    }
}
