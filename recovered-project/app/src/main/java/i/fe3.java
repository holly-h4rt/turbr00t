package i;

import java.util.concurrent.ExecutionException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class fe3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f5581 = qb1.m8389("WorkerWrapper");

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Object m5372(la1 la1Var, sa1 sa1Var, uk2 uk2Var) {
        Object obj;
        try {
            int i2 = 0;
            if (!la1Var.isDone()) {
                qn qnVar = new qn(1, y21.m9996(uk2Var));
                qnVar.m8683();
                la1Var.addListener(new in2(la1Var, qnVar, i2), f70.f5422);
                qnVar.m8677(new ee3(sa1Var, la1Var));
                return qnVar.m8664();
            }
            while (true) {
                try {
                    obj = la1Var.get();
                    break;
                } catch (InterruptedException unused) {
                    i2 = 1;
                } catch (Throwable th) {
                    if (i2 != 0) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (i2 == 0) {
                return obj;
            }
            Thread.currentThread().interrupt();
            return obj;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            cause.getClass();
            throw cause;
        }
    }
}
