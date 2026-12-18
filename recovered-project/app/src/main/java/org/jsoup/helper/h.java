package org.jsoup.helper;

import java.io.InputStream;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HttpConnection.Response f18455;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HttpConnection.Request f18456;

    public h(HttpConnection.Request request, HttpConnection.Response response) {
        this.f18456 = request;
        this.f18455 = response;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public abstract InputStream mo11044();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public abstract HttpConnection.Response mo11045();
}
