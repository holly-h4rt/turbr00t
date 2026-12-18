package acr.browser.lightning.utils;

import acr.browser.lightning.database.HistoryDatabase;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import i.f30;
import i.jk;
import i.lt2;
import i.lz2;
import i.nm;
import i.vs1;
import i.x21;
import i.zw1;
import java.io.File;
import java.io.IOException;
import java.net.IDN;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class WebUtils {
    private static final String COOKIE_DATABASE_FILE_NAME = "Cookies";
    private static final String COOKIE_DATABASE_TABLE = "cookies";
    private static final int COOKIE_DEFAULT_HTTPS_PORT = 443;
    private static final String COOKIE_HAS_CROSS_SITE_ANCESTOR_COLUMN = "has_cross_site_ancestor";
    private static final String COOKIE_HOST_KEY_COLUMN = "host_key";
    private static final String COOKIE_HTTPS_SCHEME = "https";
    private static final String COOKIE_HTTP_SCHEME = "http";
    private static final String COOKIE_LEGACY_SECURE_COLUMN = "secure";
    private static final String COOKIE_NAME_COLUMN = "name";
    private static final String COOKIE_PATH_COLUMN = "path";
    private static final String COOKIE_SECURE_COLUMN = "is_secure";
    private static final String COOKIE_SOURCE_PORT_COLUMN = "source_port";
    private static final String COOKIE_SOURCE_SCHEME_COLUMN = "source_scheme";
    private static final int COOKIE_SOURCE_SCHEME_NON_CRYPTOGRAPHIC = 1;
    private static final String COOKIE_TOP_FRAME_SITE_KEY_COLUMN = "top_frame_site_key";
    private static final String TAG = "WebUtils";
    private static final String WEBVIEW_DATA_DIRECTORY = "app_webview";
    private static volatile List<String> cachedCookieDatabasePaths;
    private static final Object COOKIE_DATABASE_CACHE_LOCK = new Object();
    private static final Map<String, Boolean> cachedCookieDatabaseSupport = new HashMap();

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class CookieDeleteRequest {
        final String host;
        final String topFrameSiteKey;

        private CookieDeleteRequest(String str, String str2) {
            this.host = str;
            this.topFrameSiteKey = str2;
        }

        public /* synthetic */ CookieDeleteRequest(String str, String str2, int i2) {
            this(str, str2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class CookieRow {
        final String hostKey;
        final String name;
        final boolean partitioned;
        final String path;
        final boolean secure;
        final int sourcePort;
        final int sourceScheme;

        private CookieRow(String str, String str2, String str3, boolean z, int i2, int i3, String str4) {
            this.hostKey = str == null ? "" : str;
            this.name = str2 == null ? "" : str2;
            this.path = (str3 == null || str3.isEmpty()) ? "/" : str3;
            this.secure = z;
            this.sourceScheme = i2;
            this.sourcePort = i3;
            this.partitioned = (str4 == null || str4.isEmpty()) ? false : true;
        }

        public /* synthetic */ CookieRow(String str, String str2, String str3, boolean z, int i2, int i3, String str4, int i4) {
            this(str, str2, str3, z, i2, i3, str4);
        }

        private String cookiePath() {
            boolean startsWith = this.path.startsWith("/");
            String str = this.path;
            return !startsWith ? f30.m5292("/", str) : str;
        }

        private String cookieScheme() {
            return this.sourceScheme == 1 ? WebUtils.COOKIE_HTTP_SCHEME : WebUtils.COOKIE_HTTPS_SCHEME;
        }

        private boolean shouldAppendPort(String str) {
            int i2 = this.sourcePort;
            if (i2 < 0 || i2 > 65535) {
                return false;
            }
            if (WebUtils.COOKIE_HTTP_SCHEME.equals(str) && this.sourcePort == 80) {
                return false;
            }
            return (WebUtils.COOKIE_HTTPS_SCHEME.equals(str) && this.sourcePort == WebUtils.COOKIE_DEFAULT_HTTPS_PORT) ? false : true;
        }

        public String cookieUrl() {
            boolean startsWith = this.hostKey.startsWith(".");
            String str = this.hostKey;
            if (startsWith) {
                str = str.substring(1);
            }
            if (str.isEmpty()) {
                return null;
            }
            String cookieScheme = cookieScheme();
            StringBuilder sb = new StringBuilder(cookieScheme);
            sb.append("://");
            if (str.indexOf(58) < 0 || str.startsWith("[") || str.endsWith("]")) {
                sb.append(str);
            } else {
                sb.append('[');
                sb.append(str);
                sb.append(']');
            }
            if (shouldAppendPort(cookieScheme)) {
                sb.append(':');
                sb.append(this.sourcePort);
            }
            sb.append(cookiePath());
            return sb.toString();
        }

        public String expiredCookie() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.name);
            sb.append("=; Expires=Thu, 01 Jan 1970 00:00:00 GMT; Max-Age=0; Path=");
            sb.append(cookiePath());
            if (this.hostKey.startsWith(".")) {
                sb.append("; Domain=");
                sb.append(this.hostKey);
            }
            if (this.secure || this.partitioned) {
                sb.append("; Secure");
            }
            if (this.partitioned) {
                sb.append("; Partitioned");
            }
            return sb.toString();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class SqlSelection {
        final String[] whereArgs;
        final String whereClause;

        private SqlSelection(String str, String[] strArr) {
            this.whereClause = str;
            this.whereArgs = strArr;
        }

        public /* synthetic */ SqlSelection(String str, String[] strArr, int i2) {
            this(str, strArr);
        }
    }

    private static List<File> cachedCookieDatabases() {
        List<String> list = cachedCookieDatabasePaths;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(it.next());
            if (!isCookieDatabaseCandidate(file)) {
                return null;
            }
            arrayList.add(file);
        }
        return arrayList;
    }

    public static void clearCache(WebView webView) {
        if (webView != null) {
            try {
                Context context = webView.getContext();
                synchronized (lz2.f9221) {
                    File m7059 = lz2.m7059(context);
                    if (lz2.f9225 != null || m7059.exists()) {
                        nm nmVar = lz2.f9225;
                        if (nmVar == null) {
                            nmVar = new nm(lz2.m7059(context));
                            lz2.f9225 = nmVar;
                        }
                        nmVar.m7552();
                    }
                }
            } catch (IOException unused) {
            }
            webView.clearCache(true);
        }
    }

    private static void clearCachedCookieDatabasePaths() {
        synchronized (COOKIE_DATABASE_CACHE_LOCK) {
            cachedCookieDatabasePaths = null;
            cachedCookieDatabaseSupport.clear();
        }
    }

    public static void clearCookies(Context context) {
        CookieManager.getInstance().removeAllCookies(null);
    }

    public static void clearHistory(Context context, HistoryDatabase historyDatabase) {
        clearHistory(context, historyDatabase, 0L, 0L);
    }

    public static void clearHistory(Context context, HistoryDatabase historyDatabase, long j, long j2) {
        historyDatabase.deleteHistory(j, j2);
        if ((j > 0 || j2 > 0) && historyDatabase.getHistoryItemsCount() > 0) {
            return;
        }
        WebViewDatabase webViewDatabase = WebViewDatabase.getInstance(context);
        webViewDatabase.clearFormData();
        webViewDatabase.clearHttpAuthUsernamePassword();
        try {
            lz2.m7087(context);
            Utils.trimCache(context, true);
        } catch (IOException unused) {
        }
    }

    public static void clearWebStorage() {
        WebStorage.getInstance().deleteAllData();
    }

    public static void clearWebStorage(String str) {
        WebStorage.getInstance().deleteOrigin(str);
    }

    private static void collectCookieDatabaseCandidates(File file, List<File> list) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            if (isCookieDatabaseCandidate(file)) {
                list.add(file);
                return;
            }
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                collectCookieDatabaseCandidates(file2, list);
            }
        }
    }

    private static Set<String> cookieColumns(SQLiteDatabase sQLiteDatabase) {
        HashSet hashSet = new HashSet();
        Cursor rawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(cookies)", null);
        try {
            int columnIndex = rawQuery.getColumnIndex(COOKIE_NAME_COLUMN);
            while (rawQuery.moveToNext()) {
                hashSet.add(rawQuery.getString(columnIndex));
            }
            return hashSet;
        } finally {
            rawQuery.close();
        }
    }

    private static CookieDeleteRequest cookieDeleteRequest(String str) {
        String str2;
        String trim = str.trim();
        if (trim.isEmpty()) {
            str2 = "Cookie deletion URL/host is empty";
        } else {
            boolean hasWebAddressScheme = hasWebAddressScheme(trim);
            if (!hasWebAddressScheme) {
                trim = "http://".concat(trim);
            }
            Uri parse = Uri.parse(trim);
            String normalizeCookieHost = normalizeCookieHost(parse.getHost());
            String scheme = parse.getScheme();
            if (!hasWebAddressScheme && parse.getPort() == COOKIE_DEFAULT_HTTPS_PORT) {
                scheme = COOKIE_HTTPS_SCHEME;
            }
            if (scheme == null || scheme.trim().isEmpty()) {
                scheme = COOKIE_HTTP_SCHEME;
            }
            String lowerCase = scheme.toLowerCase(Locale.US);
            if (COOKIE_HTTP_SCHEME.equals(lowerCase) || COOKIE_HTTPS_SCHEME.equals(lowerCase)) {
                StringBuilder m5294 = f30.m5294(lowerCase, "://");
                m5294.append(cookieTopFrameSiteHost(normalizeCookieHost));
                return new CookieDeleteRequest(normalizeCookieHost, m5294.toString(), 0);
            }
            str2 = "Cookie deletion only supports http/https URLs: ".concat(str);
        }
        jk.m6316(str2);
        return null;
    }

    private static SqlSelection cookieManagerGetCookieSelection(CookieDeleteRequest cookieDeleteRequest, Set<String> set) {
        StringBuilder sb = new StringBuilder("(");
        sb.append(cookieManagerHostMatchWhereClause());
        sb.append(')');
        ArrayList arrayList = new ArrayList();
        arrayList.add(cookieDeleteRequest.host);
        arrayList.add(cookieDeleteRequest.host);
        arrayList.add(cookieDeleteRequest.host);
        arrayList.add(cookieDeleteRequest.host);
        if (set.contains(COOKIE_TOP_FRAME_SITE_KEY_COLUMN)) {
            sb.append(" AND (top_frame_site_key = '' OR ");
            sb.append(set.contains(COOKIE_HAS_CROSS_SITE_ANCESTOR_COLUMN) ? "(top_frame_site_key = ? AND has_cross_site_ancestor = 0))" : "top_frame_site_key = ?)");
            arrayList.add(cookieDeleteRequest.topFrameSiteKey);
        }
        return new SqlSelection(sb.toString(), (String[]) arrayList.toArray(new String[0]), 0);
    }

    private static String cookieManagerHostMatchWhereClause() {
        return "host_key = ? OR (substr(host_key, 1, 1) = '.' AND (substr(host_key, 2) = ? OR (length(?) > length(host_key) AND substr(?, -length(host_key)) = host_key)))";
    }

    private static String cookieTopFrameSiteHost(String str) {
        if (str.indexOf(58) >= 0) {
            return str;
        }
        try {
            x21 x21Var = new x21(str);
            if (x21Var.m9871() <= 0) {
                return str;
            }
            if (x21Var.m9871() != 1) {
                boolean z = x21Var.m9871() > 0;
                String str2 = x21Var.f16035;
                if (!z) {
                    throw new IllegalStateException(lt2.m6878("Not under a public suffix: %s", str2));
                }
                x21Var = x21Var.m9872(x21Var.m9871() - 1);
            }
            return x21Var.f16035;
        } catch (IllegalArgumentException unused) {
            return str;
        }
    }

    private static int countCookieRows(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        Cursor rawQuery = sQLiteDatabase.rawQuery(f30.m5292("SELECT COUNT(*) FROM cookies WHERE ", str), strArr);
        try {
            if (rawQuery.moveToFirst()) {
                return rawQuery.getInt(0);
            }
            throw new SQLiteException("Could not count selected WebView cookie rows");
        } finally {
            rawQuery.close();
        }
    }

    public static int deleteCookiesForDomainFromWebViewDatabase(Context context, String str) {
        CookieDeleteRequest cookieDeleteRequest = cookieDeleteRequest(str);
        flushCookieManagerToDatabase(context);
        List<File> findCookieDatabases = findCookieDatabases(context);
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<File> it = findCookieDatabases.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                i2 += deleteCookiesMatchingCookieManagerRequest(it.next(), cookieDeleteRequest, arrayList);
            }
            expireCookieManagerRows(context, arrayList);
            String str2 = cookieDeleteRequest.host;
            return i2;
        } catch (Exception e) {
            clearCachedCookieDatabasePaths();
            try {
                expireCookieManagerRows(context, arrayList);
            } catch (Exception e2) {
                e.addSuppressed(e2);
            }
            throw e;
        }
    }

    private static int deleteCookiesMatchingCookieManagerRequest(File file, CookieDeleteRequest cookieDeleteRequest, List<CookieRow> list) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase openDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 0);
            if (!tableExists(openDatabase, COOKIE_DATABASE_TABLE)) {
                throw new SQLiteException("Missing WebView cookies table: " + file.getAbsolutePath());
            }
            Set<String> cookieColumns = cookieColumns(openDatabase);
            if (!hasCookieDeleteColumns(cookieColumns)) {
                throw new SQLiteException("Unsupported WebView cookie database schema: " + file.getAbsolutePath());
            }
            SqlSelection cookieManagerGetCookieSelection = cookieManagerGetCookieSelection(cookieDeleteRequest, cookieColumns);
            openDatabase.beginTransaction();
            List<CookieRow> matchingCookieRows = matchingCookieRows(openDatabase, cookieColumns, cookieManagerGetCookieSelection.whereClause, cookieManagerGetCookieSelection.whereArgs);
            int delete = openDatabase.delete(COOKIE_DATABASE_TABLE, cookieManagerGetCookieSelection.whereClause, cookieManagerGetCookieSelection.whereArgs);
            int countCookieRows = countCookieRows(openDatabase, cookieManagerGetCookieSelection.whereClause, cookieManagerGetCookieSelection.whereArgs);
            if (matchingCookieRows.size() == delete && countCookieRows == 0) {
                openDatabase.setTransactionSuccessful();
                list.addAll(matchingCookieRows);
                if (openDatabase.inTransaction()) {
                    openDatabase.endTransaction();
                }
                openDatabase.close();
                return delete;
            }
            throw new SQLiteException("WebView cookie delete mismatch in " + file.getAbsolutePath() + ": selected=" + matchingCookieRows.size() + ", deleted=" + delete + ", remaining=" + countCookieRows);
        } catch (Throwable th) {
            if (0 != 0) {
                if (sQLiteDatabase.inTransaction()) {
                    sQLiteDatabase.endTransaction();
                }
                sQLiteDatabase.close();
            }
            throw th;
        }
    }

    private static void expireCookieManagerRows(Context context, List<CookieRow> list) {
        if (list.isEmpty()) {
            return;
        }
        CookieManager cookieManager = CookieManager.getInstance();
        for (CookieRow cookieRow : list) {
            String cookieUrl = cookieRow.cookieUrl();
            String expiredCookie = cookieRow.expiredCookie();
            if (cookieUrl != null) {
                cookieManager.setCookie(cookieUrl, expiredCookie);
            }
        }
        flushCookieManagerToDatabase(context);
    }

    private static List<File> findCookieDatabases(Context context) {
        List<File> cachedCookieDatabases = cachedCookieDatabases();
        if (cachedCookieDatabases != null) {
            return cachedCookieDatabases;
        }
        if (cachedCookieDatabasePaths != null) {
            clearCachedCookieDatabasePaths();
        }
        File file = new File(getDataDir(context), WEBVIEW_DATA_DIRECTORY);
        ArrayList arrayList = new ArrayList();
        collectCookieDatabaseCandidates(file, arrayList);
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file2 = (File) it.next();
            if (!isSupportedCookieDatabaseCached(file2)) {
                throw new SQLiteException(f30.m5293(file2, new StringBuilder("Unsupported WebView cookie database schema: ")));
            }
            arrayList2.add(file2);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((File) it2.next()).getAbsolutePath());
        }
        cachedCookieDatabasePaths = arrayList3;
        return arrayList2;
    }

    private static void flushCookieManagerToDatabase(Context context) {
        CookieManager.getInstance().flush();
    }

    private static File getDataDir(Context context) {
        return context.getDataDir();
    }

    private static boolean hasCookieDeleteColumns(SQLiteDatabase sQLiteDatabase) {
        return hasCookieDeleteColumns(cookieColumns(sQLiteDatabase));
    }

    private static boolean hasCookieDeleteColumns(Set<String> set) {
        return set.contains(COOKIE_HOST_KEY_COLUMN) && set.contains(COOKIE_NAME_COLUMN) && set.contains(COOKIE_PATH_COLUMN);
    }

    private static boolean hasWebAddressScheme(String str) {
        return str.indexOf("://") > 0;
    }

    private static boolean isCookieDatabaseCandidate(File file) {
        if (file == null || !file.isFile() || file.length() == 0) {
            return false;
        }
        return COOKIE_DATABASE_FILE_NAME.equals(file.getName());
    }

    private static boolean isSupportedCookieDatabase(File file) {
        boolean hasCookieDeleteColumns;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1);
            if (!tableExists(sQLiteDatabase, COOKIE_DATABASE_TABLE)) {
                hasCookieDeleteColumns = false;
                if (sQLiteDatabase != null) {
                }
                return hasCookieDeleteColumns;
            }
            hasCookieDeleteColumns = hasCookieDeleteColumns(sQLiteDatabase);
        } finally {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
            }
        }
    }

    private static boolean isSupportedCookieDatabaseCached(File file) {
        boolean isSupportedCookieDatabase;
        String absolutePath = file.getAbsolutePath();
        Object obj = COOKIE_DATABASE_CACHE_LOCK;
        synchronized (obj) {
            Map<String, Boolean> map = cachedCookieDatabaseSupport;
            Boolean bool = map.get(absolutePath);
            if (bool != null) {
                isSupportedCookieDatabase = bool.booleanValue();
            } else {
                isSupportedCookieDatabase = isSupportedCookieDatabase(file);
                synchronized (obj) {
                    map.put(absolutePath, Boolean.valueOf(isSupportedCookieDatabase));
                }
            }
        }
        return isSupportedCookieDatabase;
    }

    private static List<CookieRow> matchingCookieRows(SQLiteDatabase sQLiteDatabase, Set<String> set, String str, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        String str2 = COOKIE_SECURE_COLUMN;
        if (!set.contains(COOKIE_SECURE_COLUMN)) {
            str2 = COOKIE_LEGACY_SECURE_COLUMN;
            if (!set.contains(COOKIE_LEGACY_SECURE_COLUMN)) {
                str2 = "0";
            }
        }
        String str3 = set.contains(COOKIE_SOURCE_SCHEME_COLUMN) ? COOKIE_SOURCE_SCHEME_COLUMN : "0";
        String str4 = COOKIE_SOURCE_PORT_COLUMN;
        if (!set.contains(COOKIE_SOURCE_PORT_COLUMN)) {
            str4 = "-1";
        }
        String str5 = COOKIE_TOP_FRAME_SITE_KEY_COLUMN;
        if (!set.contains(COOKIE_TOP_FRAME_SITE_KEY_COLUMN)) {
            str5 = "''";
        }
        StringBuilder m10437 = zw1.m10437("SELECT host_key, name, path, ", str2, ", ", str3, ", ");
        zw1.m10434(m10437, str4, ", ", str5, " FROM cookies WHERE ");
        Cursor rawQuery = sQLiteDatabase.rawQuery(vs1.m9757(m10437, str, " ORDER BY rowid"), strArr);
        while (rawQuery.moveToNext()) {
            try {
                arrayList.add(new CookieRow(rawQuery.getString(0), rawQuery.getString(1), rawQuery.getString(2), rawQuery.getInt(3) != 0, rawQuery.getInt(4), rawQuery.getInt(5), rawQuery.getString(6), 0));
            } finally {
                rawQuery.close();
            }
        }
        return arrayList;
    }

    private static String normalizeCookieHost(String str) {
        String trim = str == null ? "" : str.trim();
        if (trim != null && !trim.trim().isEmpty()) {
            String lowerCase = trim.trim().toLowerCase(Locale.US);
            if (lowerCase.startsWith("[") && lowerCase.endsWith("]") && lowerCase.length() > 2) {
                lowerCase = f30.m5277(1, 1, lowerCase);
            }
            while (lowerCase.startsWith(".")) {
                lowerCase = lowerCase.substring(1);
            }
            while (lowerCase.endsWith(".")) {
                lowerCase = f30.m5277(1, 0, lowerCase);
            }
            if (!lowerCase.isEmpty()) {
                if (lowerCase.indexOf(58) >= 0) {
                    return lowerCase;
                }
                try {
                    return IDN.toASCII(lowerCase).toLowerCase(Locale.US);
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException(f30.m5292("Cookie deletion URL/host is invalid: ", str), e);
                }
            }
        }
        jk.m6316("Cookie deletion URL/host does not contain a host");
        return null;
    }

    private static boolean tableExists(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = ? LIMIT 1", new String[]{str});
        try {
            return rawQuery.moveToFirst();
        } finally {
            rawQuery.close();
        }
    }
}
