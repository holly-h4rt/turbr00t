package org.jsoup.helper;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.net.URL;

/* compiled from: RBMods */
@FunctionalInterface
/* loaded from: classes3.dex */
public interface RequestAuthenticator {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class Context {

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public final Authenticator.RequestorType f18428;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final URL f18429;

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public final String f18430;

        public Context(URL url, Authenticator.RequestorType requestorType, String str) {
            this.f18429 = url;
            this.f18428 = requestorType;
            this.f18430 = str;
        }

        public PasswordAuthentication credentials(String str, String str2) {
            return new PasswordAuthentication(str, str2.toCharArray());
        }

        public boolean isProxy() {
            return this.f18428 == Authenticator.RequestorType.PROXY;
        }

        public boolean isServer() {
            return this.f18428 == Authenticator.RequestorType.SERVER;
        }

        public String realm() {
            return this.f18430;
        }

        public Authenticator.RequestorType type() {
            return this.f18428;
        }

        public URL url() {
            return this.f18429;
        }
    }

    PasswordAuthentication authenticate(Context context);
}
