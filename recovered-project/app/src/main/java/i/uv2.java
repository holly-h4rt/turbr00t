package i;

import acr.browser.lightning.view.BookmarksWriter;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.SQLException;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.work.impl.WorkDatabase;
import com.google.firebase.messaging.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.FunctionWithAllInvokes;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class uv2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static Field f14888 = null;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static boolean f14889 = false;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final ne0 f14890;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final ne0 f14891;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final ne0 f14893;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static boolean f14894 = true;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final ne0 f14895;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ne0 f14904;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String[] f14903 = {"applet", "caption", "html", "marquee", "object", "select", "table", "td", "template", "th"};

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final String[] f14905 = {"annotation-xml", "mi", "mn", "mo", "ms", "mtext"};

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final String[] f14898 = {"desc", "foreignobject", BookmarksWriter.TITLE};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final String[] f14896 = {"ol", "ul"};

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final String[] f14897 = {"button"};

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final String[] f14901 = {"html", "table", "template"};

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final String[] f14902 = {"optgroup", "option"};

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final String[] f14899 = {"dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc"};

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final String[] f14900 = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final String[] f14892 = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "keygen", "li", "link", "listing", "main", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "search", "section", "select", Constants.ScionAnalytics.PARAM_SOURCE, "style", "summary", "table", "tbody", "td", "template", "textarea", "tfoot", "th", "thead", BookmarksWriter.TITLE, "tr", "track", "ul", "wbr", "xmp"};

    static {
        int i2 = 6;
        f14904 = new ne0("CLOSED", i2);
        f14893 = new ne0("NULL", i2);
        f14890 = new ne0("UNINITIALIZED", i2);
        f14891 = new ne0("NONE", i2);
        f14895 = new ne0("PENDING", i2);
    }

    public static final gc O(int i2) {
        if (i2 == 0) {
            return gc.f6090;
        }
        if (i2 == 1) {
            return gc.f6091;
        }
        jk.m6316(f30.m5269(i2, "Could not convert ", " to BackoffPolicy"));
        return null;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String m9550(long j) {
        StringBuilder sb;
        long j2;
        long j3;
        long j4;
        String str;
        if (j > -999500000) {
            if (j > -999500) {
                if (j <= 0) {
                    sb = new StringBuilder();
                    j4 = j - 500;
                } else if (j < 999500) {
                    sb = new StringBuilder();
                    j4 = j + 500;
                } else if (j < 999500000) {
                    sb = new StringBuilder();
                    j3 = j + 500000;
                } else {
                    sb = new StringBuilder();
                    j2 = j + 500000000;
                }
                sb.append(j4 / 1000);
                str = " µs";
                sb.append(str);
                return String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
            }
            sb = new StringBuilder();
            j3 = j - 500000;
            sb.append(j3 / 1000000);
            str = " ms";
            sb.append(str);
            return String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
        }
        sb = new StringBuilder();
        j2 = j - 500000000;
        sb.append(j2 / 1000000000);
        str = " s ";
        sb.append(str);
        return String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static kz m9551(byte[] bArr) {
        bArr.getClass();
        int length = bArr.length;
        if (length > 10240) {
            jk.m6318("Data cannot occupy more than 10240 bytes when serialized");
            return null;
        }
        if (length == 0) {
            return kz.f8713;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            byte[] bArr2 = new byte[2];
            byteArrayInputStream.read(bArr2);
            int i2 = 0;
            boolean z = bArr2[0] == -84 && bArr2[1] == -19;
            byteArrayInputStream.reset();
            if (z) {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int readInt = objectInputStream.readInt();
                    while (i2 < readInt) {
                        linkedHashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                        i2++;
                    }
                    objectInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        m9555(objectInputStream, th);
                        throw th2;
                    }
                }
            } else {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    short readShort = dataInputStream.readShort();
                    if (readShort != -21521) {
                        throw new IllegalStateException(f30.m5276(readShort, "Magic number doesn't match: ").toString());
                    }
                    short readShort2 = dataInputStream.readShort();
                    if (readShort2 != 1) {
                        throw new IllegalStateException(f30.m5276(readShort2, "Unsupported version number: ").toString());
                    }
                    int readInt2 = dataInputStream.readInt();
                    while (i2 < readInt2) {
                        linkedHashMap.put(dataInputStream.readUTF(), m9552(dataInputStream, dataInputStream.readByte()));
                        i2++;
                    }
                    dataInputStream.close();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        m9555(dataInputStream, th3);
                        throw th4;
                    }
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            qb1.m8390().m8393(w00.f15506, "Error in Data#fromByteArray: ", e);
        }
        return new kz(linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Long[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Integer[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Boolean[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.String[], java.io.Serializable] */
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final Serializable m9552(DataInputStream dataInputStream, byte b) {
        if (b == 0) {
            return null;
        }
        if (b == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b == 7) {
            return dataInputStream.readUTF();
        }
        int i2 = 0;
        if (b == 8) {
            int readInt = dataInputStream.readInt();
            ?? r0 = new Boolean[readInt];
            while (i2 < readInt) {
                r0[i2] = Boolean.valueOf(dataInputStream.readBoolean());
                i2++;
            }
            return r0;
        }
        if (b == 9) {
            int readInt2 = dataInputStream.readInt();
            ?? r02 = new Byte[readInt2];
            while (i2 < readInt2) {
                r02[i2] = Byte.valueOf(dataInputStream.readByte());
                i2++;
            }
            return r02;
        }
        if (b == 10) {
            int readInt3 = dataInputStream.readInt();
            ?? r03 = new Integer[readInt3];
            while (i2 < readInt3) {
                r03[i2] = Integer.valueOf(dataInputStream.readInt());
                i2++;
            }
            return r03;
        }
        if (b == 11) {
            int readInt4 = dataInputStream.readInt();
            ?? r04 = new Long[readInt4];
            while (i2 < readInt4) {
                r04[i2] = Long.valueOf(dataInputStream.readLong());
                i2++;
            }
            return r04;
        }
        if (b == 12) {
            int readInt5 = dataInputStream.readInt();
            ?? r05 = new Float[readInt5];
            while (i2 < readInt5) {
                r05[i2] = Float.valueOf(dataInputStream.readFloat());
                i2++;
            }
            return r05;
        }
        if (b == 13) {
            int readInt6 = dataInputStream.readInt();
            ?? r06 = new Double[readInt6];
            while (i2 < readInt6) {
                r06[i2] = Double.valueOf(dataInputStream.readDouble());
                i2++;
            }
            return r06;
        }
        if (b != 14) {
            jk.m6318(f30.m5276(b, "Unsupported type "));
            return null;
        }
        int readInt7 = dataInputStream.readInt();
        ?? r1 = new String[readInt7];
        while (i2 < readInt7) {
            String readUTF = dataInputStream.readUTF();
            if (y21.m9980(readUTF, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                readUTF = null;
            }
            r1[i2] = readUTF;
            i2++;
        }
        return r1;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final long m9553(long j) {
        long j2 = (j << 1) + 1;
        gd0.f6101.getClass();
        int i2 = hd0.f6588;
        return j2;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static String m9554(Context context, String str, xw0 xw0Var) {
        p7 m8078;
        Runnable runnable;
        if (Looper.myLooper() == Looper.getMainLooper() || "robolectric".equals(Build.FINGERPRINT)) {
            return null;
        }
        boolean z = true;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        final z13 z13Var = new z13(context, str, atomicReference, countDownLatch);
        try {
            try {
                try {
                    final int i2 = 0;
                    p7.m8078().m8117(new Runnable() { // from class: i.a23
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = i2;
                            z13 z13Var2 = z13Var;
                            if (i3 != 0) {
                                z13Var2.m10286();
                                return;
                            }
                            if (z13Var2.f17093 || z13Var2.f17094) {
                                return;
                            }
                            try {
                                WebView webView = new WebView(z13Var2.f17096);
                                z13Var2.f17090 = webView;
                                WebSettings settings = webView.getSettings();
                                settings.setJavaScriptEnabled(true);
                                settings.setBlockNetworkLoads(true);
                                settings.setAllowFileAccess(false);
                                settings.setAllowContentAccess(false);
                                webView.setWebViewClient(new u50(z13Var2, 2));
                                webView.loadDataWithBaseURL("about:blank", "<!doctype html><title></title>", "text/html", "utf-8", null);
                            } catch (Throwable unused) {
                                z13Var2.m10287(null);
                            }
                        }
                    });
                    long uptimeMillis = SystemClock.uptimeMillis() + 15000;
                    while (!countDownLatch.await(200L, TimeUnit.MILLISECONDS)) {
                        if (xw0Var.isCancelled() || SystemClock.uptimeMillis() >= uptimeMillis) {
                            xw0Var.isCancelled();
                            break;
                        }
                    }
                    z13Var.f17094 = true;
                    m8078 = p7.m8078();
                    final char c5 = c4 == true ? 1 : 0;
                    runnable = new Runnable() { // from class: i.a23
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = c5;
                            z13 z13Var2 = z13Var;
                            if (i3 != 0) {
                                z13Var2.m10286();
                                return;
                            }
                            if (z13Var2.f17093 || z13Var2.f17094) {
                                return;
                            }
                            try {
                                WebView webView = new WebView(z13Var2.f17096);
                                z13Var2.f17090 = webView;
                                WebSettings settings = webView.getSettings();
                                settings.setJavaScriptEnabled(true);
                                settings.setBlockNetworkLoads(true);
                                settings.setAllowFileAccess(false);
                                settings.setAllowContentAccess(false);
                                webView.setWebViewClient(new u50(z13Var2, 2));
                                webView.loadDataWithBaseURL("about:blank", "<!doctype html><title></title>", "text/html", "utf-8", null);
                            } catch (Throwable unused) {
                                z13Var2.m10287(null);
                            }
                        }
                    };
                } catch (Throwable unused) {
                }
            } finally {
                z13Var.f17094 = true;
                try {
                    p7 m80782 = p7.m8078();
                    final char c6 = c == true ? 1 : 0;
                    m80782.m8117(new Runnable() { // from class: i.a23
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = c6;
                            z13 z13Var2 = z13Var;
                            if (i3 != 0) {
                                z13Var2.m10286();
                                return;
                            }
                            if (z13Var2.f17093 || z13Var2.f17094) {
                                return;
                            }
                            try {
                                WebView webView = new WebView(z13Var2.f17096);
                                z13Var2.f17090 = webView;
                                WebSettings settings = webView.getSettings();
                                settings.setJavaScriptEnabled(true);
                                settings.setBlockNetworkLoads(true);
                                settings.setAllowFileAccess(false);
                                settings.setAllowContentAccess(false);
                                webView.setWebViewClient(new u50(z13Var2, 2));
                                webView.loadDataWithBaseURL("about:blank", "<!doctype html><title></title>", "text/html", "utf-8", null);
                            } catch (Throwable unused2) {
                                z13Var2.m10287(null);
                            }
                        }
                    });
                } catch (Throwable unused2) {
                }
            }
        } catch (InterruptedException unused3) {
            Thread.currentThread().interrupt();
            m8078 = p7.m8078();
            final char c7 = c3 == true ? 1 : 0;
            runnable = new Runnable() { // from class: i.a23
                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = c7;
                    z13 z13Var2 = z13Var;
                    if (i3 != 0) {
                        z13Var2.m10286();
                        return;
                    }
                    if (z13Var2.f17093 || z13Var2.f17094) {
                        return;
                    }
                    try {
                        WebView webView = new WebView(z13Var2.f17096);
                        z13Var2.f17090 = webView;
                        WebSettings settings = webView.getSettings();
                        settings.setJavaScriptEnabled(true);
                        settings.setBlockNetworkLoads(true);
                        settings.setAllowFileAccess(false);
                        settings.setAllowContentAccess(false);
                        webView.setWebViewClient(new u50(z13Var2, 2));
                        webView.loadDataWithBaseURL("about:blank", "<!doctype html><title></title>", "text/html", "utf-8", null);
                    } catch (Throwable unused22) {
                        z13Var2.m10287(null);
                    }
                }
            };
        } catch (Throwable unused4) {
            z13Var.f17094 = true;
            m8078 = p7.m8078();
            final char c8 = c2 == true ? 1 : 0;
            runnable = new Runnable() { // from class: i.a23
                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = c8;
                    z13 z13Var2 = z13Var;
                    if (i3 != 0) {
                        z13Var2.m10286();
                        return;
                    }
                    if (z13Var2.f17093 || z13Var2.f17094) {
                        return;
                    }
                    try {
                        WebView webView = new WebView(z13Var2.f17096);
                        z13Var2.f17090 = webView;
                        WebSettings settings = webView.getSettings();
                        settings.setJavaScriptEnabled(true);
                        settings.setBlockNetworkLoads(true);
                        settings.setAllowFileAccess(false);
                        settings.setAllowContentAccess(false);
                        webView.setWebViewClient(new u50(z13Var2, 2));
                        webView.loadDataWithBaseURL("about:blank", "<!doctype html><title></title>", "text/html", "utf-8", null);
                    } catch (Throwable unused22) {
                        z13Var2.m10287(null);
                    }
                }
            };
        }
        m8078.m8117(runnable);
        return (String) atomicReference.get();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final void m9555(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                m9561(th, th2);
            }
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static boolean m9556(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : listFiles) {
            z = m9556(file2) && z;
        }
        return z;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final Object m9557(qc2 qc2Var, long j, oq0 oq0Var) {
        while (true) {
            if (qc2Var.f12230 >= j && !qc2Var.mo4916()) {
                return qc2Var;
            }
            Object m4917 = qc2Var.m4917();
            ne0 ne0Var = f14904;
            if (m4917 == ne0Var) {
                return ne0Var;
            }
            qc2 qc2Var2 = (qc2) ((du) m4917);
            if (qc2Var2 == null) {
                qc2Var2 = (qc2) oq0Var.invoke(Long.valueOf(qc2Var.f12230 + 1), qc2Var);
                if (qc2Var.m4918(qc2Var2)) {
                    if (qc2Var.mo4916()) {
                        qc2Var.m4920();
                    }
                }
            }
            qc2Var = qc2Var2;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final void m9558(n72 n72Var, String str) {
        n72Var.getClass();
        p72 mo6558 = n72Var.mo6558(str);
        try {
            mo6558.mo6376();
            y21.m9972(mo6558, null);
        } finally {
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m9559(Appendable appendable, Object obj, mq0 mq0Var) {
        CharSequence obj2;
        appendable.getClass();
        if (mq0Var != null) {
            obj = mq0Var.invoke(obj);
        } else {
            if (!(obj == null ? true : obj instanceof CharSequence)) {
                if (obj instanceof Character) {
                    appendable.append(((Character) obj).charValue());
                    return;
                } else {
                    obj2 = obj.toString();
                    appendable.append(obj2);
                }
            }
        }
        obj2 = (CharSequence) obj;
        appendable.append(obj2);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static Set m9560(Object obj) {
        if ((obj instanceof t61) && !(obj instanceof u61)) {
            m9590(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            y21.m10011(e, uv2.class.getName());
            throw e;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m9561(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = t31.f13789;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = mv1.f9860;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final void m9562(zc3 zc3Var, String str) {
        de3 m7338;
        WorkDatabase workDatabase = zc3Var.f17253;
        workDatabase.getClass();
        nd3 mo2603 = workDatabase.mo2603();
        b30 mo2601 = workDatabase.mo2601();
        ArrayList m7315 = mr.m7315(str);
        m7315.addAll(ji.m6268(mo2601, str));
        ArrayList arrayList = new ArrayList();
        Iterator it = m7315.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (mo2603.m7536((String) next) != null ? !r6.m10139() : false) {
                arrayList.add(next);
            }
        }
        nd3 mo26032 = zc3Var.f17253.mo2603();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            mo26032.getClass();
            str2.getClass();
            ((Number) lt2.m6906(mo26032.f10214, false, true, new y20(str2, 13))).intValue();
        }
        my1 my1Var = zc3Var.f17245;
        my1Var.getClass();
        synchronized (my1Var.f9920) {
            qb1.m8390().getClass();
            my1Var.f9924.add(str);
            m7338 = my1Var.m7338(str);
        }
        my1.m7337(m7338, 1);
        Iterator it3 = zc3Var.f17244.iterator();
        while (it3.hasNext()) {
            ((tb2) it3.next()).mo6332(str);
        }
        zc3Var.f17251.getClass();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m9563(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 > i3) {
                jk.m6316(vs1.m9735(i2, i3, "fromIndex: ", " > toIndex: "));
            }
        } else {
            throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m9564(int i2, Object obj) {
        if (obj == null || m9573(i2, obj)) {
            return;
        }
        m9590(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final LinkedHashSet m9565(byte[] bArr) {
        ObjectInputStream objectInputStream;
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length != 0) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    int readInt = objectInputStream.readInt();
                    for (int i2 = 0; i2 < readInt; i2++) {
                        Uri parse = Uri.parse(objectInputStream.readUTF());
                        boolean readBoolean = objectInputStream.readBoolean();
                        parse.getClass();
                        linkedHashSet.add(new fw(parse, readBoolean));
                    }
                    objectInputStream.close();
                    byteArrayInputStream.close();
                } finally {
                }
            } finally {
            }
        }
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m9566(wm2 wm2Var, xz xzVar, Throwable th, cx cxVar) {
        am0 am0Var;
        int i2;
        try {
            if (cxVar instanceof am0) {
                am0 am0Var2 = (am0) cxVar;
                int i3 = am0Var2.f2785;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    am0Var2.f2785 = i3 - Integer.MIN_VALUE;
                    am0Var = am0Var2;
                    Object obj = am0Var.f2784;
                    i2 = am0Var.f2785;
                    if (i2 != 0) {
                        qk0.m8597(obj);
                        am0Var.f2783 = th;
                        am0Var.f2785 = 1;
                        Object invoke = xzVar.invoke(wm2Var, th, am0Var);
                        Object obj2 = ux.f14912;
                        if (invoke == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i2 != 1) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = am0Var.f2783;
                        qk0.m8597(obj);
                    }
                    return zw2.f17509;
                }
            }
            if (i2 != 0) {
            }
            return zw2.f17509;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                m9561(th2, th);
            }
            throw th2;
        }
        am0Var = new cx(cxVar);
        Object obj3 = am0Var.f2784;
        i2 = am0Var.f2785;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final long m9567(long j, long j2) {
        if (j != 4611686018427387903L && j != -4611686018427387903L) {
            return (j2 == 4611686018427387903L || j2 == -4611686018427387903L) ? j2 : b23.m3626(j + j2, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j2 || j2 >= 4611686018427387903L) && (j2 ^ j) < 0) {
            return 9223372036854759646L;
        }
        return j;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final void m9568(Logger logger, am2 am2Var, dm2 dm2Var, String str) {
        String str2 = dm2Var.f4534;
        String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        String str3 = am2Var.f2789;
        logger.getClass();
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static i31 m9569(int i2, ByteBuffer byteBuffer, int i3, byte[] bArr, byte[] bArr2) {
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 == 6 || i2 == 17) && byteBuffer.remaining() >= 4) {
            int position = byteBuffer.position();
            int i8 = byteBuffer.getShort() & 65535;
            int i9 = byteBuffer.getShort() & 65535;
            if (i2 == 6) {
                int i10 = position + 20;
                if (i10 <= byteBuffer.limit()) {
                    long j = byteBuffer.getInt(position + 4) & 4294967295L;
                    long j2 = byteBuffer.getInt(position + 8) & 4294967295L;
                    byte b = byteBuffer.get(position + 12);
                    int i11 = ((b & 255) >> 4) << 2;
                    int i12 = (byteBuffer.get(position + 13) & 255) | ((b & 1) << 8);
                    if (i11 >= 20 && (i4 = position + i11) <= byteBuffer.limit()) {
                        byteBuffer.position(i4);
                        byte[] bArr3 = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr3);
                        i31 i31Var = new i31(i3, i2, i8, i9, bArr, bArr2, bArr3, j, j2, i12);
                        i31Var.f6999 = byteBuffer.getShort(position + 14) & 65535;
                        int i13 = i10;
                        while (i13 < i4) {
                            int i14 = byteBuffer.get(i13) & 255;
                            if (i14 == 0) {
                                return i31Var;
                            }
                            if (i14 == 1) {
                                i13++;
                            } else {
                                int i15 = i13 + 1;
                                if (i15 < i4 && (i5 = byteBuffer.get(i15) & 255) >= 2 && (i6 = i13 + i5) <= i4) {
                                    if (i14 == 2 && i5 == 4 && (i7 = byteBuffer.getShort(i13 + 2) & 65535) > 0) {
                                        i31Var.f7000 = i7;
                                    }
                                    i13 = i6;
                                }
                            }
                        }
                        return i31Var;
                    }
                }
            } else {
                int i16 = position + 8;
                if (i16 <= byteBuffer.limit()) {
                    byteBuffer.position(i16);
                    byte[] bArr4 = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr4);
                    return new i31(i3, i2, i8, i9, bArr, bArr2, bArr4, 0L, 0L, 0);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0071 -> B:20:0x0072). Please report as a decompilation issue!!! */
    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static i31 m9570(int i2, byte[] bArr) {
        i31 i31Var;
        int i3;
        int i4;
        if (i2 >= 1 && i2 <= bArr.length) {
            try {
                ByteBuffer order = ByteBuffer.wrap(bArr, 0, i2).order(ByteOrder.BIG_ENDIAN);
                int i5 = (order.get(0) >> 4) & 15;
                if (i5 == 4) {
                    if (order.limit() >= 20 && (i3 = (order.get(0) & 15) << 2) >= 20 && i3 <= order.limit() && (i4 = order.getShort(2) & 65535) >= i3 && i4 <= order.limit()) {
                        order.limit(i4);
                        int i6 = order.get(9) & 255;
                        byte[] bArr2 = new byte[4];
                        byte[] bArr3 = new byte[4];
                        order.position(12);
                        order.get(bArr2);
                        order.get(bArr3);
                        order.position(i3);
                        i31Var = m9569(i6, order, 4, bArr2, bArr3);
                    }
                } else if (i5 == 6) {
                    i31Var = m9571(order);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            return i31Var;
        }
        i31Var = null;
        return i31Var;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static i31 m9571(ByteBuffer byteBuffer) {
        int i2;
        int i3;
        if (byteBuffer.limit() >= 40 && (i2 = byteBuffer.getShort(4) & 65535) != 0 && (i3 = i2 + 40) <= byteBuffer.limit()) {
            byteBuffer.limit(i3);
            int i4 = byteBuffer.get(6) & 255;
            byte[] bArr = new byte[16];
            byte[] bArr2 = new byte[16];
            byteBuffer.position(8);
            byteBuffer.get(bArr);
            byteBuffer.get(bArr2);
            byteBuffer.position(40);
            while (true) {
                if (i4 != 0 && i4 != 43 && i4 != 44 && i4 != 60) {
                    return m9569(i4, byteBuffer, 6, bArr, bArr2);
                }
                int position = byteBuffer.position();
                int i5 = position + 1;
                if (i5 >= byteBuffer.limit()) {
                    break;
                }
                int i6 = byteBuffer.get(position) & 255;
                int i7 = position + (i4 == 44 ? 8 : ((byteBuffer.get(i5) & 255) + 1) << 3);
                if (i7 > byteBuffer.limit()) {
                    break;
                }
                byteBuffer.position(i7);
                i4 = i6;
            }
        }
        return null;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final boolean m9572(String str) {
        str.getClass();
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static boolean m9573(int i2, Object obj) {
        int i3;
        if (!(obj instanceof nq0)) {
            return false;
        }
        if (obj instanceof tq0) {
            i3 = ((tq0) obj).getArity();
        } else if (obj instanceof lq0) {
            i3 = 0;
        } else if (obj instanceof mq0) {
            i3 = 1;
        } else if (obj instanceof oq0) {
            i3 = 2;
        } else if (obj instanceof pq0) {
            i3 = 3;
        } else if (obj instanceof qq0) {
            i3 = 4;
        } else {
            boolean z = obj instanceof FunctionWithAllInvokes;
            i3 = z ? 5 : obj instanceof rq0 ? 6 : z ? 7 : z ? 8 : z ? 9 : z ? 10 : z ? 11 : z ? 12 : z ? 13 : z ? 14 : z ? 15 : z ? 16 : z ? 17 : z ? 18 : z ? 19 : z ? 20 : z ? 21 : z ? 22 : -1;
        }
        return i3 == i2;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final xs1 m9574(int i2) {
        if (i2 == 0) {
            return xs1.f16376;
        }
        if (i2 == 1) {
            return xs1.f16377;
        }
        jk.m6316(f30.m5269(i2, "Could not convert ", " to OutOfQuotaPolicy"));
        return null;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final yc3 m9575(int i2) {
        if (i2 == 0) {
            return yc3.f16702;
        }
        if (i2 == 1) {
            return yc3.f16703;
        }
        if (i2 == 2) {
            return yc3.f16705;
        }
        if (i2 == 3) {
            return yc3.f16704;
        }
        if (i2 == 4) {
            return yc3.f16699;
        }
        if (i2 == 5) {
            return yc3.f16700;
        }
        jk.m6316(f30.m5269(i2, "Could not convert ", " to State"));
        return null;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static final int m9576(op1 op1Var) {
        op1Var.getClass();
        int ordinal = op1Var.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i2 = 1;
        if (ordinal != 1) {
            i2 = 2;
            if (ordinal != 2) {
                i2 = 3;
                if (ordinal != 3) {
                    i2 = 4;
                    if (ordinal != 4) {
                        if (Build.VERSION.SDK_INT >= 30 && op1Var == op1.f10836) {
                            return 5;
                        }
                        jw0.m6366(op1Var, "Could not convert ", " to int");
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static TypedArray m9577(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r3 != null) goto L15;
     */
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ct m9578(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i2) {
        ct ctVar;
        String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
        Parcelable parcelable = null;
        int i3 = 0;
        if (attributeValue != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i4 = typedValue.type;
            if (i4 >= 28 && i4 <= 31) {
                return new ct(parcelable, parcelable, typedValue.data, i3);
            }
            try {
                ctVar = ct.m4063(typedArray.getResources(), typedArray.getResourceId(i2, 0), theme);
            } catch (Exception unused) {
                ctVar = null;
            }
        }
        ctVar = new ct(parcelable, parcelable, i3, i3);
        return ctVar;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static int m9579(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i2, int i3) {
        return m9581(xmlPullParser, str) ? typedArray.getInt(i2, i3) : i3;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final f81 m9580(k81 k81Var) {
        e81 lifecycle = k81Var.getLifecycle();
        lifecycle.getClass();
        mz mzVar = lifecycle.f4920;
        while (true) {
            f81 f81Var = (f81) ((AtomicReference) mzVar.f9939).get();
            if (f81Var != null) {
                return f81Var;
            }
            ek2 m5588 = gi.m5588();
            e20 e20Var = u70.f14475;
            f81 f81Var2 = new f81(lifecycle, y21.m10019(m5588, vg1.f15251.f14236));
            AtomicReference atomicReference = (AtomicReference) mzVar.f9939;
            do {
                bx bxVar = null;
                if (atomicReference.compareAndSet(null, f81Var2)) {
                    e20 e20Var2 = u70.f14475;
                    qe3.m8504(f81Var2, vg1.f15251.f14236, null, new wz(f81Var2, bxVar, 1), 2);
                    return f81Var2;
                }
            } while (atomicReference.get() == null);
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static boolean m9581(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static final op1 m9582(int i2) {
        if (i2 == 0) {
            return op1.f10838;
        }
        if (i2 == 1) {
            return op1.f10839;
        }
        if (i2 == 2) {
            return op1.f10841;
        }
        if (i2 == 3) {
            return op1.f10840;
        }
        if (i2 == 4) {
            return op1.f10835;
        }
        if (Build.VERSION.SDK_INT >= 30 && i2 == 5) {
            return op1.f10836;
        }
        jk.m6316(f30.m5269(i2, "Could not convert ", " to NetworkType"));
        return null;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final void m9583(kx kxVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = ox.f10924.iterator();
        while (it.hasNext()) {
            try {
                ((x5) it.next()).m9877(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    m9561(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            m9561(th, new k30(kxVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final byte[] m9584(jp1 jp1Var) {
        int[] m6835;
        int[] m68352;
        jp1Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        NetworkRequest networkRequest = (NetworkRequest) jp1Var.f7948;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                if (i2 >= 31) {
                    m6835 = ip1.m6136(networkRequest);
                } else {
                    int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < 10; i3++) {
                        int i4 = iArr[i3];
                        if (i7.m6067(networkRequest, i4)) {
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    m6835 = lr.m6835(arrayList);
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    m68352 = ip1.m6139(networkRequest);
                } else {
                    int[] iArr2 = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
                    ArrayList arrayList2 = new ArrayList();
                    for (int i5 = 0; i5 < 30; i5++) {
                        int i6 = iArr2[i5];
                        if (i7.O(networkRequest, i6)) {
                            arrayList2.add(Integer.valueOf(i6));
                        }
                    }
                    m68352 = lr.m6835(arrayList2);
                }
                objectOutputStream.writeInt(m6835.length);
                for (int i7 : m6835) {
                    objectOutputStream.writeInt(i7);
                }
                objectOutputStream.writeInt(m68352.length);
                for (int i8 : m68352) {
                    objectOutputStream.writeInt(i8);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static fd1 m9585(String str) {
        JSONObject jSONObject = new JSONObject(str);
        JSONArray optJSONArray = jSONObject.optJSONArray("streams");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("chapters");
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; optJSONArray != null && i2 < optJSONArray.length(); i2++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
            if (optJSONObject != null) {
                arrayList.add(new ni2(optJSONObject));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; optJSONArray2 != null && i3 < optJSONArray2.length(); i3++) {
            if (optJSONArray2.optJSONObject(i3) != null) {
                arrayList2.add(new p12(29));
            }
        }
        return new fd1(jSONObject, arrayList, arrayList2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        if (r8 > 4611686018427387903L) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009c, code lost:
    
        if (r8 > 4611686018427387903L) goto L47;
     */
    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long m9586(long j, id0 id0Var) {
        long j2;
        TimeUnit timeUnit = id0Var.f7216;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-convert) <= j && j <= convert) {
            long convert2 = timeUnit2.convert(j, timeUnit);
            hq hqVar = gd0.f6101;
            long j3 = convert2 << 1;
            int i2 = hd0.f6588;
            return j3;
        }
        if (id0Var.compareTo(id0.MILLISECONDS) < 0) {
            return m9553(b23.m3626(TimeUnit.MILLISECONDS.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long signum = Long.signum(j);
        if (j < -9223372036854775807L) {
            j = -9223372036854775807L;
        }
        long abs = Math.abs(j);
        int ordinal = id0Var.ordinal();
        long j4 = 0;
        if (ordinal == 2) {
            j2 = 1;
        } else if (ordinal == 3) {
            j2 = 1000;
        } else if (ordinal == 4) {
            j2 = 60000;
        } else if (ordinal == 5) {
            j2 = 3600000;
        } else {
            if (ordinal != 6) {
                l50.m6675(id0Var, "Wrong unit for millisMultiplier: ");
                return 0L;
            }
            j2 = 86400000;
        }
        if (abs != 0) {
            j4 = 4611686018427387903L;
            if (abs == 1) {
                if (j2 <= 4611686018427387903L) {
                    abs = j2;
                }
            } else if (j2 != 1) {
                int numberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(abs)) - Long.numberOfLeadingZeros(j2);
                if (numberOfLeadingZeros < 63) {
                    abs *= j2;
                } else if (numberOfLeadingZeros <= 63) {
                    abs *= j2;
                }
            }
            return m9553(signum * abs);
        }
        abs = j4;
        return m9553(signum * abs);
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static final jp1 m9587(byte[] bArr) {
        bArr.getClass();
        if (bArr.length == 0) {
            return new jp1(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int readInt = objectInputStream.readInt();
                int[] iArr = new int[readInt];
                for (int i2 = 0; i2 < readInt; i2++) {
                    iArr[i2] = objectInputStream.readInt();
                }
                int readInt2 = objectInputStream.readInt();
                int[] iArr2 = new int[readInt2];
                for (int i3 = 0; i3 < readInt2; i3++) {
                    iArr2[i3] = objectInputStream.readInt();
                }
                jp1 m6055 = i7.m6055(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return m6055;
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m9555(byteArrayInputStream, th);
                throw th2;
            }
        }
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static final long m9588(int i2) {
        id0 id0Var = id0.SECONDS;
        if (id0Var.compareTo(id0Var) > 0) {
            return m9586(i2, id0Var);
        }
        long convert = TimeUnit.NANOSECONDS.convert(i2, TimeUnit.SECONDS);
        hq hqVar = gd0.f6101;
        long j = convert << 1;
        int i3 = hd0.f6588;
        return j;
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static Class m9589(Class cls) {
        return cls == Integer.TYPE ? Integer.class : cls == Float.TYPE ? Float.class : cls == Byte.TYPE ? Byte.class : cls == Double.TYPE ? Double.class : cls == Long.TYPE ? Long.class : cls == Character.TYPE ? Character.class : cls == Boolean.TYPE ? Boolean.class : cls == Short.TYPE ? Short.class : cls == Void.TYPE ? Void.class : cls;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static void m9590(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(f30.m5296(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        y21.m10011(classCastException, uv2.class.getName());
        throw classCastException;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static final int m9591(yc3 yc3Var) {
        yc3Var.getClass();
        int ordinal = yc3Var.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i2 = 1;
        if (ordinal != 1) {
            i2 = 2;
            if (ordinal != 2) {
                i2 = 3;
                if (ordinal != 3) {
                    i2 = 4;
                    if (ordinal != 4) {
                        i2 = 5;
                        if (ordinal != 5) {
                            jw0.m6365();
                            return 0;
                        }
                    }
                }
            }
        }
        return i2;
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static byte[] m9592(kz kzVar) {
        kzVar.getClass();
        HashMap hashMap = kzVar.f8714;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                dataOutputStream.writeInt(hashMap.size());
                for (Map.Entry entry : hashMap.entrySet()) {
                    m9593(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                byteArray.getClass();
                return byteArray;
            } finally {
            }
        } catch (IOException e) {
            qb1.m8390().m8393(w00.f15506, "Error in Data#toByteArray: ", e);
            return new byte[0];
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static final void m9593(DataOutputStream dataOutputStream, String str, Object obj) {
        String simpleName;
        int i2;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else {
            if (!(obj instanceof String)) {
                if (obj instanceof Object[]) {
                    Object[] objArr = (Object[]) obj;
                    Class<?> cls = objArr.getClass();
                    b42 b42Var = a42.f2510;
                    KClass orCreateKotlinClass = b42Var.getOrCreateKotlinClass(cls);
                    if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Boolean[].class))) {
                        i2 = 8;
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Byte[].class))) {
                        i2 = 9;
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Integer[].class))) {
                        i2 = 10;
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Long[].class))) {
                        i2 = 11;
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Float[].class))) {
                        i2 = 12;
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Double[].class))) {
                        i2 = 13;
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(String[].class))) {
                        i2 = 14;
                    } else {
                        simpleName = b42Var.getOrCreateKotlinClass(objArr.getClass()).getQualifiedName();
                    }
                    dataOutputStream.writeByte(i2);
                    dataOutputStream.writeInt(objArr.length);
                    for (Object obj2 : objArr) {
                        if (i2 == 8) {
                            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                            dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                        } else if (i2 == 9) {
                            Byte b = obj2 instanceof Byte ? (Byte) obj2 : null;
                            dataOutputStream.writeByte(b != null ? b.byteValue() : (byte) 0);
                        } else if (i2 == 10) {
                            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                            dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                        } else if (i2 == 11) {
                            Long l = obj2 instanceof Long ? (Long) obj2 : null;
                            dataOutputStream.writeLong(l != null ? l.longValue() : 0L);
                        } else if (i2 == 12) {
                            Float f = obj2 instanceof Float ? (Float) obj2 : null;
                            dataOutputStream.writeFloat(f != null ? f.floatValue() : 0.0f);
                        } else if (i2 == 13) {
                            Double d = obj2 instanceof Double ? (Double) obj2 : null;
                            dataOutputStream.writeDouble(d != null ? d.doubleValue() : 0.0d);
                        } else if (i2 == 14) {
                            String str2 = obj2 instanceof String ? (String) obj2 : null;
                            if (str2 == null) {
                                str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                            }
                            dataOutputStream.writeUTF(str2);
                        }
                    }
                } else {
                    simpleName = a42.f2510.getOrCreateKotlinClass(obj.getClass()).getSimpleName();
                }
                jk.m6316(f30.m5292("Unsupported value type ", simpleName));
                return;
            }
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        }
        dataOutputStream.writeUTF(str);
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static final void m9594(int i2, String str) {
        throw new SQLException(("Error code: " + i2).concat(", message: ".concat(str)));
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static final byte[] m9595(Set set) {
        set.getClass();
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    fw fwVar = (fw) it.next();
                    objectOutputStream.writeUTF(fwVar.f5785.toString());
                    objectOutputStream.writeBoolean(fwVar.f5784);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static final boolean m9596(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    /* renamed from: ۦۗۧ */
    public float mo5328(View view) {
        if (f14894) {
            try {
                return a93.m3383(view);
            } catch (NoSuchMethodError unused) {
                f14894 = false;
            }
        }
        return view.getAlpha();
    }

    /* renamed from: ۦۘۤ */
    public void mo5329(View view, float f) {
        if (f14894) {
            try {
                a93.m3382(view, f);
                return;
            } catch (NoSuchMethodError unused) {
                f14894 = false;
            }
        }
        view.setAlpha(f);
    }
}
