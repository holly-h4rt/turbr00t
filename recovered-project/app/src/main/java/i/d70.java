package i;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d70 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public byte[] f4244;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f4245;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public String f4246;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public String f4247;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f4248;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String f4249;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f4250;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final EnumSet f4251 = EnumSet.noneOf(b70.class);

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public String f4252;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f4253;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public String f4254;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f4255;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public String f4256;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String f4257;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final SecureRandom f4243 = new SecureRandom();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final byte[] f4242 = new byte[8];

    public d70() {
        String str;
        synchronized (this) {
            this.f4253 = 1;
        }
        m4771();
        synchronized (this) {
            str = this.f4250;
        }
        synchronized (this) {
            this.f4248 = str;
            if ("MD5-sess".equals(m4776())) {
                this.f4245 = null;
            }
        }
        m4773(new byte[0]);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static String m4765(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (sb.length() > 0) {
                sb.append(":");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static boolean m4766(String str) {
        return str == null || "MD5".equals(str) || "MD5-sess".equals(str) || "SHA-256".equals(str) || "SHA-256-sess".equals(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0065, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0064, code lost:
    
        throw r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x001f A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #4 {all -> 0x0069, blocks: (B:7:0x0009, B:8:0x000b, B:15:0x0011, B:16:0x0012, B:18:0x001f, B:61:0x0064, B:10:0x000c, B:14:0x0010, B:57:0x0060, B:13:0x000e), top: B:6:0x0009, outer: #6, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d70 m4767(c70 c70Var) {
        d70 d70Var = new d70();
        synchronized (d70Var) {
            String str = c70Var.f3587;
            synchronized (d70Var) {
                try {
                    d70Var.f4249 = str;
                    synchronized (d70Var) {
                        try {
                            synchronized (d70Var) {
                                d70Var.f4253 = 1;
                            }
                            String str2 = c70Var.f3588;
                            synchronized (d70Var) {
                                d70Var.f4246 = str2;
                                d70Var.f4245 = null;
                            }
                            d70Var.m4778(c70Var.f3586);
                            Set set = c70Var.f3584;
                            synchronized (d70Var) {
                                if (set.isEmpty()) {
                                    throw new IllegalArgumentException("The set of supported qop types cannot be empty");
                                }
                                d70Var.f4251.clear();
                                d70Var.f4251.addAll(set);
                            }
                            return d70Var;
                        } finally {
                        }
                    }
                    String str3 = c70Var.f3589;
                    synchronized (d70Var) {
                        d70Var.f4254 = str3;
                        String str22 = c70Var.f3588;
                        synchronized (d70Var) {
                        }
                    }
                    return d70Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if ("MD5-sess".equals(d70Var.m4776())) {
                d70Var.f4245 = null;
            }
            String str32 = c70Var.f3589;
            synchronized (d70Var) {
            }
        }
        if ("MD5-sess".equals(d70Var.m4776())) {
        }
        String str322 = c70Var.f3589;
        synchronized (d70Var) {
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static String m4768(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length << 1);
        for (byte b : bArr) {
            sb.append(Integer.toHexString((b & 240) >> 4));
            sb.append(Integer.toHexString(b & 15));
        }
        return sb.toString();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static MessageDigest m4769(String str) {
        String str2 = "MD5";
        if (str != null && !str.equals("MD5") && !str.equals("MD5-sess")) {
            str2 = "SHA-256";
            if (!str.equals("SHA-256") && !str.equals("SHA-256-sess")) {
                jk.m6316("Unsupported algorithm: ".concat(str));
                return null;
            }
        }
        try {
            return MessageDigest.getInstance(str2);
        } catch (NoSuchAlgorithmException unused) {
            jw0.m6363("Mandatory MessageDigest not supported: ".concat(str2));
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static byte[] m4770(MessageDigest messageDigest, byte[] bArr) {
        messageDigest.reset();
        messageDigest.update(bArr);
        return messageDigest.digest();
    }

    public final synchronized String toString() {
        return "DigestChallengeResponse{algorithm=" + this.f4256 + ", realm=" + this.f4246 + ", supportedQopTypes=" + this.f4251 + ", nonce=" + this.f4249 + ", nonceCount=" + this.f4253 + ", clientNonce=" + this.f4250 + ", firstRequestClientNonce=" + this.f4248 + ", opaque=" + this.f4254 + ", username=" + this.f4255 + ", password=*, requestMethod=" + this.f4247 + ", digestUri=" + this.f4252 + ", entityBodyDigest=" + Arrays.toString(this.f4244) + '}';
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final synchronized void m4771() {
        String m4768;
        synchronized (d70.class) {
            try {
                SecureRandom secureRandom = f4243;
                byte[] bArr = f4242;
                secureRandom.nextBytes(bArr);
                m4768 = m4768(bArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            this.f4250 = m4768;
            if ("MD5-sess".equals(m4776())) {
                this.f4245 = null;
            }
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final synchronized String m4772() {
        String str = this.f4246;
        if (str == null) {
            return null;
        }
        return q62.m8358(str);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final synchronized void m4773(byte[] bArr) {
        this.f4244 = m4770(m4769(this.f4256), bArr);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final synchronized String m4774() {
        String str = this.f4249;
        if (str == null) {
            return null;
        }
        return q62.m8358(str);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final synchronized b70 m4775() {
        EnumSet enumSet = this.f4251;
        b70 b70Var = b70.AUTH;
        if (!enumSet.contains(b70Var)) {
            EnumSet enumSet2 = this.f4251;
            b70Var = b70.AUTH_INT;
            if (!enumSet2.contains(b70Var)) {
                EnumSet enumSet3 = this.f4251;
                b70Var = b70.UNSPECIFIED_RFC2069_COMPATIBLE;
                if (!enumSet3.contains(b70Var)) {
                    return null;
                }
            }
        }
        return b70Var;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final synchronized String m4776() {
        return this.f4256;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final synchronized String m4777() {
        if (this.f4255 == null) {
            throw new IllegalStateException("Mandatory username not set");
        }
        if (this.f4257 == null) {
            throw new IllegalStateException("Mandatory password not set");
        }
        if (this.f4246 == null) {
            throw new IllegalStateException("Mandatory realm not set");
        }
        if (this.f4249 == null) {
            throw new IllegalStateException("Mandatory nonce not set");
        }
        if (this.f4252 == null) {
            throw new IllegalStateException("Mandatory digest-uri not set");
        }
        if (this.f4247 == null) {
            throw new IllegalStateException("Mandatory request method not set");
        }
        synchronized (this) {
            try {
            } finally {
            }
        }
        if (Collections.unmodifiableSet(this.f4251).isEmpty() || m4775() == null) {
            throw new IllegalStateException("Mandatory supported qop types not set");
        }
        if (this.f4250 == null && m4775() != b70.UNSPECIFIED_RFC2069_COMPATIBLE) {
            throw new IllegalStateException("Client nonce must be set when qop is set");
        }
        if ("MD5-sess".equals(m4776())) {
            synchronized (this) {
                try {
                    String str = this.f4248;
                    if (str == null) {
                        throw new IllegalStateException("First request client nonce must be set when algorithm is MD5-sess");
                    }
                } finally {
                }
            }
        }
        String m4779 = m4779();
        StringBuilder sb = new StringBuilder("Digest username=");
        sb.append(q62.m8357(this.f4255));
        sb.append(",realm=");
        sb.append(this.f4246);
        sb.append(",nonce=");
        sb.append(this.f4249);
        sb.append(",uri=");
        sb.append(q62.m8357(this.f4252));
        sb.append(",response=");
        sb.append(m4779);
        b70 m4775 = m4775();
        b70 b70Var = b70.UNSPECIFIED_RFC2069_COMPATIBLE;
        if (m4775 != b70Var) {
            sb.append(",cnonce=");
            synchronized (this) {
                try {
                    sb.append(q62.m8357(this.f4250));
                } finally {
                }
            }
        }
        if (this.f4254 != null) {
            sb.append(",opaque=");
            sb.append(this.f4254);
        }
        if (this.f4256 != null) {
            sb.append(",algorithm=");
            sb.append(this.f4256);
        }
        if (m4775() != b70Var) {
            sb.append(",qop=");
            sb.append(m4775().f3031);
        }
        if (m4775() != b70Var) {
            sb.append(",nc=");
            sb.append(String.format("%08x", Integer.valueOf(this.f4253)));
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final synchronized void m4778(String str) {
        if (!m4766(str)) {
            throw new IllegalArgumentException("Unsupported algorithm: " + str);
        }
        this.f4256 = str;
        m4773(new byte[0]);
        this.f4245 = null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String m4779() {
        String str;
        String str2;
        MessageDigest m4769 = m4769(this.f4256);
        b70 m4775 = m4775();
        String str3 = this.f4245;
        if (str3 == null) {
            if (m4776() == null) {
                str3 = m4765(this.f4255, m4772(), this.f4257);
            } else {
                boolean endsWith = m4776().endsWith("-sess");
                String str4 = this.f4255;
                if (endsWith) {
                    String m4768 = m4768(m4770(m4769, m4765(str4, m4772(), this.f4257).getBytes()));
                    String m4774 = m4774();
                    synchronized (this) {
                        str2 = this.f4248;
                    }
                    str3 = m4765(m4768, m4774, str2);
                } else {
                    str3 = m4765(str4, m4772(), this.f4257);
                }
            }
            this.f4245 = str3;
        }
        b70 b70Var = b70.AUTH_INT;
        String str5 = this.f4247;
        String str6 = this.f4252;
        String m4765 = m4775 == b70Var ? m4765(str5, str6, m4768(this.f4244)) : m4765(str5, str6);
        String m47682 = m4768(m4770(m4769, str3.getBytes()));
        String str7 = "";
        int ordinal = m4775.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            String m47742 = m4774();
            String format = String.format("%08x", Integer.valueOf(this.f4253));
            synchronized (this) {
                str = this.f4250;
            }
            String str8 = m4775.f3031;
            byte[] bytes = m4765.getBytes();
            m4769.reset();
            m4769.update(bytes);
            str7 = m4765(m47742, format, str, str8, m4768(m4769.digest()));
        } else if (ordinal == 2) {
            String m47743 = m4774();
            byte[] bytes2 = m4765.getBytes();
            m4769.reset();
            m4769.update(bytes2);
            str7 = m4765(m47743, m4768(m4769.digest()));
        }
        StringBuilder sb = new StringBuilder("\"");
        byte[] bytes3 = (m47682 + ":" + str7).getBytes();
        m4769.reset();
        m4769.update(bytes3);
        sb.append(m4768(m4769.digest()));
        sb.append("\"");
        return sb.toString();
    }
}
