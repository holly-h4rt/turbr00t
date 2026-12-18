package i;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class fv1 {
    private static final String TAG = "fv1";
    private final Set<String> mPermissions = new HashSet(1);
    private Looper mLooper = Looper.getMainLooper();

    public abstract void onDenied(String str);

    public abstract void onGranted();

    public final synchronized boolean onResult(String str, int i2) {
        return onResult(str, i2 == 0 ? cv1.f3893 : cv1.f3894);
    }

    public final synchronized boolean onResult(String str, cv1 cv1Var) {
        Handler handler;
        ev1 ev1Var;
        Handler handler2;
        dv1 dv1Var;
        this.mPermissions.remove(str);
        if (cv1Var == cv1.f3893) {
            if (this.mPermissions.isEmpty()) {
                handler2 = new Handler(this.mLooper);
                dv1Var = new dv1(this, 0);
                handler2.post(dv1Var);
            }
            return false;
        }
        if (cv1Var != cv1.f3894) {
            if (cv1Var == cv1.f3896) {
                if (!shouldIgnorePermissionNotFound(str)) {
                    handler = new Handler(this.mLooper);
                    ev1Var = new ev1(this, str, 1);
                } else if (this.mPermissions.isEmpty()) {
                    handler2 = new Handler(this.mLooper);
                    dv1Var = new dv1(this, 1);
                    handler2.post(dv1Var);
                }
            }
            return false;
        }
        handler = new Handler(this.mLooper);
        ev1Var = new ev1(this, str, 0);
        handler.post(ev1Var);
        return true;
    }

    public final synchronized void registerPermissions(String[] strArr) {
        Collections.addAll(this.mPermissions, strArr);
    }

    public synchronized boolean shouldIgnorePermissionNotFound(String str) {
        return true;
    }
}
