package i;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s33 extends Authenticator {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ox0 f13320;

    public s33(ox0 ox0Var) {
        this.f13320 = ox0Var;
    }

    @Override // java.net.Authenticator
    public final PasswordAuthentication getPasswordAuthentication() {
        ox0 ox0Var = this.f13320;
        try {
            if (!d43.m4749(getRequestingHost()) && getRequestingHost().equalsIgnoreCase(ox0Var.f11073.f7483) && ox0Var.f11073.f7485 == getRequestingPort()) {
                j01 j01Var = ox0Var.f11073;
                return new PasswordAuthentication(j01Var.f7480, d43.m4749(j01Var.f7481) ? new char[0] : ox0Var.f11073.f7481.toCharArray());
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
