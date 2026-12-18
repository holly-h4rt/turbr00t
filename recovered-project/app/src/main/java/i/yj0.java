package i;

import java.io.FileOutputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yj0 extends pj0 {
    /* JADX WARN: Removed duplicated region for block: B:28:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10141(Object obj, cx cxVar) {
        xj0 xj0Var;
        int i2;
        String str;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3;
        try {
            if (cxVar instanceof xj0) {
                xj0Var = (xj0) cxVar;
                int i3 = xj0Var.f16296;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    xj0Var.f16296 = i3 - Integer.MIN_VALUE;
                    Object obj2 = xj0Var.f16300;
                    i2 = xj0Var.f16296;
                    zw2 zw2Var = zw2.f17509;
                    if (i2 != 0) {
                        qk0.m8597(obj2);
                        if (this.f11714.get()) {
                            str = "This scope has already been closed.";
                            jk.m6318(str);
                            return null;
                        }
                        fileOutputStream = new FileOutputStream(this.f11715);
                        try {
                            z12 z12Var = new z12(fileOutputStream);
                            xj0Var.f16297 = fileOutputStream;
                            xj0Var.f16298 = fileOutputStream;
                            xj0Var.f16296 = 1;
                            p12.m8019(obj, z12Var);
                            ux uxVar = ux.f14912;
                            if (zw2Var == uxVar) {
                                return uxVar;
                            }
                            fileOutputStream2 = fileOutputStream;
                            fileOutputStream3 = fileOutputStream2;
                            fileOutputStream2.getFD().sync();
                            uv2.m9555(fileOutputStream3, null);
                            return zw2Var;
                        } catch (Throwable th) {
                            th = th;
                        }
                    } else {
                        if (i2 != 1) {
                            str = "call to 'resume' before 'invoke' with coroutine";
                            jk.m6318(str);
                            return null;
                        }
                        fileOutputStream2 = xj0Var.f16298;
                        fileOutputStream3 = xj0Var.f16297;
                        try {
                            qk0.m8597(obj2);
                            fileOutputStream2.getFD().sync();
                            uv2.m9555(fileOutputStream3, null);
                            return zw2Var;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream3;
                        }
                    }
                    th = th2;
                    fileOutputStream = fileOutputStream3;
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th3) {
            uv2.m9555(fileOutputStream, th);
            throw th3;
        }
        xj0Var = new xj0(this, cxVar);
        Object obj22 = xj0Var.f16300;
        i2 = xj0Var.f16296;
        zw2 zw2Var2 = zw2.f17509;
        if (i2 != 0) {
        }
        th = th2;
        fileOutputStream = fileOutputStream3;
    }
}
