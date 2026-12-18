package i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class c6 implements ag2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final p12 f3570 = new p12(18);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Method f3571;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Method f3572;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Class f3573;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Method f3574;

    public c6(Class cls) {
        this.f3573 = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        declaredMethod.getClass();
        this.f3572 = declaredMethod;
        cls.getMethod("setHostname", String.class);
        this.f3574 = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f3571 = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // i.ag2
    public final boolean isSupported() {
        return b6.f2997;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.reflect.InvocationTargetException] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.IllegalAccessException] */
    @Override // i.ag2
    /* renamed from: ۦۖۨ */
    public final String mo3473(SSLSocket sSLSocket) {
        if (!this.f3573.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f3574.invoke(sSLSocket, null);
            if (bArr != null) {
                return new String(bArr, yp.f16917);
            }
            return null;
        } catch (IllegalAccessException e) {
            e = e;
            jk.m6315(e);
            return null;
        } catch (InvocationTargetException e2) {
            e = e2;
            Throwable cause = e.getCause();
            if ((cause instanceof NullPointerException) && y21.m9980(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            jk.m6315(e);
            return null;
        }
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۫ */
    public final boolean mo3474(SSLSocket sSLSocket) {
        return this.f3573.isInstance(sSLSocket);
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۬ */
    public final void mo3475(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (this.f3573.isInstance(sSLSocket)) {
            try {
                this.f3572.invoke(sSLSocket, Boolean.TRUE);
                Method method = this.f3571;
                Logger logger = lv1.f9168;
                method.invoke(sSLSocket, bu0.m3843(list));
            } catch (IllegalAccessException | InvocationTargetException e) {
                jk.m6315(e);
            }
        }
    }
}
