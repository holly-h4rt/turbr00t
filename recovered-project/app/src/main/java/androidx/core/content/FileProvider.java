package androidx.core.content;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import i.f30;
import i.jk;
import i.nj0;
import i.vk0;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class FileProvider extends ContentProvider {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object f1025 = new Object();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f1026;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public nj0 f1027;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final String[] f1024 = {"_display_name", "_size"};

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final File f1022 = new File("/");

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final HashMap f1023 = new HashMap();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static nj0 m2238(Context context, String str) {
        String m5292;
        File file;
        nj0 nj0Var = new nj0(str);
        ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (resolveContentProvider != null) {
            XmlResourceParser loadXmlMetaData = resolveContentProvider.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
            if (loadXmlMetaData != null) {
                while (true) {
                    int next = loadXmlMetaData.next();
                    if (next == 1) {
                        return nj0Var;
                    }
                    if (next == 2) {
                        String name = loadXmlMetaData.getName();
                        String attributeValue = loadXmlMetaData.getAttributeValue(null, "name");
                        String attributeValue2 = loadXmlMetaData.getAttributeValue(null, "path");
                        if ("root-path".equals(name)) {
                            file = f1022;
                        } else if ("files-path".equals(name)) {
                            file = context.getFilesDir();
                        } else if ("cache-path".equals(name)) {
                            file = context.getCacheDir();
                        } else if ("external-path".equals(name)) {
                            file = Environment.getExternalStorageDirectory();
                        } else if ("external-files-path".equals(name)) {
                            File[] externalFilesDirs = ContextCompat.getExternalFilesDirs(context, null);
                            if (externalFilesDirs.length > 0) {
                                file = externalFilesDirs[0];
                            }
                            file = null;
                        } else if ("external-cache-path".equals(name)) {
                            File[] externalCacheDirs = ContextCompat.getExternalCacheDirs(context);
                            if (externalCacheDirs.length > 0) {
                                file = externalCacheDirs[0];
                            }
                            file = null;
                        } else {
                            if ("external-media-path".equals(name)) {
                                File[] externalMediaDirs = context.getExternalMediaDirs();
                                if (externalMediaDirs.length > 0) {
                                    file = externalMediaDirs[0];
                                }
                            }
                            file = null;
                        }
                        if (file != null) {
                            String str2 = new String[]{attributeValue2}[0];
                            if (str2 != null) {
                                file = new File(file, str2);
                            }
                            if (TextUtils.isEmpty(attributeValue)) {
                                m5292 = "Name must not be empty";
                                break;
                            }
                            try {
                                nj0Var.f10274.put(attributeValue, file.getCanonicalFile());
                            } catch (IOException e) {
                                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e);
                            }
                        } else {
                            continue;
                        }
                    }
                }
            } else {
                m5292 = "Missing android.support.FILE_PROVIDER_PATHS meta-data";
            }
        } else {
            m5292 = f30.m5292("Couldn't find meta-data for provider with authority ", str);
        }
        jk.m6316(m5292);
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static Uri m2239(Context context, String str, File file) {
        nj0 m2241 = m2241(context, str);
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : m2241.f10274.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                if (m2240(canonicalPath).startsWith(m2240(path).concat("/")) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry == null) {
                jk.m6316(f30.m5292("Failed to find configured root that contains ", canonicalPath));
                return null;
            }
            String path2 = ((File) entry.getValue()).getPath();
            boolean endsWith = path2.endsWith("/");
            int length = path2.length();
            if (!endsWith) {
                length++;
            }
            return new Uri.Builder().scheme("content").authority(m2241.f10275).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(canonicalPath.substring(length), "/")).build();
        } catch (IOException unused) {
            vk0.m9707(file, "Failed to resolve canonical path for ");
            return null;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m2240(String str) {
        return (str.length() <= 0 || str.charAt(str.length() - 1) != '/') ? str : f30.m5277(1, 0, str);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static nj0 m2241(Context context, String str) {
        nj0 nj0Var;
        HashMap hashMap = f1023;
        synchronized (hashMap) {
            nj0Var = (nj0) hashMap.get(str);
            if (nj0Var == null) {
                try {
                    try {
                        nj0Var = m2238(context, str);
                        hashMap.put(str, nj0Var);
                    } catch (XmlPullParserException e) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                    }
                } catch (IOException e2) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                }
            }
        }
        return nj0Var;
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        String str = providerInfo.authority;
        if (str == null || str.trim().isEmpty()) {
            throw new SecurityException("Provider must have a non-empty authority");
        }
        String str2 = providerInfo.authority.split(";")[0];
        synchronized (this.f1025) {
            this.f1026 = str2;
        }
        HashMap hashMap = f1023;
        synchronized (hashMap) {
            hashMap.remove(str2);
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return m2242().m7548(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        File m7548 = m2242().m7548(uri);
        int lastIndexOf = m7548.getName().lastIndexOf(46);
        if (lastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(m7548.getName().substring(lastIndexOf + 1));
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        int i2;
        File m7548 = m2242().m7548(uri);
        if ("r".equals(str)) {
            i2 = 268435456;
        } else if ("w".equals(str) || "wt".equals(str)) {
            i2 = 738197504;
        } else if ("wa".equals(str)) {
            i2 = 704643072;
        } else if ("rw".equals(str)) {
            i2 = 939524096;
        } else {
            if (!"rwt".equals(str)) {
                jk.m6316(f30.m5292("Invalid mode: ", str));
                return null;
            }
            i2 = 1006632960;
        }
        return ParcelFileDescriptor.open(m7548, i2);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i2;
        File m7548 = m2242().m7548(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = f1024;
        }
        int length = strArr.length;
        String[] strArr3 = new String[length];
        Object[] objArr = new Object[length];
        int i3 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i3] = "_display_name";
                i2 = i3 + 1;
                objArr[i3] = queryParameter == null ? m7548.getName() : queryParameter;
            } else if ("_size".equals(str3)) {
                strArr3[i3] = "_size";
                i2 = i3 + 1;
                objArr[i3] = Long.valueOf(m7548.length());
            }
            i3 = i2;
        }
        String[] strArr4 = new String[i3];
        System.arraycopy(strArr3, 0, strArr4, 0, i3);
        Object[] objArr2 = new Object[i3];
        System.arraycopy(objArr, 0, objArr2, 0, i3);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArr2);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final nj0 m2242() {
        nj0 nj0Var;
        synchronized (this.f1025) {
            if (this.f1026 == null) {
                throw new NullPointerException("mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
            }
            nj0Var = this.f1027;
            if (nj0Var == null) {
                nj0Var = m2241(getContext(), this.f1026);
                this.f1027 = nj0Var;
            }
        }
        return nj0Var;
    }
}
