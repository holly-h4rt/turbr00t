package org.jsoup.helper;

import i.jk;
import i.tx2;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jsoup.Connection;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class c implements Connection.Base {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final URL f18445;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public URL f18448 = f18445;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Connection.Method f18447 = Connection.Method.GET;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public LinkedHashMap f18449 = new LinkedHashMap();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public LinkedHashMap f18446 = new LinkedHashMap();

    static {
        try {
            f18445 = new URL("http://undefined/");
        } catch (MalformedURLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // org.jsoup.Connection.Base
    public Connection.Base addHeader(String str, String str2) {
        Validate.notEmptyParam(str, "name");
        if (str2 == null) {
            str2 = "";
        }
        List headers = headers(str);
        if (headers.isEmpty()) {
            headers = new ArrayList();
            this.f18449.put(str, headers);
        }
        headers.add(str2);
        return this;
    }

    @Override // org.jsoup.Connection.Base
    public String cookie(String str) {
        Validate.notEmptyParam(str, "name");
        return (String) this.f18446.get(str);
    }

    @Override // org.jsoup.Connection.Base
    public Connection.Base cookie(String str, String str2) {
        Validate.notEmptyParam(str, "name");
        Validate.notNullParam(str2, "value");
        this.f18446.put(str, str2);
        return this;
    }

    @Override // org.jsoup.Connection.Base
    public boolean hasCookie(String str) {
        Validate.notEmptyParam(str, "name");
        return this.f18446.containsKey(str);
    }

    @Override // org.jsoup.Connection.Base
    public boolean hasHeader(String str) {
        Validate.notEmptyParam(str, "name");
        return !m11042(str).isEmpty();
    }

    @Override // org.jsoup.Connection.Base
    public boolean hasHeaderWithValue(String str, String str2) {
        Validate.notEmpty(str);
        Validate.notEmpty(str2);
        Iterator it = headers(str).iterator();
        while (it.hasNext()) {
            if (str2.equalsIgnoreCase((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // org.jsoup.Connection.Base
    public String header(String str) {
        Validate.notNullParam(str, "name");
        List m11042 = m11042(str);
        if (m11042.isEmpty()) {
            return null;
        }
        return StringUtil.join(m11042, ", ");
    }

    @Override // org.jsoup.Connection.Base
    public Connection.Base header(String str, String str2) {
        Validate.notEmptyParam(str, "name");
        removeHeader(str);
        addHeader(str, str2);
        return this;
    }

    @Override // org.jsoup.Connection.Base
    public List headers(String str) {
        Validate.notEmptyParam(str, "name");
        return m11042(str);
    }

    @Override // org.jsoup.Connection.Base
    public Map headers() {
        LinkedHashMap linkedHashMap = this.f18449;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (!list.isEmpty()) {
                linkedHashMap2.put(str, (String) list.get(0));
            }
        }
        return linkedHashMap2;
    }

    @Override // org.jsoup.Connection.Base
    public Connection.Base method(Connection.Method method) {
        Validate.notNullParam(method, "method");
        this.f18447 = method;
        return this;
    }

    @Override // org.jsoup.Connection.Base
    public Connection.Base removeCookie(String str) {
        Validate.notEmptyParam(str, "name");
        this.f18446.remove(str);
        return this;
    }

    @Override // org.jsoup.Connection.Base
    public Connection.Base removeHeader(String str) {
        Map.Entry entry;
        Validate.notEmptyParam(str, "name");
        String lowerCase = Normalizer.lowerCase(str);
        LinkedHashMap linkedHashMap = this.f18449;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                entry = null;
                break;
            }
            entry = (Map.Entry) it.next();
            if (Normalizer.lowerCase((String) entry.getKey()).equals(lowerCase)) {
                break;
            }
        }
        if (entry != null) {
            linkedHashMap.remove(entry.getKey());
        }
        return this;
    }

    @Override // org.jsoup.Connection.Base
    public URL url() {
        URL url = this.f18448;
        if (url != f18445) {
            return url;
        }
        jk.m6316("URL not set. Make sure to call #url(...) before executing the request.");
        return null;
    }

    @Override // org.jsoup.Connection.Base
    public Connection.Base url(URL url) {
        Validate.notNullParam(url, "url");
        this.f18448 = new tx2(url).m9408();
        return this;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final List m11042(String str) {
        Validate.notNull(str);
        for (Map.Entry entry : this.f18449.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                return (List) entry.getValue();
            }
        }
        return Collections.EMPTY_LIST;
    }
}
