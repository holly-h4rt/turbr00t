package i;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.platforminfo.DefaultUserAgentPublisher;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class o20 implements ComponentFactory {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f10515;

    public /* synthetic */ o20(int i2) {
        this.f10515 = i2;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        ScheduledExecutorService lambda$getComponents$4;
        ScheduledExecutorService lambda$getComponents$5;
        ScheduledExecutorService lambda$getComponents$6;
        Executor lambda$getComponents$7;
        switch (this.f10515) {
            case 0:
                return DefaultUserAgentPublisher.m3225(componentContainer);
            case 1:
                lambda$getComponents$4 = ExecutorsRegistrar.lambda$getComponents$4(componentContainer);
                return lambda$getComponents$4;
            case 2:
                lambda$getComponents$5 = ExecutorsRegistrar.lambda$getComponents$5(componentContainer);
                return lambda$getComponents$5;
            case 3:
                lambda$getComponents$6 = ExecutorsRegistrar.lambda$getComponents$6(componentContainer);
                return lambda$getComponents$6;
            case 4:
                lambda$getComponents$7 = ExecutorsRegistrar.lambda$getComponents$7(componentContainer);
                return lambda$getComponents$7;
            case 5:
                return FirebaseInstallationsRegistrar.m3178(componentContainer);
            case 6:
                return TransportRegistrar.m3159(componentContainer);
            case 7:
                return TransportRegistrar.m3157(componentContainer);
            default:
                return TransportRegistrar.m3158(componentContainer);
        }
    }
}
