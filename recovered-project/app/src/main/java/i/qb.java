package i;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import androidx.biometric.internal.ui.FingerprintDialogActivity;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class qb implements lq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12159;

    public /* synthetic */ qb(int i2) {
        this.f12159 = i2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0051 -> B:16:0x0066). Please report as a decompilation issue!!! */
    @Override // i.lq0
    public final Object invoke() {
        Method method;
        Class<?> returnType;
        int i2 = this.f12159;
        zw2 zw2Var = zw2.f17509;
        int i3 = 0;
        switch (i2) {
            case 0:
                return new tb();
            case 1:
                return new tn();
            case 2:
                int i4 = FingerprintDialogActivity.f623;
                return new ac(i3);
            case 3:
                method = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                method.setAccessible(true);
                return method;
            case 4:
                Method method2 = (Method) bq0.f3376.getValue();
                if (method2 != null && (returnType = method2.getReturnType()) != null) {
                    Class cls = Integer.TYPE;
                    method = returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                    return method;
                }
                method = null;
                return method;
            case 5:
            case 6:
                return zw2Var;
            case 7:
                return new Object();
            case 8:
                boolean z = ce2.f3687;
                return zw2Var;
            case 9:
                return Boolean.TRUE;
            case 10:
                return new p12(i3);
            default:
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
        }
    }
}
