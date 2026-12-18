package i;

import acr.browser.lightning.view.BookmarksWriter;
import acr.browser.lightning.view.LightningView;
import android.content.ContentValues;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Base64;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.Resource;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.UserScriptLog;
import idm.internet.download.manager.userscript.UserScriptWebsiteSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k13 extends SQLiteOpenHelper implements yw0 {

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static volatile k13 f8105;
    public final ArrayDeque O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ConcurrentHashMap f8106;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ConcurrentHashMap f8107;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ConcurrentHashMap f8108;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f8109;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ConcurrentHashMap f8110;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ConcurrentHashMap f8111;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ConcurrentHashMap f8112;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final SharedPreferences f8113;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final LinkedHashMap f8114;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public boolean f8115;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final AtomicBoolean f8116;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final AtomicBoolean f8117;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public volatile List f8118;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final AtomicBoolean f8119;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final CountDownLatch f8120;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public volatile Exception f8121;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Object f8122;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Object f8123;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Object f8124;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final HashSet f8125;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f8126;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final LinkedHashSet f8127;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f8128;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public volatile String[] f8129;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final AtomicLong f8130;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static final String[] f8104 = {"url", "sha256Hash", "hashRequirement"};

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static final Set f8103 = Collections.singleton(UserScript.RUN_AT_CONTEXT_MENU);

    public k13(Context context) {
        super(context, "userscripts.db", (SQLiteDatabase.CursorFactory) null, 3);
        this.f8107 = new ConcurrentHashMap();
        this.f8108 = new ConcurrentHashMap();
        this.f8130 = new AtomicLong();
        this.f8124 = new Object();
        this.f8122 = new Object();
        this.f8123 = new Object();
        this.f8127 = new LinkedHashSet();
        this.f8125 = new HashSet();
        this.O = new ArrayDeque();
        this.f8119 = new AtomicBoolean(false);
        this.f8116 = new AtomicBoolean();
        this.f8117 = new AtomicBoolean(false);
        this.f8120 = new CountDownLatch(1);
        this.f8114 = new LinkedHashMap();
        this.f8109 = context;
        this.f8110 = new ConcurrentHashMap();
        this.f8112 = new ConcurrentHashMap();
        this.f8111 = new ConcurrentHashMap();
        this.f8106 = new ConcurrentHashMap();
        this.f8113 = (context == null ? d43.f4112 : context).getSharedPreferences("userscript_data_prefs.xml", 0);
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static String m6386(String str, ArrayList arrayList, String str2, boolean z) {
        String str3;
        String str4;
        StringBuilder sb = new StringBuilder("window.__idmRunUserscriptAt(");
        sb.append(JSONObject.quote(str));
        sb.append(",__idmScriptToken,function(__idmScriptContext){\n");
        Pattern pattern = p13.f11462;
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList("GM", "GM_info", "GM_getResourceURL", "addEventListener", "removeEventListener", "closex", "focusx", "addEventListenerx", "removeEventListenerx"));
        for (n13 n13Var : p13.f11468) {
            if ("GM".equals(n13Var.f9964)) {
                linkedHashSet.add("GM_" + n13Var.f9963.split("\\.")[0]);
            }
        }
        String join = TextUtils.join(",", new ArrayList(linkedHashSet));
        sb.append("const {");
        sb.append(join);
        sb.append("}=__idmScriptContext;\ntry {\n");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("\n");
        }
        if (z) {
            str3 = "__idmScriptContext.__idmWatchAsync((async function() {\n";
            str4 = "\n})());\n";
        } else {
            str3 = "(function() {\n";
            str4 = "\n})();\n";
        }
        vs1.m9756(sb, str3, str2, str4);
        sb.append("} catch(e) {\n__idmScriptContext.__idmReportError(e);\n}\n__idmScriptContext.__idmScriptExecuted();\n});");
        return sb.toString();
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static TreeSet m6387(Set set, Collection collection, Collection collection2) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        treeSet.addAll(set);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!collection2.contains(str)) {
                treeSet.remove(str);
            }
        }
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!collection.contains(str2)) {
                treeSet.add(str2);
            }
        }
        return treeSet;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static void m6388(UserScript userScript, Collection collection, Collection collection2, Collection collection3, Collection collection4, Collection collection5, Collection collection6) {
        TreeSet m6387 = m6387(userScript.getAllowedHosts(), collection, collection2);
        TreeSet m63872 = m6387(userScript.getDeniedHosts(), collection3, collection4);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!collection.contains(str)) {
                m63872.remove(str);
            }
        }
        Iterator it2 = collection4.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!collection3.contains(str2)) {
                m6387.remove(str2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str3 : userScript.getBlockedHosts()) {
            if (collection6.contains(str3) || !collection5.contains(str3)) {
                if (!m6387.contains(str3) && !m63872.contains(str3)) {
                    arrayList.add(str3);
                }
            }
        }
        userScript.setAllowedHosts(m6387);
        userScript.setDeniedHosts(m63872);
        userScript.setBlockedHosts(arrayList);
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public static k13 m6389(Context context) {
        if (f8105 == null) {
            synchronized (k13.class) {
                if (f8105 == null) {
                    f8105 = new k13(context.getApplicationContext());
                }
            }
        }
        return f8105;
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public static long m6390(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, String[] strArr2) {
        String str2;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (i2 > 0) {
                sb.append(" AND ");
            }
            if (strArr2[i2] == null) {
                sb.append(strArr[i2]);
                str2 = " IS NULL";
            } else {
                sb.append(strArr[i2]);
                str2 = "=?";
            }
            sb.append(str2);
        }
        int i3 = 0;
        for (String str3 : strArr2) {
            if (str3 != null) {
                i3++;
            }
        }
        String[] strArr3 = new String[i3];
        int i4 = 0;
        for (String str4 : strArr2) {
            if (str4 != null) {
                strArr3[i4] = str4;
                i4++;
            }
        }
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.query(str, new String[]{"id"}, sb.toString(), strArr3, null, null, null, HomeTabInfo.ALL_FRAG_POS);
            return (cursor == null || !cursor.moveToFirst()) ? -1L : cursor.getLong(0);
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public static boolean m6391(SQLiteDatabase sQLiteDatabase, boolean z) {
        boolean z2;
        boolean z3;
        if (z) {
            try {
                try {
                    sQLiteDatabase.setTransactionSuccessful();
                    z3 = true;
                } catch (RuntimeException unused) {
                    z2 = false;
                    z3 = false;
                }
            } catch (RuntimeException unused2) {
                sQLiteDatabase.endTransaction();
                z2 = true;
                z3 = false;
            } catch (Throwable th) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (RuntimeException unused3) {
                }
                throw th;
            }
        } else {
            z3 = false;
        }
        try {
            sQLiteDatabase.endTransaction();
            z2 = true;
        } catch (RuntimeException unused4) {
            z2 = false;
        }
        return z3 && z2;
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static Resource m6392(MatrixCursor matrixCursor) {
        Resource resource = new Resource();
        resource.setId(matrixCursor.getLong(matrixCursor.getColumnIndexOrThrow("id")));
        resource.setUrl(matrixCursor.getString(matrixCursor.getColumnIndexOrThrow("url")));
        resource.setContent(matrixCursor.getString(matrixCursor.getColumnIndexOrThrow("content")));
        resource.setContentType(matrixCursor.getString(matrixCursor.getColumnIndexOrThrow("content_type")));
        resource.setSha256Hash(matrixCursor.getString(matrixCursor.getColumnIndexOrThrow("sha256Hash")));
        resource.setMd5Hash(matrixCursor.getString(matrixCursor.getColumnIndexOrThrow("md5Hash")));
        resource.setSha1Hash(matrixCursor.getString(matrixCursor.getColumnIndexOrThrow("sha1Hash")));
        resource.setSha384Hash(matrixCursor.getString(matrixCursor.getColumnIndexOrThrow("sha384Hash")));
        resource.setSha512Hash(matrixCursor.getString(matrixCursor.getColumnIndexOrThrow("sha512Hash")));
        int columnIndex = matrixCursor.getColumnIndex("hashRequirement");
        if (columnIndex != -1) {
            resource.setHashRequirement(matrixCursor.getString(columnIndex));
        }
        int columnIndex2 = matrixCursor.getColumnIndex("hashMismatch");
        if (columnIndex2 != -1) {
            resource.setHashMismatch(matrixCursor.getInt(columnIndex2) == 1);
        }
        return resource;
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static UserScriptLog m6393(Cursor cursor) {
        UserScriptLog userScriptLog = new UserScriptLog();
        userScriptLog.setId(cursor.getLong(cursor.getColumnIndexOrThrow("id")));
        userScriptLog.setScriptId(cursor.getString(cursor.getColumnIndexOrThrow("script_id")));
        userScriptLog.setScriptName(cursor.getString(cursor.getColumnIndexOrThrow("script_name")));
        userScriptLog.setLevel(cursor.getString(cursor.getColumnIndexOrThrow("level")));
        userScriptLog.setMethod(cursor.getString(cursor.getColumnIndexOrThrow("method")));
        userScriptLog.setMessage(cursor.getString(cursor.getColumnIndexOrThrow("message")));
        userScriptLog.setUrl(cursor.getString(cursor.getColumnIndexOrThrow("url")));
        userScriptLog.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow("timestamp")));
        int columnIndex = cursor.getColumnIndex("permission_denied");
        if (columnIndex != -1) {
            userScriptLog.setPermissionDenied(cursor.getInt(columnIndex) == 1);
        }
        return userScriptLog;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static UserScript m6394(Cursor cursor) {
        UserScript userScript;
        if (!(cursor instanceof j13) || (userScript = (UserScript) ((j13) cursor).f7513.set(((AbstractCursor) cursor).getPosition(), null)) == null) {
            userScript = new UserScript();
            userScript.setId(cursor.getLong(cursor.getColumnIndexOrThrow("id")));
            userScript.setScriptId(cursor.getString(cursor.getColumnIndexOrThrow("script_id")));
            userScript.setUsVersion(cursor.getInt(cursor.getColumnIndexOrThrow("us_version")));
            String string = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            if (!TextUtils.isEmpty(string)) {
                try {
                    userScript.setNameLocales((Map) d43.f4186.O(string, new yv2().getType()));
                } catch (Exception unused) {
                    userScript.setName(string);
                }
            }
            userScript.setNamespace(cursor.getString(cursor.getColumnIndexOrThrow("namespace")));
            userScript.setVersion(cursor.getString(cursor.getColumnIndexOrThrow("version")));
            String string2 = cursor.getString(cursor.getColumnIndexOrThrow("description"));
            if (!TextUtils.isEmpty(string2)) {
                try {
                    userScript.setDescriptionLocales((Map) d43.f4186.O(string2, new yv2().getType()));
                } catch (Exception unused2) {
                    userScript.setDescription(string2);
                }
            }
            userScript.setAuthor(cursor.getString(cursor.getColumnIndexOrThrow("author")));
            userScript.setCopyright(cursor.getString(cursor.getColumnIndexOrThrow("copyright")));
            userScript.setHomepage(cursor.getString(cursor.getColumnIndexOrThrow("homepage")));
            userScript.setIcon(cursor.getString(cursor.getColumnIndexOrThrow("icon")));
            userScript.setIcon64X64(cursor.getString(cursor.getColumnIndexOrThrow("icon64X64")));
            userScript.setUpdateUrl(cursor.getString(cursor.getColumnIndexOrThrow("update_url")));
            userScript.setDownloadUrl(cursor.getString(cursor.getColumnIndexOrThrow("download_url")));
            userScript.setSupportUrl(cursor.getString(cursor.getColumnIndexOrThrow("support_url")));
            userScript.setRunAt(cursor.getString(cursor.getColumnIndexOrThrow("run_at")));
            userScript.setRunIn(cursor.getString(cursor.getColumnIndexOrThrow("run_in")));
            userScript.setSourceUrl(cursor.getString(cursor.getColumnIndexOrThrow("source_url")));
            userScript.setContent(cursor.getString(cursor.getColumnIndexOrThrow("content")));
            if (userScript.getContent() == null) {
                throw new IllegalArgumentException("Missing code in userscript row " + userScript.getId());
            }
            boolean z = false;
            userScript.setEnabled(cursor.getInt(cursor.getColumnIndexOrThrow("enabled")) == 1);
            userScript.setCreatedAt(cursor.getLong(cursor.getColumnIndexOrThrow("created_at")));
            userScript.setUpdatedAt(cursor.getLong(cursor.getColumnIndexOrThrow("updated_at")));
            userScript.setLastExecutedAt(cursor.getLong(cursor.getColumnIndexOrThrow("last_executed_at")));
            userScript.setExecutionCount(cursor.getInt(cursor.getColumnIndexOrThrow("execution_count")));
            userScript.setLastError(cursor.getString(cursor.getColumnIndexOrThrow("last_error")));
            userScript.setSourceContentHash(cursor.getString(cursor.getColumnIndexOrThrow("source_content_hash")));
            userScript.setScriptHash(cursor.getString(cursor.getColumnIndexOrThrow("script_hash")));
            try {
                String string3 = cursor.getString(cursor.getColumnIndexOrThrow("matches"));
                if (!TextUtils.isEmpty(string3)) {
                    userScript.setMatches((List) d43.f4186.O(string3, new yv2().getType()));
                }
                String string4 = cursor.getString(cursor.getColumnIndexOrThrow("excludes"));
                if (!TextUtils.isEmpty(string4)) {
                    userScript.setExcludes((List) d43.f4186.O(string4, new yv2().getType()));
                }
                String string5 = cursor.getString(cursor.getColumnIndexOrThrow("includes"));
                if (!TextUtils.isEmpty(string5)) {
                    userScript.setIncludes((List) d43.f4186.O(string5, new yv2().getType()));
                }
                String string6 = cursor.getString(cursor.getColumnIndexOrThrow("exclude_matches"));
                if (!TextUtils.isEmpty(string6)) {
                    userScript.setExcludeMatches((List) d43.f4186.O(string6, new yv2().getType()));
                }
                String string7 = cursor.getString(cursor.getColumnIndexOrThrow("grants"));
                if (!TextUtils.isEmpty(string7)) {
                    userScript.setGrants((Set) d43.f4186.O(string7, new yv2().getType()));
                }
                String string8 = cursor.getString(cursor.getColumnIndexOrThrow("resources"));
                if (!TextUtils.isEmpty(string8)) {
                    userScript.setResources((Map) d43.f4186.O(string8, new yv2().getType()));
                }
                String string9 = cursor.getString(cursor.getColumnIndexOrThrow("requires"));
                if (!TextUtils.isEmpty(string9)) {
                    userScript.setRequires((List) d43.f4186.O(string9, new yv2().getType()));
                }
                String string10 = cursor.getString(cursor.getColumnIndexOrThrow("connect_urls"));
                if (!TextUtils.isEmpty(string10)) {
                    userScript.setConnectUrls((List) d43.f4186.O(string10, new yv2().getType()));
                }
                String string11 = cursor.getString(cursor.getColumnIndexOrThrow("antifeatures"));
                if (!TextUtils.isEmpty(string11)) {
                    try {
                        try {
                            userScript.setAntiFeaturesLocales((Map) d43.f4186.O(string11, new yv2().getType()));
                        } catch (Exception e) {
                            throw new IllegalArgumentException("Invalid antifeatures in userscript row " + userScript.getId(), e);
                        }
                    } catch (Exception unused3) {
                        userScript.setAntiFeatures((Map) d43.f4186.O(string11, new yv2().getType()));
                    }
                }
                userScript.setLicense(cursor.getString(cursor.getColumnIndexOrThrow("license")));
                String string12 = cursor.getString(cursor.getColumnIndexOrThrow("tags"));
                if (!TextUtils.isEmpty(string12)) {
                    userScript.setTags((List) d43.f4186.O(string12, new yv2().getType()));
                }
                userScript.setNoFrames(cursor.getInt(cursor.getColumnIndexOrThrow("no_frames")) == 1);
                String string13 = cursor.getString(cursor.getColumnIndexOrThrow("granted_permissions"));
                if (!TextUtils.isEmpty(string13)) {
                    userScript.setGrantedPermissions((Set) d43.f4186.O(string13, new yv2().getType()));
                }
                String string14 = cursor.getString(cursor.getColumnIndexOrThrow("methods_used"));
                if (!TextUtils.isEmpty(string14)) {
                    try {
                        userScript.setMethodsUsed((Set) d43.f4186.O(string14, new yv2().getType()));
                    } catch (Exception e2) {
                        throw new IllegalArgumentException("Invalid methods in userscript row " + userScript.getId(), e2);
                    }
                }
                int columnIndex = cursor.getColumnIndex("allow_download_without_confirmation");
                if (columnIndex != -1) {
                    userScript.setAllowDownloadWithoutConfirmation(cursor.getInt(columnIndex) == 1);
                }
                int columnIndex2 = cursor.getColumnIndex("show_toast_when_downloading");
                if (columnIndex2 != -1) {
                    userScript.setShowToastWhenDownloading(cursor.getInt(columnIndex2) == 1);
                }
                userScript.setAllowedHosts(m6402(cursor, "allowed_hosts"));
                userScript.setDeniedHosts(m6402(cursor, "denied_hosts"));
                userScript.setBlockedHosts(m6402(cursor, "blocked_hosts"));
                int columnIndex3 = cursor.getColumnIndex("idm_unreadable_row");
                if (columnIndex3 != -1 && cursor.getLong(columnIndex3) == 1) {
                    z = true;
                }
                userScript.setUnreadable(z);
            } catch (Exception e3) {
                if (e3 instanceof f13) {
                    throw ((f13) e3);
                }
                throw new IllegalArgumentException("Invalid metadata in userscript row " + userScript.getId(), e3);
            }
        }
        return userScript;
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static UserScriptWebsiteSource m6395(Cursor cursor) {
        return new UserScriptWebsiteSource(cursor.getLong(cursor.getColumnIndexOrThrow("id")), cursor.getString(cursor.getColumnIndexOrThrow(BookmarksWriter.TITLE)), cursor.getString(cursor.getColumnIndexOrThrow("url")));
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static Resource m6396(Resource resource) {
        return new Resource(resource.getId(), null, null, resource.getUrl(), resource.getContent(), resource.getContentType(), resource.getSha256Hash(), resource.getMd5Hash(), resource.getSha1Hash(), resource.getSha384Hash(), resource.getSha512Hash(), resource.isHashMismatch(), resource.getHashRequirement());
    }

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public static boolean m6397(UserScript userScript) {
        if (userScript == null || TextUtils.isEmpty(userScript.getScriptId()) || userScript.getName() == null || userScript.getContent() == null) {
            return false;
        }
        for (Resource resource : userScript.getTempResourceList()) {
            if (resource == null || TextUtils.isEmpty(resource.getUrl())) {
                return false;
            }
            if (!UserScript.RESOURCE_TYPE_REQUIRE.equals(resource.getType()) && !UserScript.RESOURCE_TYPE_RESOURCE.equals(resource.getType())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public static String m6398(int i2, String str) {
        if (str == null || str.length() <= i2) {
            return str;
        }
        int i3 = i2 - 1;
        if (Character.isHighSurrogate(str.charAt(i3))) {
            i2 = i3;
        }
        return str.substring(0, i2).concat("...");
    }

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public static long m6399(SQLiteDatabase sQLiteDatabase, ContentValues contentValues, String[] strArr, String[] strArr2) {
        long m6390 = m6390(sQLiteDatabase, "userscripts", strArr, strArr2);
        if (m6390 == -1) {
            return sQLiteDatabase.insertWithOnConflict("userscripts", null, contentValues, 5);
        }
        contentValues.remove("id");
        sQLiteDatabase.update("userscripts", contentValues, "id=?", new String[]{String.valueOf(m6390)});
        return m6390;
    }

    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    public static Object[] m6400(SQLiteDatabase sQLiteDatabase, String str, long j, i13 i13Var) {
        long j2 = j;
        String[] strArr = i13Var.f6970;
        boolean[] zArr = i13Var.f6969;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String m6404 = m6404(strArr[i3]);
            if (zArr[i3]) {
                StringBuilder m9758 = vs1.m9758("length(CAST(", m6404, " AS BLOB)) AS ");
                m9758.append(m6404("idm_length_" + i3));
                m6404 = m9758.toString();
            }
            strArr2[i3] = m6404;
        }
        Cursor query = sQLiteDatabase.query(str, strArr2, "rowid=?", new String[]{String.valueOf(j2)}, null, null, null);
        try {
            Object[] objArr = null;
            if (!query.moveToFirst()) {
                query.close();
                return null;
            }
            long[] jArr = new long[strArr.length];
            long j3 = 0;
            long j4 = 0;
            int i4 = 0;
            while (i4 < strArr.length) {
                if (zArr[i4]) {
                    if (query.isNull(i4)) {
                        jArr[i4] = -1;
                    } else {
                        long j5 = query.getLong(i4);
                        if (j5 < j3 || j4 > Long.MAX_VALUE - j5) {
                            throw new IllegalArgumentException("Invalid TEXT length in " + str + " row " + j2);
                        }
                        jArr[i4] = j5;
                        j4 += j5;
                        if (j4 > 67108864) {
                            throw new IllegalArgumentException("Stored TEXT budget exceeded in " + str + " row " + j2);
                        }
                    }
                }
                i4++;
                j3 = 0;
            }
            if (j4 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                Object[] objArr2 = new Object[strArr.length];
                while (i2 < strArr.length) {
                    objArr2[i2] = zArr[i2] ? m6403(sQLiteDatabase, str, strArr[i2], j2, jArr[i2]) : m6405(query, i2);
                    i2++;
                    j2 = j;
                }
                query.close();
                return objArr2;
            }
            query = sQLiteDatabase.query(str, strArr, "rowid=?", new String[]{String.valueOf(j2)}, null, null, null);
            try {
                if (query.moveToFirst()) {
                    int length2 = strArr.length;
                    objArr = new Object[length2];
                    while (i2 < length2) {
                        objArr[i2] = m6405(query, i2);
                        i2++;
                    }
                }
                query.close();
                query.close();
                return objArr;
            } finally {
                if (query == null) {
                    throw th;
                }
                try {
                    query.close();
                    throw th;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
        } catch (Throwable th2) {
            if (query != null) {
                try {
                    query.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }
    }

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public static ArrayList m6401(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        Cursor query = sQLiteDatabase.query(str, new String[]{"rowid"}, null, null, null, null, str2);
        while (query.moveToNext()) {
            try {
                arrayList.add(Long.valueOf(query.getLong(0)));
            } catch (Throwable th) {
                if (query == null) {
                    throw th;
                }
                try {
                    query.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        query.close();
        return arrayList;
    }

    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    public static List m6402(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        String string = columnIndex < 0 ? null : cursor.getString(columnIndex);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return (List) d43.f4186.O(string, new u03().getType());
        } catch (RuntimeException e) {
            throw new IllegalArgumentException(f30.m5288("Invalid ", str, " in a userscript row"), e);
        }
    }

    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    public static String m6403(SQLiteDatabase sQLiteDatabase, String str, String str2, long j, long j2) {
        if (j2 < 0) {
            return null;
        }
        if (j2 > 67108864) {
            throw new IllegalArgumentException("Stored TEXT budget exceeded in " + str + " row " + j);
        }
        if (j2 == 0) {
            return "";
        }
        int i2 = (int) j2;
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i2 - i3;
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT substr(CAST(" + m6404(str2) + " AS BLOB), ?, ?) FROM " + m6404(str) + " WHERE rowid=?", new String[]{String.valueOf(i3 + 1), String.valueOf(Math.min(262144, i4)), String.valueOf(j)});
            try {
                if (!rawQuery.moveToFirst() || rawQuery.isNull(0)) {
                    throw new IllegalArgumentException("Missing TEXT chunk in " + str + " row " + j);
                }
                byte[] blob = rawQuery.getBlob(0);
                if (blob.length == 0 || blob.length > i4) {
                    throw new IllegalArgumentException("Invalid TEXT chunk in " + str + " row " + j);
                }
                System.arraycopy(blob, 0, bArr, i3, blob.length);
                i3 += blob.length;
                rawQuery.close();
            } finally {
            }
        }
        try {
            CharsetDecoder newDecoder = StandardCharsets.UTF_8.newDecoder();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
            return newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr)).toString();
        } catch (CharacterCodingException e) {
            throw new IllegalArgumentException("Invalid UTF-8 in " + str + " row " + j, e);
        }
    }

    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    public static String m6404(String str) {
        return "\"" + str.replace("\"", "\"\"") + '\"';
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [byte[], java.io.Serializable] */
    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public static Serializable m6405(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type != 0) {
            return type != 1 ? type != 2 ? type != 4 ? cursor.getString(i2) : cursor.getBlob(i2) : Double.valueOf(cursor.getDouble(i2)) : Long.valueOf(cursor.getLong(i2));
        }
        return null;
    }

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public static String m6406(long j, SQLiteDatabase sQLiteDatabase) {
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT length(CAST(" + m6404("script_id") + " AS BLOB)) FROM " + m6404("script_resources") + " WHERE rowid=?", new String[]{String.valueOf(j)});
        try {
            if (!rawQuery.moveToFirst() || rawQuery.isNull(0)) {
                throw new IllegalArgumentException("Missing script_id in script_resources row " + j);
            }
            String m6403 = m6403(sQLiteDatabase, "script_resources", "script_id", j, rawQuery.getLong(0));
            if (m6403 != null) {
                rawQuery.close();
                return m6403;
            }
            throw new IllegalArgumentException("Missing script_id in script_resources row " + j);
        } catch (Throwable th) {
            if (rawQuery == null) {
                throw th;
            }
            try {
                rawQuery.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public static void m6407(ConcurrentHashMap concurrentHashMap, HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getValue() == null) {
                concurrentHashMap.remove(entry.getKey());
            } else {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
    }

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public static void m6408(i13 i13Var, Object[] objArr, String str, Object obj) {
        Integer num = (Integer) i13Var.f6971.get(str);
        if (num != null) {
            objArr[num.intValue()] = obj;
        }
    }

    /* renamed from: ۦۜۨ, reason: contains not printable characters */
    public static ContentValues m6409(Resource resource) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", resource.getUrl());
        contentValues.put("content", resource.getContent());
        contentValues.put("content_type", resource.getContentType());
        contentValues.put("sha256Hash", resource.getSha256Hash());
        contentValues.put("md5Hash", resource.getMd5Hash());
        contentValues.put("sha1Hash", resource.getSha1Hash());
        contentValues.put("sha384Hash", resource.getSha384Hash());
        contentValues.put("sha512Hash", resource.getSha512Hash());
        String hashRequirement = resource.getHashRequirement();
        if (hashRequirement == null) {
            hashRequirement = "";
        }
        contentValues.put("hashRequirement", hashRequirement);
        contentValues.put("hashMismatch", Integer.valueOf(resource.isHashMismatch() ? 1 : 0));
        return contentValues;
    }

    /* renamed from: ۦۜ۫, reason: contains not printable characters */
    public static ContentValues m6410(UserScript userScript) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("script_id", userScript.getScriptId());
        contentValues.put("us_version", Integer.valueOf(userScript.getUsVersion()));
        y92 y92Var = d43.f4186;
        contentValues.put("name", y92Var.m10100(userScript.getNameLocales()));
        contentValues.put("namespace", userScript.getNamespace());
        contentValues.put("version", userScript.getVersion());
        contentValues.put("description", y92Var.m10100(userScript.getDescriptionLocales()));
        contentValues.put("author", userScript.getAuthor());
        contentValues.put("copyright", userScript.getCopyright());
        contentValues.put("homepage", userScript.getHomepage());
        contentValues.put("icon", userScript.getIcon());
        contentValues.put("icon64X64", userScript.getIcon64X64());
        contentValues.put("update_url", userScript.getUpdateUrl());
        contentValues.put("download_url", userScript.getDownloadUrl());
        contentValues.put("support_url", userScript.getSupportUrl());
        contentValues.put("run_at", userScript.getRunAt());
        contentValues.put("run_in", userScript.getRunIn());
        contentValues.put("source_url", userScript.getSourceUrl());
        contentValues.put("content", userScript.getContent());
        contentValues.put("enabled", Integer.valueOf(userScript.isEnabled() ? 1 : 0));
        contentValues.put("created_at", Long.valueOf(userScript.getCreatedAt()));
        contentValues.put("updated_at", Long.valueOf(userScript.getUpdatedAt()));
        contentValues.put("last_executed_at", Long.valueOf(userScript.getLastExecutedAt()));
        contentValues.put("execution_count", Integer.valueOf(userScript.getExecutionCount()));
        contentValues.put("last_error", userScript.getLastError());
        contentValues.put("source_content_hash", userScript.getSourceContentHash());
        contentValues.put("script_hash", userScript.getScriptHash());
        contentValues.put("matches", y92Var.m10100(userScript.getMatches()));
        contentValues.put("excludes", y92Var.m10100(userScript.getExcludes()));
        contentValues.put("includes", y92Var.m10100(userScript.getIncludes()));
        contentValues.put("exclude_matches", y92Var.m10100(userScript.getExcludeMatches()));
        contentValues.put("grants", y92Var.m10100(userScript.getGrants()));
        contentValues.put("resources", y92Var.m10100(userScript.getResources()));
        contentValues.put("requires", y92Var.m10100(userScript.getRequires()));
        contentValues.put("connect_urls", y92Var.m10100(userScript.getConnectUrls()));
        contentValues.put("antifeatures", y92Var.m10100(userScript.getAntiFeaturesLocales()));
        contentValues.put("license", userScript.getLicense());
        contentValues.put("tags", y92Var.m10100(userScript.getTags()));
        contentValues.put("no_frames", Integer.valueOf(userScript.isNoFrames() ? 1 : 0));
        contentValues.put("granted_permissions", y92Var.m10100(userScript.getGrantedPermissions()));
        contentValues.put("allow_download_without_confirmation", Integer.valueOf(userScript.isAllowDownloadWithoutConfirmation() ? 1 : 0));
        contentValues.put("show_toast_when_downloading", Integer.valueOf(userScript.isShowToastWhenDownloading() ? 1 : 0));
        contentValues.put("allowed_hosts", y92Var.m10100(userScript.getAllowedHosts()));
        contentValues.put("denied_hosts", y92Var.m10100(userScript.getDeniedHosts()));
        contentValues.put("blocked_hosts", y92Var.m10100(userScript.getBlockedHosts()));
        if (userScript.getMethodsUsed() == null || userScript.getMethodsUsed().isEmpty()) {
            contentValues.putNull("methods_used");
        } else {
            contentValues.put("methods_used", y92Var.m10100(userScript.getMethodsUsed()));
        }
        return contentValues;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE userscripts (id INTEGER PRIMARY KEY AUTOINCREMENT, script_id TEXT UNIQUE NOT NULL, us_version INTEGER DEFAULT 1, name TEXT NOT NULL, namespace TEXT, version TEXT, description TEXT, author TEXT, copyright TEXT, homepage TEXT, icon TEXT, icon64X64 TEXT, update_url TEXT, download_url TEXT, support_url TEXT, run_at TEXT, run_in TEXT, source_url TEXT, content TEXT NOT NULL, enabled INTEGER DEFAULT 1, created_at INTEGER, updated_at INTEGER, last_executed_at INTEGER, matches TEXT, excludes TEXT, includes TEXT, exclude_matches TEXT, grants TEXT, resources TEXT, requires TEXT, connect_urls TEXT, execution_count INTEGER DEFAULT 0, last_error TEXT, source_content_hash TEXT, script_hash TEXT, antifeatures TEXT, license TEXT, tags TEXT, no_frames INTEGER DEFAULT 0, granted_permissions TEXT, methods_used TEXT, allow_download_without_confirmation INTEGER DEFAULT 0, show_toast_when_downloading INTEGER DEFAULT 1, allowed_hosts TEXT, denied_hosts TEXT, blocked_hosts TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE userscript_logs (id INTEGER PRIMARY KEY AUTOINCREMENT, script_id TEXT, script_name TEXT, level TEXT, method TEXT, message TEXT, url TEXT, timestamp INTEGER, permission_denied INTEGER DEFAULT 0)");
        sQLiteDatabase.execSQL("CREATE TABLE userscript_resources (id INTEGER PRIMARY KEY AUTOINCREMENT, url TEXT NOT NULL, content TEXT, content_type TEXT, sha256Hash TEXT, md5Hash TEXT, sha1Hash TEXT, sha384Hash TEXT, sha512Hash TEXT, hashRequirement TEXT NOT NULL DEFAULT '', hashMismatch INTEGER DEFAULT 0, UNIQUE(url, sha256Hash, hashRequirement))");
        sQLiteDatabase.execSQL("CREATE TABLE script_resources (script_id TEXT NOT NULL, resource_id INTEGER NOT NULL, name TEXT NOT NULL, type TEXT NOT NULL, position INTEGER NOT NULL DEFAULT 0, UNIQUE(script_id, name, type))");
        sQLiteDatabase.execSQL("CREATE TABLE userscript_website_sources (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL COLLATE NOCASE UNIQUE, url TEXT NOT NULL COLLATE NOCASE UNIQUE)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_scripts_enabled ON userscripts(enabled)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_logs_script_id ON userscript_logs(script_id)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_logs_timestamp ON userscript_logs(timestamp)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_resources_url ON userscript_resources(url)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_resources_sha256 ON userscript_resources(sha256Hash)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_resources_md5 ON userscript_resources(md5Hash)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_sr_script_id ON script_resources(script_id)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_sr_resource_id ON script_resources(resource_id)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_sr_script_order ON script_resources(script_id, position)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_userscript_website_sources_title ON userscript_website_sources(title)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_userscript_website_sources_url ON userscript_website_sources(url)");
        sQLiteDatabase.execSQL("CREATE TABLE userscript_log_maintenance (id INTEGER PRIMARY KEY CHECK(id=1), max_size_mb INTEGER NOT NULL CHECK(max_size_mb>0), last_check_ms INTEGER NOT NULL DEFAULT 0, last_cleanup_ms INTEGER NOT NULL DEFAULT 0)");
        sQLiteDatabase.execSQL("INSERT INTO userscript_log_maintenance(id,max_size_mb) VALUES(1,?)", new Object[]{100});
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (i2 < 2) {
            sQLiteDatabase.execSQL("CREATE TABLE userscript_log_maintenance (id INTEGER PRIMARY KEY CHECK(id=1), max_size_mb INTEGER NOT NULL CHECK(max_size_mb>0), last_check_ms INTEGER NOT NULL DEFAULT 0, last_cleanup_ms INTEGER NOT NULL DEFAULT 0)");
            sQLiteDatabase.execSQL("INSERT INTO userscript_log_maintenance(id,max_size_mb) VALUES(1,?)", new Object[]{100});
        }
        if (i2 < 3) {
            HashSet hashSet = new HashSet();
            Cursor rawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(userscripts)", null);
            try {
                int columnIndexOrThrow = rawQuery.getColumnIndexOrThrow("name");
                while (rawQuery.moveToNext()) {
                    hashSet.add(rawQuery.getString(columnIndexOrThrow));
                }
                rawQuery.close();
                String[] strArr = {"allowed_hosts", "denied_hosts", "blocked_hosts"};
                for (int i4 = 0; i4 < 3; i4++) {
                    String str = strArr[i4];
                    if (!hashSet.contains(str)) {
                        sQLiteDatabase.execSQL("ALTER TABLE userscripts ADD COLUMN " + str + " TEXT");
                    }
                }
            } catch (Throwable th) {
                if (rawQuery != null) {
                    try {
                        rawQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m6411(String str, String str2) {
        String m6908 = lt2.m6908(str2);
        if (TextUtils.isEmpty(str) || m6908 == null) {
            return;
        }
        synchronized (this.f8122) {
            UserScript userScript = (UserScript) this.f8110.get(str);
            if (userScript != null && userScript.getId() > 0) {
                TreeSet treeSet = new TreeSet(userScript.getAllowedHosts());
                treeSet.add(m6908);
                TreeSet treeSet2 = new TreeSet(userScript.getDeniedHosts());
                treeSet2.remove(m6908);
                ArrayList arrayList = new ArrayList(userScript.getBlockedHosts());
                arrayList.remove(m6908);
                userScript.setAllowedHosts(treeSet);
                userScript.setDeniedHosts(treeSet2);
                userScript.setBlockedHosts(arrayList);
                userScript.incrementHostPolicyRevision();
                m6430(userScript);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2 A[Catch: Exception -> 0x00e8, all -> 0x00ee, TryCatch #3 {Exception -> 0x00e8, blocks: (B:16:0x0029, B:18:0x0038, B:20:0x0048, B:21:0x0053, B:22:0x005b, B:24:0x0061, B:26:0x0068, B:29:0x0072, B:31:0x007a, B:35:0x008b, B:40:0x00c2, B:43:0x00d2, B:45:0x00e0, B:49:0x00a1, B:53:0x00ad, B:54:0x00b7, B:61:0x0099, B:66:0x0096, B:78:0x004e), top: B:15:0x0029, outer: #5 }] */
    @Override // i.yw0
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Cursor mo6412(String str, String str2) {
        MatrixCursor j13Var;
        UserScript userScript;
        Object[] objArr;
        boolean z;
        SQLiteDatabase readableDatabase = getReadableDatabase();
        if (!"userscripts".equals(str) && !"userscript_resources".equals(str)) {
            try {
                return readableDatabase.query(str, null, null, null, null, null, str2);
            } catch (Exception unused) {
                return null;
            }
        }
        synchronized (this.f8123) {
            try {
                i13 m6437 = m6437(readableDatabase, str);
                boolean equals = "userscripts".equals(str);
                String[] strArr = m6437.f6970;
                if (equals) {
                    strArr = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
                    strArr[strArr.length - 1] = "idm_unreadable_row";
                }
                j13Var = equals ? new j13(strArr) : new MatrixCursor(strArr);
                Iterator it = m6401(str, str2, readableDatabase).iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    try {
                        objArr = m6400(readableDatabase, str, l.longValue(), m6437);
                    } catch (f13 unused2) {
                        userScript = null;
                        objArr = null;
                    }
                    if (objArr != null) {
                        try {
                            if ("userscripts".equals(str)) {
                                MatrixCursor matrixCursor = new MatrixCursor(m6437.f6970, 1);
                                try {
                                    matrixCursor.addRow(objArr);
                                    matrixCursor.moveToFirst();
                                    userScript = m6394(matrixCursor);
                                    try {
                                        matrixCursor.close();
                                    } catch (f13 unused3) {
                                        if ("userscripts".equals(str)) {
                                            if (objArr == null) {
                                                objArr = new Object[m6437.f6970.length];
                                                m6408(m6437, objArr, "id", l);
                                            }
                                            objArr = m6456(m6437, objArr, l.longValue());
                                            z = true;
                                            if (equals) {
                                            }
                                            j13Var.addRow(objArr);
                                        }
                                    }
                                } finally {
                                    break;
                                }
                            } else {
                                userScript = null;
                            }
                            z = false;
                        } catch (f13 unused4) {
                            userScript = null;
                        }
                        if (equals) {
                            objArr = Arrays.copyOf(objArr, objArr.length + 1);
                            objArr[objArr.length - 1] = Long.valueOf(z ? 1L : 0L);
                            ((j13) j13Var).f7513.add(userScript);
                        }
                        j13Var.addRow(objArr);
                    } else {
                        continue;
                    }
                }
            } catch (Exception unused5) {
                return null;
            }
        }
        return j13Var;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m6413(ArrayList arrayList, Long l, String str, String str2) {
        Resource resource;
        if (l == null || (resource = (Resource) this.f8112.get(l)) == null || !resource.isHashMismatch()) {
            return;
        }
        arrayList.add(new Resource(resource.getId(), str2, d43.m4429(str, resource.getName()), resource.getUrl(), resource.getContent(), resource.getContentType(), resource.getSha256Hash(), resource.getMd5Hash(), resource.getSha1Hash(), resource.getSha384Hash(), resource.getSha512Hash(), resource.isHashMismatch(), resource.getHashRequirement()));
    }

    @Override // i.yw0
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo6414(String str, HashSet hashSet) {
        SQLiteDatabase writableDatabase;
        StringBuilder sb;
        UserScript userScript;
        if (!"userscripts".equals(str)) {
            writableDatabase = getWritableDatabase();
            try {
                try {
                    writableDatabase.beginTransaction();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        writableDatabase.delete(str, "id=?", new String[]{String.valueOf((Long) it.next())});
                    }
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (Exception unused) {
            }
            return;
        }
        synchronized (this.f8123) {
            writableDatabase = getWritableDatabase();
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            try {
                try {
                    writableDatabase.beginTransaction();
                    HashSet hashSet4 = new HashSet();
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        Long l = (Long) it2.next();
                        long longValue = l.longValue();
                        Iterator it3 = this.f8110.values().iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                userScript = null;
                                break;
                            } else {
                                userScript = (UserScript) it3.next();
                                if (userScript.getId() == longValue) {
                                    break;
                                }
                            }
                        }
                        if (userScript != null) {
                            hashSet2.add(userScript.getScriptId());
                        }
                        String[] strArr = {String.valueOf(l)};
                        Cursor rawQuery = writableDatabase.rawQuery("SELECT resource_id FROM script_resources WHERE script_id IN (SELECT script_id FROM userscripts WHERE id=?)", strArr);
                        while (rawQuery.moveToNext()) {
                            try {
                                hashSet4.add(Long.valueOf(rawQuery.getLong(0)));
                            } catch (Throwable th) {
                                if (rawQuery != null) {
                                    try {
                                        rawQuery.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        }
                        rawQuery.close();
                        writableDatabase.delete("userscript_logs", "script_id IN (SELECT script_id FROM userscripts WHERE id=?)", strArr);
                        writableDatabase.delete("script_resources", "script_id IN (SELECT script_id FROM userscripts WHERE id=?)", strArr);
                        writableDatabase.delete("userscripts", "id=?", strArr);
                    }
                    Iterator it4 = hashSet4.iterator();
                    while (it4.hasNext()) {
                        Long l2 = (Long) it4.next();
                        if (writableDatabase.delete("userscript_resources", "id=? AND NOT EXISTS (SELECT 1 FROM script_resources WHERE resource_id=?)", new String[]{String.valueOf(l2), String.valueOf(l2)}) > 0) {
                            hashSet3.add(l2);
                        }
                    }
                    writableDatabase.setTransactionSuccessful();
                    try {
                        Iterator it5 = hashSet2.iterator();
                        while (it5.hasNext()) {
                            String str2 = (String) it5.next();
                            this.f8110.remove(str2);
                            this.f8111.remove(str2);
                            this.f8106.remove(str2);
                            m6424(str2);
                        }
                        Iterator it6 = hashSet3.iterator();
                        while (it6.hasNext()) {
                            this.f8112.remove((Long) it6.next());
                        }
                        m6428();
                        m6448();
                    } catch (RuntimeException unused2) {
                        sb = new StringBuilder();
                        sb.append("Error committing deletion from ");
                        sb.append(str);
                    }
                } finally {
                }
            } catch (Exception unused3) {
                try {
                } catch (RuntimeException unused4) {
                    sb = new StringBuilder();
                    sb.append("Error committing deletion from ");
                    sb.append(str);
                }
            }
        }
    }

    @Override // i.yw0
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo6415(String str) {
        SQLiteDatabase writableDatabase;
        String str2;
        if (!"userscripts".equals(str) && !"userscript_resources".equals(str)) {
            try {
                getWritableDatabase().delete(str, null, null);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (this.f8123) {
            try {
                writableDatabase = getWritableDatabase();
            } catch (RuntimeException unused2) {
            }
            try {
                try {
                    writableDatabase.beginTransaction();
                    writableDatabase.delete(str, null, null);
                    if ("userscripts".equals(str)) {
                        writableDatabase.delete("userscript_resources", null, null);
                        writableDatabase.delete("script_resources", null, null);
                        str2 = "userscript_logs";
                    } else {
                        str2 = "script_resources";
                    }
                    writableDatabase.delete(str2, null, null);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                    if ("userscripts".equals(str)) {
                        this.f8110.clear();
                        m6428();
                        this.f8112.clear();
                        this.f8111.clear();
                        this.f8106.clear();
                        m6424(null);
                    } else {
                        this.f8112.clear();
                        this.f8111.clear();
                        this.f8106.clear();
                    }
                    m6448();
                } catch (Exception unused3) {
                    writableDatabase.endTransaction();
                }
            } finally {
            }
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final UserScript m6416(String str, Set set, boolean z, boolean z2, Collection collection, Set set2, Collection collection2, Set set3, Collection collection3, List list) {
        UserScript userScript;
        synchronized (this.f8122) {
            userScript = (UserScript) this.f8110.get(str);
            if (userScript == null || userScript.getId() <= 0) {
                userScript = null;
            } else {
                TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                treeSet.addAll(set);
                userScript.setGrantedPermissions(treeSet);
                userScript.setAllowDownloadWithoutConfirmation(z);
                userScript.setShowToastWhenDownloading(z2);
                m6388(userScript, collection, set2, collection2, set3, collection3, list);
                userScript.incrementHostPolicyRevision();
                m6430(userScript);
            }
        }
        return userScript;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final void m6417() {
        long currentTimeMillis = System.currentTimeMillis();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            Cursor rawQuery = writableDatabase.rawQuery("SELECT last_check_ms,max_size_mb FROM userscript_log_maintenance WHERE id=1", null);
            try {
                if (!rawQuery.moveToFirst()) {
                    throw new IllegalStateException("Missing log maintenance settings");
                }
                int i2 = 0;
                long j = rawQuery.getLong(0);
                long j2 = rawQuery.getLong(1) << 20;
                rawQuery.close();
                long j3 = 0;
                if (j <= 0 || currentTimeMillis < j || currentTimeMillis - j >= 259200000) {
                    rawQuery = writableDatabase.rawQuery("SELECT coalesce(sum(24 + coalesce(length(CAST(script_id AS BLOB)),0) + coalesce(length(CAST(script_name AS BLOB)),0) + coalesce(length(CAST(level AS BLOB)),0) + coalesce(length(CAST(method AS BLOB)),0) + coalesce(length(CAST(message AS BLOB)),0) + coalesce(length(CAST(url AS BLOB)),0)),0) FROM userscript_logs", null);
                    try {
                        rawQuery.moveToFirst();
                        long j4 = rawQuery.getLong(0);
                        rawQuery.close();
                        if (j4 > j2) {
                            rawQuery = writableDatabase.rawQuery("SELECT 24 + coalesce(length(CAST(script_id AS BLOB)),0) + coalesce(length(CAST(script_name AS BLOB)),0) + coalesce(length(CAST(level AS BLOB)),0) + coalesce(length(CAST(method AS BLOB)),0) + coalesce(length(CAST(message AS BLOB)),0) + coalesce(length(CAST(url AS BLOB)),0) FROM userscript_logs ORDER BY timestamp ASC,id ASC", null);
                            while (j4 > j2) {
                                try {
                                    if (!rawQuery.moveToNext()) {
                                        break;
                                    }
                                    j4 -= rawQuery.getLong(0);
                                    j3++;
                                } finally {
                                }
                            }
                            if (rawQuery != null) {
                                rawQuery.close();
                            }
                            i2 = writableDatabase.delete("userscript_logs", "id IN (SELECT id FROM userscript_logs ORDER BY timestamp ASC,id ASC LIMIT ?)", new String[]{String.valueOf(j3)});
                        }
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("last_check_ms", Long.valueOf(currentTimeMillis));
                        if (i2 > 0) {
                            contentValues.put("last_cleanup_ms", Long.valueOf(currentTimeMillis));
                        }
                        writableDatabase.update("userscript_log_maintenance", contentValues, "id=1", null);
                        writableDatabase.setTransactionSuccessful();
                    } finally {
                    }
                }
            } finally {
                if (rawQuery != null) {
                    try {
                        rawQuery.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
            }
        } finally {
            writableDatabase.endTransaction();
        }
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final void m6418(Object obj) {
        p7.m8078().m8117(new bt1(22, this, obj));
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public final List m6419(String str, boolean z) {
        if (TextUtils.isEmpty(str) || !this.f8119.get()) {
            return Collections.EMPTY_LIST;
        }
        return m6433() ? m6453(f8103, str, z) : new ArrayList();
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public final UserScript m6420(UserScript userScript) {
        UserScript userScript2;
        if (userScript.getId() <= 0 || userScript.hasPendingResourceReplacement() || (userScript2 = (UserScript) this.f8110.get(userScript.getScriptId())) == null || userScript2 == userScript || userScript2.getId() != userScript.getId() || TextUtils.equals(userScript2.getScriptHash(), userScript.getScriptHash())) {
            return null;
        }
        return userScript2;
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final ArrayList m6421() {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        Cursor cursor = null;
        try {
            cursor = readableDatabase.query("userscript_website_sources", null, null, null, null, null, "id ASC");
            ArrayList arrayList = new ArrayList(cursor != null ? cursor.getCount() : 0);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    arrayList.add(m6395(cursor));
                }
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public final String m6422(UserScript userScript) {
        if (!m6433()) {
            ab2.m3400("Userscript cache is unavailable", this.f8121);
            return null;
        }
        UserScript from = UserScript.from(userScript.toExportString());
        from.setId(0L);
        ArrayList arrayList = new ArrayList();
        Map map = (Map) this.f8111.get(userScript.getScriptId());
        if (map != null) {
            for (Map.Entry entry : new TreeMap(map).entrySet()) {
                k13 k13Var = this;
                Resource m6427 = k13Var.m6427(0, ((Long) entry.getValue()).longValue(), UserScript.RESOURCE_TYPE_RESOURCE, (String) entry.getKey());
                if (m6427 != null) {
                    arrayList.add(m6427);
                }
                this = k13Var;
            }
        }
        k13 k13Var2 = this;
        List list = (List) k13Var2.f8106.get(userScript.getScriptId());
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list);
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                Resource m64272 = k13Var2.m6427(i2, ((Long) arrayList2.get(i2)).longValue(), UserScript.RESOURCE_TYPE_REQUIRE, null);
                if (m64272 != null) {
                    arrayList.add(m64272);
                }
            }
        }
        from.setTempResourceList(arrayList);
        return from.toExportString();
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final Resource m6423(List list, String str, String str2, String str3, String str4, AtomicBoolean atomicBoolean) {
        if (str4 == null) {
            str4 = "";
        }
        if (!TextUtils.isEmpty(str)) {
            boolean isEmpty = TextUtils.isEmpty(str3);
            ConcurrentHashMap concurrentHashMap = this.f8112;
            if (!isEmpty) {
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Resource resource = (Resource) it.next();
                        if (str.equalsIgnoreCase(resource.getUrl()) && str3.equalsIgnoreCase(resource.getSha256Hash())) {
                            String hashRequirement = resource.getHashRequirement();
                            if (hashRequirement == null) {
                                hashRequirement = "";
                            }
                            if (str4.equals(hashRequirement)) {
                                atomicBoolean.set(true);
                                return m6396(resource);
                            }
                        }
                    }
                }
                for (Resource resource2 : concurrentHashMap.values()) {
                    if (str.equalsIgnoreCase(resource2.getUrl()) && str3.equalsIgnoreCase(resource2.getSha256Hash())) {
                        String hashRequirement2 = resource2.getHashRequirement();
                        if (hashRequirement2 == null) {
                            hashRequirement2 = "";
                        }
                        if (str4.equals(hashRequirement2)) {
                            return m6396(resource2);
                        }
                    }
                }
            } else if (!TextUtils.isEmpty(str2)) {
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        Resource resource3 = (Resource) it2.next();
                        if (str.equalsIgnoreCase(resource3.getUrl()) && str2.equalsIgnoreCase(resource3.getMd5Hash())) {
                            String hashRequirement3 = resource3.getHashRequirement();
                            if (hashRequirement3 == null) {
                                hashRequirement3 = "";
                            }
                            if (str4.equals(hashRequirement3)) {
                                atomicBoolean.set(true);
                                return m6396(resource3);
                            }
                        }
                    }
                }
                for (Resource resource22 : concurrentHashMap.values()) {
                    if (str.equalsIgnoreCase(resource22.getUrl()) && str2.equalsIgnoreCase(resource22.getMd5Hash())) {
                        String hashRequirement4 = resource22.getHashRequirement();
                        if (hashRequirement4 == null) {
                            hashRequirement4 = "";
                        }
                        if (str4.equals(hashRequirement4)) {
                            return m6396(resource22);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final void m6424(String str) {
        synchronized (this.f8107) {
            ConcurrentHashMap concurrentHashMap = this.f8107;
            if (str == null) {
                concurrentHashMap.clear();
            } else {
                concurrentHashMap.remove(str);
            }
        }
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public final du2 m6425() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeSet treeSet = new TreeSet(comparator);
        TreeSet treeSet2 = new TreeSet(comparator);
        TreeSet treeSet3 = new TreeSet(comparator);
        for (UserScript userScript : this.f8110.values()) {
            if (userScript.getId() > 0) {
                if (!TextUtils.isEmpty(userScript.getSourceContentHash())) {
                    treeSet3.add(userScript.getSourceContentHash());
                }
                if (!TextUtils.isEmpty(userScript.getScriptHash())) {
                    treeSet2.add(userScript.getScriptHash());
                }
                if (!TextUtils.isEmpty(userScript.getScriptId())) {
                    treeSet.add(userScript.getScriptId());
                }
            }
        }
        return new du2(treeSet, treeSet2, treeSet3);
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final void m6426() {
        this.f8115 = false;
        LinkedHashMap linkedHashMap = this.f8114;
        for (Map.Entry entry : new LinkedHashMap(linkedHashMap).entrySet()) {
            if (linkedHashMap.remove(entry.getKey(), entry.getValue())) {
                try {
                    ((n9) entry.getValue()).mo1159(Boolean.valueOf(this.f8119.get()));
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final Resource m6427(int i2, long j, String str, String str2) {
        byte[] m6447;
        Resource resource = (Resource) this.f8112.get(Long.valueOf(j));
        if (resource == null) {
            return null;
        }
        Resource resource2 = new Resource(0L, str, str2, resource.getUrl(), resource.getContent(), resource.getContentType(), resource.getSha256Hash(), resource.getMd5Hash(), resource.getSha1Hash(), resource.getSha384Hash(), resource.getSha512Hash(), resource.isHashMismatch(), resource.getHashRequirement());
        resource2.setOrder(i2);
        if (!resource.isTextContent() && (m6447 = m6447(resource)) != null) {
            resource2.setBinaryData(Base64.encodeToString(m6447, 2));
        }
        return resource2;
    }

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public final void m6428() {
        synchronized (this.f8124) {
            this.f8118 = null;
            this.f8130.incrementAndGet();
        }
    }

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public final UserScript m6429(UserScript userScript, UserScript userScript2) {
        UserScript userScript3 = (UserScript) this.f8110.get(userScript.getScriptId());
        if (userScript3 == null || userScript3.getId() != userScript.getId() || !TextUtils.equals(userScript3.getScriptHash(), userScript2.getScriptHash()) || (userScript2.getScriptHash() == null && !TextUtils.equals(userScript3.getContent(), userScript2.getContent()))) {
            jk.m6318("Userscript changed or was deleted while it was edited or reviewed");
            return null;
        }
        if (userScript.isEnabled() == userScript2.isEnabled()) {
            userScript.setEnabled(userScript3.isEnabled());
        }
        if (userScript.isAllowDownloadWithoutConfirmation() == userScript2.isAllowDownloadWithoutConfirmation()) {
            userScript.setAllowDownloadWithoutConfirmation(userScript3.isAllowDownloadWithoutConfirmation());
        }
        if (userScript.isShowToastWhenDownloading() == userScript2.isShowToastWhenDownloading()) {
            userScript.setShowToastWhenDownloading(userScript3.isShowToastWhenDownloading());
        }
        userScript.setGrantedPermissions(m6387(userScript3.getGrantedPermissions(), userScript2.getGrantedPermissions(), userScript.getGrantedPermissions()));
        Set<String> allowedHosts = userScript.getAllowedHosts();
        Set<String> deniedHosts = userScript.getDeniedHosts();
        List<String> blockedHosts = userScript.getBlockedHosts();
        userScript.setAllowedHosts(userScript3.getAllowedHosts());
        userScript.setDeniedHosts(userScript3.getDeniedHosts());
        userScript.setBlockedHosts(userScript3.getBlockedHosts());
        m6388(userScript, userScript2.getAllowedHosts(), allowedHosts, userScript2.getDeniedHosts(), deniedHosts, userScript2.getBlockedHosts(), blockedHosts);
        userScript.setExecutionCount(userScript3.getExecutionCount());
        userScript.setLastExecutedAt(userScript3.getLastExecutedAt());
        userScript.setLastError(userScript3.getLastError());
        userScript.setRuntimeStateFromInstalled(true);
        return userScript3;
    }

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public final void m6430(UserScript userScript) {
        String scriptId = userScript.getScriptId();
        if (this.f8110.get(scriptId) == userScript) {
            userScript.setUpdatedAt(System.currentTimeMillis());
            m6428();
            m6424(scriptId);
            synchronized (this.f8127) {
                this.f8125.add(scriptId);
            }
            m6449(scriptId);
        }
    }

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public final void m6431() {
        String str;
        MatrixCursor m6443;
        synchronized (this.f8123) {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            HashSet hashSet = new HashSet();
            Iterator it = m6401("userscripts", "name ASC", readableDatabase).iterator();
            while (it.hasNext()) {
                try {
                    MatrixCursor m64432 = m6443(readableDatabase, "userscripts", ((Long) it.next()).longValue());
                    if (m64432 != null) {
                        try {
                            if (m64432.moveToFirst()) {
                                UserScript m6394 = m6394(m64432);
                                hashMap.put(m6394.getScriptId(), m6394);
                            }
                        } finally {
                            break;
                        }
                    }
                    if (m64432 != null) {
                        m64432.close();
                    }
                } catch (f13 unused) {
                }
            }
            Iterator it2 = m6401("userscript_resources", null, readableDatabase).iterator();
            while (it2.hasNext()) {
                try {
                    MatrixCursor m64433 = m6443(readableDatabase, "userscript_resources", ((Long) it2.next()).longValue());
                    if (m64433 != null) {
                        try {
                            if (m64433.moveToFirst()) {
                                Resource m6392 = m6392(m64433);
                                hashMap2.put(Long.valueOf(m6392.getId()), m6392);
                            }
                        } finally {
                            break;
                        }
                    }
                    if (m64433 != null) {
                        m64433.close();
                    }
                } catch (f13 unused2) {
                }
            }
            Iterator it3 = m6401("script_resources", "script_id ASC, position ASC, resource_id ASC", readableDatabase).iterator();
            while (it3.hasNext()) {
                Long l = (Long) it3.next();
                try {
                    str = m6406(l.longValue(), readableDatabase);
                } catch (f13 unused3) {
                    str = null;
                }
                try {
                    if (hashMap.containsKey(str) && (m6443 = m6443(readableDatabase, "script_resources", l.longValue())) != null) {
                        try {
                            if (m6443.moveToFirst()) {
                                if (!str.equals(m6443.getString(m6443.getColumnIndexOrThrow("script_id")))) {
                                    throw new IllegalArgumentException("Changed script-resource owner in row " + l);
                                    break;
                                }
                                long j = m6443.getLong(m6443.getColumnIndexOrThrow("resource_id"));
                                if (hashMap2.containsKey(Long.valueOf(j))) {
                                    String string = m6443.getString(m6443.getColumnIndexOrThrow("name"));
                                    String string2 = m6443.getString(m6443.getColumnIndexOrThrow("type"));
                                    if (UserScript.RESOURCE_TYPE_RESOURCE.equals(string2)) {
                                        ((Map) hashMap3.computeIfAbsent(str, new si1(26))).put(string, Long.valueOf(j));
                                    } else if (UserScript.RESOURCE_TYPE_REQUIRE.equals(string2)) {
                                        ((List) hashMap4.computeIfAbsent(str, new si1(27))).add(Long.valueOf(j));
                                    }
                                }
                                hashSet.add(str);
                            }
                            m6443.close();
                        } finally {
                            break;
                        }
                    }
                } catch (f13 unused4) {
                    if (str != null) {
                        hashSet.add(str);
                    }
                }
            }
            Iterator it4 = hashSet.iterator();
            while (it4.hasNext()) {
                String str2 = (String) it4.next();
                hashMap.remove(str2);
                hashMap3.remove(str2);
                hashMap4.remove(str2);
            }
            this.f8110.keySet().retainAll(hashMap.keySet());
            this.f8110.putAll(hashMap);
            this.f8112.keySet().retainAll(hashMap2.keySet());
            this.f8112.putAll(hashMap2);
            this.f8111.keySet().retainAll(hashMap3.keySet());
            this.f8111.putAll(hashMap3);
            this.f8106.keySet().retainAll(hashMap4.keySet());
            this.f8106.putAll(hashMap4);
            m6428();
        }
    }

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public final void m6432(LightningView lightningView, List list, String str) {
        lz2 userScriptAPI = lightningView.getUserScriptAPI();
        if (lightningView.getWebView() == null || userScriptAPI == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g13 g13Var = (g13) it.next();
            try {
                String m7094 = userScriptAPI.m7094(g13Var);
                if (!m7094.isEmpty()) {
                    if (str != null) {
                        m7094 = lz2.m7071(str, m7094);
                    }
                    rz0.m8940(lightningView.getWebView(), m7094, new qi(10, this, g13Var));
                }
            } catch (RuntimeException e) {
                String str2 = g13Var.f5877;
                m6457(g13Var.f5878, e.getMessage());
            }
        }
    }

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public final boolean m6433() {
        if (this.f8117.compareAndSet(false, true)) {
            try {
                try {
                    m6431();
                    this.f8119.set(true);
                    m6461();
                } catch (Exception e) {
                    this.f8121 = e;
                }
            } finally {
                this.f8120.countDown();
            }
        } else if (!this.f8119.get()) {
            try {
                this.f8120.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return this.f8119.get();
    }

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public final void m6434(ArrayList arrayList) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            long[] jArr = new long[arrayList.size()];
            writableDatabase.beginTransaction();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                try {
                    UserScriptLog userScriptLog = (UserScriptLog) arrayList.get(i2);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("script_id", userScriptLog.getScriptId());
                    contentValues.put("script_name", userScriptLog.getScriptName());
                    contentValues.put("level", userScriptLog.getLevel());
                    contentValues.put("method", userScriptLog.getMethod());
                    contentValues.put("message", userScriptLog.getMessage());
                    contentValues.put("url", userScriptLog.getUrl());
                    contentValues.put("timestamp", Long.valueOf(userScriptLog.getTimestamp()));
                    contentValues.put("permission_denied", Integer.valueOf(userScriptLog.isPermissionDenied() ? 1 : 0));
                    jArr[i2] = writableDatabase.insertOrThrow("userscript_logs", null, contentValues);
                } finally {
                    writableDatabase.endTransaction();
                }
            }
            writableDatabase.setTransactionSuccessful();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((UserScriptLog) arrayList.get(i3)).setId(jArr[i3]);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public final void m6435(UserScriptLog userScriptLog) {
        userScriptLog.setMessage(m6398(2000, userScriptLog.getMessage()));
        userScriptLog.setUrl(m6398(1000, userScriptLog.getUrl()));
        synchronized (this.O) {
            this.O.addLast(userScriptLog);
            if (this.O.size() > 2000) {
                this.O.removeFirst();
            }
            if (this.f8126) {
                return;
            }
            int i2 = 1;
            this.f8126 = true;
            try {
                p7.m8078().m8121(new m03(this, i2));
            } catch (RuntimeException unused) {
                synchronized (this.O) {
                    this.f8126 = false;
                    this.O.notifyAll();
                }
            }
        }
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public final Resource m6436(String str, String str2) {
        Map map;
        Long l;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (map = (Map) this.f8111.get(str)) == null || (l = (Long) map.get(str2)) == null) {
            return null;
        }
        return (Resource) this.f8112.get(l);
    }

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public final i13 m6437(SQLiteDatabase sQLiteDatabase, String str) {
        ConcurrentHashMap concurrentHashMap = this.f8108;
        i13 i13Var = (i13) concurrentHashMap.get(str);
        if (i13Var != null) {
            return i13Var;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Cursor rawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(" + m6404(str) + ")", null);
        try {
            int columnIndexOrThrow = rawQuery.getColumnIndexOrThrow("name");
            int columnIndexOrThrow2 = rawQuery.getColumnIndexOrThrow("type");
            while (rawQuery.moveToNext()) {
                arrayList.add(rawQuery.getString(columnIndexOrThrow));
                arrayList2.add(Boolean.valueOf("TEXT".equalsIgnoreCase(rawQuery.getString(columnIndexOrThrow2))));
            }
            rawQuery.close();
            if (arrayList.isEmpty()) {
                jk.m6316("Unknown userscript table ".concat(str));
                return null;
            }
            i13 i13Var2 = new i13(arrayList, arrayList2);
            concurrentHashMap.put(str, i13Var2);
            return i13Var2;
        } catch (Throwable th) {
            if (rawQuery != null) {
                try {
                    rawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public final ArrayList m6438() {
        if (!m6433()) {
            ab2.m3400("Userscript cache is unavailable", this.f8121);
            return null;
        }
        ArrayList arrayList = new ArrayList(this.f8110.size());
        Iterator it = m6442().iterator();
        while (it.hasNext()) {
            arrayList.add(m6422((UserScript) it.next()));
        }
        return arrayList;
    }

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public final h13 m6439(Set set, String str, boolean z) {
        if (this.f8119.get()) {
            ArrayList m6453 = m6453(set, str, z);
            if (!m6453.isEmpty()) {
                ArrayList arrayList = new ArrayList(m6453.size());
                ArrayList arrayList2 = new ArrayList(m6453.size());
                Iterator it = m6453.iterator();
                while (it.hasNext()) {
                    UserScript userScript = (UserScript) it.next();
                    g13 g13Var = new g13(userScript.getScriptId(), userScript.getName(), m6440(userScript));
                    arrayList.add(g13Var);
                    if (!userScript.isNoFrames()) {
                        arrayList2.add(g13Var);
                    }
                }
                return new h13(arrayList, arrayList2);
            }
        }
        return h13.f6415;
    }

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public final String m6440(UserScript userScript) {
        String scriptId = userScript.getScriptId();
        String str = (String) this.f8107.get(scriptId);
        if (TextUtils.isEmpty(str)) {
            synchronized (this.f8107) {
                str = (String) this.f8107.get(scriptId);
                if (TextUtils.isEmpty(str)) {
                    ArrayList arrayList = new ArrayList();
                    List<Long> list = (List) this.f8106.get(scriptId);
                    if (list != null) {
                        for (Long l : list) {
                            l.getClass();
                            Resource resource = (Resource) this.f8112.get(l);
                            if (resource != null && !resource.isHashMismatch() && !TextUtils.isEmpty(resource.getContent())) {
                                arrayList.add(resource.getContent());
                            }
                        }
                    }
                    str = m6386(userScript.getRunAt(), arrayList, userScript.getContent(), userScript.isTopLevelAwait());
                    if (this.f8110.get(scriptId) == userScript) {
                        this.f8107.put(scriptId, str);
                    }
                }
            }
        }
        return str;
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public final UserScript m6441(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (UserScript) this.f8110.get(str);
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public final List m6442() {
        List list = this.f8118;
        if (list == null) {
            synchronized (this.f8124) {
                list = this.f8118;
                if (list == null) {
                    ArrayList arrayList = new ArrayList(this.f8110.values());
                    arrayList.sort(new t42(7));
                    list = Collections.unmodifiableList(arrayList);
                    this.f8118 = list;
                }
            }
        }
        return list;
    }

    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    public final MatrixCursor m6443(SQLiteDatabase sQLiteDatabase, String str, long j) {
        i13 m6437 = m6437(sQLiteDatabase, str);
        Object[] m6400 = m6400(sQLiteDatabase, str, j, m6437);
        if (m6400 == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(m6437.f6970, 1);
        matrixCursor.addRow(m6400);
        return matrixCursor;
    }

    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    public final void m6444(String str, String str2) {
        String m6908 = lt2.m6908(str2);
        if (TextUtils.isEmpty(str) || m6908 == null || "*".equals(m6908) || "self".equals(m6908)) {
            return;
        }
        synchronized (this.f8122) {
            UserScript userScript = (UserScript) this.f8110.get(str);
            if (userScript != null && userScript.getId() > 0 && !userScript.getBlockedHosts().contains(m6908)) {
                ArrayList arrayList = new ArrayList(userScript.getBlockedHosts().size() + 1);
                arrayList.add(m6908);
                arrayList.addAll(userScript.getBlockedHosts());
                userScript.setBlockedHosts(arrayList);
                userScript.incrementHostPolicyRevision();
                m6449(str);
            }
        }
    }

    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    public final boolean m6445(String str) {
        UserScript userScript = (UserScript) this.f8110.get(str);
        if (userScript != null && userScript.getId() > 0) {
            UserScript userScript2 = null;
            try {
                MatrixCursor m6443 = m6443(getReadableDatabase(), "userscripts", userScript.getId());
                if (m6443 != null) {
                    try {
                        if (m6443.moveToFirst()) {
                            userScript2 = m6394(m6443);
                        }
                    } finally {
                    }
                }
                if (m6443 != null) {
                    m6443.close();
                }
            } catch (f13 unused) {
                userScript.getId();
            }
            if (userScript2 != null && str.equals(userScript2.getScriptId())) {
                synchronized (this.f8122) {
                    this.f8110.replace(str, userScript, userScript2);
                }
                return true;
            }
            this.f8110.remove(str, userScript);
            m6428();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0020  */
    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Resource m6446(long j, SQLiteDatabase sQLiteDatabase) {
        Resource m6392;
        MatrixCursor m6443 = m6443(sQLiteDatabase, "userscript_resources", j);
        if (m6443 != null) {
            try {
                if (m6443.moveToFirst()) {
                    m6392 = m6392(m6443);
                    if (m6443 != null) {
                        m6443.close();
                    }
                    return m6392;
                }
            } catch (Throwable th) {
                try {
                    m6443.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        m6392 = null;
        if (m6443 != null) {
        }
        return m6392;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x001d  */
    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] m6447(Resource resource) {
        byte[] decode;
        String m8054;
        File file;
        int length;
        int read;
        String sha256Hash = resource.getSha256Hash();
        int i2 = 0;
        if (!TextUtils.isEmpty(sha256Hash)) {
            try {
                decode = Base64.decode(sha256Hash, 0);
            } catch (IllegalArgumentException unused) {
            }
            if (decode.length == 32) {
                m8054 = p13.m8054(decode);
                file = m8054 != null ? null : new File(new File(this.f8109.getFilesDir(), "userscript_resources"), m8054);
                if (file != null && file.isFile() && file.length() <= 10485760) {
                    length = (int) file.length();
                    byte[] bArr = new byte[length];
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        while (true) {
                            if (i2 >= length) {
                                try {
                                    read = fileInputStream.read(bArr, i2, length - i2);
                                    if (read < 0) {
                                        fileInputStream.close();
                                        break;
                                    }
                                    i2 += read;
                                } finally {
                                }
                            } else {
                                fileInputStream.close();
                                if (resource.getSha256Hash().equals(p13.m8035("SHA-256", bArr))) {
                                    return bArr;
                                }
                            }
                        }
                    } catch (IOException unused2) {
                    }
                }
                return null;
            }
        }
        m8054 = null;
        if (m8054 != null) {
        }
        if (file != null) {
            length = (int) file.length();
            byte[] bArr2 = new byte[length];
            FileInputStream fileInputStream2 = new FileInputStream(file);
            while (true) {
                if (i2 >= length) {
                }
                i2 += read;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031 A[SYNTHETIC] */
    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6448() {
        int i2;
        byte[] decode;
        String m8054;
        File[] listFiles = new File(this.f8109.getFilesDir(), "userscript_resources").listFiles();
        if (listFiles == null || (listFiles.length) == 0) {
            return;
        }
        HashSet hashSet = new HashSet();
        try {
            Cursor query = getReadableDatabase().query("userscript_resources", new String[]{"sha256Hash"}, "sha256Hash IS NOT NULL", null, null, null, null);
            while (true) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    String string = query.getString(0);
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            decode = Base64.decode(string, 0);
                        } catch (IllegalArgumentException unused) {
                        }
                        if (decode.length == 32) {
                            m8054 = p13.m8054(decode);
                            if (m8054 == null) {
                                hashSet.add(m8054);
                            }
                        }
                    }
                    m8054 = null;
                    if (m8054 == null) {
                    }
                } finally {
                }
            }
            query.close();
            for (File file : listFiles) {
                if (!hashSet.contains(file.getName())) {
                    file.delete();
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public final void m6449(String str) {
        synchronized (this.f8127) {
            this.f8127.add(str);
            if (this.f8128) {
                return;
            }
            this.f8128 = true;
            try {
                p7.m8078().m8121(new m03(this, 0));
            } catch (RuntimeException unused) {
                synchronized (this.f8127) {
                    this.f8128 = false;
                }
            }
        }
    }

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public final g13 m6450(String str, String str2, boolean z) {
        UserScript userScript;
        if (!TextUtils.isEmpty(str2) && m6433() && (userScript = (UserScript) this.f8110.get(str)) != null && userScript.getId() > 0 && userScript.isContextMenuScript() && userScript.shouldSelect(f8103, true, z) && userScript.matchesUrl(str2)) {
            return new g13(userScript.getScriptId(), userScript.getName(), m6440(userScript));
        }
        return null;
    }

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public final void m6451(LinkedHashMap linkedHashMap, IdentityHashMap identityHashMap, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashSet hashSet) {
        Iterator it = identityHashMap.keySet().iterator();
        while (it.hasNext()) {
            ((UserScript) it.next()).clearUpdateReviewState();
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            this.f8112.remove((Long) it2.next());
        }
        this.f8112.putAll(hashMap3);
        m6407(this.f8111, hashMap);
        m6407(this.f8106, hashMap2);
        ArrayList arrayList = new ArrayList();
        synchronized (this.f8127) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                UserScript userScript = (UserScript) entry.getValue();
                UserScript userScript2 = (UserScript) this.f8110.get(entry.getKey());
                if (userScript.isRuntimeStateFromInstalled() && userScript2 != null && userScript2 != userScript) {
                    userScript.copyRuntimeStateFrom(userScript2);
                    arrayList.add((String) entry.getKey());
                }
                userScript.setRuntimeStateFromInstalled(false);
                this.f8110.put((String) entry.getKey(), userScript);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            m6449((String) it3.next());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* renamed from: ۦۜ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6452(Resource resource) {
        String str;
        File file;
        byte[] decode;
        String binaryData = resource.getBinaryData();
        resource.setBinaryData(null);
        if (binaryData != null) {
            try {
                byte[] decode2 = Base64.decode(binaryData, 2);
                String m8035 = p13.m8035("SHA-256", decode2);
                if (!TextUtils.isEmpty(m8035)) {
                    try {
                        decode = Base64.decode(m8035, 0);
                    } catch (IllegalArgumentException unused) {
                    }
                    if (decode.length == 32) {
                        str = p13.m8054(decode);
                        Context context = this.f8109;
                        file = str != null ? new File(new File(context.getFilesDir(), "userscript_resources"), str) : null;
                        if (file == null && m8035.equals(resource.getSha256Hash())) {
                            long length = decode2.length;
                            if (length <= 10485760) {
                                if (file.isFile() && file.length() == length) {
                                    return;
                                }
                                File file2 = new File(context.getFilesDir(), "userscript_resources");
                                if (file2.isDirectory() || file2.mkdirs()) {
                                    File file3 = new File(file2, file.getName() + ".tmp");
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                        try {
                                            fileOutputStream.write(decode2);
                                            fileOutputStream.close();
                                            if (file3.renameTo(file)) {
                                                return;
                                            }
                                        } finally {
                                        }
                                    } catch (IOException unused2) {
                                    }
                                    file3.delete();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                str = null;
                Context context2 = this.f8109;
                if (str != null) {
                }
                if (file == null) {
                }
            } catch (IllegalArgumentException unused3) {
            }
        }
    }

    /* renamed from: ۦۜ۠, reason: contains not printable characters */
    public final ArrayList m6453(Set set, String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (UserScript userScript : m6442()) {
            if (userScript.getId() > 0 && userScript.shouldSelect(set, true, z) && userScript.matchesUrl(str)) {
                arrayList.add(userScript);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054 A[Catch: all -> 0x007c, TRY_ENTER, TryCatch #4 {, blocks: (B:4:0x0003, B:12:0x0044, B:15:0x0054, B:16:0x0058, B:18:0x005e, B:20:0x006e, B:25:0x0075, B:34:0x004a, B:35:0x004d, B:30:0x004e, B:6:0x000b, B:7:0x0029, B:9:0x002f, B:11:0x0041), top: B:3:0x0003, inners: #5 }] */
    /* renamed from: ۦۜۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m6454(Collection collection, boolean z) {
        boolean z2;
        SQLiteDatabase writableDatabase;
        long currentTimeMillis;
        synchronized (this.f8123) {
            try {
                writableDatabase = getWritableDatabase();
                currentTimeMillis = System.currentTimeMillis();
            } catch (RuntimeException unused) {
            }
            try {
                writableDatabase.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put("enabled", Integer.valueOf(z ? 1 : 0));
                contentValues.put("updated_at", Long.valueOf(currentTimeMillis));
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    writableDatabase.update("userscripts", contentValues, "script_id=?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                z2 = true;
            } catch (Exception unused2) {
                writableDatabase.endTransaction();
                z2 = false;
                if (z2) {
                }
                m6428();
                return z2;
            } catch (Throwable th) {
                try {
                    writableDatabase.endTransaction();
                } catch (RuntimeException unused3) {
                }
                throw th;
            }
            if (z2) {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    UserScript userScript = (UserScript) this.f8110.get((String) it2.next());
                    if (userScript != null) {
                        userScript.setEnabled(z);
                        userScript.setUpdatedAt(currentTimeMillis);
                    }
                }
            }
        }
        m6428();
        return z2;
    }

    /* renamed from: ۦۜۢ, reason: contains not printable characters */
    public final void m6455(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.f8127) {
            UserScript userScript = (UserScript) this.f8110.get(str);
            if (userScript == null) {
                return;
            }
            userScript.setLastExecutedAt(currentTimeMillis);
            userScript.setExecutionCount(userScript.getExecutionCount() + 1);
            m6449(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0034, code lost:
    
        if (android.text.TextUtils.isEmpty(r8) != false) goto L6;
     */
    /* renamed from: ۦۜۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object[] m6456(i13 i13Var, Object[] objArr, long j) {
        String m5270;
        Object[] objArr2 = new Object[i13Var.f6970.length];
        m6408(i13Var, objArr2, "id", Long.valueOf(j));
        Object obj = objArr[((Integer) i13Var.f6971.get("script_id")).intValue()];
        if (obj instanceof String) {
            m5270 = (String) obj;
        }
        m5270 = f30.m5270(j, "unreadable-userscript-");
        String str = this.f8109.getString(R.string.some_error_occurred) + " #" + j;
        m6408(i13Var, objArr2, "script_id", m5270);
        m6408(i13Var, objArr2, "us_version", 1L);
        m6408(i13Var, objArr2, "name", d43.f4186.m10100(Collections.singletonMap("", str)));
        m6408(i13Var, objArr2, "content", "");
        m6408(i13Var, objArr2, "enabled", 0L);
        m6408(i13Var, objArr2, "execution_count", 0L);
        m6408(i13Var, objArr2, "no_frames", 0L);
        m6408(i13Var, objArr2, "allow_download_without_confirmation", 0L);
        m6408(i13Var, objArr2, "show_toast_when_downloading", 1L);
        m6408(i13Var, objArr2, "last_error", str);
        return objArr2;
    }

    /* renamed from: ۦۜۥ, reason: contains not printable characters */
    public final void m6457(String str, String str2) {
        synchronized (this.f8127) {
            UserScript userScript = (UserScript) this.f8110.get(str);
            if (userScript == null) {
                return;
            }
            userScript.setLastError(str2);
            m6449(str);
        }
    }

    /* renamed from: ۦۜۦ, reason: contains not printable characters */
    public final void m6458(UserScriptWebsiteSource userScriptWebsiteSource) {
        String trim = d43.m4429(userScriptWebsiteSource.getTitle()).trim();
        String trim2 = d43.m4429(userScriptWebsiteSource.getUrl()).trim();
        boolean isEmpty = TextUtils.isEmpty(trim);
        Context context = this.f8109;
        if (isEmpty || TextUtils.isEmpty(trim2) || !d43.m4277(trim2)) {
            throw new Exception(context.getString(R.string.please_enter_valid_x, context.getString(R.string.userscript_sources)));
        }
        String m4687 = d43.m4687(trim2, false, false);
        userScriptWebsiteSource.setTitle(trim);
        userScriptWebsiteSource.setUrl(m4687);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        long id = userScriptWebsiteSource.getId();
        List m7933 = d43.m4567(context).m7933();
        if (m7933 != null) {
            Iterator it = ((ArrayList) m7933).iterator();
            while (it.hasNext()) {
                yx2 yx2Var = (yx2) it.next();
                if (yx2Var != null) {
                    String str = yx2Var.f17012;
                    if (!((TextUtils.isEmpty(trim) || TextUtils.isEmpty(str)) ? false : trim.trim().equalsIgnoreCase(str.trim()))) {
                        String str2 = yx2Var.f17013;
                        if ((TextUtils.isEmpty(m4687) || TextUtils.isEmpty(str2)) ? false : d43.m4204(m4687.trim(), str2.trim())) {
                        }
                    }
                    throw new Exception(context.getString(R.string.record_already_exists));
                }
            }
        }
        Cursor cursor = null;
        try {
            Cursor query = writableDatabase.query("userscript_website_sources", null, null, null, null, null, null);
            if (query != null) {
                while (query.moveToNext()) {
                    try {
                        UserScriptWebsiteSource m6395 = m6395(query);
                        if (m6395.getId() != id) {
                            String title = m6395.getTitle();
                            if (!((TextUtils.isEmpty(trim) || TextUtils.isEmpty(title)) ? false : trim.trim().equalsIgnoreCase(title.trim()))) {
                                String url = m6395.getUrl();
                                if ((TextUtils.isEmpty(m4687) || TextUtils.isEmpty(url)) ? false : d43.m4204(m4687.trim(), url.trim())) {
                                }
                            }
                            throw new Exception(context.getString(R.string.record_already_exists));
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        d43.m4385(cursor);
                        throw th;
                    }
                }
            }
            d43.m4385(query);
            ContentValues contentValues = new ContentValues();
            contentValues.put(BookmarksWriter.TITLE, trim);
            contentValues.put("url", m4687);
            if (userScriptWebsiteSource.getId() <= 0) {
                userScriptWebsiteSource.setId(writableDatabase.insertOrThrow("userscript_website_sources", null, contentValues));
            } else if (writableDatabase.update("userscript_website_sources", contentValues, "id=?", new String[]{String.valueOf(userScriptWebsiteSource.getId())}) <= 0) {
                throw new Exception(context.getString(R.string.some_error_occurred));
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: ۦۜۧ, reason: contains not printable characters */
    public final boolean m6459(List list) {
        boolean z;
        m6433();
        synchronized (this.f8123) {
            boolean[] m6460 = m6460(list, null);
            z = m6460[0];
            if (m6460[1] || !z) {
                m6448();
            }
        }
        m6428();
        m6424(null);
        return z;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x04ed: MOVE (r25 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:372:0x04e9 */
    /* renamed from: ۦۜ۬, reason: contains not printable characters */
    public final boolean[] m6460(java.util.List r31, java.util.Map r32) {
        /*
            Method dump skipped, instructions count: 1571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i.k13.m6460(java.util.List, java.util.Map):boolean[]");
    }

    /* renamed from: ۦۥۗۗ, reason: contains not printable characters */
    public final void m6461() {
        if (this.f8116.compareAndSet(false, true)) {
            j8 j8Var = new j8(this, 11);
            try {
                IntentFilter intentFilter = new IntentFilter("idmp.userscript.SCRIPTS_CHANGED");
                int i2 = Build.VERSION.SDK_INT;
                Context context = this.f8109;
                if (i2 >= 33) {
                    context.registerReceiver(j8Var, intentFilter, 4);
                } else {
                    context.registerReceiver(j8Var, intentFilter);
                }
            } catch (RuntimeException unused) {
            }
        }
    }
}
