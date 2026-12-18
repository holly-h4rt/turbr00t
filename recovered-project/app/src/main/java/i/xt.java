package i;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.inject.Provider;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt implements Provider {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ComponentRegistrar f16381;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16382;

    public /* synthetic */ xt(ComponentRegistrar componentRegistrar, int i2) {
        this.f16382 = i2;
        this.f16381 = componentRegistrar;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        int i2 = this.f16382;
        ComponentRegistrar componentRegistrar = this.f16381;
        return i2 != 0 ? ComponentRuntime.Builder.m3124(componentRegistrar) : ComponentRuntime.m3123(componentRegistrar);
    }
}
