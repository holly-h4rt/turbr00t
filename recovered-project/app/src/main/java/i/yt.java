package i;

import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.inject.Provider;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Collections;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt implements Provider {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16971;

    public /* synthetic */ yt(int i2) {
        this.f16971 = i2;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        int i2 = this.f16971;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? FirebaseMessaging.m3195() : FirebaseMessaging.m3191() : ExecutorsRegistrar.m3147() : ExecutorsRegistrar.m3146() : ExecutorsRegistrar.m3149() : ExecutorsRegistrar.m3143() : Collections.EMPTY_SET;
    }
}
