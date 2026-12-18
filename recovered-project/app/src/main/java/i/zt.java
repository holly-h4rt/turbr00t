package i;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.heartbeatinfo.HeartBeatInfoStorage;
import com.google.firebase.inject.Provider;
import com.google.firebase.internal.DataCollectionConfigStorage;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt implements Provider {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f17466;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f17467;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f17468;

    public /* synthetic */ zt(int i2, Object obj, Object obj2) {
        this.f17467 = i2;
        this.f17466 = obj;
        this.f17468 = obj2;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        Object lambda$discoverComponents$0;
        HeartBeatInfoStorage lambda$new$2;
        DataCollectionConfigStorage lambda$new$0;
        int i2 = this.f17467;
        Object obj = this.f17468;
        Object obj2 = this.f17466;
        if (i2 == 0) {
            lambda$discoverComponents$0 = ((ComponentRuntime) obj2).lambda$discoverComponents$0((Component) obj);
            return lambda$discoverComponents$0;
        }
        if (i2 != 1) {
            lambda$new$0 = ((FirebaseApp) obj2).lambda$new$0((Context) obj);
            return lambda$new$0;
        }
        lambda$new$2 = DefaultHeartBeatController.lambda$new$2((Context) obj2, (String) obj);
        return lambda$new$2;
    }
}
