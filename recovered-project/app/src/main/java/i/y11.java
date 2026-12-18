package i;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class y11 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final qp f16506 = new qp('.');

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final qp f16505 = new qp(':');

    static {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static byte[] m9966(String str) {
        if (f16506.mo7305(str) + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            int indexOf = str.indexOf(46, i2);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            try {
                bArr[i3] = m9969(i2, indexOf, str);
                i2 = indexOf + 1;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0136, code lost:
    
        return r14.array();
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00e1, code lost:
    
        if (r14 != 8) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0137, code lost:
    
        if (r2 == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0139, code lost:
    
        if (r1 != (-1)) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x013f, code lost:
    
        return m9966(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r3 == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        if (r2 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0036, code lost:
    
        r2 = r13.lastIndexOf(58) + 1;
        r10 = r13.substring(0, r2);
        r13 = m9966(r13.substring(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:
    
        if (r13 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r13 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004b, code lost:
    
        r13 = i.ab2.AnonymousClass0.m(r10, java.lang.Integer.toHexString(((r13[0] & 255) << 8) | (r13[1] & 255)), ":", java.lang.Integer.toHexString((r13[3] & 255) | ((r13[2] & 255) << 8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0070, code lost:
    
        if (r1 == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (r14 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0074, code lost:
    
        r14.f10221 = r13.substring(r1 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        r13 = r13.substring(0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        r14 = i.y11.f16505.mo7305(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r14 < 2) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        if (r14 > 8) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
    
        r14 = r14 + 1;
        r1 = 8 - r14;
        r2 = 0;
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0094, code lost:
    
        if (r2 >= (r13.length() - 1)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009a, code lost:
    
        if (r13.charAt(r2) != ':') goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
    
        if (r13.charAt(r2 + 1) != ':') goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a4, code lost:
    
        if (r10 != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        r10 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a8, code lost:
    
        if (r2 != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00aa, code lost:
    
        r10 = r1 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b1, code lost:
    
        if (r2 != (r13.length() - 2)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b3, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b5, code lost:
    
        r1 = r10;
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b7, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00be, code lost:
    
        if (r13.charAt(0) != ':') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c4, code lost:
    
        if (r13.charAt(1) != ':') goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00cf, code lost:
    
        if (r13.charAt(r13.length() - 1) != ':') goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00da, code lost:
    
        if (r13.charAt(r13.length() - 2) != ':') goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dc, code lost:
    
        if (r10 == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00de, code lost:
    
        if (r1 > 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e3, code lost:
    
        r14 = java.nio.ByteBuffer.allocate(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00eb, code lost:
    
        if (r13.charAt(0) == ':') goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00ed, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f2, code lost:
    
        if (r5 >= r13.length()) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f4, code lost:
    
        r2 = r13.indexOf(58, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00f8, code lost:
    
        if (r2 != (-1)) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00fa, code lost:
    
        r2 = r13.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0102, code lost:
    
        if (r13.charAt(r5) != ':') goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0104, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0105, code lost:
    
        if (r3 >= r1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0107, code lost:
    
        r14.putShort(0);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0129, code lost:
    
        r5 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x010d, code lost:
    
        r3 = r2 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x010f, code lost:
    
        if (r3 <= 0) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0112, code lost:
    
        if (r3 > 4) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0114, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0115, code lost:
    
        if (r5 >= r2) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0117, code lost:
    
        r3 = (r3 << 4) | java.lang.Character.digit(r13.charAt(r5), 16);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0125, code lost:
    
        r14.putShort((short) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0131, code lost:
    
        throw new java.lang.NumberFormatException();
     */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m9967(String str, ne0 ne0Var) {
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int i3 = 1;
            if (i2 >= str.length()) {
                i2 = -1;
                break;
            }
            char charAt = str.charAt(i2);
            if (charAt != '.') {
                if (charAt != ':') {
                    if (charAt == '%') {
                        break;
                    }
                    if (Character.digit(charAt, 16) == -1) {
                        break;
                    }
                } else {
                    if (z) {
                        break;
                    }
                    z2 = true;
                }
            } else {
                z = true;
            }
            i2++;
        }
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static InetAddress m9968(String str) {
        ne0 ne0Var = new ne0(3);
        byte[] m9967 = m9967(str, ne0Var);
        if (m9967 != null) {
            String str2 = ne0Var.f10221;
            try {
                InetAddress byAddress = InetAddress.getByAddress(m9967);
                if (str2 == null) {
                    return byAddress;
                }
                if (!(byAddress instanceof Inet6Address)) {
                    throw new IllegalArgumentException("Unexpected state, scope should only appear for ipv6");
                }
                Inet6Address inet6Address = (Inet6Address) byAddress;
                int length = str2.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (i2 <= 214748364) {
                        int i4 = i2 * 10;
                        int digit = Character.digit(str2.charAt(i3), 10);
                        if (digit >= 0) {
                            i2 = i4 + digit;
                        }
                    }
                    i2 = -1;
                }
                if (i2 != -1) {
                    return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), i2);
                }
                try {
                    NetworkInterface byName = NetworkInterface.getByName(str2);
                    if (byName != null) {
                        return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), byName);
                    }
                    Locale locale = Locale.ROOT;
                    throw new IllegalArgumentException("No such interface: '" + str2 + "'");
                } catch (SocketException | UnknownHostException e) {
                    throw new IllegalArgumentException("No such interface: " + str2, e);
                }
            } catch (UnknownHostException e2) {
                jk.m6315(e2);
            }
        } else {
            Locale locale2 = Locale.ROOT;
            jk.m6316(f30.m5288("'", str, "' is not an IP string literal."));
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static byte m9969(int i2, int i3, String str) {
        int i4 = i3 - i2;
        if (i4 <= 0 || i4 > 3) {
            throw new NumberFormatException();
        }
        if (i4 > 1 && str.charAt(i2) == '0') {
            throw new NumberFormatException();
        }
        int i5 = 0;
        while (i2 < i3) {
            int i6 = i5 * 10;
            int digit = Character.digit(str.charAt(i2), 10);
            if (digit < 0) {
                throw new NumberFormatException();
            }
            i5 = i6 + digit;
            i2++;
        }
        if (i5 <= 255) {
            return (byte) i5;
        }
        throw new NumberFormatException();
    }
}
