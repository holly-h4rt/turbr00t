package org.jsoup.helper;

import java.lang.reflect.Constructor;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Constructor f18454;

    static {
        try {
            f18454 = Class.forName("org.jsoup.helper.HttpClientExecutor").asSubclass(h.class).getConstructor(HttpConnection.Request.class, HttpConnection.Response.class);
        } catch (Exception unused) {
        }
    }
}
