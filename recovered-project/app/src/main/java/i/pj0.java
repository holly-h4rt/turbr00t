package i;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class pj0 implements yq {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final AtomicBoolean f11714 = new AtomicBoolean(false);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final File f11715;

    public pj0(File file) {
        this.f11715 = file;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|7|(1:(1:(4:11|12|13|14)(3:27|28|29))(4:30|31|32|33))(2:42|(7:45|46|48|49|(2:51|33)|16|17)(3:44|28|29))|15|16|17))|68|6|7|(0)(0)|15|16|17|(3:(1:23)|(1:38)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0074, code lost:
    
        r8 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [i.pj0] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m8214(pj0 pj0Var, cx cxVar) {
        oj0 oj0Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3;
        Throwable th2;
        String str;
        if (cxVar instanceof oj0) {
            oj0Var = (oj0) cxVar;
            int i2 = oj0Var.f10749;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oj0Var.f10749 = i2 - Integer.MIN_VALUE;
                Object obj = oj0Var.f10753;
                r1 = oj0Var.f10749;
                Object obj2 = ux.f14912;
                if (r1 != 0) {
                    qk0.m8597(obj);
                    if (pj0Var.f11714.get()) {
                        str = "This scope has already been closed.";
                        jk.m6318(str);
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(pj0Var.f11715);
                    } catch (FileNotFoundException unused) {
                        if (pj0Var.f11715.exists()) {
                            FileInputStream fileInputStream4 = new FileInputStream(pj0Var.f11715);
                            try {
                                oj0Var.f10750 = fileInputStream4;
                                oj0Var.f10751 = null;
                                oj0Var.f10749 = 2;
                                sn1 m8021 = p12.m8021(fileInputStream4);
                                if (m8021 != obj2) {
                                    obj = m8021;
                                    fileInputStream = fileInputStream4;
                                    uv2.m9555(fileInputStream, null);
                                    obj2 = obj;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileInputStream = fileInputStream4;
                                throw th;
                            }
                        } else {
                            obj2 = new sn1(true);
                        }
                        return obj2;
                    }
                    try {
                        oj0Var.f10750 = pj0Var;
                        oj0Var.f10751 = fileInputStream2;
                        oj0Var.f10749 = 1;
                        sn1 m80212 = p12.m8021(fileInputStream2);
                        if (m80212 != obj2) {
                            fileInputStream3 = fileInputStream2;
                            obj = m80212;
                            uv2.m9555(fileInputStream3, null);
                        }
                        return obj2;
                    } catch (Throwable th4) {
                        r1 = pj0Var;
                        fileInputStream3 = fileInputStream2;
                        th2 = th4;
                        throw th;
                    }
                }
                if (r1 == 1) {
                    fileInputStream3 = oj0Var.f10751;
                    r1 = (pj0) oj0Var.f10750;
                    try {
                        qk0.m8597(obj);
                        uv2.m9555(fileInputStream3, null);
                    } catch (Throwable th5) {
                        th2 = th5;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } else {
                    if (r1 != 2) {
                        str = "call to 'resume' before 'invoke' with coroutine";
                        jk.m6318(str);
                        return null;
                    }
                    fileInputStream = (Closeable) oj0Var.f10750;
                    try {
                        qk0.m8597(obj);
                        uv2.m9555(fileInputStream, null);
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                obj2 = obj;
                return obj2;
            }
        }
        oj0Var = new oj0(pj0Var, cxVar);
        Object obj3 = oj0Var.f10753;
        r1 = oj0Var.f10749;
        Object obj22 = ux.f14912;
        if (r1 != 0) {
        }
        obj22 = obj3;
        return obj22;
    }

    @Override // i.yq
    public final void close() {
        this.f11714.set(true);
    }
}
