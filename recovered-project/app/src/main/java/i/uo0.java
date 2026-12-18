package i;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class uo0 extends oo0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ FragmentManager f14784;

    public uo0(FragmentManager fragmentManager) {
        this.f14784 = fragmentManager;
    }

    @Override // i.oo0
    /* renamed from: ۦۖ۫ */
    public final Fragment mo7743(String str) {
        FragmentManager fragmentManager = this.f14784;
        po0 host = fragmentManager.getHost();
        FragmentActivity fragmentActivity = fragmentManager.getHost().f11767;
        host.getClass();
        return Fragment.instantiate(fragmentActivity, str, null);
    }
}
