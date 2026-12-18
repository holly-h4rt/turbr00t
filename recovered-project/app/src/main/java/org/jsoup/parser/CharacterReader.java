package org.jsoup.parser;

import acr.browser.lightning.view.Barcode;
import i.up;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.util.Arrays;
import org.jsoup.helper.Validate;
import org.jsoup.internal.LineMap;
import org.jsoup.internal.SoftPool;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class CharacterReader implements AutoCloseable {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final SoftPool f18572 = new SoftPool(new up(0));

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final SoftPool f18573 = new SoftPool(new up(1));

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f18574;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f18575;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f18576;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String[] f18577;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Reader f18578;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f18579;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public char[] f18580;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public LineMap f18581;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f18582;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f18583;

    public CharacterReader(Reader reader) {
        this.f18575 = 0;
        this.f18582 = -1;
        this.f18581 = null;
        Validate.notNull(reader);
        this.f18578 = reader;
        this.f18580 = (char[]) f18573.borrow();
        this.f18577 = (String[]) f18572.borrow();
        m11118();
    }

    public CharacterReader(Reader reader, int i2) {
        this(reader);
    }

    public CharacterReader(String str) {
        this(new StringReader(str));
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static String m11114(char[] cArr, String[] strArr, int i2, int i3) {
        if (i3 > 12) {
            return new String(cArr, i2, i3);
        }
        if (i3 < 1) {
            return "";
        }
        int i4 = i3 + i2;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = i2; i7 < i4; i7++) {
            i6 = (i6 * 31) + cArr[i7];
        }
        int i8 = i6 & 511;
        String str = strArr[i8];
        if (str != null && i3 == str.length()) {
            int i9 = i2;
            int i10 = i3;
            while (true) {
                int i11 = i10 - 1;
                if (i10 == 0) {
                    break;
                }
                int i12 = i9 + 1;
                int i13 = i5 + 1;
                if (cArr[i9] != str.charAt(i5)) {
                    break;
                }
                i9 = i12;
                i10 = i11;
                i5 = i13;
            }
            return str;
        }
        str = new String(cArr, i2, i3);
        strArr[i8] = str;
        return str;
    }

    public void advance() {
        this.f18579++;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        SoftPool softPool = f18572;
        SoftPool softPool2 = f18573;
        Reader reader = this.f18578;
        if (reader != null) {
            try {
                reader.close();
                this.f18578 = null;
                Arrays.fill(this.f18580, (char) 0);
                softPool2.release(this.f18580);
                this.f18580 = null;
                softPool.release(this.f18577);
            } catch (IOException unused) {
                this.f18578 = null;
                Arrays.fill(this.f18580, (char) 0);
                softPool2.release(this.f18580);
                this.f18580 = null;
                softPool.release(this.f18577);
            } catch (Throwable th) {
                this.f18578 = null;
                Arrays.fill(this.f18580, (char) 0);
                softPool2.release(this.f18580);
                this.f18580 = null;
                softPool.release(this.f18577);
                this.f18577 = null;
                this.f18581 = null;
                throw th;
            }
            this.f18577 = null;
            this.f18581 = null;
        }
    }

    public int columnNumber() {
        int pos = pos();
        return !isTrackNewlines() ? pos + 1 : this.f18581.columnNumber(pos);
    }

    public char consume() {
        m11118();
        int i2 = this.f18579;
        char c = i2 >= this.f18574 ? (char) 65535 : this.f18580[i2];
        this.f18579 = i2 + 1;
        return c;
    }

    public String consumeTo(char c) {
        int i2;
        m11118();
        int i3 = this.f18579;
        while (true) {
            if (i3 >= this.f18574) {
                i2 = -1;
                break;
            }
            if (c == this.f18580[i3]) {
                i2 = i3 - this.f18579;
                break;
            }
            i3++;
        }
        if (i2 == -1) {
            return m11120();
        }
        String m11114 = m11114(this.f18580, this.f18577, this.f18579, i2);
        this.f18579 += i2;
        return m11114;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        r2 = r1 + 1;
        r5 = (r11.length() + r2) - 1;
        r6 = r10.f18574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (r1 >= r6) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r5 > r6) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r6 = r2;
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r6 >= r5) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (r11.charAt(r7) != r10.f18580[r6]) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        r6 = r6 + 1;
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        if (r6 != r5) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        r1 = r1 - r10.f18579;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0049, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r0 != r10.f18580[r1]) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        if (r1 >= r10.f18574) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r0 == r10.f18580[r1]) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String consumeTo(String str) {
        int i2;
        int length;
        String m11114;
        int i3;
        m11118();
        char charAt = str.charAt(0);
        int i4 = this.f18579;
        while (true) {
            if (i4 >= this.f18574) {
                i2 = -1;
                break;
            }
            i4 = i3;
        }
        if (i2 != -1) {
            m11114 = m11114(this.f18580, this.f18577, this.f18579, i2);
            length = this.f18579 + i2;
        } else {
            if (this.f18574 - this.f18579 < str.length()) {
                return m11120();
            }
            length = (this.f18574 - str.length()) + 1;
            char[] cArr = this.f18580;
            String[] strArr = this.f18577;
            int i5 = this.f18579;
            m11114 = m11114(cArr, strArr, i5, length - i5);
        }
        this.f18579 = length;
        return m11114;
    }

    public String consumeToAny(char... cArr) {
        m11118();
        int i2 = this.f18579;
        int i3 = this.f18574;
        char[] cArr2 = this.f18580;
        int i4 = i2;
        loop0: while (i4 < i3) {
            char c = cArr2[i4];
            for (char c2 : cArr) {
                if (c == c2) {
                    break loop0;
                }
            }
            i4++;
        }
        return m11117(i2, i4);
    }

    public char current() {
        m11118();
        int i2 = this.f18579;
        if (i2 >= this.f18574) {
            return (char) 65535;
        }
        return this.f18580[i2];
    }

    public boolean isEmpty() {
        m11118();
        return this.f18579 >= this.f18574;
    }

    public boolean isTrackNewlines() {
        return this.f18581 != null;
    }

    public int lineNumber() {
        int pos = pos();
        if (isTrackNewlines()) {
            return this.f18581.lineNumber(pos);
        }
        return 1;
    }

    public int pos() {
        return Math.min(this.f18579, this.f18574) + this.f18576;
    }

    public String toString() {
        int i2 = this.f18574;
        int i3 = this.f18579;
        int i4 = i2 - i3;
        return i4 < 0 ? "" : new String(this.f18580, i3, i4);
    }

    public void trackNewlines(boolean z) {
        if (!z) {
            this.f18581 = null;
        } else if (this.f18581 == null) {
            this.f18581 = new LineMap();
            m11127();
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final String m11115(char c, char c2, char c3) {
        m11118();
        int i2 = this.f18579;
        int i3 = this.f18574;
        char[] cArr = this.f18580;
        int i4 = i2;
        while (i4 < i3) {
            char c4 = cArr[i4];
            if (c4 == c || c4 == c2 || c4 == c3) {
                break;
            }
            i4++;
        }
        return m11117(i2, i4);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final String m11116() {
        m11118();
        int i2 = this.f18579;
        int i3 = this.f18574;
        char[] cArr = this.f18580;
        int i4 = i2;
        while (i4 < i3 && StringUtil.isAsciiLetter(cArr[i4])) {
            i4++;
        }
        this.f18579 = i4;
        return i4 > i2 ? m11114(this.f18580, this.f18577, i2, i4 - i2) : "";
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String m11117(int i2, int i3) {
        this.f18579 = i3;
        return i3 > i2 ? m11114(this.f18580, this.f18577, i2, i3 - i2) : "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0035, code lost:
    
        r5.f18583 = true;
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11118() {
        int i2;
        if (this.f18583 || (i2 = this.f18579) < this.f18575 || this.f18582 != -1) {
            return;
        }
        this.f18576 += i2;
        int i3 = this.f18574 - i2;
        this.f18574 = i3;
        if (i3 > 0) {
            char[] cArr = this.f18580;
            System.arraycopy(cArr, i2, cArr, 0, i3);
        }
        this.f18579 = 0;
        while (true) {
            int i4 = this.f18574;
            if (i4 >= 2048) {
                break;
            }
            try {
                Reader reader = this.f18578;
                char[] cArr2 = this.f18580;
                int read = reader.read(cArr2, i4, cArr2.length - i4);
                if (read != -1) {
                    if (read == 0) {
                        break;
                    } else {
                        this.f18574 += read;
                    }
                } else {
                    break;
                }
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        this.f18575 = Math.min(this.f18574, Barcode.UPC_E);
        m11127();
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final boolean m11119(char c) {
        return !isEmpty() && this.f18580[this.f18579] == c;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final String m11120() {
        m11118();
        char[] cArr = this.f18580;
        String[] strArr = this.f18577;
        int i2 = this.f18579;
        String m11114 = m11114(cArr, strArr, i2, this.f18574 - i2);
        this.f18579 = this.f18574;
        return m11114;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final boolean m11121(String str) {
        if (!m11128(str)) {
            return false;
        }
        this.f18579 = str.length() + this.f18579;
        return true;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final boolean m11122(String str) {
        m11118();
        m11118();
        int length = str.length();
        if (length > this.f18574 - this.f18579) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != this.f18580[this.f18579 + i2]) {
                return false;
            }
        }
        this.f18579 = str.length() + this.f18579;
        return true;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final boolean m11123() {
        if (isEmpty()) {
            return false;
        }
        return StringUtil.isAsciiLetter(this.f18580[this.f18579]);
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final boolean m11124(char... cArr) {
        if (isEmpty()) {
            return false;
        }
        m11118();
        char c = this.f18580[this.f18579];
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final void m11125() {
        int i2 = this.f18579;
        if (i2 < 1) {
            throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
        }
        this.f18579 = i2 - 1;
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final void m11126() {
        int i2 = this.f18582;
        if (i2 == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.f18579 = i2;
        this.f18582 = -1;
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final void m11127() {
        if (isTrackNewlines()) {
            for (int i2 = this.f18579; i2 < this.f18574; i2++) {
                if (this.f18580[i2] == '\n') {
                    this.f18581.addLineStart(this.f18576 + 1 + i2);
                }
            }
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final boolean m11128(String str) {
        m11118();
        int length = str.length();
        int i2 = this.f18574;
        int i3 = this.f18579;
        if (length > i2 - i3) {
            return false;
        }
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            char c = this.f18580[i3 + i4];
            if (charAt != c && Character.toUpperCase(charAt) != Character.toUpperCase(c)) {
                return false;
            }
        }
        return true;
    }
}
