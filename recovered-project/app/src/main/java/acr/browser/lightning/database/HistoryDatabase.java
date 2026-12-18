package acr.browser.lightning.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.turbr00t.idm.R;
import i.d43;
import i.p7;
import i.rz0;
import i.xw0;
import i.ym0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* compiled from: RBMods */
@Singleton
/* loaded from: classes.dex */
public class HistoryDatabase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "historyManager";
    private static final int DATABASE_VERSION = 6;
    private static final String KEY_ID = "id";
    private static final String KEY_TIME_VISITED = "time";
    private static final String KEY_TITLE = "title";
    private static final String KEY_URL = "url";
    private static final String TABLE_HISTORY = "history";
    private SQLiteDatabase mDatabase;

    @Inject
    public HistoryDatabase(Context context) {
        super(context.getApplicationContext(), DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 6);
        initialize();
    }

    private void closeCursor(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception unused) {
            }
        }
    }

    private void initialize() {
        p7.m8078().m8122(new ym0(this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initialize$0() {
        try {
            this.mDatabase = getWritableDatabase();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private SQLiteDatabase openIfNecessary() {
        try {
            SQLiteDatabase sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                this.mDatabase = getWritableDatabase();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.mDatabase;
    }

    public boolean beginTransaction() {
        SQLiteDatabase openIfNecessary = openIfNecessary();
        this.mDatabase = openIfNecessary;
        if (openIfNecessary.inTransaction()) {
            return false;
        }
        this.mDatabase.beginTransaction();
        return true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public void close() {
        try {
            SQLiteDatabase sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.mDatabase = null;
            }
        } catch (Throwable unused) {
        }
        super.close();
    }

    public void deleteHistory(long j, long j2) {
        try {
            SQLiteDatabase openIfNecessary = openIfNecessary();
            this.mDatabase = openIfNecessary;
            if (j > 0) {
                if (j2 > 0) {
                    openIfNecessary.delete(TABLE_HISTORY, "time between ? and ?", new String[]{String.valueOf(j), String.valueOf(j2)});
                } else {
                    openIfNecessary.delete(TABLE_HISTORY, "time >= ?", new String[]{String.valueOf(j)});
                }
            } else if (j2 > 0) {
                openIfNecessary.delete(TABLE_HISTORY, "time <= ?", new String[]{String.valueOf(j2)});
            } else {
                openIfNecessary.delete(TABLE_HISTORY, null, null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void deleteHistory(String str) {
        try {
            SQLiteDatabase openIfNecessary = openIfNecessary();
            this.mDatabase = openIfNecessary;
            Locale locale = Locale.ROOT;
            openIfNecessary.execSQL("DELETE FROM history WHERE url like \"http://www." + str + "\" or url like \"http://www." + str + "/%\" or url like \"http://www." + str + "?%\" or  url like \"https://www." + str + "\" or url like \"https://www." + str + "/%\" or url like \"https://www." + str + "?%\" or url like \"http://" + str + "\" or url like \"http://" + str + "/%\" or url like \"http://" + str + "?%\" or  url like \"https://" + str + "\" or url like \"https://" + str + "/%\" or url like \"https://" + str + "?%\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void deleteHistoryItems(Set<String> set) {
        if (set == null || set.size() <= 0) {
            return;
        }
        SQLiteDatabase openIfNecessary = openIfNecessary();
        this.mDatabase = openIfNecessary;
        openIfNecessary.delete(TABLE_HISTORY, d43.m4487(set.size(), KEY_ID), (String[]) set.toArray(new String[0]));
    }

    public void endTransaction() {
        this.mDatabase.endTransaction();
    }

    public List<BookMarkItem> findItemsContaining(String str) {
        ArrayList arrayList = new ArrayList(6);
        if (str != null && str.length() != 0) {
            Cursor cursor = null;
            try {
                this.mDatabase = openIfNecessary();
                String sqlEscapeString = DatabaseUtils.sqlEscapeString("%" + str + '%');
                cursor = this.mDatabase.rawQuery("SELECT * FROM history WHERE title LIKE " + sqlEscapeString + " OR url LIKE " + sqlEscapeString + " ORDER BY time DESC LIMIT 6", null);
                while (cursor.moveToNext()) {
                    BookMarkItem bookMarkItem = new BookMarkItem();
                    bookMarkItem.setId(cursor.getLong(0));
                    bookMarkItem.setUrl(cursor.getString(1));
                    bookMarkItem.setTitle(cursor.getString(2));
                    bookMarkItem.setModifiedDate(cursor.getLong(3));
                    bookMarkItem.setImageId(R.drawable.ic_history);
                    arrayList.add(bookMarkItem);
                }
            } catch (Throwable unused) {
            }
            closeCursor(cursor);
        }
        return arrayList;
    }

    public LinkedHashMap<Long, HistoryRecord> getAllHistoryRecordMap(Context context, String str, long j, long j2, int i2, int i3, xw0 xw0Var) {
        return (LinkedHashMap) getAllHistoryRecordsInternal(context, true, str, j, j2, i2, i3, xw0Var);
    }

    public List<HistoryRecord> getAllHistoryRecords(Context context, String str, long j, long j2, int i2, int i3, xw0 xw0Var) {
        return (List) getAllHistoryRecordsInternal(context, false, str, j, j2, i2, i3, xw0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        r6 = new java.util.ArrayList(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        closeCursor(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (r1.moveToFirst() != false) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (r6.isCancelled() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0029, code lost:
    
        r2 = new acr.browser.lightning.database.HistoryRecord();
        r2.setUrl(r1.getString(0));
        r2.setTitle(r1.getString(1));
        r2.setModifiedDate(r1.getLong(2));
        r0.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004c, code lost:
    
        if (r1.moveToNext() == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<HistoryRecord> getAllHistoryRecordsForExport(xw0 xw0Var) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            SQLiteDatabase openIfNecessary = openIfNecessary();
            this.mDatabase = openIfNecessary;
            cursor = openIfNecessary.rawQuery("SELECT url, title, time FROM history ORDER BY id", null);
        } catch (Throwable unused) {
        }
        closeCursor(cursor);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058 A[Catch: all -> 0x019b, TryCatch #1 {all -> 0x019b, blocks: (B:3:0x0013, B:8:0x0031, B:9:0x004f, B:10:0x0052, B:12:0x0058, B:14:0x0076, B:15:0x0079, B:16:0x008e, B:18:0x0094, B:22:0x00b0, B:24:0x00b5, B:25:0x00bd, B:79:0x003d, B:82:0x004a), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0094 A[Catch: all -> 0x019b, TryCatch #1 {all -> 0x019b, blocks: (B:3:0x0013, B:8:0x0031, B:9:0x004f, B:10:0x0052, B:12:0x0058, B:14:0x0076, B:15:0x0079, B:16:0x008e, B:18:0x0094, B:22:0x00b0, B:24:0x00b5, B:25:0x00bd, B:79:0x003d, B:82:0x004a), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5 A[Catch: all -> 0x019b, TryCatch #1 {all -> 0x019b, blocks: (B:3:0x0013, B:8:0x0031, B:9:0x004f, B:10:0x0052, B:12:0x0058, B:14:0x0076, B:15:0x0079, B:16:0x008e, B:18:0x0094, B:22:0x00b0, B:24:0x00b5, B:25:0x00bd, B:79:0x003d, B:82:0x004a), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAllHistoryRecordsInternal(Context context, boolean z, String str, long j, long j2, int i2, int i3, xw0 xw0Var) {
        Cursor rawQuery;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        Cursor cursor = null;
        Calendar calendar = null;
        ArrayList arrayList2 = null;
        try {
            this.mDatabase = openIfNecessary();
            StringBuilder sb = new StringBuilder("SELECT id, url, title, time FROM history");
            StringBuilder sb2 = new StringBuilder();
            if (j <= 0) {
                if (j2 > 0) {
                    sb2.append("time <= ");
                    sb2.append(j2);
                }
                if (!TextUtils.isEmpty(str)) {
                }
                if (sb2.length() > 0) {
                }
                sb.append(i2 == 3 ? " order by upper(title)" : i2 == 2 ? " order by upper(title) desc" : i2 == 1 ? " order by time" : " order by time desc");
                if (i3 > 0) {
                }
                rawQuery = this.mDatabase.rawQuery(sb.toString(), null);
                if (rawQuery.moveToFirst()) {
                }
                closeCursor(rawQuery);
                if (z) {
                }
            } else if (j2 > 0) {
                sb2.append("time between ");
                sb2.append(j);
                sb2.append(" and ");
                sb2.append(j2);
                if (!TextUtils.isEmpty(str)) {
                    String replaceAll = str.toUpperCase(Locale.ROOT).replaceAll("'", "''").replaceAll("\\\\%", "%").replaceAll("%", "\\\\%");
                    if (sb2.length() > 0) {
                        sb2.append(" and ");
                    }
                    sb2.append("(upper(title) like '%");
                    sb2.append(replaceAll);
                    sb2.append("%' or upper(url) like '%");
                    sb2.append(replaceAll);
                    sb2.append("%')");
                }
                if (sb2.length() > 0) {
                    sb.append(" where ");
                    sb.append((CharSequence) sb2);
                }
                sb.append(i2 == 3 ? " order by upper(title)" : i2 == 2 ? " order by upper(title) desc" : i2 == 1 ? " order by time" : " order by time desc");
                if (i3 > 0) {
                    sb.append(" limit 0, ");
                    sb.append(i3);
                }
                rawQuery = this.mDatabase.rawQuery(sb.toString(), null);
                try {
                    if (rawQuery.moveToFirst()) {
                        if (z) {
                            linkedHashMap = new LinkedHashMap(rawQuery.getCount());
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(rawQuery.getCount());
                            linkedHashMap = null;
                        }
                        Calendar calendar2 = Calendar.getInstance();
                        while (!xw0Var.isCancelled()) {
                            HistoryRecord historyRecord = new HistoryRecord();
                            historyRecord.setId(rawQuery.getLong(0));
                            historyRecord.setUrl(rawQuery.getString(1));
                            historyRecord.setTitle(rawQuery.getString(2));
                            historyRecord.setModifiedDate(rawQuery.getLong(3));
                            historyRecord.setDomain(d43.m4508(historyRecord.getUrl()));
                            Calendar calendar3 = (Calendar) calendar2.clone();
                            calendar3.setTimeInMillis(historyRecord.getModifiedDate());
                            if (i2 == 3 || i2 == 2) {
                                historyRecord.setTime(rz0.m8985(context, calendar3));
                            } else {
                                if (calendar == null || calendar.get(6) != calendar3.get(6) || calendar.get(1) != calendar3.get(1)) {
                                    historyRecord.setHeader(rz0.m8980(context, calendar3, calendar2));
                                }
                                historyRecord.setTime(rz0.m8996(context, calendar3));
                                calendar = calendar3;
                            }
                            if (z) {
                                linkedHashMap.put(Long.valueOf(historyRecord.getId()), historyRecord);
                            } else {
                                arrayList.add(historyRecord);
                            }
                            if (!rawQuery.moveToNext()) {
                                arrayList2 = arrayList;
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(0);
                        closeCursor(rawQuery);
                        return arrayList3;
                    }
                    if (z) {
                        linkedHashMap = new LinkedHashMap(0);
                    } else {
                        linkedHashMap = null;
                        arrayList2 = new ArrayList(0);
                    }
                    closeCursor(rawQuery);
                    return z ? linkedHashMap : arrayList2;
                } catch (Throwable th) {
                    th = th;
                    cursor = rawQuery;
                }
            } else {
                sb2.append("time >= ");
                sb2.append(j);
                if (!TextUtils.isEmpty(str)) {
                }
                if (sb2.length() > 0) {
                }
                sb.append(i2 == 3 ? " order by upper(title)" : i2 == 2 ? " order by upper(title) desc" : i2 == 1 ? " order by time" : " order by time desc");
                if (i3 > 0) {
                }
                rawQuery = this.mDatabase.rawQuery(sb.toString(), null);
                if (rawQuery.moveToFirst()) {
                }
                closeCursor(rawQuery);
                if (z) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        th = th2;
        closeCursor(cursor);
        throw th;
    }

    public int getHistoryItemsCount() {
        int i2 = 0;
        Cursor cursor = null;
        try {
            SQLiteDatabase openIfNecessary = openIfNecessary();
            this.mDatabase = openIfNecessary;
            cursor = openIfNecessary.rawQuery("SELECT count(1) FROM history", null);
            if (cursor.moveToNext()) {
                i2 = cursor.getInt(0);
            }
        } catch (Throwable unused) {
        }
        closeCursor(cursor);
        return i2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE history(id INTEGER PRIMARY KEY,url TEXT,title TEXT,time INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (i2 < 6) {
            try {
                sQLiteDatabase.delete(TABLE_HISTORY, "url like 'data:%'", null);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void setTransactionSuccessful() {
        this.mDatabase.setTransactionSuccessful();
    }

    public void visitHistoryItem(String str, String str2, long j) {
        Throwable th;
        try {
            if (d43.m4238("data:", str)) {
                return;
            }
            this.mDatabase = openIfNecessary();
            ContentValues contentValues = new ContentValues();
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put("title", str2);
            if (j <= 0) {
                j = System.currentTimeMillis();
            }
            contentValues.put(KEY_TIME_VISITED, Long.valueOf(j));
            Cursor cursor = null;
            try {
                Cursor query = this.mDatabase.query(false, TABLE_HISTORY, new String[]{KEY_ID}, "url = ?", new String[]{str}, null, null, null, HomeTabInfo.ALL_FRAG_POS);
                try {
                    String string = query.moveToFirst() ? query.getString(0) : null;
                    closeCursor(query);
                    if (!TextUtils.isEmpty(string)) {
                        this.mDatabase.update(TABLE_HISTORY, contentValues, "id = ?", new String[]{string});
                    } else {
                        contentValues.put("url", str);
                        this.mDatabase.insert(TABLE_HISTORY, null, contentValues);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                    closeCursor(cursor);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable unused) {
        }
    }
}
