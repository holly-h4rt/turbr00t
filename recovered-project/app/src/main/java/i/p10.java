package i;

import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import java.util.concurrent.Callable;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class p10 implements Callable {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DefaultHeartBeatController f11442;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f11443;

    public /* synthetic */ p10(DefaultHeartBeatController defaultHeartBeatController, int i2) {
        this.f11443 = i2;
        this.f11442 = defaultHeartBeatController;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f11443;
        DefaultHeartBeatController defaultHeartBeatController = this.f11442;
        return i2 != 0 ? DefaultHeartBeatController.m3165(defaultHeartBeatController) : DefaultHeartBeatController.m3167(defaultHeartBeatController);
    }
}
