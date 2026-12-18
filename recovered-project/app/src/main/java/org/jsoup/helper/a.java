package org.jsoup.helper;

import i.ob;
import java.net.Authenticator;
import java.net.PasswordAuthentication;
import org.jsoup.helper.RequestAuthenticator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a extends Authenticator {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final ob f18441;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f18442;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public RequestAuthenticator f18443;

    /* JADX WARN: Type inference failed for: r0v1, types: [i.ob, java.lang.Object] */
    static {
        try {
            f18441 = (ob) Class.forName("org.jsoup.helper.RequestAuthHandler").asSubclass(ob.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused) {
            f18441 = new Object();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // java.net.Authenticator
    public final PasswordAuthentication getPasswordAuthentication() {
        f18441.getClass();
        a aVar = (a) ob.f10645.get();
        if (aVar != null) {
            RequestAuthenticator requestAuthenticator = aVar.f18443;
            int i2 = aVar.f18442 + 1;
            aVar.f18442 = i2;
            if (i2 <= 3 && requestAuthenticator != null) {
                return requestAuthenticator.authenticate(new RequestAuthenticator.Context(getRequestingURL(), getRequestorType(), getRequestingPrompt()));
            }
        }
        return null;
    }
}
