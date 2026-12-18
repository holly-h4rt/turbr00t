package i;

import acr.browser.lightning.view.Barcode;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.DocumentsContract;
import android.support.v4.media.session.PlaybackStateCompat;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import android.system.StructStatVfs;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import androidx.collection.LruCache;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import com.aspsine.multithreaddownload.util.PosixCalls;
import com.dropbox.core.util.IOUtil;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.google.firebase.messaging.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import me.zhanghai.android.materialprogressbar.R;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lx0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Uri f9190;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final File f9191;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Pattern f9189 = Pattern.compile("^/storage/(?:emulated/\\d+|[^/]+)/Android/(?:data|obb|sandbox)(?:/.*)?$", 2);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Pattern f9184 = Pattern.compile("^/storage/(?:emulated/\\d+|[^/]+)/Android$", 2);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final Pattern f9182 = Pattern.compile("^/storage/(?:emulated|[^/]+)(?=/|$)");

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final String[] f9183 = {"mime_type"};

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final String[] f9187 = {"mime_type", "flags"};

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final String[] f9188 = {"_size"};

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final String[] f9185 = {"_size", "mime_type"};

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final String[] f9186 = {"last_modified"};

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final String[] f9180 = {"_display_name"};

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final String[] f9181 = {"_display_name", "mime_type"};

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final String[] f9179 = {"document_id", "_display_name"};

    public lx0(File file) {
        this.f9191 = file;
    }

    public lx0(File file, String str) {
        this.f9191 = new File(file, str);
    }

    public lx0(String str) {
        File file;
        if (str.startsWith("content:")) {
            Uri parse = Uri.parse(str);
            this.f9190 = parse;
            file = new File(m6954(d43.f4112, parse, true));
        } else {
            if (str.startsWith("file:")) {
                String m6958 = m6958(Uri.parse(str));
                this.f9191 = new File(m6958 != null ? m6958 : str);
                return;
            }
            file = new File(str);
        }
        this.f9191 = file;
    }

    public lx0(String str, lx0 lx0Var) {
        this.f9191 = new File(lx0Var.f9191, str);
    }

    public lx0(String str, String str2) {
        this.f9191 = new File(str, str2);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static String m6926(FileInputStream fileInputStream, String str, AtomicBoolean atomicBoolean) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                StringBuilder sb = new StringBuilder(32);
                for (byte b : messageDigest.digest()) {
                    char[] cArr = d43.f4077;
                    sb.append(cArr[(b >> 4) & 15]);
                    sb.append(cArr[b & 15]);
                }
                return sb.toString();
            }
            if (atomicBoolean.get()) {
                return "N/A";
            }
            messageDigest.update(bArr, 0, read);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[Catch: Exception -> 0x0056, TRY_LEAVE, TryCatch #2 {Exception -> 0x0056, blocks: (B:10:0x0024, B:14:0x0051, B:31:0x004d, B:30:0x004a, B:18:0x0036, B:20:0x003c, B:25:0x0044), top: B:9:0x0024, inners: #0, #1 }] */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m6927(Uri uri) {
        String string;
        String documentId;
        int indexOf;
        if (m6968(uri) && (indexOf = (documentId = DocumentsContract.getDocumentId(uri)).indexOf(58)) > 0) {
            return documentId.substring(Math.max(indexOf, documentId.lastIndexOf(47)) + 1);
        }
        try {
            Cursor query = d43.f4112.getContentResolver().query(uri, f9180, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        string = query.getString(0);
                        if (query != null) {
                            query.close();
                        }
                        return string;
                    }
                } finally {
                }
            }
            string = null;
            if (query != null) {
            }
            return string;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static String m6928(String str, jx0 jx0Var) {
        int i2 = jx0Var.f8032 ? 10 : 2;
        if (!jx0Var.f8034) {
            i2 |= 1;
        }
        return Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), i2);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static boolean m6929(Uri uri) {
        try {
            return DocumentsContract.deleteDocument(d43.f4112.getContentResolver(), uri);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static String m6930(String str, String str2) {
        String m6972 = m6972(str);
        if (m6972.length() > 1) {
            m6972 = d43.m4519(m6972, "/");
        }
        String m4251 = d43.m4251(str2, "/");
        return !TextUtils.isEmpty(m4251) ? f30.m5296(m6972, "/", m4251) : m6972;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static String m6931(String str, String str2) {
        String m4251 = d43.m4251(str2.replace('\\', '/'), "/");
        if (TextUtils.isEmpty(m4251)) {
            return str;
        }
        if (str.startsWith("/")) {
            return d43.m4519(str, "/") + "/" + m4251;
        }
        int indexOf = str.indexOf(58);
        if (indexOf < 0) {
            return null;
        }
        int i2 = indexOf + 1;
        String m4519 = d43.m4519(str.substring(i2), "/");
        if (TextUtils.isEmpty(m4519)) {
            return str.substring(0, i2) + m4251;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, i2));
        sb.append(m4519);
        return vs1.m9757(sb, "/", m4251);
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [int, boolean] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static jx0 m6932(String str) {
        if (!TextUtils.isEmpty(str)) {
            int[] iArr = {0, 10};
            boolean[] zArr = {false, true};
            for (int i2 = 0; i2 < 2; i2++) {
                try {
                    String str2 = new String(Base64.decode(str, iArr[i2]), StandardCharsets.UTF_8);
                    if (!TextUtils.isEmpty(str2) && str2.indexOf(0) < 0) {
                        jx0 jx0Var = new jx0(str2, zArr[i2], (~str.indexOf(61)) >>> 31);
                        if (str.equals(m6928(str2, jx0Var))) {
                            return jx0Var;
                        }
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static Uri m6933(Uri uri, String str) {
        f80 f80Var = (f80) d43.f4104.get(str);
        Uri mo2273 = f80Var == null ? null : f80Var.mo2273();
        if (mo2273 == null || !"content".equals(mo2273.getScheme())) {
            return null;
        }
        if (uri != null) {
            try {
                if (!TextUtils.equals(uri.getAuthority(), mo2273.getAuthority())) {
                    return null;
                }
                if (!m6952(uri).equals(DocumentsContract.getTreeDocumentId(mo2273))) {
                    return null;
                }
            } catch (RuntimeException unused) {
                return null;
            }
        }
        return mo2273;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Uri m6934(Uri uri, String str, String str2) {
        Uri uri2;
        Context context = d43.f4112;
        try {
            Cursor m6985 = m6985(context, uri, f9179);
            try {
                if (m6985 == null) {
                    throw new IOException("Unable to list " + uri);
                }
                boolean z = false;
                while (true) {
                    if (m6985.moveToNext()) {
                        z = true;
                        if (str.equals(m6985.getString(1))) {
                            uri2 = DocumentsContract.buildDocumentUriUsingTree(uri, m6985.getString(0));
                            m6985.close();
                            break;
                        }
                    } else {
                        Bundle extras = m6985.getExtras();
                        if (extras.getBoolean("loading", false) || !TextUtils.isEmpty(extras.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR))) {
                            throw new IOException("Incomplete listing of " + uri);
                        }
                        m6989(context, uri, str2, z);
                        uri2 = null;
                        m6985.close();
                    }
                }
                return uri2;
            } finally {
            }
        } catch (RuntimeException e) {
            throw new IOException("Unable to list " + uri, e);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m6935(ArrayList arrayList, List list) {
        HashSet hashSet = new HashSet(arrayList);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashSet.add(str)) {
                arrayList.add(str);
            }
        }
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static File m6936(Context context, XmlResourceParser xmlResourceParser, String str) {
        File[] externalMediaDirs;
        File file;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = null;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return file2;
            }
            if (next == 2 && TextUtils.equals(str, xmlResourceParser.getAttributeValue(null, "name"))) {
                String name = xmlResourceParser.getName();
                if ("root-path".equals(name)) {
                    file = new File("/");
                } else if ("files-path".equals(name)) {
                    file = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    file = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    file = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    File[] externalFilesDirs = ContextCompat.getExternalFilesDirs(context, null);
                    if (externalFilesDirs != null && externalFilesDirs.length != 0) {
                        file = externalFilesDirs[0];
                    }
                    file = null;
                } else if ("external-cache-path".equals(name)) {
                    File[] externalCacheDirs = ContextCompat.getExternalCacheDirs(context);
                    if (externalCacheDirs != null && externalCacheDirs.length != 0) {
                        file = externalCacheDirs[0];
                    }
                    file = null;
                } else {
                    if ("external-media-path".equals(name) && (externalMediaDirs = context.getExternalMediaDirs()) != null && externalMediaDirs.length != 0) {
                        file = externalMediaDirs[0];
                    }
                    file = null;
                }
                if (file != null) {
                    String attributeValue = xmlResourceParser.getAttributeValue(null, "path");
                    if (attributeValue != null) {
                        file = new File(file, attributeValue);
                    }
                    file2 = file.getCanonicalFile();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: Exception -> 0x016f, TRY_ENTER, TryCatch #0 {Exception -> 0x016f, blocks: (B:3:0x0005, B:5:0x000b, B:7:0x0015, B:9:0x001d, B:11:0x0025, B:14:0x002d, B:17:0x0031, B:21:0x004a, B:24:0x0052, B:27:0x0066, B:30:0x0079, B:33:0x010b, B:35:0x0115, B:37:0x012f, B:38:0x0139, B:39:0x0083, B:41:0x0087, B:43:0x008f, B:45:0x0098, B:47:0x00a0, B:49:0x00a6, B:51:0x00ae, B:53:0x00b6, B:54:0x00d4, B:55:0x00dc, B:57:0x00e4, B:59:0x00ec), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[Catch: Exception -> 0x016f, TRY_LEAVE, TryCatch #0 {Exception -> 0x016f, blocks: (B:3:0x0005, B:5:0x000b, B:7:0x0015, B:9:0x001d, B:11:0x0025, B:14:0x002d, B:17:0x0031, B:21:0x004a, B:24:0x0052, B:27:0x0066, B:30:0x0079, B:33:0x010b, B:35:0x0115, B:37:0x012f, B:38:0x0139, B:39:0x0083, B:41:0x0087, B:43:0x008f, B:45:0x0098, B:47:0x00a0, B:49:0x00a6, B:51:0x00ae, B:53:0x00b6, B:54:0x00d4, B:55:0x00dc, B:57:0x00e4, B:59:0x00ec), top: B:2:0x0005 }] */
    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m6937(Context context, String str, File file) {
        fd1 m4641;
        List list;
        Uri uri = null;
        try {
            if (!d43.m4749(str)) {
                String absolutePath = file.getAbsolutePath();
                if (d43.m4729() && (d43.m4647(absolutePath, "/sdcard") || d43.m4647(absolutePath, "/mnt/sdcard") || d43.m4647(absolutePath, "/storage/self"))) {
                    try {
                        absolutePath = file.getCanonicalPath();
                    } catch (IOException unused) {
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    try {
                        m4641 = d43.m4641(context, false);
                    } catch (Throwable unused2) {
                    }
                    if (m4641 != null) {
                        list = (List) ((Map) m4641.f5531).get(str);
                        if (d43.m4746(list)) {
                            return new ir0(str, ir0.m6142(list)).m6149((StorageManager) context.getSystemService("storage"), absolutePath);
                        }
                        String[] split = d43.m4251(absolutePath, "/").split("/", -1);
                        vt1 m6946 = m6946(context, str, split);
                        if ((m6946 == null || d43.m4749((String) m6946.f15433)) && split.length >= 2 && !d43.m4749(split[0]) && !d43.m4749(split[1]) && split[0].equals("storage")) {
                            if (d43.m4729()) {
                                if (split[1].equals("primary") || split[1].equals("emulated")) {
                                    m6946 = new vt1("emulated", "/storage/emulated/0");
                                } else {
                                    m6946 = new vt1(split[1], "/" + split[0] + "/" + split[1]);
                                }
                            } else if (!split[1].equals("primary") && !split[1].equals("emulated")) {
                                m6946 = new vt1(split[1], "/" + split[0] + "/" + split[1]);
                            }
                        }
                        if (m6946 != null && !d43.m4749((String) m6946.f15433)) {
                            String m6950 = m6950(absolutePath, split, m6946);
                            String m69502 = m6950(str, d43.m4251(str, "/").split("/", -1), m6946);
                            if (((String) m6946.f15433).equals("emulated")) {
                                m6946 = new vt1("primary", (String) m6946.f15432);
                            }
                            uri = DocumentsContract.buildDocumentUriUsingTree(DocumentsContract.buildTreeDocumentUri("com.android.externalstorage.documents", ((String) m6946.f15433) + ":" + m69502), ((String) m6946.f15433) + ":" + m6950);
                        }
                    }
                }
                list = null;
                if (d43.m4746(list)) {
                }
            }
        } catch (Exception unused3) {
        }
        return uri;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static String m6938(Context context, String str) {
        String str2;
        Iterator it = d43.m4632(context, false, false).iterator();
        while (true) {
            if (!it.hasNext()) {
                str2 = null;
                break;
            }
            str2 = (String) it.next();
            if (!str.equals(str2)) {
                if (str.startsWith(str2 + "/")) {
                    break;
                }
            } else {
                break;
            }
        }
        if (str2 != null) {
            Iterator it2 = ((ArrayList) d43.m4546(context, false)).iterator();
            while (it2.hasNext()) {
                String str3 = (String) it2.next();
                if (!str.equals(str3)) {
                    if (!str.startsWith(str3 + "/")) {
                    }
                }
                return str3;
            }
            if (str.startsWith("/storage/") && d43.m4373(str) == 2) {
                return str;
            }
        }
        return null;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static String m6939(StorageManager storageManager, String str, String str2, String str3, int i2) {
        String str4;
        if (!TextUtils.isEmpty(str) && i2 <= 4) {
            if (str.contains("|")) {
                String[] split = str.split("\\|", -1);
                int length = split.length;
                for (int i3 = length - 1; i3 >= 0; i3--) {
                    jx0 m6932 = m6932(split[i3]);
                    if (m6932 != null) {
                        String str5 = m6932.f8033;
                        if (!TextUtils.isEmpty(str5) && !str5.equals(str)) {
                            if (!str5.startsWith("content://")) {
                                String m6939 = m6939(storageManager, str5, str2, str3, i2 + 1);
                                if (!TextUtils.isEmpty(m6939)) {
                                    split[i3] = m6928(m6939, m6932);
                                    str = m6961(split);
                                    break;
                                }
                            } else {
                                Uri parse = Uri.parse(str5);
                                try {
                                    try {
                                        str4 = DocumentsContract.getDocumentId(parse);
                                    } catch (Throwable unused) {
                                        str4 = DocumentsContract.getTreeDocumentId(parse);
                                    }
                                } catch (Throwable unused2) {
                                    str4 = null;
                                }
                                String m69392 = m6939(storageManager, str4, str2, str3, i2 + 1);
                                if (!TextUtils.isEmpty(m69392) && !TextUtils.isEmpty(parse.getAuthority())) {
                                    if (!TextUtils.isEmpty(str3)) {
                                        HashMap hashMap = d43.O;
                                        if (!DocumentsContract.isTreeUri(parse) || length != 2 || i3 != 1 || !"root".equals(split[0])) {
                                            split[i3] = m6928((DocumentsContract.isTreeUri(parse) ? DocumentsContract.buildDocumentUriUsingTree(parse, m69392) : DocumentsContract.buildDocumentUri(parse.getAuthority(), m69392)).toString(), m6932);
                                            str = m6961(split);
                                            break;
                                        }
                                        str = m6961(new String[]{"doc", split[i3], m6928(m69392, m6932)});
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (str2.equals(m6955(storageManager, str, i2))) {
                return m6931(str, str3);
            }
        }
        str = null;
        return str;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static void m6940(File file) {
        try {
            LruCache lruCache = d43.f4104;
            if (lruCache.size() > 0 || PosixCalls.f1806) {
                String m6995 = m6995(file);
                lruCache.remove(m6995);
                PosixCalls.m2665(m6995);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static Uri m6941(ir0 ir0Var, String str) {
        try {
            return ir0Var.m6145(str, false);
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static rd0 m6942(ir0 ir0Var, String str, boolean z) {
        StructStat stat;
        Object obj = null;
        if (Build.VERSION.SDK_INT >= 30 || !ir0Var.m6147()) {
            try {
                stat = Os.stat(str);
            } catch (ErrnoException unused) {
            }
            if (stat == null) {
                return new rd0(stat, OsConstants.S_ISDIR(stat.st_mode));
            }
            if (m6945(ir0Var, str)) {
                return null;
            }
            Uri m6148 = z ? ir0Var.m6148(str) : null;
            Uri m6145 = ir0Var.m6145(str, z);
            if (m6145 == null) {
                return null;
            }
            wq m6987 = m6987(m6145, f9183);
            if (m6987 != null) {
                return new rd0(obj, m6987.m9826());
            }
            if (m6148 != null && m6148.equals(m6145)) {
                d43.f4104.remove(str);
                return m6942(ir0Var, str, false);
            }
            String m6988 = m6988(str);
            if (m6988 == null) {
                ir0Var = null;
            } else if (!ir0Var.m6144(m6988)) {
                ir0Var = ir0.m6143(m6988);
            }
            Uri m61452 = ir0Var == null ? null : ir0Var.m6145(m6988, z);
            if (m61452 != null) {
                return m6976(m61452, m6979(str), str);
            }
            vk0.m9708("Unknown entry ".concat(str));
            return null;
        }
        stat = null;
        if (stat == null) {
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static void m6943(String str) {
        try {
            PosixCalls.m2665(str);
            LruCache lruCache = d43.f4104;
            lruCache.remove(str);
            for (String str2 : lruCache.snapshot().keySet()) {
                if (str2.startsWith(str + "/")) {
                    d43.f4104.remove(str2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static String m6944(StorageManager storageManager, String str) {
        Iterator it = m6949(storageManager).iterator();
        while (it.hasNext()) {
            kx0 kx0Var = (kx0) it.next();
            if ("primary".equals(str)) {
                boolean z = kx0Var.f8696;
                String str2 = kx0Var.f8694;
                if (z && !TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
            String str3 = kx0Var.f8695;
            String str4 = kx0Var.f8694;
            if (str3 != null && str3.equals(str) && !TextUtils.isEmpty(str4)) {
                return str4;
            }
        }
        if (TextUtils.isEmpty(str) || !((str.equals("primary") || str.equals("emulated")) && d43.m4729())) {
            return null;
        }
        return "/storage/emulated/0";
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a  */
    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m6945(ir0 ir0Var, String str) {
        StructStat structStat;
        if (ir0Var.m6147() && ((Build.VERSION.SDK_INT >= 30 || !d43.m4729()) && !m6969(str))) {
            try {
                Os.access(str, OsConstants.F_OK);
            } catch (ErrnoException e) {
                int i2 = e.errno;
                if (i2 == OsConstants.ENOENT || i2 == OsConstants.ENOTDIR) {
                    Matcher matcher = f9182.matcher(str);
                    StructStat structStat2 = null;
                    if (matcher.find()) {
                        try {
                            structStat = Os.stat(matcher.group());
                        } catch (ErrnoException unused) {
                            structStat = null;
                            if (structStat != null) {
                                try {
                                    structStat2 = Os.stat("/storage");
                                } catch (ErrnoException unused2) {
                                }
                            }
                            return structStat2 == null && structStat.st_dev != structStat2.st_dev;
                        }
                        if (structStat != null) {
                        }
                        if (structStat2 == null) {
                        }
                    }
                    structStat = null;
                    if (structStat != null) {
                    }
                    if (structStat2 == null) {
                    }
                }
            }
        }
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static vt1 m6946(Context context, String str, String[] strArr) {
        Iterator it = m6949((StorageManager) context.getSystemService("storage")).iterator();
        while (it.hasNext()) {
            kx0 kx0Var = (kx0) it.next();
            String str2 = kx0Var.f8694;
            String str3 = kx0Var.f8695;
            if (str2 != null) {
                if (str2.equals(str)) {
                    return new vt1(str3, str2);
                }
                if (strArr.length > 1) {
                    if (str2.equals("/" + strArr[0] + "/" + strArr[1])) {
                        return new vt1(str3, str2);
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0025 -> B:8:0x0026). Please report as a decompilation issue!!! */
    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static String m6947(File file) {
        f80 f80Var;
        String str;
        int indexOf;
        String m6995;
        ir0 m6143;
        try {
            m6995 = m6995(file);
            m6143 = ir0.m6143(m6995);
        } catch (Throwable unused) {
        }
        if (m6143 == null) {
            if (file.exists()) {
                f80Var = new n12(file);
            }
            f80Var = null;
        } else {
            Uri m6145 = m6143.m6145(m6995, true);
            if (m6145 != null) {
                f80Var = m6977(d43.f4112, m6145);
            }
            f80Var = null;
        }
        if (f80Var == null) {
            return null;
        }
        Uri mo2273 = f80Var.mo2273();
        try {
            try {
                str = DocumentsContract.getDocumentId(mo2273);
            } catch (Throwable unused2) {
                str = DocumentsContract.getTreeDocumentId(mo2273);
            }
        } catch (Throwable unused3) {
            str = null;
        }
        if (TextUtils.isEmpty(str) || (indexOf = str.indexOf(58)) == -1) {
            return null;
        }
        String substring = str.substring(0, indexOf);
        if (substring.contains("%")) {
            return null;
        }
        return substring;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:3:0x0001, B:7:0x0018, B:9:0x0020, B:13:0x0029, B:6:0x0014), top: B:2:0x0001 }] */
    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m6948(Object obj) {
        Class<?> cls;
        Method method;
        Object invoke;
        String str = null;
        try {
            cls = obj.getClass();
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                method = cls.getMethod("getDirectory", null);
            } catch (Exception unused2) {
            }
            invoke = method.invoke(obj, null);
            if (!(invoke instanceof File)) {
                return ((File) invoke).getAbsolutePath();
            }
            if (invoke != null) {
                str = invoke.toString();
            }
            return str;
        }
        method = cls.getMethod("getPath", null);
        invoke = method.invoke(obj, null);
        if (!(invoke instanceof File)) {
        }
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static ArrayList m6949(StorageManager storageManager) {
        File directory;
        if (storageManager == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (StorageVolume storageVolume : storageManager.getStorageVolumes()) {
                arrayList.add(new kx0(storageVolume.getUuid(), (Build.VERSION.SDK_INT < 30 || (directory = storageVolume.getDirectory()) == null) ? m6948(storageVolume) : directory.getPath(), storageVolume.isPrimary()));
            }
        } catch (Exception unused) {
            arrayList.clear();
        }
        if (arrayList.isEmpty()) {
            arrayList = new ArrayList();
            try {
                Class<?> cls = Class.forName("android.os.storage.StorageVolume");
                Method method = storageManager.getClass().getMethod("getVolumeList", null);
                Method method2 = cls.getMethod("getUuid", null);
                Method method3 = cls.getMethod("isPrimary", null);
                Object invoke = method.invoke(storageManager, null);
                if (invoke instanceof Object[]) {
                    for (Object obj : (Object[]) invoke) {
                        Object invoke2 = method2.invoke(obj, null);
                        arrayList.add(new kx0(invoke2 == null ? null : invoke2.toString(), m6948(obj), Boolean.TRUE.equals(method3.invoke(obj, null))));
                    }
                }
            } catch (Exception unused2) {
                arrayList.clear();
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static String m6950(String str, String[] strArr, vt1 vt1Var) {
        StringBuilder sb = new StringBuilder();
        Object obj = vt1Var.f15432;
        CharSequence charSequence = (CharSequence) obj;
        if (TextUtils.isEmpty(charSequence) || !str.equals(obj)) {
            if (!TextUtils.isEmpty(charSequence)) {
                StringBuilder sb2 = new StringBuilder();
                String str2 = (String) obj;
                sb2.append(str2);
                sb2.append("/");
                if (str.startsWith(sb2.toString())) {
                    sb.append(str.replaceFirst(str2 + "/", ""));
                }
            }
            int i2 = 0;
            boolean z = false;
            while (i2 < strArr.length) {
                String str3 = strArr[i2];
                if (z) {
                    if (sb.length() > 0) {
                        sb.append("/");
                    }
                    sb.append(str3);
                } else if (str3.equals(vt1Var.f15433)) {
                    if (str3.equals("emulated")) {
                        i2++;
                    }
                    z = true;
                }
                i2++;
            }
        }
        return sb.toString();
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static String m6951(Context context, Uri uri) {
        String m6954;
        String uri2;
        Locale locale;
        try {
            m6954 = m6954(context, uri, true);
            if (m6954 != null) {
                lx0 lx0Var = new lx0(m6954);
                if (lx0Var.f9191.canRead()) {
                    return m6954;
                }
                wq m7039 = lx0Var.m7039(f9183);
                if (m7039 != null && !TextUtils.isEmpty((String) m7039.f15862)) {
                    return m6954;
                }
            }
            uri2 = uri.toString();
            locale = Locale.ROOT;
        } catch (Throwable unused) {
        }
        if (!uri2.toLowerCase(locale).endsWith(".torrent") && (m6954 == null || !m6954.toLowerCase(locale).endsWith(".torrent"))) {
            return m6954;
        }
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        if (openInputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[Barcode.UPC_E];
                while (true) {
                    try {
                        int read = openInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    } finally {
                        d43.m4387(byteArrayOutputStream);
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                openInputStream.close();
                File file = new File(d43.m4643(context, z41.m10297(new TorrentInfo(byteArray))));
                if (m6981(file, byteArray)) {
                    return file.getAbsolutePath();
                }
            } finally {
            }
        } else if (openInputStream != null) {
            openInputStream.close();
        }
        return null;
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static String m6952(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() >= 2 && "tree".equals(pathSegments.get(0))) {
            return pathSegments.get(1);
        }
        vk0.m9707(uri, "Invalid URI: ");
        return null;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static String m6953(StorageManager storageManager, Uri uri, int i2) {
        String str;
        try {
            try {
                str = DocumentsContract.getDocumentId(uri);
            } catch (Throwable unused) {
                str = DocumentsContract.getTreeDocumentId(uri);
            }
        } catch (Throwable unused2) {
            str = null;
        }
        return m6955(storageManager, str, i2);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0048 -> B:2:0x004b). Please report as a decompilation issue!!! */
    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static String m6954(Context context, Uri uri, boolean z) {
        String m6958;
        if (uri != null) {
            try {
                m6958 = m6958(uri);
                if (TextUtils.isEmpty(m6958)) {
                    if (uri.getScheme() != null && uri.getScheme().equalsIgnoreCase("content")) {
                        if (m6964(context, uri.getAuthority())) {
                            m6958 = m6956(context, uri);
                        } else {
                            m6958 = m6953((StorageManager) context.getSystemService("storage"), uri, 0);
                            if (TextUtils.isEmpty(m6958)) {
                                if (z) {
                                    m6958 = m6957(context, uri);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return m6958;
        }
        m6958 = null;
        return m6958;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static String m6955(StorageManager storageManager, String str, int i2) {
        String str2;
        if (TextUtils.isEmpty(str) || i2 > 4) {
            return null;
        }
        if (str.startsWith("/")) {
            return m6978(str);
        }
        if (str.startsWith("raw:/")) {
            return m6978(str.substring(4));
        }
        if (str.contains("|")) {
            String[] split = str.split("\\|", -1);
            for (int length = split.length - 1; length >= 0; length--) {
                jx0 m6932 = m6932(split[length]);
                String str3 = m6932 == null ? null : m6932.f8033;
                if (!TextUtils.isEmpty(str3) && !str3.equals(str)) {
                    str2 = str3.startsWith("content://") ? m6953(storageManager, Uri.parse(str3), i2 + 1) : m6955(storageManager, str3, i2 + 1);
                    if (!TextUtils.isEmpty(str2)) {
                        break;
                    }
                }
            }
        }
        str2 = null;
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        int indexOf = str.indexOf(58);
        if (indexOf < 0) {
            return null;
        }
        String m6944 = m6944(storageManager, str.substring(0, indexOf));
        if (TextUtils.isEmpty(m6944)) {
            return null;
        }
        return m6930(m6944, str.substring(indexOf + 1));
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static String m6956(Context context, Uri uri) {
        ProviderInfo providerInfo;
        XmlResourceParser xmlResourceParser;
        int indexOf;
        String authority = uri.getAuthority();
        XmlResourceParser xmlResourceParser2 = null;
        if (!m6964(context, authority) || (providerInfo = context.getPackageManager().resolveContentProvider(authority, 128)) == null || !TextUtils.equals(providerInfo.packageName, context.getPackageName())) {
            providerInfo = null;
        }
        if (providerInfo == null) {
            return null;
        }
        try {
            xmlResourceParser = providerInfo.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
            if (xmlResourceParser != null) {
                try {
                    String encodedPath = uri.getEncodedPath();
                    if (!TextUtils.isEmpty(encodedPath) && (indexOf = encodedPath.indexOf(47, 1)) > 1) {
                        String decode = Uri.decode(encodedPath.substring(1, indexOf));
                        String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
                        File m6936 = m6936(context, xmlResourceParser, decode);
                        if (m6936 != null) {
                            File canonicalFile = new File(m6936, decode2).getCanonicalFile();
                            String m6972 = m6972(m6936.getPath());
                            String m69722 = m6972(canonicalFile.getPath());
                            if (d43.m4647(m69722, m6972)) {
                                xmlResourceParser.close();
                                return m69722;
                            }
                        }
                    }
                } catch (IOException | IllegalArgumentException | XmlPullParserException unused) {
                    if (xmlResourceParser == null) {
                        return null;
                    }
                    xmlResourceParser.close();
                    return null;
                } catch (Throwable th) {
                    th = th;
                    xmlResourceParser2 = xmlResourceParser;
                    if (xmlResourceParser2 != null) {
                        xmlResourceParser2.close();
                    }
                    throw th;
                }
            } else if (xmlResourceParser == null) {
                return null;
            }
        } catch (IOException | IllegalArgumentException | XmlPullParserException unused2) {
            xmlResourceParser = null;
        } catch (Throwable th2) {
            th = th2;
        }
        xmlResourceParser.close();
        return null;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static String m6957(Context context, Uri uri) {
        Throwable th;
        Cursor cursor = null;
        r1 = null;
        String str = null;
        try {
            Cursor query = context.getContentResolver().query(uri, null, null, null, null);
            if (query != null) {
                try {
                    if (query.getCount() > 0) {
                        query.moveToFirst();
                        int columnIndex = query.getColumnIndex("_data");
                        str = columnIndex != -1 ? query.getString(columnIndex) : null;
                        if (TextUtils.isEmpty(str)) {
                            str = query.getString(query.getColumnIndexOrThrow("_display_name"));
                            try {
                                if (!str.contains("/")) {
                                    int columnIndex2 = query.getColumnIndex("document_id");
                                    String string = columnIndex2 != -1 ? query.getString(columnIndex2) : d43.m4251(uri.getPath(), "/");
                                    int lastIndexOf = string.lastIndexOf(58);
                                    if (lastIndexOf != -1) {
                                        String substring = string.substring(0, lastIndexOf);
                                        String m4251 = d43.m4251(string.substring(lastIndexOf + 1), "/");
                                        int lastIndexOf2 = substring.lastIndexOf(47);
                                        if (lastIndexOf2 != -1) {
                                            substring = substring.substring(lastIndexOf2 + 1);
                                        }
                                        String m6944 = m6944((StorageManager) context.getSystemService("storage"), substring);
                                        if (!TextUtils.isEmpty(m6944)) {
                                            str = m6930(m6944, m4251);
                                        }
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    try {
                        query.close();
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                    if (cursor == null) {
                        throw th;
                    }
                    try {
                        cursor.close();
                        throw th;
                    } catch (Throwable unused3) {
                        throw th;
                    }
                }
            }
            return str;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static String m6958(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null && (!scheme.equalsIgnoreCase("file") || !TextUtils.isEmpty(uri.getAuthority()))) {
            return null;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path) || !path.startsWith("/")) {
            return null;
        }
        return m6978(path);
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public static boolean m6959(Exception exc) {
        int i2;
        int i3 = 0;
        for (Exception exc2 = exc; exc2 != null && i3 < 10; exc2 = exc2.getCause()) {
            String message = exc2.getMessage();
            if ((exc2 instanceof SecurityException) || (((exc2 instanceof ErrnoException) && ((i2 = ((ErrnoException) exc2).errno) == OsConstants.EACCES || i2 == OsConstants.EPERM)) || (message != null && (message.contains("failed: EACCES (") || message.contains("failed: EPERM ("))))) {
                return true;
            }
            i3++;
        }
        return false;
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public static boolean m6960(StructStat structStat, StructStat structStat2) {
        return structStat.st_dev == structStat2.st_dev && structStat.st_ino == structStat2.st_ino;
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public static String m6961(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (sb.length() > 0) {
                sb.append('|');
            }
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static boolean m6962(String str, boolean z) {
        int i2;
        if (!z) {
            return true;
        }
        if (!str.isEmpty() && !str.equals(".") && !str.equals("..") && str.getBytes(StandardCharsets.UTF_8).length <= 255) {
            for (0; i2 < str.length(); i2 + 1) {
                char charAt = str.charAt(i2);
                i2 = (charAt > 31 && charAt != 127 && "\"*/:<>?\\|".indexOf(charAt) < 0) ? i2 + 1 : 0;
            }
            return true;
        }
        return false;
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public static boolean m6963(Context context, Uri uri) {
        try {
            String documentId = DocumentsContract.getDocumentId(uri);
            int indexOf = documentId.indexOf(58);
            int lastIndexOf = documentId.lastIndexOf(47);
            if (indexOf <= 0 || lastIndexOf <= indexOf) {
                return false;
            }
            Cursor query = context.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, documentId.substring(0, lastIndexOf)), new String[]{"document_id"}, null, null, null);
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        query.close();
                        return false;
                    }
                    if (documentId.equalsIgnoreCase(query.getString(0))) {
                        query.close();
                        return true;
                    }
                } finally {
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public static boolean m6964(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals(str, context.getPackageName() + ".provider")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public static boolean m6965(Context context, String str) {
        try {
            if (d43.m4647(str, m6995(context.getDataDir()))) {
                return true;
            }
        } catch (Throwable unused) {
        }
        String m4642 = d43.m4642(context, true);
        if (!d43.m4749(m4642)) {
            StringBuilder m5294 = f30.m5294(m4642, "/Android/data/");
            m5294.append(context.getPackageName());
            if (d43.m4647(str, m5294.toString())) {
                return true;
            }
        }
        String m46422 = d43.m4642(context, false);
        if (!d43.m4749(m46422)) {
            StringBuilder m52942 = f30.m5294(m46422, "/Android/data/");
            m52942.append(context.getPackageName());
            if (d43.m4647(str, m52942.toString())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0052 -> B:6:0x0053). Please report as a decompilation issue!!! */
    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public static boolean m6966(lx0 lx0Var, lx0 lx0Var2) {
        boolean z;
        Context context;
        File file;
        File file2 = lx0Var2.f9191;
        try {
            context = d43.f4112;
            file = lx0Var.f9191;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (d43.m4271(context, file.getAbsolutePath())) {
            z = d43.m4271(d43.f4112, file2.getAbsolutePath());
        } else if (d43.m4326(d43.f4112, file.getAbsolutePath())) {
            z = d43.m4326(d43.f4112, file2.getAbsolutePath());
        } else {
            String m6947 = m6947(file);
            if (!TextUtils.isEmpty(m6947)) {
                String m69472 = m6947(file2);
                if (!TextUtils.isEmpty(m69472) && m6947.equals(m69472)) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public static boolean m6967(ir0 ir0Var, String str, String str2) {
        int i2 = 0;
        while (str.charAt(i2) == str2.charAt(i2)) {
            i2++;
        }
        int lastIndexOf = str2.lastIndexOf(47, i2);
        int indexOf = str2.indexOf(47, i2);
        if (indexOf < 0) {
            indexOf = str2.length();
        }
        String substring = str2.substring(0, lastIndexOf);
        boolean m6144 = ir0Var.m6144(substring);
        List list = ir0Var.f7401;
        if (!m6144) {
            ir0Var = ir0.m6143(substring);
        }
        Uri m6145 = ir0Var == null ? null : ir0Var.m6145(substring, false);
        if (m6145 == null || list.isEmpty() || !TextUtils.equals(m6145.getAuthority(), ((Uri) list.get(0)).getAuthority())) {
            vk0.m9708("Unknown folder ".concat(substring));
            return false;
        }
        int i3 = lastIndexOf + 1;
        String substring2 = str2.substring(i3, indexOf);
        String substring3 = str.substring(i3, indexOf);
        if (m6976(m6145, substring2, substring + "/" + substring2) != null) {
            if (m6976(m6145, substring3, substring + "/" + substring3) != null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static boolean m6968(Uri uri) {
        return uri != null && "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static boolean m6969(String str) {
        return Build.VERSION.SDK_INT >= 30 && f9189.matcher(str).matches();
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static boolean m6970(String str) {
        return Build.VERSION.SDK_INT >= 30 && f9184.matcher(str).matches();
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static boolean m6971(String str) {
        return (TextUtils.isEmpty(str) || str.equals(".") || str.equals("..") || str.indexOf(47) >= 0) ? false : true;
    }

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public static String m6972(String str) {
        return str.replace('\\', '/');
    }

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public static void m6973(ir0 ir0Var, String str) {
        if (str.equals(ir0Var.f7402)) {
            d43.m4632(d43.f4112, true, true);
        }
    }

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public static ParcelFileDescriptor m6974(Context context, String str, Uri uri) {
        if ("w".equals(str)) {
            try {
                return m6975(context, "wt", uri);
            } catch (FileNotFoundException | IllegalArgumentException | UnsupportedOperationException unused) {
                return m6975(context, "w", uri);
            }
        }
        if ("rwt".equals(str)) {
            try {
                return m6975(context, "rwt", uri);
            } catch (FileNotFoundException | IllegalArgumentException | UnsupportedOperationException unused2) {
                str = "rw";
            }
        }
        return m6975(context, str, uri);
    }

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public static ParcelFileDescriptor m6975(Context context, String str, Uri uri) {
        ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, str);
        if (openFileDescriptor != null) {
            return openFileDescriptor;
        }
        l50.m6674(uri, "Unable to open file descriptor for ");
        return null;
    }

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public static rd0 m6976(Uri uri, String str, String str2) {
        Context context = d43.f4112;
        try {
            Cursor m6985 = m6985(context, uri, f9181);
            try {
                if (m6985 == null) {
                    throw new IOException("Unable to list " + uri);
                }
                boolean z = false;
                while (true) {
                    Object obj = null;
                    if (!m6985.moveToNext()) {
                        Bundle extras = m6985.getExtras();
                        if (!extras.getBoolean("loading", false) && TextUtils.isEmpty(extras.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR))) {
                            m6989(context, uri, str2, z);
                            m6985.close();
                            return null;
                        }
                        throw new IOException("Incomplete listing of " + uri);
                    }
                    if (str.equals(m6985.getString(0))) {
                        rd0 rd0Var = new rd0(obj, "vnd.android.document/directory".equals(m6985.getString(1)));
                        m6985.close();
                        return rd0Var;
                    }
                    z = true;
                }
            } finally {
            }
        } catch (RuntimeException e) {
            throw new IOException("Unable to list " + uri, e);
        }
    }

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public static f80 m6977(Context context, Uri uri) {
        try {
            Constructor<?> declaredConstructor = Class.forName("androidx.documentfile.provider.TreeDocumentFile").getDeclaredConstructor(f80.class, Context.class, Uri.class);
            declaredConstructor.setAccessible(true);
            return (f80) declaredConstructor.newInstance(null, context, uri);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public static String m6978(String str) {
        String m6972 = m6972(str);
        return m6972.length() > 1 ? d43.m4519(m6972, "/") : m6972;
    }

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public static String m6979(String str) {
        return str.substring(str.lastIndexOf(47) + 1);
    }

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public static Uri m6980(Uri uri, String str, String str2) {
        ContentResolver contentResolver = d43.f4112.getContentResolver();
        try {
            try {
                Uri renameDocument = DocumentsContract.renameDocument(contentResolver, uri, str2);
                if (renameDocument != null) {
                    if (str2.equals(m6927(renameDocument))) {
                        return renameDocument;
                    }
                    DocumentsContract.renameDocument(contentResolver, renameDocument, str);
                }
            } finally {
                d43.m4387(null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    public static boolean m6981(File file, byte[] bArr) {
        File file2;
        File parentFile;
        try {
            parentFile = file.getParentFile();
        } catch (Throwable unused) {
            file2 = null;
        }
        if (parentFile != null && (parentFile.isDirectory() || parentFile.mkdirs())) {
            file2 = File.createTempFile(file.getName(), ".tmp", parentFile);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    if (file2.renameTo(file)) {
                        return true;
                    }
                } finally {
                }
            } catch (Throwable unused2) {
            }
            if (file2 != null) {
                file2.delete();
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        if (r4.f12874 == r11) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d5, code lost:
    
        if (r0.f12874 == r11) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cd A[Catch: IOException -> 0x00db, TRY_ENTER, TryCatch #3 {IOException -> 0x00db, blocks: (B:25:0x0049, B:27:0x00d7, B:59:0x00cd, B:61:0x00d3, B:75:0x0043), top: B:74:0x0043 }] */
    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m6982(ir0 ir0Var, String str, boolean z) {
        boolean z2;
        rd0 m6976;
        Uri uri;
        String mimeTypeFromExtension;
        Uri uri2;
        rd0 m6942;
        String m6988 = m6988(str);
        Uri uri3 = null;
        if (m6988 != null) {
            try {
                m6942 = m6942(ir0Var, str, false);
            } catch (IOException unused) {
                z2 = false;
            }
            if (m6942 == null) {
                z2 = true;
                String m6979 = m6979(str);
                ir0 m6143 = ir0Var.m6144(m6988) ? ir0Var : ir0.m6143(m6988);
                Uri m6982 = (m6143 == null || !m6962(m6979, ir0Var.m6147())) ? null : m6982(m6143, m6988, true);
                if (m6982 != null) {
                    if (z2) {
                        m6976 = null;
                    } else {
                        try {
                            m6976 = m6976(m6982, m6979, str);
                        } catch (IOException unused2) {
                        }
                    }
                    if (m6976 == null) {
                        String m69792 = m6979(str);
                        try {
                            ContentResolver contentResolver = d43.f4112.getContentResolver();
                            if (z) {
                                mimeTypeFromExtension = "vnd.android.document/directory";
                            } else {
                                int lastIndexOf = m69792.lastIndexOf(46);
                                mimeTypeFromExtension = (lastIndexOf < 0 || lastIndexOf >= m69792.length() - 1) ? null : MimeTypeMap.getSingleton().getMimeTypeFromExtension(m69792.substring(lastIndexOf + 1).toLowerCase(Locale.ROOT));
                                if (mimeTypeFromExtension == null) {
                                    mimeTypeFromExtension = "application/octet-stream";
                                }
                            }
                            uri = DocumentsContract.createDocument(contentResolver, m6982, mimeTypeFromExtension, m69792);
                        } catch (Exception unused3) {
                        }
                        if (uri != null) {
                            String m6927 = m6927(uri);
                            if (!m69792.equals(m6927)) {
                                if (m6968(uri)) {
                                    if (m6927 != null) {
                                        if (m6927.equalsIgnoreCase(m69792)) {
                                            String m6996 = m6996(m69792);
                                            uri2 = m6980(uri, m6927, m6996);
                                            if (uri2 != null) {
                                                uri = m6980(uri2, m6996, m69792);
                                            }
                                        } else {
                                            try {
                                                if (m6942(ir0Var, str, false) == null) {
                                                    Uri m6980 = m6980(uri, m6927, m69792);
                                                    uri2 = uri;
                                                    uri = m6980;
                                                }
                                            } catch (IOException unused4) {
                                            }
                                        }
                                        if (uri == null) {
                                            m6929(uri2);
                                        }
                                    }
                                    uri2 = uri;
                                    uri = null;
                                    if (uri == null) {
                                    }
                                }
                            }
                            if (uri == null) {
                                return uri;
                            }
                            rd0 m69422 = m6942(ir0Var, str, false);
                            if (m69422 != null) {
                            }
                        }
                        uri = null;
                        if (uri == null) {
                        }
                    }
                    uri3 = m6941(ir0Var, str);
                }
            } else if (m6942.f12874 == z) {
                return m6941(ir0Var, str);
            }
        }
        return uri3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (m6960(android.system.Os.fstat(r7.getFileDescriptor()), android.system.Os.fstat(r4.getFileDescriptor())) != false) goto L15;
     */
    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m6983(ContentResolver contentResolver, Uri uri, String str, ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String documentId = DocumentsContract.getDocumentId(uri);
            Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, documentId.substring(0, Math.max(documentId.indexOf(58), documentId.lastIndexOf(47)) + 1).concat(str));
            ParcelFileDescriptor openFileDescriptor = contentResolver.openFileDescriptor(buildDocumentUriUsingTree, "r");
            if (openFileDescriptor != null) {
                try {
                } finally {
                }
            }
            buildDocumentUriUsingTree = null;
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
            }
            return buildDocumentUriUsingTree;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    public static boolean m6984(Context context, Uri uri, ArrayList arrayList) {
        boolean z;
        try {
            Cursor query = context.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri)), new String[]{"_display_name"}, null, null, null);
            if (query == null) {
                if (query == null) {
                    return false;
                }
                query.close();
                return false;
            }
            while (query.moveToNext()) {
                try {
                    String string = query.getString(0);
                    if (m6971(string)) {
                        arrayList.add(string);
                    }
                } finally {
                }
            }
            Bundle extras = query.getExtras();
            if (!extras.getBoolean("loading", false)) {
                if (TextUtils.isEmpty(extras.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR))) {
                    z = true;
                    query.close();
                    return z;
                }
            }
            z = false;
            query.close();
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public static Cursor m6985(Context context, Uri uri, String[] strArr) {
        return context.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri)), strArr, null, null, null);
    }

    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    public static wq m6986(ir0 ir0Var, String str, String[] strArr) {
        Uri uri;
        Uri m6148 = ir0Var.m6148(str);
        try {
            uri = ir0Var.m6145(str, true);
        } catch (IOException unused) {
            uri = null;
        }
        wq m6987 = uri == null ? null : m6987(uri, strArr);
        if (m6987 != null || m6148 == null || !m6148.equals(uri)) {
            return m6987;
        }
        d43.f4104.remove(str);
        Uri m6941 = m6941(ir0Var, str);
        if (m6941 != null) {
            return m6987(m6941, strArr);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002d A[Catch: Exception -> 0x0031, TRY_LEAVE, TryCatch #2 {Exception -> 0x0031, blocks: (B:3:0x0001, B:7:0x002d, B:25:0x0029, B:24:0x0026, B:19:0x0020, B:12:0x0012, B:14:0x0018), top: B:2:0x0001, inners: #0, #1 }] */
    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wq m6987(Uri uri, String[] strArr) {
        wq wqVar;
        try {
            Cursor query = d43.f4112.getContentResolver().query(uri, strArr, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        wqVar = new wq(query);
                        if (query != null) {
                            query.close();
                        }
                        return wqVar;
                    }
                } finally {
                }
            }
            wqVar = null;
            if (query != null) {
            }
            return wqVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public static String m6988(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        if (lastIndexOf > 0) {
            return str.substring(0, lastIndexOf);
        }
        if (lastIndexOf != 0 || str.length() <= 1) {
            return null;
        }
        return "/";
    }

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public static void m6989(Context context, Uri uri, String str, boolean z) {
        if (m6969(str)) {
            if (m6969(str.substring(0, str.lastIndexOf(47))) && (z || m6963(context, uri))) {
                return;
            }
            vk0.m9708("The provider may hide ".concat(str));
        }
    }

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public static void m6990(lx0 lx0Var) {
        try {
            if (lx0Var.m7024()) {
                lx0Var.m6999();
                return;
            }
            ArrayList m7029 = lx0Var.m7029();
            if (m7029 != null) {
                Iterator it = m7029.iterator();
                while (it.hasNext()) {
                    lx0 lx0Var2 = (lx0) it.next();
                    if (lx0Var2.m7023()) {
                        m6990(lx0Var2);
                    }
                    lx0Var2.m6999();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public static boolean m6991(lx0 lx0Var, long j, kj0 kj0Var) {
        boolean z;
        try {
            ArrayList m7033 = lx0Var.m7033(kj0Var);
            if (m7033 == null) {
                return false;
            }
            long m7020 = lx0Var.m7020();
            if (m7033.isEmpty()) {
                return m7020 > 0 && m7020 < j;
            }
            Iterator it = m7033.iterator();
            boolean z2 = true;
            while (it.hasNext()) {
                lx0 lx0Var2 = (lx0) it.next();
                if (lx0Var2.m7023()) {
                    z = m6991(lx0Var2, j, null);
                } else {
                    long m70202 = lx0Var2.m7020();
                    z = m70202 > 0 && m70202 < j;
                }
                if (!z || !lx0Var2.m6999()) {
                    z2 = false;
                }
            }
            return z2;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ۦۜۦ, reason: contains not printable characters */
    public static String m6992(Uri uri, String str) {
        String str2 = m6988(str) + "/" + m6996(m6979(str));
        if (new File(str).renameTo(new File(str2))) {
            return str2;
        }
        if (uri == null || m6980(uri, m6979(str), m6979(str2)) == null) {
            return null;
        }
        return str2;
    }

    /* renamed from: ۦۜۧ, reason: contains not printable characters */
    public static void m6993(ir0 ir0Var, String str, String str2, boolean z) {
        Uri m6941;
        if ((z && new File(str).delete()) || (m6941 = m6941(ir0Var, str)) == null) {
            return;
        }
        if (z) {
            m6929(m6941);
            return;
        }
        try {
            if (m6942(ir0Var, str2, false) == null) {
                m6980(m6941, m6979(str), m6979(str2));
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x004f, code lost:
    
        if (m6967(r11, r12, r13) != false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۜۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m6994(ir0 ir0Var, String str, String str2) {
        boolean z;
        StructStat structStat;
        String m6979 = m6979(str);
        String m69792 = m6979(str2);
        try {
            rd0 m6942 = m6942(ir0Var, str, false);
            if (m6942 == null) {
                return false;
            }
            if (!str.equals(str2)) {
                if (!m6962(m69792, ir0Var.m6147())) {
                    return false;
                }
                rd0 m69422 = m6942(ir0Var, str2, false);
                Uri m6145 = ir0Var.m6145(str, false);
                String str3 = null;
                Uri m61452 = m69422 == null ? null : ir0Var.m6145(str2, false);
                if (m69422 != null) {
                    StructStat structStat2 = (StructStat) m6942.f12875;
                    if (structStat2 == null || (structStat = (StructStat) m69422.f12875) == null || !m6960(structStat2, structStat)) {
                        if (m6979.equalsIgnoreCase(m69792)) {
                        }
                    }
                    z = true;
                    if (m6145 != null) {
                        return false;
                    }
                    if (m69422 == null) {
                        if (m6980(m6145, m6979, m69792) == null) {
                            return false;
                        }
                    } else {
                        if (!z) {
                            boolean z2 = m6942.f12874;
                            boolean z3 = m69422.f12874;
                            if (z2 != z3) {
                                return false;
                            }
                            if (!z3) {
                                str3 = m6992(m61452, str2);
                                if (str3 == null) {
                                    return false;
                                }
                            } else if (!new File(str2).delete()) {
                                return false;
                            }
                            boolean z4 = m6980(m6145, m6979, m69792) != null;
                            if (str3 != null) {
                                m6993(ir0Var, str3, str2, z4);
                                return z4;
                            }
                            if (z4 || new File(str2).mkdir()) {
                                return z4;
                            }
                            m6982(ir0Var, str2, true);
                            return z4;
                        }
                        String m6996 = m6996(m6979);
                        Uri m6980 = m6980(m6145, m6979, m6996);
                        if (m6980 == null) {
                            return false;
                        }
                        if (m6980(m6980, m6996, m69792) == null) {
                            m6980(m6980, m6996, m6979);
                            return false;
                        }
                    }
                }
                z = false;
                if (m6145 != null) {
                }
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: ۦۜ۫, reason: contains not printable characters */
    public static String m6995(File file) {
        try {
            return file.getCanonicalPath();
        } catch (Exception unused) {
            return file.getAbsolutePath();
        }
    }

    /* renamed from: ۦۜ۬, reason: contains not printable characters */
    public static String m6996(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        StringBuilder sb = new StringBuilder(".idm-");
        sb.append(System.nanoTime());
        sb.append((lastIndexOf <= 0 || lastIndexOf >= str.length() + (-1)) ? ".tmp" : str.substring(lastIndexOf));
        return sb.toString();
    }

    /* renamed from: ۦۥۗۗ, reason: contains not printable characters */
    public static boolean m6997(ir0 ir0Var, String str, String str2) {
        rd0 m6942;
        StructStat structStat;
        StructStat structStat2;
        String m6988 = m6988(str);
        String m69882 = m6988(str2);
        boolean z = false;
        if (m6988 != null && m69882 != null && m6979(str).equals(m6979(str2))) {
            ir0 m6143 = ir0Var.m6144(m69882) ? ir0Var : ir0.m6143(m69882);
            if (m6143 != null) {
                try {
                    Uri m6145 = ir0Var.m6145(str, false);
                    Uri m61452 = ir0Var.m6145(m6988, false);
                    Uri m61453 = m6143.m6145(m69882, false);
                    if (m6145 != null && m61452 != null && m61453 != null && TextUtils.equals(m6145.getAuthority(), m61453.getAuthority()) && (m6942 = m6942(ir0Var, str, false)) != null) {
                        StructStat structStat3 = (StructStat) m6942.f12875;
                        String str3 = null;
                        if (structStat3 == null) {
                            try {
                                structStat3 = Os.stat(m6988);
                            } catch (ErrnoException unused) {
                                structStat3 = null;
                            }
                        }
                        try {
                            structStat = Os.stat(m69882);
                        } catch (ErrnoException unused2) {
                            structStat = null;
                        }
                        if (structStat3 == null || structStat == null || structStat3.st_dev == structStat.st_dev) {
                            rd0 m69422 = m6942(m6143, str2, false);
                            Uri m61454 = m69422 == null ? null : m6143.m6145(str2, false);
                            if (m69422 != null) {
                                StructStat structStat4 = (StructStat) m6942.f12875;
                                if (structStat4 != null && (structStat2 = (StructStat) m69422.f12875) != null && m6960(structStat4, structStat2)) {
                                    return true;
                                }
                                if (str.equalsIgnoreCase(str2)) {
                                    if (m6967(ir0Var, str, str2)) {
                                        return true;
                                    }
                                }
                            }
                            if (m69422 != null) {
                                boolean z2 = m6942.f12874;
                                boolean z3 = m69422.f12874;
                                if (z2 == z3) {
                                    if (z3) {
                                    }
                                }
                            }
                            try {
                                if (DocumentsContract.moveDocument(d43.f4112.getContentResolver(), m6145, m61452, m61453) != null) {
                                    z = true;
                                }
                            } catch (Exception unused3) {
                            }
                            if (str3 != null) {
                                m6993(m6143, str3, str2, z);
                            } else if (m69422 != null && !z && !new File(str2).mkdir()) {
                                m6982(m6143, str2, true);
                            }
                        }
                    }
                } catch (IOException unused4) {
                }
            }
        }
        return z;
    }

    public final String O(String str) {
        String str2;
        HashMap hashMap = d43.O;
        synchronized (d43.class) {
            if (FFmpegKitConfig.f1781 == null) {
                FFmpegKitConfig.f1781 = new fc2(15);
            }
            int andIncrement = d43.f4197.getAndIncrement();
            synchronized (d43.f4193) {
                try {
                    d43.f4196.put(andIncrement, new z33(str, this));
                } catch (Throwable th) {
                    throw th;
                }
            }
            str2 = "saf:" + andIncrement + "." + d43.m4429(d43.m4542(this.f9191.getName(), true), "raw");
        }
        return str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0014, code lost:
    
        if ((r3 instanceof java.io.File) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            boolean z = obj instanceof lx0;
            File file = this.f9191;
            if (z) {
                obj = ((lx0) obj).f9191;
            }
            return file.equals(obj);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9191.hashCode();
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean m6998() {
        Cursor m6985;
        File file = this.f9191;
        String m6995 = m6995(file);
        ir0 m6143 = ir0.m6143(m6995);
        Uri m6941 = (m6143 == null || m6970(m6995) || m6969(m6995)) ? null : m6941(m6143, m6995);
        if (m6941 == null || (m6985 = m6985(d43.f4112, m6941, f9180)) == null) {
            return false;
        }
        try {
            boolean moveToFirst = m6985.moveToFirst();
            m6985.close();
            if (moveToFirst || !m6929(m6941)) {
                return false;
            }
            m6940(file);
            m6973(m6143, m6995);
            return true;
        } catch (Throwable th) {
            try {
                m6985.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean m6999() {
        File file = this.f9191;
        boolean delete = file.delete();
        if (!delete) {
            String m6995 = m6995(file);
            ir0 m6143 = ir0.m6143(m6995);
            Uri m6941 = m6143 == null ? null : m6941(m6143, m6995);
            if (m6941 != null && m6929(m6941)) {
                m6973(m6143, m6995);
                delete = true;
            }
        }
        if (delete) {
            m6940(file);
        }
        return delete;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean m7000() {
        try {
            if (!m7014()) {
                return true;
            }
            if (m7023()) {
                boolean m4729 = d43.m4729();
                File file = this.f9191;
                if (m4729 || !file.canWrite()) {
                    String m6995 = m6995(file);
                    ir0 m6143 = ir0.m6143(m6995);
                    Uri m6941 = (m6143 == null || !m6143.m6147()) ? null : m6941(m6143, m6995);
                    if (m6941 != null && m6929(m6941)) {
                        m6943(m6995);
                        m6973(m6143, m6995);
                        return true;
                    }
                }
                m6990(this);
            }
            return m6999();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean m7001() {
        File file = this.f9191;
        File[] listFiles = file.listFiles();
        boolean z = true;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                z &= new lx0(file2).m7001();
            }
        }
        if (!file.delete()) {
            return false;
        }
        m6940(file);
        return z;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m7002() {
        File file = this.f9191;
        try {
            boolean z = true;
            if (m7014()) {
                if (!m7023()) {
                    z = m6999();
                } else if (file.delete()) {
                    m6940(file);
                } else {
                    z = m6998();
                }
            }
            return z;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String m7003(String str, AtomicBoolean atomicBoolean) {
        String str2 = "N/A";
        if (!m7023()) {
            FileInputStream fileInputStream = null;
            try {
                fileInputStream = m7012();
                if (fileInputStream != null) {
                    str2 = m6926(fileInputStream, str, atomicBoolean);
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                d43.m4387(fileInputStream);
                throw th;
            }
            d43.m4387(fileInputStream);
        }
        return str2;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m7004(File file) {
        File file2 = this.f9191;
        try {
            if (!m6995(file2).equals(m6995(file))) {
                FileInputStream m7012 = new lx0(file2).m7012();
                try {
                    if (m7012 == null) {
                        throw new FileNotFoundException(file2.getAbsolutePath());
                    }
                    FileOutputStream m7025 = new lx0(file).m7025(null);
                    try {
                        if (m7025 == null) {
                            throw new FileNotFoundException(file.getAbsolutePath());
                        }
                        byte[] bArr = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
                        while (true) {
                            int read = m7012.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            m7025.write(bArr, 0, read);
                        }
                        m7025.flush();
                        m7025.getFD().sync();
                        m7025.close();
                        m7012.close();
                    } finally {
                    }
                } finally {
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00db  */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7005() {
        Uri uri;
        wq m6986;
        File file = this.f9191;
        if (!file.canWrite()) {
            String m6995 = m6995(file);
            ir0 m6143 = ir0.m6143(m6995);
            if (m6143 != null && !m6945(m6143, m6995)) {
                try {
                    uri = m6143.m6145(m6995, true);
                } catch (IOException unused) {
                }
                if (uri != null && d43.f4112.checkCallingOrSelfUriPermission(uri, 2) == 0 && (m6986 = m6986(m6143, m6995, f9187)) != null) {
                    int i2 = m6986.f15861;
                    if (!TextUtils.isEmpty((String) m6986.f15862)) {
                        if ((i2 & 4) != 0) {
                            return true;
                        }
                        if ((m6986.m9826() && (i2 & 8) != 0) || (i2 & 2) != 0) {
                            return true;
                        }
                    }
                }
            }
            uri = null;
            if (uri != null) {
                int i22 = m6986.f15861;
                if (!TextUtils.isEmpty((String) m6986.f15862)) {
                }
            }
        } else {
            if (!d43.m4729() || !d43.m4281() || !file.isDirectory()) {
                return true;
            }
            String m69952 = m6995(file);
            Context context = d43.f4112;
            String[] strArr = {d43.m4642(context, true), d43.m4642(context, false)};
            boolean z = false;
            for (int i3 = 0; i3 < 2; i3++) {
                String str = strArr[i3];
                if (!TextUtils.isEmpty(str)) {
                    if (m69952.startsWith(str + "/")) {
                        if (!m69952.equals(str + "/Download")) {
                            if (!m69952.equals(str + "/Documents")) {
                                if (!m69952.startsWith(str + "/Android/")) {
                                    z = true;
                                }
                            }
                        }
                        z = false;
                        break;
                    }
                    continue;
                }
            }
            if (!z || ir0.m6143(m69952) != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean m7006() {
        return new lx0(this.f9191.getParent()).m7005();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0023 A[ORIG_RETURN, RETURN] */
    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ParcelFileDescriptor m7007() {
        Uri uri;
        try {
            try {
                return ParcelFileDescriptor.open(this.f9191, 805306368);
            } catch (Exception unused) {
                Uri m7036 = this.m7036();
                if (m7036 != null) {
                    return m6974(d43.f4112, "r", m7036);
                }
                uri = this.f9190;
                if (uri == null) {
                    return m6974(d43.f4112, "r", uri);
                }
                return null;
            }
        } catch (Throwable unused2) {
            uri = this.f9190;
            if (uri == null) {
            }
        }
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final String m7008() {
        return this.f9191.getName();
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final FileOutputStream m7009() {
        IOException[] iOExceptionArr = new IOException[1];
        FileOutputStream m7025 = m7025(iOExceptionArr);
        if (m7025 != null) {
            return m7025;
        }
        IOException iOException = iOExceptionArr[0];
        if (iOException == null) {
            throw new FileNotFoundException(this.f9191.getAbsolutePath());
        }
        throw iOException;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[Catch: Exception -> 0x004b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0003, B:5:0x000f, B:8:0x0029, B:12:0x0030, B:17:0x003a), top: B:2:0x0003 }] */
    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri m7010() {
        Context context;
        String m6995;
        Uri uri;
        File file = this.f9191;
        Uri uri2 = null;
        try {
            context = d43.f4112;
            m6995 = m6995(file);
        } catch (Exception unused) {
        }
        if (m6965(context, m6995)) {
            return FileProvider.m2239(context, context.getPackageName() + ".provider", file);
        }
        ir0 m6143 = ir0.m6143(m6995);
        if (m6143 != null) {
            try {
                uri = m6143.m6145(m6995, true);
            } catch (IOException unused2) {
            }
            uri2 = uri == null ? uri : new Uri.Builder().path(file.getAbsolutePath()).build();
            return uri2;
        }
        uri = null;
        if (uri == null) {
        }
        return uri2;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final File m7011() {
        return this.f9191;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final FileInputStream m7012() {
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream;
        Uri uri;
        try {
            try {
                return new FileInputStream(this.f9191);
            } catch (Throwable unused) {
                autoCloseInputStream = null;
                return (autoCloseInputStream == null || (uri = this.f9190) == null) ? autoCloseInputStream : new ParcelFileDescriptor.AutoCloseInputStream(ParcelFileDescriptor.adoptFd(m6975(d43.f4112, "r", uri).detachFd()));
            }
        } catch (Exception unused2) {
            Uri m7036 = m7036();
            if (m7036 != null) {
                autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(ParcelFileDescriptor.adoptFd(m6975(d43.f4112, "r", m7036).detachFd()));
                if (autoCloseInputStream == null) {
                }
            }
            autoCloseInputStream = null;
            if (autoCloseInputStream == null) {
            }
        }
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final InputStream m7013(String str) {
        return "gzip".equalsIgnoreCase(str) ? new GZIPInputStream(m7012()) : "deflate".equalsIgnoreCase(str) ? new InflaterInputStream(m7012(), new Inflater(true)) : m7012();
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final boolean m7014() {
        if (!this.f9191.exists()) {
            if (m7039(f9183) == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m7015(File file, boolean z) {
        try {
            LruCache lruCache = d43.f4104;
            if (lruCache.size() != 0 || PosixCalls.f1806) {
                String m6995 = m6995(this.f9191);
                lruCache.remove(m6995);
                PosixCalls.m2665(m6995);
                if (file != null) {
                    String m69952 = m6995(file);
                    lruCache.remove(m69952);
                    PosixCalls.m2665(m69952);
                    if (z && lruCache.size() > 0 && new lx0(file).m7023()) {
                        for (String str : lruCache.snapshot().keySet()) {
                            if (!str.startsWith(m6995 + "/")) {
                                if (str.startsWith(m69952 + "/")) {
                                }
                            }
                            d43.f4104.remove(str);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final String m7016() {
        return this.f9191.getAbsolutePath();
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public final Uri m7017() {
        Context context;
        String m6995;
        Uri uri;
        File file = this.f9191;
        Uri uri2 = null;
        try {
            context = d43.f4112;
            m6995 = m6995(file);
        } catch (Exception unused) {
        }
        if (m6965(context, m6995)) {
            return FileProvider.m2239(context, context.getPackageName() + ".provider", file);
        }
        ir0 m6143 = ir0.m6143(m6995);
        if (m6143 != null) {
            try {
                uri = m6143.m6145(m6995, true);
            } catch (IOException unused2) {
                uri = null;
            }
            if (uri != null) {
                uri2 = uri;
                return uri2;
            }
        } else if (d43.m4729()) {
            String m6938 = m6938(context, m6995);
            Uri m6937 = m6938 == null ? null : m6937(context, m6938, file);
            if (m6937 != null) {
                return m6937;
            }
        }
        uri2 = FileProvider.m2239(context, context.getPackageName() + ".provider", file);
        return uri2;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [i.ec, android.os.ParcelFileDescriptor$AutoCloseOutputStream] */
    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final q61 m7018(Context context) {
        ir0 m6143;
        File file = this.f9191;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file.getAbsolutePath(), "rw");
            q61 q61Var = new q61();
            q61Var.f12052 = randomAccessFile;
            return q61Var;
        } catch (Exception e) {
            if (d43.m4658(e)) {
                throw new q80(R.styleable.AppCompatTheme_windowActionBarOverlay, e);
            }
            Uri m7043 = m7043();
            boolean z = false;
            if (m7043 != null) {
                try {
                    q61 q61Var2 = new q61((ec) new ParcelFileDescriptor.AutoCloseOutputStream(ParcelFileDescriptor.adoptFd(context.getContentResolver().openFileDescriptor(m7043, "rw").detachFd())));
                    q61 q61Var3 = new q61();
                    q61Var3.f12053 = q61Var2;
                    return q61Var3;
                } catch (Exception e2) {
                    if (d43.m4658(e2) || (m6968(m7043) && !m6959(e2) && m7022(false))) {
                        throw new q80(R.styleable.AppCompatTheme_windowActionBarOverlay, e2);
                    }
                    throw new q80(R.styleable.AppCompatTheme_windowActionModeOverlay, context.getString(com.turbr00t.idm.R.string.write_permission_denied), e2);
                }
            }
            if (file.getParentFile() != null && !new lx0(file.getParentFile()).m7005()) {
                throw new q80(R.styleable.AppCompatTheme_windowActionModeOverlay, context.getString(com.turbr00t.idm.R.string.write_permission_denied), e);
            }
            if (!m6959(e) || ((m6143 = ir0.m6143(m6995(file))) != null && m6143.m6147() && m6962(file.getName(), true))) {
                String m6995 = m6995(file);
                if (Build.VERSION.SDK_INT >= 30 && m6995.startsWith("/storage/") && !m6969(m6995)) {
                    z = true;
                }
                if (m7022(z)) {
                    throw new q80(R.styleable.AppCompatTheme_windowActionBarOverlay, e);
                }
            }
            throw new q80(R.styleable.AppCompatTheme_windowFixedHeightMajor, context.getString(com.turbr00t.idm.R.string.err_location_not_found), e);
        }
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final String m7019() {
        return this.f9191.getParent();
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public final long m7020() {
        StructStat structStat;
        Long l;
        File file = this.f9191;
        long lastModified = file.lastModified();
        if (lastModified > 0) {
            return lastModified;
        }
        try {
            structStat = Os.stat(file.getPath());
        } catch (ErrnoException unused) {
            structStat = null;
        }
        if (structStat != null) {
            return lastModified;
        }
        wq m7039 = m7039(f9186);
        if (m7039 == null || (l = (Long) m7039.f15863) == null) {
            return 0L;
        }
        return l.longValue();
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public final long m7021(boolean z) {
        StructStat structStat;
        wq m7039;
        Long l;
        try {
            structStat = Os.stat(this.f9191.getPath());
        } catch (ErrnoException unused) {
            structStat = null;
        }
        if (structStat != null) {
            return structStat.st_size;
        }
        if (z || (m7039 = m7039(f9188)) == null || (l = (Long) m7039.f15864) == null) {
            return 0L;
        }
        return l.longValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if ((r7.f_bavail * r7.f_frsize) >= android.support.v4.media.session.PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) goto L12;
     */
    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7022(boolean z) {
        File file = this.f9191;
        File parentFile = file.getParentFile();
        if (parentFile != null && !file.isDirectory() && parentFile.isDirectory()) {
            try {
                StructStatVfs statvfs = Os.statvfs(parentFile.getPath());
            } catch (ErrnoException unused) {
            }
        }
        return false;
        if (z) {
            try {
                StructStatVfs statvfs2 = Os.statvfs(Environment.getDataDirectory().getPath());
                if (statvfs2.f_bavail * statvfs2.f_frsize < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                    return true;
                }
            } catch (ErrnoException unused2) {
            }
        }
        return false;
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final boolean m7023() {
        wq m7039;
        File file = this.f9191;
        if (file.isDirectory()) {
            return true;
        }
        return (file.isFile() || (m7039 = m7039(f9183)) == null || !m7039.m9826()) ? false : true;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final boolean m7024() {
        wq m7039;
        File file = this.f9191;
        if (file.isFile()) {
            return true;
        }
        return (file.isDirectory() || (m7039 = m7039(f9183)) == null || TextUtils.isEmpty((String) m7039.f15862) || m7039.m9826()) ? false : true;
    }

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public final FileOutputStream m7025(IOException[] iOExceptionArr) {
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        Uri uri;
        Uri m7043;
        try {
            return new FileOutputStream(this.f9191);
        } catch (Exception e) {
            if (iOExceptionArr != null) {
                iOExceptionArr[0] = e instanceof IOException ? (IOException) e : new IOException(e.getMessage(), e);
            }
            try {
                m7043 = m7043();
            } catch (Throwable th) {
                if (iOExceptionArr != null) {
                    iOExceptionArr[0] = th instanceof IOException ? th : new IOException(th.getMessage(), th);
                }
            }
            if (m7043 != null) {
                autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(ParcelFileDescriptor.adoptFd(m6974(d43.f4112, "w", m7043).detachFd()));
                return (autoCloseOutputStream == null || (uri = this.f9190) == null) ? autoCloseOutputStream : new ParcelFileDescriptor.AutoCloseOutputStream(ParcelFileDescriptor.adoptFd(m6974(d43.f4112, "w", uri).detachFd()));
            }
            autoCloseOutputStream = null;
            if (autoCloseOutputStream == null) {
            }
        }
    }

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public final int m7026(String str) {
        try {
            ParcelFileDescriptor open = ParcelFileDescriptor.open(this.f9191, "w".equals(str) ? 738197504 : "rw".equals(str) ? 939524096 : "rwt".equals(str) ? 1006632960 : 268435456);
            if (open != null) {
                return open.detachFd();
            }
        } catch (Throwable unused) {
        }
        if ("r".equals(str) || "w".equals(str) || "rw".equals(str) || "rwt".equals(str)) {
            try {
                Uri m7036 = "r".equals(str) ? this.m7036() : this.m7043();
                if (m7036 != null) {
                    return m6974(d43.f4112, str, m7036).detachFd();
                }
            } catch (Throwable unused2) {
            }
        }
        return -1;
    }

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public final boolean m7027() {
        if (m7014()) {
            return true;
        }
        File file = this.f9191;
        if (file.mkdirs()) {
            return true;
        }
        String m6995 = m6995(file);
        ir0 m6143 = ir0.m6143(m6995);
        return (m6143 == null || m6982(m6143, m6995, true) == null) ? false : true;
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public final HashSet m7028() {
        String[] m7031;
        try {
            if (m7014() && (m7031 = m7031()) != null) {
                HashSet hashSet = new HashSet(m7031.length);
                for (String str : m7031) {
                    hashSet.add(Integer.valueOf(d43.m4421(str)));
                }
                return hashSet;
            }
        } catch (Exception unused) {
        }
        return new HashSet(0);
    }

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public final ArrayList m7029() {
        String[] m7031;
        try {
            if (m7014() && (m7031 = m7031()) != null) {
                ArrayList arrayList = new ArrayList(m7031.length);
                for (String str : m7031) {
                    arrayList.add(new lx0(this.f9191, str));
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public final long m7030(xw0 xw0Var) {
        if (!m7023()) {
            return m7021(false);
        }
        ArrayList m7029 = m7029();
        if (m7029 == null) {
            return 0L;
        }
        Iterator it = m7029.iterator();
        long j = 0;
        while (it.hasNext()) {
            lx0 lx0Var = (lx0) it.next();
            if (xw0Var.isCancelled()) {
                return 0L;
            }
            j += lx0Var.m7030(xw0Var);
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0093, code lost:
    
        if (android.system.OsConstants.S_ISDIR(r2.st_mode) == false) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String[] m7031() {
        StructStat structStat;
        Uri uri;
        Context context = d43.f4112;
        File file = this.f9191;
        String m6995 = m6995(file);
        boolean m4729 = d43.m4729();
        Object[] objArr = !m4729 || m6970(m6995) || m6969(m6995);
        boolean canRead = file.canRead();
        r7 = null;
        Uri m6145 = null;
        ir0 m6143 = objArr == false ? ir0.m6143(m6995) : null;
        if (m6143 == null) {
            String[] list = canRead ? file.list() : null;
            if (list != null) {
                if (m4729 && m6970(m6995)) {
                    ir0 m61432 = ir0.m6143(m6995);
                    if (m61432 != null) {
                        try {
                            m6145 = m61432.m6145(m6995, true);
                        } catch (IOException unused) {
                        }
                    }
                    if (m6145 != null) {
                        ArrayList arrayList = new ArrayList();
                        m6984(context, m6145, arrayList);
                        ArrayList arrayList2 = new ArrayList(Arrays.asList(list));
                        m6935(arrayList2, arrayList);
                        return (String[]) arrayList2.toArray(new String[0]);
                    }
                }
                return list;
            }
            if (!objArr == true || canRead) {
                return new String[0];
            }
            m6143 = ir0.m6143(m6995);
            if (m6143 == null) {
                return new String[0];
            }
        }
        try {
            structStat = Os.stat(m6995);
        } catch (ErrnoException unused2) {
            structStat = null;
        }
        if (structStat != null) {
            if (OsConstants.S_ISREG(structStat.st_mode)) {
                return new String[0];
            }
        }
        wq m6986 = m6986(m6143, m6995, f9183);
        if (m6986 != null && !m6986.m9826()) {
            return new String[0];
        }
        Uri m6148 = m6143.m6148(m6995);
        try {
            uri = m6143.m6145(m6995, true);
        } catch (IOException unused3) {
            uri = null;
        }
        if (uri == null) {
            String[] list2 = canRead ? file.list() : null;
            if (list2 != null) {
                return list2;
            }
            if (canRead) {
                return new String[0];
            }
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        boolean m6984 = m6984(context, uri, arrayList3);
        if (!m6984 && arrayList3.isEmpty() && uri.equals(m6148)) {
            d43.f4104.remove(m6995);
            Uri m6941 = m6941(m6143, m6995);
            m6984 = m6941 != null && m6984(context, m6941, arrayList3);
        }
        if (!m6984) {
            String[] list3 = canRead ? file.list() : null;
            if (list3 != null) {
                m6935(arrayList3, Arrays.asList(list3));
            }
        }
        return (String[]) arrayList3.toArray(new String[0]);
    }

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public final ArrayList m7032(AtomicBoolean atomicBoolean) {
        ArrayList arrayList = new ArrayList();
        m7042(new hu0(1, this, arrayList), atomicBoolean);
        return arrayList;
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public final ArrayList m7033(kj0 kj0Var) {
        String[] m7031;
        if (kj0Var == null) {
            return m7029();
        }
        if (m7014() && (m7031 = m7031()) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : m7031) {
                lx0 lx0Var = new lx0(this.f9191, str);
                if (kj0Var.mo3795(lx0Var)) {
                    arrayList.add(lx0Var);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (android.system.OsConstants.S_ISDIR(r0.st_mode) == false) goto L8;
     */
    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m7034() {
        File file = this.f9191;
        try {
            StructStat stat = Os.stat(file.getAbsolutePath());
            if (OsConstants.S_ISREG(stat.st_mode)) {
                return stat.st_size;
            }
        } catch (ErrnoException unused) {
        }
        String m6995 = m6995(file);
        ir0 m6143 = ir0.m6143(m6995);
        wq m6986 = (m6143 == null || m6945(m6143, m6995)) ? null : m6986(m6143, m6995, f9185);
        if (m6986 != null) {
            Long l = (Long) m6986.f15864;
            if (m6986.m9826() || l != null) {
                if (!m6986.m9826()) {
                    return l.longValue();
                }
                return 0L;
            }
        }
        c53.m3922(file, "Unknown size of ");
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x005e, code lost:
    
        if (r8.renameTo(r9) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0147, code lost:
    
        if (android.provider.DocumentsContract.renameDocument(i.d43.f4112.getContentResolver(), r10, r0) != null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0162, code lost:
    
        if (m6997(r6, r1, r9) != false) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7035(File file, String str) {
        boolean z;
        String str2;
        ir0 m6143;
        StructStat structStat;
        StructStat structStat2;
        StructStat structStat3;
        File file2 = this.f9191;
        String name = file2.getName();
        StructStat structStat4 = null;
        boolean z2 = false;
        if (!name.equals(file.getName()) && name.equalsIgnoreCase(file.getName())) {
            try {
                structStat3 = Os.stat(file.getPath());
            } catch (ErrnoException unused) {
                structStat3 = null;
            }
            if (structStat3 != null) {
                z = true;
                if (!z) {
                    File file3 = new File(file2.getParentFile(), m6996(file2.getName()));
                    if (file2.renameTo(file3)) {
                        if (!file3.renameTo(file)) {
                            if (!file2.exists()) {
                                file3.renameTo(file2);
                            }
                            c53.m3922(file, "Rename failed: ");
                            return false;
                        }
                    }
                    String m6995 = m6995(file2);
                    ir0 m61432 = ir0.m6143(m6995);
                    if (m61432 != null) {
                        if (str.startsWith("/") || str.indexOf(47) >= 0 || str.equals(".") || str.equals("..")) {
                            File file4 = str.startsWith("/") ? new File(str) : new File(new File(m6995).getParentFile(), str);
                            File parentFile = file4.getParentFile();
                            if (parentFile == null) {
                                str2 = m6995(file4);
                            } else {
                                str2 = m6995(parentFile) + "/" + file4.getName();
                            }
                        } else {
                            str2 = m6988(m6995) + "/" + str;
                        }
                        String m6988 = m6988(m6995);
                        if (m6988 == null) {
                            m6143 = null;
                        } else {
                            try {
                                m6143 = m6995.equals(m61432.f7402) ? ir0.m6143(m6988) : m61432;
                            } finally {
                                m6973(m61432, m6995);
                            }
                        }
                        if (m6988 == null || !m6988.equals(m6988(str2))) {
                            if (str.startsWith("/")) {
                                if (m6143 != null) {
                                }
                            }
                        } else if (m6143 != null) {
                            z2 = m6994(m6143, m6995, str2);
                        } else {
                            try {
                                structStat = Os.stat(m6995);
                            } catch (ErrnoException unused2) {
                                structStat = null;
                            }
                            Uri m6941 = m6941(m61432, m6995);
                            if (m6941 != null && structStat != null) {
                                if (!m6995.equals(str2)) {
                                    String m6979 = m6979(str2);
                                    if (m6962(m6979, m61432.m6147())) {
                                        try {
                                            structStat2 = Os.stat(str2);
                                        } catch (ErrnoException unused3) {
                                            structStat2 = null;
                                        }
                                        if (structStat2 == null) {
                                        }
                                    }
                                }
                                z2 = true;
                            }
                        }
                        return z2;
                    }
                    if (!z || !file2.renameTo(file)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z = false;
        if (!z) {
        }
        return true;
        try {
            structStat4 = Os.stat(str2);
        } catch (ErrnoException unused4) {
        }
        if (structStat4 != null && m6960(structStat, structStat4)) {
            z2 = true;
        }
        return z2;
        if (structStat4 != null) {
            z2 = true;
        }
        return z2;
    }

    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    public final Uri m7036() {
        String m6995 = m6995(this.f9191);
        ir0 m6143 = ir0.m6143(m6995);
        if (m6143 != null) {
            try {
                try {
                    rd0 m6942 = m6942(m6143, m6995, true);
                    if (m6942 != null && !m6942.f12874) {
                        return m6143.m6145(m6995, true);
                    }
                } catch (IOException unused) {
                }
            } catch (IOException unused2) {
                return m6143.m6145(m6995, true);
            }
        }
        return null;
    }

    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    public final boolean m7037(String str) {
        File file;
        boolean z;
        try {
            file = str.startsWith("/") ? new File(str) : new File(this.f9191.getParentFile(), str);
        } catch (Throwable unused) {
            file = null;
        }
        try {
            z = m7035(file, str);
        } catch (Throwable unused2) {
            z = false;
            m7015(file, z);
            return z;
        }
        m7015(file, z);
        return z;
    }

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public final byte[] m7038() {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        FileInputStream m7012;
        FileInputStream fileInputStream = null;
        byte[] bArr2 = null;
        FileInputStream fileInputStream2 = null;
        try {
            m7012 = m7012();
        } catch (Exception unused) {
            bArr = null;
            byteArrayOutputStream = null;
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = null;
        }
        if (m7012 == null) {
            d43.m4387(m7012);
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr3 = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
                while (true) {
                    int read = m7012.read(bArr3);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr3, 0, read);
                }
                bArr2 = byteArrayOutputStream.toByteArray();
            } catch (Exception unused2) {
            } catch (Throwable th2) {
                fileInputStream = m7012;
                th = th2;
                d43.m4387(fileInputStream);
                d43.m4387(byteArrayOutputStream);
                throw th;
            }
            byte[] bArr4 = bArr2;
            fileInputStream2 = m7012;
            bArr = bArr4;
        } catch (Exception unused3) {
            byteArrayOutputStream = null;
            fileInputStream2 = m7012;
            bArr = null;
        } catch (Throwable th3) {
            fileInputStream = m7012;
            th = th3;
            byteArrayOutputStream = null;
        }
        d43.m4387(fileInputStream2);
        d43.m4387(byteArrayOutputStream);
        return bArr;
    }

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public final wq m7039(String[] strArr) {
        String m6995 = m6995(this.f9191);
        ir0 m6143 = ir0.m6143(m6995);
        if (m6143 == null || m6945(m6143, m6995)) {
            return null;
        }
        return m6986(m6143, m6995, strArr);
    }

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public final boolean m7040(File file) {
        return m6995(this.f9191).equals(m6995(file)) || m6981(file, m7038());
    }

    /* renamed from: ۦۜ۟, reason: contains not printable characters */
    public final boolean m7041(byte[] bArr) {
        if (bArr != null) {
            File parentFile = this.f9191.getParentFile();
            if (parentFile != null) {
                new lx0(parentFile).m7027();
            }
            try {
                FileOutputStream m7025 = m7025(null);
                if (m7025 != null) {
                    try {
                        m7025.write(bArr);
                        m7025.close();
                        return true;
                    } finally {
                    }
                }
                if (m7025 != null) {
                    m7025.close();
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:1|(1:135)(1:5)|(1:134)(1:9)|(1:133)(1:13)|14|(1:16)(1:132)|(3:18|(1:20)(1:130)|(7:(1:23)|24|(2:26|(1:28)(2:29|30))|32|(12:36|37|38|39|(2:41|(2:43|(5:45|46|(1:48)(1:118)|(2:55|(6:57|(3:109|110|(2:112|(1:114)))|(1:60)|(3:64|65|(4:69|(3:72|(1:(3:81|82|83)(1:78))(3:85|86|87)|70)|88|(1:100)(2:93|94)))|62|63)(1:117))(1:53)|54))(2:119|54))|120|46|(0)(0)|(1:51)|55|(0)(0)|54)|123|124)(2:(1:127)|(4:129|54|123|124)))|131|37|38|39|(0)|120|46|(0)(0)|(0)|55|(0)(0)|54|123|124|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0092, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d8  */
    /* renamed from: ۦۜ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7042(ix0 ix0Var, AtomicBoolean atomicBoolean) {
        HashSet hashSet;
        ir0 ir0Var;
        StringBuilder sb;
        StructStat structStat;
        boolean z;
        Uri m6145;
        wq m6987;
        Context context = d43.f4112;
        File file = this.f9191;
        String m6995 = m6995(file);
        boolean m4729 = d43.m4729();
        boolean z2 = m4729 && m6970(m6995);
        boolean z3 = m4729 && m6969(m6995);
        boolean z4 = !m4729 || z2 || z3;
        Cursor cursor = null;
        ir0 m6141 = !z4 ? ir0.m6141(m6995, d43.m4634(context)) : null;
        if (m6141 == null) {
            String[] list = file.canRead() ? file.list() : null;
            if (list != null) {
                if (atomicBoolean != null) {
                    atomicBoolean.set(false);
                }
                for (String str : list) {
                    if (ix0Var.mo5931(str)) {
                        return true;
                    }
                }
                if (z2 && (ir0Var = ir0.m6141(m6995, d43.m4634(context))) != null) {
                    hashSet = new HashSet(Arrays.asList(list));
                    structStat = Os.stat(m6995);
                    if (structStat != null) {
                        if (OsConstants.S_ISREG(structStat.st_mode)) {
                            sb = new StringBuilder("Not a directory ");
                            vk0.m9708(f30.m5293(file, sb));
                        } else if (OsConstants.S_ISDIR(structStat.st_mode)) {
                            z = true;
                            String[] strArr = f9183;
                            wq m6986 = z ? null : m6986(ir0Var, m6995, strArr);
                            if (!z || (m6986 != null && m6986.m9826())) {
                                Uri m6148 = ir0Var.m6148(m6995);
                                m6145 = ir0Var.m6145(m6995, true);
                                if (m6145 != null) {
                                    boolean equals = m6145.equals(m6148);
                                    String[] strArr2 = f9180;
                                    if (equals) {
                                        try {
                                            cursor = m6985(context, m6145, strArr2);
                                        } catch (RuntimeException unused) {
                                        }
                                        if (cursor == null) {
                                            d43.f4104.remove(m6995);
                                            m6145 = ir0Var.m6145(m6995, false);
                                            if (m6145 == null) {
                                                sb = new StringBuilder("Unable to resolve granted directory ");
                                            }
                                        }
                                    }
                                    if (cursor == null) {
                                        cursor = m6985(context, m6145, strArr2);
                                    }
                                    if (cursor != null) {
                                        try {
                                            if (!cursor.getExtras().getBoolean("loading", false) && TextUtils.isEmpty(cursor.getExtras().getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR))) {
                                                boolean z5 = true;
                                                while (cursor.moveToNext()) {
                                                    String string = cursor.getString(0);
                                                    if (!m6971(string)) {
                                                        throw new IOException("Invalid child name in source directory " + file.getAbsolutePath());
                                                    }
                                                    if ((hashSet == null || !hashSet.contains(string)) && ix0Var.mo5931(string)) {
                                                        cursor.close();
                                                        return true;
                                                    }
                                                    z5 = false;
                                                }
                                                if (z5 && ((z3 && !m6963(context, m6145)) || (m6986 == null && ((m6987 = m6987(m6145, strArr)) == null || !m6987.m9826())))) {
                                                    throw new IOException("Unable to resolve granted directory " + file.getAbsolutePath());
                                                }
                                                cursor.close();
                                            }
                                        } catch (Throwable th) {
                                            if (cursor != null) {
                                                try {
                                                    cursor.close();
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                    throw new IOException("Incomplete source directory listing " + file.getAbsolutePath());
                                }
                                sb = new StringBuilder("Unable to resolve granted directory ");
                            } else {
                                sb = new StringBuilder("Not a directory ");
                            }
                            vk0.m9708(f30.m5293(file, sb));
                        }
                    }
                    z = false;
                    String[] strArr3 = f9183;
                    if (z) {
                    }
                    if (z) {
                    }
                    Uri m61482 = ir0Var.m6148(m6995);
                    m6145 = ir0Var.m6145(m6995, true);
                    if (m6145 != null) {
                    }
                    vk0.m9708(f30.m5293(file, sb));
                }
                return false;
            }
            if (z4 && !z2) {
                m6141 = ir0.m6141(m6995, d43.m4634(context));
            }
            if (m6141 == null) {
                sb = new StringBuilder("Unable to list source directory ");
                vk0.m9708(f30.m5293(file, sb));
                return false;
            }
        }
        hashSet = null;
        ir0Var = m6141;
        structStat = Os.stat(m6995);
        if (structStat != null) {
        }
        z = false;
        String[] strArr32 = f9183;
        if (z) {
        }
        if (z) {
        }
        Uri m614822 = ir0Var.m6148(m6995);
        m6145 = ir0Var.m6145(m6995, true);
        if (m6145 != null) {
        }
        vk0.m9708(f30.m5293(file, sb));
        return false;
    }

    /* renamed from: ۦۜۡ, reason: contains not printable characters */
    public final Uri m7043() {
        String m6995 = m6995(this.f9191);
        ir0 m6143 = ir0.m6143(m6995);
        if (m6143 == null) {
            return null;
        }
        return m6982(m6143, m6995, false);
    }
}
