package i;

import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.installations.local.IidStore;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt implements Provider {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f15428;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15429;

    public /* synthetic */ vt(Object obj, int i2) {
        this.f15429 = i2;
        this.f15428 = obj;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        ComponentRegistrar instantiate;
        IidStore lambda$new$0;
        int i2 = this.f15429;
        Object obj = this.f15428;
        if (i2 != 0) {
            lambda$new$0 = FirebaseInstallations.lambda$new$0((FirebaseApp) obj);
            return lambda$new$0;
        }
        instantiate = ComponentDiscovery.instantiate((String) obj);
        return instantiate;
    }
}
