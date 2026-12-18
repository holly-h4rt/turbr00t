package androidx.fragment.app;

import android.os.Bundle;
import i.jo0;
import i.qk0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class h extends jo0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ Fragment f1159;

    public h(Fragment fragment) {
        this.f1159 = fragment;
    }

    @Override // i.jo0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo2310() {
        Fragment fragment = this.f1159;
        fragment.mSavedStateRegistryController.f9544.m7526();
        qk0.m8557(fragment);
        Bundle bundle = fragment.mSavedFragmentState;
        fragment.mSavedStateRegistryController.m7208(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
