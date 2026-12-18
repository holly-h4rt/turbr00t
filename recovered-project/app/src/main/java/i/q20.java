package i;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q20 implements ag2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ag2 f11950;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final p20 f11951;

    public q20(p20 p20Var) {
        this.f11951 = p20Var;
    }

    @Override // i.ag2
    public final boolean isSupported() {
        return true;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final synchronized ag2 m8305(SSLSocket sSLSocket) {
        if (this.f11950 == null && this.f11951.mo5390(sSLSocket)) {
            this.f11950 = this.f11951.mo5391(sSLSocket);
        }
        return this.f11950;
    }

    @Override // i.ag2
    /* renamed from: ۦۖۨ */
    public final String mo3473(SSLSocket sSLSocket) {
        ag2 m8305 = m8305(sSLSocket);
        if (m8305 != null) {
            return m8305.mo3473(sSLSocket);
        }
        return null;
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۫ */
    public final boolean mo3474(SSLSocket sSLSocket) {
        return this.f11951.mo5390(sSLSocket);
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۬ */
    public final void mo3475(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        ag2 m8305 = m8305(sSLSocket);
        if (m8305 != null) {
            m8305.mo3475(sSLSocket, str, list);
        }
    }
}
