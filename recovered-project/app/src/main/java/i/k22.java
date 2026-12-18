package i;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class k22 implements HostnameVerifier {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ StrictHostnameVerifier f8135;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f8136;

    public /* synthetic */ k22(StrictHostnameVerifier strictHostnameVerifier, int i2) {
        this.f8136 = i2;
        this.f8135 = strictHostnameVerifier;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        int i2 = this.f8136;
        StrictHostnameVerifier strictHostnameVerifier = this.f8135;
        if (i2 != 0) {
            if (sSLSession.isValid() || strictHostnameVerifier.verify(str, sSLSession)) {
                return true;
            }
        } else if (sSLSession.isValid() || strictHostnameVerifier.verify(str, sSLSession)) {
            return true;
        }
        return false;
    }
}
