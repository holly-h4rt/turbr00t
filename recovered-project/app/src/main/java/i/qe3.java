package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.Barcode;
import acr.browser.lightning.view.LightningView;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.appcompat.widget.ResourceManagerInternal;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import i.ab2;
import idm.internet.download.manager.userscript.UserScript;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.R;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class qe3 {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final ne0 f12270;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final us f12271;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static Method f12288;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static boolean f12289;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static Method f12290;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final int[] f12286 = new int[0];

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Object[] f12285 = new Object[0];

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final bu0 f12287 = new bu0(4, 0);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final ax1 f12280 = new ax1("alpha", 3);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final ax1 f12278 = new ax1("pivotX", 4);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final ax1 f12279 = new ax1("pivotY", 5);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final ax1 f12283 = new ax1("translationX", 6);

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final ax1 f12284 = new ax1("translationY", 7);

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final ax1 f12281 = new ax1("rotation", 8);

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final ax1 f12282 = new ax1("rotationX", 9);

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final ax1 f12274 = new ax1("rotationY", 10);

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final ax1 f12275 = new ax1("scaleX", 11);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final ax1 f12272 = new ax1("scaleY", 0);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final bx1 f12273 = new bx1("scrollX", 0);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final bx1 f12277 = new bx1("scrollY", 1);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final ax1 f12276 = new ax1("x", 1);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final ax1 f12269 = new ax1("y", 2);

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final us f12291 = new us(7);

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final us f12292 = new us(8);

    static {
        int i2 = 6;
        f12270 = new ne0("NO_THREAD_ELEMENTS", i2);
        f12271 = new us(i2);
    }

    public static String O(Context context, int i2) {
        if (i2 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i2);
        } catch (Exception unused) {
            return f30.m5276(i2, "?");
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static String m8483(String str) {
        return (str == null || str.isEmpty()) ? "" : str.replace("&nbsp;", " ").replace("&#160;", " ").replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&#39;", "'");
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static String m8484(byte[] bArr, int i2, int i3) {
        int length;
        zj2.m10392();
        if (i3 <= 0 || i2 < 0 || i2 > (length = bArr.length) || i2 + i3 > length) {
            return "";
        }
        Charset charset = StandardCharsets.UTF_8;
        if (i3 >= 3 && (bArr[i2] & 255) == 239 && (bArr[i2 + 1] & 255) == 187 && (bArr[i2 + 2] & 255) == 191) {
            i2 += 3;
            i3 -= 3;
        } else {
            if (i3 >= 2 && (bArr[i2] & 255) == 254 && (bArr[i2 + 1] & 255) == 255) {
                charset = StandardCharsets.UTF_16BE;
            } else if (i3 >= 2 && (bArr[i2] & 255) == 255 && (255 & bArr[i2 + 1]) == 254) {
                charset = StandardCharsets.UTF_16LE;
            }
            i2 += 2;
            i3 -= 2;
        }
        return new String(bArr, i2, i3, charset);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static void m8485(Canvas canvas, boolean z) {
        if (z) {
            vn.m9726(canvas);
        } else {
            vn.m9727(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x013f, code lost:
    
        if ("dDwWsS".indexOf(r21.charAt(r4)) >= 0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0219, code lost:
    
        if (r21.charAt(r13) == ',') goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x021b, code lost:
    
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0221, code lost:
    
        if (r13 >= r21.length()) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x022b, code lost:
    
        if (m8506(r21.charAt(r13)) == false) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0232, code lost:
    
        if (r13 >= r21.length()) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0238, code lost:
    
        if (r21.charAt(r13) == '}') goto L153;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:142:0x0184. Please report as an issue. */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pattern m8486(String str, boolean z) {
        Pattern pattern;
        String sb;
        HashMap hashMap;
        boolean z2;
        String str2;
        int i2;
        char c;
        boolean z3;
        int i3 = z ? 2 : 0;
        int length = str.length();
        HashMap hashMap2 = new HashMap();
        boolean z4 = false;
        int i4 = 0;
        int i5 = 0;
        loop0: while (true) {
            char c2 = ']';
            pattern = null;
            if (i4 < length) {
                char charAt = str.charAt(i4);
                if (charAt != '\\') {
                    if (!z4) {
                        if (charAt != '[') {
                            if (charAt == '(') {
                                if (!str.startsWith("(?", i4)) {
                                    i5++;
                                } else if (str.startsWith("(?<", i4) && !str.startsWith("(?<=", i4) && !str.startsWith("(?<!", i4)) {
                                    int i6 = i4 + 3;
                                    int indexOf = str.indexOf(62, i6);
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    String substring = str.substring(i6, indexOf);
                                    if (!substring.isEmpty()) {
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= substring.length()) {
                                                if (hashMap2.containsKey(substring)) {
                                                    break;
                                                }
                                                i5++;
                                                hashMap2.put(substring, Integer.valueOf(i5));
                                            } else {
                                                char charAt2 = substring.charAt(i7);
                                                if (charAt2 != '$' && charAt2 != '_' && !Character.isLetter(charAt2) && (i7 <= 0 || !Character.isDigit(charAt2))) {
                                                    break loop0;
                                                }
                                                i7++;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            } else {
                                continue;
                            }
                        } else if (!str.startsWith("[]", i4)) {
                            if (str.startsWith("[^]", i4)) {
                                i4 += 2;
                            } else {
                                z4 = true;
                            }
                        }
                    } else if (charAt == ']') {
                        z4 = false;
                    }
                    i4++;
                }
                i4++;
                i4++;
            } else if (!z4) {
                String str3 = "(?<=";
                StringBuilder sb2 = new StringBuilder(length + 16);
                boolean z5 = z4;
                int i8 = 0;
                boolean z6 = false;
                while (true) {
                    if (i8 < length) {
                        char charAt3 = str.charAt(i8);
                        String str4 = str3;
                        if (z5) {
                            if (charAt3 == c2) {
                                sb2.append(c2);
                                hashMap = hashMap2;
                                str2 = str4;
                                z5 = false;
                                i2 = i5;
                            } else if (charAt3 == '\\') {
                                i8++;
                                if (i8 < length) {
                                    char charAt4 = str.charAt(i8);
                                    if ("dDwWsS".indexOf(charAt4) >= 0) {
                                        sb2.append('\\');
                                        sb2.append(charAt4);
                                        z6 = true;
                                        hashMap = hashMap2;
                                        z2 = z5;
                                        str2 = str4;
                                        i2 = i5;
                                        i8++;
                                        str3 = str2;
                                        i5 = i2;
                                        hashMap2 = hashMap;
                                        z5 = z2;
                                        c2 = ']';
                                    } else {
                                        str2 = str4;
                                        i8 = m8494(str, i8, true, i5, hashMap2, sb2);
                                        if (i8 >= 0) {
                                            i2 = i5;
                                            hashMap = hashMap2;
                                        }
                                    }
                                }
                            } else {
                                str2 = str4;
                                i2 = i5;
                                if (charAt3 == '-') {
                                    if (z6) {
                                        hashMap = hashMap2;
                                        z3 = z5;
                                    } else {
                                        int i9 = i8 + 1;
                                        hashMap = hashMap2;
                                        int i10 = i8 + 2;
                                        z3 = z5;
                                        if (i10 < str.length()) {
                                            if (str.charAt(i9) == '\\') {
                                            }
                                        }
                                    }
                                    sb2.append("\\-");
                                    z5 = z3;
                                } else {
                                    hashMap = hashMap2;
                                    z3 = z5;
                                }
                                if (charAt3 == '[' || charAt3 == '&') {
                                    sb2.append('\\');
                                }
                                sb2.append(charAt3);
                                z5 = z3;
                            }
                            z2 = z5;
                            z6 = false;
                            i8++;
                            str3 = str2;
                            i5 = i2;
                            hashMap2 = hashMap;
                            z5 = z2;
                            c2 = ']';
                        } else {
                            hashMap = hashMap2;
                            z2 = z5;
                            str2 = str4;
                            i2 = i5;
                            if (charAt3 != '(') {
                                if (charAt3 != '?') {
                                    if (charAt3 != '{') {
                                        if (charAt3 != '}') {
                                            if (charAt3 != '*' && charAt3 != '+') {
                                                switch (charAt3) {
                                                    case '[':
                                                        if (str.startsWith("[]", i8)) {
                                                            sb2.append("(?!)");
                                                            i8++;
                                                            i8++;
                                                            str3 = str2;
                                                            i5 = i2;
                                                            hashMap2 = hashMap;
                                                            z5 = z2;
                                                            c2 = ']';
                                                        } else if (str.startsWith("[^]", i8)) {
                                                            sb2.append("[\\s\\S]");
                                                            i8 += 2;
                                                            i8++;
                                                            str3 = str2;
                                                            i5 = i2;
                                                            hashMap2 = hashMap;
                                                            z5 = z2;
                                                            c2 = ']';
                                                        } else {
                                                            sb2.append('[');
                                                            int i11 = i8 + 1;
                                                            if (i11 < length && str.charAt(i11) == '^') {
                                                                sb2.append('^');
                                                                i8 = i11;
                                                            }
                                                            z5 = true;
                                                            z2 = z5;
                                                            z6 = false;
                                                            i8++;
                                                            str3 = str2;
                                                            i5 = i2;
                                                            hashMap2 = hashMap;
                                                            z5 = z2;
                                                            c2 = ']';
                                                        }
                                                        break;
                                                    case '\\':
                                                        i8++;
                                                        if (i8 >= length) {
                                                            break;
                                                        } else {
                                                            c = str.charAt(i8);
                                                            if ("dDwWsS".indexOf(c) >= 0 || c == 'b' || c == 'B') {
                                                                sb2.append('\\');
                                                                sb2.append(c);
                                                                i8++;
                                                                str3 = str2;
                                                                i5 = i2;
                                                                hashMap2 = hashMap;
                                                                z5 = z2;
                                                                c2 = ']';
                                                            } else {
                                                                i8 = m8494(str, i8, false, i2, hashMap, sb2);
                                                                if (i8 < 0) {
                                                                    break;
                                                                } else {
                                                                    i8++;
                                                                    str3 = str2;
                                                                    i5 = i2;
                                                                    hashMap2 = hashMap;
                                                                    z5 = z2;
                                                                    c2 = ']';
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case ']':
                                                        break;
                                                    default:
                                                        sb2.append(charAt3);
                                                        i8++;
                                                        str3 = str2;
                                                        i5 = i2;
                                                        hashMap2 = hashMap;
                                                        z5 = z2;
                                                        c2 = ']';
                                                }
                                            }
                                        }
                                        sb2.append('\\');
                                        sb2.append(charAt3);
                                        i8++;
                                        str3 = str2;
                                        i5 = i2;
                                        hashMap2 = hashMap;
                                        z5 = z2;
                                        c2 = ']';
                                    } else {
                                        int i12 = i8 + 1;
                                        int i13 = i12;
                                        while (i13 < str.length() && m8506(str.charAt(i13))) {
                                            i13++;
                                        }
                                        if (i13 != i12 && i13 < str.length()) {
                                        }
                                        i13 = -1;
                                        if (i13 < 0) {
                                            sb2.append("\\{");
                                        } else {
                                            sb2.append((CharSequence) str, i8, i13 + 1);
                                            if (!m8509(i13, str)) {
                                                i8 = i13;
                                            }
                                        }
                                        i8++;
                                        str3 = str2;
                                        i5 = i2;
                                        hashMap2 = hashMap;
                                        z5 = z2;
                                        c2 = ']';
                                    }
                                }
                                sb2.append(charAt3);
                                if (!m8509(i8, str)) {
                                    i8++;
                                    str3 = str2;
                                    i5 = i2;
                                    hashMap2 = hashMap;
                                    z5 = z2;
                                    c2 = ']';
                                }
                            } else if (!str.startsWith("(?", i8)) {
                                c = '(';
                                sb2.append(c);
                                i8++;
                                str3 = str2;
                                i5 = i2;
                                hashMap2 = hashMap;
                                z5 = z2;
                                c2 = ']';
                            } else if (str.startsWith("(?:", i8) || str.startsWith("(?=", i8) || str.startsWith("(?!", i8)) {
                                sb2.append((CharSequence) str, i8, i8 + 3);
                                i8 += 2;
                                i8++;
                                str3 = str2;
                                i5 = i2;
                                hashMap2 = hashMap;
                                z5 = z2;
                                c2 = ']';
                            } else {
                                if (str.startsWith(str2, i8) || str.startsWith("(?<!", i8)) {
                                    sb2.append((CharSequence) str, i8, i8 + 4);
                                    i8 += 3;
                                } else if (str.startsWith("(?<", i8)) {
                                    sb2.append('(');
                                    i8 = str.indexOf(62, i8 + 3);
                                }
                                i8++;
                                str3 = str2;
                                i5 = i2;
                                hashMap2 = hashMap;
                                z5 = z2;
                                c2 = ']';
                            }
                        }
                    } else if (!z5) {
                        sb = sb2.toString();
                    }
                }
            }
        }
        sb = null;
        if (sb != null) {
            try {
                return Pattern.compile(sb, i3);
            } catch (RuntimeException unused) {
            }
        }
        try {
            pattern = Pattern.compile(str, i3);
        } catch (RuntimeException unused2) {
        }
        return pattern;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static boolean m8487(File file, Resources resources, int i2) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i2);
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            boolean m8491 = m8491(inputStream, file);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            return m8491;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static e72 m8488(int i2) {
        return y21.m9986((i2 & 1) != 0 ? 8 : 10, 1.0f / ((float) Math.cos(f43.f5390 / r3)), new hx(2), null);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final int m8489(p72 p72Var, String str) {
        p72Var.getClass();
        int columnCount = p72Var.getColumnCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= columnCount) {
                i3 = -1;
                break;
            }
            if (str.equals(p72Var.getColumnName(i3))) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            return i3;
        }
        String str2 = "`" + str + '`';
        int columnCount2 = p72Var.getColumnCount();
        while (true) {
            if (i2 >= columnCount2) {
                i2 = -1;
                break;
            }
            if (str2.equals(p72Var.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        return -1;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static da1 m8490() {
        return new da1(10);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static boolean m8491(InputStream inputStream, File file) {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            fileOutputStream = fileOutputStream2;
        }
        try {
            byte[] bArr = new byte[Barcode.UPC_E];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
            }
            fileOutputStream.close();
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return true;
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            e.getMessage();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            }
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final int m8492(int i2, int i3, int[] iArr) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final int m8493(long[] jArr, int i2, long j) {
        jArr.getClass();
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j2 = jArr[i5];
            if (j2 < j) {
                i4 = i5 + 1;
            } else {
                if (j2 <= j) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x002f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m8494(String str, int i2, boolean z, int i3, HashMap hashMap, StringBuilder sb) {
        int i4;
        int i5;
        int i6;
        int charAt;
        char charAt2;
        int i7;
        char charAt3 = str.charAt(i2);
        if (charAt3 != 'b') {
            if (charAt3 != 'c') {
                if (charAt3 != 'f') {
                    char c = 'k';
                    if (charAt3 != 'k') {
                        if (charAt3 != 'n' && charAt3 != 'r') {
                            c = 'x';
                            if (charAt3 != 'x') {
                                switch (charAt3) {
                                    case R.styleable.AppCompatTheme_viewInflaterClass /* 116 */:
                                        break;
                                    case R.styleable.AppCompatTheme_windowActionBar /* 117 */:
                                        int i8 = i2 + 1;
                                        int i9 = i2 + 5;
                                        if (i9 <= str.length()) {
                                            for (int i10 = i8; i10 < i9; i10++) {
                                                if (Character.digit(str.charAt(i10), 16) >= 0) {
                                                }
                                            }
                                            sb.append("\\u");
                                            sb.append((CharSequence) str, i8, i9);
                                            return i2 + 4;
                                        }
                                        sb.append('u');
                                        return i2;
                                    case R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                                        i4 = 11;
                                        break;
                                    default:
                                        if (!m8506(charAt3)) {
                                            if ((charAt3 < 'a' || charAt3 > 'z') && (charAt3 < 'A' || charAt3 > 'Z')) {
                                                if (charAt3 >= 128) {
                                                    m8501(charAt3, sb);
                                                    return i2;
                                                }
                                            }
                                            sb.append(charAt3);
                                            return i2;
                                        }
                                        int i11 = i2;
                                        while (true) {
                                            i6 = i11 + 1;
                                            if (i6 < str.length() && m8506(str.charAt(i6))) {
                                                i11 = i6;
                                            }
                                        }
                                        if (!z && str.charAt(i2) != '0') {
                                            long j = 0;
                                            int i12 = i2;
                                            while (true) {
                                                if (i12 <= i11) {
                                                    j = (j * 10) + (str.charAt(i12) - '0');
                                                    if (j > 2147483647L) {
                                                        i7 = Integer.MAX_VALUE;
                                                    } else {
                                                        i12++;
                                                    }
                                                } else {
                                                    i7 = (int) j;
                                                }
                                            }
                                            if (i7 <= i3) {
                                                sb.append("(?:\\");
                                                sb.append(i7);
                                                sb.append(')');
                                                return i11;
                                            }
                                        }
                                        char charAt4 = str.charAt(i2);
                                        if (charAt4 != '8' && charAt4 != '9') {
                                            if (charAt4 != '0' || (i2 != i11 && (charAt2 = str.charAt(i2 + 1)) >= '0' && charAt2 <= '7')) {
                                                int i13 = i2;
                                                while (i13 <= i11 && i13 < i2 + 3) {
                                                    char charAt5 = str.charAt(i13);
                                                    if (charAt5 >= '0' && charAt5 <= '7' && (charAt = (r6 << 3) + (str.charAt(i13) - '0')) <= 255) {
                                                        i13++;
                                                        r6 = charAt;
                                                    }
                                                }
                                                m8501(r6, sb);
                                                sb.append((CharSequence) str, i13, i6);
                                                return i11;
                                            }
                                            m8501(0, sb);
                                            i2++;
                                        }
                                        sb.append((CharSequence) str, i2, i6);
                                        return i11;
                                }
                            } else {
                                int i14 = i2 + 1;
                                int i15 = i2 + 3;
                                if (i15 <= str.length()) {
                                    for (int i16 = i14; i16 < i15; i16++) {
                                        if (Character.digit(str.charAt(i16), 16) >= 0) {
                                        }
                                    }
                                    sb.append("\\x");
                                    sb.append((CharSequence) str, i14, i15);
                                    return i2 + 2;
                                }
                            }
                        }
                    } else if (!z && !hashMap.isEmpty()) {
                        int i17 = i2 + 2;
                        i5 = str.indexOf(62, i17);
                        int i18 = i2 + 1;
                        Integer num = (i18 >= str.length() || str.charAt(i18) != '<' || i5 <= 0) ? null : (Integer) hashMap.get(str.substring(i17, i5));
                        if (num == null) {
                            return -1;
                        }
                        sb.append("(?:\\");
                        sb.append(num);
                        sb.append(')');
                    }
                    sb.append(c);
                    return i2;
                }
                sb.append('\\');
                sb.append(charAt3);
                return i2;
            }
            i5 = i2 + 1;
            r6 = i5 < str.length() ? str.charAt(i5) : (char) 0;
            if ((r6 < 'a' || r6 > 'z') && ((r6 < 'A' || r6 > 'Z') && !(z && (m8506(r6) || r6 == '_')))) {
                sb.append("\\\\c");
                return i2;
            }
            m8501(r6 % ' ', sb);
            return i5;
        }
        i4 = 8;
        m8501(i4, sb);
        return i2;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static ArrayList m8495(Collection collection, List list, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList(list.size() + collection.size() + 1);
        if (!collection.isEmpty() || !list.isEmpty()) {
            arrayList.add(new k23(1, charSequence, null, (char) 0, null, null));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                f23 f23Var = (f23) it.next();
                String str = f23Var.f5354;
                String str2 = f23Var.f5350;
                if (TextUtils.isEmpty(str2)) {
                    str2 = null;
                }
                String str3 = str2;
                String str4 = f23Var.f5348;
                char c = 0;
                if (!TextUtils.isEmpty(str4)) {
                    c = str4.substring(0, 1).toLowerCase(Locale.ROOT).charAt(0);
                }
                arrayList.add(new k23(0, str, str3, c, f23Var, null));
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                UserScript userScript = (UserScript) it2.next();
                arrayList.add(new k23(2, userScript.getName(), null, (char) 0, null, userScript.getScriptId()));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [i.fg2, i.zk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [i.fg2, i.zk, java.lang.Object] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m8496(long j, zk zkVar, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j2;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 < i4) {
            for (int i9 = i3; i9 < i4; i9++) {
                if (((xl) arrayList4.get(i9)).mo9134() >= i8) {
                }
            }
            xl xlVar = (xl) arrayList.get(i3);
            xl xlVar2 = (xl) arrayList4.get(i4 - 1);
            if (i8 == xlVar.mo9134()) {
                int intValue = ((Number) arrayList5.get(i3)).intValue();
                int i10 = i3 + 1;
                xl xlVar3 = (xl) arrayList4.get(i10);
                i5 = i10;
                i6 = intValue;
                xlVar = xlVar3;
            } else {
                i5 = i3;
                i6 = -1;
            }
            if (xlVar.mo9135(i8) == xlVar2.mo9135(i8)) {
                int min = Math.min(xlVar.mo9134(), xlVar2.mo9134());
                int i11 = 0;
                for (int i12 = i8; i12 < min && xlVar.mo9135(i12) == xlVar2.mo9135(i12); i12++) {
                    i11++;
                }
                long j3 = (zkVar.f17356 / 4) + j + 2 + i11 + 1;
                zkVar.m10405(-i11);
                zkVar.m10405(i6);
                int i13 = i8 + i11;
                while (i8 < i13) {
                    zkVar.m10405(xlVar.mo9135(i8) & 255);
                    i8++;
                }
                if (i5 + 1 == i4) {
                    if (i13 == ((xl) arrayList4.get(i5)).mo9134()) {
                        zkVar.m10405(((Number) arrayList5.get(i5)).intValue());
                        return;
                    } else {
                        jk.m6318("Check failed.");
                        return;
                    }
                }
                ?? obj = new Object();
                zkVar.m10405(((int) ((obj.f17356 / 4) + j3)) * (-1));
                m8496(j3, obj, i13, arrayList4, i5, i4, arrayList5);
                zkVar.mo3320(obj);
                return;
            }
            int i14 = 1;
            for (int i15 = i5 + 1; i15 < i4; i15++) {
                if (((xl) arrayList4.get(i15 - 1)).mo9135(i8) != ((xl) arrayList4.get(i15)).mo9135(i8)) {
                    i14++;
                }
            }
            long j4 = (zkVar.f17356 / 4) + j + 2 + (i14 << 1);
            zkVar.m10405(i14);
            zkVar.m10405(i6);
            for (int i16 = i5; i16 < i4; i16++) {
                byte mo9135 = ((xl) arrayList4.get(i16)).mo9135(i8);
                if (i16 == i5 || mo9135 != ((xl) arrayList4.get(i16 - 1)).mo9135(i8)) {
                    zkVar.m10405(mo9135 & 255);
                }
            }
            ?? obj2 = new Object();
            int i17 = i5;
            while (i17 < i4) {
                byte mo91352 = ((xl) arrayList4.get(i17)).mo9135(i8);
                int i18 = i17 + 1;
                int i19 = i18;
                while (true) {
                    if (i19 >= i4) {
                        i19 = i4;
                        break;
                    } else if (mo91352 != ((xl) arrayList4.get(i19)).mo9135(i8)) {
                        break;
                    } else {
                        i19++;
                    }
                }
                if (i18 == i19 && i8 + 1 == ((xl) arrayList4.get(i17)).mo9134()) {
                    zkVar.m10405(((Number) arrayList5.get(i17)).intValue());
                    arrayList3 = arrayList5;
                    j2 = j4;
                    i7 = i19;
                } else {
                    zkVar.m10405(((int) ((obj2.f17356 / 4) + j4)) * (-1));
                    arrayList3 = arrayList5;
                    j2 = j4;
                    i7 = i19;
                    m8496(j2, obj2, i8 + 1, arrayList, i17, i7, arrayList3);
                    arrayList4 = arrayList;
                }
                j4 = j2;
                i17 = i7;
                arrayList5 = arrayList3;
            }
            zkVar.mo3320(obj2);
            return;
        }
        jk.m6316("Failed requirement.");
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static da1 m8497(da1 da1Var) {
        da1Var.m4794();
        da1Var.f4307 = true;
        return da1Var.f4306 <= 0 ? da1.f4304 : da1Var;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final LinkedHashMap m8498(ArrayList arrayList) {
        String str = zu1.f17489;
        zu1 m3837 = bu0.m3837("/");
        ut1[] ut1VarArr = {new ut1(m3837, new me3(m3837, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(kh1.m6547(1));
        kh1.m6546(linkedHashMap, ut1VarArr);
        for (me3 me3Var : lr.m6832(arrayList, new i6(17))) {
            if (((me3) linkedHashMap.put(me3Var.f9593, me3Var)) == null) {
                while (true) {
                    zu1 zu1Var = me3Var.f9593;
                    zu1 m10428 = zu1Var.m10428();
                    if (m10428 == null) {
                        break;
                    }
                    me3 me3Var2 = (me3) linkedHashMap.get(m10428);
                    if (me3Var2 != null) {
                        me3Var2.f9578.add(zu1Var);
                        break;
                    }
                    me3 me3Var3 = new me3(m10428, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMap.put(m10428, me3Var3);
                    me3Var3.f9578.add(zu1Var);
                    me3Var = me3Var3;
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String m8499(Object[] objArr, int i2, int i3, f0 f0Var) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == f0Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final zw m8500(kx kxVar) {
        if (kxVar.mo5993(p12.f11460) == null) {
            kxVar = kxVar.mo5989(bd3.m3750());
        }
        return new zw(kxVar);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m8501(int i2, StringBuilder sb) {
        sb.append(String.format(Locale.ROOT, "\\u%04x", Integer.valueOf(i2)));
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static List m8502(Object obj) {
        List singletonList = Collections.singletonList(obj);
        singletonList.getClass();
        return singletonList;
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static boolean m8503(long j, long j2) {
        return j >= 0 && j2 > j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [i.u, i.jh2] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static jh2 m8504(tx txVar, kx kxVar, wx wxVar, oq0 oq0Var, int i2) {
        if ((i2 & 1) != 0) {
            kxVar = vf0.f15229;
        }
        if ((i2 & 2) != 0) {
            wxVar = wx.f15926;
        }
        kx m6887 = lt2.m6887(txVar.mo5326(), kxVar, true);
        e20 e20Var = u70.f14475;
        if (m6887 != e20Var && m6887.mo5993(p12.f11452) == null) {
            m6887 = m6887.mo5989(e20Var);
        }
        ?? t71Var = wxVar == wx.f15927 ? new t71(m6887, oq0Var) : new u(m6887, true);
        t71Var.m9411(wxVar, t71Var, oq0Var);
        return t71Var;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static dx1 m8505(AppCompatTextView appCompatTextView) {
        return new dx1(i7.m6064(appCompatTextView));
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static boolean m8506(char c) {
        return c >= '0' && c <= '9';
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final int m8507(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (i2 >= i3) {
                return i3;
            }
            int i5 = i3 % i4;
            if (i5 < 0) {
                i5 += i4;
            }
            int i6 = i2 % i4;
            if (i6 < 0) {
                i6 += i4;
            }
            int i7 = (i5 - i6) % i4;
            if (i7 < 0) {
                i7 += i4;
            }
            return i3 - i7;
        }
        if (i4 >= 0) {
            jk.m6316("Step is zero.");
            return 0;
        }
        if (i2 <= i3) {
            return i3;
        }
        int i8 = -i4;
        int i9 = i2 % i8;
        if (i9 < 0) {
            i9 += i8;
        }
        int i10 = i3 % i8;
        if (i10 < 0) {
            i10 += i8;
        }
        int i11 = (i9 - i10) % i8;
        if (i11 < 0) {
            i11 += i8;
        }
        return i3 + i11;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static File m8508(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
            for (int i2 = 0; i2 < 100; i2++) {
                File file = new File(cacheDir, str + i2);
                if (file.createNewFile()) {
                    return file;
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static boolean m8509(int i2, String str) {
        int i3 = i2 + 1;
        if (i3 < str.length() && str.charAt(i3) == '?') {
            i3 = i2 + 2;
        }
        return i3 < str.length() && str.charAt(i3) == '+';
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static boolean m8510(int i2, int i3) {
        zj2.m10392();
        if (i2 <= 0 || i3 <= 0) {
            return false;
        }
        long j = i2 * i3;
        return j > 0 && j <= 16777216;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final int m8511(p72 p72Var, String str) {
        p72Var.getClass();
        int m8489 = m8489(p72Var, str);
        if (m8489 >= 0) {
            return m8489;
        }
        int columnCount = p72Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(p72Var.getColumnName(i2));
        }
        jk.m6321(93, str, "' does not exist. Available columns: [", lr.m6817(arrayList, null, null, null, null, 63), "Column '");
        return 0;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static Drawable m8512(Context context, int i2) {
        return ResourceManagerInternal.get().getDrawable(context, i2);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static ak1 m8513(String str) {
        str.getClass();
        t80 m7461 = ak1.f2767.m7461(0, str);
        if (m7461 == null) {
            throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
        }
        String str2 = (String) ((mh1) m7461.m9272()).get(1);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = ((String) ((mh1) m7461.m9272()).get(2)).toLowerCase(locale);
        lowerCase2.getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher = (Matcher) m7461.f13863;
        int i2 = b23.m3648(matcher.start(), matcher.end()).f11476;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= str.length()) {
                return new ak1(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
            }
            t80 m74612 = ak1.f2766.m7461(i3, str);
            if (m74612 == null) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(i3) + "\" for: \"" + str + '\"').toString());
            }
            Matcher matcher2 = (Matcher) m74612.f13863;
            nh1 nh1Var = (nh1) m74612.f13865;
            lh1 m7544 = nh1Var.m7544(1);
            String str3 = m7544 != null ? m7544.f8978 : null;
            if (str3 != null) {
                lh1 m75442 = nh1Var.m7544(2);
                String str4 = m75442 != null ? m75442.f8978 : null;
                if (str4 == null) {
                    lh1 m75443 = nh1Var.m7544(3);
                    m75443.getClass();
                    str4 = m75443.f8978;
                } else if (str4.length() > 0 && y21.O(str4.charAt(0), '\'', false) && cj2.m3986('\'', str4) && str4.length() > 2) {
                    str4 = f30.m5277(1, 1, str4);
                }
                arrayList.add(str3);
                arrayList.add(str4);
            }
            i2 = b23.m3648(matcher2.start(), matcher2.end()).f11476;
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static String m8514() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static String m8515(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final String m8516(int i2) {
        y21.m9977(16);
        String num = Integer.toString(i2, 16);
        num.getClass();
        return "0x".concat(num);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static String m8517() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static di0 m8518(String[] strArr) {
        di0 di0Var = new di0(strArr, FFmpegKitConfig.f1783);
        FFmpegKitConfig.m2636(di0Var);
        return di0Var;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static InvocationHandler m8519() {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, i7.m6066()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static void m8520(TextView textView, int i2) {
        lt2.m6864(i2);
        i7.m6061(textView, i2);
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static void m8521(TextView textView, int i2) {
        lt2.m6864(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static final void m8522(kx kxVar, Object obj) {
        if (obj == f12270) {
            return;
        }
        if (!(obj instanceof um2)) {
            Object mo6005 = kxVar.mo6005(null, f12291);
            mo6005.getClass();
            ((qm2) mo6005).f12404.set(obj);
            return;
        }
        um2 um2Var = (um2) obj;
        qm2[] qm2VarArr = um2Var.f14752;
        int length = qm2VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            qm2 qm2Var = qm2VarArr[length];
            qm2Var.getClass();
            qm2Var.f12404.set(um2Var.f14750[length]);
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x003c, code lost:
    
        if (r5.mo5993(r1) == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0025, code lost:
    
        if (r5.mo5993(r1) == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003e, code lost:
    
        r5 = r5.mo5989(r3);
     */
    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m8523(kx kxVar, oq0 oq0Var) {
        ah0 ah0Var;
        kx m6887;
        e20 e20Var;
        long mo3477;
        Thread currentThread = Thread.currentThread();
        jx jxVar = p12.f11452;
        nx nxVar = (nx) kxVar.mo5993(jxVar);
        vf0 vf0Var = vf0.f15229;
        if (nxVar == null) {
            ah0Var = rm2.m8840();
            m6887 = lt2.m6887(vf0Var, kxVar.mo5989(ah0Var), true);
            e20Var = u70.f14475;
            if (m6887 != e20Var) {
            }
        } else {
            ah0Var = (ah0) rm2.f12969.get();
            m6887 = lt2.m6887(vf0Var, kxVar, true);
            e20Var = u70.f14475;
            if (m6887 != e20Var) {
            }
        }
        yh yhVar = new yh(m6887, currentThread, ah0Var);
        yhVar.m9411(wx.f15926, yhVar, oq0Var);
        ah0 ah0Var2 = yhVar.f16755;
        if (ah0Var2 != null) {
            int i2 = ah0.f2720;
            ah0Var2.m3476(false);
        }
        while (true) {
            if (ah0Var2 != null) {
                try {
                    mo3477 = ah0Var2.mo3477();
                } finally {
                    if (ah0Var2 != null) {
                        int i3 = ah0.f2720;
                        ah0Var2.m3479(false);
                    }
                }
            } else {
                mo3477 = Long.MAX_VALUE;
            }
            if (!(yhVar.m6000() instanceof t11)) {
                break;
            }
            LockSupport.parkNanos(yhVar, mo3477);
            if (Thread.interrupted()) {
                yhVar.m5990(new InterruptedException());
            }
        }
        Object m3653 = b23.m3653(yhVar.m6000());
        at atVar = m3653 instanceof at ? (at) m3653 : null;
        if (atVar == null) {
            return m3653;
        }
        throw atVar.f2842;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, i.z32] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, i.w32] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, i.y32] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, i.y32] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object, i.y32] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, i.z32] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, i.z32] */
    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static final me3 m8524(final b22 b22Var) {
        String concat;
        long j;
        final long j2;
        int m3604 = b22Var.m3604();
        if (m3604 != 33639248) {
            throw new IOException(ab2.AnonymousClass0.m("bad zip: expected ", m8516(33639248), " but was ", m8516(m3604)));
        }
        b22Var.skip(4L);
        short m3601 = b22Var.m3601();
        int i2 = m3601 & 65535;
        if ((m3601 & 1) == 0) {
            int m36012 = b22Var.m3601() & 65535;
            int m36013 = b22Var.m3601() & 65535;
            int m36014 = b22Var.m3601() & 65535;
            long m36042 = b22Var.m3604() & 4294967295L;
            final ?? obj = new Object();
            obj.f16547 = b22Var.m3604() & 4294967295L;
            final ?? obj2 = new Object();
            obj2.f16547 = b22Var.m3604() & 4294967295L;
            int m36015 = b22Var.m3601() & 65535;
            int m36016 = b22Var.m3601() & 65535;
            int m36017 = b22Var.m3601() & 65535;
            b22Var.skip(8L);
            final ?? obj3 = new Object();
            obj3.f16547 = b22Var.m3604() & 4294967295L;
            String m3608 = b22Var.m3608(m36015);
            if (cj2.m3991(m3608, (char) 0)) {
                concat = "bad zip: filename contains 0x00";
            } else {
                if (obj2.f16547 == 4294967295L) {
                    j2 = 8;
                    j = 8;
                } else {
                    j = 8;
                    j2 = 0;
                }
                if (obj.f16547 == 4294967295L) {
                    j2 += j;
                }
                if (obj3.f16547 == 4294967295L) {
                    j2 += j;
                }
                final ?? obj4 = new Object();
                final ?? obj5 = new Object();
                final ?? obj6 = new Object();
                final ?? obj7 = new Object();
                m8528(b22Var, m36016, new oq0() { // from class: i.pe3
                    @Override // i.oq0
                    public final Object invoke(Object obj8, Object obj9) {
                        String str;
                        int intValue = ((Integer) obj8).intValue();
                        long longValue = ((Long) obj9).longValue();
                        b22 b22Var2 = b22Var;
                        if (intValue != 1) {
                            if (intValue == 10) {
                                if (longValue < 4) {
                                    str = "bad zip: NTFS extra too short";
                                    vk0.m9708(str);
                                    return null;
                                }
                                b22Var2.skip(4L);
                                qe3.m8528(b22Var2, (int) (longValue - 4), new oe3(obj4, b22Var2, obj5, obj6));
                            }
                            return zw2.f17509;
                        }
                        w32 w32Var = w32.this;
                        if (w32Var.f15545) {
                            str = "bad zip: zip64 extra repeated";
                        } else {
                            w32Var.f15545 = true;
                            if (longValue >= j2) {
                                y32 y32Var = obj2;
                                long j3 = y32Var.f16547;
                                if (j3 == 4294967295L) {
                                    j3 = b22Var2.m3605();
                                }
                                y32Var.f16547 = j3;
                                y32 y32Var2 = obj;
                                y32Var2.f16547 = y32Var2.f16547 == 4294967295L ? b22Var2.m3605() : 0L;
                                y32 y32Var3 = obj3;
                                y32Var3.f16547 = y32Var3.f16547 == 4294967295L ? b22Var2.m3605() : 0L;
                                return zw2.f17509;
                            }
                            str = "bad zip: zip64 extra too short";
                        }
                        vk0.m9708(str);
                        return null;
                    }
                });
                if (j2 <= 0 || obj7.f15545) {
                    String m36082 = b22Var.m3608(m36017);
                    String str = zu1.f17489;
                    return new me3(bu0.m3837("/").m10427(m3608), jj2.m6306(m3608, "/", false), m36082, m36042, obj.f16547, obj2.f16547, m36012, obj3.f16547, m36014, m36013, (Long) obj4.f17119, (Long) obj5.f17119, (Long) obj6.f17119, 57344);
                }
                concat = "bad zip: zip64 extra required but absent";
            }
        } else {
            concat = "unsupported zip: general purpose bit flag=".concat(m8516(i2));
        }
        vk0.m9708(concat);
        return null;
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static List m8525(Resources resources, int i2) {
        if (i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (obtainTypedArray.getType(0) == 1) {
                for (int i3 = 0; i3 < obtainTypedArray.length(); i3++) {
                    int resourceId = obtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static long m8526(long j, String str) {
        if (str == null) {
            return j;
        }
        try {
            return Long.parseLong(str.trim());
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static final void m8527(int i2, int i3, Object[] objArr) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static final void m8528(b22 b22Var, int i2, oq0 oq0Var) {
        String str;
        zk zkVar = b22Var.f2955;
        long j = i2;
        while (j != 0) {
            if (j >= 4) {
                int m3601 = b22Var.m3601() & 65535;
                long m36012 = b22Var.m3601() & 65535;
                long j2 = j - 4;
                if (j2 >= m36012) {
                    b22Var.mo3612(m36012);
                    long j3 = zkVar.f17356;
                    oq0Var.invoke(Integer.valueOf(m3601), Long.valueOf(m36012));
                    long j4 = (zkVar.f17356 + m36012) - j3;
                    if (j4 >= 0) {
                        if (j4 > 0) {
                            zkVar.skip(j4);
                        }
                        j = j2 - m36012;
                    } else {
                        str = f30.m5276(m3601, "unsupported zip: too many bytes processed for ");
                    }
                } else {
                    str = "bad zip: truncated value in extra field";
                }
            } else {
                str = "bad zip: truncated header in extra field";
            }
            vk0.m9708(str);
            return;
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, i.z32] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, i.z32] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, i.z32] */
    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static final me3 m8529(b22 b22Var, me3 me3Var) {
        int m3604 = b22Var.m3604();
        if (m3604 != 67324752) {
            throw new IOException(ab2.AnonymousClass0.m("bad zip: expected ", m8516(67324752), " but was ", m8516(m3604)));
        }
        b22Var.skip(2L);
        short m3601 = b22Var.m3601();
        int i2 = m3601 & 65535;
        if ((m3601 & 1) != 0) {
            vk0.m9708("unsupported zip: general purpose bit flag=".concat(m8516(i2)));
            return null;
        }
        b22Var.skip(18L);
        int m36012 = b22Var.m3601() & 65535;
        b22Var.skip(b22Var.m3601() & 65535);
        if (me3Var == null) {
            b22Var.skip(m36012);
            return null;
        }
        ?? obj = new Object();
        ?? obj2 = new Object();
        ?? obj3 = new Object();
        m8528(b22Var, m36012, new oe3(b22Var, (z32) obj, (z32) obj2, (z32) obj3));
        return new me3(me3Var.f9593, me3Var.f9592, me3Var.f9594, me3Var.f9587, me3Var.f9585, me3Var.f9586, me3Var.f9590, me3Var.f9591, me3Var.f9588, me3Var.f9589, me3Var.f9581, me3Var.f9582, me3Var.f9579, (Integer) obj.f17119, (Integer) obj2.f17119, (Integer) obj3.f17119);
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static String m8530(String str) {
        zj2.m10392();
        return (str == null || str.isEmpty()) ? "" : str.replace("\r\n", "\n").replace('\r', '\n');
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static double m8531(String str, double d) {
        if (str == null) {
            return d;
        }
        try {
            return Double.parseDouble(str.trim());
        } catch (NumberFormatException unused) {
            return d;
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static int m8532(int i2, String str) {
        if (str == null) {
            return i2;
        }
        try {
            return Integer.parseInt(str.trim());
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static tn0 m8533(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                xmlResourceParser.require(2, null, "font-family");
                if (xmlResourceParser.getName().equals("font-family")) {
                    TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), o02.f10499);
                    String string = obtainAttributes.getString(0);
                    String string2 = obtainAttributes.getString(5);
                    String string3 = obtainAttributes.getString(6);
                    String string4 = obtainAttributes.getString(2);
                    int resourceId = obtainAttributes.getResourceId(1, 0);
                    int integer = obtainAttributes.getInteger(3, 1);
                    int integer2 = obtainAttributes.getInteger(4, 500);
                    String string5 = obtainAttributes.getString(7);
                    obtainAttributes.recycle();
                    if (string != null && string2 != null && string3 != null) {
                        while (xmlResourceParser.next() != 3) {
                            m8540(xmlResourceParser);
                        }
                        List m8525 = m8525(resources, resourceId);
                        return new wn0(new mn0(string, string2, string3, m8525), string4 != null ? new mn0(string, string2, string4, m8525) : null, integer, integer2, string5);
                    }
                    ArrayList arrayList = new ArrayList();
                    while (xmlResourceParser.next() != 3) {
                        if (xmlResourceParser.getEventType() == 2) {
                            if (xmlResourceParser.getName().equals("font")) {
                                TypedArray obtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), o02.f10501);
                                int i2 = obtainAttributes2.getInt(obtainAttributes2.hasValue(8) ? 8 : 1, 400);
                                boolean z = 1 == obtainAttributes2.getInt(obtainAttributes2.hasValue(6) ? 6 : 2, 0);
                                int i3 = obtainAttributes2.hasValue(9) ? 9 : 3;
                                String string6 = obtainAttributes2.getString(obtainAttributes2.hasValue(7) ? 7 : 4);
                                int i4 = obtainAttributes2.getInt(i3, 0);
                                int i5 = obtainAttributes2.hasValue(5) ? 5 : 0;
                                int resourceId2 = obtainAttributes2.getResourceId(i5, 0);
                                String string7 = obtainAttributes2.getString(i5);
                                obtainAttributes2.recycle();
                                while (xmlResourceParser.next() != 3) {
                                    m8540(xmlResourceParser);
                                }
                                arrayList.add(new vn0(i2, i4, resourceId2, string7, string6, z));
                            } else {
                                m8540(xmlResourceParser);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        return new un0((vn0[]) arrayList.toArray(new vn0[0]));
                    }
                } else {
                    m8540(xmlResourceParser);
                }
                return null;
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static MappedByteBuffer m8534(Context context, Uri uri) {
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (openFileDescriptor == null) {
                if (openFileDescriptor == null) {
                    return null;
                }
                openFileDescriptor.close();
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static int m8535(BrowserActivity browserActivity, l23 l23Var) {
        DisplayMetrics displayMetrics = browserActivity.getResources().getDisplayMetrics();
        int round = displayMetrics.widthPixels - Math.round(displayMetrics.density * 32.0f);
        int min = Math.min(Math.round(displayMetrics.density * 200.0f), round);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, Integer.MIN_VALUE);
        View[] viewArr = new View[2];
        for (int i2 = 0; i2 < l23Var.f8776.size(); i2++) {
            int itemViewType = l23Var.getItemViewType(i2);
            View view = l23Var.getView(i2, viewArr[itemViewType], null);
            viewArr[itemViewType] = view;
            view.measure(makeMeasureSpec, 0);
            min = Math.max(min, view.getMeasuredWidth());
        }
        return Math.min(min, round);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static final Object m8536(kx kxVar, oq0 oq0Var, cx cxVar) {
        kx context = cxVar.getContext();
        kx mo5989 = !((Boolean) kxVar.mo6005(Boolean.FALSE, new us(2))).booleanValue() ? context.mo5989(kxVar) : lt2.m6887(context, kxVar, false);
        bd3.m3763(mo5989);
        if (mo5989 == context) {
            ac2 ac2Var = new ac2(cxVar, mo5989);
            return gi.m5611(ac2Var, true, ac2Var, oq0Var);
        }
        p12 p12Var = p12.f11452;
        if (y21.m9980(mo5989.mo5993(p12Var), context.mo5993(p12Var))) {
            tw2 tw2Var = new tw2(mo5989, cxVar);
            kx kxVar2 = tw2Var.f14319;
            Object m8543 = m8543(kxVar2, null);
            try {
                return gi.m5611(tw2Var, true, tw2Var, oq0Var);
            } finally {
                m8522(kxVar2, m8543);
            }
        }
        ac2 ac2Var2 = new ac2(cxVar, mo5989);
        try {
            ji.m6285(y21.m9996(((mg) oq0Var).create(ac2Var2, ac2Var2)), zw2.f17509);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = q70.f12065;
            do {
                int i2 = atomicIntegerFieldUpdater.get(ac2Var2);
                if (i2 != 0) {
                    if (i2 != 2) {
                        jk.m6318("Already suspended");
                        return null;
                    }
                    Object m3653 = b23.m3653(ac2Var2.m6000());
                    if (m3653 instanceof at) {
                        throw ((at) m3653).f2842;
                    }
                    return m3653;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(ac2Var2, 0, 1));
            return ux.f14912;
        } catch (Throwable th) {
            th = th;
            if (th instanceof o70) {
                th = ((o70) th).f10596;
            }
            ac2Var2.resumeWith(qk0.m8561(th));
            throw th;
        }
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public static ActionMode.Callback m8537(ActionMode.Callback callback, TextView textView) {
        return callback;
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public static void m8538(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 1);
        }
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static final Object m8539(kx kxVar) {
        Object mo6005 = kxVar.mo6005(0, f12271);
        mo6005.getClass();
        return mo6005;
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public static void m8540(XmlPullParser xmlPullParser) {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static final e72 m8541(int i2, float f, hx hxVar) {
        String str;
        hxVar.getClass();
        if (f <= 0.0f) {
            str = "Star radii must both be greater than 0";
        } else {
            if (f < 1.0f) {
                float[] fArr = new float[i2 << 2];
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    float f2 = f43.f5390 / i2;
                    long m5302 = f43.m5302(1.0f, 2.0f * f2 * i4);
                    fArr[i3] = e10.m5023(m5302) + 0.0f;
                    fArr[i3 + 1] = e10.m5017(m5302) + 0.0f;
                    long m53022 = f43.m5302(f, f2 * ((i4 << 1) + 1));
                    int i5 = i3 + 3;
                    fArr[i3 + 2] = e10.m5023(m53022) + 0.0f;
                    i3 += 4;
                    fArr[i5] = e10.m5017(m53022) + 0.0f;
                }
                return y21.m9988(fArr, hxVar, null, 0.0f, 0.0f);
            }
            str = "innerRadius must be less than radius";
        }
        jk.m6316(str);
        return null;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static ActionMode.Callback m8542(ActionMode.Callback callback) {
        return callback instanceof lm2 ? ((lm2) callback).f9051 : callback;
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static final Object m8543(kx kxVar, Object obj) {
        if (obj == null) {
            obj = m8539(kxVar);
        }
        if (obj == 0) {
            return f12270;
        }
        if (obj instanceof Integer) {
            return kxVar.mo6005(new um2(((Number) obj).intValue(), kxVar), f12292);
        }
        qm2 qm2Var = (qm2) obj;
        ThreadLocal threadLocal = qm2Var.f12404;
        Object obj2 = threadLocal.get();
        threadLocal.set(qm2Var.f12403);
        return obj2;
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static void m8544(TextView textView, int i2) {
        lt2.m6864(i2);
        if (i2 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i2 - r0, 1.0f);
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static boolean m8545(BrowserActivity browserActivity, View view, final LightningView lightningView) {
        k13 m6389 = k13.m6389(browserActivity);
        String url = lightningView.getUrl();
        List m6419 = m6389.m6419(url, lightningView.isIncognito());
        String string = browserActivity.getString(com.turbr00t.idm.R.string.userscript_menu_run_on_page);
        final ArrayList m8495 = m8495(lightningView.getUserscriptMenuItems().values(), m6419, string);
        if (m8495.isEmpty()) {
            return false;
        }
        final ListPopupWindow listPopupWindow = new ListPopupWindow(browserActivity);
        l23 l23Var = new l23(browserActivity, m8495);
        listPopupWindow.setAdapter(l23Var);
        listPopupWindow.setAnchorView(view);
        listPopupWindow.setModal(true);
        listPopupWindow.setContentWidth(m8535(browserActivity, l23Var));
        listPopupWindow.setOnItemClickListener(new ve2(listPopupWindow, lightningView, m8495, 1));
        final j23 j23Var = new j23(new g23(listPopupWindow, lightningView, url, m6389, string, m8495, l23Var, browserActivity));
        final ht2 ht2Var = new ht2(j23Var, 4);
        listPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: i.h23
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                j23 j23Var2 = j23.this;
                j23Var2.f7536 = true;
                if (j23Var2.f7537) {
                    j23Var2.f7534.removeCallbacks(j23Var2);
                    j23Var2.f7537 = false;
                }
                lightningView.clearUserscriptMenuChangeListener(ht2Var);
            }
        });
        lightningView.setUserscriptMenuChangeListener(ht2Var);
        listPopupWindow.show();
        ListView listView = listPopupWindow.getListView();
        if (listView != null) {
            listView.setOnKeyListener(new View.OnKeyListener() { // from class: i.i23
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i2, KeyEvent keyEvent) {
                    int i3;
                    f23 f23Var;
                    if (keyEvent.getAction() != 0) {
                        return false;
                    }
                    char lowerCase = Character.toLowerCase((char) keyEvent.getUnicodeChar());
                    ArrayList arrayList = m8495;
                    if (lowerCase != 0) {
                        i3 = 0;
                        while (i3 < arrayList.size()) {
                            if (((k23) arrayList.get(i3)).f8141 == 0 && ((k23) arrayList.get(i3)).f8139 == lowerCase) {
                                break;
                            }
                            i3++;
                        }
                    }
                    i3 = -1;
                    if (i3 < 0) {
                        return false;
                    }
                    k23 k23Var = (k23) arrayList.get(i3);
                    int i4 = k23Var.f8141;
                    if (i4 == 2 || (i4 == 0 && (f23Var = k23Var.f8137) != null && f23Var.f5349)) {
                        listPopupWindow.dismiss();
                    }
                    k23Var.m6464(lightningView);
                    return true;
                }
            });
        }
        return true;
    }

    /* renamed from: ۦۘۢ */
    public abstract void mo3959(p7 p7Var);

    /* renamed from: ۦۘۥ */
    public abstract void mo3960(Throwable th);
}
