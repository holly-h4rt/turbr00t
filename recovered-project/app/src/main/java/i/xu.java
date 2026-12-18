package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xu {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final List f16397;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final List f16398;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final xu f16399;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final xu f16400;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String[] f16401;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f16402;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean f16403;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String[] f16404;

    static {
        iq iqVar = iq.f7380;
        iq iqVar2 = iq.f7381;
        iq iqVar3 = iq.f7397;
        iq iqVar4 = iq.f7385;
        iq iqVar5 = iq.f7383;
        iq iqVar6 = iq.f7382;
        iq iqVar7 = iq.f7387;
        iq iqVar8 = iq.f7379;
        iq iqVar9 = iq.f7386;
        List m7318 = mr.m7318(iqVar, iqVar2, iqVar3, iqVar4, iqVar5, iqVar6, iqVar7, iqVar8, iqVar9);
        f16397 = m7318;
        List m73182 = mr.m7318(iqVar, iqVar2, iqVar3, iqVar4, iqVar5, iqVar6, iqVar7, iqVar8, iqVar9, iq.f7392, iq.f7384, iq.f7394, iq.f7391, iq.f7389, iq.f7393, iq.f7388);
        f16398 = m73182;
        wu wuVar = new wu();
        iq[] iqVarArr = (iq[]) m7318.toArray(new iq[0]);
        wuVar.m9839((iq[]) Arrays.copyOf(iqVarArr, iqVarArr.length));
        hn2 hn2Var = hn2.TLS_1_3;
        hn2 hn2Var2 = hn2.TLS_1_2;
        wuVar.m9841(hn2Var, hn2Var2);
        wuVar.f15907 = true;
        wuVar.m9840();
        wu wuVar2 = new wu();
        iq[] iqVarArr2 = (iq[]) m73182.toArray(new iq[0]);
        wuVar2.m9839((iq[]) Arrays.copyOf(iqVarArr2, iqVarArr2.length));
        wuVar2.m9841(hn2Var, hn2Var2);
        wuVar2.f15907 = true;
        f16399 = wuVar2.m9840();
        wu wuVar3 = new wu();
        iq[] iqVarArr3 = (iq[]) m73182.toArray(new iq[0]);
        wuVar3.m9839((iq[]) Arrays.copyOf(iqVarArr3, iqVarArr3.length));
        wuVar3.m9841(hn2Var, hn2Var2, hn2.TLS_1_1, hn2.TLS_1_0);
        wuVar3.f15907 = true;
        wuVar3.m9840();
        f16400 = new xu(false, false, null, null);
    }

    public xu(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.f16403 = z;
        this.f16402 = z2;
        this.f16404 = strArr;
        this.f16401 = strArr2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xu) {
            if (obj != this) {
                xu xuVar = (xu) obj;
                boolean z = xuVar.f16403;
                boolean z2 = this.f16403;
                if (z2 != z || (z2 && (!Arrays.equals(this.f16404, xuVar.f16404) || !Arrays.equals(this.f16401, xuVar.f16401) || this.f16402 != xuVar.f16402))) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (!this.f16403) {
            return 17;
        }
        String[] strArr = this.f16404;
        int hashCode = ((strArr != null ? Arrays.hashCode(strArr) : 0) + 527) * 31;
        String[] strArr2 = this.f16401;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f16402 ? 1 : 0);
    }

    public final String toString() {
        if (!this.f16403) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m9943(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m9945(), "[all enabled]") + ", supportsTlsExtensions=" + this.f16402 + ')';
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList m9943() {
        String[] strArr = this.f16404;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(iq.f7395.m5880(str));
        }
        return arrayList;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9944(SSLSocket sSLSocket, boolean z) {
        String[] enabledProtocols;
        String str;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        enabledCipherSuites.getClass();
        String[] strArr = this.f16404;
        if (strArr != null) {
            enabledCipherSuites = te3.m9310(strArr, enabledCipherSuites, iq.f7396);
        }
        String[] strArr2 = this.f16401;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            enabledProtocols = te3.m9310(enabledProtocols2, strArr2, eo1.f5163);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        i6 i6Var = iq.f7396;
        byte[] bArr = te3.f14049;
        int length = supportedCipherSuites.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            } else if (i6Var.compare(supportedCipherSuites[i2], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i2++;
            }
        }
        if (z && i2 != -1) {
            String str2 = supportedCipherSuites[i2];
            str2.getClass();
            enabledCipherSuites.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str2;
        }
        String[] strArr3 = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length);
        boolean z2 = this.f16403;
        if (z2) {
            int length2 = strArr3.length;
            if (length2 != 0) {
                String[] strArr4 = (String[]) Arrays.copyOf(strArr3, length2);
                String[] strArr5 = (String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length);
                if (z2) {
                    int length3 = strArr5.length;
                    if (length3 != 0) {
                        xu xuVar = new xu(z2, this.f16402, strArr4, (String[]) Arrays.copyOf(strArr5, length3));
                        if (xuVar.m9945() != null) {
                            sSLSocket.setEnabledProtocols(xuVar.f16401);
                        }
                        if (xuVar.m9943() != null) {
                            sSLSocket.setEnabledCipherSuites(xuVar.f16404);
                            return;
                        }
                        return;
                    }
                    str = "At least one TLS version is required";
                } else {
                    str = "no TLS versions for cleartext connections";
                }
            } else {
                str = "At least one cipher suite is required";
            }
        } else {
            str = "no cipher suites for cleartext connections";
        }
        jk.m6316(str);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList m9945() {
        String[] strArr = this.f16401;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            hn2.f6767.getClass();
            arrayList.add(fc2.m5351(str));
        }
        return arrayList;
    }
}
