package i;

import com.google.firebase.installations.FirebaseInstallations;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class xk0 implements Callable {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f16315;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16316;

    public /* synthetic */ xk0(Object obj, int i2) {
        this.f16316 = i2;
        this.f16315 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Void deleteFirebaseInstallationId;
        int i2 = this.f16316;
        Object obj = this.f16315;
        if (i2 != 0) {
            return new s41((JsReplyProxyBoundaryInterface) obj);
        }
        deleteFirebaseInstallationId = ((FirebaseInstallations) obj).deleteFirebaseInstallationId();
        return deleteFirebaseInstallationId;
    }
}
