package i;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zu implements p20 {
    @Override // i.p20
    /* renamed from: ۦۖ۫ */
    public final boolean mo5390(SSLSocket sSLSocket) {
        return bv.f3437 && Conscrypt.isConscrypt(sSLSocket);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i.ag2, java.lang.Object] */
    @Override // i.p20
    /* renamed from: ۦۖ۬ */
    public final ag2 mo5391(SSLSocket sSLSocket) {
        return new Object();
    }
}
