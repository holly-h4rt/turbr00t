package i;

import android.util.Base64;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mn0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f9709;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final List f9710;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f9711;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f9712;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f9713;

    public mn0(String str, String str2, String str3, List list) {
        str.getClass();
        this.f9712 = str;
        str2.getClass();
        this.f9711 = str2;
        this.f9713 = str3;
        list.getClass();
        this.f9710 = list;
        this.f9709 = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontRequest {mProviderAuthority: " + this.f9712 + ", mProviderPackage: " + this.f9711 + ", mQuery: " + this.f9713 + ", mCertificates:");
        int i2 = 0;
        while (true) {
            List list = this.f9710;
            if (i2 >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i2);
            for (int i3 = 0; i3 < list2.size(); i3++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i3), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i2++;
        }
    }
}
