package i;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wy2 extends Authenticator {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Authenticator f15946;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ String f15947;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f15948;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ String f15949;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ String f15950;

    public wy2(String str, int i2, String str2, String str3, Authenticator authenticator) {
        this.f15949 = str;
        this.f15948 = i2;
        this.f15950 = str2;
        this.f15947 = str3;
        this.f15946 = authenticator;
    }

    @Override // java.net.Authenticator
    public final PasswordAuthentication getPasswordAuthentication() {
        if (getRequestingHost().equalsIgnoreCase(this.f15949) && getRequestingPort() == this.f15948) {
            return new PasswordAuthentication(this.f15950, this.f15947.toCharArray());
        }
        Authenticator authenticator = this.f15946;
        if (authenticator != null) {
            try {
                Authenticator.setDefault(authenticator);
                PasswordAuthentication requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(getRequestingHost(), getRequestingSite(), getRequestingPort(), getRequestingProtocol(), getRequestingPrompt(), getRequestingScheme());
                Authenticator.setDefault(this);
                return requestPasswordAuthentication;
            } catch (Throwable unused) {
                Authenticator.setDefault(this);
            }
        }
        return null;
    }
}
