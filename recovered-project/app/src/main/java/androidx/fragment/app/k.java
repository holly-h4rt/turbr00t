package androidx.fragment.app;

import i.f3;
import i.sq0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class k implements sq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Fragment f1162;

    public k(Fragment fragment) {
        this.f1162 = fragment;
    }

    @Override // i.sq0
    public final Object apply() {
        Fragment fragment = this.f1162;
        Object obj = fragment.mHost;
        return obj instanceof f3 ? ((f3) obj).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
    }
}
