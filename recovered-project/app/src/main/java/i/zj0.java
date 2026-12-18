package i;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.os.OperationCanceledException;
import android.text.TextUtils;
import idm.internet.download.manager.adblocker.BadFilterInfo;
import idm.internet.download.manager.adblocker.HideElementInfo;
import idm.internet.download.manager.adblocker.ManualFilterInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zj0 extends SQLiteOpenHelper {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final byte[] f17346 = {1};

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final byte[] f17347 = {2};

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final byte[] f17349 = {3};

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final byte[] f17348 = new byte[0];

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static volatile String[] f17345 = new String[0];

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m10370(SQLiteDatabase sQLiteDatabase, HashSet hashSet, String str) {
        if (hashSet.isEmpty()) {
            return;
        }
        String m4487 = d43.m4487(hashSet.size(), "_id");
        String[] strArr = (String[]) hashSet.toArray(new String[hashSet.size() + (str == null ? 0 : 1)]);
        if (str != null) {
            m4487 = m4487.concat(" and domain = ?");
            strArr[hashSet.size()] = str;
        }
        sQLiteDatabase.delete("hide_element_filters", m4487, strArr);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m10371(SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement != null) {
            try {
                sQLiteStatement.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public static boolean m10372(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        Cursor rawQuery = sQLiteDatabase.rawQuery("pragma table_info(" + str + ")", null);
        do {
            try {
                if (!rawQuery.moveToNext()) {
                    rawQuery.close();
                    return false;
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
        } while (!str2.equalsIgnoreCase(rawQuery.getString(1)));
        rawQuery.close();
        return true;
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static boolean m10373(cp1 cp1Var) {
        byte[] bArr;
        return (cp1Var.f3814 == null || (bArr = cp1Var.f3811) == null || bArr == f17346 || bArr == f17347 || bArr == f17349) ? false : true;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static void m10374(SQLiteDatabase sQLiteDatabase) {
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("select mask, name from filter_sources order by mask desc", null);
            try {
                String[] strArr = new String[0];
                while (rawQuery.moveToNext()) {
                    if (strArr.length == 0) {
                        strArr = new String[rawQuery.getInt(0) + 1];
                    }
                    strArr[rawQuery.getInt(0)] = rawQuery.getString(1);
                }
                f17345 = strArr;
                rawQuery.close();
            } finally {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table filters(_id INTEGER UNIQUE, filter text, source_mask BLOB)");
        sQLiteDatabase.execSQL("create table bad_filters(_id INTEGER UNIQUE, filter text)");
        sQLiteDatabase.execSQL("create table manual_filters(_id INTEGER PRIMARY KEY autoincrement, type INTEGER, filter text)");
        sQLiteDatabase.execSQL("CREATE INDEX manual_filters_filter_idx ON manual_filters(filter)");
        sQLiteDatabase.execSQL("create table if not exists hide_element_filters(_id INTEGER PRIMARY KEY autoincrement, domain text COLLATE NOCASE, selector text COLLATE BINARY, enabled INTEGER NOT NULL DEFAULT 1)");
        sQLiteDatabase.execSQL("CREATE INDEX if not exists hide_element_filters_domain_idx ON hide_element_filters(domain)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX if not exists hide_element_filters_domain_selector_idx ON hide_element_filters(domain, selector)");
        sQLiteDatabase.execSQL("create table filter_sources(_id text, name text, mask INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        m10374(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (sQLiteDatabase.getVersion() < i3) {
            if (i2 < 6) {
                if (i2 > 1) {
                    sQLiteDatabase.execSQL("drop table if exists hide_element_filters");
                    sQLiteDatabase.execSQL("drop table if exists filter_sources");
                    if (m10372("filters", "source_mask", sQLiteDatabase)) {
                        try {
                            sQLiteDatabase.execSQL("alter table filters drop column source_mask");
                        } catch (SQLiteException unused) {
                        }
                    }
                }
                sQLiteDatabase.execSQL("create table if not exists hide_element_filters(_id INTEGER PRIMARY KEY autoincrement, domain text COLLATE NOCASE, selector text COLLATE BINARY, enabled INTEGER NOT NULL DEFAULT 1)");
                sQLiteDatabase.execSQL("CREATE INDEX if not exists hide_element_filters_domain_idx ON hide_element_filters(domain)");
                sQLiteDatabase.execSQL("CREATE UNIQUE INDEX if not exists hide_element_filters_domain_selector_idx ON hide_element_filters(domain, selector)");
                ArrayList arrayList = new ArrayList();
                Cursor cursor = null;
                try {
                    Cursor rawQuery = sQLiteDatabase.rawQuery("select _id, filter from manual_filters where type = ?", new String[]{String.valueOf(1)});
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (rawQuery.moveToNext()) {
                            String string = rawQuery.getString(1);
                            if (!TextUtils.isEmpty(string) && e.m4999(string, sb, null) == bk0.COSMETIC) {
                                arrayList.add(rawQuery.getString(0));
                            }
                        }
                        d43.m4385(rawQuery);
                        ContentValues contentValues = new ContentValues(1);
                        contentValues.put("type", (Integer) 2);
                        int i4 = 0;
                        while (i4 < arrayList.size()) {
                            int i5 = i4 + 99;
                            List subList = arrayList.subList(i4, Math.min(i5, arrayList.size()));
                            sQLiteDatabase.update("manual_filters", contentValues, d43.m4487(subList.size(), "_id"), (String[]) subList.toArray(new String[0]));
                            i4 = i5;
                        }
                        sQLiteDatabase.execSQL(m10372("filters", "source_mask", sQLiteDatabase) ? "update filters set source_mask = X''" : "alter table filters add column source_mask BLOB");
                        sQLiteDatabase.execSQL("create table filter_sources(_id text, name text, mask INTEGER)");
                    } catch (Throwable th) {
                        th = th;
                        cursor = rawQuery;
                        d43.m4385(cursor);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (i2 >= 7 || m10372("hide_element_filters", "enabled", sQLiteDatabase)) {
                return;
            }
            sQLiteDatabase.execSQL("alter table hide_element_filters add column enabled INTEGER NOT NULL DEFAULT 1");
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m10375(String str) {
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().rawQuery("select count(1) from manual_filters where upper(filter) = ? limit 1 collate nocase", new String[]{str.toUpperCase(Locale.ROOT)});
            boolean z = false;
            if (cursor.moveToNext()) {
                if (cursor.getInt(0) > 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m10376(Collection collection, String str) {
        SQLiteDatabase sQLiteDatabase;
        int i2;
        int i3;
        if (collection == null || collection.size() == 0) {
            return;
        }
        try {
            sQLiteDatabase = getWritableDatabase();
            try {
                if (sQLiteDatabase.inTransaction()) {
                    i2 = 0;
                } else {
                    sQLiteDatabase.beginTransaction();
                    i2 = 1;
                }
                i3 = 99 - (str != null ? 1 : 0);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = null;
        }
        try {
            HashSet hashSet = new HashSet(Math.min(collection.size(), i3));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                if (l != null && l.longValue() > 0) {
                    hashSet.add(String.valueOf(l));
                    if (hashSet.size() >= i3) {
                        m10370(sQLiteDatabase, hashSet, str);
                        hashSet.clear();
                    }
                }
            }
            if (hashSet.size() > 0) {
                m10370(sQLiteDatabase, hashSet, str);
            }
            if (i2 != 0) {
                sQLiteDatabase.setTransactionSuccessful();
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            r0 = i2;
            if (sQLiteDatabase != null && r0 != 0) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m10377(Collection collection) {
        if (collection == null || collection.size() == 0) {
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        HashSet hashSet = new HashSet(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ManualFilterInfo manualFilterInfo = (ManualFilterInfo) it.next();
            if (manualFilterInfo != null && manualFilterInfo.getId() > 0) {
                hashSet.add(String.valueOf(manualFilterInfo.getId()));
                if (hashSet.size() > 99) {
                    writableDatabase.delete("manual_filters", d43.m4487(hashSet.size(), "_id"), (String[]) hashSet.toArray(new String[0]));
                    hashSet.clear();
                }
            }
        }
        if (hashSet.size() > 0) {
            writableDatabase.delete("manual_filters", d43.m4487(hashSet.size(), "_id"), (String[]) hashSet.toArray(new String[0]));
            hashSet.clear();
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final ArrayList m10378(String str) {
        ArrayList arrayList;
        try {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            StringBuilder sb = new StringBuilder("select _id, domain, selector, enabled from hide_element_filters");
            sb.append(str == null ? "" : " where domain = ?");
            sb.append(" order by _id");
            Cursor rawQuery = readableDatabase.rawQuery(sb.toString(), str == null ? null : new String[]{HideElementInfo.normalizeDomain(str)});
            if (rawQuery.getCount() > 0) {
                arrayList = new ArrayList(rawQuery.getCount());
                while (rawQuery.moveToNext()) {
                    boolean z = true;
                    HideElementInfo hideElementInfo = new HideElementInfo(rawQuery.getInt(0), rawQuery.getString(1), rawQuery.getString(2));
                    if (rawQuery.getInt(3) == 0) {
                        z = false;
                    }
                    hideElementInfo.setEnabled(z);
                    arrayList.add(hideElementInfo);
                }
            } else {
                arrayList = new ArrayList(0);
            }
            d43.m4385(rawQuery);
            return arrayList;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                throw th;
            } catch (Throwable th2) {
                d43.m4385(null);
                throw th2;
            }
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final HashSet m10379() {
        HashSet hashSet;
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("select _id from bad_filters", null);
            if (rawQuery.getCount() > 0) {
                hashSet = new HashSet(rawQuery.getCount());
                while (rawQuery.moveToNext()) {
                    hashSet.add(Integer.valueOf(rawQuery.getInt(0)));
                }
            } else {
                hashSet = new HashSet(0);
            }
            d43.m4385(rawQuery);
            return hashSet;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                throw th;
            } catch (Throwable th2) {
                d43.m4385(null);
                throw th2;
            }
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final ArrayList m10380() {
        return m10378(null);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final ArrayList m10381() {
        ArrayList arrayList;
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("select _id, filter from bad_filters", null);
            if (rawQuery.getCount() > 0) {
                arrayList = new ArrayList(rawQuery.getCount());
                while (rawQuery.moveToNext()) {
                    arrayList.add(new BadFilterInfo(rawQuery.getInt(0), rawQuery.getString(1)));
                }
            } else {
                arrayList = new ArrayList(0);
            }
            d43.m4385(rawQuery);
            return arrayList;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                throw th;
            } catch (Throwable th2) {
                d43.m4385(null);
                throw th2;
            }
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final ArrayList m10382() {
        ArrayList arrayList;
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("select _id, filter from manual_filters order by _id", null);
            if (rawQuery.getCount() > 0) {
                arrayList = new ArrayList(rawQuery.getCount());
                while (rawQuery.moveToNext()) {
                    arrayList.add(new ManualFilterInfo(rawQuery.getInt(0), rawQuery.getString(1)));
                }
            } else {
                arrayList = new ArrayList(0);
            }
            d43.m4385(rawQuery);
            return arrayList;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                throw th;
            } catch (Throwable th2) {
                d43.m4385(null);
                throw th2;
            }
        }
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final int m10383() {
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().rawQuery("select count(1) from manual_filters", null);
            return cursor.moveToNext() ? cursor.getInt(0) : 0;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final long m10384(String str, String str2) {
        Cursor rawQuery;
        String normalizeDomain = HideElementInfo.normalizeDomain(str);
        Cursor cursor = null;
        String trim = str2 == null ? null : str2.trim();
        if (TextUtils.isEmpty(normalizeDomain) || TextUtils.isEmpty(trim)) {
            return 0L;
        }
        try {
            rawQuery = getReadableDatabase().rawQuery("select 1 from hide_element_filters where domain = ? and selector = ? COLLATE BINARY limit 1", new String[]{HideElementInfo.normalizeDomain(normalizeDomain), trim.trim()});
        } catch (Throwable th) {
            th = th;
        }
        try {
            boolean z = false;
            if (rawQuery.moveToNext()) {
                if (rawQuery.getInt(0) > 0) {
                    z = true;
                }
            }
            d43.m4385(rawQuery);
            if (z) {
                getWritableDatabase().execSQL("update hide_element_filters set enabled = 1 where domain = ? and selector = ? COLLATE BINARY and enabled = 0", new Object[]{normalizeDomain, trim});
                return 0L;
            }
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("domain", normalizeDomain);
            contentValues.put("selector", trim);
            return getWritableDatabase().insertWithOnConflict("hide_element_filters", null, contentValues, 4);
        } catch (Throwable th2) {
            th = th2;
            cursor = rawQuery;
            d43.m4385(cursor);
            throw th;
        }
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final void m10385(Collection collection, boolean z) {
        SQLiteDatabase sQLiteDatabase;
        SQLiteStatement sQLiteStatement = null;
        boolean z2 = false;
        try {
            sQLiteDatabase = getWritableDatabase();
            try {
                if (!sQLiteDatabase.inTransaction()) {
                    sQLiteDatabase.beginTransaction();
                    z2 = true;
                }
                if (z) {
                    sQLiteDatabase.delete("hide_element_filters", null, null);
                    try {
                        sQLiteDatabase.execSQL("delete from sqlite_sequence where name='hide_element_filters'");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (!d43.m4747(collection)) {
                    sQLiteStatement = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO hide_element_filters(domain, selector, enabled) VALUES (?, ?, ?)");
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        HideElementInfo hideElementInfo = (HideElementInfo) it.next();
                        if (Thread.currentThread().isInterrupted()) {
                            throw new OperationCanceledException();
                        }
                        if (hideElementInfo != null && !TextUtils.isEmpty(hideElementInfo.getDomain()) && !TextUtils.isEmpty(hideElementInfo.getSelector())) {
                            sQLiteStatement.clearBindings();
                            sQLiteStatement.bindString(1, hideElementInfo.getDomain());
                            sQLiteStatement.bindString(2, hideElementInfo.getSelector());
                            sQLiteStatement.bindLong(3, hideElementInfo.isEnabled() ? 1L : 0L);
                            sQLiteStatement.executeInsert();
                        }
                    }
                }
                if (z2) {
                    sQLiteDatabase.setTransactionSuccessful();
                }
                m10371(sQLiteStatement);
                if (z2) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    throw th;
                } catch (Throwable th3) {
                    m10371(null);
                    if (sQLiteDatabase != null && z2) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabase = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0092, code lost:
    
        if (r15 != false) goto L41;
     */
    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m10386(Collection collection, boolean z) {
        SQLiteDatabase sQLiteDatabase;
        boolean z2;
        bk0 m4999;
        SQLiteStatement sQLiteStatement = null;
        boolean z3 = false;
        try {
            sQLiteDatabase = getWritableDatabase();
            try {
                if (sQLiteDatabase.inTransaction()) {
                    z2 = false;
                } else {
                    sQLiteDatabase.beginTransaction();
                    z2 = true;
                }
                if (z) {
                    try {
                        sQLiteDatabase.delete("manual_filters", null, null);
                        try {
                            sQLiteDatabase.execSQL("delete from sqlite_sequence where name='manual_filters'");
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z3 = z2;
                        try {
                            th.printStackTrace();
                            throw th;
                        } catch (Throwable th3) {
                            m10371(null);
                            if (sQLiteDatabase != null && z3) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Throwable unused) {
                                }
                            }
                            throw th3;
                        }
                    }
                }
                if (collection != null && collection.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    ArrayList arrayList = new ArrayList(4);
                    sQLiteStatement = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO manual_filters(type, filter) VALUES (?, ?)");
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (Thread.currentThread().isInterrupted()) {
                            throw new OperationCanceledException();
                        }
                        if (str != null && (m4999 = e.m4999(str, sb, arrayList)) != bk0.NOT_SUPPORTED) {
                            bk0 bk0Var = bk0.HOSTS;
                            int size = m4999 == bk0Var ? arrayList.size() : 1;
                            for (int i2 = 0; i2 < size; i2++) {
                                long j = m4999.f3310;
                                String str2 = m4999 == bk0Var ? (String) arrayList.get(i2) : str;
                                sQLiteStatement.clearBindings();
                                sQLiteStatement.bindLong(1, j);
                                sQLiteStatement.bindString(2, str2);
                                sQLiteStatement.executeInsert();
                            }
                        }
                    }
                }
                d43.m4222(System.currentTimeMillis());
                if (z2) {
                    sQLiteDatabase.setTransactionSuccessful();
                }
                d43.m4465(true);
                long m4575 = d43.m4575();
                m10371(sQLiteStatement);
                if (z2) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused2) {
                    }
                }
                return m4575;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            sQLiteDatabase = null;
        }
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final void m10387(List list) {
        SQLiteDatabase sQLiteDatabase;
        SQLiteStatement sQLiteStatement = null;
        boolean z = false;
        try {
            sQLiteDatabase = getWritableDatabase();
            try {
                if (!sQLiteDatabase.inTransaction()) {
                    sQLiteDatabase.beginTransaction();
                    z = true;
                }
                if (list.size() > 0) {
                    sQLiteStatement = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO bad_filters(_id, filter) VALUES (?, ?)");
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        BadFilterInfo badFilterInfo = (BadFilterInfo) it.next();
                        if (Thread.currentThread().isInterrupted()) {
                            throw new OperationCanceledException();
                        }
                        if (badFilterInfo != null && badFilterInfo.getFilter() != null) {
                            long id = badFilterInfo.getId();
                            String filter = badFilterInfo.getFilter();
                            sQLiteStatement.clearBindings();
                            sQLiteStatement.bindLong(1, id);
                            sQLiteStatement.bindString(2, filter);
                            sQLiteStatement.executeInsert();
                        }
                    }
                }
                if (z) {
                    sQLiteDatabase.setTransactionSuccessful();
                }
                m10371(sQLiteStatement);
                if (!z) {
                    return;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    if (sQLiteDatabase == null || !z) {
                        return;
                    }
                    sQLiteDatabase.endTransaction();
                } finally {
                    m10371(null);
                    if (sQLiteDatabase != null && 0 != 0) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = null;
        }
        try {
            sQLiteDatabase.endTransaction();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final void m10388(cp1 cp1Var) {
        String str;
        byte[] bArr;
        Cursor rawQuery = getReadableDatabase().rawQuery("select filter, source_mask from filters where _id = ? limit 1", new String[]{String.valueOf(cp1Var.m4042())});
        try {
            if (rawQuery.moveToFirst()) {
                str = rawQuery.getString(0);
                bArr = rawQuery.getBlob(1);
            } else {
                str = null;
                bArr = null;
            }
            rawQuery.close();
            if (cp1Var.f3814 == null) {
                cp1Var.f3814 = d43.m4429(str);
            }
            if (bArr == null) {
                bArr = f17348;
            }
            byte[] bArr2 = cp1Var.f3811;
            if (bArr2 == f17346 || bArr2 == f17347 || bArr2 == f17349) {
                bArr = Arrays.copyOf(bArr, Math.max(bArr.length, 1));
                bArr[0] = (byte) (bArr2[0] | bArr[0]);
            }
            cp1Var.f3811 = bArr;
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

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final void m10389(xg1 xg1Var, xw0 xw0Var) {
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().rawQuery("select type, filter from manual_filters order by _id", null);
            xg1Var.totalCount(cursor.getCount());
            while (cursor.moveToNext() && !xw0Var.isCancelled()) {
                int i2 = cursor.getInt(0);
                bk0 bk0Var = bk0.NETWORK;
                bk0 bk0Var2 = bk0.HOSTS;
                bk0 bk0Var3 = bk0.COSMETIC;
                bk0 bk0Var4 = i2 == 1 ? bk0Var : i2 == 2 ? bk0Var3 : i2 == 3 ? bk0Var2 : bk0.NOT_SUPPORTED;
                if (bk0Var4 == bk0Var) {
                    xg1Var.processNetworkFilter(cursor.getString(1));
                } else if (bk0Var4 == bk0Var2) {
                    xg1Var.processNetworkHost(cursor.getString(1));
                } else if (bk0Var4 == bk0Var3) {
                    xg1Var.processCosmeticFilter(cursor.getString(1));
                }
            }
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final HashSet m10390() {
        HashSet hashSet;
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("select filter from manual_filters", null);
            if (rawQuery.getCount() > 0) {
                hashSet = new HashSet(rawQuery.getCount());
                while (rawQuery.moveToNext()) {
                    hashSet.add(Integer.valueOf(rawQuery.getString(0).toUpperCase(Locale.ROOT).hashCode()));
                }
            } else {
                hashSet = new HashSet(0);
            }
            d43.m4385(rawQuery);
            return hashSet;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                throw th;
            } catch (Throwable th2) {
                d43.m4385(null);
                throw th2;
            }
        }
    }
}
