package i;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class q10 implements ComponentFactory {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Qualified f11930;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f11931;

    public /* synthetic */ q10(Qualified qualified, int i2) {
        this.f11931 = i2;
        this.f11930 = qualified;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        DefaultHeartBeatController lambda$component$3;
        int i2 = this.f11931;
        Qualified qualified = this.f11930;
        if (i2 != 0) {
            return FirebaseMessagingRegistrar.m3205(qualified, componentContainer);
        }
        lambda$component$3 = DefaultHeartBeatController.lambda$component$3(qualified, componentContainer);
        return lambda$component$3;
    }
}
