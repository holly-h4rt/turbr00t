package i;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a70 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final z60 f2561 = new z60();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f2562;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public d70 f2563;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ArrayList f2564;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String f2565;

    /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0041  */
    /* JADX WARN: Type inference failed for: r12v5, types: [i.a70, java.lang.Object] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a70 m3350(Map map) {
        Collection<String> collection;
        Object obj;
        if (!map.containsKey("WWW-Authenticate")) {
            for (String str : map.keySet()) {
                if ("WWW-Authenticate".equalsIgnoreCase(str)) {
                    obj = map.get(str);
                }
            }
            collection = Collections.EMPTY_LIST;
            ArrayList arrayList = collection == null ? new ArrayList(collection.size()) : new ArrayList();
            for (String str2 : collection) {
                if (c70.f3583.matcher(str2).lookingAt()) {
                    q62 q62Var = new q62(str2);
                    try {
                        q62Var.m8365("digest");
                        q62Var.m8364();
                        if (q62Var.m8360().length() == 0) {
                            throw new p62("Expected whitespace", q62Var);
                        }
                        String str3 = null;
                        String str4 = null;
                        String str5 = null;
                        String str6 = null;
                        boolean z = false;
                        String str7 = null;
                        while (q62Var.m8362()) {
                            q62Var.m8359();
                            String m8360 = q62Var.m8360();
                            q62Var.m8364();
                            q62Var.m8365("=");
                            q62Var.m8364();
                            switch (m8360.hashCode()) {
                                case -1326197564:
                                    if (m8360.equals("domain")) {
                                        q62Var.m8366();
                                        q62Var.m8360();
                                        break;
                                    }
                                    break;
                                case -1010695135:
                                    if (m8360.equals("opaque")) {
                                        q62Var.m8366();
                                        str5 = q62Var.m8360();
                                        break;
                                    }
                                    break;
                                case 112146:
                                    if (m8360.equals("qop")) {
                                        q62Var.m8361();
                                        str3 = q62Var.m8360();
                                        if (str3.startsWith("\"")) {
                                            str3 = q62.m8358(str3);
                                            break;
                                        }
                                    }
                                    break;
                                case 105002991:
                                    if (m8360.equals("nonce")) {
                                        q62Var.m8366();
                                        str4 = q62Var.m8360();
                                        break;
                                    }
                                    break;
                                case 108386959:
                                    if (m8360.equals("realm")) {
                                        q62Var.m8366();
                                        str7 = q62Var.m8360();
                                        break;
                                    }
                                    break;
                                case 109757337:
                                    if (m8360.equals("stale")) {
                                        q62Var.m8361();
                                        String m83602 = q62Var.m8360();
                                        if (m83602.startsWith("\"")) {
                                            m83602 = q62.m8358(m83602);
                                        }
                                        z = m83602.equalsIgnoreCase("true");
                                        break;
                                    }
                                    break;
                                case 225490031:
                                    if (m8360.equals("algorithm")) {
                                        q62Var.m8361();
                                        str6 = q62Var.m8360();
                                        if (str6.startsWith("\"")) {
                                            str6 = q62.m8358(str6);
                                            break;
                                        }
                                    }
                                    break;
                            }
                            q62Var.m8361();
                            q62Var.m8364();
                            if (q62Var.m8362()) {
                                q62Var.m8365(",");
                                q62Var.m8364();
                            }
                        }
                        if (str7 == null) {
                            throw new IOException("Missing directive 'realm' for challenge: " + str2);
                        }
                        if (str4 == null) {
                            throw new IOException("Missing directive 'nonce' for challenge: " + str2);
                        }
                        if (str6 != null && str6.endsWith("-sess") && str3 == null) {
                            throw new IOException("Session based algorithm (" + str6 + ") cannot be used if qop is not set");
                        }
                        EnumSet m3931 = c70.m3931(str3);
                        c70 c70Var = new c70(str7, str4, str5, str6, m3931, z);
                        if (d70.m4766(str6) && !m3931.isEmpty()) {
                            arrayList.add(c70Var);
                        }
                    } catch (p62 e) {
                        throw new IOException(f30.m5292("Malformed challenge: ", str2), e);
                    }
                }
            }
            ?? obj2 = new Object();
            obj2.f2564 = arrayList;
            Collections.sort(arrayList, f2561);
            return obj2;
        }
        obj = map.get("WWW-Authenticate");
        collection = bd3.m3762((Iterable) obj);
        if (collection == null) {
        }
        while (r12.hasNext()) {
        }
        ?? obj22 = new Object();
        obj22.f2564 = arrayList;
        Collections.sort(arrayList, f2561);
        return obj22;
    }

    public final synchronized String toString() {
        StringBuilder sb;
        String str;
        sb = new StringBuilder("DigestAuthentication{challenges=");
        sb.append(this.f2564);
        sb.append(", response=");
        sb.append(this.f2563);
        sb.append(", username='");
        synchronized (this) {
            try {
                d70 d70Var = this.f2563;
                if (d70Var != null) {
                    synchronized (d70Var) {
                        try {
                            str = d70Var.f4255;
                        } finally {
                        }
                    }
                } else {
                    str = this.f2565;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
        sb.append(str);
        sb.append("', password=*}");
        return sb.toString();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final synchronized String m3351(String str, byte[] bArr) {
        String m4777;
        d70 m3352 = m3352();
        synchronized (m3352) {
            try {
                m3352.f4247 = "GET";
            } finally {
            }
        }
        synchronized (m3352) {
            m3352.f4252 = str;
        }
        m3352.m4773(bArr);
        m4777 = m3352.m4777();
        d70 m33522 = m3352();
        synchronized (m33522) {
            m33522.f4247 = null;
        }
        synchronized (m33522) {
            m33522.f4252 = null;
        }
        m33522.m4773(new byte[0]);
        synchronized (m33522) {
            int i2 = m33522.f4253 + 1;
            synchronized (m33522) {
                try {
                    m33522.f4253 = i2;
                } finally {
                }
            }
            m33522.m4771();
        }
        m33522.m4771();
        return m4777;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final synchronized d70 m3352() {
        d70 d70Var;
        if (this.f2563 == null && this.f2564.isEmpty()) {
            throw new IllegalStateException("None of the provided challenges is supported, no response can be generated");
        }
        d70Var = this.f2563;
        if (d70Var == null) {
            d70Var = d70.m4767((c70) this.f2564.iterator().next());
            String str = this.f2565;
            synchronized (d70Var) {
                d70Var.f4255 = str;
                d70Var.f4245 = null;
            }
            String str2 = this.f2562;
            synchronized (d70Var) {
                d70Var.f4257 = str2;
                d70Var.f4245 = null;
            }
            this.f2563 = d70Var;
            this.f2564 = null;
            this.f2562 = null;
            this.f2565 = null;
        }
        return d70Var;
    }
}
