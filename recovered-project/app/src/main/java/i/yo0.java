package i;

import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class yo0 implements cp0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f16908;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16909;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ FragmentManager f16910;

    public /* synthetic */ yo0(FragmentManager fragmentManager, String str, int i2) {
        this.f16909 = i2;
        this.f16910 = fragmentManager;
        this.f16908 = str;
    }

    @Override // i.cp0
    /* renamed from: ۦۖ۫ */
    public final boolean mo2293(ArrayList arrayList, ArrayList arrayList2) {
        int i2 = this.f16909;
        String str = this.f16908;
        FragmentManager fragmentManager = this.f16910;
        return i2 != 0 ? i2 != 1 ? fragmentManager.saveBackStackState(arrayList, arrayList2, str) : fragmentManager.restoreBackStackState(arrayList, arrayList2, str) : fragmentManager.clearBackStackState(arrayList, arrayList2, str);
    }
}
