package i;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.TorrentFile;
import com.aspsine.multithreaddownload.Tracker;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.aspsine.multithreaddownload.util.Resume;
import com.frostwire.jlibtorrent.AnnounceEntry;
import com.frostwire.jlibtorrent.FileStorage;
import com.frostwire.jlibtorrent.Priority;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.string_vector;
import com.google.android.material.card.MaterialCardViewHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class om2 implements sb2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f10826;

    public om2(Context context) {
        SQLiteOpenHelper sQLiteOpenHelper = new SQLiteOpenHelper(context, "download.db", (SQLiteDatabase.CursorFactory) null, 81);
        sQLiteOpenHelper.setWriteAheadLoggingEnabled(true);
        this.f10826 = sQLiteOpenHelper;
    }

    public om2(Looper looper) {
        this.f10826 = new Handler(looper);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static int m7689(SQLiteDatabase sQLiteDatabase) {
        int i2 = 0;
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.rawQuery("select count(1) from adblocker_filter_source_details", null);
            if (cursor.moveToNext()) {
                i2 = cursor.getInt(0);
            }
        } catch (Throwable unused) {
        }
        d43.m4385(cursor);
        return i2;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static ArrayList m7690(SQLiteDatabase sQLiteDatabase, boolean z, AtomicInteger atomicInteger) {
        ArrayList arrayList;
        boolean z2 = false;
        Cursor cursor = null;
        try {
            try {
                cursor = sQLiteDatabase.rawQuery("select * from adblocker_filter_source_details order by order_id", null);
                arrayList = new ArrayList(cursor.getCount());
                HashMap hashMap = new HashMap(cursor.getCount());
                while (cursor.moveToNext()) {
                    AdblockerListSource adblockerListSource = new AdblockerListSource(cursor.getString(cursor.getColumnIndex("uuid")), cursor.getInt(cursor.getColumnIndex("order_id")));
                    adblockerListSource.setEnabled(cursor.getInt(cursor.getColumnIndex("enabled")) == 1);
                    adblockerListSource.setTrusted(cursor.getInt(cursor.getColumnIndex("trusted")) == 1);
                    adblockerListSource.setName(cursor.getString(cursor.getColumnIndex("name")));
                    adblockerListSource.setSourceType(cursor.getInt(cursor.getColumnIndex("source_type")));
                    adblockerListSource.setSourceUrl(cursor.getString(cursor.getColumnIndex("source_url")));
                    adblockerListSource.setSourceSize(cursor.getLong(cursor.getColumnIndex("source_size")));
                    adblockerListSource.setSourceLastModified(cursor.getLong(cursor.getColumnIndex("source_last_modified")));
                    adblockerListSource.setLocalPath(cursor.getString(cursor.getColumnIndex("local_path")));
                    adblockerListSource.setLocalSize(cursor.getLong(cursor.getColumnIndex("local_size")));
                    adblockerListSource.setLocalLastUpdated(cursor.getLong(cursor.getColumnIndex("local_last_updated")));
                    adblockerListSource.setTotalFilterCount(cursor.getInt(cursor.getColumnIndex("total_filter_count")));
                    adblockerListSource.setLastStatusText(cursor.getString(cursor.getColumnIndex("last_status_text")));
                    adblockerListSource.setLocalFileExists(d43.m4423(adblockerListSource.getLocalPath(true)));
                    if (adblockerListSource.getOrderId() > atomicInteger.get()) {
                        atomicInteger.set(adblockerListSource.getOrderId());
                    }
                    if (TextUtils.isEmpty(adblockerListSource.getLocalPath(false))) {
                        String m7846 = d43.m4567(d43.f4112).m7846(adblockerListSource.getUuid());
                        if (!TextUtils.isEmpty(m7846)) {
                            adblockerListSource.setLocalPath(m7846);
                            hashMap.put(adblockerListSource.getUuid(), m7846);
                        }
                    }
                    arrayList.add(adblockerListSource);
                }
                if (z) {
                    try {
                        if (hashMap.size() > 0) {
                            String m7897 = d43.m4567(d43.f4112).m7897();
                            try {
                                if (!TextUtils.isEmpty(m7897) && new lx0(m7897).m7005()) {
                                    d43.m4567(d43.f4112).m7897();
                                    if (!sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.beginTransaction();
                                        z2 = true;
                                    }
                                    try {
                                        for (Map.Entry entry : hashMap.entrySet()) {
                                            sQLiteDatabase.execSQL("update adblocker_filter_source_details set local_path = ? where uuid = ?", new Object[]{entry.getValue(), entry.getKey()});
                                        }
                                        if (z2) {
                                            sQLiteDatabase.setTransactionSuccessful();
                                            sQLiteDatabase.endTransaction();
                                        }
                                    } catch (Throwable th) {
                                        if (z2) {
                                            try {
                                                sQLiteDatabase.endTransaction();
                                            } catch (Throwable unused) {
                                            }
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable unused2) {
                            }
                            hashMap.clear();
                        }
                    } catch (Throwable unused3) {
                    }
                }
            } finally {
                d43.m4385(cursor);
            }
        } catch (Throwable unused4) {
            arrayList = new ArrayList(0);
        }
        return arrayList;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m7691(StringBuilder sb, String str, boolean z) {
        sb.append(z ? 1 : 0);
        sb.append(" as ");
        sb.append(str);
        sb.append(",");
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m7692(String str, StringBuilder sb) {
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append('\'');
        sb.append(str.toUpperCase(Locale.ROOT).replace("'", "''"));
        sb.append('\'');
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m7693(StringBuilder sb, String str, long j, boolean z) {
        sb.append(j);
        sb.append(" as ");
        sb.append(str);
        if (z) {
            sb.append(",");
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m7694(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m7695(String str, String str2, boolean z, StringBuilder sb) {
        sb.append("'");
        vs1.m9756(sb, str2 == null ? "" : str2.replaceAll("'", "''"), "' as ", str);
        if (z) {
            sb.append(",");
        }
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static void m7696(SQLiteDatabase sQLiteDatabase, LinkedHashMap linkedHashMap) {
        boolean z;
        if (sQLiteDatabase.inTransaction()) {
            z = false;
        } else {
            sQLiteDatabase.beginTransaction();
            z = true;
        }
        try {
            Boolean bool = null;
            sQLiteDatabase.delete("url_app_mapping_details", null, null);
            try {
                sQLiteDatabase.execSQL("delete from sqlite_sequence where name='url_app_mapping_details'");
            } catch (Exception unused) {
            }
            StringBuilder sb = new StringBuilder("insert into url_app_mapping_details(domain,mapping) select ");
            loop0: while (true) {
                int i2 = 0;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    m7695("domain", (String) entry.getKey(), true, sb);
                    m7695("mapping", (String) entry.getValue(), false, sb);
                    sb.append(" union all select ");
                    i2++;
                    if (i2 >= 450) {
                        break;
                    } else {
                        bool = Boolean.FALSE;
                    }
                }
                bool = Boolean.TRUE;
                sQLiteDatabase.execSQL(sb.substring(0, sb.length() - 18));
                sb.setLength(0);
                sb.append("insert into url_app_mapping_details(domain,mapping) select ");
            }
            if (bool != null && !bool.booleanValue()) {
                sQLiteDatabase.execSQL(sb.substring(0, sb.length() - 18));
            }
            if (z) {
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th) {
            if (z) {
                sQLiteDatabase.endTransaction();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static void m7697(SQLiteDatabase sQLiteDatabase, boolean z) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Cursor cursor = null;
            if (z) {
                try {
                    Cursor rawQuery = sQLiteDatabase.rawQuery("select domain, mapping from url_app_mapping_details order by _id", null);
                    while (rawQuery.moveToNext()) {
                        try {
                            linkedHashMap.put(rawQuery.getString(rawQuery.getColumnIndex("domain")), rawQuery.getString(rawQuery.getColumnIndex("mapping")));
                        } catch (Throwable th) {
                            th = th;
                            cursor = rawQuery;
                            d43.m4385(cursor);
                            throw th;
                        }
                    }
                    d43.m4385(rawQuery);
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(d43.f4112.getAssets().open("domain_app_mapping.txt")));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            d43.m4387(bufferedReader);
                            m7696(sQLiteDatabase, linkedHashMap);
                            linkedHashMap.clear();
                            return;
                        }
                        String[] split = readLine.trim().split("\\s+");
                        if (split.length >= 2) {
                            String m4508 = d43.m4508(split[0].trim());
                            String trim = split[1].trim();
                            if (!TextUtils.isEmpty(m4508) && !TextUtils.isEmpty(trim) && !"intent".equalsIgnoreCase(m4508) && !linkedHashMap.containsKey(m4508)) {
                                linkedHashMap.put(m4508, trim);
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = bufferedReader;
                        d43.m4387(cursor);
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static ArrayList m7698(SQLiteDatabase sQLiteDatabase, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.rawQuery("select * from threads where upper(tag) = ? order by id asc", new String[]{str.toUpperCase(Locale.ROOT)});
            while (cursor.moveToNext()) {
                ThreadInfo threadInfo = new ThreadInfo();
                threadInfo.f1790 = cursor.getInt(cursor.getColumnIndex("id"));
                threadInfo.m2644(cursor.getString(cursor.getColumnIndex("tag")));
                threadInfo.f1792 = cursor.getLong(cursor.getColumnIndex("end"));
                threadInfo.f1793 = cursor.getLong(cursor.getColumnIndex("start"));
                threadInfo.f1787 = cursor.getLong(cursor.getColumnIndex("finished"));
                threadInfo.f1788 = cursor.getLong(cursor.getColumnIndex("length"));
                threadInfo.f1802 = cursor.getString(cursor.getColumnIndex("uri"));
                threadInfo.f1803 = cursor.getString(cursor.getColumnIndex("uri_resoluted"));
                threadInfo.f1789 = cursor.getLong(cursor.getColumnIndex("position"));
                try {
                    threadInfo.f1797 = cursor.getString(cursor.getColumnIndex("m3u8key"));
                } catch (Throwable unused) {
                }
                threadInfo.f1795 = cursor.getString(cursor.getColumnIndex("m3u8iv"));
                threadInfo.f1796 = cursor.getInt(cursor.getColumnIndex("split_file_type"));
                boolean z = true;
                if (cursor.getInt(cursor.getColumnIndex("has_byte_range")) != 1) {
                    z = false;
                }
                threadInfo.f1798 = z;
                threadInfo.O = cursor.getString(cursor.getColumnIndex("content_encoding"));
                threadInfo.f1799 = cursor.getInt(cursor.getColumnIndex("m3u8_thread_type"));
                threadInfo.f1794 = cursor.getString(cursor.getColumnIndex("m3u8_raw_url"));
                arrayList.add(threadInfo);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static void m7699(SQLiteDatabase sQLiteDatabase) {
        boolean z;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        if (sQLiteDatabase.inTransaction()) {
            z = false;
        } else {
            sQLiteDatabase.beginTransaction();
            z = true;
        }
        try {
            String str = d43.f4098;
            HashMap hashMap = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{str, 1, "1DM filters", 2, "https://www.apps2sd.info/idm/filters.txt", d43.m4567(d43.f4112).m7846(str), 1});
        } catch (Throwable unused) {
        }
        try {
            HashMap hashMap2 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID2", 1, "EasyList", 2, "https://easylist.to/easylist/easylist.txt", d43.m4567(d43.f4112).m7846("UUID2"), 2});
        } catch (Throwable unused2) {
        }
        try {
            HashMap hashMap3 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID3", 1, "uBlock filters", 2, "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/filters.txt", d43.m4567(d43.f4112).m7846("UUID3"), 3});
        } catch (Throwable unused3) {
        }
        try {
            HashMap hashMap4 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID4", 1, "AdGuard Base filter", 2, "https://filters.adtidy.org/extension/ublock/filters/2_without_easylist.txt", d43.m4567(d43.f4112).m7846("UUID4"), 4});
        } catch (Throwable unused4) {
        }
        try {
            HashMap hashMap5 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID5", 1, "EasyPrivacy", 2, "https://easylist.to/easylist/easyprivacy.txt", d43.m4567(d43.f4112).m7846("UUID5"), 5});
        } catch (Throwable unused5) {
        }
        try {
            HashMap hashMap6 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID6", 1, "Peter Lowe's Ad and tracking server list", 2, "https://pgl.yoyo.org/adservers/serverlist.php?hostformat=hosts&showintro=1&mimetype=plaintext", d43.m4567(d43.f4112).m7846("UUID6"), 6});
        } catch (Throwable unused6) {
        }
        try {
            HashMap hashMap7 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID7", 1, "AakList (Anti-Adblock Killer)", 2, "https://raw.githubusercontent.com/reek/anti-adblock-killer/master/anti-adblock-killer-filters.txt", d43.m4567(d43.f4112).m7846("UUID7"), 7});
        } catch (Throwable unused7) {
        }
        try {
            HashMap hashMap8 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID8", 1, "Adblock Warning Removal List", 2, "https://easylist-downloads.adblockplus.org/antiadblockfilters.txt", d43.m4567(d43.f4112).m7846("UUID8"), 8});
        } catch (Throwable unused8) {
        }
        try {
            HashMap hashMap9 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID9", 1, "uBlock filters – Unbreak", 2, "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/unbreak.txt", d43.m4567(d43.f4112).m7846("UUID9"), 9});
        } catch (Throwable unused9) {
        }
        try {
            HashMap hashMap10 = v4.f14974;
            num = 1;
            try {
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID10", 1, "AdGuard Mobile Ads filter", 2, "https://filters.adtidy.org/extension/ublock/filters/11.txt", d43.m4567(d43.f4112).m7846("UUID10"), 10});
            } catch (Throwable unused10) {
            }
        } catch (Throwable unused11) {
            num = 1;
        }
        try {
            HashMap hashMap11 = v4.f14974;
            num2 = 0;
            try {
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID11", null, "uBlock filters – Badware risks", 2, "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/badware.txt", d43.m4567(d43.f4112).m7846("UUID11"), 11});
            } catch (Throwable unused12) {
            }
        } catch (Throwable unused13) {
            num2 = 0;
        }
        try {
            HashMap hashMap12 = v4.f14974;
            num3 = num2;
            try {
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID12", num2, "uBlock filters – Privacy", 2, "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/privacy.txt", d43.m4567(d43.f4112).m7846("UUID12"), 12});
            } catch (Throwable unused14) {
            }
        } catch (Throwable unused15) {
            num3 = num2;
        }
        try {
            HashMap hashMap13 = v4.f14974;
            Integer num7 = num;
            try {
                num = num7;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID13", num7, "uBlock filters – Resource abuse", 2, "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/resource-abuse.txt", d43.m4567(d43.f4112).m7846("UUID13"), 13});
            } catch (Throwable unused16) {
                num = num7;
            }
        } catch (Throwable unused17) {
        }
        try {
            HashMap hashMap14 = v4.f14974;
            Integer num8 = num3;
            try {
                num3 = num8;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID14", num8, "Online Malicious URL Blocklist", 2, "https://malware-filter.gitlab.io/malware-filter/urlhaus-filter-online.txt", d43.m4567(d43.f4112).m7846("UUID14"), 14});
            } catch (Throwable unused18) {
                num3 = num8;
            }
        } catch (Throwable unused19) {
        }
        try {
            HashMap hashMap15 = v4.f14974;
            num4 = num;
            try {
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID15", num4, "AdGuard Annoyances", 2, "https://filters.adtidy.org/extension/ublock/filters/14.txt", d43.m4567(d43.f4112).m7846("UUID15"), 15});
            } catch (Throwable unused20) {
            }
        } catch (Throwable unused21) {
            num4 = num;
        }
        try {
            HashMap hashMap16 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID16", num4, "Fanboy's Annoyance List", 2, "https://secure.fanboy.co.nz/fanboy-annoyance.txt", d43.m4567(d43.f4112).m7846("UUID16"), 16});
        } catch (Throwable unused22) {
        }
        try {
            HashMap hashMap17 = v4.f14974;
            num5 = num4;
            try {
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID17", num4, "uBlock filters – Annoyances", 2, "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/annoyances-others.txt", d43.m4567(d43.f4112).m7846("UUID17"), 17});
            } catch (Throwable unused23) {
            }
        } catch (Throwable unused24) {
            num5 = num4;
        }
        try {
            HashMap hashMap18 = v4.f14974;
            sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID18", num3, "Easylist Cookie List", 2, "https://secure.fanboy.co.nz/fanboy-cookiemonster.txt", d43.m4567(d43.f4112).m7846("UUID18"), 18});
        } catch (Throwable unused25) {
        }
        try {
            m7702(sQLiteDatabase, true);
            try {
                HashMap hashMap19 = v4.f14974;
                num6 = num5;
                try {
                    sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID26", num6, "OISD Abp Full", 2, "https://abp.oisd.nl", d43.m4567(d43.f4112).m7846("UUID26"), 26});
                } catch (Throwable unused26) {
                }
            } catch (Throwable unused27) {
                num6 = num5;
            }
            try {
                HashMap hashMap20 = v4.f14974;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID27", num6, "FFAdblock (Anti-Adblock Killer)", 2, "https://raw.githubusercontent.com/bogachenko/fuckfuckadblock/master/fuckfuckadblock.txt", d43.m4567(d43.f4112).m7846("UUID27"), 27});
            } catch (Throwable unused28) {
            }
            m7701(sQLiteDatabase, true);
            m7700(sQLiteDatabase);
            if (z) {
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th) {
            if (z) {
                sQLiteDatabase.endTransaction();
            }
            throw th;
        }
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static void m7700(SQLiteDatabase sQLiteDatabase) {
        String[][] strArr = {new String[]{d43.f4098, "https://www.apps2sd.info/idm/filters.txt"}, new String[]{"UUID3", "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/filters.txt"}, new String[]{"UUID4", "https://filters.adtidy.org/extension/ublock/filters/2_without_easylist.txt"}, new String[]{"UUID9", "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/unbreak.txt"}, new String[]{"UUID10", "https://filters.adtidy.org/extension/ublock/filters/11.txt"}, new String[]{"UUID11", "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/badware.txt"}, new String[]{"UUID12", "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/privacy.txt"}, new String[]{"UUID13", "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/resource-abuse.txt"}, new String[]{"UUID15", "https://filters.adtidy.org/extension/ublock/filters/14.txt"}, new String[]{"UUID17", "https://raw.githubusercontent.com/uBlockOrigin/uAssets/master/filters/annoyances-others.txt"}, new String[]{"UUID21", "https://filters.adtidy.org/windows/filters/13.txt?id=13"}, new String[]{"UUID23", "https://filters.adtidy.org/windows/filters/1.txt?id=1"}, new String[]{"UUID24", "https://filters.adtidy.org/extension/ublock/filters/9.txt"}, new String[]{"UUID28", "https://ublockorigin.github.io/uAssets/filters/quick-fixes.txt"}, new String[]{"UUID29", "https://filters.adtidy.org/extension/ublock/filters/3.txt"}, new String[]{"UUID30", "https://filters.adtidy.org/extension/ublock/filters/17.txt"}, new String[]{"UUID33", "https://filters.adtidy.org/extension/ublock/filters/4.txt"}, new String[]{"UUID34", "https://filters.adtidy.org/extension/ublock/filters/19.txt"}};
        StringBuilder sb = new StringBuilder("case uuid");
        String[] strArr2 = new String[54];
        int i2 = 18;
        for (int i3 = 0; i3 < 18; i3++) {
            String[] strArr3 = strArr[i3];
            strArr2[i3] = strArr3[0];
            sb.append(" when ? then ?");
            int i4 = i2 + 1;
            strArr2[i2] = strArr3[0];
            i2 += 2;
            strArr2[i4] = strArr3[1];
        }
        sb.append(" end");
        sQLiteDatabase.execSQL("update adblocker_filter_source_details set trusted = 1 where " + d43.m4487(18, "uuid") + " and source_url = " + ((Object) sb), strArr2);
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static void m7701(SQLiteDatabase sQLiteDatabase, boolean z) {
        Integer num;
        if (z || m7689(sQLiteDatabase) == 27) {
            int i2 = 27;
            try {
                HashMap hashMap = v4.f14974;
                i2 = 28;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID28", 1, "uBlock filters – Quick fixes", 2, "https://ublockorigin.github.io/uAssets/filters/quick-fixes.txt", d43.m4567(d43.f4112).m7846("UUID28"), 28});
            } catch (Throwable unused) {
                i2 = i2;
            }
            try {
                HashMap hashMap2 = v4.f14974;
                i2++;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID29", 1, "AdGuard Tracking Protection", 2, "https://filters.adtidy.org/extension/ublock/filters/3.txt", d43.m4567(d43.f4112).m7846("UUID29"), Integer.valueOf(i2)});
            } catch (Throwable unused2) {
            }
            try {
                HashMap hashMap3 = v4.f14974;
                i2++;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID30", 1, "AdGuard URL Tracking Protection", 2, "https://filters.adtidy.org/extension/ublock/filters/17.txt", d43.m4567(d43.f4112).m7846("UUID30"), Integer.valueOf(i2)});
            } catch (Throwable unused3) {
            }
            try {
                HashMap hashMap4 = v4.f14974;
                i2++;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID31", 1, "Actually Legitimate URL Shortener Tool", 2, "https://raw.githubusercontent.com/DandelionSprout/adfilt/master/LegitimateURLShortener.txt", d43.m4567(d43.f4112).m7846("UUID31"), Integer.valueOf(i2)});
            } catch (Throwable unused4) {
            }
            try {
                HashMap hashMap5 = v4.f14974;
                i2++;
                num = 1;
                try {
                    sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID32", 1, "HaGeZi Pro DNS/Browser Blocklist", 2, "https://raw.githubusercontent.com/hagezi/dns-blocklists/main/adblock/pro.txt", d43.m4567(d43.f4112).m7846("UUID32"), Integer.valueOf(i2)});
                } catch (Throwable unused5) {
                }
            } catch (Throwable unused6) {
                num = 1;
            }
            try {
                HashMap hashMap6 = v4.f14974;
                i2++;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID33", 0, "AdGuard Social Media filter", 2, "https://filters.adtidy.org/extension/ublock/filters/4.txt", d43.m4567(d43.f4112).m7846("UUID33"), Integer.valueOf(i2)});
            } catch (Throwable unused7) {
            }
            try {
                HashMap hashMap7 = v4.f14974;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID34", num, "AdGuard Popup Overlays", 2, "https://filters.adtidy.org/extension/ublock/filters/19.txt", d43.m4567(d43.f4112).m7846("UUID34"), Integer.valueOf(i2 + 1)});
            } catch (Throwable unused8) {
            }
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static void m7702(SQLiteDatabase sQLiteDatabase, boolean z) {
        Integer num;
        if (z || m7689(sQLiteDatabase) == 18) {
            int i2 = 18;
            try {
                HashMap hashMap = v4.f14974;
                i2 = 19;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID19", 0, "1Hosts (Lite)", 2, "https://badmojr.github.io/1Hosts/Lite/hosts.txt", d43.m4567(d43.f4112).m7846("UUID19"), 19});
            } catch (Throwable unused) {
                i2 = i2;
            }
            try {
                HashMap hashMap2 = v4.f14974;
                i2++;
                num = 1;
                try {
                    sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID20", 1, "Fanboy's Indian filter", 2, "https://secure.fanboy.co.nz/fanboy-indian.txt", d43.m4567(d43.f4112).m7846("UUID20"), Integer.valueOf(i2)});
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                num = 1;
            }
            try {
                HashMap hashMap3 = v4.f14974;
                i2++;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID21", num, "AdGuard Turkish filter", 2, "https://filters.adtidy.org/windows/filters/13.txt?id=13", d43.m4567(d43.f4112).m7846("UUID21"), Integer.valueOf(i2)});
            } catch (Throwable unused4) {
            }
            try {
                HashMap hashMap4 = v4.f14974;
                i2++;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID22", num, "ABPindo Indonesian filter", 2, "https://raw.githubusercontent.com/ABPindo/indonesianadblockrules/master/subscriptions/abpindo.txt", d43.m4567(d43.f4112).m7846("UUID22"), Integer.valueOf(i2)});
            } catch (Throwable unused5) {
            }
            try {
                HashMap hashMap5 = v4.f14974;
                i2++;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID23", num, "AdGuard Russian filter", 2, "https://filters.adtidy.org/windows/filters/1.txt?id=1", d43.m4567(d43.f4112).m7846("UUID23"), Integer.valueOf(i2)});
            } catch (Throwable unused6) {
            }
            try {
                HashMap hashMap6 = v4.f14974;
                i2++;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID24", num, "AdGuard Spanish/Portuguese filter", 2, "https://filters.adtidy.org/extension/ublock/filters/9.txt", d43.m4567(d43.f4112).m7846("UUID24"), Integer.valueOf(i2)});
            } catch (Throwable unused7) {
            }
            try {
                HashMap hashMap7 = v4.f14974;
                sQLiteDatabase.execSQL("insert into adblocker_filter_source_details(uuid, enabled, name, source_type, source_url, local_path, order_id) values(?, ?, ?, ?, ?, ?, ?)", new Object[]{"UUID25", num, "EasyList German filter", 2, "https://easylist-downloads.adblockplus.org/easylistgermany.txt", d43.m4567(d43.f4112).m7846("UUID25"), Integer.valueOf(i2 + 1)});
            } catch (Throwable unused8) {
            }
        }
    }

    public void O(List list, xw0 xw0Var) {
        SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
        StringBuilder sb = new StringBuilder("insert into threads(id, tag, start, end, finished, length, uri, uri_resoluted, position, m3u8key, m3u8iv, split_file_type, has_byte_range, content_encoding, m3u8_thread_type, m3u8_raw_url) select ");
        Iterator it = list.iterator();
        Boolean bool = null;
        while (true) {
            int i2 = 0;
            while (it.hasNext()) {
                ThreadInfo threadInfo = (ThreadInfo) it.next();
                if (xw0Var.isCancelled()) {
                    return;
                }
                m7693(sb, "id", threadInfo.f1790, true);
                m7695("tag", threadInfo.f1791, true, sb);
                m7693(sb, "start", threadInfo.f1793, true);
                m7693(sb, "end", threadInfo.f1792, true);
                m7693(sb, "finished", threadInfo.f1787, true);
                m7693(sb, "length", threadInfo.f1788, true);
                m7695("uri", threadInfo.m2646(), true, sb);
                m7695("uri_resoluted", threadInfo.m2650(), true, sb);
                m7693(sb, "position", threadInfo.f1789, true);
                m7695("m3u8key", threadInfo.m2653(), true, sb);
                m7695("m3u8iv", threadInfo.m2652(), true, sb);
                m7693(sb, "split_file_type", threadInfo.f1796, true);
                m7691(sb, "has_byte_range", threadInfo.f1798);
                m7695("content_encoding", threadInfo.m2656(), true, sb);
                m7693(sb, "m3u8_thread_type", threadInfo.f1799, true);
                m7695("m3u8_raw_url", threadInfo.m2647(), false, sb);
                sb.append(" union all select ");
                i2++;
                if (i2 >= 450) {
                    break;
                } else {
                    bool = Boolean.FALSE;
                }
            }
            if (bool == null || bool.booleanValue()) {
                return;
            }
            writableDatabase.execSQL(sb.substring(0, sb.length() - 18));
            return;
            bool = Boolean.TRUE;
            writableDatabase.execSQL(sb.substring(0, sb.length() - 18));
            sb.setLength(0);
            sb.append("insert into threads(id, tag, start, end, finished, length, uri, uri_resoluted, position, m3u8key, m3u8iv, split_file_type, has_byte_range, content_encoding, m3u8_thread_type, m3u8_raw_url) select ");
        }
    }

    @Override // i.sb2
    public synchronized void execute(Runnable runnable) {
        ((Handler) this.f10826).post(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x0785, code lost:
    
        if (r4.value() == 0) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x06a9, code lost:
    
        if (r5.getSpecialType() <= 0) goto L236;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0882 A[Catch: Exception -> 0x08ce, all -> 0x0965, TryCatch #5 {Exception -> 0x08ce, blocks: (B:230:0x06c9, B:233:0x06de, B:236:0x072b, B:238:0x0765, B:240:0x0774, B:242:0x0788, B:244:0x07ae, B:246:0x07bd, B:247:0x07f7, B:250:0x07ff, B:252:0x0802, B:254:0x080b, B:256:0x080e, B:257:0x0813, B:259:0x0811, B:264:0x0832, B:266:0x083f, B:269:0x0877, B:271:0x0882, B:272:0x08a1, B:274:0x08ab, B:275:0x08b9, B:276:0x0854, B:278:0x0863), top: B:229:0x06c9, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x08ab A[Catch: Exception -> 0x08ce, all -> 0x0965, TryCatch #5 {Exception -> 0x08ce, blocks: (B:230:0x06c9, B:233:0x06de, B:236:0x072b, B:238:0x0765, B:240:0x0774, B:242:0x0788, B:244:0x07ae, B:246:0x07bd, B:247:0x07f7, B:250:0x07ff, B:252:0x0802, B:254:0x080b, B:256:0x080e, B:257:0x0813, B:259:0x0811, B:264:0x0832, B:266:0x083f, B:269:0x0877, B:271:0x0882, B:272:0x08a1, B:274:0x08ab, B:275:0x08b9, B:276:0x0854, B:278:0x0863), top: B:229:0x06c9, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0907  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x094a  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x08f6  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList m7703(int[] iArr, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Cursor cursor;
        Cursor rawQuery;
        long j;
        boolean z2;
        Torrent torrent;
        add_torrent_params add_torrent_paramsVar;
        add_torrent_params add_torrent_paramsVar2;
        Tracker[] trackerArr;
        byte[] m7038;
        long j2;
        boolean z3;
        boolean z4;
        if (iArr == null || iArr.length == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase m7728 = m7728();
            HashMap hashMap3 = new HashMap();
            HashSet hashSet = new HashSet();
            StringBuilder sb = new StringBuilder();
            sb.append("select * from downloads where _id in(");
            ?? r6 = 0;
            for (int i2 = 0; i2 < iArr.length; i2++) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(iArr[i2]);
            }
            sb.append(") order by addedon desc");
            String sb2 = sb.toString();
            sb.setLength(0);
            Cursor rawQuery2 = m7728.rawQuery(sb2, null);
            HashMap hashMap4 = new HashMap();
            int i3 = 0;
            while (rawQuery2.moveToNext()) {
                Set set = (Set) hashMap4.get(Integer.valueOf(i3));
                if (set != null) {
                    if (set.size() > 99) {
                        i3++;
                    } else {
                        set.add(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
                    }
                }
                set = new HashSet();
                hashMap4.put(Integer.valueOf(i3), set);
                set.add(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
            }
            d43.m4385(rawQuery2);
            try {
                Iterator it = hashMap4.values().iterator();
                while (it.hasNext()) {
                    Set set2 = (Set) it.next();
                    try {
                        rawQuery2 = m7728.rawQuery("select id, tag, uri, split_file_type, finished, length, m3u8key from threads where " + d43.m4487(set2.size(), "tag"), (String[]) set2.toArray(new String[0]));
                        while (rawQuery2.moveToNext()) {
                            ThreadInfo threadInfo = new ThreadInfo();
                            threadInfo.m2643(rawQuery2.getInt(rawQuery2.getColumnIndex("id")));
                            threadInfo.m2644(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
                            if (!hashSet.contains(threadInfo.m2654())) {
                                threadInfo.m2662(rawQuery2.getString(rawQuery2.getColumnIndex("uri")));
                                if (!TextUtils.isEmpty(threadInfo.m2646())) {
                                    hashSet.add(threadInfo.m2654());
                                }
                            }
                            threadInfo.m2661(rawQuery2.getInt(rawQuery2.getColumnIndex("split_file_type")));
                            hashMap = hashMap4;
                            Iterator it2 = it;
                            try {
                                threadInfo.f1787 = rawQuery2.getLong(rawQuery2.getColumnIndex("finished"));
                                threadInfo.m2663(rawQuery2.getLong(rawQuery2.getColumnIndex("length")));
                                try {
                                    threadInfo.f1797 = rawQuery2.getString(rawQuery2.getColumnIndex("m3u8key"));
                                } catch (Throwable unused) {
                                }
                                List list = (List) hashMap3.get(threadInfo.m2654());
                                if (list == null) {
                                    list = new ArrayList();
                                    hashMap3.put(threadInfo.m2654(), list);
                                }
                                list.add(threadInfo);
                                hashMap4 = hashMap;
                                it = it2;
                            } catch (Throwable th) {
                                th = th;
                                d43.m4385(rawQuery2);
                                throw th;
                            }
                        }
                        hashMap = hashMap4;
                        Iterator it3 = it;
                        try {
                            d43.m4385(rawQuery2);
                            hashMap4 = hashMap;
                            it = it3;
                        } catch (Throwable th2) {
                            th = th2;
                            hashMap.clear();
                            hashSet.clear();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        hashMap = hashMap4;
                    }
                }
                hashMap4.clear();
                hashSet.clear();
                try {
                    rawQuery = m7728.rawQuery(sb2, null);
                    try {
                        sb.setLength(0);
                    } catch (Throwable th4) {
                        th = th4;
                        hashMap2 = hashMap3;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    hashMap2 = hashMap3;
                    cursor = null;
                }
                while (rawQuery.moveToNext()) {
                    DownloadInfo downloadInfo = new DownloadInfo();
                    downloadInfo.setForceDownload(z);
                    downloadInfo.setId(rawQuery.getInt(rawQuery.getColumnIndex("_id")));
                    downloadInfo.setState(rawQuery.getInt(rawQuery.getColumnIndex("state")));
                    downloadInfo.setOriginalState(downloadInfo.getState());
                    downloadInfo.setKey(rawQuery.getString(rawQuery.getColumnIndex("tag")));
                    downloadInfo.setUri(rawQuery.getString(rawQuery.getColumnIndex("uri")));
                    downloadInfo.setDir(rawQuery.getString(rawQuery.getColumnIndex("path")));
                    downloadInfo.setName(rawQuery.getString(rawQuery.getColumnIndex("name")));
                    downloadInfo.setThreadnum(rawQuery.getInt(rawQuery.getColumnIndex("threadnum")), r6);
                    downloadInfo.setResume(rawQuery.getInt(rawQuery.getColumnIndex("resume")));
                    downloadInfo.setAcceptRanges(downloadInfo.getResume() == Resume.YES ? true : r6);
                    downloadInfo.setCredentials(rawQuery.getString(rawQuery.getColumnIndex("user")), d43.m4413(rawQuery.getString(rawQuery.getColumnIndex("pass"))));
                    downloadInfo.setType(rawQuery.getInt(rawQuery.getColumnIndex("type")));
                    downloadInfo.setAddedOn(rawQuery.getString(rawQuery.getColumnIndex("addedon")));
                    downloadInfo.setCompletedOn(rawQuery.getString(rawQuery.getColumnIndex("completedon")));
                    downloadInfo.setScheduled(rawQuery.getInt(rawQuery.getColumnIndex("scheduled")) == 1 ? true : r6);
                    downloadInfo.setDownLimit(rawQuery.getInt(rawQuery.getColumnIndex("speedlimit")));
                    downloadInfo.setUpLimit(rawQuery.getInt(rawQuery.getColumnIndex("torrent_up_limit")));
                    downloadInfo.setWifiOnly(rawQuery.getInt(rawQuery.getColumnIndex("wifionly")) == 1 ? true : r6);
                    downloadInfo.setProxy(rawQuery.getInt(rawQuery.getColumnIndex("proxy")) == 1 ? true : r6);
                    downloadInfo.setRetry(rawQuery.getInt(rawQuery.getColumnIndex("retry")) == 1 ? true : r6);
                    downloadInfo.setUserAgent(rawQuery.getString(rawQuery.getColumnIndex("useragent")));
                    downloadInfo.setReferer(rawQuery.getString(rawQuery.getColumnIndex("referer")));
                    downloadInfo.setContentType(rawQuery.getString(rawQuery.getColumnIndex("contenttype")));
                    downloadInfo.setMaxRetries(rawQuery.getInt(rawQuery.getColumnIndex("maxretries")));
                    downloadInfo.setHidden(rawQuery.getInt(rawQuery.getColumnIndex("hidden")) == 1 ? true : r6);
                    downloadInfo.setM3u8Threadnum(rawQuery.getInt(rawQuery.getColumnIndex("m3u8threadnum")));
                    downloadInfo.setOrderNum(rawQuery.getInt(rawQuery.getColumnIndex("ordernum")));
                    downloadInfo.setUseReferer(rawQuery.getInt(rawQuery.getColumnIndex("use_referer")));
                    downloadInfo.setUseDBResume(rawQuery.getInt(rawQuery.getColumnIndex("use_db_resume")) == 1 ? true : r6);
                    downloadInfo.setThreadCountUser(rawQuery.getInt(rawQuery.getColumnIndex("thread_count_user")));
                    downloadInfo.setNameOrig(rawQuery.getString(rawQuery.getColumnIndex("original_name")));
                    downloadInfo.setOldPartsType(rawQuery.getInt(rawQuery.getColumnIndex("old_parts_type")) == 1 ? true : r6);
                    downloadInfo.setOldM3u8Type(rawQuery.getInt(rawQuery.getColumnIndex("old_m3u8_type")) == 1 ? true : r6);
                    downloadInfo.setHasNoAudio(rawQuery.getInt(rawQuery.getColumnIndex("has_no_audio")) == 1 ? true : r6);
                    downloadInfo.setAdvanceDownloadMethod(rawQuery.getInt(rawQuery.getColumnIndex("advance_download_method")) == 1 ? true : r6);
                    downloadInfo.setLinkType(rawQuery.getInt(rawQuery.getColumnIndex("link_type")));
                    downloadInfo.setSpecialType(rawQuery.getInt(rawQuery.getColumnIndex("special_type")));
                    downloadInfo.setUseUuidForPartsName(rawQuery.getInt(rawQuery.getColumnIndex("use_uuid4_parts")) == 1 ? true : r6);
                    downloadInfo.setConversionNeeded(rawQuery.getInt(rawQuery.getColumnIndex("conversion_needed")) == 1 ? true : r6);
                    downloadInfo.setRuntime(rawQuery.getDouble(rawQuery.getColumnIndex("runtime")));
                    downloadInfo.setCookies(rawQuery.getString(rawQuery.getColumnIndex("cookies")));
                    downloadInfo.setRefererOriginal(rawQuery.getString(rawQuery.getColumnIndex("referer_orig")));
                    downloadInfo.setContentEncoding(rawQuery.getString(rawQuery.getColumnIndex("content_encoding")));
                    downloadInfo.setActiveTime(rawQuery.getLong(rawQuery.getColumnIndex("active_time")));
                    downloadInfo.setAudioUri(rawQuery.getString(rawQuery.getColumnIndex("audio_uri")));
                    downloadInfo.setM3u8(rawQuery.getInt(rawQuery.getColumnIndex("is_m3u8")) == 1 ? true : r6);
                    downloadInfo.setM3u8EncryptedStream(rawQuery.getInt(rawQuery.getColumnIndex("is_m3u8_encrypted")) == 1 ? true : r6);
                    downloadInfo.setSplitFileType(rawQuery.getInt(rawQuery.getColumnIndex("is_split_type")) == 1 ? true : r6);
                    downloadInfo.setTotalPartsCount(rawQuery.getInt(rawQuery.getColumnIndex("part_count")));
                    downloadInfo.setTotalPartsFinished(rawQuery.getInt(rawQuery.getColumnIndex("m3u8_percent_completeion")));
                    downloadInfo.setVersion(rawQuery.getInt(rawQuery.getColumnIndex("version")));
                    downloadInfo.setfFmpegConcatRequired(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required")) == 1 ? true : r6);
                    downloadInfo.setIdentifier(rawQuery.getString(rawQuery.getColumnIndex("identifier")));
                    downloadInfo.setfFmpegConcatRequiredForAudio(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required_audio")) == 1 ? true : r6);
                    downloadInfo.setfFmpegConcatRequiredForVideo(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required_video")) == 1 ? true : r6);
                    downloadInfo.setAdditionalHeaders(rawQuery.getString(rawQuery.getColumnIndex("additional_headers")));
                    downloadInfo.setM3u8DecryptionKeyRequired(rawQuery.getInt(rawQuery.getColumnIndex("m3u8_key_req")) == 1 ? true : r6);
                    downloadInfo.setInitialUrl(rawQuery.getString(rawQuery.getColumnIndex("initial_url")));
                    downloadInfo.setSecureUri(rawQuery.getInt(rawQuery.getColumnIndex("secure_uri")) == 1 ? true : r6);
                    downloadInfo.setAdditionalFields(rawQuery.getString(rawQuery.getColumnIndex("additional_fields")));
                    downloadInfo.setFlags(rawQuery.getInt(rawQuery.getColumnIndex("flags")));
                    if (downloadInfo.isDecryptStateAny()) {
                        try {
                            downloadInfo.setState(171);
                        } catch (Throwable th6) {
                            th = th6;
                            cursor = rawQuery;
                            hashMap2 = hashMap3;
                        }
                    } else if (downloadInfo.isMergeStateAny(true, r6)) {
                        downloadInfo.setState(145);
                    } else if (downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading()) {
                        downloadInfo.setState(r6);
                    }
                    List<ThreadInfo> list2 = (List) hashMap3.get(downloadInfo.getUUID());
                    if (list2 == null || list2.isEmpty()) {
                        hashMap2 = hashMap3;
                        j = 0;
                        if (downloadInfo.getLinkType() != 1) {
                        }
                        if (rawQuery.getInt(rawQuery.getColumnIndex("is_torrent")) == 1 && d43.m4365()) {
                            try {
                                torrent = new Torrent();
                                torrent.setNewTorrent(rawQuery.getInt(rawQuery.getColumnIndex("new_torrent")) != 1);
                                torrent.setHash(rawQuery.getString(rawQuery.getColumnIndex("info_hash")));
                                downloadInfo.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                                downloadInfo.setFinished(rawQuery.getLong(rawQuery.getColumnIndex("torrent_finished")));
                                downloadInfo.setThreadnum(1, true);
                                downloadInfo.setResume(true);
                                downloadInfo.setAcceptRanges(true);
                                downloadInfo.setMaxRetries(0);
                                downloadInfo.setRetry(true);
                                downloadInfo.setType(8);
                                torrent.setSequential(rawQuery.getInt(rawQuery.getColumnIndex("is_sequential")) != 1);
                                long j3 = j;
                                torrent.setDownSpeed(j3);
                                torrent.setUpSpeed(j3);
                                torrent.setAvailability(0.0d);
                                torrent.setDownloadingMetadata(false);
                                torrent.setSeeders(rawQuery.getInt(rawQuery.getColumnIndex("torrent_seeders")));
                                torrent.setLeechers(rawQuery.getInt(rawQuery.getColumnIndex("torrent_leechers")));
                                if (!d43.m4749(torrent.getResumeFile()) && (m7038 = new lx0(torrent.getResumeFile()).m7038()) != null) {
                                    error_code error_codeVar = new error_code();
                                    add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar);
                                }
                                add_torrent_paramsVar = null;
                                Priority[] m4594 = d43.m4594(rawQuery.getString(rawQuery.getColumnIndex("file_priorities")));
                                long[] m4592 = d43.m4592(rawQuery.getString(rawQuery.getColumnIndex("file_progress")));
                                if (d43.m4749(torrent.getTorrentFile()) && new File(torrent.getTorrentFile()).exists()) {
                                    TorrentInfo torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                                    torrent.setComment(torrentInfo.comment());
                                    torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                                    torrent.setTotalPieces(torrentInfo.numPieces());
                                    torrent.setPieceSize(torrentInfo.pieceLength());
                                    TorrentFile[] torrentFileArr = new TorrentFile[torrentInfo.numFiles()];
                                    FileStorage files = torrentInfo.files();
                                    int i4 = 0;
                                    while (i4 < torrentInfo.numFiles()) {
                                        int i5 = i4;
                                        torrentFileArr[i5] = new TorrentFile(i5, files.fileName(i4), files.filePath(i4), (m4592 == null || i4 >= m4592.length) ? 0L : m4592[i4], files.fileSize(i4), (m4594 == null || i4 >= m4594.length) ? Priority.NORMAL : m4594[i4]);
                                        i4 = i5 + 1;
                                    }
                                    if (add_torrent_paramsVar != null) {
                                        string_vector string_vectorVar = add_torrent_paramsVar.get_trackers();
                                        int size = string_vectorVar.size();
                                        trackerArr = new Tracker[size];
                                        int i6 = 0;
                                        while (i6 < size) {
                                            trackerArr[i6] = new Tracker(string_vectorVar.get(i6), 3, "");
                                            i6++;
                                            add_torrent_paramsVar = add_torrent_paramsVar;
                                        }
                                        add_torrent_paramsVar2 = add_torrent_paramsVar;
                                    } else {
                                        add_torrent_paramsVar2 = add_torrent_paramsVar;
                                        ArrayList<AnnounceEntry> trackers = torrentInfo.trackers();
                                        int size2 = trackers.size();
                                        trackerArr = new Tracker[size2];
                                        for (int i7 = 0; i7 < size2; i7++) {
                                            trackerArr[i7] = new Tracker(trackers.get(i7).url(), 3, "");
                                        }
                                    }
                                    torrent.setFiles(torrentFileArr);
                                    torrent.setTrackers(trackerArr);
                                } else {
                                    add_torrent_paramsVar2 = add_torrent_paramsVar;
                                }
                                if (add_torrent_paramsVar2 != null) {
                                    torrent.setUploaded(add_torrent_paramsVar2.getTotal_uploaded());
                                    torrent.setActiveTime(add_torrent_paramsVar2.getActive_time());
                                    torrent.setSeedingTime(add_torrent_paramsVar2.getSeeding_time());
                                    torrent.setDownloadedPieces(z41.m10292(add_torrent_paramsVar2));
                                }
                                if (downloadInfo.getFinished() > 0) {
                                    torrent.setShareRatio(torrent.getUploaded() / downloadInfo.getFinished());
                                }
                                torrent.setNewTrackers(d43.m4591(rawQuery.getString(rawQuery.getColumnIndex("new_trackers"))));
                                downloadInfo.setTorrent(torrent);
                            } catch (Exception e) {
                                z2 = false;
                                d43.m4429(e.getMessage(), e.toString());
                            }
                        }
                        z2 = false;
                        downloadInfo.setMoveFile(rawQuery.getInt(rawQuery.getColumnIndex("move_file")) != 1 ? true : z2);
                        downloadInfo.setMoved(rawQuery.getInt(rawQuery.getColumnIndex("moved")) != 1 ? true : z2);
                        downloadInfo.setDirIsFolder(rawQuery.getInt(rawQuery.getColumnIndex("dir_is_folder")) != 1 ? true : z2);
                        downloadInfo.setScriptId(rawQuery.getString(rawQuery.getColumnIndex("script_id")));
                        downloadInfo.setScriptDownloadId(rawQuery.getString(rawQuery.getColumnIndex("script_download_id")));
                        downloadInfo.setSystemDownload(rawQuery.getInt(rawQuery.getColumnIndex("system_download")) != 1 ? true : z2);
                        downloadInfo.setSystemDownloadId(rawQuery.getLong(rawQuery.getColumnIndex("system_download_id")));
                        arrayList.add(downloadInfo);
                        r6 = z2;
                        hashMap3 = hashMap2;
                    } else {
                        TreeMap treeMap = new TreeMap();
                        hashMap2 = hashMap3;
                        int i8 = r6;
                        int i9 = i8;
                        int i10 = i9 == true ? 1 : 0;
                        long j4 = 0;
                        long j5 = 0;
                        j = 0;
                        boolean z5 = i9;
                        for (ThreadInfo threadInfo2 : list2) {
                            try {
                                boolean z6 = z5;
                                if (z5 == 0) {
                                    z6 = z5;
                                    if (!d43.m4749(threadInfo2.m2646())) {
                                        z6 = true;
                                    }
                                }
                                j5 += threadInfo2.m2658();
                                long m2655 = j4 + threadInfo2.m2655();
                                if (threadInfo2.m2655() <= 0) {
                                    boolean z7 = z6;
                                    j2 = m2655;
                                    z3 = z7;
                                    if (!z7) {
                                        treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(0.0f));
                                        z3 = z7;
                                    }
                                } else if (threadInfo2.m2658() >= threadInfo2.m2655()) {
                                    if (z6) {
                                        z4 = z6;
                                        j2 = m2655;
                                    } else {
                                        z4 = z6;
                                        j2 = m2655;
                                        treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(1.0f));
                                    }
                                    i10++;
                                    i8 += 100;
                                    z3 = z4;
                                } else {
                                    boolean z8 = z6;
                                    j2 = m2655;
                                    float m2658 = ((float) threadInfo2.m2658()) / ((float) threadInfo2.m2655());
                                    i8 = (int) ((100.0f * m2658) + i8);
                                    z3 = z8;
                                    if (!z8) {
                                        treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(m2658));
                                        z3 = z8;
                                    }
                                }
                                if (!downloadInfo.isM3u8EncryptedStream() && !d43.m4749(threadInfo2.m2653())) {
                                    downloadInfo.setM3u8EncryptedStream(true);
                                }
                                if (threadInfo2.m2648() > 0 && !downloadInfo.isSplitFileType()) {
                                    downloadInfo.setSplitFileType(true);
                                }
                                z5 = z3;
                                j4 = j2;
                            } catch (Throwable th7) {
                                th = th7;
                            }
                        }
                        downloadInfo.setThreadCount(list2.size());
                        if (downloadInfo.getThreadCount() <= 0) {
                            downloadInfo.setThreadCount(downloadInfo.getThreadnum());
                        }
                        downloadInfo.setFinished(j5);
                        downloadInfo.setM3u8(z5);
                        if (z5 != 0) {
                            downloadInfo.setTotalPartsCount(list2.size());
                            downloadInfo.setTotalPartsFinished(i10);
                            downloadInfo.setM3u8PartsStatus(i8);
                        } else {
                            downloadInfo.setPercents(treeMap);
                        }
                        if (j4 > 0 && j5 >= j4 && !downloadInfo.isMergeStateAny(true, true) && !downloadInfo.isMovingOrDecrypting() && z5 == 0 && !downloadInfo.isAudioVideo()) {
                            downloadInfo.setState(105);
                        }
                        if (z5 == 0 || downloadInfo.getState() == 105 || downloadInfo.isMovingOrDecrypting() || downloadInfo.isMergeStateAny(true, true)) {
                            downloadInfo.setLength(j4);
                        } else if (downloadInfo.isMpd()) {
                            downloadInfo.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                        }
                        if (rawQuery.getInt(rawQuery.getColumnIndex("is_torrent")) == 1) {
                            torrent = new Torrent();
                            torrent.setNewTorrent(rawQuery.getInt(rawQuery.getColumnIndex("new_torrent")) != 1);
                            torrent.setHash(rawQuery.getString(rawQuery.getColumnIndex("info_hash")));
                            downloadInfo.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                            downloadInfo.setFinished(rawQuery.getLong(rawQuery.getColumnIndex("torrent_finished")));
                            downloadInfo.setThreadnum(1, true);
                            downloadInfo.setResume(true);
                            downloadInfo.setAcceptRanges(true);
                            downloadInfo.setMaxRetries(0);
                            downloadInfo.setRetry(true);
                            downloadInfo.setType(8);
                            torrent.setSequential(rawQuery.getInt(rawQuery.getColumnIndex("is_sequential")) != 1);
                            long j32 = j;
                            torrent.setDownSpeed(j32);
                            torrent.setUpSpeed(j32);
                            torrent.setAvailability(0.0d);
                            torrent.setDownloadingMetadata(false);
                            torrent.setSeeders(rawQuery.getInt(rawQuery.getColumnIndex("torrent_seeders")));
                            torrent.setLeechers(rawQuery.getInt(rawQuery.getColumnIndex("torrent_leechers")));
                            if (!d43.m4749(torrent.getResumeFile())) {
                                error_code error_codeVar2 = new error_code();
                                add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar2);
                            }
                            add_torrent_paramsVar = null;
                            Priority[] m45942 = d43.m4594(rawQuery.getString(rawQuery.getColumnIndex("file_priorities")));
                            long[] m45922 = d43.m4592(rawQuery.getString(rawQuery.getColumnIndex("file_progress")));
                            if (d43.m4749(torrent.getTorrentFile())) {
                            }
                            add_torrent_paramsVar2 = add_torrent_paramsVar;
                            if (add_torrent_paramsVar2 != null) {
                            }
                            if (downloadInfo.getFinished() > 0) {
                            }
                            torrent.setNewTrackers(d43.m4591(rawQuery.getString(rawQuery.getColumnIndex("new_trackers"))));
                            downloadInfo.setTorrent(torrent);
                        }
                        z2 = false;
                        downloadInfo.setMoveFile(rawQuery.getInt(rawQuery.getColumnIndex("move_file")) != 1 ? true : z2);
                        downloadInfo.setMoved(rawQuery.getInt(rawQuery.getColumnIndex("moved")) != 1 ? true : z2);
                        downloadInfo.setDirIsFolder(rawQuery.getInt(rawQuery.getColumnIndex("dir_is_folder")) != 1 ? true : z2);
                        downloadInfo.setScriptId(rawQuery.getString(rawQuery.getColumnIndex("script_id")));
                        downloadInfo.setScriptDownloadId(rawQuery.getString(rawQuery.getColumnIndex("script_download_id")));
                        downloadInfo.setSystemDownload(rawQuery.getInt(rawQuery.getColumnIndex("system_download")) != 1 ? true : z2);
                        downloadInfo.setSystemDownloadId(rawQuery.getLong(rawQuery.getColumnIndex("system_download_id")));
                        arrayList.add(downloadInfo);
                        r6 = z2;
                        hashMap3 = hashMap2;
                    }
                    th = th7;
                    cursor = rawQuery;
                    d43.m4385(cursor);
                    hashMap2.clear();
                    throw th;
                }
                HashMap hashMap5 = hashMap3;
                d43.m4385(rawQuery);
                hashMap5.clear();
                return arrayList;
            } catch (Throwable th8) {
                th = th8;
                hashMap = hashMap4;
            }
        } catch (Exception unused2) {
            return arrayList;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x07e9  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x07ff A[Catch: all -> 0x0854, TryCatch #3 {all -> 0x0854, blocks: (B:128:0x02ba, B:129:0x02be, B:131:0x02c4, B:134:0x032d, B:137:0x0397, B:140:0x03c4, B:143:0x03d6, B:146:0x03e8, B:149:0x042f, B:152:0x0469, B:155:0x0496, B:158:0x04a8, B:161:0x04ba, B:164:0x04cc, B:167:0x04f9, B:170:0x050b, B:173:0x056c, B:176:0x057e, B:179:0x0590, B:182:0x05ca, B:185:0x05ea, B:188:0x05fc, B:191:0x061c, B:194:0x063c, B:196:0x0677, B:197:0x0695, B:199:0x06a6, B:201:0x06ac, B:203:0x06b4, B:204:0x06c3, B:206:0x06d3, B:209:0x06d9, B:212:0x06ee, B:215:0x0723, B:218:0x0728, B:220:0x0788, B:223:0x0799, B:226:0x07ac, B:229:0x07bf, B:232:0x07ed, B:234:0x07ff, B:235:0x0802, B:243:0x076d, B:250:0x06b9, B:251:0x067d, B:253:0x0685, B:254:0x068b, B:256:0x0691), top: B:127:0x02ba }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x021f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList m7704(boolean z) {
        int i2;
        long j;
        long j2;
        boolean z2;
        Torrent torrent;
        Cursor cursor;
        Cursor cursor2;
        boolean z3;
        Cursor cursor3;
        Integer valueOf;
        Float valueOf2;
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
            Cursor rawQuery = writableDatabase.rawQuery("select tag from downloads where version < 1", null);
            HashMap hashMap = new HashMap();
            int i3 = 0;
            int i4 = 0;
            while (rawQuery.moveToNext()) {
                Set set = (Set) hashMap.get(Integer.valueOf(i4));
                if (set != null) {
                    if (set.size() > 99) {
                        i4++;
                    } else {
                        set.add(rawQuery.getString(rawQuery.getColumnIndex("tag")));
                    }
                }
                set = new HashSet();
                hashMap.put(Integer.valueOf(i4), set);
                set.add(rawQuery.getString(rawQuery.getColumnIndex("tag")));
            }
            d43.m4385(rawQuery);
            if (hashMap.size() > 0) {
                HashSet hashSet = new HashSet();
                HashMap hashMap2 = new HashMap();
                try {
                    for (Set set2 : hashMap.values()) {
                        try {
                            try {
                                rawQuery = writableDatabase.rawQuery("select id, tag, uri, split_file_type, finished, length, m3u8key from threads where " + d43.m4487(set2.size(), "tag"), (String[]) set2.toArray(new String[0]));
                                while (rawQuery.moveToNext()) {
                                    ThreadInfo threadInfo = new ThreadInfo();
                                    threadInfo.m2643(rawQuery.getInt(rawQuery.getColumnIndex("id")));
                                    threadInfo.m2644(rawQuery.getString(rawQuery.getColumnIndex("tag")));
                                    if (!hashSet.contains(threadInfo.m2654())) {
                                        threadInfo.m2662(rawQuery.getString(rawQuery.getColumnIndex("uri")));
                                        if (!TextUtils.isEmpty(threadInfo.m2646())) {
                                            hashSet.add(threadInfo.m2654());
                                        }
                                    }
                                    threadInfo.m2661(rawQuery.getInt(rawQuery.getColumnIndex("split_file_type")));
                                    threadInfo.f1787 = rawQuery.getLong(rawQuery.getColumnIndex("finished"));
                                    threadInfo.m2663(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                                    try {
                                        threadInfo.f1797 = rawQuery.getString(rawQuery.getColumnIndex("m3u8key"));
                                    } catch (Throwable unused) {
                                    }
                                    List list = (List) hashMap2.get(threadInfo.m2654());
                                    if (list == null) {
                                        list = new ArrayList();
                                        hashMap2.put(threadInfo.m2654(), list);
                                    }
                                    list.add(threadInfo);
                                }
                                d43.m4385(rawQuery);
                            } finally {
                                d43.m4385(rawQuery);
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = rawQuery;
                        }
                    }
                    i2 = 1;
                    j = 0;
                    hashSet.clear();
                    hashMap.clear();
                    if (hashMap2.size() > 0) {
                        if (writableDatabase.inTransaction()) {
                            z3 = false;
                        } else {
                            writableDatabase.beginTransaction();
                            z3 = true;
                        }
                        try {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            for (Map.Entry entry : hashMap2.entrySet()) {
                                TreeMap treeMap = new TreeMap();
                                int i5 = i3;
                                int i6 = i5;
                                int i7 = i6;
                                long j3 = 0;
                                for (ThreadInfo threadInfo2 : (List) entry.getValue()) {
                                    if (i5 == 0 && !d43.m4749(threadInfo2.m2646())) {
                                        i5 = 1;
                                    }
                                    j3 += threadInfo2.m2658();
                                    if (threadInfo2.m2655() > 0) {
                                        if (threadInfo2.m2658() >= threadInfo2.m2655()) {
                                            i3 += 100;
                                            if (i5 == 0) {
                                                valueOf = Integer.valueOf(threadInfo2.m2651());
                                                cursor3 = rawQuery;
                                                valueOf2 = Float.valueOf(1.0f);
                                                treeMap.put(valueOf, valueOf2);
                                            } else {
                                                cursor3 = rawQuery;
                                            }
                                        } else {
                                            cursor3 = rawQuery;
                                            float m2658 = ((float) threadInfo2.m2658()) / ((float) threadInfo2.m2655());
                                            int i8 = (int) ((100.0f * m2658) + i3);
                                            if (i5 == 0) {
                                                treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(m2658));
                                            }
                                            i3 = i8;
                                        }
                                        if (i6 == 0) {
                                            try {
                                                if (!d43.m4749(threadInfo2.m2653())) {
                                                    i6 = 1;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        }
                                        if (threadInfo2.m2648() > 0 && i7 == 0) {
                                            i7 = 1;
                                        }
                                        rawQuery = cursor3;
                                    } else {
                                        cursor3 = rawQuery;
                                        if (i5 == 0) {
                                            valueOf = Integer.valueOf(threadInfo2.m2651());
                                            valueOf2 = Float.valueOf(0.0f);
                                            treeMap.put(valueOf, valueOf2);
                                        }
                                        if (i6 == 0) {
                                        }
                                        if (threadInfo2.m2648() > 0) {
                                            i7 = 1;
                                        }
                                        rawQuery = cursor3;
                                    }
                                    th = th3;
                                    if (z3) {
                                        writableDatabase.endTransaction();
                                    }
                                    throw th;
                                }
                                Cursor cursor4 = rawQuery;
                                writableDatabase.execSQL("update downloads set torrent_finished = ?, is_m3u8 = ?, is_m3u8_encrypted = ?, is_split_type = ?, part_count = ?, m3u8_percent_completeion = ?, version = ?, thread_percents = ? where tag = ?", new Object[]{Long.valueOf(j3), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(((List) entry.getValue()).size()), Integer.valueOf(i3 / 100), 1, i5 != 0 ? null : d43.m4300(treeMap.values()), entry.getKey()});
                                rawQuery = cursor4;
                                i3 = 0;
                            }
                            cursor2 = rawQuery;
                            if (z3) {
                                writableDatabase.setTransactionSuccessful();
                                writableDatabase.endTransaction();
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            rawQuery = cursor;
                            hashMap2.clear();
                            throw th;
                        }
                    } else {
                        cursor2 = rawQuery;
                    }
                    hashMap2.clear();
                    d43.m4385(cursor2);
                } catch (Throwable th5) {
                    th = th5;
                    hashMap2.clear();
                    throw th;
                }
            } else {
                i2 = 1;
                j = 0;
            }
            Cursor cursor5 = null;
            try {
                cursor5 = writableDatabase.rawQuery("select * from downloads order by addedon desc", null);
                while (cursor5.moveToNext()) {
                    DownloadInfo downloadInfo = new DownloadInfo();
                    downloadInfo.setId(cursor5.getInt(cursor5.getColumnIndex("_id")));
                    downloadInfo.setKey(cursor5.getString(cursor5.getColumnIndex("tag")));
                    downloadInfo.setUri(cursor5.getString(cursor5.getColumnIndex("uri")));
                    downloadInfo.setDir(cursor5.getString(cursor5.getColumnIndex("path")));
                    downloadInfo.setName(cursor5.getString(cursor5.getColumnIndex("name")));
                    downloadInfo.setThreadnum(cursor5.getInt(cursor5.getColumnIndex("threadnum")), false);
                    downloadInfo.setResume(cursor5.getInt(cursor5.getColumnIndex("resume")));
                    downloadInfo.setAcceptRanges(downloadInfo.getResume() == Resume.YES ? i2 : 0);
                    downloadInfo.setState(cursor5.getInt(cursor5.getColumnIndex("state")));
                    downloadInfo.setOriginalState(downloadInfo.getState());
                    downloadInfo.setCredentials(cursor5.getString(cursor5.getColumnIndex("user")), d43.m4413(cursor5.getString(cursor5.getColumnIndex("pass"))));
                    downloadInfo.setType(cursor5.getInt(cursor5.getColumnIndex("type")));
                    downloadInfo.setAddedOn(cursor5.getString(cursor5.getColumnIndex("addedon")));
                    downloadInfo.setCompletedOn(cursor5.getString(cursor5.getColumnIndex("completedon")));
                    downloadInfo.setScheduled(cursor5.getInt(cursor5.getColumnIndex("scheduled")) == i2);
                    downloadInfo.setDownLimit(cursor5.getInt(cursor5.getColumnIndex("speedlimit")));
                    downloadInfo.setUpLimit(cursor5.getInt(cursor5.getColumnIndex("torrent_up_limit")));
                    downloadInfo.setWifiOnly(cursor5.getInt(cursor5.getColumnIndex("wifionly")) == 1);
                    downloadInfo.setProxy(cursor5.getInt(cursor5.getColumnIndex("proxy")) == 1);
                    downloadInfo.setRetry(cursor5.getInt(cursor5.getColumnIndex("retry")) == 1);
                    downloadInfo.setUserAgent(cursor5.getString(cursor5.getColumnIndex("useragent")));
                    downloadInfo.setReferer(cursor5.getString(cursor5.getColumnIndex("referer")));
                    downloadInfo.setContentType(cursor5.getString(cursor5.getColumnIndex("contenttype")));
                    downloadInfo.setMaxRetries(cursor5.getInt(cursor5.getColumnIndex("maxretries")));
                    downloadInfo.setHidden(cursor5.getInt(cursor5.getColumnIndex("hidden")) == 1);
                    downloadInfo.setM3u8Threadnum(cursor5.getInt(cursor5.getColumnIndex("m3u8threadnum")));
                    downloadInfo.setOrderNum(cursor5.getInt(cursor5.getColumnIndex("ordernum")));
                    downloadInfo.setUseReferer(cursor5.getInt(cursor5.getColumnIndex("use_referer")));
                    downloadInfo.setUseDBResume(cursor5.getInt(cursor5.getColumnIndex("use_db_resume")) == 1);
                    downloadInfo.setThreadCountUser(cursor5.getInt(cursor5.getColumnIndex("thread_count_user")));
                    downloadInfo.setNameOrig(cursor5.getString(cursor5.getColumnIndex("original_name")));
                    downloadInfo.setOldPartsType(cursor5.getInt(cursor5.getColumnIndex("old_parts_type")) == 1);
                    downloadInfo.setOldM3u8Type(cursor5.getInt(cursor5.getColumnIndex("old_m3u8_type")) == 1);
                    downloadInfo.setHasNoAudio(cursor5.getInt(cursor5.getColumnIndex("has_no_audio")) == 1);
                    downloadInfo.setAdvanceDownloadMethod(cursor5.getInt(cursor5.getColumnIndex("advance_download_method")) == 1);
                    downloadInfo.setLinkType(cursor5.getInt(cursor5.getColumnIndex("link_type")));
                    downloadInfo.setSpecialType(cursor5.getInt(cursor5.getColumnIndex("special_type")));
                    downloadInfo.setUseUuidForPartsName(cursor5.getInt(cursor5.getColumnIndex("use_uuid4_parts")) == 1);
                    downloadInfo.setConversionNeeded(cursor5.getInt(cursor5.getColumnIndex("conversion_needed")) == 1);
                    downloadInfo.setRuntime(cursor5.getDouble(cursor5.getColumnIndex("runtime")));
                    downloadInfo.setCookies(cursor5.getString(cursor5.getColumnIndex("cookies")));
                    downloadInfo.setRefererOriginal(cursor5.getString(cursor5.getColumnIndex("referer_orig")));
                    downloadInfo.setContentEncoding(cursor5.getString(cursor5.getColumnIndex("content_encoding")));
                    downloadInfo.setActiveTime(cursor5.getLong(cursor5.getColumnIndex("active_time")));
                    downloadInfo.setAudioUri(cursor5.getString(cursor5.getColumnIndex("audio_uri")));
                    downloadInfo.setM3u8(cursor5.getInt(cursor5.getColumnIndex("is_m3u8")) == 1);
                    downloadInfo.setM3u8EncryptedStream(cursor5.getInt(cursor5.getColumnIndex("is_m3u8_encrypted")) == 1);
                    downloadInfo.setSplitFileType(cursor5.getInt(cursor5.getColumnIndex("is_split_type")) == 1);
                    downloadInfo.setTotalPartsCount(cursor5.getInt(cursor5.getColumnIndex("part_count")));
                    downloadInfo.setTotalPartsFinished(cursor5.getInt(cursor5.getColumnIndex("m3u8_percent_completeion")));
                    downloadInfo.setVersion(cursor5.getInt(cursor5.getColumnIndex("version")));
                    downloadInfo.setfFmpegConcatRequired(cursor5.getInt(cursor5.getColumnIndex("ffmpeg_concat_required")) == 1);
                    downloadInfo.setIdentifier(cursor5.getString(cursor5.getColumnIndex("identifier")));
                    downloadInfo.setfFmpegConcatRequiredForAudio(cursor5.getInt(cursor5.getColumnIndex("ffmpeg_concat_required_audio")) == 1);
                    downloadInfo.setfFmpegConcatRequiredForVideo(cursor5.getInt(cursor5.getColumnIndex("ffmpeg_concat_required_video")) == 1);
                    downloadInfo.setAdditionalHeaders(cursor5.getString(cursor5.getColumnIndex("additional_headers")));
                    downloadInfo.setM3u8DecryptionKeyRequired(cursor5.getInt(cursor5.getColumnIndex("m3u8_key_req")) == 1);
                    downloadInfo.setInitialUrl(cursor5.getString(cursor5.getColumnIndex("initial_url")));
                    downloadInfo.setSecureUri(cursor5.getInt(cursor5.getColumnIndex("secure_uri")) == 1);
                    downloadInfo.setAdditionalFields(cursor5.getString(cursor5.getColumnIndex("additional_fields")));
                    downloadInfo.setFlags(cursor5.getInt(cursor5.getColumnIndex("flags")));
                    downloadInfo.setThreadCount(downloadInfo.getTotalPartsCount());
                    downloadInfo.setPercents(d43.m4312(cursor5.getString(cursor5.getColumnIndex("thread_percents"))));
                    if (downloadInfo.isDecryptStateAny()) {
                        downloadInfo.setState(171);
                    } else if (downloadInfo.isMergeStateAny(true, false)) {
                        downloadInfo.setState(145);
                    } else if (downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading()) {
                        downloadInfo.setState(0);
                    }
                    downloadInfo.setLength(cursor5.getLong(cursor5.getColumnIndex("length")));
                    downloadInfo.setFinished((downloadInfo.isM3u8() && downloadInfo.isFinished() && downloadInfo.getLength() > j) ? downloadInfo.getLength() : cursor5.getLong(cursor5.getColumnIndex("torrent_finished")));
                    if (cursor5.getInt(cursor5.getColumnIndex("is_torrent")) == 1 && d43.m4365()) {
                        try {
                            torrent = new Torrent();
                            torrent.setNewTorrent(cursor5.getInt(cursor5.getColumnIndex("new_torrent")) == 1);
                            torrent.setHash(cursor5.getString(cursor5.getColumnIndex("info_hash")));
                            downloadInfo.setThreadnum(1, true);
                            downloadInfo.setResume(true);
                            downloadInfo.setAcceptRanges(true);
                            downloadInfo.setMaxRetries(0);
                            downloadInfo.setRetry(true);
                            downloadInfo.setType(8);
                            torrent.setSequential(cursor5.getInt(cursor5.getColumnIndex("is_sequential")) == 1);
                            j2 = j;
                        } catch (Exception e) {
                            e = e;
                            j2 = j;
                        }
                        try {
                            torrent.setDownSpeed(j2);
                            torrent.setUpSpeed(j2);
                            torrent.setAvailability(0.0d);
                            torrent.setDownloadingMetadata(false);
                            torrent.setSeeders(cursor5.getInt(cursor5.getColumnIndex("torrent_seeders")));
                            torrent.setLeechers(cursor5.getInt(cursor5.getColumnIndex("torrent_leechers")));
                            torrent.setNewTrackers(d43.m4591(cursor5.getString(cursor5.getColumnIndex("new_trackers"))));
                            downloadInfo.setTorrent(torrent);
                        } catch (Exception e2) {
                            e = e2;
                            z2 = false;
                            d43.m4429(e.getMessage(), e.toString());
                            downloadInfo.setMoveFile(cursor5.getInt(cursor5.getColumnIndex("move_file")) != 1 ? true : z2);
                            downloadInfo.setMoved(cursor5.getInt(cursor5.getColumnIndex("moved")) != 1 ? true : z2);
                            downloadInfo.setDirIsFolder(cursor5.getInt(cursor5.getColumnIndex("dir_is_folder")) != 1 ? true : z2);
                            downloadInfo.setScriptId(cursor5.getString(cursor5.getColumnIndex("script_id")));
                            downloadInfo.setScriptDownloadId(cursor5.getString(cursor5.getColumnIndex("script_download_id")));
                            downloadInfo.setSystemDownload(cursor5.getInt(cursor5.getColumnIndex("system_download")) != 1 ? true : z2);
                            downloadInfo.setSystemDownloadId(cursor5.getLong(cursor5.getColumnIndex("system_download_id")));
                            if (z) {
                            }
                            arrayList.add(downloadInfo);
                            j = j2;
                            i2 = 1;
                        }
                    } else {
                        j2 = j;
                    }
                    z2 = false;
                    downloadInfo.setMoveFile(cursor5.getInt(cursor5.getColumnIndex("move_file")) != 1 ? true : z2);
                    downloadInfo.setMoved(cursor5.getInt(cursor5.getColumnIndex("moved")) != 1 ? true : z2);
                    downloadInfo.setDirIsFolder(cursor5.getInt(cursor5.getColumnIndex("dir_is_folder")) != 1 ? true : z2);
                    downloadInfo.setScriptId(cursor5.getString(cursor5.getColumnIndex("script_id")));
                    downloadInfo.setScriptDownloadId(cursor5.getString(cursor5.getColumnIndex("script_download_id")));
                    downloadInfo.setSystemDownload(cursor5.getInt(cursor5.getColumnIndex("system_download")) != 1 ? true : z2);
                    downloadInfo.setSystemDownloadId(cursor5.getLong(cursor5.getColumnIndex("system_download_id")));
                    if (z) {
                        downloadInfo.setMissingFileInd(z);
                    }
                    arrayList.add(downloadInfo);
                    j = j2;
                    i2 = 1;
                }
                d43.m4385(cursor5);
                HashMap hashMap3 = new HashMap(arrayList.size());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    DownloadInfo downloadInfo2 = (DownloadInfo) it.next();
                    if (!downloadInfo2.isTorrent() && !downloadInfo2.isM3u8() && downloadInfo2.isFinished() && downloadInfo2.getFinished() != downloadInfo2.getLength()) {
                        hashMap3.put(downloadInfo2.getUUID(), downloadInfo2);
                    }
                }
                m7736(hashMap3);
                hashMap3.clear();
            } catch (Throwable th6) {
                throw th6;
            }
        } catch (Exception unused2) {
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x07b6, code lost:
    
        if (r4.value() != 0) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x06d8, code lost:
    
        if (r5.getSpecialType() <= 0) goto L236;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList m7705(Context context, ArrayList arrayList) {
        HashMap hashMap;
        HashMap hashMap2;
        Cursor cursor;
        long j;
        boolean z;
        add_torrent_params add_torrent_paramsVar;
        add_torrent_params add_torrent_paramsVar2;
        Tracker[] trackerArr;
        byte[] m7038;
        long j2;
        if (arrayList != null && arrayList.size() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        String str = "select * from downloads where state <> 105 order by addedon desc";
        ?? r4 = 0;
        if (arrayList != null) {
            try {
                if (arrayList.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("select * from downloads where upper(tag) in(");
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        sb.append("'");
                        sb.append(((String) arrayList.get(i2)).toUpperCase(Locale.ROOT).replace("'", "''"));
                        if (i2 == arrayList.size() - 1) {
                            sb.append("'");
                        } else {
                            sb.append("', ");
                        }
                    }
                    sb.append(") order by addedon desc");
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    str = sb2;
                }
            } catch (Exception unused) {
            }
        }
        SQLiteDatabase m7728 = m7728();
        HashMap hashMap3 = new HashMap();
        HashSet hashSet = new HashSet();
        Cursor rawQuery = m7728.rawQuery(str, null);
        HashMap hashMap4 = new HashMap();
        int i3 = 0;
        while (rawQuery.moveToNext()) {
            Set set = (Set) hashMap4.get(Integer.valueOf(i3));
            if (set != null) {
                if (set.size() > 99) {
                    i3++;
                } else {
                    set.add(rawQuery.getString(rawQuery.getColumnIndex("tag")));
                }
            }
            set = new HashSet();
            hashMap4.put(Integer.valueOf(i3), set);
            set.add(rawQuery.getString(rawQuery.getColumnIndex("tag")));
        }
        d43.m4385(rawQuery);
        try {
            Iterator it = hashMap4.values().iterator();
            while (it.hasNext()) {
                Set set2 = (Set) it.next();
                try {
                    rawQuery = m7728.rawQuery("select id, tag, uri, split_file_type, finished, length, m3u8key from threads where " + d43.m4487(set2.size(), "tag"), (String[]) set2.toArray(new String[0]));
                    while (rawQuery.moveToNext()) {
                        ThreadInfo threadInfo = new ThreadInfo();
                        threadInfo.m2643(rawQuery.getInt(rawQuery.getColumnIndex("id")));
                        threadInfo.m2644(rawQuery.getString(rawQuery.getColumnIndex("tag")));
                        if (!hashSet.contains(threadInfo.m2654())) {
                            threadInfo.m2662(rawQuery.getString(rawQuery.getColumnIndex("uri")));
                            if (!TextUtils.isEmpty(threadInfo.m2646())) {
                                hashSet.add(threadInfo.m2654());
                            }
                        }
                        threadInfo.m2661(rawQuery.getInt(rawQuery.getColumnIndex("split_file_type")));
                        hashMap = hashMap4;
                        Iterator it2 = it;
                        try {
                            threadInfo.f1787 = rawQuery.getLong(rawQuery.getColumnIndex("finished"));
                            threadInfo.m2663(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                            try {
                                threadInfo.f1797 = rawQuery.getString(rawQuery.getColumnIndex("m3u8key"));
                            } catch (Throwable unused2) {
                            }
                            List list = (List) hashMap3.get(threadInfo.m2654());
                            if (list == null) {
                                list = new ArrayList();
                                hashMap3.put(threadInfo.m2654(), list);
                            }
                            list.add(threadInfo);
                            hashMap4 = hashMap;
                            it = it2;
                        } catch (Throwable th) {
                            th = th;
                            d43.m4385(rawQuery);
                            throw th;
                        }
                    }
                    hashMap = hashMap4;
                    Iterator it3 = it;
                    try {
                        d43.m4385(rawQuery);
                        hashMap4 = hashMap;
                        it = it3;
                    } catch (Throwable th2) {
                        th = th2;
                        hashMap.clear();
                        hashSet.clear();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    hashMap = hashMap4;
                }
            }
            hashMap4.clear();
            hashSet.clear();
            try {
                Cursor rawQuery2 = m7728.rawQuery(str, null);
                while (rawQuery2.moveToNext()) {
                    try {
                        DownloadInfo downloadInfo = new DownloadInfo();
                        downloadInfo.setId(rawQuery2.getInt(rawQuery2.getColumnIndex("_id")));
                        downloadInfo.setState(rawQuery2.getInt(rawQuery2.getColumnIndex("state")));
                        downloadInfo.setOriginalState(downloadInfo.getState());
                        downloadInfo.setKey(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
                        downloadInfo.setUri(rawQuery2.getString(rawQuery2.getColumnIndex("uri")));
                        downloadInfo.setDir(rawQuery2.getString(rawQuery2.getColumnIndex("path")));
                        downloadInfo.setName(rawQuery2.getString(rawQuery2.getColumnIndex("name")));
                        downloadInfo.setThreadnum(rawQuery2.getInt(rawQuery2.getColumnIndex("threadnum")), r4);
                        downloadInfo.setResume(rawQuery2.getInt(rawQuery2.getColumnIndex("resume")));
                        downloadInfo.setAcceptRanges(downloadInfo.getResume() == Resume.YES ? true : r4);
                        downloadInfo.setCredentials(rawQuery2.getString(rawQuery2.getColumnIndex("user")), d43.m4413(rawQuery2.getString(rawQuery2.getColumnIndex("pass"))));
                        downloadInfo.setType(rawQuery2.getInt(rawQuery2.getColumnIndex("type")));
                        downloadInfo.setAddedOn(rawQuery2.getString(rawQuery2.getColumnIndex("addedon")));
                        downloadInfo.setCompletedOn(rawQuery2.getString(rawQuery2.getColumnIndex("completedon")));
                        downloadInfo.setScheduled(rawQuery2.getInt(rawQuery2.getColumnIndex("scheduled")) == 1 ? true : r4);
                        downloadInfo.setDownLimit(rawQuery2.getInt(rawQuery2.getColumnIndex("speedlimit")));
                        downloadInfo.setUpLimit(rawQuery2.getInt(rawQuery2.getColumnIndex("torrent_up_limit")));
                        downloadInfo.setWifiOnly(rawQuery2.getInt(rawQuery2.getColumnIndex("wifionly")) == 1 ? true : r4);
                        downloadInfo.setProxy(rawQuery2.getInt(rawQuery2.getColumnIndex("proxy")) == 1 ? true : r4);
                        downloadInfo.setRetry(rawQuery2.getInt(rawQuery2.getColumnIndex("retry")) == 1 ? true : r4);
                        downloadInfo.setUserAgent(rawQuery2.getString(rawQuery2.getColumnIndex("useragent")));
                        downloadInfo.setReferer(rawQuery2.getString(rawQuery2.getColumnIndex("referer")));
                        downloadInfo.setContentType(rawQuery2.getString(rawQuery2.getColumnIndex("contenttype")));
                        downloadInfo.setMaxRetries(rawQuery2.getInt(rawQuery2.getColumnIndex("maxretries")));
                        downloadInfo.setHidden(rawQuery2.getInt(rawQuery2.getColumnIndex("hidden")) == 1 ? true : r4);
                        downloadInfo.setM3u8Threadnum(rawQuery2.getInt(rawQuery2.getColumnIndex("m3u8threadnum")));
                        downloadInfo.setOrderNum(rawQuery2.getInt(rawQuery2.getColumnIndex("ordernum")));
                        downloadInfo.setUseReferer(rawQuery2.getInt(rawQuery2.getColumnIndex("use_referer")));
                        downloadInfo.setUseDBResume(rawQuery2.getInt(rawQuery2.getColumnIndex("use_db_resume")) == 1 ? true : r4);
                        downloadInfo.setThreadCountUser(rawQuery2.getInt(rawQuery2.getColumnIndex("thread_count_user")));
                        downloadInfo.setNameOrig(rawQuery2.getString(rawQuery2.getColumnIndex("original_name")));
                        downloadInfo.setOldPartsType(rawQuery2.getInt(rawQuery2.getColumnIndex("old_parts_type")) == 1 ? true : r4);
                        downloadInfo.setOldM3u8Type(rawQuery2.getInt(rawQuery2.getColumnIndex("old_m3u8_type")) == 1 ? true : r4);
                        downloadInfo.setHasNoAudio(rawQuery2.getInt(rawQuery2.getColumnIndex("has_no_audio")) == 1 ? true : r4);
                        downloadInfo.setAdvanceDownloadMethod(rawQuery2.getInt(rawQuery2.getColumnIndex("advance_download_method")) == 1 ? true : r4);
                        downloadInfo.setLinkType(rawQuery2.getInt(rawQuery2.getColumnIndex("link_type")));
                        downloadInfo.setSpecialType(rawQuery2.getInt(rawQuery2.getColumnIndex("special_type")));
                        downloadInfo.setUseUuidForPartsName(rawQuery2.getInt(rawQuery2.getColumnIndex("use_uuid4_parts")) == 1 ? true : r4);
                        downloadInfo.setConversionNeeded(rawQuery2.getInt(rawQuery2.getColumnIndex("conversion_needed")) == 1 ? true : r4);
                        downloadInfo.setRuntime(rawQuery2.getDouble(rawQuery2.getColumnIndex("runtime")));
                        downloadInfo.setCookies(rawQuery2.getString(rawQuery2.getColumnIndex("cookies")));
                        downloadInfo.setRefererOriginal(rawQuery2.getString(rawQuery2.getColumnIndex("referer_orig")));
                        downloadInfo.setContentEncoding(rawQuery2.getString(rawQuery2.getColumnIndex("content_encoding")));
                        downloadInfo.setActiveTime(rawQuery2.getLong(rawQuery2.getColumnIndex("active_time")));
                        downloadInfo.setAudioUri(rawQuery2.getString(rawQuery2.getColumnIndex("audio_uri")));
                        downloadInfo.setM3u8(rawQuery2.getInt(rawQuery2.getColumnIndex("is_m3u8")) == 1 ? true : r4);
                        downloadInfo.setM3u8EncryptedStream(rawQuery2.getInt(rawQuery2.getColumnIndex("is_m3u8_encrypted")) == 1 ? true : r4);
                        downloadInfo.setSplitFileType(rawQuery2.getInt(rawQuery2.getColumnIndex("is_split_type")) == 1 ? true : r4);
                        downloadInfo.setTotalPartsCount(rawQuery2.getInt(rawQuery2.getColumnIndex("part_count")));
                        downloadInfo.setTotalPartsFinished(rawQuery2.getInt(rawQuery2.getColumnIndex("m3u8_percent_completeion")));
                        downloadInfo.setVersion(rawQuery2.getInt(rawQuery2.getColumnIndex("version")));
                        downloadInfo.setfFmpegConcatRequired(rawQuery2.getInt(rawQuery2.getColumnIndex("ffmpeg_concat_required")) == 1 ? true : r4);
                        downloadInfo.setIdentifier(rawQuery2.getString(rawQuery2.getColumnIndex("identifier")));
                        downloadInfo.setfFmpegConcatRequiredForAudio(rawQuery2.getInt(rawQuery2.getColumnIndex("ffmpeg_concat_required_audio")) == 1 ? true : r4);
                        downloadInfo.setfFmpegConcatRequiredForVideo(rawQuery2.getInt(rawQuery2.getColumnIndex("ffmpeg_concat_required_video")) == 1 ? true : r4);
                        downloadInfo.setAdditionalHeaders(rawQuery2.getString(rawQuery2.getColumnIndex("additional_headers")));
                        downloadInfo.setM3u8DecryptionKeyRequired(rawQuery2.getInt(rawQuery2.getColumnIndex("m3u8_key_req")) == 1 ? true : r4);
                        downloadInfo.setInitialUrl(rawQuery2.getString(rawQuery2.getColumnIndex("initial_url")));
                        downloadInfo.setSecureUri(rawQuery2.getInt(rawQuery2.getColumnIndex("secure_uri")) == 1 ? true : r4);
                        downloadInfo.setAdditionalFields(rawQuery2.getString(rawQuery2.getColumnIndex("additional_fields")));
                        downloadInfo.setFlags(rawQuery2.getInt(rawQuery2.getColumnIndex("flags")));
                        if (downloadInfo.isDecryptStateAny()) {
                            downloadInfo.setState(171);
                        } else if (downloadInfo.isMergeStateAny(true, r4)) {
                            downloadInfo.setState(145);
                        } else if (downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading()) {
                            downloadInfo.setState(r4);
                        }
                        List<ThreadInfo> list2 = (List) hashMap3.get(downloadInfo.getUUID());
                        if (list2 == null || list2.isEmpty()) {
                            hashMap2 = hashMap3;
                            j = 0;
                            if (downloadInfo.getLinkType() != 1) {
                            }
                        } else {
                            TreeMap treeMap = new TreeMap();
                            int i4 = r4;
                            int i5 = i4;
                            int i6 = i5 == true ? 1 : 0;
                            long j3 = 0;
                            j = 0;
                            long j4 = 0;
                            boolean z2 = i5;
                            for (ThreadInfo threadInfo2 : list2) {
                                boolean z3 = z2;
                                if (z2 == 0) {
                                    z3 = z2;
                                    if (!d43.m4749(threadInfo2.m2646())) {
                                        z3 = true;
                                    }
                                }
                                long m2658 = j3 + threadInfo2.m2658();
                                j4 += threadInfo2.m2655();
                                if (threadInfo2.m2655() <= 0) {
                                    hashMap2 = hashMap3;
                                    j2 = m2658;
                                    if (!z3) {
                                        treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(0.0f));
                                    }
                                } else if (threadInfo2.m2658() >= threadInfo2.m2655()) {
                                    if (z3) {
                                        hashMap2 = hashMap3;
                                    } else {
                                        hashMap2 = hashMap3;
                                        try {
                                            treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(1.0f));
                                        } catch (Throwable th4) {
                                            th = th4;
                                            cursor = rawQuery2;
                                            d43.m4385(cursor);
                                            hashMap2.clear();
                                            throw th;
                                        }
                                    }
                                    i4++;
                                    i6 += 100;
                                    j2 = m2658;
                                } else {
                                    hashMap2 = hashMap3;
                                    j2 = m2658;
                                    float m26582 = ((float) threadInfo2.m2658()) / ((float) threadInfo2.m2655());
                                    i6 = (int) ((100.0f * m26582) + i6);
                                    if (!z3) {
                                        treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(m26582));
                                    }
                                }
                                if (!downloadInfo.isM3u8EncryptedStream() && !d43.m4749(threadInfo2.m2653())) {
                                    downloadInfo.setM3u8EncryptedStream(true);
                                }
                                if (threadInfo2.m2648() > 0 && !downloadInfo.isSplitFileType()) {
                                    downloadInfo.setSplitFileType(true);
                                }
                                hashMap3 = hashMap2;
                                j3 = j2;
                                z2 = z3;
                            }
                            hashMap2 = hashMap3;
                            downloadInfo.setThreadCount(list2.size());
                            if (downloadInfo.getThreadCount() <= 0) {
                                downloadInfo.setThreadCount(downloadInfo.getThreadnum());
                            }
                            downloadInfo.setFinished(j3);
                            downloadInfo.setM3u8(z2);
                            if (z2 != 0) {
                                downloadInfo.setTotalPartsCount(list2.size());
                                downloadInfo.setTotalPartsFinished(i4);
                                downloadInfo.setM3u8PartsStatus(i6);
                            } else {
                                downloadInfo.setPercents(treeMap);
                            }
                            if (j4 > 0 && j3 >= j4 && !downloadInfo.isMergeStateAny(true, true) && !downloadInfo.isMovingOrDecrypting() && z2 == 0 && !downloadInfo.isAudioVideo()) {
                                downloadInfo.setState(105);
                            }
                            if (z2 != 0 && downloadInfo.getState() != 105 && !downloadInfo.isMovingOrDecrypting() && !downloadInfo.isMergeStateAny(true, true)) {
                                if (downloadInfo.isMpd()) {
                                    j4 = rawQuery2.getLong(rawQuery2.getColumnIndex("length"));
                                }
                            }
                            downloadInfo.setLength(j4);
                        }
                        if (rawQuery2.getInt(rawQuery2.getColumnIndex("is_torrent")) == 1 && d43.m4365()) {
                            try {
                                Torrent torrent = new Torrent();
                                torrent.setNewTorrent(rawQuery2.getInt(rawQuery2.getColumnIndex("new_torrent")) == 1);
                                torrent.setHash(rawQuery2.getString(rawQuery2.getColumnIndex("info_hash")));
                                downloadInfo.setLength(rawQuery2.getLong(rawQuery2.getColumnIndex("length")));
                                downloadInfo.setFinished(rawQuery2.getLong(rawQuery2.getColumnIndex("torrent_finished")));
                                downloadInfo.setThreadnum(1, true);
                                downloadInfo.setResume(true);
                                downloadInfo.setAcceptRanges(true);
                                downloadInfo.setMaxRetries(0);
                                downloadInfo.setRetry(true);
                                downloadInfo.setType(8);
                                torrent.setSequential(rawQuery2.getInt(rawQuery2.getColumnIndex("is_sequential")) == 1);
                                long j5 = j;
                                torrent.setDownSpeed(j5);
                                torrent.setUpSpeed(j5);
                                torrent.setAvailability(0.0d);
                                torrent.setDownloadingMetadata(false);
                                torrent.setSeeders(rawQuery2.getInt(rawQuery2.getColumnIndex("torrent_seeders")));
                                torrent.setLeechers(rawQuery2.getInt(rawQuery2.getColumnIndex("torrent_leechers")));
                                if (!d43.m4749(torrent.getResumeFile()) && (m7038 = new lx0(torrent.getResumeFile()).m7038()) != null) {
                                    error_code error_codeVar = new error_code();
                                    add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar);
                                }
                                add_torrent_paramsVar = null;
                                Priority[] m4594 = d43.m4594(rawQuery2.getString(rawQuery2.getColumnIndex("file_priorities")));
                                long[] m4592 = d43.m4592(rawQuery2.getString(rawQuery2.getColumnIndex("file_progress")));
                                if (d43.m4749(torrent.getTorrentFile()) || !new File(torrent.getTorrentFile()).exists()) {
                                    add_torrent_paramsVar2 = add_torrent_paramsVar;
                                } else {
                                    TorrentInfo torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                                    torrent.setComment(torrentInfo.comment());
                                    torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                                    torrent.setTotalPieces(torrentInfo.numPieces());
                                    torrent.setPieceSize(torrentInfo.pieceLength());
                                    TorrentFile[] torrentFileArr = new TorrentFile[torrentInfo.numFiles()];
                                    FileStorage files = torrentInfo.files();
                                    int i7 = 0;
                                    while (i7 < torrentInfo.numFiles()) {
                                        int i8 = i7;
                                        torrentFileArr[i8] = new TorrentFile(i8, files.fileName(i7), files.filePath(i7), (m4592 == null || i7 >= m4592.length) ? 0L : m4592[i7], files.fileSize(i7), (m4594 == null || i7 >= m4594.length) ? Priority.NORMAL : m4594[i7]);
                                        i7 = i8 + 1;
                                    }
                                    if (add_torrent_paramsVar != null) {
                                        string_vector string_vectorVar = add_torrent_paramsVar.get_trackers();
                                        int size = string_vectorVar.size();
                                        trackerArr = new Tracker[size];
                                        int i9 = 0;
                                        while (i9 < size) {
                                            trackerArr[i9] = new Tracker(string_vectorVar.get(i9), 3, "");
                                            i9++;
                                            add_torrent_paramsVar = add_torrent_paramsVar;
                                        }
                                        add_torrent_paramsVar2 = add_torrent_paramsVar;
                                    } else {
                                        add_torrent_paramsVar2 = add_torrent_paramsVar;
                                        ArrayList<AnnounceEntry> trackers = torrentInfo.trackers();
                                        int size2 = trackers.size();
                                        trackerArr = new Tracker[size2];
                                        for (int i10 = 0; i10 < size2; i10++) {
                                            trackerArr[i10] = new Tracker(trackers.get(i10).url(), 3, "");
                                        }
                                    }
                                    torrent.setFiles(torrentFileArr);
                                    torrent.setTrackers(trackerArr);
                                }
                                if (add_torrent_paramsVar2 != null) {
                                    torrent.setUploaded(add_torrent_paramsVar2.getTotal_uploaded());
                                    torrent.setActiveTime(add_torrent_paramsVar2.getActive_time());
                                    torrent.setSeedingTime(add_torrent_paramsVar2.getSeeding_time());
                                    torrent.setDownloadedPieces(z41.m10292(add_torrent_paramsVar2));
                                }
                                if (downloadInfo.getFinished() > 0) {
                                    torrent.setShareRatio(torrent.getUploaded() / downloadInfo.getFinished());
                                }
                                torrent.setNewTrackers(d43.m4591(rawQuery2.getString(rawQuery2.getColumnIndex("new_trackers"))));
                                downloadInfo.setTorrent(torrent);
                            } catch (Exception e) {
                                z = false;
                                d43.m4429(e.getMessage(), e.toString());
                            }
                        }
                        z = false;
                        downloadInfo.setMoveFile(rawQuery2.getInt(rawQuery2.getColumnIndex("move_file")) == 1 ? true : z);
                        downloadInfo.setMoved(rawQuery2.getInt(rawQuery2.getColumnIndex("moved")) == 1 ? true : z);
                        downloadInfo.setDirIsFolder(rawQuery2.getInt(rawQuery2.getColumnIndex("dir_is_folder")) == 1 ? true : z);
                        downloadInfo.setScriptId(rawQuery2.getString(rawQuery2.getColumnIndex("script_id")));
                        downloadInfo.setScriptDownloadId(rawQuery2.getString(rawQuery2.getColumnIndex("script_download_id")));
                        downloadInfo.setSystemDownload(rawQuery2.getInt(rawQuery2.getColumnIndex("system_download")) == 1 ? true : z);
                        downloadInfo.setSystemDownloadId(rawQuery2.getLong(rawQuery2.getColumnIndex("system_download_id")));
                        if (!downloadInfo.isMergeStateAny(true, true) && !downloadInfo.isDecryptStateAny() && (!downloadInfo.isFinished() || (downloadInfo.isTorrent() && d43.m4567(context).f11075))) {
                            arrayList2.add(downloadInfo);
                        }
                        r4 = z;
                        hashMap3 = hashMap2;
                    } catch (Throwable th5) {
                        th = th5;
                        hashMap2 = hashMap3;
                    }
                }
                HashMap hashMap5 = hashMap3;
                d43.m4385(rawQuery2);
                hashMap5.clear();
                return arrayList2;
            } catch (Throwable th6) {
                th = th6;
                hashMap2 = hashMap3;
                cursor = null;
            }
        } catch (Throwable th7) {
            th = th7;
            hashMap = hashMap4;
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int m7706(String str) {
        if (d43.m4749(str)) {
            return -1;
        }
        Cursor cursor = null;
        try {
            cursor = ((cz) this.f10826).getReadableDatabase().rawQuery("select _id from downloads where upper(tag) = ?", new String[]{str.toUpperCase(Locale.ROOT)});
            int i2 = cursor.moveToNext() ? cursor.getInt(cursor.getColumnIndex("_id")) : -1;
            d43.m4385(cursor);
            return i2;
        } catch (Exception unused) {
            d43.m4385(cursor);
            return 0;
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x06e8 A[Catch: Exception -> 0x0778, all -> 0x0807, TRY_ENTER, TryCatch #1 {Exception -> 0x0778, blocks: (B:157:0x0580, B:160:0x0595, B:163:0x05e2, B:165:0x061c, B:167:0x062b, B:170:0x0641, B:172:0x0667, B:174:0x0676, B:175:0x06b0, B:178:0x06b8, B:180:0x06bb, B:182:0x06c3, B:184:0x06c6, B:185:0x06cb, B:187:0x06c9, B:192:0x06e8, B:194:0x06f5, B:196:0x0724, B:197:0x0703, B:199:0x0710, B:202:0x072c, B:203:0x074b, B:205:0x0755, B:206:0x0763), top: B:156:0x0580, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0703 A[Catch: Exception -> 0x0778, all -> 0x0807, TryCatch #1 {Exception -> 0x0778, blocks: (B:157:0x0580, B:160:0x0595, B:163:0x05e2, B:165:0x061c, B:167:0x062b, B:170:0x0641, B:172:0x0667, B:174:0x0676, B:175:0x06b0, B:178:0x06b8, B:180:0x06bb, B:182:0x06c3, B:184:0x06c6, B:185:0x06cb, B:187:0x06c9, B:192:0x06e8, B:194:0x06f5, B:196:0x0724, B:197:0x0703, B:199:0x0710, B:202:0x072c, B:203:0x074b, B:205:0x0755, B:206:0x0763), top: B:156:0x0580, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x072c A[Catch: Exception -> 0x0778, all -> 0x0807, TryCatch #1 {Exception -> 0x0778, blocks: (B:157:0x0580, B:160:0x0595, B:163:0x05e2, B:165:0x061c, B:167:0x062b, B:170:0x0641, B:172:0x0667, B:174:0x0676, B:175:0x06b0, B:178:0x06b8, B:180:0x06bb, B:182:0x06c3, B:184:0x06c6, B:185:0x06cb, B:187:0x06c9, B:192:0x06e8, B:194:0x06f5, B:196:0x0724, B:197:0x0703, B:199:0x0710, B:202:0x072c, B:203:0x074b, B:205:0x0755, B:206:0x0763), top: B:156:0x0580, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0755 A[Catch: Exception -> 0x0778, all -> 0x0807, TryCatch #1 {Exception -> 0x0778, blocks: (B:157:0x0580, B:160:0x0595, B:163:0x05e2, B:165:0x061c, B:167:0x062b, B:170:0x0641, B:172:0x0667, B:174:0x0676, B:175:0x06b0, B:178:0x06b8, B:180:0x06bb, B:182:0x06c3, B:184:0x06c6, B:185:0x06cb, B:187:0x06c9, B:192:0x06e8, B:194:0x06f5, B:196:0x0724, B:197:0x0703, B:199:0x0710, B:202:0x072c, B:203:0x074b, B:205:0x0755, B:206:0x0763), top: B:156:0x0580, outer: #0 }] */
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DownloadInfo m7707(String str, String str2, String str3) {
        Cursor cursor;
        DownloadInfo downloadInfo;
        long j;
        boolean z;
        add_torrent_params add_torrent_paramsVar;
        TorrentInfo torrentInfo;
        int i2;
        Tracker[] trackerArr;
        byte[] m7038;
        long j2;
        if (d43.m4749(str) && (d43.m4749(str2) || d43.m4749(str3))) {
            return null;
        }
        SQLiteDatabase m7728 = m7728();
        try {
            Cursor rawQuery = d43.m4749(str) ? m7728.rawQuery("select * from downloads where script_id = ? and (script_download_id = ? or initial_url = ?)", new String[]{str2, str3, str3}) : m7728.rawQuery("select * from downloads where upper(tag) = ?", new String[]{str.toUpperCase(Locale.ROOT)});
            try {
                if (rawQuery.moveToNext()) {
                    DownloadInfo downloadInfo2 = new DownloadInfo();
                    downloadInfo2.setId(rawQuery.getInt(rawQuery.getColumnIndex("_id")));
                    downloadInfo2.setKey(rawQuery.getString(rawQuery.getColumnIndex("tag")));
                    downloadInfo2.setUri(rawQuery.getString(rawQuery.getColumnIndex("uri")));
                    downloadInfo2.setDir(rawQuery.getString(rawQuery.getColumnIndex("path")));
                    downloadInfo2.setName(rawQuery.getString(rawQuery.getColumnIndex("name")));
                    downloadInfo2.setThreadnum(rawQuery.getInt(rawQuery.getColumnIndex("threadnum")), false);
                    downloadInfo2.setResume(rawQuery.getInt(rawQuery.getColumnIndex("resume")));
                    boolean z2 = true;
                    downloadInfo2.setAcceptRanges(downloadInfo2.getResume() == Resume.YES);
                    downloadInfo2.setState(rawQuery.getInt(rawQuery.getColumnIndex("state")));
                    downloadInfo2.setOriginalState(downloadInfo2.getState());
                    downloadInfo2.setCredentials(rawQuery.getString(rawQuery.getColumnIndex("user")), d43.m4413(rawQuery.getString(rawQuery.getColumnIndex("pass"))));
                    downloadInfo2.setType(rawQuery.getInt(rawQuery.getColumnIndex("type")));
                    downloadInfo2.setAddedOn(rawQuery.getString(rawQuery.getColumnIndex("addedon")));
                    downloadInfo2.setCompletedOn(rawQuery.getString(rawQuery.getColumnIndex("completedon")));
                    downloadInfo2.setScheduled(rawQuery.getInt(rawQuery.getColumnIndex("scheduled")) == 1);
                    downloadInfo2.setDownLimit(rawQuery.getInt(rawQuery.getColumnIndex("speedlimit")));
                    downloadInfo2.setUpLimit(rawQuery.getInt(rawQuery.getColumnIndex("torrent_up_limit")));
                    downloadInfo2.setWifiOnly(rawQuery.getInt(rawQuery.getColumnIndex("wifionly")) == 1);
                    downloadInfo2.setProxy(rawQuery.getInt(rawQuery.getColumnIndex("proxy")) == 1);
                    downloadInfo2.setRetry(rawQuery.getInt(rawQuery.getColumnIndex("retry")) == 1);
                    downloadInfo2.setUserAgent(rawQuery.getString(rawQuery.getColumnIndex("useragent")));
                    downloadInfo2.setReferer(rawQuery.getString(rawQuery.getColumnIndex("referer")));
                    downloadInfo2.setContentType(rawQuery.getString(rawQuery.getColumnIndex("contenttype")));
                    downloadInfo2.setMaxRetries(rawQuery.getInt(rawQuery.getColumnIndex("maxretries")));
                    downloadInfo2.setHidden(rawQuery.getInt(rawQuery.getColumnIndex("hidden")) == 1);
                    downloadInfo2.setM3u8Threadnum(rawQuery.getInt(rawQuery.getColumnIndex("m3u8threadnum")));
                    downloadInfo2.setOrderNum(rawQuery.getInt(rawQuery.getColumnIndex("ordernum")));
                    downloadInfo2.setUseReferer(rawQuery.getInt(rawQuery.getColumnIndex("use_referer")));
                    downloadInfo2.setUseDBResume(rawQuery.getInt(rawQuery.getColumnIndex("use_db_resume")) == 1);
                    downloadInfo2.setThreadCountUser(rawQuery.getInt(rawQuery.getColumnIndex("thread_count_user")));
                    downloadInfo2.setNameOrig(rawQuery.getString(rawQuery.getColumnIndex("original_name")));
                    downloadInfo2.setOldPartsType(rawQuery.getInt(rawQuery.getColumnIndex("old_parts_type")) == 1);
                    downloadInfo2.setOldM3u8Type(rawQuery.getInt(rawQuery.getColumnIndex("old_m3u8_type")) == 1);
                    downloadInfo2.setHasNoAudio(rawQuery.getInt(rawQuery.getColumnIndex("has_no_audio")) == 1);
                    downloadInfo2.setAdvanceDownloadMethod(rawQuery.getInt(rawQuery.getColumnIndex("advance_download_method")) == 1);
                    downloadInfo2.setLinkType(rawQuery.getInt(rawQuery.getColumnIndex("link_type")));
                    downloadInfo2.setSpecialType(rawQuery.getInt(rawQuery.getColumnIndex("special_type")));
                    downloadInfo2.setUseUuidForPartsName(rawQuery.getInt(rawQuery.getColumnIndex("use_uuid4_parts")) == 1);
                    downloadInfo2.setConversionNeeded(rawQuery.getInt(rawQuery.getColumnIndex("conversion_needed")) == 1);
                    downloadInfo2.setRuntime(rawQuery.getDouble(rawQuery.getColumnIndex("runtime")));
                    downloadInfo2.setCookies(rawQuery.getString(rawQuery.getColumnIndex("cookies")));
                    downloadInfo2.setRefererOriginal(rawQuery.getString(rawQuery.getColumnIndex("referer_orig")));
                    downloadInfo2.setContentEncoding(rawQuery.getString(rawQuery.getColumnIndex("content_encoding")));
                    downloadInfo2.setActiveTime(rawQuery.getLong(rawQuery.getColumnIndex("active_time")));
                    downloadInfo2.setAudioUri(rawQuery.getString(rawQuery.getColumnIndex("audio_uri")));
                    downloadInfo2.setM3u8(rawQuery.getInt(rawQuery.getColumnIndex("is_m3u8")) == 1);
                    downloadInfo2.setM3u8EncryptedStream(rawQuery.getInt(rawQuery.getColumnIndex("is_m3u8_encrypted")) == 1);
                    downloadInfo2.setSplitFileType(rawQuery.getInt(rawQuery.getColumnIndex("is_split_type")) == 1);
                    downloadInfo2.setTotalPartsCount(rawQuery.getInt(rawQuery.getColumnIndex("part_count")));
                    downloadInfo2.setTotalPartsFinished(rawQuery.getInt(rawQuery.getColumnIndex("m3u8_percent_completeion")));
                    downloadInfo2.setVersion(rawQuery.getInt(rawQuery.getColumnIndex("version")));
                    downloadInfo2.setfFmpegConcatRequired(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required")) == 1);
                    downloadInfo2.setIdentifier(rawQuery.getString(rawQuery.getColumnIndex("identifier")));
                    downloadInfo2.setfFmpegConcatRequiredForAudio(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required_audio")) == 1);
                    downloadInfo2.setfFmpegConcatRequiredForVideo(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required_video")) == 1);
                    downloadInfo2.setAdditionalHeaders(rawQuery.getString(rawQuery.getColumnIndex("additional_headers")));
                    downloadInfo2.setM3u8DecryptionKeyRequired(rawQuery.getInt(rawQuery.getColumnIndex("m3u8_key_req")) == 1);
                    downloadInfo2.setInitialUrl(rawQuery.getString(rawQuery.getColumnIndex("initial_url")));
                    downloadInfo2.setSecureUri(rawQuery.getInt(rawQuery.getColumnIndex("secure_uri")) == 1);
                    downloadInfo2.setAdditionalFields(rawQuery.getString(rawQuery.getColumnIndex("additional_fields")));
                    downloadInfo2.setFlags(rawQuery.getInt(rawQuery.getColumnIndex("flags")));
                    if (downloadInfo2.isDecryptStateAny()) {
                        downloadInfo2.setState(171);
                    } else if (downloadInfo2.isMergeStateAny(true, false)) {
                        downloadInfo2.setState(145);
                    } else if (downloadInfo2.isConnectingOrPausingOrCancelingOrQueuedOrDownloading()) {
                        downloadInfo2.setState(0);
                    }
                    ArrayList m7698 = m7698(m7728, d43.m4429(str, downloadInfo2.getUUID()));
                    if (m7698.isEmpty()) {
                        j = 0;
                        if (downloadInfo2.getLinkType() != 1 && downloadInfo2.getSpecialType() <= 0) {
                            downloadInfo2.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                        }
                    } else {
                        TreeMap<Integer, Float> treeMap = new TreeMap<>();
                        Iterator it = m7698.iterator();
                        int i3 = 0;
                        boolean z3 = false;
                        int i4 = 0;
                        j = 0;
                        long j3 = 0;
                        long j4 = 0;
                        while (it.hasNext()) {
                            ThreadInfo threadInfo = (ThreadInfo) it.next();
                            if (!z3 && !d43.m4749(threadInfo.m2646())) {
                                z3 = z2;
                            }
                            j4 += threadInfo.m2658();
                            long m2655 = j3 + threadInfo.m2655();
                            if (threadInfo.m2655() <= 0) {
                                j2 = m2655;
                                if (!z3) {
                                    treeMap.put(Integer.valueOf(threadInfo.m2651()), Float.valueOf(0.0f));
                                }
                            } else if (threadInfo.m2658() >= threadInfo.m2655()) {
                                if (!z3) {
                                    treeMap.put(Integer.valueOf(threadInfo.m2651()), Float.valueOf(1.0f));
                                }
                                i4++;
                                i3 += 100;
                                j2 = m2655;
                            } else {
                                j2 = m2655;
                                float m2658 = ((float) threadInfo.m2658()) / ((float) threadInfo.m2655());
                                i3 = (int) ((100.0f * m2658) + i3);
                                if (!z3) {
                                    treeMap.put(Integer.valueOf(threadInfo.m2651()), Float.valueOf(m2658));
                                }
                            }
                            if (!downloadInfo2.isM3u8EncryptedStream() && !d43.m4749(threadInfo.m2653())) {
                                downloadInfo2.setM3u8EncryptedStream(true);
                            }
                            if (threadInfo.m2648() > 0 && !downloadInfo2.isSplitFileType()) {
                                downloadInfo2.setSplitFileType(true);
                            }
                            j3 = j2;
                            z2 = true;
                        }
                        downloadInfo2.setThreadCount(m7698.size());
                        if (downloadInfo2.getThreadCount() <= 0) {
                            downloadInfo2.setThreadCount(downloadInfo2.getThreadnum());
                        }
                        downloadInfo2.setFinished(j4);
                        downloadInfo2.setM3u8(z3);
                        if (z3) {
                            downloadInfo2.setTotalPartsCount(m7698.size());
                            downloadInfo2.setTotalPartsFinished(i4);
                            downloadInfo2.setM3u8PartsStatus(i3);
                        } else {
                            downloadInfo2.setPercents(treeMap);
                        }
                        if (j3 > 0 && j4 >= j3 && !downloadInfo2.isMergeStateAny(true, true) && !downloadInfo2.isMovingOrDecrypting() && !z3 && !downloadInfo2.isAudioVideo()) {
                            downloadInfo2.setState(105);
                        }
                        if (!z3 || downloadInfo2.getState() == 105 || downloadInfo2.isMovingOrDecrypting() || downloadInfo2.isMergeStateAny(true, true)) {
                            downloadInfo2.setLength(j3);
                        } else if (downloadInfo2.isMpd()) {
                            downloadInfo2.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                        }
                        m7698.clear();
                    }
                    if (rawQuery.getInt(rawQuery.getColumnIndex("is_torrent")) == 1 && d43.m4365()) {
                        try {
                            Torrent torrent = new Torrent();
                            torrent.setNewTorrent(rawQuery.getInt(rawQuery.getColumnIndex("new_torrent")) == 1);
                            torrent.setHash(rawQuery.getString(rawQuery.getColumnIndex("info_hash")));
                            downloadInfo2.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                            downloadInfo2.setFinished(rawQuery.getLong(rawQuery.getColumnIndex("torrent_finished")));
                            downloadInfo2.setThreadnum(1, true);
                            downloadInfo2.setResume(true);
                            downloadInfo2.setAcceptRanges(true);
                            downloadInfo2.setMaxRetries(0);
                            downloadInfo2.setRetry(true);
                            downloadInfo2.setType(8);
                            torrent.setSequential(rawQuery.getInt(rawQuery.getColumnIndex("is_sequential")) == 1);
                            long j5 = j;
                            torrent.setDownSpeed(j5);
                            torrent.setUpSpeed(j5);
                            torrent.setAvailability(0.0d);
                            torrent.setDownloadingMetadata(false);
                            torrent.setSeeders(rawQuery.getInt(rawQuery.getColumnIndex("torrent_seeders")));
                            torrent.setLeechers(rawQuery.getInt(rawQuery.getColumnIndex("torrent_leechers")));
                            if (!d43.m4749(torrent.getResumeFile()) && (m7038 = new lx0(torrent.getResumeFile()).m7038()) != null) {
                                error_code error_codeVar = new error_code();
                                add_torrent_params read_resume_data = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar);
                                if (error_codeVar.value() == 0) {
                                    add_torrent_paramsVar = read_resume_data;
                                    Priority[] m4594 = d43.m4594(rawQuery.getString(rawQuery.getColumnIndex("file_priorities")));
                                    long[] m4592 = d43.m4592(rawQuery.getString(rawQuery.getColumnIndex("file_progress")));
                                    if (!d43.m4749(torrent.getTorrentFile()) && new File(torrent.getTorrentFile()).exists()) {
                                        torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                                        torrent.setComment(torrentInfo.comment());
                                        torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                                        torrent.setTotalPieces(torrentInfo.numPieces());
                                        torrent.setPieceSize(torrentInfo.pieceLength());
                                        TorrentFile[] torrentFileArr = new TorrentFile[torrentInfo.numFiles()];
                                        FileStorage files = torrentInfo.files();
                                        i2 = 0;
                                        while (i2 < torrentInfo.numFiles()) {
                                            torrentFileArr[i2] = new TorrentFile(i2, files.fileName(i2), files.filePath(i2), (m4592 == null || i2 >= m4592.length) ? 0L : m4592[i2], files.fileSize(i2), (m4594 == null || i2 >= m4594.length) ? Priority.NORMAL : m4594[i2]);
                                            i2++;
                                        }
                                        if (add_torrent_paramsVar == null) {
                                            string_vector string_vectorVar = add_torrent_paramsVar.get_trackers();
                                            int size = string_vectorVar.size();
                                            trackerArr = new Tracker[size];
                                            for (int i5 = 0; i5 < size; i5++) {
                                                trackerArr[i5] = new Tracker(string_vectorVar.get(i5), 3, "");
                                            }
                                        } else {
                                            ArrayList<AnnounceEntry> trackers = torrentInfo.trackers();
                                            int size2 = trackers.size();
                                            trackerArr = new Tracker[size2];
                                            for (int i6 = 0; i6 < size2; i6++) {
                                                trackerArr[i6] = new Tracker(trackers.get(i6).url(), 3, "");
                                            }
                                        }
                                        torrent.setFiles(torrentFileArr);
                                        torrent.setTrackers(trackerArr);
                                    }
                                    if (add_torrent_paramsVar != null) {
                                        torrent.setUploaded(add_torrent_paramsVar.getTotal_uploaded());
                                        torrent.setActiveTime(add_torrent_paramsVar.getActive_time());
                                        torrent.setSeedingTime(add_torrent_paramsVar.getSeeding_time());
                                        torrent.setDownloadedPieces(z41.m10292(add_torrent_paramsVar));
                                    }
                                    if (downloadInfo2.getFinished() > 0) {
                                        torrent.setShareRatio(torrent.getUploaded() / downloadInfo2.getFinished());
                                    }
                                    torrent.setNewTrackers(d43.m4591(rawQuery.getString(rawQuery.getColumnIndex("new_trackers"))));
                                    downloadInfo2.setTorrent(torrent);
                                }
                            }
                            add_torrent_paramsVar = null;
                            Priority[] m45942 = d43.m4594(rawQuery.getString(rawQuery.getColumnIndex("file_priorities")));
                            long[] m45922 = d43.m4592(rawQuery.getString(rawQuery.getColumnIndex("file_progress")));
                            if (!d43.m4749(torrent.getTorrentFile())) {
                                torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                                torrent.setComment(torrentInfo.comment());
                                torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                                torrent.setTotalPieces(torrentInfo.numPieces());
                                torrent.setPieceSize(torrentInfo.pieceLength());
                                TorrentFile[] torrentFileArr2 = new TorrentFile[torrentInfo.numFiles()];
                                FileStorage files2 = torrentInfo.files();
                                i2 = 0;
                                while (i2 < torrentInfo.numFiles()) {
                                }
                                if (add_torrent_paramsVar == null) {
                                }
                                torrent.setFiles(torrentFileArr2);
                                torrent.setTrackers(trackerArr);
                            }
                            if (add_torrent_paramsVar != null) {
                            }
                            if (downloadInfo2.getFinished() > 0) {
                            }
                            torrent.setNewTrackers(d43.m4591(rawQuery.getString(rawQuery.getColumnIndex("new_trackers"))));
                            downloadInfo2.setTorrent(torrent);
                        } catch (Exception e) {
                            z = false;
                            d43.m4429(e.getMessage(), e.toString());
                        }
                    }
                    z = false;
                    downloadInfo2.setMoveFile(rawQuery.getInt(rawQuery.getColumnIndex("move_file")) == 1 ? true : z);
                    downloadInfo2.setMoved(rawQuery.getInt(rawQuery.getColumnIndex("moved")) == 1 ? true : z);
                    downloadInfo2.setDirIsFolder(rawQuery.getInt(rawQuery.getColumnIndex("dir_is_folder")) == 1 ? true : z);
                    downloadInfo2.setScriptId(rawQuery.getString(rawQuery.getColumnIndex("script_id")));
                    downloadInfo2.setScriptDownloadId(rawQuery.getString(rawQuery.getColumnIndex("script_download_id")));
                    downloadInfo2.setSystemDownload(rawQuery.getInt(rawQuery.getColumnIndex("system_download")) == 1 ? true : z);
                    downloadInfo2.setSystemDownloadId(rawQuery.getLong(rawQuery.getColumnIndex("system_download_id")));
                    downloadInfo = downloadInfo2;
                } else {
                    downloadInfo = null;
                }
                d43.m4385(rawQuery);
                return downloadInfo;
            } catch (Throwable th) {
                th = th;
                cursor = rawQuery;
                d43.m4385(cursor);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:249:0x07b8, code lost:
    
        if (r5.value() == 0) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x06dc, code lost:
    
        if (r4.getSpecialType() <= 0) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:240:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0865 A[Catch: Exception -> 0x08f5, all -> 0x0989, TRY_ENTER, TryCatch #9 {Exception -> 0x08f5, blocks: (B:238:0x06fc, B:241:0x0711, B:244:0x075e, B:246:0x0798, B:248:0x07a7, B:250:0x07bb, B:252:0x07e1, B:254:0x07f0, B:255:0x082a, B:258:0x0832, B:260:0x0835, B:262:0x083e, B:264:0x0841, B:265:0x0846, B:267:0x0844, B:272:0x0865, B:274:0x0872, B:276:0x08a1, B:277:0x0880, B:279:0x088d, B:282:0x08a9, B:283:0x08c8, B:285:0x08d2, B:286:0x08e0), top: B:237:0x06fc, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0880 A[Catch: Exception -> 0x08f5, all -> 0x0989, TryCatch #9 {Exception -> 0x08f5, blocks: (B:238:0x06fc, B:241:0x0711, B:244:0x075e, B:246:0x0798, B:248:0x07a7, B:250:0x07bb, B:252:0x07e1, B:254:0x07f0, B:255:0x082a, B:258:0x0832, B:260:0x0835, B:262:0x083e, B:264:0x0841, B:265:0x0846, B:267:0x0844, B:272:0x0865, B:274:0x0872, B:276:0x08a1, B:277:0x0880, B:279:0x088d, B:282:0x08a9, B:283:0x08c8, B:285:0x08d2, B:286:0x08e0), top: B:237:0x06fc, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x08a9 A[Catch: Exception -> 0x08f5, all -> 0x0989, TryCatch #9 {Exception -> 0x08f5, blocks: (B:238:0x06fc, B:241:0x0711, B:244:0x075e, B:246:0x0798, B:248:0x07a7, B:250:0x07bb, B:252:0x07e1, B:254:0x07f0, B:255:0x082a, B:258:0x0832, B:260:0x0835, B:262:0x083e, B:264:0x0841, B:265:0x0846, B:267:0x0844, B:272:0x0865, B:274:0x0872, B:276:0x08a1, B:277:0x0880, B:279:0x088d, B:282:0x08a9, B:283:0x08c8, B:285:0x08d2, B:286:0x08e0), top: B:237:0x06fc, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x08d2 A[Catch: Exception -> 0x08f5, all -> 0x0989, TryCatch #9 {Exception -> 0x08f5, blocks: (B:238:0x06fc, B:241:0x0711, B:244:0x075e, B:246:0x0798, B:248:0x07a7, B:250:0x07bb, B:252:0x07e1, B:254:0x07f0, B:255:0x082a, B:258:0x0832, B:260:0x0835, B:262:0x083e, B:264:0x0841, B:265:0x0846, B:267:0x0844, B:272:0x0865, B:274:0x0872, B:276:0x08a1, B:277:0x0880, B:279:0x088d, B:282:0x08a9, B:283:0x08c8, B:285:0x08d2, B:286:0x08e0), top: B:237:0x06fc, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x093e  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0940  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x091c  */
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList m7708(List list) {
        String str;
        HashSet hashSet;
        String str2;
        HashMap hashMap;
        Cursor cursor;
        Cursor rawQuery;
        String str3;
        String str4;
        long j;
        boolean z;
        Torrent torrent;
        add_torrent_params add_torrent_paramsVar;
        TorrentInfo torrentInfo;
        int i2;
        Tracker[] trackerArr;
        byte[] m7038;
        long j2;
        if (list == null || list.size() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("select * from downloads where upper(tag) in(");
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                sb.append("'");
                sb.append(((String) list.get(i4)).toUpperCase(Locale.ROOT).replace("'", "''"));
                if (i4 == list.size() - 1) {
                    sb.append("'");
                } else {
                    sb.append("', ");
                }
            }
            sb.append(") order by addedon desc");
            String sb2 = sb.toString();
            sb.setLength(0);
            SQLiteDatabase m7728 = m7728();
            HashMap hashMap2 = new HashMap();
            HashSet hashSet2 = new HashSet();
            Cursor rawQuery2 = m7728.rawQuery(sb2, null);
            HashMap hashMap3 = new HashMap();
            int i5 = 0;
            while (true) {
                str = "tag";
                if (!rawQuery2.moveToNext()) {
                    break;
                }
                Set set = (Set) hashMap3.get(Integer.valueOf(i5));
                if (set != null) {
                    if (set.size() > 99) {
                        i5++;
                    } else {
                        set.add(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
                    }
                }
                set = new HashSet();
                hashMap3.put(Integer.valueOf(i5), set);
                set.add(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
            }
            d43.m4385(rawQuery2);
            try {
                Iterator it = hashMap3.values().iterator();
                while (true) {
                    str2 = "uri";
                    if (!it.hasNext()) {
                        break;
                    }
                    Set set2 = (Set) it.next();
                    try {
                        rawQuery2 = m7728.rawQuery("select id, tag, uri, split_file_type, finished, length, m3u8key from threads where " + d43.m4487(set2.size(), "tag"), (String[]) set2.toArray(new String[i3]));
                        while (rawQuery2.moveToNext()) {
                            ThreadInfo threadInfo = new ThreadInfo();
                            threadInfo.m2643(rawQuery2.getInt(rawQuery2.getColumnIndex("id")));
                            threadInfo.m2644(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
                            if (!hashSet2.contains(threadInfo.m2654())) {
                                threadInfo.m2662(rawQuery2.getString(rawQuery2.getColumnIndex("uri")));
                                if (!TextUtils.isEmpty(threadInfo.m2646())) {
                                    hashSet2.add(threadInfo.m2654());
                                }
                            }
                            threadInfo.m2661(rawQuery2.getInt(rawQuery2.getColumnIndex("split_file_type")));
                            hashSet = hashSet2;
                            try {
                                threadInfo.f1787 = rawQuery2.getLong(rawQuery2.getColumnIndex("finished"));
                                threadInfo.m2663(rawQuery2.getLong(rawQuery2.getColumnIndex("length")));
                                try {
                                    threadInfo.f1797 = rawQuery2.getString(rawQuery2.getColumnIndex("m3u8key"));
                                } catch (Throwable unused) {
                                }
                                List list2 = (List) hashMap2.get(threadInfo.m2654());
                                if (list2 == null) {
                                    list2 = new ArrayList();
                                    hashMap2.put(threadInfo.m2654(), list2);
                                }
                                list2.add(threadInfo);
                                hashSet2 = hashSet;
                            } catch (Throwable th) {
                                th = th;
                                d43.m4385(rawQuery2);
                                throw th;
                            }
                        }
                        hashSet = hashSet2;
                        try {
                            d43.m4385(rawQuery2);
                            i3 = 0;
                            hashSet2 = hashSet;
                        } catch (Throwable th2) {
                            th = th2;
                            hashMap3.clear();
                            hashSet.clear();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        hashSet = hashSet2;
                    }
                }
                HashSet hashSet3 = hashSet2;
                hashMap3.clear();
                hashSet3.clear();
                try {
                    rawQuery = m7728.rawQuery(sb2, null);
                } catch (Throwable th4) {
                    th = th4;
                    hashMap = hashMap2;
                    cursor = null;
                }
                while (rawQuery.moveToNext()) {
                    try {
                        DownloadInfo downloadInfo = new DownloadInfo();
                        downloadInfo.setId(rawQuery.getInt(rawQuery.getColumnIndex("_id")));
                        downloadInfo.setState(rawQuery.getInt(rawQuery.getColumnIndex("state")));
                        downloadInfo.setOriginalState(downloadInfo.getState());
                        downloadInfo.setKey(rawQuery.getString(rawQuery.getColumnIndex(str)));
                        downloadInfo.setUri(rawQuery.getString(rawQuery.getColumnIndex(str2)));
                        downloadInfo.setDir(rawQuery.getString(rawQuery.getColumnIndex("path")));
                        downloadInfo.setName(rawQuery.getString(rawQuery.getColumnIndex("name")));
                        downloadInfo.setThreadnum(rawQuery.getInt(rawQuery.getColumnIndex("threadnum")), false);
                        downloadInfo.setResume(rawQuery.getInt(rawQuery.getColumnIndex("resume")));
                        downloadInfo.setAcceptRanges(downloadInfo.getResume() == Resume.YES);
                        downloadInfo.setCredentials(rawQuery.getString(rawQuery.getColumnIndex("user")), d43.m4413(rawQuery.getString(rawQuery.getColumnIndex("pass"))));
                        downloadInfo.setType(rawQuery.getInt(rawQuery.getColumnIndex("type")));
                        downloadInfo.setAddedOn(rawQuery.getString(rawQuery.getColumnIndex("addedon")));
                        downloadInfo.setCompletedOn(rawQuery.getString(rawQuery.getColumnIndex("completedon")));
                        downloadInfo.setScheduled(rawQuery.getInt(rawQuery.getColumnIndex("scheduled")) == 1);
                        downloadInfo.setDownLimit(rawQuery.getInt(rawQuery.getColumnIndex("speedlimit")));
                        downloadInfo.setUpLimit(rawQuery.getInt(rawQuery.getColumnIndex("torrent_up_limit")));
                        downloadInfo.setWifiOnly(rawQuery.getInt(rawQuery.getColumnIndex("wifionly")) == 1);
                        downloadInfo.setProxy(rawQuery.getInt(rawQuery.getColumnIndex("proxy")) == 1);
                        downloadInfo.setRetry(rawQuery.getInt(rawQuery.getColumnIndex("retry")) == 1);
                        downloadInfo.setUserAgent(rawQuery.getString(rawQuery.getColumnIndex("useragent")));
                        downloadInfo.setReferer(rawQuery.getString(rawQuery.getColumnIndex("referer")));
                        downloadInfo.setContentType(rawQuery.getString(rawQuery.getColumnIndex("contenttype")));
                        downloadInfo.setMaxRetries(rawQuery.getInt(rawQuery.getColumnIndex("maxretries")));
                        downloadInfo.setHidden(rawQuery.getInt(rawQuery.getColumnIndex("hidden")) == 1);
                        downloadInfo.setM3u8Threadnum(rawQuery.getInt(rawQuery.getColumnIndex("m3u8threadnum")));
                        downloadInfo.setOrderNum(rawQuery.getInt(rawQuery.getColumnIndex("ordernum")));
                        downloadInfo.setUseReferer(rawQuery.getInt(rawQuery.getColumnIndex("use_referer")));
                        downloadInfo.setUseDBResume(rawQuery.getInt(rawQuery.getColumnIndex("use_db_resume")) == 1);
                        downloadInfo.setThreadCountUser(rawQuery.getInt(rawQuery.getColumnIndex("thread_count_user")));
                        downloadInfo.setNameOrig(rawQuery.getString(rawQuery.getColumnIndex("original_name")));
                        downloadInfo.setOldPartsType(rawQuery.getInt(rawQuery.getColumnIndex("old_parts_type")) == 1);
                        downloadInfo.setOldM3u8Type(rawQuery.getInt(rawQuery.getColumnIndex("old_m3u8_type")) == 1);
                        downloadInfo.setHasNoAudio(rawQuery.getInt(rawQuery.getColumnIndex("has_no_audio")) == 1);
                        downloadInfo.setAdvanceDownloadMethod(rawQuery.getInt(rawQuery.getColumnIndex("advance_download_method")) == 1);
                        downloadInfo.setLinkType(rawQuery.getInt(rawQuery.getColumnIndex("link_type")));
                        downloadInfo.setSpecialType(rawQuery.getInt(rawQuery.getColumnIndex("special_type")));
                        downloadInfo.setUseUuidForPartsName(rawQuery.getInt(rawQuery.getColumnIndex("use_uuid4_parts")) == 1);
                        downloadInfo.setConversionNeeded(rawQuery.getInt(rawQuery.getColumnIndex("conversion_needed")) == 1);
                        downloadInfo.setRuntime(rawQuery.getDouble(rawQuery.getColumnIndex("runtime")));
                        downloadInfo.setCookies(rawQuery.getString(rawQuery.getColumnIndex("cookies")));
                        downloadInfo.setRefererOriginal(rawQuery.getString(rawQuery.getColumnIndex("referer_orig")));
                        downloadInfo.setContentEncoding(rawQuery.getString(rawQuery.getColumnIndex("content_encoding")));
                        downloadInfo.setActiveTime(rawQuery.getLong(rawQuery.getColumnIndex("active_time")));
                        downloadInfo.setAudioUri(rawQuery.getString(rawQuery.getColumnIndex("audio_uri")));
                        downloadInfo.setM3u8(rawQuery.getInt(rawQuery.getColumnIndex("is_m3u8")) == 1);
                        downloadInfo.setM3u8EncryptedStream(rawQuery.getInt(rawQuery.getColumnIndex("is_m3u8_encrypted")) == 1);
                        downloadInfo.setSplitFileType(rawQuery.getInt(rawQuery.getColumnIndex("is_split_type")) == 1);
                        downloadInfo.setTotalPartsCount(rawQuery.getInt(rawQuery.getColumnIndex("part_count")));
                        downloadInfo.setTotalPartsFinished(rawQuery.getInt(rawQuery.getColumnIndex("m3u8_percent_completeion")));
                        downloadInfo.setVersion(rawQuery.getInt(rawQuery.getColumnIndex("version")));
                        downloadInfo.setfFmpegConcatRequired(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required")) == 1);
                        downloadInfo.setIdentifier(rawQuery.getString(rawQuery.getColumnIndex("identifier")));
                        downloadInfo.setfFmpegConcatRequiredForAudio(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required_audio")) == 1);
                        downloadInfo.setfFmpegConcatRequiredForVideo(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required_video")) == 1);
                        downloadInfo.setAdditionalHeaders(rawQuery.getString(rawQuery.getColumnIndex("additional_headers")));
                        downloadInfo.setM3u8DecryptionKeyRequired(rawQuery.getInt(rawQuery.getColumnIndex("m3u8_key_req")) == 1);
                        downloadInfo.setInitialUrl(rawQuery.getString(rawQuery.getColumnIndex("initial_url")));
                        downloadInfo.setSecureUri(rawQuery.getInt(rawQuery.getColumnIndex("secure_uri")) == 1);
                        downloadInfo.setAdditionalFields(rawQuery.getString(rawQuery.getColumnIndex("additional_fields")));
                        downloadInfo.setFlags(rawQuery.getInt(rawQuery.getColumnIndex("flags")));
                        if (downloadInfo.isDecryptStateAny()) {
                            try {
                                downloadInfo.setState(171);
                            } catch (Throwable th5) {
                                th = th5;
                                cursor = rawQuery;
                                hashMap = hashMap2;
                            }
                        } else if (downloadInfo.isMergeStateAny(true, false)) {
                            downloadInfo.setState(145);
                        } else if (downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading()) {
                            downloadInfo.setState(0);
                        }
                        List<ThreadInfo> list3 = (List) hashMap2.get(downloadInfo.getUUID());
                        if (list3 == null || list3.isEmpty()) {
                            hashMap = hashMap2;
                            str3 = str;
                            str4 = str2;
                            j = 0;
                            if (downloadInfo.getLinkType() != 1) {
                            }
                            if (rawQuery.getInt(rawQuery.getColumnIndex("is_torrent")) == 1 && d43.m4365()) {
                                try {
                                    torrent = new Torrent();
                                    torrent.setNewTorrent(rawQuery.getInt(rawQuery.getColumnIndex("new_torrent")) != 1);
                                    torrent.setHash(rawQuery.getString(rawQuery.getColumnIndex("info_hash")));
                                    downloadInfo.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                                    downloadInfo.setFinished(rawQuery.getLong(rawQuery.getColumnIndex("torrent_finished")));
                                    downloadInfo.setThreadnum(1, true);
                                    downloadInfo.setResume(true);
                                    downloadInfo.setAcceptRanges(true);
                                    downloadInfo.setMaxRetries(0);
                                    downloadInfo.setRetry(true);
                                    downloadInfo.setType(8);
                                    torrent.setSequential(rawQuery.getInt(rawQuery.getColumnIndex("is_sequential")) != 1);
                                    long j3 = j;
                                    torrent.setDownSpeed(j3);
                                    torrent.setUpSpeed(j3);
                                    torrent.setAvailability(0.0d);
                                    torrent.setDownloadingMetadata(false);
                                    torrent.setSeeders(rawQuery.getInt(rawQuery.getColumnIndex("torrent_seeders")));
                                    torrent.setLeechers(rawQuery.getInt(rawQuery.getColumnIndex("torrent_leechers")));
                                    if (!d43.m4749(torrent.getResumeFile()) && (m7038 = new lx0(torrent.getResumeFile()).m7038()) != null) {
                                        error_code error_codeVar = new error_code();
                                        add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar);
                                    }
                                    add_torrent_paramsVar = null;
                                    Priority[] m4594 = d43.m4594(rawQuery.getString(rawQuery.getColumnIndex("file_priorities")));
                                    long[] m4592 = d43.m4592(rawQuery.getString(rawQuery.getColumnIndex("file_progress")));
                                    if (!d43.m4749(torrent.getTorrentFile()) && new File(torrent.getTorrentFile()).exists()) {
                                        torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                                        torrent.setComment(torrentInfo.comment());
                                        torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                                        torrent.setTotalPieces(torrentInfo.numPieces());
                                        torrent.setPieceSize(torrentInfo.pieceLength());
                                        TorrentFile[] torrentFileArr = new TorrentFile[torrentInfo.numFiles()];
                                        FileStorage files = torrentInfo.files();
                                        i2 = 0;
                                        while (i2 < torrentInfo.numFiles()) {
                                            int i6 = i2;
                                            torrentFileArr[i6] = new TorrentFile(i6, files.fileName(i2), files.filePath(i2), (m4592 == null || i2 >= m4592.length) ? 0L : m4592[i2], files.fileSize(i2), (m4594 == null || i2 >= m4594.length) ? Priority.NORMAL : m4594[i2]);
                                            i2 = i6 + 1;
                                        }
                                        if (add_torrent_paramsVar == null) {
                                            string_vector string_vectorVar = add_torrent_paramsVar.get_trackers();
                                            int size = string_vectorVar.size();
                                            trackerArr = new Tracker[size];
                                            for (int i7 = 0; i7 < size; i7++) {
                                                trackerArr[i7] = new Tracker(string_vectorVar.get(i7), 3, "");
                                            }
                                        } else {
                                            ArrayList<AnnounceEntry> trackers = torrentInfo.trackers();
                                            int size2 = trackers.size();
                                            trackerArr = new Tracker[size2];
                                            for (int i8 = 0; i8 < size2; i8++) {
                                                trackerArr[i8] = new Tracker(trackers.get(i8).url(), 3, "");
                                            }
                                        }
                                        torrent.setFiles(torrentFileArr);
                                        torrent.setTrackers(trackerArr);
                                    }
                                    if (add_torrent_paramsVar != null) {
                                        torrent.setUploaded(add_torrent_paramsVar.getTotal_uploaded());
                                        torrent.setActiveTime(add_torrent_paramsVar.getActive_time());
                                        torrent.setSeedingTime(add_torrent_paramsVar.getSeeding_time());
                                        torrent.setDownloadedPieces(z41.m10292(add_torrent_paramsVar));
                                    }
                                    if (downloadInfo.getFinished() > 0) {
                                        torrent.setShareRatio(torrent.getUploaded() / downloadInfo.getFinished());
                                    }
                                    torrent.setNewTrackers(d43.m4591(rawQuery.getString(rawQuery.getColumnIndex("new_trackers"))));
                                    downloadInfo.setTorrent(torrent);
                                } catch (Exception e) {
                                    z = false;
                                    d43.m4429(e.getMessage(), e.toString());
                                }
                            }
                            z = false;
                            downloadInfo.setMoveFile(rawQuery.getInt(rawQuery.getColumnIndex("move_file")) != 1 ? true : z);
                            downloadInfo.setMoved(rawQuery.getInt(rawQuery.getColumnIndex("moved")) != 1 ? true : z);
                            downloadInfo.setDirIsFolder(rawQuery.getInt(rawQuery.getColumnIndex("dir_is_folder")) != 1 ? true : z);
                            downloadInfo.setScriptId(rawQuery.getString(rawQuery.getColumnIndex("script_id")));
                            downloadInfo.setScriptDownloadId(rawQuery.getString(rawQuery.getColumnIndex("script_download_id")));
                            downloadInfo.setSystemDownload(rawQuery.getInt(rawQuery.getColumnIndex("system_download")) != 1 ? true : z);
                            downloadInfo.setSystemDownloadId(rawQuery.getLong(rawQuery.getColumnIndex("system_download_id")));
                            arrayList.add(downloadInfo);
                            str = str3;
                            str2 = str4;
                            hashMap2 = hashMap;
                        } else {
                            TreeMap<Integer, Float> treeMap = new TreeMap<>();
                            str3 = str;
                            str4 = str2;
                            int i9 = 0;
                            long j4 = 0;
                            boolean z2 = false;
                            int i10 = 0;
                            long j5 = 0;
                            j = 0;
                            for (ThreadInfo threadInfo2 : list3) {
                                if (!z2 && !d43.m4749(threadInfo2.m2646())) {
                                    z2 = true;
                                }
                                long m2658 = j4 + threadInfo2.m2658();
                                j5 += threadInfo2.m2655();
                                if (threadInfo2.m2655() <= 0) {
                                    hashMap = hashMap2;
                                    j2 = m2658;
                                    if (!z2) {
                                        treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(0.0f));
                                    }
                                } else if (threadInfo2.m2658() >= threadInfo2.m2655()) {
                                    if (z2) {
                                        hashMap = hashMap2;
                                    } else {
                                        hashMap = hashMap2;
                                        try {
                                            treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(1.0f));
                                        } catch (Throwable th6) {
                                            th = th6;
                                        }
                                    }
                                    i10++;
                                    i9 += 100;
                                    j2 = m2658;
                                } else {
                                    hashMap = hashMap2;
                                    j2 = m2658;
                                    float m26582 = ((float) threadInfo2.m2658()) / ((float) threadInfo2.m2655());
                                    i9 = (int) ((100.0f * m26582) + i9);
                                    if (!z2) {
                                        treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(m26582));
                                    }
                                }
                                if (!downloadInfo.isM3u8EncryptedStream() && !d43.m4749(threadInfo2.m2653())) {
                                    downloadInfo.setM3u8EncryptedStream(true);
                                }
                                if (threadInfo2.m2648() > 0 && !downloadInfo.isSplitFileType()) {
                                    downloadInfo.setSplitFileType(true);
                                }
                                hashMap2 = hashMap;
                                j4 = j2;
                            }
                            hashMap = hashMap2;
                            downloadInfo.setThreadCount(list3.size());
                            if (downloadInfo.getThreadCount() <= 0) {
                                downloadInfo.setThreadCount(downloadInfo.getThreadnum());
                            }
                            downloadInfo.setFinished(j4);
                            downloadInfo.setM3u8(z2);
                            if (z2) {
                                downloadInfo.setTotalPartsCount(list3.size());
                                downloadInfo.setTotalPartsFinished(i10);
                                downloadInfo.setM3u8PartsStatus(i9);
                            } else {
                                downloadInfo.setPercents(treeMap);
                            }
                            if (j5 > 0 && j4 >= j5 && !downloadInfo.isMergeStateAny(true, true) && !downloadInfo.isMovingOrDecrypting() && !z2 && !downloadInfo.isAudioVideo() && !downloadInfo.isDecryptStateAny()) {
                                downloadInfo.setState(105);
                            }
                            if (!z2 || downloadInfo.getState() == 105 || downloadInfo.isMovingOrDecrypting() || downloadInfo.isMergeStateAny(true, true)) {
                                downloadInfo.setLength(j5);
                            } else if (downloadInfo.isMpd()) {
                                downloadInfo.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                            }
                            if (rawQuery.getInt(rawQuery.getColumnIndex("is_torrent")) == 1) {
                                torrent = new Torrent();
                                torrent.setNewTorrent(rawQuery.getInt(rawQuery.getColumnIndex("new_torrent")) != 1);
                                torrent.setHash(rawQuery.getString(rawQuery.getColumnIndex("info_hash")));
                                downloadInfo.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                                downloadInfo.setFinished(rawQuery.getLong(rawQuery.getColumnIndex("torrent_finished")));
                                downloadInfo.setThreadnum(1, true);
                                downloadInfo.setResume(true);
                                downloadInfo.setAcceptRanges(true);
                                downloadInfo.setMaxRetries(0);
                                downloadInfo.setRetry(true);
                                downloadInfo.setType(8);
                                torrent.setSequential(rawQuery.getInt(rawQuery.getColumnIndex("is_sequential")) != 1);
                                long j32 = j;
                                torrent.setDownSpeed(j32);
                                torrent.setUpSpeed(j32);
                                torrent.setAvailability(0.0d);
                                torrent.setDownloadingMetadata(false);
                                torrent.setSeeders(rawQuery.getInt(rawQuery.getColumnIndex("torrent_seeders")));
                                torrent.setLeechers(rawQuery.getInt(rawQuery.getColumnIndex("torrent_leechers")));
                                if (!d43.m4749(torrent.getResumeFile())) {
                                    error_code error_codeVar2 = new error_code();
                                    add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar2);
                                }
                                add_torrent_paramsVar = null;
                                Priority[] m45942 = d43.m4594(rawQuery.getString(rawQuery.getColumnIndex("file_priorities")));
                                long[] m45922 = d43.m4592(rawQuery.getString(rawQuery.getColumnIndex("file_progress")));
                                if (!d43.m4749(torrent.getTorrentFile())) {
                                    torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                                    torrent.setComment(torrentInfo.comment());
                                    torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                                    torrent.setTotalPieces(torrentInfo.numPieces());
                                    torrent.setPieceSize(torrentInfo.pieceLength());
                                    TorrentFile[] torrentFileArr2 = new TorrentFile[torrentInfo.numFiles()];
                                    FileStorage files2 = torrentInfo.files();
                                    i2 = 0;
                                    while (i2 < torrentInfo.numFiles()) {
                                    }
                                    if (add_torrent_paramsVar == null) {
                                    }
                                    torrent.setFiles(torrentFileArr2);
                                    torrent.setTrackers(trackerArr);
                                }
                                if (add_torrent_paramsVar != null) {
                                }
                                if (downloadInfo.getFinished() > 0) {
                                }
                                torrent.setNewTrackers(d43.m4591(rawQuery.getString(rawQuery.getColumnIndex("new_trackers"))));
                                downloadInfo.setTorrent(torrent);
                            }
                            z = false;
                            downloadInfo.setMoveFile(rawQuery.getInt(rawQuery.getColumnIndex("move_file")) != 1 ? true : z);
                            downloadInfo.setMoved(rawQuery.getInt(rawQuery.getColumnIndex("moved")) != 1 ? true : z);
                            downloadInfo.setDirIsFolder(rawQuery.getInt(rawQuery.getColumnIndex("dir_is_folder")) != 1 ? true : z);
                            downloadInfo.setScriptId(rawQuery.getString(rawQuery.getColumnIndex("script_id")));
                            downloadInfo.setScriptDownloadId(rawQuery.getString(rawQuery.getColumnIndex("script_download_id")));
                            downloadInfo.setSystemDownload(rawQuery.getInt(rawQuery.getColumnIndex("system_download")) != 1 ? true : z);
                            downloadInfo.setSystemDownloadId(rawQuery.getLong(rawQuery.getColumnIndex("system_download_id")));
                            arrayList.add(downloadInfo);
                            str = str3;
                            str2 = str4;
                            hashMap2 = hashMap;
                        }
                        th = th6;
                    } catch (Throwable th7) {
                        th = th7;
                        hashMap = hashMap2;
                    }
                    cursor = rawQuery;
                    d43.m4385(cursor);
                    hashMap.clear();
                    throw th;
                }
                HashMap hashMap4 = hashMap2;
                d43.m4385(rawQuery);
                hashMap4.clear();
                return arrayList;
            } catch (Throwable th8) {
                th = th8;
                hashSet = hashSet2;
            }
        } catch (Exception unused2) {
            return arrayList;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x04ad, code lost:
    
        if (r6.value() != 0) goto L121;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x061b  */
    /* JADX WARN: Type inference failed for: r23v0, types: [i.om2] */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DownloadInfo m7709(String str) {
        Cursor cursor;
        Cursor cursor2;
        boolean z;
        Torrent torrent;
        add_torrent_params add_torrent_paramsVar;
        Priority[] m4594;
        long[] m4592;
        boolean z2;
        Tracker[] trackerArr;
        byte[] m7038;
        try {
        } catch (Exception unused) {
            cursor2 = null;
        } catch (Throwable th) {
            th = th;
            cursor = null;
        }
        if (!d43.m4749(str) && d43.m4365()) {
            cursor2 = m7728().rawQuery("select * from downloads where upper(info_hash) = ? and is_torrent = 1", new String[]{str.toUpperCase(Locale.ROOT)});
            try {
                try {
                    if (cursor2.moveToNext()) {
                        DownloadInfo downloadInfo = new DownloadInfo();
                        downloadInfo.setId(cursor2.getInt(cursor2.getColumnIndex("_id")));
                        downloadInfo.setState(cursor2.getInt(cursor2.getColumnIndex("state")));
                        downloadInfo.setOriginalState(downloadInfo.getState());
                        downloadInfo.setKey(cursor2.getString(cursor2.getColumnIndex("tag")));
                        downloadInfo.setUri(cursor2.getString(cursor2.getColumnIndex("uri")));
                        downloadInfo.setDir(cursor2.getString(cursor2.getColumnIndex("path")));
                        downloadInfo.setName(cursor2.getString(cursor2.getColumnIndex("name")));
                        boolean z3 = false;
                        downloadInfo.setThreadnum(cursor2.getInt(cursor2.getColumnIndex("threadnum")), false);
                        downloadInfo.setResume(cursor2.getInt(cursor2.getColumnIndex("resume")));
                        downloadInfo.setAcceptRanges(downloadInfo.getResume() == Resume.YES);
                        downloadInfo.setCredentials(cursor2.getString(cursor2.getColumnIndex("user")), d43.m4413(cursor2.getString(cursor2.getColumnIndex("pass"))));
                        downloadInfo.setType(cursor2.getInt(cursor2.getColumnIndex("type")));
                        downloadInfo.setAddedOn(cursor2.getString(cursor2.getColumnIndex("addedon")));
                        downloadInfo.setCompletedOn(cursor2.getString(cursor2.getColumnIndex("completedon")));
                        downloadInfo.setScheduled(cursor2.getInt(cursor2.getColumnIndex("scheduled")) == 1);
                        downloadInfo.setDownLimit(cursor2.getInt(cursor2.getColumnIndex("speedlimit")));
                        downloadInfo.setUpLimit(cursor2.getInt(cursor2.getColumnIndex("torrent_up_limit")));
                        downloadInfo.setWifiOnly(cursor2.getInt(cursor2.getColumnIndex("wifionly")) == 1);
                        downloadInfo.setProxy(cursor2.getInt(cursor2.getColumnIndex("proxy")) == 1);
                        downloadInfo.setRetry(cursor2.getInt(cursor2.getColumnIndex("retry")) == 1);
                        downloadInfo.setUserAgent(cursor2.getString(cursor2.getColumnIndex("useragent")));
                        downloadInfo.setReferer(cursor2.getString(cursor2.getColumnIndex("referer")));
                        downloadInfo.setContentType(cursor2.getString(cursor2.getColumnIndex("contenttype")));
                        downloadInfo.setMaxRetries(cursor2.getInt(cursor2.getColumnIndex("maxretries")));
                        downloadInfo.setHidden(cursor2.getInt(cursor2.getColumnIndex("hidden")) == 1);
                        downloadInfo.setM3u8Threadnum(cursor2.getInt(cursor2.getColumnIndex("m3u8threadnum")));
                        downloadInfo.setOrderNum(cursor2.getInt(cursor2.getColumnIndex("ordernum")));
                        downloadInfo.setUseReferer(cursor2.getInt(cursor2.getColumnIndex("use_referer")));
                        downloadInfo.setUseDBResume(cursor2.getInt(cursor2.getColumnIndex("use_db_resume")) == 1);
                        downloadInfo.setThreadCountUser(cursor2.getInt(cursor2.getColumnIndex("thread_count_user")));
                        downloadInfo.setNameOrig(cursor2.getString(cursor2.getColumnIndex("original_name")));
                        downloadInfo.setOldPartsType(cursor2.getInt(cursor2.getColumnIndex("old_parts_type")) == 1);
                        downloadInfo.setOldM3u8Type(cursor2.getInt(cursor2.getColumnIndex("old_m3u8_type")) == 1);
                        downloadInfo.setHasNoAudio(cursor2.getInt(cursor2.getColumnIndex("has_no_audio")) == 1);
                        downloadInfo.setAdvanceDownloadMethod(cursor2.getInt(cursor2.getColumnIndex("advance_download_method")) == 1);
                        downloadInfo.setLinkType(cursor2.getInt(cursor2.getColumnIndex("link_type")));
                        downloadInfo.setSpecialType(cursor2.getInt(cursor2.getColumnIndex("special_type")));
                        downloadInfo.setUseUuidForPartsName(cursor2.getInt(cursor2.getColumnIndex("use_uuid4_parts")) == 1);
                        downloadInfo.setConversionNeeded(cursor2.getInt(cursor2.getColumnIndex("conversion_needed")) == 1);
                        downloadInfo.setRuntime(cursor2.getDouble(cursor2.getColumnIndex("runtime")));
                        downloadInfo.setCookies(cursor2.getString(cursor2.getColumnIndex("cookies")));
                        downloadInfo.setRefererOriginal(cursor2.getString(cursor2.getColumnIndex("referer_orig")));
                        downloadInfo.setContentEncoding(cursor2.getString(cursor2.getColumnIndex("content_encoding")));
                        downloadInfo.setActiveTime(cursor2.getLong(cursor2.getColumnIndex("active_time")));
                        downloadInfo.setAudioUri(cursor2.getString(cursor2.getColumnIndex("audio_uri")));
                        downloadInfo.setM3u8(cursor2.getInt(cursor2.getColumnIndex("is_m3u8")) == 1);
                        downloadInfo.setM3u8EncryptedStream(cursor2.getInt(cursor2.getColumnIndex("is_m3u8_encrypted")) == 1);
                        downloadInfo.setSplitFileType(cursor2.getInt(cursor2.getColumnIndex("is_split_type")) == 1);
                        downloadInfo.setTotalPartsCount(cursor2.getInt(cursor2.getColumnIndex("part_count")));
                        downloadInfo.setTotalPartsFinished(cursor2.getInt(cursor2.getColumnIndex("m3u8_percent_completeion")));
                        downloadInfo.setVersion(cursor2.getInt(cursor2.getColumnIndex("version")));
                        downloadInfo.setfFmpegConcatRequired(cursor2.getInt(cursor2.getColumnIndex("ffmpeg_concat_required")) == 1);
                        downloadInfo.setIdentifier(cursor2.getString(cursor2.getColumnIndex("identifier")));
                        downloadInfo.setfFmpegConcatRequiredForAudio(cursor2.getInt(cursor2.getColumnIndex("ffmpeg_concat_required_audio")) == 1);
                        downloadInfo.setfFmpegConcatRequiredForVideo(cursor2.getInt(cursor2.getColumnIndex("ffmpeg_concat_required_video")) == 1);
                        downloadInfo.setAdditionalHeaders(cursor2.getString(cursor2.getColumnIndex("additional_headers")));
                        downloadInfo.setM3u8DecryptionKeyRequired(cursor2.getInt(cursor2.getColumnIndex("m3u8_key_req")) == 1);
                        downloadInfo.setInitialUrl(cursor2.getString(cursor2.getColumnIndex("initial_url")));
                        downloadInfo.setSecureUri(cursor2.getInt(cursor2.getColumnIndex("secure_uri")) == 1);
                        downloadInfo.setAdditionalFields(cursor2.getString(cursor2.getColumnIndex("additional_fields")));
                        downloadInfo.setFlags(cursor2.getInt(cursor2.getColumnIndex("flags")));
                        if (downloadInfo.isDecryptStateAny()) {
                            downloadInfo.setState(171);
                        } else if (downloadInfo.isMergeStateAny(true, false)) {
                            downloadInfo.setState(145);
                        } else if (downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading()) {
                            downloadInfo.setState(0);
                        }
                        downloadInfo.setLength(cursor2.getLong(cursor2.getColumnIndex("length")));
                        if (cursor2.getInt(cursor2.getColumnIndex("is_torrent")) == 1 && d43.m4365()) {
                            try {
                                torrent = new Torrent();
                                torrent.setNewTorrent(cursor2.getInt(cursor2.getColumnIndex("new_torrent")) == 1);
                                torrent.setHash(cursor2.getString(cursor2.getColumnIndex("info_hash")));
                                downloadInfo.setLength(cursor2.getLong(cursor2.getColumnIndex("length")));
                                downloadInfo.setFinished(cursor2.getLong(cursor2.getColumnIndex("torrent_finished")));
                                downloadInfo.setThreadnum(1, true);
                                downloadInfo.setResume(true);
                                downloadInfo.setAcceptRanges(true);
                                downloadInfo.setMaxRetries(0);
                                downloadInfo.setRetry(true);
                                downloadInfo.setType(8);
                                torrent.setSequential(cursor2.getInt(cursor2.getColumnIndex("is_sequential")) == 1);
                                torrent.setDownSpeed(0L);
                                torrent.setUpSpeed(0L);
                                torrent.setAvailability(0.0d);
                                torrent.setDownloadingMetadata(false);
                                torrent.setSeeders(cursor2.getInt(cursor2.getColumnIndex("torrent_seeders")));
                                torrent.setLeechers(cursor2.getInt(cursor2.getColumnIndex("torrent_leechers")));
                                if (!d43.m4749(torrent.getResumeFile()) && (m7038 = new lx0(torrent.getResumeFile()).m7038()) != null) {
                                    error_code error_codeVar = new error_code();
                                    add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar);
                                }
                                add_torrent_paramsVar = null;
                                m4594 = d43.m4594(cursor2.getString(cursor2.getColumnIndex("file_priorities")));
                                m4592 = d43.m4592(cursor2.getString(cursor2.getColumnIndex("file_progress")));
                            } catch (Exception e) {
                                e = e;
                                this = z3;
                            }
                            try {
                                if (d43.m4749(torrent.getTorrentFile()) || !new File(torrent.getTorrentFile()).exists()) {
                                    this = 0;
                                } else {
                                    TorrentInfo torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                                    torrent.setComment(torrentInfo.comment());
                                    torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                                    torrent.setTotalPieces(torrentInfo.numPieces());
                                    torrent.setPieceSize(torrentInfo.pieceLength());
                                    TorrentFile[] torrentFileArr = new TorrentFile[torrentInfo.numFiles()];
                                    FileStorage files = torrentInfo.files();
                                    int i2 = 0;
                                    while (i2 < torrentInfo.numFiles()) {
                                        torrentFileArr[i2] = new TorrentFile(i2, files.fileName(i2), files.filePath(i2), (m4592 == null || i2 >= m4592.length) ? 0L : m4592[i2], files.fileSize(i2), (m4594 == null || i2 >= m4594.length) ? Priority.NORMAL : m4594[i2]);
                                        i2++;
                                    }
                                    if (add_torrent_paramsVar != null) {
                                        string_vector string_vectorVar = add_torrent_paramsVar.get_trackers();
                                        int size = string_vectorVar.size();
                                        trackerArr = new Tracker[size];
                                        int i3 = 0;
                                        while (i3 < size) {
                                            boolean z4 = z3;
                                            trackerArr[i3] = new Tracker(string_vectorVar.get(i3), 3, "");
                                            i3++;
                                            z3 = z4;
                                        }
                                        z2 = z3;
                                    } else {
                                        z2 = false;
                                        ArrayList<AnnounceEntry> trackers = torrentInfo.trackers();
                                        int size2 = trackers.size();
                                        trackerArr = new Tracker[size2];
                                        for (int i4 = 0; i4 < size2; i4++) {
                                            trackerArr[i4] = new Tracker(trackers.get(i4).url(), 3, "");
                                        }
                                    }
                                    torrent.setFiles(torrentFileArr);
                                    torrent.setTrackers(trackerArr);
                                    this = z2;
                                }
                                if (add_torrent_paramsVar != null) {
                                    torrent.setUploaded(add_torrent_paramsVar.getTotal_uploaded());
                                    torrent.setActiveTime(add_torrent_paramsVar.getActive_time());
                                    torrent.setSeedingTime(add_torrent_paramsVar.getSeeding_time());
                                    torrent.setDownloadedPieces(z41.m10292(add_torrent_paramsVar));
                                }
                                if (downloadInfo.getFinished() > 0) {
                                    torrent.setShareRatio(torrent.getUploaded() / downloadInfo.getFinished());
                                }
                                torrent.setNewTrackers(d43.m4591(cursor2.getString(cursor2.getColumnIndex("new_trackers"))));
                                downloadInfo.setTorrent(torrent);
                                z = this;
                            } catch (Exception e2) {
                                e = e2;
                                String message = e.getMessage();
                                String obj = e.toString();
                                CharSequence[] charSequenceArr = new CharSequence[2];
                                charSequenceArr[this == true ? 1 : 0] = message;
                                charSequenceArr[1] = obj;
                                d43.m4429(charSequenceArr);
                                z = this;
                                downloadInfo.setMoveFile(cursor2.getInt(cursor2.getColumnIndex("move_file")) != 1 ? true : z);
                                downloadInfo.setMoved(cursor2.getInt(cursor2.getColumnIndex("moved")) != 1 ? true : z);
                                downloadInfo.setDirIsFolder(cursor2.getInt(cursor2.getColumnIndex("dir_is_folder")) != 1 ? true : z);
                                downloadInfo.setScriptId(cursor2.getString(cursor2.getColumnIndex("script_id")));
                                downloadInfo.setScriptDownloadId(cursor2.getString(cursor2.getColumnIndex("script_download_id")));
                                downloadInfo.setSystemDownload(cursor2.getInt(cursor2.getColumnIndex("system_download")) != 1 ? true : z);
                                downloadInfo.setSystemDownloadId(cursor2.getLong(cursor2.getColumnIndex("system_download_id")));
                                d43.m4385(cursor2);
                                return downloadInfo;
                            }
                        } else {
                            z = false;
                        }
                        downloadInfo.setMoveFile(cursor2.getInt(cursor2.getColumnIndex("move_file")) != 1 ? true : z);
                        downloadInfo.setMoved(cursor2.getInt(cursor2.getColumnIndex("moved")) != 1 ? true : z);
                        downloadInfo.setDirIsFolder(cursor2.getInt(cursor2.getColumnIndex("dir_is_folder")) != 1 ? true : z);
                        downloadInfo.setScriptId(cursor2.getString(cursor2.getColumnIndex("script_id")));
                        downloadInfo.setScriptDownloadId(cursor2.getString(cursor2.getColumnIndex("script_download_id")));
                        downloadInfo.setSystemDownload(cursor2.getInt(cursor2.getColumnIndex("system_download")) != 1 ? true : z);
                        downloadInfo.setSystemDownloadId(cursor2.getLong(cursor2.getColumnIndex("system_download_id")));
                        d43.m4385(cursor2);
                        return downloadInfo;
                    }
                } catch (Exception unused2) {
                }
                d43.m4385(cursor2);
            } catch (Throwable th2) {
                th = th2;
                cursor = cursor2;
                d43.m4385(cursor);
                throw th;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean m7710(String str) {
        SQLiteDatabase readableDatabase = ((cz) this.f10826).getReadableDatabase();
        Cursor cursor = null;
        if (str != null) {
            try {
                str = str.toUpperCase(Locale.ROOT);
            } finally {
                d43.m4385(cursor);
            }
        }
        cursor = readableDatabase.rawQuery("select 1 from downloads where upper(tag) = ? limit 1", new String[]{str});
        return cursor.getCount() > 0;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean m7711(int i2, String str) {
        SQLiteDatabase readableDatabase = ((cz) this.f10826).getReadableDatabase();
        Cursor cursor = null;
        try {
            cursor = readableDatabase.rawQuery("select * from threads where upper(tag) = ? and id = ? limit 1", new String[]{str.toUpperCase(Locale.ROOT), i2 + ""});
            return cursor.getCount() > 0;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean m7712(List list) {
        if (list == null) {
            return true;
        }
        try {
            if (list.size() == 0) {
                return true;
            }
            SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append("'");
                sb.append(((String) list.get(i2)).toUpperCase(Locale.ROOT).replace("'", "''"));
                if (i2 == list.size() - 1) {
                    sb.append("'");
                } else {
                    sb.append("', ");
                }
            }
            writableDatabase.beginTransaction();
            try {
                writableDatabase.execSQL("delete from threads where upper(tag) in(" + sb.toString() + ")");
                writableDatabase.execSQL("delete from downloads where upper(tag) in(" + sb.toString() + ")");
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                sb.setLength(0);
                return true;
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public ArrayList m7713(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
            SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
            writableDatabase.beginTransaction();
            int i2 = 0;
            while (i2 < arrayList.size()) {
                try {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i3 = i2 + MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION;
                    Iterator it = arrayList.subList(i2, Math.min(size, i3)).iterator();
                    while (it.hasNext()) {
                        m7692((String) it.next(), sb);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Cursor rawQuery = writableDatabase.rawQuery("select upper(tag) from downloads where upper(tag) in(" + ((Object) sb) + ") and state = ?", new String[]{String.valueOf(R.styleable.AppCompatTheme_toolbarStyle)});
                    while (rawQuery.moveToNext()) {
                        try {
                            arrayList3.add(rawQuery.getString(0));
                        } finally {
                            if (rawQuery != null) {
                                try {
                                    try {
                                    } finally {
                                        writableDatabase.endTransaction();
                                    }
                                } catch (Throwable th) {
                                }
                            }
                        }
                    }
                    rawQuery.close();
                    if (!arrayList3.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            m7692((String) it2.next(), sb2);
                        }
                        writableDatabase.execSQL("delete from threads where upper(tag) in(" + ((Object) sb2) + ")");
                        writableDatabase.execSQL("delete from downloads where upper(tag) in(" + ((Object) sb2) + ") and state = ?", new Object[]{Integer.valueOf(R.styleable.AppCompatTheme_toolbarStyle)});
                        arrayList2.addAll(arrayList3);
                    }
                    i2 = i3;
                } catch (Throwable unused) {
                    arrayList2.clear();
                }
            }
            writableDatabase.setTransactionSuccessful();
        }
        return arrayList2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m7714(AdblockerListSource adblockerListSource, SQLiteDatabase sQLiteDatabase) {
        boolean z;
        if (adblockerListSource == null || TextUtils.isEmpty(adblockerListSource.getUuid())) {
            return;
        }
        int sourceType = adblockerListSource.getSourceType();
        HashMap hashMap = v4.f14974;
        if (sourceType != 1) {
            if (sQLiteDatabase == null) {
                sQLiteDatabase = ((cz) this.f10826).getWritableDatabase();
            }
            if (TextUtils.isEmpty(adblockerListSource.getUuid())) {
                z = false;
            } else {
                Cursor rawQuery = sQLiteDatabase.rawQuery("select uuid from adblocker_filter_source_details where uuid = ? limit 1", new String[]{adblockerListSource.getUuid()});
                try {
                } finally {
                    d43.m4385(rawQuery);
                }
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("enabled", Integer.valueOf(adblockerListSource.isEnabled() ? 1 : 0));
            contentValues.put("trusted", Integer.valueOf(adblockerListSource.isTrusted() ? 1 : 0));
            contentValues.put("name", adblockerListSource.getName());
            contentValues.put("source_type", Integer.valueOf(adblockerListSource.getSourceType()));
            contentValues.put("source_url", adblockerListSource.getSourceUrl());
            contentValues.put("source_size", Long.valueOf(adblockerListSource.getSourceSize()));
            contentValues.put("source_last_modified", Long.valueOf(adblockerListSource.getSourceLastModified()));
            contentValues.put("local_path", adblockerListSource.getLocalPath(false));
            contentValues.put("local_size", Long.valueOf(adblockerListSource.getLocalSize()));
            contentValues.put("local_last_updated", Long.valueOf(adblockerListSource.getLocalLastUpdated()));
            contentValues.put("total_filter_count", Integer.valueOf(adblockerListSource.getTotalFilterCount()));
            contentValues.put("last_status_text", d43.m4429(adblockerListSource.getLastStatusText()));
            contentValues.put("order_id", Integer.valueOf(adblockerListSource.getOrderId()));
            if (z) {
                sQLiteDatabase.update("adblocker_filter_source_details", contentValues, "uuid = ?", new String[]{adblockerListSource.getUuid()});
            } else {
                contentValues.put("uuid", adblockerListSource.getUuid());
                sQLiteDatabase.insert("adblocker_filter_source_details", null, contentValues);
            }
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public void m7715(long j, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        cz czVar = (cz) this.f10826;
        if (d43.m4749(str)) {
            return;
        }
        SQLiteDatabase writableDatabase = czVar.getWritableDatabase();
        if (j > 0) {
            if (z2) {
                str2 = d43.m4437(str2);
            }
            if (z2) {
                str3 = d43.m4437(str3);
            }
            writableDatabase.execSQL("update credentials set domain = ?, username = ?, password = ?, use_for_subdomain = ? where _id = ?", new Object[]{str, str2, str3, Integer.valueOf(z ? 1 : 0), Long.valueOf(j)});
        } else {
            if (!d43.m4749(str)) {
                Cursor cursor = null;
                try {
                    cursor = czVar.getReadableDatabase().rawQuery("select username from credentials where lower(domain) = ? limit 1", new String[]{str});
                    r6 = cursor.getCount() > 0;
                    d43.m4385(cursor);
                } catch (Throwable th) {
                    d43.m4385(cursor);
                    throw th;
                }
            }
            if (r6) {
                if (d43.m4749(str2) && d43.m4749(str3)) {
                    return;
                }
                if (z2) {
                    str2 = d43.m4437(str2);
                }
                if (z2) {
                    str3 = d43.m4437(str3);
                }
                writableDatabase.execSQL("update credentials set username = ?, password = ?, use_for_subdomain = ? where lower(domain) = ?", new Object[]{str2, str3, Integer.valueOf(z ? 1 : 0), str});
            } else {
                if (d43.m4749(str2) && d43.m4749(str3)) {
                    return;
                }
                if (z2) {
                    str2 = d43.m4437(str2);
                }
                if (z2) {
                    str3 = d43.m4437(str3);
                }
                writableDatabase.execSQL("insert into credentials(domain, username, password, use_for_subdomain) values(?, ?, ?, ?)", new Object[]{str, str2, str3, Integer.valueOf(z ? 1 : 0)});
            }
        }
        if (z3) {
            d43.m4479(true);
        }
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public void m7716(String str, String str2, String str3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", str2);
        contentValues.put("name", str3);
        contentValues.put("moved", (Integer) 1);
        int update = ((cz) this.f10826).getWritableDatabase().update("downloads", contentValues, "upper(tag) = ?", new String[]{str.toUpperCase(Locale.ROOT)});
        if (update != 1) {
            l50.m6672(update, str, " not recorded (", " rows)", "Move of ");
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public HashSet m7717(List list, boolean z) {
        HashSet hashSet = new HashSet();
        if (list != null && !list.isEmpty()) {
            HashSet hashSet2 = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet2.add(((String) it.next()).toUpperCase(Locale.ROOT));
            }
            try {
                DownloadInfo downloadInfo = new DownloadInfo();
                StringBuilder sb = new StringBuilder();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    m7692((String) it2.next(), sb);
                }
                Cursor rawQuery = ((cz) this.f10826).getWritableDatabase().rawQuery("select tag, state, is_torrent from downloads where upper(tag) in(" + ((Object) sb) + ")", null);
                while (rawQuery.moveToNext()) {
                    try {
                        String upperCase = rawQuery.getString(0).toUpperCase(Locale.ROOT);
                        hashSet2.remove(upperCase);
                        int i2 = rawQuery.getInt(1);
                        downloadInfo.setState(i2);
                        if ((i2 == 105 && (!z || rawQuery.getInt(2) != 1)) || i2 == 107 || i2 == 113 || downloadInfo.isDecryptStateAny() || downloadInfo.isMergeStateAny(true, false)) {
                            hashSet.add(upperCase);
                        }
                    } catch (Throwable th) {
                        rawQuery.close();
                        throw th;
                    }
                }
                rawQuery.close();
                hashSet.addAll(hashSet2);
            } catch (Throwable unused) {
                hashSet.clear();
            }
        }
        return hashSet;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public void m7718(ThreadInfo threadInfo) {
        try {
            if (m7711(threadInfo.f1790, threadInfo.f1791)) {
                return;
            }
            ((cz) this.f10826).getWritableDatabase().execSQL("insert into threads(id, tag, start, end, finished, length, uri, uri_resoluted, position, m3u8key, m3u8iv, split_file_type, has_byte_range, content_encoding, m3u8_thread_type, m3u8_raw_url) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{Integer.valueOf(threadInfo.f1790), threadInfo.f1791.toUpperCase(Locale.ROOT), Long.valueOf(threadInfo.f1793), Long.valueOf(threadInfo.f1792), Long.valueOf(threadInfo.f1787), Long.valueOf(threadInfo.f1788), threadInfo.m2646(), threadInfo.m2650(), Long.valueOf(threadInfo.f1789), threadInfo.m2653(), threadInfo.m2652(), Integer.valueOf(threadInfo.f1796), Integer.valueOf(threadInfo.f1798 ? 1 : 0), threadInfo.m2656(), Integer.valueOf(threadInfo.f1799), threadInfo.m2647()});
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean m7719(String str, String... strArr) {
        Cursor cursor = null;
        try {
            cursor = ((cz) this.f10826).getReadableDatabase().rawQuery("select * from url_app_mapping_details where " + str + " limit 1", strArr);
            return cursor.getCount() > 0;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public HashMap m7720(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap();
        if (!arrayList.isEmpty()) {
            SQLiteDatabase sQLiteDatabase = null;
            boolean z2 = false;
            try {
                try {
                    DownloadInfo downloadInfo = new DownloadInfo();
                    SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
                    try {
                        if (writableDatabase.inTransaction()) {
                            z = false;
                        } else {
                            writableDatabase.beginTransaction();
                            z = true;
                        }
                        try {
                            StringBuilder sb = new StringBuilder();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                m7692((String) it.next(), sb);
                            }
                            StringBuilder sb2 = new StringBuilder();
                            Cursor rawQuery = writableDatabase.rawQuery("select tag, state from downloads where upper(tag) in(" + ((Object) sb) + ")", null);
                            while (rawQuery.moveToNext()) {
                                try {
                                    String upperCase = rawQuery.getString(0).toUpperCase(Locale.ROOT);
                                    int i2 = rawQuery.getInt(1);
                                    downloadInfo.setState(i2);
                                    if (i2 != 105 && i2 != 107 && i2 != 113 && !downloadInfo.isDecryptStateAny() && !downloadInfo.isMergeStateAny(true, false)) {
                                        m7692(upperCase, sb2);
                                        i2 = 106;
                                    }
                                    hashMap.put(upperCase, Integer.valueOf(i2));
                                } catch (Throwable th) {
                                    rawQuery.close();
                                    throw th;
                                }
                            }
                            rawQuery.close();
                            if (sb2.length() > 0) {
                                writableDatabase.execSQL("update downloads set state = 106 where upper(tag) in(" + ((Object) sb2) + ")");
                            }
                            if (z) {
                                writableDatabase.setTransactionSuccessful();
                                writableDatabase.endTransaction();
                            }
                        } catch (Throwable unused) {
                            sQLiteDatabase = writableDatabase;
                            z2 = z;
                            if (sQLiteDatabase != null && z2) {
                                sQLiteDatabase.endTransaction();
                            }
                            hashMap.clear();
                            return hashMap;
                        }
                    } catch (Throwable unused2) {
                        sQLiteDatabase = writableDatabase;
                    }
                } catch (Throwable unused3) {
                    hashMap.clear();
                    return hashMap;
                }
            } catch (Throwable unused4) {
            }
        }
        return hashMap;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public void m7721(String str, String str2, String str3, long j, Long l) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", str2);
        contentValues.put("name", str3);
        contentValues.put("completedon", Long.valueOf(j));
        if (l != null) {
            contentValues.put("state", (Integer) 105);
            contentValues.put("length", l);
            contentValues.put("torrent_finished", l);
        }
        int update = ((cz) this.f10826).getWritableDatabase().update("downloads", contentValues, "upper(tag) = ?", new String[]{str.toUpperCase(Locale.ROOT)});
        if (update != 1) {
            l50.m6672(update, str, " not recorded (", " rows)", "Merge of ");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0499, code lost:
    
        if (r11.value() != 0) goto L119;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0650  */
    /* JADX WARN: Type inference failed for: r25v0, types: [i.om2] */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r26v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7, types: [long] */
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DownloadInfo m7722(String str, String str2) {
        Cursor cursor;
        Cursor cursor2;
        boolean z;
        long j;
        int i2;
        long j2;
        Torrent torrent;
        add_torrent_params add_torrent_paramsVar;
        Priority[] m4594;
        long[] m4592;
        long j3;
        Tracker[] trackerArr;
        byte[] m7038;
        if (!d43.m4749(str)) {
            try {
                SQLiteDatabase m7728 = m7728();
                Locale locale = Locale.ROOT;
                cursor2 = m7728.rawQuery("select * from downloads where upper(info_hash) = ? and upper(tag) <> ?", new String[]{str.toUpperCase(locale), str2.toUpperCase(locale)});
                try {
                    try {
                        if (cursor2.moveToNext()) {
                            DownloadInfo downloadInfo = new DownloadInfo();
                            downloadInfo.setId(cursor2.getInt(cursor2.getColumnIndex("_id")));
                            downloadInfo.setKey(cursor2.getString(cursor2.getColumnIndex("tag")));
                            downloadInfo.setUri(cursor2.getString(cursor2.getColumnIndex("uri")));
                            downloadInfo.setDir(cursor2.getString(cursor2.getColumnIndex("path")));
                            downloadInfo.setName(cursor2.getString(cursor2.getColumnIndex("name")));
                            downloadInfo.setThreadnum(cursor2.getInt(cursor2.getColumnIndex("threadnum")), false);
                            downloadInfo.setResume(cursor2.getInt(cursor2.getColumnIndex("resume")));
                            downloadInfo.setAcceptRanges(downloadInfo.getResume() == Resume.YES);
                            downloadInfo.setCredentials(cursor2.getString(cursor2.getColumnIndex("user")), d43.m4413(cursor2.getString(cursor2.getColumnIndex("pass"))));
                            downloadInfo.setType(cursor2.getInt(cursor2.getColumnIndex("type")));
                            downloadInfo.setAddedOn(cursor2.getString(cursor2.getColumnIndex("addedon")));
                            downloadInfo.setCompletedOn(cursor2.getString(cursor2.getColumnIndex("completedon")));
                            downloadInfo.setScheduled(cursor2.getInt(cursor2.getColumnIndex("scheduled")) == 1);
                            downloadInfo.setDownLimit(cursor2.getInt(cursor2.getColumnIndex("speedlimit")));
                            downloadInfo.setUpLimit(cursor2.getInt(cursor2.getColumnIndex("torrent_up_limit")));
                            downloadInfo.setWifiOnly(cursor2.getInt(cursor2.getColumnIndex("wifionly")) == 1);
                            downloadInfo.setProxy(cursor2.getInt(cursor2.getColumnIndex("proxy")) == 1);
                            downloadInfo.setRetry(cursor2.getInt(cursor2.getColumnIndex("retry")) == 1);
                            downloadInfo.setUserAgent(cursor2.getString(cursor2.getColumnIndex("useragent")));
                            downloadInfo.setReferer(cursor2.getString(cursor2.getColumnIndex("referer")));
                            downloadInfo.setContentType(cursor2.getString(cursor2.getColumnIndex("contenttype")));
                            downloadInfo.setMaxRetries(cursor2.getInt(cursor2.getColumnIndex("maxretries")));
                            downloadInfo.setHidden(cursor2.getInt(cursor2.getColumnIndex("hidden")) == 1);
                            downloadInfo.setM3u8Threadnum(cursor2.getInt(cursor2.getColumnIndex("m3u8threadnum")));
                            downloadInfo.setOrderNum(cursor2.getInt(cursor2.getColumnIndex("ordernum")));
                            downloadInfo.setUseReferer(cursor2.getInt(cursor2.getColumnIndex("use_referer")));
                            downloadInfo.setUseDBResume(cursor2.getInt(cursor2.getColumnIndex("use_db_resume")) == 1);
                            downloadInfo.setThreadCountUser(cursor2.getInt(cursor2.getColumnIndex("thread_count_user")));
                            downloadInfo.setNameOrig(cursor2.getString(cursor2.getColumnIndex("original_name")));
                            downloadInfo.setOldPartsType(cursor2.getInt(cursor2.getColumnIndex("old_parts_type")) == 1);
                            downloadInfo.setOldM3u8Type(cursor2.getInt(cursor2.getColumnIndex("old_m3u8_type")) == 1);
                            downloadInfo.setHasNoAudio(cursor2.getInt(cursor2.getColumnIndex("has_no_audio")) == 1);
                            downloadInfo.setAdvanceDownloadMethod(cursor2.getInt(cursor2.getColumnIndex("advance_download_method")) == 1);
                            downloadInfo.setLinkType(cursor2.getInt(cursor2.getColumnIndex("link_type")));
                            downloadInfo.setSpecialType(cursor2.getInt(cursor2.getColumnIndex("special_type")));
                            downloadInfo.setUseUuidForPartsName(cursor2.getInt(cursor2.getColumnIndex("use_uuid4_parts")) == 1);
                            downloadInfo.setConversionNeeded(cursor2.getInt(cursor2.getColumnIndex("conversion_needed")) == 1);
                            downloadInfo.setRuntime(cursor2.getDouble(cursor2.getColumnIndex("runtime")));
                            downloadInfo.setCookies(cursor2.getString(cursor2.getColumnIndex("cookies")));
                            downloadInfo.setRefererOriginal(cursor2.getString(cursor2.getColumnIndex("referer_orig")));
                            downloadInfo.setContentEncoding(cursor2.getString(cursor2.getColumnIndex("content_encoding")));
                            downloadInfo.setActiveTime(cursor2.getLong(cursor2.getColumnIndex("active_time")));
                            downloadInfo.setAudioUri(cursor2.getString(cursor2.getColumnIndex("audio_uri")));
                            downloadInfo.setM3u8(cursor2.getInt(cursor2.getColumnIndex("is_m3u8")) == 1);
                            downloadInfo.setM3u8EncryptedStream(cursor2.getInt(cursor2.getColumnIndex("is_m3u8_encrypted")) == 1);
                            downloadInfo.setSplitFileType(cursor2.getInt(cursor2.getColumnIndex("is_split_type")) == 1);
                            downloadInfo.setTotalPartsCount(cursor2.getInt(cursor2.getColumnIndex("part_count")));
                            downloadInfo.setTotalPartsFinished(cursor2.getInt(cursor2.getColumnIndex("m3u8_percent_completeion")));
                            downloadInfo.setVersion(cursor2.getInt(cursor2.getColumnIndex("version")));
                            downloadInfo.setfFmpegConcatRequired(cursor2.getInt(cursor2.getColumnIndex("ffmpeg_concat_required")) == 1);
                            downloadInfo.setIdentifier(cursor2.getString(cursor2.getColumnIndex("identifier")));
                            downloadInfo.setfFmpegConcatRequiredForAudio(cursor2.getInt(cursor2.getColumnIndex("ffmpeg_concat_required_audio")) == 1);
                            downloadInfo.setfFmpegConcatRequiredForVideo(cursor2.getInt(cursor2.getColumnIndex("ffmpeg_concat_required_video")) == 1);
                            downloadInfo.setAdditionalHeaders(cursor2.getString(cursor2.getColumnIndex("additional_headers")));
                            downloadInfo.setM3u8DecryptionKeyRequired(cursor2.getInt(cursor2.getColumnIndex("m3u8_key_req")) == 1);
                            downloadInfo.setInitialUrl(cursor2.getString(cursor2.getColumnIndex("initial_url")));
                            downloadInfo.setSecureUri(cursor2.getInt(cursor2.getColumnIndex("secure_uri")) == 1);
                            downloadInfo.setAdditionalFields(cursor2.getString(cursor2.getColumnIndex("additional_fields")));
                            downloadInfo.setFlags(cursor2.getInt(cursor2.getColumnIndex("flags")));
                            if (downloadInfo.isDecryptStateAny()) {
                                downloadInfo.setState(171);
                            } else if (downloadInfo.isMergeStateAny(true, false)) {
                                downloadInfo.setState(145);
                            } else if (downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading()) {
                                downloadInfo.setState(0);
                            }
                            downloadInfo.setLength(cursor2.getLong(cursor2.getColumnIndex("length")));
                            long j4 = 0;
                            if (cursor2.getInt(cursor2.getColumnIndex("is_torrent")) == 1 && d43.m4365()) {
                                try {
                                    torrent = new Torrent();
                                    torrent.setNewTorrent(cursor2.getInt(cursor2.getColumnIndex("new_torrent")) == 1);
                                    torrent.setHash(cursor2.getString(cursor2.getColumnIndex("info_hash")));
                                    downloadInfo.setLength(cursor2.getLong(cursor2.getColumnIndex("length")));
                                    downloadInfo.setFinished(cursor2.getLong(cursor2.getColumnIndex("torrent_finished")));
                                    downloadInfo.setThreadnum(1, true);
                                    downloadInfo.setResume(true);
                                    downloadInfo.setAcceptRanges(true);
                                    downloadInfo.setMaxRetries(0);
                                    downloadInfo.setRetry(true);
                                    downloadInfo.setType(8);
                                    torrent.setSequential(cursor2.getInt(cursor2.getColumnIndex("is_sequential")) == 1);
                                    torrent.setDownSpeed(0L);
                                    torrent.setUpSpeed(0L);
                                    torrent.setAvailability(0.0d);
                                    torrent.setDownloadingMetadata(false);
                                    torrent.setSeeders(cursor2.getInt(cursor2.getColumnIndex("torrent_seeders")));
                                    torrent.setLeechers(cursor2.getInt(cursor2.getColumnIndex("torrent_leechers")));
                                    if (!d43.m4749(torrent.getResumeFile()) && (m7038 = new lx0(torrent.getResumeFile()).m7038()) != null) {
                                        error_code error_codeVar = new error_code();
                                        add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar);
                                    }
                                    add_torrent_paramsVar = null;
                                    m4594 = d43.m4594(cursor2.getString(cursor2.getColumnIndex("file_priorities")));
                                    m4592 = d43.m4592(cursor2.getString(cursor2.getColumnIndex("file_progress")));
                                } catch (Exception e) {
                                    e = e;
                                    this = 0;
                                }
                                try {
                                    if (d43.m4749(torrent.getTorrentFile()) || !new File(torrent.getTorrentFile()).exists()) {
                                        this = 0;
                                        str = 0;
                                    } else {
                                        TorrentInfo torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                                        torrent.setComment(torrentInfo.comment());
                                        torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                                        torrent.setTotalPieces(torrentInfo.numPieces());
                                        torrent.setPieceSize(torrentInfo.pieceLength());
                                        TorrentFile[] torrentFileArr = new TorrentFile[torrentInfo.numFiles()];
                                        FileStorage files = torrentInfo.files();
                                        boolean z2 = false;
                                        int i3 = 0;
                                        while (i3 < torrentInfo.numFiles()) {
                                            try {
                                                int i4 = i3;
                                                torrentFileArr[i4] = new TorrentFile(i4, files.fileName(i3), files.filePath(i3), (m4592 == null || i3 >= m4592.length) ? 0L : m4592[i3], files.fileSize(i3), (m4594 == null || i3 >= m4594.length) ? Priority.NORMAL : m4594[i3]);
                                                i3 = i4 + 1;
                                            } catch (Exception e2) {
                                                e = e2;
                                                this = z2;
                                                str = 0;
                                                String message = e.getMessage();
                                                String obj = e.toString();
                                                CharSequence[] charSequenceArr = new CharSequence[2];
                                                charSequenceArr[this == true ? 1 : 0] = message;
                                                charSequenceArr[1] = obj;
                                                d43.m4429(charSequenceArr);
                                                z = this;
                                                j = str;
                                                i2 = cursor2.getInt(cursor2.getColumnIndex("state"));
                                                downloadInfo.setOriginalState(i2);
                                                j2 = cursor2.getLong(cursor2.getColumnIndex("length"));
                                                long j5 = cursor2.getLong(cursor2.getColumnIndex("torrent_finished"));
                                                if (j2 > j) {
                                                }
                                                if (i2 != 105) {
                                                }
                                                downloadInfo.setState(141);
                                                downloadInfo.setMoveFile(cursor2.getInt(cursor2.getColumnIndex("move_file")) == 1 ? true : z);
                                                downloadInfo.setMoved(cursor2.getInt(cursor2.getColumnIndex("moved")) == 1 ? true : z);
                                                downloadInfo.setDirIsFolder(cursor2.getInt(cursor2.getColumnIndex("dir_is_folder")) == 1 ? true : z);
                                                downloadInfo.setScriptId(cursor2.getString(cursor2.getColumnIndex("script_id")));
                                                downloadInfo.setScriptDownloadId(cursor2.getString(cursor2.getColumnIndex("script_download_id")));
                                                downloadInfo.setSystemDownload(cursor2.getInt(cursor2.getColumnIndex("system_download")) == 1 ? true : z);
                                                downloadInfo.setSystemDownloadId(cursor2.getLong(cursor2.getColumnIndex("system_download_id")));
                                                d43.m4385(cursor2);
                                                return downloadInfo;
                                            }
                                        }
                                        if (add_torrent_paramsVar != null) {
                                            string_vector string_vectorVar = add_torrent_paramsVar.get_trackers();
                                            int size = string_vectorVar.size();
                                            trackerArr = new Tracker[size];
                                            int i5 = 0;
                                            while (i5 < size) {
                                                long j6 = j4;
                                                trackerArr[i5] = new Tracker(string_vectorVar.get(i5), 3, "");
                                                i5++;
                                                j4 = j6;
                                            }
                                            j3 = j4;
                                        } else {
                                            j3 = 0;
                                            ArrayList<AnnounceEntry> trackers = torrentInfo.trackers();
                                            int size2 = trackers.size();
                                            trackerArr = new Tracker[size2];
                                            for (int i6 = 0; i6 < size2; i6++) {
                                                trackerArr[i6] = new Tracker(trackers.get(i6).url(), 3, "");
                                            }
                                        }
                                        torrent.setFiles(torrentFileArr);
                                        torrent.setTrackers(trackerArr);
                                        this = z2;
                                        str = j3;
                                    }
                                    if (add_torrent_paramsVar != null) {
                                        torrent.setUploaded(add_torrent_paramsVar.getTotal_uploaded());
                                        torrent.setActiveTime(add_torrent_paramsVar.getActive_time());
                                        torrent.setSeedingTime(add_torrent_paramsVar.getSeeding_time());
                                        torrent.setDownloadedPieces(z41.m10292(add_torrent_paramsVar));
                                    }
                                    if (downloadInfo.getFinished() > str) {
                                        torrent.setShareRatio(torrent.getUploaded() / downloadInfo.getFinished());
                                    }
                                    torrent.setNewTrackers(d43.m4591(cursor2.getString(cursor2.getColumnIndex("new_trackers"))));
                                    downloadInfo.setTorrent(torrent);
                                    z = this;
                                    j = str;
                                } catch (Exception e3) {
                                    e = e3;
                                    String message2 = e.getMessage();
                                    String obj2 = e.toString();
                                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                                    charSequenceArr2[this == true ? 1 : 0] = message2;
                                    charSequenceArr2[1] = obj2;
                                    d43.m4429(charSequenceArr2);
                                    z = this;
                                    j = str;
                                    i2 = cursor2.getInt(cursor2.getColumnIndex("state"));
                                    downloadInfo.setOriginalState(i2);
                                    j2 = cursor2.getLong(cursor2.getColumnIndex("length"));
                                    long j52 = cursor2.getLong(cursor2.getColumnIndex("torrent_finished"));
                                    if (j2 > j) {
                                        i2 = 106;
                                    }
                                    if (i2 != 105) {
                                    }
                                    downloadInfo.setState(141);
                                    downloadInfo.setMoveFile(cursor2.getInt(cursor2.getColumnIndex("move_file")) == 1 ? true : z);
                                    downloadInfo.setMoved(cursor2.getInt(cursor2.getColumnIndex("moved")) == 1 ? true : z);
                                    downloadInfo.setDirIsFolder(cursor2.getInt(cursor2.getColumnIndex("dir_is_folder")) == 1 ? true : z);
                                    downloadInfo.setScriptId(cursor2.getString(cursor2.getColumnIndex("script_id")));
                                    downloadInfo.setScriptDownloadId(cursor2.getString(cursor2.getColumnIndex("script_download_id")));
                                    downloadInfo.setSystemDownload(cursor2.getInt(cursor2.getColumnIndex("system_download")) == 1 ? true : z);
                                    downloadInfo.setSystemDownloadId(cursor2.getLong(cursor2.getColumnIndex("system_download_id")));
                                    d43.m4385(cursor2);
                                    return downloadInfo;
                                }
                            } else {
                                z = false;
                                j = 0;
                            }
                            i2 = cursor2.getInt(cursor2.getColumnIndex("state"));
                            downloadInfo.setOriginalState(i2);
                            j2 = cursor2.getLong(cursor2.getColumnIndex("length"));
                            long j522 = cursor2.getLong(cursor2.getColumnIndex("torrent_finished"));
                            if (j2 > j && j2 != j522) {
                                i2 = 106;
                            }
                            if (i2 != 105 || i2 == 135) {
                                downloadInfo.setState(141);
                            } else {
                                downloadInfo.setState(140);
                            }
                            downloadInfo.setMoveFile(cursor2.getInt(cursor2.getColumnIndex("move_file")) == 1 ? true : z);
                            downloadInfo.setMoved(cursor2.getInt(cursor2.getColumnIndex("moved")) == 1 ? true : z);
                            downloadInfo.setDirIsFolder(cursor2.getInt(cursor2.getColumnIndex("dir_is_folder")) == 1 ? true : z);
                            downloadInfo.setScriptId(cursor2.getString(cursor2.getColumnIndex("script_id")));
                            downloadInfo.setScriptDownloadId(cursor2.getString(cursor2.getColumnIndex("script_download_id")));
                            downloadInfo.setSystemDownload(cursor2.getInt(cursor2.getColumnIndex("system_download")) == 1 ? true : z);
                            downloadInfo.setSystemDownloadId(cursor2.getLong(cursor2.getColumnIndex("system_download_id")));
                            d43.m4385(cursor2);
                            return downloadInfo;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursor2;
                        d43.m4385(cursor);
                        throw th;
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                cursor2 = null;
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
            d43.m4385(cursor2);
        }
        return null;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public ArrayList m7723() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor rawQuery = ((cz) this.f10826).getWritableDatabase().rawQuery("select tag from downloads where state = ?", new String[]{String.valueOf(R.styleable.AppCompatTheme_toolbarStyle)});
            while (rawQuery.moveToNext()) {
                try {
                    arrayList.add(rawQuery.getString(0));
                } finally {
                }
            }
            rawQuery.close();
        } catch (Throwable unused) {
            arrayList.clear();
        }
        return arrayList;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public void m7724(List list, boolean z, xw0 xw0Var) {
        SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
        ArrayList arrayList = new ArrayList(list.size());
        StringBuilder sb = new StringBuilder("insert into downloads(tag, uri, path, name, threadnum, state, user, pass, type, resume, addedon, completedon, scheduled, speedlimit, wifionly, proxy, retry, advance_download_method, link_type, special_type, conversion_needed, runtime, use_uuid4_parts, useragent, usesaf, referer, contenttype, maxretries, length, hidden, m3u8threadnum, ordernum, use_referer, referer_orig, use_db_resume, cookies, thread_count_user, original_name, content_encoding, move_file, active_time, audio_uri, is_m3u8, is_m3u8_encrypted, is_split_type, part_count, m3u8_percent_completeion, version, torrent_finished, thread_percents, ffmpeg_concat_required, identifier, ffmpeg_concat_required_audio, ffmpeg_concat_required_video, additional_headers, m3u8_key_req, initial_url, secure_uri, additional_fields, is_torrent, is_sequential, file_priorities, file_progress, new_trackers, torrent_down_limit, torrent_up_limit, torrent_seeders, torrent_leechers, new_torrent, info_hash, moved, dir_is_folder, script_id, script_download_id, system_download, system_download_id, flags) select ");
        Iterator it = list.iterator();
        Cursor cursor = null;
        int i2 = 0;
        Boolean bool = null;
        while (it.hasNext()) {
            DownloadInfo downloadInfo = (DownloadInfo) it.next();
            if (xw0Var.isCancelled()) {
                return;
            }
            if (z) {
                arrayList.add(downloadInfo.getUUID());
            }
            Torrent torrent = downloadInfo.getTorrent();
            m7695("tag", downloadInfo.getUUID(), true, sb);
            m7695("uri", downloadInfo.getUri(), true, sb);
            m7695("path", downloadInfo.getDir(), true, sb);
            m7695("name", downloadInfo.getName(), true, sb);
            m7693(sb, "threadnum", downloadInfo.getThreadnum(), true);
            m7693(sb, "state", downloadInfo.getState(true), true);
            m7695("user", downloadInfo.getUser(), true, sb);
            m7695("pass", d43.m4437(downloadInfo.getPass()), true, sb);
            m7693(sb, "type", downloadInfo.getType(), true);
            m7693(sb, "resume", downloadInfo.getResume().getValue(), true);
            m7693(sb, "addedon", downloadInfo.getAddedOn(), true);
            m7693(sb, "completedon", downloadInfo.getCompletedOn(), true);
            m7691(sb, "scheduled", downloadInfo.isScheduled());
            m7693(sb, "speedlimit", downloadInfo.getDownLimitReal(), true);
            m7691(sb, "wifionly", downloadInfo.isWifiOnly());
            m7691(sb, "proxy", downloadInfo.isProxy());
            m7691(sb, "retry", downloadInfo.isRetry());
            m7691(sb, "advance_download_method", downloadInfo.isAdvanceDownloadMethod());
            m7693(sb, "link_type", downloadInfo.getLinkType(), true);
            m7693(sb, "special_type", downloadInfo.getSpecialType(), true);
            m7691(sb, "conversion_needed", downloadInfo.isConversionNeeded());
            sb.append(downloadInfo.getRuntime());
            sb.append(" as ");
            sb.append("runtime");
            sb.append(",");
            m7691(sb, "use_uuid4_parts", downloadInfo.isUseUuidForPartsName());
            m7695("useragent", downloadInfo.getUserAgent(), true, sb);
            m7693(sb, "usesaf", 0L, true);
            m7695("referer", downloadInfo.getReferer(), true, sb);
            m7695("contenttype", downloadInfo.getContentType(), true, sb);
            m7693(sb, "maxretries", downloadInfo.getMaxRetries(), true);
            m7693(sb, "length", downloadInfo.getLength(), true);
            m7691(sb, "hidden", downloadInfo.isHidden());
            m7693(sb, "m3u8threadnum", downloadInfo.getM3u8Threadnum(), true);
            m7693(sb, "ordernum", downloadInfo.getOrderNum(), true);
            m7693(sb, "use_referer", downloadInfo.getUseReferer(), true);
            m7695("referer_orig", downloadInfo.getRefererOriginal(), true, sb);
            m7691(sb, "use_db_resume", downloadInfo.isUseDBResume());
            m7695("cookies", downloadInfo.getCookies(), true, sb);
            m7693(sb, "thread_count_user", downloadInfo.getThreadCountUser(), true);
            m7695("original_name", downloadInfo.getNameOrig(), true, sb);
            m7695("content_encoding", downloadInfo.getContentEncoding(), true, sb);
            m7691(sb, "move_file", downloadInfo.isMoveFile());
            m7693(sb, "active_time", downloadInfo.getActiveTimeForSave(), true);
            m7695("audio_uri", downloadInfo.getAudioUri(), true, sb);
            m7691(sb, "is_m3u8", downloadInfo.isM3u8());
            m7691(sb, "is_m3u8_encrypted", downloadInfo.isM3u8EncryptedStream());
            m7691(sb, "is_split_type", downloadInfo.isSplitFileType());
            m7693(sb, "part_count", downloadInfo.getTotalPartsCountOrThreadCountForSave(), true);
            m7693(sb, "m3u8_percent_completeion", downloadInfo.getTotalPartsFinishedUpToDate(), true);
            m7693(sb, "version", downloadInfo.getVersion(), true);
            m7693(sb, "torrent_finished", downloadInfo.getFinished(), true);
            m7695("thread_percents", downloadInfo.getPercentsStr(), true, sb);
            m7691(sb, "ffmpeg_concat_required", downloadInfo.isfFmpegConcatRequired());
            m7695("identifier", downloadInfo.getIdentifier(), true, sb);
            m7691(sb, "ffmpeg_concat_required_audio", downloadInfo.isfFmpegConcatRequiredForAudio());
            m7691(sb, "ffmpeg_concat_required_video", downloadInfo.isfFmpegConcatRequiredForVideo());
            m7695("additional_headers", downloadInfo.getAdditionalHeaders(), true, sb);
            m7691(sb, "m3u8_key_req", downloadInfo.isM3u8DecryptionKeyRequired());
            m7695("initial_url", downloadInfo.getInitialUrl(), true, sb);
            m7691(sb, "secure_uri", downloadInfo.isSecureUri());
            m7695("additional_fields", downloadInfo.getAdditionalFields(), true, sb);
            m7691(sb, "is_torrent", torrent != null);
            m7691(sb, "is_sequential", torrent != null && torrent.isSequential());
            m7695("file_priorities", torrent != null ? torrent.getFilePrioritiesText() : null, true, sb);
            m7695("file_progress", torrent != null ? torrent.getFileProgressText() : null, true, sb);
            m7695("new_trackers", torrent != null ? torrent.getNewTrackersText() : null, true, sb);
            m7693(sb, "torrent_down_limit", downloadInfo.getDownLimitReal(), true);
            m7693(sb, "torrent_up_limit", downloadInfo.getUpLimitReal(), true);
            m7693(sb, "torrent_seeders", torrent != null ? torrent.getSeeders() : 0L, true);
            m7693(sb, "torrent_leechers", torrent != null ? torrent.getLeechers() : 0L, true);
            m7691(sb, "new_torrent", torrent != null && torrent.isNewTorrent());
            m7695("info_hash", torrent != null ? torrent.getHash() : null, true, sb);
            m7691(sb, "moved", downloadInfo.isMoved());
            m7691(sb, "dir_is_folder", downloadInfo.isDirIsFolder());
            m7695("script_id", downloadInfo.getScriptId(), true, sb);
            m7695("script_download_id", downloadInfo.getScriptDownloadId(), true, sb);
            m7691(sb, "system_download", downloadInfo.isSystemDownload());
            m7693(sb, "system_download_id", downloadInfo.getSystemDownloadId(), true);
            m7693(sb, "flags", downloadInfo.getFlags(), false);
            sb.append(" union all select ");
            i2++;
            if (i2 >= 450) {
                bool = Boolean.TRUE;
                writableDatabase.execSQL(sb.substring(0, sb.length() - 18));
                sb.setLength(0);
                sb.append("insert into downloads(tag, uri, path, name, threadnum, state, user, pass, type, resume, addedon, completedon, scheduled, speedlimit, wifionly, proxy, retry, advance_download_method, link_type, special_type, conversion_needed, runtime, use_uuid4_parts, useragent, usesaf, referer, contenttype, maxretries, length, hidden, m3u8threadnum, ordernum, use_referer, referer_orig, use_db_resume, cookies, thread_count_user, original_name, content_encoding, move_file, active_time, audio_uri, is_m3u8, is_m3u8_encrypted, is_split_type, part_count, m3u8_percent_completeion, version, torrent_finished, thread_percents, ffmpeg_concat_required, identifier, ffmpeg_concat_required_audio, ffmpeg_concat_required_video, additional_headers, m3u8_key_req, initial_url, secure_uri, additional_fields, is_torrent, is_sequential, file_priorities, file_progress, new_trackers, torrent_down_limit, torrent_up_limit, torrent_seeders, torrent_leechers, new_torrent, info_hash, moved, dir_is_folder, script_id, script_download_id, system_download, system_download_id, flags) select ");
                i2 = 0;
            } else {
                bool = Boolean.FALSE;
            }
        }
        if (bool != null && !bool.booleanValue()) {
            writableDatabase.execSQL(sb.substring(0, sb.length() - 18));
        }
        sb.setLength(0);
        if (!z || arrayList.size() <= 0) {
            return;
        }
        try {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                sb.append(sb.length() == 0 ? "select tag, _id from downloads where tag in('" : "','");
                sb.append(str);
            }
            arrayList.clear();
            sb.append("')");
            cursor = writableDatabase.rawQuery(sb.toString(), null);
            sb.setLength(0);
            if (cursor.getCount() > 0) {
                HashMap hashMap = new HashMap(cursor.getCount());
                while (cursor.moveToNext()) {
                    hashMap.put(cursor.getString(0), Integer.valueOf(cursor.getInt(1)));
                }
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    DownloadInfo downloadInfo2 = (DownloadInfo) it3.next();
                    Integer num = (Integer) hashMap.get(downloadInfo2.getUUID());
                    if (num != null) {
                        downloadInfo2.setId(num.intValue());
                    }
                }
                hashMap.clear();
            }
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public void m7725(String str, List list) {
        boolean z;
        SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
        if (writableDatabase.inTransaction()) {
            z = false;
        } else {
            writableDatabase.beginTransaction();
            z = true;
        }
        try {
            String replaceAll = str.toUpperCase(Locale.ROOT).replaceAll("'", "''");
            StringBuilder sb = new StringBuilder("insert into threads(id, tag, start, end, finished, length, uri, uri_resoluted, position, m3u8key, m3u8iv, split_file_type, has_byte_range, content_encoding, m3u8_thread_type, m3u8_raw_url) select ");
            Iterator it = list.iterator();
            Boolean bool = null;
            loop0: while (true) {
                int i2 = 0;
                while (it.hasNext()) {
                    ThreadInfo threadInfo = (ThreadInfo) it.next();
                    m7693(sb, "id", threadInfo.f1790, true);
                    m7695("tag", replaceAll, true, sb);
                    m7693(sb, "start", threadInfo.f1793, true);
                    m7693(sb, "end", threadInfo.f1792, true);
                    m7693(sb, "finished", threadInfo.f1787, true);
                    m7693(sb, "length", threadInfo.f1788, true);
                    m7695("uri", threadInfo.m2646(), true, sb);
                    m7695("uri_resoluted", threadInfo.m2650(), true, sb);
                    m7693(sb, "position", threadInfo.f1789, true);
                    m7695("m3u8key", threadInfo.m2653(), true, sb);
                    m7695("m3u8iv", threadInfo.m2652(), true, sb);
                    m7693(sb, "split_file_type", threadInfo.f1796, true);
                    m7691(sb, "has_byte_range", threadInfo.f1798);
                    m7695("content_encoding", threadInfo.m2656(), true, sb);
                    m7693(sb, "m3u8_thread_type", threadInfo.f1799, true);
                    m7695("m3u8_raw_url", threadInfo.m2647(), false, sb);
                    sb.append(" union all select ");
                    i2++;
                    if (i2 >= 450) {
                        break;
                    } else {
                        bool = Boolean.FALSE;
                    }
                }
                bool = Boolean.TRUE;
                writableDatabase.execSQL(sb.substring(0, sb.length() - 18));
                sb.setLength(0);
                sb.append("insert into threads(id, tag, start, end, finished, length, uri, uri_resoluted, position, m3u8key, m3u8iv, split_file_type, has_byte_range, content_encoding, m3u8_thread_type, m3u8_raw_url) select ");
            }
            if (bool != null && !bool.booleanValue()) {
                writableDatabase.execSQL(sb.substring(0, sb.length() - 18));
            }
            if (z) {
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            }
        } catch (Throwable th) {
            if (z) {
                writableDatabase.endTransaction();
            }
            throw th;
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public void m7726(DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        try {
            SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
            Integer valueOf = Integer.valueOf(threadInfo.f1790);
            String str = threadInfo.f1791;
            Locale locale = Locale.ROOT;
            writableDatabase.execSQL("insert into threads(id, tag, start, end, finished, length, uri, uri_resoluted, position, m3u8key, m3u8iv, split_file_type, has_byte_range, content_encoding, m3u8_thread_type, m3u8_raw_url) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{valueOf, str.toUpperCase(locale), Long.valueOf(threadInfo.f1793), Long.valueOf(threadInfo.f1792), Long.valueOf(threadInfo.f1787), Long.valueOf(threadInfo.f1788), threadInfo.m2646(), threadInfo.m2650(), Long.valueOf(threadInfo.f1789), threadInfo.m2653(), threadInfo.m2652(), Integer.valueOf(threadInfo.f1796), Integer.valueOf(threadInfo.f1798 ? 1 : 0), threadInfo.m2656(), Integer.valueOf(threadInfo.f1799), threadInfo.m2647()});
            if (downloadInfo == null || downloadInfo.getActiveTimeRaw() <= 0) {
                return;
            }
            writableDatabase.execSQL("update downloads set active_time = ? where upper(tag) = ?", new Object[]{Long.valueOf(downloadInfo.getActiveTimeRaw()), downloadInfo.getUUID().toUpperCase(locale)});
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean m7727(DownloadInfo downloadInfo, boolean z, boolean z2) {
        boolean z3;
        String str;
        Context context;
        Intent intent;
        String str2;
        cz czVar = (cz) this.f10826;
        try {
            try {
            } catch (Exception unused) {
                z3 = false;
            }
        } catch (Throwable unused2) {
        }
        if (z) {
            if (m7710(downloadInfo.getUUID())) {
                return true;
            }
            SQLiteDatabase writableDatabase = czVar.getWritableDatabase();
            if (downloadInfo.isTorrent() && d43.f4106.get()) {
                Torrent torrent = downloadInfo.getTorrent();
                str2 = "com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED";
                writableDatabase.execSQL("insert into downloads(tag, uri, path, name, threadnum, state, user, pass, type, resume, addedon, completedon, scheduled, speedlimit, wifionly, proxy, retry, advance_download_method, link_type, special_type, conversion_needed, runtime, use_uuid4_parts, useragent, usesaf, referer, contenttype, maxretries, length, hidden, m3u8threadnum, ordernum, is_torrent, is_sequential, file_priorities, file_progress, new_trackers, torrent_down_limit, torrent_up_limit, torrent_seeders, torrent_leechers, torrent_finished, new_torrent, info_hash, use_referer, referer_orig, use_db_resume, cookies, thread_count_user, original_name, content_encoding, move_file, active_time, version, moved, dir_is_folder, script_id, script_download_id, system_download, system_download_id, flags) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{downloadInfo.getUUID().toUpperCase(Locale.ROOT), downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getName(), Integer.valueOf(downloadInfo.getThreadnum()), Integer.valueOf(downloadInfo.getState(true)), downloadInfo.getUser(), d43.m4437(downloadInfo.getPass()), Integer.valueOf(downloadInfo.getType()), Integer.valueOf(downloadInfo.getResume().getValue()), Long.valueOf(downloadInfo.getAddedOn()), Long.valueOf(downloadInfo.getCompletedOn()), Integer.valueOf(downloadInfo.isScheduled() ? 1 : 0), Integer.valueOf(downloadInfo.getDownLimitReal()), Integer.valueOf(downloadInfo.isWifiOnly() ? 1 : 0), Integer.valueOf(downloadInfo.isProxy() ? 1 : 0), Integer.valueOf(downloadInfo.isRetry() ? 1 : 0), Integer.valueOf(downloadInfo.isAdvanceDownloadMethod() ? 1 : 0), Integer.valueOf(downloadInfo.getLinkType()), Integer.valueOf(downloadInfo.getSpecialType()), Integer.valueOf(downloadInfo.isConversionNeeded() ? 1 : 0), Double.valueOf(downloadInfo.getRuntime()), Integer.valueOf(downloadInfo.isUseUuidForPartsName() ? 1 : 0), downloadInfo.getUserAgent(), 0, downloadInfo.getReferer(), downloadInfo.getContentType(), Integer.valueOf(downloadInfo.getMaxRetries()), Long.valueOf(downloadInfo.getLength()), Integer.valueOf(downloadInfo.isHidden() ? 1 : 0), Integer.valueOf(downloadInfo.getM3u8Threadnum()), Integer.valueOf(downloadInfo.getOrderNum()), 1, Integer.valueOf(torrent.isSequential() ? 1 : 0), torrent.getFilePrioritiesText(), torrent.getFileProgressText(), torrent.getNewTrackersText(), Integer.valueOf(downloadInfo.getDownLimitReal()), Integer.valueOf(downloadInfo.getUpLimitReal()), Long.valueOf(torrent.getSeeders()), Long.valueOf(torrent.getLeechers()), Long.valueOf(downloadInfo.getFinished()), Integer.valueOf(torrent.isNewTorrent() ? 1 : 0), torrent.getHash(), Integer.valueOf(downloadInfo.getUseReferer()), downloadInfo.getRefererOriginal(), Integer.valueOf(downloadInfo.isUseDBResume() ? 1 : 0), downloadInfo.getCookies(), Integer.valueOf(downloadInfo.getThreadCountUser()), downloadInfo.getNameOrig(), downloadInfo.getContentEncoding(), Integer.valueOf(downloadInfo.isMoveFile() ? 1 : 0), Long.valueOf(downloadInfo.getActiveTimeForSave()), Integer.valueOf(downloadInfo.getVersion()), Integer.valueOf(downloadInfo.isMoved() ? 1 : 0), Integer.valueOf(downloadInfo.isDirIsFolder() ? 1 : 0), downloadInfo.getScriptId(), downloadInfo.getScriptDownloadId(), Integer.valueOf(downloadInfo.isSystemDownload() ? 1 : 0), Long.valueOf(downloadInfo.getSystemDownloadId()), Integer.valueOf(downloadInfo.getFlags())});
            } else {
                str2 = "com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED";
                writableDatabase.execSQL("insert into downloads(tag, uri, path, name, threadnum, state, user, pass, type, resume, addedon, completedon, scheduled, speedlimit, wifionly, proxy, retry, advance_download_method, link_type, special_type, conversion_needed, runtime, use_uuid4_parts, useragent, usesaf, referer, contenttype, maxretries, length, hidden, m3u8threadnum, ordernum, use_referer, referer_orig, use_db_resume, cookies, thread_count_user, original_name, content_encoding, move_file, active_time, audio_uri, is_m3u8, is_m3u8_encrypted, is_split_type, part_count, m3u8_percent_completeion, version, torrent_finished, thread_percents, ffmpeg_concat_required, identifier, ffmpeg_concat_required_audio, ffmpeg_concat_required_video, additional_headers, m3u8_key_req, initial_url, secure_uri, additional_fields, moved, dir_is_folder, script_id, script_download_id, system_download, system_download_id, flags) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{downloadInfo.getUUID().toUpperCase(Locale.ROOT), downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getName(), Integer.valueOf(downloadInfo.getThreadnum()), Integer.valueOf(downloadInfo.getState(true)), downloadInfo.getUser(), d43.m4437(downloadInfo.getPass()), Integer.valueOf(downloadInfo.getType()), Integer.valueOf(downloadInfo.getResume().getValue()), Long.valueOf(downloadInfo.getAddedOn()), Long.valueOf(downloadInfo.getCompletedOn()), Integer.valueOf(downloadInfo.isScheduled() ? 1 : 0), Integer.valueOf(downloadInfo.getDownLimitReal()), Integer.valueOf(downloadInfo.isWifiOnly() ? 1 : 0), Integer.valueOf(downloadInfo.isProxy() ? 1 : 0), Integer.valueOf(downloadInfo.isRetry() ? 1 : 0), Integer.valueOf(downloadInfo.isAdvanceDownloadMethod() ? 1 : 0), Integer.valueOf(downloadInfo.getLinkType()), Integer.valueOf(downloadInfo.getSpecialType()), Integer.valueOf(downloadInfo.isConversionNeeded() ? 1 : 0), Double.valueOf(downloadInfo.getRuntime()), Integer.valueOf(downloadInfo.isUseUuidForPartsName() ? 1 : 0), downloadInfo.getUserAgent(), 0, downloadInfo.getReferer(), downloadInfo.getContentType(), Integer.valueOf(downloadInfo.getMaxRetries()), Long.valueOf(downloadInfo.getLength()), Integer.valueOf(downloadInfo.isHidden() ? 1 : 0), Integer.valueOf(downloadInfo.getM3u8Threadnum()), Integer.valueOf(downloadInfo.getOrderNum()), Integer.valueOf(downloadInfo.getUseReferer()), downloadInfo.getRefererOriginal(), Integer.valueOf(downloadInfo.isUseDBResume() ? 1 : 0), downloadInfo.getCookies(), Integer.valueOf(downloadInfo.getThreadCountUser()), downloadInfo.getNameOrig(), downloadInfo.getContentEncoding(), Integer.valueOf(downloadInfo.isMoveFile() ? 1 : 0), Long.valueOf(downloadInfo.getActiveTimeForSave()), downloadInfo.getAudioUri(), Integer.valueOf(downloadInfo.isM3u8() ? 1 : 0), Integer.valueOf(downloadInfo.isM3u8EncryptedStream() ? 1 : 0), Integer.valueOf(downloadInfo.isSplitFileType() ? 1 : 0), Integer.valueOf(downloadInfo.getTotalPartsCountOrThreadCountForSave()), Integer.valueOf(downloadInfo.getTotalPartsFinishedUpToDate()), Integer.valueOf(downloadInfo.getVersion()), Long.valueOf(downloadInfo.getFinished()), downloadInfo.getPercentsStr(), Integer.valueOf(downloadInfo.isfFmpegConcatRequired() ? 1 : 0), downloadInfo.getIdentifier(), Integer.valueOf(downloadInfo.isfFmpegConcatRequiredForAudio() ? 1 : 0), Integer.valueOf(downloadInfo.isfFmpegConcatRequiredForVideo() ? 1 : 0), downloadInfo.getAdditionalHeaders(), Integer.valueOf(downloadInfo.isM3u8DecryptionKeyRequired() ? 1 : 0), downloadInfo.getInitialUrl(), Integer.valueOf(downloadInfo.isSecureUri() ? 1 : 0), downloadInfo.getAdditionalFields(), Integer.valueOf(downloadInfo.isMoved() ? 1 : 0), Integer.valueOf(downloadInfo.isDirIsFolder() ? 1 : 0), downloadInfo.getScriptId(), downloadInfo.getScriptDownloadId(), Integer.valueOf(downloadInfo.isSystemDownload() ? 1 : 0), Long.valueOf(downloadInfo.getSystemDownloadId()), Integer.valueOf(downloadInfo.getFlags())});
            }
            downloadInfo.setId(m7706(downloadInfo.getUUID()));
            if (z2) {
                context = d43.f4112;
                intent = new Intent(str2);
            }
            z3 = true;
            return z3;
        }
        if (m7710(downloadInfo.getUUID())) {
            m7732(downloadInfo);
        } else {
            SQLiteDatabase writableDatabase2 = czVar.getWritableDatabase();
            if (downloadInfo.isTorrent() && d43.f4106.get()) {
                Torrent torrent2 = downloadInfo.getTorrent();
                str = "com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED";
                writableDatabase2.execSQL("insert into downloads(tag, uri, path, name, threadnum, state, user, pass, type, resume, addedon, completedon, scheduled, speedlimit, wifionly, proxy, retry, advance_download_method, link_type, special_type, conversion_needed, runtime, use_uuid4_parts, useragent, usesaf, referer, contenttype, maxretries, length, hidden, m3u8threadnum, ordernum, is_torrent, is_sequential, file_priorities, file_progress, new_trackers, torrent_down_limit, torrent_up_limit, torrent_seeders, torrent_leechers, torrent_finished, new_torrent, info_hash, use_referer, referer_orig, use_db_resume, cookies, thread_count_user, original_name, content_encoding, move_file, active_time, version, moved, dir_is_folder, script_id, script_download_id, system_download, system_download_id, flags) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{downloadInfo.getUUID().toUpperCase(Locale.ROOT), downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getName(), Integer.valueOf(downloadInfo.getThreadnum()), Integer.valueOf(downloadInfo.getState(true)), downloadInfo.getUser(), d43.m4437(downloadInfo.getPass()), Integer.valueOf(downloadInfo.getType()), Integer.valueOf(downloadInfo.getResume().getValue()), Long.valueOf(downloadInfo.getAddedOn()), Long.valueOf(downloadInfo.getCompletedOn()), Integer.valueOf(downloadInfo.isScheduled() ? 1 : 0), Integer.valueOf(downloadInfo.getDownLimitReal()), Integer.valueOf(downloadInfo.isWifiOnly() ? 1 : 0), Integer.valueOf(downloadInfo.isProxy() ? 1 : 0), Integer.valueOf(downloadInfo.isRetry() ? 1 : 0), Integer.valueOf(downloadInfo.isAdvanceDownloadMethod() ? 1 : 0), Integer.valueOf(downloadInfo.getLinkType()), Integer.valueOf(downloadInfo.getSpecialType()), Integer.valueOf(downloadInfo.isConversionNeeded() ? 1 : 0), Double.valueOf(downloadInfo.getRuntime()), Integer.valueOf(downloadInfo.isUseUuidForPartsName() ? 1 : 0), downloadInfo.getUserAgent(), 0, downloadInfo.getReferer(), downloadInfo.getContentType(), Integer.valueOf(downloadInfo.getMaxRetries()), Long.valueOf(downloadInfo.getLength()), Integer.valueOf(downloadInfo.isHidden() ? 1 : 0), Integer.valueOf(downloadInfo.getM3u8Threadnum()), Integer.valueOf(downloadInfo.getOrderNum()), 1, Integer.valueOf(torrent2.isSequential() ? 1 : 0), torrent2.getFilePrioritiesText(), torrent2.getFileProgressText(), torrent2.getNewTrackersText(), Integer.valueOf(downloadInfo.getDownLimitReal()), Integer.valueOf(downloadInfo.getUpLimitReal()), Long.valueOf(torrent2.getSeeders()), Long.valueOf(torrent2.getLeechers()), Long.valueOf(downloadInfo.getFinished()), Integer.valueOf(torrent2.isNewTorrent() ? 1 : 0), torrent2.getHash(), Integer.valueOf(downloadInfo.getUseReferer()), downloadInfo.getRefererOriginal(), Integer.valueOf(downloadInfo.isUseDBResume() ? 1 : 0), downloadInfo.getCookies(), Integer.valueOf(downloadInfo.getThreadCountUser()), downloadInfo.getNameOrig(), downloadInfo.getContentEncoding(), Integer.valueOf(downloadInfo.isMoveFile() ? 1 : 0), Long.valueOf(downloadInfo.getActiveTimeForSave()), Integer.valueOf(downloadInfo.getVersion()), Integer.valueOf(downloadInfo.isMoved() ? 1 : 0), Integer.valueOf(downloadInfo.isDirIsFolder() ? 1 : 0), downloadInfo.getScriptId(), downloadInfo.getScriptDownloadId(), Integer.valueOf(downloadInfo.isSystemDownload() ? 1 : 0), Long.valueOf(downloadInfo.getSystemDownloadId()), Integer.valueOf(downloadInfo.getFlags())});
            } else {
                str = "com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED";
                writableDatabase2.execSQL("insert into downloads(tag, uri, path, name, threadnum, state, user, pass, type, resume, addedon, completedon, scheduled, speedlimit, wifionly, proxy, retry, advance_download_method, link_type, special_type, conversion_needed, runtime, use_uuid4_parts, useragent, usesaf, referer, contenttype, maxretries, length, hidden, m3u8threadnum, ordernum, use_referer, referer_orig, use_db_resume, cookies, thread_count_user, original_name, content_encoding, move_file, active_time, audio_uri, is_m3u8, is_m3u8_encrypted, is_split_type, part_count, m3u8_percent_completeion, version, torrent_finished, thread_percents, ffmpeg_concat_required, identifier, ffmpeg_concat_required_audio, ffmpeg_concat_required_video, additional_headers, m3u8_key_req, initial_url, secure_uri, additional_fields, moved, dir_is_folder, script_id, script_download_id, system_download, system_download_id, flags) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{downloadInfo.getUUID().toUpperCase(Locale.ROOT), downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getName(), Integer.valueOf(downloadInfo.getThreadnum()), Integer.valueOf(downloadInfo.getState(true)), downloadInfo.getUser(), d43.m4437(downloadInfo.getPass()), Integer.valueOf(downloadInfo.getType()), Integer.valueOf(downloadInfo.getResume().getValue()), Long.valueOf(downloadInfo.getAddedOn()), Long.valueOf(downloadInfo.getCompletedOn()), Integer.valueOf(downloadInfo.isScheduled() ? 1 : 0), Integer.valueOf(downloadInfo.getDownLimitReal()), Integer.valueOf(downloadInfo.isWifiOnly() ? 1 : 0), Integer.valueOf(downloadInfo.isProxy() ? 1 : 0), Integer.valueOf(downloadInfo.isRetry() ? 1 : 0), Integer.valueOf(downloadInfo.isAdvanceDownloadMethod() ? 1 : 0), Integer.valueOf(downloadInfo.getLinkType()), Integer.valueOf(downloadInfo.getSpecialType()), Integer.valueOf(downloadInfo.isConversionNeeded() ? 1 : 0), Double.valueOf(downloadInfo.getRuntime()), Integer.valueOf(downloadInfo.isUseUuidForPartsName() ? 1 : 0), downloadInfo.getUserAgent(), 0, downloadInfo.getReferer(), downloadInfo.getContentType(), Integer.valueOf(downloadInfo.getMaxRetries()), Long.valueOf(downloadInfo.getLength()), Integer.valueOf(downloadInfo.isHidden() ? 1 : 0), Integer.valueOf(downloadInfo.getM3u8Threadnum()), Integer.valueOf(downloadInfo.getOrderNum()), Integer.valueOf(downloadInfo.getUseReferer()), downloadInfo.getRefererOriginal(), Integer.valueOf(downloadInfo.isUseDBResume() ? 1 : 0), downloadInfo.getCookies(), Integer.valueOf(downloadInfo.getThreadCountUser()), downloadInfo.getNameOrig(), downloadInfo.getContentEncoding(), Integer.valueOf(downloadInfo.isMoveFile() ? 1 : 0), Long.valueOf(downloadInfo.getActiveTimeForSave()), downloadInfo.getAudioUri(), Integer.valueOf(downloadInfo.isM3u8() ? 1 : 0), Integer.valueOf(downloadInfo.isM3u8EncryptedStream() ? 1 : 0), Integer.valueOf(downloadInfo.isSplitFileType() ? 1 : 0), Integer.valueOf(downloadInfo.getTotalPartsCountOrThreadCountForSave()), Integer.valueOf(downloadInfo.getTotalPartsFinishedUpToDate()), Integer.valueOf(downloadInfo.getVersion()), Long.valueOf(downloadInfo.getFinished()), downloadInfo.getPercentsStr(), Integer.valueOf(downloadInfo.isfFmpegConcatRequired() ? 1 : 0), downloadInfo.getIdentifier(), Integer.valueOf(downloadInfo.isfFmpegConcatRequiredForAudio() ? 1 : 0), Integer.valueOf(downloadInfo.isfFmpegConcatRequiredForVideo() ? 1 : 0), downloadInfo.getAdditionalHeaders(), Integer.valueOf(downloadInfo.isM3u8DecryptionKeyRequired() ? 1 : 0), downloadInfo.getInitialUrl(), Integer.valueOf(downloadInfo.isSecureUri() ? 1 : 0), downloadInfo.getAdditionalFields(), Integer.valueOf(downloadInfo.isMoved() ? 1 : 0), Integer.valueOf(downloadInfo.isDirIsFolder() ? 1 : 0), downloadInfo.getScriptId(), downloadInfo.getScriptDownloadId(), Integer.valueOf(downloadInfo.isSystemDownload() ? 1 : 0), Long.valueOf(downloadInfo.getSystemDownloadId()), Integer.valueOf(downloadInfo.getFlags())});
            }
            downloadInfo.setId(m7706(downloadInfo.getUUID()));
            if (z2) {
                context = d43.f4112;
                intent = new Intent(str);
            }
        }
        z3 = true;
        return z3;
        context.sendBroadcast(intent);
        z3 = true;
        return z3;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public SQLiteDatabase m7728() {
        return ((cz) this.f10826).getReadableDatabase();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x072d, code lost:
    
        if (r5.value() == 0) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0651, code lost:
    
        if (r4.getSpecialType() <= 0) goto L208;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x082a A[Catch: Exception -> 0x0876, all -> 0x090e, TryCatch #4 {Exception -> 0x0876, blocks: (B:202:0x0671, B:205:0x0686, B:208:0x06d3, B:210:0x070d, B:212:0x071c, B:214:0x0730, B:216:0x0756, B:218:0x0765, B:219:0x079f, B:222:0x07a7, B:224:0x07aa, B:226:0x07b3, B:228:0x07b6, B:229:0x07bb, B:231:0x07b9, B:236:0x07da, B:238:0x07e7, B:241:0x081f, B:243:0x082a, B:244:0x0849, B:246:0x0853, B:247:0x0861, B:248:0x07fc, B:250:0x080b), top: B:201:0x0671, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0853 A[Catch: Exception -> 0x0876, all -> 0x090e, TryCatch #4 {Exception -> 0x0876, blocks: (B:202:0x0671, B:205:0x0686, B:208:0x06d3, B:210:0x070d, B:212:0x071c, B:214:0x0730, B:216:0x0756, B:218:0x0765, B:219:0x079f, B:222:0x07a7, B:224:0x07aa, B:226:0x07b3, B:228:0x07b6, B:229:0x07bb, B:231:0x07b9, B:236:0x07da, B:238:0x07e7, B:241:0x081f, B:243:0x082a, B:244:0x0849, B:246:0x0853, B:247:0x0861, B:248:0x07fc, B:250:0x080b), top: B:201:0x0671, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0907 A[Catch: all -> 0x090e, TRY_LEAVE, TryCatch #5 {all -> 0x090e, blocks: (B:132:0x0518, B:134:0x051e, B:136:0x0526, B:139:0x0531, B:141:0x0545, B:144:0x0553, B:145:0x0569, B:146:0x05ab, B:148:0x05b1, B:150:0x05bb, B:151:0x05bf, B:153:0x05c5, B:155:0x05cb, B:161:0x056e, B:163:0x0587, B:166:0x059b, B:168:0x05d3, B:170:0x05e0, B:171:0x05e7, B:173:0x05ef, B:178:0x060a, B:180:0x0611, B:183:0x0619, B:185:0x061f, B:187:0x0624, B:189:0x062a, B:191:0x0630, B:193:0x0637, B:196:0x0653, B:197:0x065e, B:199:0x066b, B:202:0x0671, B:205:0x0686, B:208:0x06d3, B:210:0x070d, B:212:0x071c, B:214:0x0730, B:216:0x0756, B:218:0x0765, B:219:0x079f, B:222:0x07a7, B:224:0x07aa, B:226:0x07b3, B:228:0x07b6, B:229:0x07bb, B:231:0x07b9, B:236:0x07da, B:238:0x07e7, B:241:0x081f, B:243:0x082a, B:244:0x0849, B:246:0x0853, B:247:0x0861, B:248:0x07fc, B:250:0x080b, B:258:0x0877, B:259:0x088e, B:262:0x089e, B:265:0x08b0, B:268:0x08c2, B:271:0x08ef, B:273:0x0907, B:282:0x063e, B:283:0x05fd, B:289:0x0642, B:291:0x064d), top: B:131:0x0518, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x090a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x08ee  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x089d  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList m7729(Context context) {
        HashMap hashMap;
        Cursor cursor;
        Cursor rawQuery;
        long j;
        boolean z;
        Torrent torrent;
        add_torrent_params add_torrent_paramsVar;
        add_torrent_params add_torrent_paramsVar2;
        Tracker[] trackerArr;
        byte[] m7038;
        long j2;
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase m7728 = m7728();
            HashMap hashMap2 = new HashMap();
            HashSet hashSet = new HashSet();
            Cursor rawQuery2 = m7728.rawQuery("select tag from downloads where scheduled = 1", null);
            HashMap hashMap3 = new HashMap();
            ?? r7 = 0;
            int i2 = 0;
            while (rawQuery2.moveToNext()) {
                Set set = (Set) hashMap3.get(Integer.valueOf(i2));
                if (set != null) {
                    if (set.size() > 99) {
                        i2++;
                    } else {
                        set.add(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
                    }
                }
                set = new HashSet();
                hashMap3.put(Integer.valueOf(i2), set);
                set.add(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
            }
            try {
                for (Set set2 : hashMap3.values()) {
                    try {
                        rawQuery2 = m7728.rawQuery("select id, tag, uri, split_file_type, finished, length, m3u8key from threads where " + d43.m4487(set2.size(), "tag"), (String[]) set2.toArray(new String[0]));
                        while (rawQuery2.moveToNext()) {
                            ThreadInfo threadInfo = new ThreadInfo();
                            threadInfo.m2643(rawQuery2.getInt(rawQuery2.getColumnIndex("id")));
                            threadInfo.m2644(rawQuery2.getString(rawQuery2.getColumnIndex("tag")));
                            if (!hashSet.contains(threadInfo.m2654())) {
                                threadInfo.m2662(rawQuery2.getString(rawQuery2.getColumnIndex("uri")));
                                if (!TextUtils.isEmpty(threadInfo.m2646())) {
                                    hashSet.add(threadInfo.m2654());
                                }
                            }
                            threadInfo.m2661(rawQuery2.getInt(rawQuery2.getColumnIndex("split_file_type")));
                            threadInfo.f1787 = rawQuery2.getLong(rawQuery2.getColumnIndex("finished"));
                            threadInfo.m2663(rawQuery2.getLong(rawQuery2.getColumnIndex("length")));
                            try {
                                threadInfo.f1797 = rawQuery2.getString(rawQuery2.getColumnIndex("m3u8key"));
                            } catch (Throwable unused) {
                            }
                            List list = (List) hashMap2.get(threadInfo.m2654());
                            if (list == null) {
                                list = new ArrayList();
                                hashMap2.put(threadInfo.m2654(), list);
                            }
                            list.add(threadInfo);
                        }
                        d43.m4385(rawQuery2);
                    } finally {
                    }
                }
                hashMap3.clear();
                hashSet.clear();
                try {
                    rawQuery = m7728.rawQuery("select * from downloads where scheduled = 1 order by addedon desc", null);
                } catch (Throwable th) {
                    th = th;
                    hashMap = hashMap2;
                    cursor = null;
                }
                while (rawQuery.moveToNext()) {
                    try {
                        DownloadInfo downloadInfo = new DownloadInfo();
                        downloadInfo.setId(rawQuery.getInt(rawQuery.getColumnIndex("_id")));
                        downloadInfo.setState(rawQuery.getInt(rawQuery.getColumnIndex("state")));
                        downloadInfo.setOriginalState(downloadInfo.getState());
                        downloadInfo.setKey(rawQuery.getString(rawQuery.getColumnIndex("tag")));
                        downloadInfo.setUri(rawQuery.getString(rawQuery.getColumnIndex("uri")));
                        downloadInfo.setDir(rawQuery.getString(rawQuery.getColumnIndex("path")));
                        downloadInfo.setName(rawQuery.getString(rawQuery.getColumnIndex("name")));
                        downloadInfo.setThreadnum(rawQuery.getInt(rawQuery.getColumnIndex("threadnum")), r7);
                        downloadInfo.setResume(rawQuery.getInt(rawQuery.getColumnIndex("resume")));
                        downloadInfo.setAcceptRanges(downloadInfo.getResume() == Resume.YES ? true : r7);
                        downloadInfo.setCredentials(rawQuery.getString(rawQuery.getColumnIndex("user")), d43.m4413(rawQuery.getString(rawQuery.getColumnIndex("pass"))));
                        downloadInfo.setType(rawQuery.getInt(rawQuery.getColumnIndex("type")));
                        downloadInfo.setAddedOn(rawQuery.getString(rawQuery.getColumnIndex("addedon")));
                        downloadInfo.setCompletedOn(rawQuery.getString(rawQuery.getColumnIndex("completedon")));
                        downloadInfo.setScheduled(rawQuery.getInt(rawQuery.getColumnIndex("scheduled")) == 1 ? true : r7);
                        downloadInfo.setDownLimit(rawQuery.getInt(rawQuery.getColumnIndex("speedlimit")));
                        downloadInfo.setUpLimit(rawQuery.getInt(rawQuery.getColumnIndex("torrent_up_limit")));
                        downloadInfo.setWifiOnly(rawQuery.getInt(rawQuery.getColumnIndex("wifionly")) == 1 ? true : r7);
                        downloadInfo.setProxy(rawQuery.getInt(rawQuery.getColumnIndex("proxy")) == 1 ? true : r7);
                        downloadInfo.setRetry(rawQuery.getInt(rawQuery.getColumnIndex("retry")) == 1 ? true : r7);
                        downloadInfo.setUserAgent(rawQuery.getString(rawQuery.getColumnIndex("useragent")));
                        downloadInfo.setReferer(rawQuery.getString(rawQuery.getColumnIndex("referer")));
                        downloadInfo.setContentType(rawQuery.getString(rawQuery.getColumnIndex("contenttype")));
                        downloadInfo.setMaxRetries(rawQuery.getInt(rawQuery.getColumnIndex("maxretries")));
                        downloadInfo.setHidden(rawQuery.getInt(rawQuery.getColumnIndex("hidden")) == 1 ? true : r7);
                        downloadInfo.setM3u8Threadnum(rawQuery.getInt(rawQuery.getColumnIndex("m3u8threadnum")));
                        downloadInfo.setOrderNum(rawQuery.getInt(rawQuery.getColumnIndex("ordernum")));
                        downloadInfo.setUseReferer(rawQuery.getInt(rawQuery.getColumnIndex("use_referer")));
                        downloadInfo.setUseDBResume(rawQuery.getInt(rawQuery.getColumnIndex("use_db_resume")) == 1 ? true : r7);
                        downloadInfo.setThreadCountUser(rawQuery.getInt(rawQuery.getColumnIndex("thread_count_user")));
                        downloadInfo.setNameOrig(rawQuery.getString(rawQuery.getColumnIndex("original_name")));
                        downloadInfo.setOldPartsType(rawQuery.getInt(rawQuery.getColumnIndex("old_parts_type")) == 1 ? true : r7);
                        downloadInfo.setOldM3u8Type(rawQuery.getInt(rawQuery.getColumnIndex("old_m3u8_type")) == 1 ? true : r7);
                        downloadInfo.setHasNoAudio(rawQuery.getInt(rawQuery.getColumnIndex("has_no_audio")) == 1 ? true : r7);
                        downloadInfo.setAdvanceDownloadMethod(rawQuery.getInt(rawQuery.getColumnIndex("advance_download_method")) == 1 ? true : r7);
                        downloadInfo.setLinkType(rawQuery.getInt(rawQuery.getColumnIndex("link_type")));
                        downloadInfo.setSpecialType(rawQuery.getInt(rawQuery.getColumnIndex("special_type")));
                        downloadInfo.setUseUuidForPartsName(rawQuery.getInt(rawQuery.getColumnIndex("use_uuid4_parts")) == 1 ? true : r7);
                        downloadInfo.setConversionNeeded(rawQuery.getInt(rawQuery.getColumnIndex("conversion_needed")) == 1 ? true : r7);
                        downloadInfo.setRuntime(rawQuery.getDouble(rawQuery.getColumnIndex("runtime")));
                        downloadInfo.setCookies(rawQuery.getString(rawQuery.getColumnIndex("cookies")));
                        downloadInfo.setRefererOriginal(rawQuery.getString(rawQuery.getColumnIndex("referer_orig")));
                        downloadInfo.setContentEncoding(rawQuery.getString(rawQuery.getColumnIndex("content_encoding")));
                        downloadInfo.setActiveTime(rawQuery.getLong(rawQuery.getColumnIndex("active_time")));
                        downloadInfo.setAudioUri(rawQuery.getString(rawQuery.getColumnIndex("audio_uri")));
                        downloadInfo.setM3u8(rawQuery.getInt(rawQuery.getColumnIndex("is_m3u8")) == 1 ? true : r7);
                        downloadInfo.setM3u8EncryptedStream(rawQuery.getInt(rawQuery.getColumnIndex("is_m3u8_encrypted")) == 1 ? true : r7);
                        downloadInfo.setSplitFileType(rawQuery.getInt(rawQuery.getColumnIndex("is_split_type")) == 1 ? true : r7);
                        downloadInfo.setTotalPartsCount(rawQuery.getInt(rawQuery.getColumnIndex("part_count")));
                        downloadInfo.setTotalPartsFinished(rawQuery.getInt(rawQuery.getColumnIndex("m3u8_percent_completeion")));
                        downloadInfo.setVersion(rawQuery.getInt(rawQuery.getColumnIndex("version")));
                        downloadInfo.setfFmpegConcatRequired(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required")) == 1 ? true : r7);
                        downloadInfo.setIdentifier(rawQuery.getString(rawQuery.getColumnIndex("identifier")));
                        downloadInfo.setfFmpegConcatRequiredForAudio(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required_audio")) == 1 ? true : r7);
                        downloadInfo.setfFmpegConcatRequiredForVideo(rawQuery.getInt(rawQuery.getColumnIndex("ffmpeg_concat_required_video")) == 1 ? true : r7);
                        downloadInfo.setAdditionalHeaders(rawQuery.getString(rawQuery.getColumnIndex("additional_headers")));
                        downloadInfo.setM3u8DecryptionKeyRequired(rawQuery.getInt(rawQuery.getColumnIndex("m3u8_key_req")) == 1 ? true : r7);
                        downloadInfo.setInitialUrl(rawQuery.getString(rawQuery.getColumnIndex("initial_url")));
                        downloadInfo.setSecureUri(rawQuery.getInt(rawQuery.getColumnIndex("secure_uri")) == 1 ? true : r7);
                        downloadInfo.setAdditionalFields(rawQuery.getString(rawQuery.getColumnIndex("additional_fields")));
                        downloadInfo.setFlags(rawQuery.getInt(rawQuery.getColumnIndex("flags")));
                        if (downloadInfo.isDecryptStateAny()) {
                            downloadInfo.setState(171);
                        } else if (downloadInfo.isMergeStateAny(true, r7)) {
                            downloadInfo.setState(145);
                        } else if (downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading()) {
                            downloadInfo.setState(r7);
                        }
                        List<ThreadInfo> list2 = (List) hashMap2.get(downloadInfo.getUUID());
                        if (list2 == null || list2.isEmpty()) {
                            hashMap = hashMap2;
                            j = 0;
                            if (downloadInfo.getLinkType() != 1) {
                            }
                            if (rawQuery.getInt(rawQuery.getColumnIndex("is_torrent")) == 1 && d43.m4365()) {
                                try {
                                    torrent = new Torrent();
                                    torrent.setNewTorrent(rawQuery.getInt(rawQuery.getColumnIndex("new_torrent")) != 1);
                                    torrent.setHash(rawQuery.getString(rawQuery.getColumnIndex("info_hash")));
                                    downloadInfo.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                                    downloadInfo.setFinished(rawQuery.getLong(rawQuery.getColumnIndex("torrent_finished")));
                                    downloadInfo.setThreadnum(1, true);
                                    downloadInfo.setResume(true);
                                    downloadInfo.setAcceptRanges(true);
                                    downloadInfo.setMaxRetries(0);
                                    downloadInfo.setRetry(true);
                                    downloadInfo.setType(8);
                                    torrent.setSequential(rawQuery.getInt(rawQuery.getColumnIndex("is_sequential")) != 1);
                                    long j3 = j;
                                    torrent.setDownSpeed(j3);
                                    torrent.setUpSpeed(j3);
                                    torrent.setAvailability(0.0d);
                                    torrent.setDownloadingMetadata(false);
                                    torrent.setSeeders(rawQuery.getInt(rawQuery.getColumnIndex("torrent_seeders")));
                                    torrent.setLeechers(rawQuery.getInt(rawQuery.getColumnIndex("torrent_leechers")));
                                    if (!d43.m4749(torrent.getResumeFile()) && (m7038 = new lx0(torrent.getResumeFile()).m7038()) != null) {
                                        error_code error_codeVar = new error_code();
                                        add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar);
                                    }
                                    add_torrent_paramsVar = null;
                                    Priority[] m4594 = d43.m4594(rawQuery.getString(rawQuery.getColumnIndex("file_priorities")));
                                    long[] m4592 = d43.m4592(rawQuery.getString(rawQuery.getColumnIndex("file_progress")));
                                    if (d43.m4749(torrent.getTorrentFile()) && new File(torrent.getTorrentFile()).exists()) {
                                        TorrentInfo torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                                        torrent.setComment(torrentInfo.comment());
                                        torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                                        torrent.setTotalPieces(torrentInfo.numPieces());
                                        torrent.setPieceSize(torrentInfo.pieceLength());
                                        TorrentFile[] torrentFileArr = new TorrentFile[torrentInfo.numFiles()];
                                        FileStorage files = torrentInfo.files();
                                        int i3 = 0;
                                        while (i3 < torrentInfo.numFiles()) {
                                            int i4 = i3;
                                            torrentFileArr[i4] = new TorrentFile(i4, files.fileName(i3), files.filePath(i3), (m4592 == null || i3 >= m4592.length) ? 0L : m4592[i3], files.fileSize(i3), (m4594 == null || i3 >= m4594.length) ? Priority.NORMAL : m4594[i3]);
                                            i3 = i4 + 1;
                                        }
                                        if (add_torrent_paramsVar != null) {
                                            string_vector string_vectorVar = add_torrent_paramsVar.get_trackers();
                                            int size = string_vectorVar.size();
                                            trackerArr = new Tracker[size];
                                            int i5 = 0;
                                            while (i5 < size) {
                                                trackerArr[i5] = new Tracker(string_vectorVar.get(i5), 3, "");
                                                i5++;
                                                add_torrent_paramsVar = add_torrent_paramsVar;
                                            }
                                            add_torrent_paramsVar2 = add_torrent_paramsVar;
                                        } else {
                                            add_torrent_paramsVar2 = add_torrent_paramsVar;
                                            ArrayList<AnnounceEntry> trackers = torrentInfo.trackers();
                                            int size2 = trackers.size();
                                            trackerArr = new Tracker[size2];
                                            for (int i6 = 0; i6 < size2; i6++) {
                                                trackerArr[i6] = new Tracker(trackers.get(i6).url(), 3, "");
                                            }
                                        }
                                        torrent.setFiles(torrentFileArr);
                                        torrent.setTrackers(trackerArr);
                                    } else {
                                        add_torrent_paramsVar2 = add_torrent_paramsVar;
                                    }
                                    if (add_torrent_paramsVar2 != null) {
                                        torrent.setUploaded(add_torrent_paramsVar2.getTotal_uploaded());
                                        torrent.setActiveTime(add_torrent_paramsVar2.getActive_time());
                                        torrent.setSeedingTime(add_torrent_paramsVar2.getSeeding_time());
                                        torrent.setDownloadedPieces(z41.m10292(add_torrent_paramsVar2));
                                    }
                                    if (downloadInfo.getFinished() > 0) {
                                        torrent.setShareRatio(torrent.getUploaded() / downloadInfo.getFinished());
                                    }
                                    torrent.setNewTrackers(d43.m4591(rawQuery.getString(rawQuery.getColumnIndex("new_trackers"))));
                                    downloadInfo.setTorrent(torrent);
                                } catch (Exception e) {
                                    z = false;
                                    d43.m4429(e.getMessage(), e.toString());
                                }
                            }
                            z = false;
                            downloadInfo.setMoveFile(rawQuery.getInt(rawQuery.getColumnIndex("move_file")) != 1 ? true : z ? 1 : 0);
                            downloadInfo.setMoved(rawQuery.getInt(rawQuery.getColumnIndex("moved")) != 1 ? true : z ? 1 : 0);
                            downloadInfo.setDirIsFolder(rawQuery.getInt(rawQuery.getColumnIndex("dir_is_folder")) != 1 ? true : z ? 1 : 0);
                            downloadInfo.setScriptId(rawQuery.getString(rawQuery.getColumnIndex("script_id")));
                            downloadInfo.setScriptDownloadId(rawQuery.getString(rawQuery.getColumnIndex("script_download_id")));
                            downloadInfo.setSystemDownload(rawQuery.getInt(rawQuery.getColumnIndex("system_download")) != 1 ? true : z ? 1 : 0);
                            downloadInfo.setSystemDownloadId(rawQuery.getLong(rawQuery.getColumnIndex("system_download_id")));
                            if (!downloadInfo.isSchedulable(context)) {
                                arrayList.add(downloadInfo);
                            }
                            hashMap2 = hashMap;
                            r7 = z;
                        } else {
                            TreeMap treeMap = new TreeMap();
                            hashMap = hashMap2;
                            int i7 = r7;
                            int i8 = i7;
                            boolean z2 = i8;
                            long j4 = 0;
                            long j5 = 0;
                            j = 0;
                            for (ThreadInfo threadInfo2 : list2) {
                                try {
                                    boolean z3 = z2;
                                    if (z2 == 0) {
                                        z3 = z2;
                                        if (!d43.m4749(threadInfo2.m2646())) {
                                            z3 = true;
                                        }
                                    }
                                    j5 += threadInfo2.m2658();
                                    long m2655 = j4 + threadInfo2.m2655();
                                    if (threadInfo2.m2655() <= 0) {
                                        j2 = m2655;
                                        if (!z3) {
                                            treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(0.0f));
                                        }
                                    } else if (threadInfo2.m2658() >= threadInfo2.m2655()) {
                                        if (z3) {
                                            j2 = m2655;
                                        } else {
                                            j2 = m2655;
                                            treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(1.0f));
                                        }
                                        i8++;
                                        i7 += 100;
                                    } else {
                                        j2 = m2655;
                                        float m2658 = ((float) threadInfo2.m2658()) / ((float) threadInfo2.m2655());
                                        i7 = (int) ((100.0f * m2658) + i7);
                                        if (!z3) {
                                            treeMap.put(Integer.valueOf(threadInfo2.m2651()), Float.valueOf(m2658));
                                        }
                                    }
                                    if (!downloadInfo.isM3u8EncryptedStream() && !d43.m4749(threadInfo2.m2653())) {
                                        downloadInfo.setM3u8EncryptedStream(true);
                                    }
                                    if (threadInfo2.m2648() > 0 && !downloadInfo.isSplitFileType()) {
                                        downloadInfo.setSplitFileType(true);
                                    }
                                    j4 = j2;
                                    z2 = z3;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            downloadInfo.setThreadCount(list2.size());
                            if (downloadInfo.getThreadCount() <= 0) {
                                downloadInfo.setThreadCount(downloadInfo.getThreadnum());
                            }
                            downloadInfo.setFinished(j5);
                            downloadInfo.setM3u8(z2);
                            if (z2 != 0) {
                                downloadInfo.setTotalPartsCount(list2.size());
                                downloadInfo.setTotalPartsFinished(i8);
                                downloadInfo.setM3u8PartsStatus(i7);
                            } else {
                                downloadInfo.setPercents(treeMap);
                            }
                            if (j4 > 0 && j5 >= j4 && !downloadInfo.isMergeStateAny(true, true) && !downloadInfo.isMovingOrDecrypting() && z2 == 0 && !downloadInfo.isAudioVideo()) {
                                downloadInfo.setState(105);
                            }
                            if (z2 == 0 || downloadInfo.getState() == 105 || downloadInfo.isMovingOrDecrypting() || downloadInfo.isMergeStateAny(true, true)) {
                                downloadInfo.setLength(j4);
                            } else if (downloadInfo.isMpd()) {
                                downloadInfo.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                            }
                            if (rawQuery.getInt(rawQuery.getColumnIndex("is_torrent")) == 1) {
                                torrent = new Torrent();
                                torrent.setNewTorrent(rawQuery.getInt(rawQuery.getColumnIndex("new_torrent")) != 1);
                                torrent.setHash(rawQuery.getString(rawQuery.getColumnIndex("info_hash")));
                                downloadInfo.setLength(rawQuery.getLong(rawQuery.getColumnIndex("length")));
                                downloadInfo.setFinished(rawQuery.getLong(rawQuery.getColumnIndex("torrent_finished")));
                                downloadInfo.setThreadnum(1, true);
                                downloadInfo.setResume(true);
                                downloadInfo.setAcceptRanges(true);
                                downloadInfo.setMaxRetries(0);
                                downloadInfo.setRetry(true);
                                downloadInfo.setType(8);
                                torrent.setSequential(rawQuery.getInt(rawQuery.getColumnIndex("is_sequential")) != 1);
                                long j32 = j;
                                torrent.setDownSpeed(j32);
                                torrent.setUpSpeed(j32);
                                torrent.setAvailability(0.0d);
                                torrent.setDownloadingMetadata(false);
                                torrent.setSeeders(rawQuery.getInt(rawQuery.getColumnIndex("torrent_seeders")));
                                torrent.setLeechers(rawQuery.getInt(rawQuery.getColumnIndex("torrent_leechers")));
                                if (!d43.m4749(torrent.getResumeFile())) {
                                    error_code error_codeVar2 = new error_code();
                                    add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar2);
                                }
                                add_torrent_paramsVar = null;
                                Priority[] m45942 = d43.m4594(rawQuery.getString(rawQuery.getColumnIndex("file_priorities")));
                                long[] m45922 = d43.m4592(rawQuery.getString(rawQuery.getColumnIndex("file_progress")));
                                if (d43.m4749(torrent.getTorrentFile())) {
                                }
                                add_torrent_paramsVar2 = add_torrent_paramsVar;
                                if (add_torrent_paramsVar2 != null) {
                                }
                                if (downloadInfo.getFinished() > 0) {
                                }
                                torrent.setNewTrackers(d43.m4591(rawQuery.getString(rawQuery.getColumnIndex("new_trackers"))));
                                downloadInfo.setTorrent(torrent);
                            }
                            z = false;
                            downloadInfo.setMoveFile(rawQuery.getInt(rawQuery.getColumnIndex("move_file")) != 1 ? true : z ? 1 : 0);
                            downloadInfo.setMoved(rawQuery.getInt(rawQuery.getColumnIndex("moved")) != 1 ? true : z ? 1 : 0);
                            downloadInfo.setDirIsFolder(rawQuery.getInt(rawQuery.getColumnIndex("dir_is_folder")) != 1 ? true : z ? 1 : 0);
                            downloadInfo.setScriptId(rawQuery.getString(rawQuery.getColumnIndex("script_id")));
                            downloadInfo.setScriptDownloadId(rawQuery.getString(rawQuery.getColumnIndex("script_download_id")));
                            downloadInfo.setSystemDownload(rawQuery.getInt(rawQuery.getColumnIndex("system_download")) != 1 ? true : z ? 1 : 0);
                            downloadInfo.setSystemDownloadId(rawQuery.getLong(rawQuery.getColumnIndex("system_download_id")));
                            if (!downloadInfo.isSchedulable(context)) {
                            }
                            hashMap2 = hashMap;
                            r7 = z;
                        }
                        th = th2;
                    } catch (Throwable th3) {
                        th = th3;
                        hashMap = hashMap2;
                    }
                    cursor = rawQuery;
                    d43.m4385(cursor);
                    hashMap.clear();
                    throw th;
                }
                HashMap hashMap4 = hashMap2;
                d43.m4385(rawQuery);
                hashMap4.clear();
            } catch (Throwable th4) {
                hashMap3.clear();
                hashSet.clear();
                throw th4;
            }
        } catch (Exception unused2) {
        }
        return arrayList;
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public void m7730(String str, DownloadInfo downloadInfo, List list) {
        boolean z;
        String str2;
        try {
            SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (writableDatabase.inTransaction()) {
                z = false;
            } else {
                writableDatabase.beginTransaction();
                z = true;
            }
            Cursor cursor = null;
            r1 = null;
            String str3 = null;
            try {
                Cursor rawQuery = writableDatabase.rawQuery("select audio_uri from downloads where upper(tag) = ? and link_type = ? limit 1", new String[]{upperCase, String.valueOf(3)});
                try {
                    if (rawQuery.moveToFirst()) {
                        str3 = rawQuery.isNull(0) ? "" : rawQuery.getString(0);
                    }
                } catch (Throwable unused) {
                }
                str2 = str3;
                cursor = rawQuery;
            } catch (Throwable unused2) {
                str2 = null;
            }
            try {
                d43.m4385(cursor);
                writableDatabase.execSQL("update downloads set uri = ?, audio_uri = ?, cookies = ?, additional_headers = ?, initial_url = ? where upper(tag) = ?", new Object[]{downloadInfo.getUri(), str2 != null ? str2 : downloadInfo.getAudioUri(), downloadInfo.getCookies(), downloadInfo.getAdditionalHeaders(), downloadInfo.getInitialUrl(), upperCase});
                if (str2 == null && list != null && list.size() > 0) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ThreadInfo threadInfo = (ThreadInfo) it.next();
                        writableDatabase.execSQL("update threads set uri = ?, uri_resoluted = ? where upper(tag) = ? and id = ?", new Object[]{threadInfo.m2646(), threadInfo.m2650(), upperCase, Integer.valueOf(threadInfo.f1790)});
                    }
                }
                if (z) {
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                }
            } finally {
            }
        } catch (Exception unused3) {
        }
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public void m7731(long j, long j2, String str, int i2) {
        try {
            SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
            Long valueOf = Long.valueOf(j);
            Locale locale = Locale.ROOT;
            writableDatabase.execSQL("update threads set finished = ? where upper(tag) = ? and id = ? ", new Object[]{valueOf, str.toUpperCase(locale), Integer.valueOf(i2)});
            if (j2 > 0) {
                writableDatabase.execSQL("update downloads set active_time = ? where upper(tag) = ?", new Object[]{Long.valueOf(j2), str.toUpperCase(locale)});
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public void m7732(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            try {
                SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
                String str = "?";
                if (downloadInfo.isTorrent() && d43.f4106.get()) {
                    Torrent torrent = downloadInfo.getTorrent();
                    StringBuilder sb = new StringBuilder("update downloads set uri = ?, path = ?, name = ?, state = ");
                    int state = downloadInfo.getState(true);
                    if (state != 113 && state != 107) {
                        str = "case when state = 113 then state else ? end";
                    }
                    sb.append(str);
                    sb.append(", user = ?, pass = ?, type = ?, resume = ?, addedon = case when length(addedon) > 1 then addedon else ? end, completedon = case when length(completedon) > 1 then completedon else ? end, scheduled = ?, speedlimit = ?, wifionly = ?, proxy = ?, retry = ?, advance_download_method = ?, link_type = ?, special_type = ?, conversion_needed = ?, runtime = ?, use_uuid4_parts = ?, useragent = ?, usesaf = ?, referer = ?, contenttype = ?, maxretries = ?, threadnum = ?, length = ?, hidden = ?, m3u8threadnum = ?, ordernum = ?, is_torrent = ?, is_sequential = ?, file_priorities = ?, file_progress = ?, new_trackers = ?, torrent_down_limit = ?, torrent_up_limit = ?, torrent_seeders = ?, torrent_leechers = ?, torrent_finished = ?, new_torrent = ?, info_hash = ?, use_referer = ?, referer_orig = ?, use_db_resume = ?, cookies = ?, thread_count_user = ?, original_name = ?, content_encoding = ?, move_file = ?, active_time = ?, version = ?, moved = ?, dir_is_folder = ?, script_id = ?, script_download_id = ?, system_download = ?, system_download_id = ?, flags = ? where upper(tag) = ?");
                    writableDatabase.execSQL(sb.toString(), new Object[]{downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getName(), Integer.valueOf(downloadInfo.getState(true)), downloadInfo.getUser(), d43.m4437(downloadInfo.getPass()), Integer.valueOf(downloadInfo.getType()), Integer.valueOf(downloadInfo.getResume().getValue()), Long.valueOf(downloadInfo.getAddedOn()), Long.valueOf(downloadInfo.getCompletedOn()), Integer.valueOf(downloadInfo.isScheduled() ? 1 : 0), Integer.valueOf(downloadInfo.getDownLimitReal()), Integer.valueOf(downloadInfo.isWifiOnly() ? 1 : 0), Integer.valueOf(downloadInfo.isProxy() ? 1 : 0), Integer.valueOf(downloadInfo.isRetry() ? 1 : 0), Integer.valueOf(downloadInfo.isAdvanceDownloadMethod() ? 1 : 0), Integer.valueOf(downloadInfo.getLinkType()), Integer.valueOf(downloadInfo.getSpecialType()), Integer.valueOf(downloadInfo.isConversionNeeded() ? 1 : 0), Double.valueOf(downloadInfo.getRuntime()), Integer.valueOf(downloadInfo.isUseUuidForPartsName() ? 1 : 0), downloadInfo.getUserAgent(), 0, downloadInfo.getReferer(), downloadInfo.getContentType(), Integer.valueOf(downloadInfo.getMaxRetries()), Integer.valueOf(downloadInfo.getThreadnum()), Long.valueOf(downloadInfo.getLength()), Integer.valueOf(downloadInfo.isHidden() ? 1 : 0), Integer.valueOf(downloadInfo.getM3u8Threadnum()), Integer.valueOf(downloadInfo.getOrderNum()), 1, Integer.valueOf(torrent.isSequential() ? 1 : 0), torrent.getFilePrioritiesText(), torrent.getFileProgressText(), torrent.getNewTrackersText(), Integer.valueOf(downloadInfo.getDownLimitReal()), Integer.valueOf(downloadInfo.getUpLimitReal()), Long.valueOf(torrent.getSeeders()), Long.valueOf(torrent.getLeechers()), Long.valueOf(downloadInfo.getFinished()), Integer.valueOf(torrent.isNewTorrent() ? 1 : 0), torrent.getHash(), Integer.valueOf(downloadInfo.getUseReferer()), downloadInfo.getRefererOriginal(), Integer.valueOf(downloadInfo.isUseDBResume() ? 1 : 0), downloadInfo.getCookies(), Integer.valueOf(downloadInfo.getThreadCountUser()), downloadInfo.getNameOrig(), downloadInfo.getContentEncoding(), Integer.valueOf(downloadInfo.isMoveFile() ? 1 : 0), Long.valueOf(downloadInfo.getActiveTimeForSave()), Integer.valueOf(downloadInfo.getVersion()), Integer.valueOf(downloadInfo.isMoved() ? 1 : 0), Integer.valueOf(downloadInfo.isDirIsFolder() ? 1 : 0), downloadInfo.getScriptId(), downloadInfo.getScriptDownloadId(), Integer.valueOf(downloadInfo.isSystemDownload() ? 1 : 0), Long.valueOf(downloadInfo.getSystemDownloadId()), Integer.valueOf(downloadInfo.getFlags()), downloadInfo.getUUID().toUpperCase(Locale.ROOT)});
                    return;
                }
                if (downloadInfo.isMpd() && downloadInfo.isFinished()) {
                    downloadInfo.setLength(downloadInfo.getFinished());
                }
                StringBuilder sb2 = new StringBuilder("update downloads set uri = ?, path = ?, name = ?, state = ");
                int state2 = downloadInfo.getState(true);
                if (state2 != 113 && state2 != 107) {
                    str = "case when state = 113 then state else ? end";
                }
                sb2.append(str);
                sb2.append(", user = ?, pass = ?, type = ?, resume = ?, addedon = case when length(addedon) > 1 then addedon else ? end, completedon = case when length(completedon) > 1 then completedon else ? end, scheduled = ?, speedlimit = ?, wifionly = ?, proxy = ?, retry = ?, advance_download_method = ?, link_type = ?, special_type = ?, conversion_needed = ?, runtime = ?, use_uuid4_parts = ?, useragent = ?, usesaf = ?, referer = ?, contenttype = ?, maxretries = ?, threadnum = ?, length = ?, hidden = ?, m3u8threadnum = ?, ordernum = ?, is_torrent = 0, use_referer = ?, referer_orig = ?, use_db_resume = ?, cookies = ?, thread_count_user = ?, original_name = ?, content_encoding = ?, move_file = ?, active_time = ?, audio_uri = ?, is_m3u8 = ?, is_m3u8_encrypted = ?, is_split_type = ?, part_count = ?, m3u8_percent_completeion = ?, version = ?, torrent_finished = ?, thread_percents = ?, ffmpeg_concat_required = ?, identifier = ?, ffmpeg_concat_required_audio = ?, ffmpeg_concat_required_video = ?, additional_headers = ?, m3u8_key_req = ?, initial_url = ?, secure_uri = ?, additional_fields = ?, moved = ?, dir_is_folder = ?, script_id = ?, script_download_id = ?, system_download = ?, system_download_id = ?, flags = ? where upper(tag) = ?");
                writableDatabase.execSQL(sb2.toString(), new Object[]{downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getName(), Integer.valueOf(downloadInfo.getState(true)), downloadInfo.getUser(), d43.m4437(downloadInfo.getPass()), Integer.valueOf(downloadInfo.getType()), Integer.valueOf(downloadInfo.getResume().getValue()), Long.valueOf(downloadInfo.getAddedOn()), Long.valueOf(downloadInfo.getCompletedOn()), Integer.valueOf(downloadInfo.isScheduled() ? 1 : 0), Integer.valueOf(downloadInfo.getDownLimitReal()), Integer.valueOf(downloadInfo.isWifiOnly() ? 1 : 0), Integer.valueOf(downloadInfo.isProxy() ? 1 : 0), Integer.valueOf(downloadInfo.isRetry() ? 1 : 0), Integer.valueOf(downloadInfo.isAdvanceDownloadMethod() ? 1 : 0), Integer.valueOf(downloadInfo.getLinkType()), Integer.valueOf(downloadInfo.getSpecialType()), Integer.valueOf(downloadInfo.isConversionNeeded() ? 1 : 0), Double.valueOf(downloadInfo.getRuntime()), Integer.valueOf(downloadInfo.isUseUuidForPartsName() ? 1 : 0), downloadInfo.getUserAgent(), 0, downloadInfo.getReferer(), downloadInfo.getContentType(), Integer.valueOf(downloadInfo.getMaxRetries()), Integer.valueOf(downloadInfo.getThreadnum()), Long.valueOf(downloadInfo.getLength()), Integer.valueOf(downloadInfo.isHidden() ? 1 : 0), Integer.valueOf(downloadInfo.getM3u8Threadnum()), Integer.valueOf(downloadInfo.getOrderNum()), Integer.valueOf(downloadInfo.getUseReferer()), downloadInfo.getRefererOriginal(), Integer.valueOf(downloadInfo.isUseDBResume() ? 1 : 0), downloadInfo.getCookies(), Integer.valueOf(downloadInfo.getThreadCountUser()), downloadInfo.getNameOrig(), downloadInfo.getContentEncoding(), Integer.valueOf(downloadInfo.isMoveFile() ? 1 : 0), Long.valueOf(downloadInfo.getActiveTimeForSave()), downloadInfo.getAudioUri(), Integer.valueOf(downloadInfo.isM3u8() ? 1 : 0), Integer.valueOf(downloadInfo.isM3u8EncryptedStream() ? 1 : 0), Integer.valueOf(downloadInfo.isSplitFileType() ? 1 : 0), Integer.valueOf(downloadInfo.getTotalPartsCountOrThreadCountForSave()), Integer.valueOf(downloadInfo.getTotalPartsFinishedUpToDate()), Integer.valueOf(downloadInfo.getVersion()), Long.valueOf(downloadInfo.getFinished()), downloadInfo.getPercentsStr(), Integer.valueOf(downloadInfo.isfFmpegConcatRequired() ? 1 : 0), downloadInfo.getIdentifier(), Integer.valueOf(downloadInfo.isfFmpegConcatRequiredForAudio() ? 1 : 0), Integer.valueOf(downloadInfo.isfFmpegConcatRequiredForVideo() ? 1 : 0), downloadInfo.getAdditionalHeaders(), Integer.valueOf(downloadInfo.isM3u8DecryptionKeyRequired() ? 1 : 0), downloadInfo.getInitialUrl(), Integer.valueOf(downloadInfo.isSecureUri() ? 1 : 0), downloadInfo.getAdditionalFields(), Integer.valueOf(downloadInfo.isMoved() ? 1 : 0), Integer.valueOf(downloadInfo.isDirIsFolder() ? 1 : 0), downloadInfo.getScriptId(), downloadInfo.getScriptDownloadId(), Integer.valueOf(downloadInfo.isSystemDownload() ? 1 : 0), Long.valueOf(downloadInfo.getSystemDownloadId()), Integer.valueOf(downloadInfo.getFlags()), downloadInfo.getUUID().toUpperCase(Locale.ROOT)});
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public void m7733(int i2, String str) {
        try {
            SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
            StringBuilder sb = new StringBuilder("update downloads set state = ");
            sb.append((i2 == 113 || i2 == 107) ? "?" : "case when state = 113 then state else ? end");
            sb.append(" where upper(tag) = ?");
            writableDatabase.execSQL(sb.toString(), new Object[]{Integer.valueOf(i2), str.toUpperCase(Locale.ROOT)});
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public int m7734(DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        try {
            SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
            ContentValues contentValues = new ContentValues(13);
            contentValues.put("finished", Long.valueOf(threadInfo.f1787));
            contentValues.put("end", Long.valueOf(threadInfo.f1792));
            contentValues.put("length", Long.valueOf(threadInfo.f1788));
            contentValues.put("uri", threadInfo.m2646());
            contentValues.put("uri_resoluted", threadInfo.m2650());
            contentValues.put("position", Long.valueOf(threadInfo.f1789));
            contentValues.put("m3u8key", threadInfo.m2653());
            contentValues.put("m3u8iv", threadInfo.m2652());
            contentValues.put("split_file_type", Integer.valueOf(threadInfo.f1796));
            contentValues.put("has_byte_range", Integer.valueOf(threadInfo.f1798 ? 1 : 0));
            contentValues.put("content_encoding", threadInfo.m2656());
            contentValues.put("m3u8_thread_type", Integer.valueOf(threadInfo.f1799));
            contentValues.put("m3u8_raw_url", threadInfo.m2647());
            String str = threadInfo.f1791;
            Locale locale = Locale.ROOT;
            int update = writableDatabase.update("threads", contentValues, "upper(tag) = ? and id = ?", new String[]{str.toUpperCase(locale), String.valueOf(threadInfo.f1790)});
            if (downloadInfo == null || downloadInfo.getActiveTimeRaw() <= 0) {
                return update;
            }
            writableDatabase.execSQL("update downloads set active_time = ? where upper(tag) = ?", new Object[]{Long.valueOf(downloadInfo.getActiveTimeRaw()), downloadInfo.getUUID().toUpperCase(locale)});
            return update;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public void m7735(String str, int i2, long j, long j2, long j3, String str2, String str3, long j4, String str4, String str5, int i3, boolean z, String str6, long j5, int i4, String str7) {
        try {
            SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
            Long valueOf = Long.valueOf(j);
            Long valueOf2 = Long.valueOf(j2);
            Long valueOf3 = Long.valueOf(j3);
            Long valueOf4 = Long.valueOf(j4);
            Integer valueOf5 = Integer.valueOf(i3);
            Integer valueOf6 = Integer.valueOf(z ? 1 : 0);
            Integer valueOf7 = Integer.valueOf(i4);
            Locale locale = Locale.ROOT;
            writableDatabase.execSQL("update threads set finished = ?, end = ?, length = ?, uri = ?, uri_resoluted = ?, position = ?, m3u8key = ?, m3u8iv = ?, split_file_type = ?, has_byte_range = ?, content_encoding = ?, m3u8_thread_type = ?, m3u8_raw_url = ? where upper(tag) = ? and id = ? ", new Object[]{valueOf, valueOf2, valueOf3, str2, str3, valueOf4, str4, str5, valueOf5, valueOf6, str6, valueOf7, str7, str.toUpperCase(locale), Integer.valueOf(i2)});
            if (j5 > 0) {
                writableDatabase.execSQL("update downloads set active_time = ? where upper(tag) = ?", new Object[]{Long.valueOf(j5), str.toUpperCase(locale)});
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public void m7736(HashMap hashMap) {
        if (hashMap.size() != 0) {
            HashMap hashMap2 = new HashMap();
            boolean z = false;
            int i2 = 0;
            for (String str : hashMap.keySet()) {
                Set set = (Set) hashMap2.get(Integer.valueOf(i2));
                if (set != null) {
                    if (set.size() > 99) {
                        i2++;
                    } else {
                        set.add(str);
                    }
                }
                set = new HashSet();
                hashMap2.put(Integer.valueOf(i2), set);
                set.add(str);
            }
            if (hashMap2.size() > 0) {
                HashMap hashMap3 = new HashMap();
                try {
                    SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
                    for (Set set2 : hashMap2.values()) {
                        Cursor cursor = null;
                        try {
                            cursor = writableDatabase.rawQuery("select tag, sum(finished) as size from threads where " + d43.m4487(set2.size(), "tag") + " group by tag", (String[]) set2.toArray(new String[0]));
                            while (cursor.moveToNext()) {
                                String string = cursor.getString(cursor.getColumnIndex("tag"));
                                long j = cursor.getLong(cursor.getColumnIndex("size"));
                                Long l = (Long) hashMap3.get(string);
                                hashMap3.put(string, l == null ? Long.valueOf(j) : Long.valueOf(l.longValue() + j));
                            }
                            d43.m4385(cursor);
                        } catch (Throwable th) {
                            d43.m4385(cursor);
                            throw th;
                        }
                    }
                    hashMap2.clear();
                    if (hashMap3.size() > 0) {
                        if (!writableDatabase.inTransaction()) {
                            writableDatabase.beginTransaction();
                            z = true;
                        }
                        try {
                            for (Map.Entry entry : hashMap3.entrySet()) {
                                DownloadInfo downloadInfo = (DownloadInfo) hashMap.get(entry.getKey());
                                if (downloadInfo != null && ((Long) entry.getValue()).longValue() <= downloadInfo.getLength()) {
                                    writableDatabase.execSQL("update downloads set torrent_finished = ? where tag = ?", new Object[]{entry.getValue(), entry.getKey()});
                                    downloadInfo.setFinished(((Long) entry.getValue()).longValue());
                                }
                            }
                            if (z) {
                                writableDatabase.setTransactionSuccessful();
                                writableDatabase.endTransaction();
                            }
                        } catch (Throwable th2) {
                            if (z) {
                                writableDatabase.endTransaction();
                            }
                            throw th2;
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public void m7737(List list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        sb.append("'");
                        sb.append(((String) list.get(i2)).toUpperCase(Locale.ROOT).replace("'", "''"));
                        if (i2 == list.size() - 1) {
                            sb.append("'");
                        } else {
                            sb.append("', ");
                        }
                    }
                    writableDatabase.execSQL("update downloads set state = " + R.styleable.AppCompatTheme_toolbarStyle + " where upper(tag) in(" + sb.toString() + ")");
                    sb.setLength(0);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public void m7738(List list, Map map) {
        String str;
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            Iterator it = list.iterator();
            while (true) {
                str = "";
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) it.next();
                m7692(str2, sb);
                Long l = map == null ? null : (Long) map.get(str2);
                if (l != null) {
                    sb2.append(sb2.length() > 0 ? ", " : "");
                    sb2.append(l);
                }
            }
            String str3 = "update downloads set state = 106 where upper(tag) in(" + ((Object) sb) + ") and state not in(105, 107, " + R.styleable.AppCompatTheme_toolbarStyle + ")";
            if (map != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str3);
                sb3.append(" and not exists (select 1 from download_service_work w where w.tag = upper(downloads.tag)");
                if (sb2.length() > 0) {
                    str = " and w.token not in(" + ((Object) sb2) + ")";
                }
                sb3.append(str);
                sb3.append(")");
                str3 = sb3.toString();
            }
            ((cz) this.f10826).getWritableDatabase().execSQL(str3);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public void m7739(SQLiteDatabase sQLiteDatabase, WebsiteSettingsInfo websiteSettingsInfo) {
        Throwable th;
        Cursor rawQuery;
        cz czVar = (cz) this.f10826;
        if (d43.m4749(websiteSettingsInfo.getDomain())) {
            return;
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase = czVar.getWritableDatabase();
        }
        String domain = websiteSettingsInfo.getDomain();
        Cursor cursor = null;
        if (!d43.m4749(domain)) {
            try {
                rawQuery = czVar.getReadableDatabase().rawQuery("select _id from site_settings where domain = ? limit 1", new String[]{domain});
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                r3 = rawQuery.moveToNext() ? rawQuery.getLong(0) : -1L;
                d43.m4385(rawQuery);
            } catch (Throwable th3) {
                th = th3;
                cursor = rawQuery;
                d43.m4385(cursor);
                throw th;
            }
        }
        if (r3 > 0) {
            websiteSettingsInfo.setId(r3);
            sQLiteDatabase.execSQL("update site_settings set features = ?, one_bit_store = ?, four_bit_store = ?, four_bit_store1 = ?, features1 = ?, one_bit_store1 = ?, four_bit_store2 = ?, useragent = ?, additional_extensions = ?, additional_contenttypes = ? where _id = ?", new Object[]{Long.valueOf(websiteSettingsInfo.getFeatures()), Long.valueOf(websiteSettingsInfo.getOneBitStore()), Long.valueOf(websiteSettingsInfo.getFourBitStore()), Long.valueOf(websiteSettingsInfo.getFourBitStore1()), Long.valueOf(websiteSettingsInfo.getFeatures1()), Long.valueOf(websiteSettingsInfo.getOneBitStore1()), Long.valueOf(websiteSettingsInfo.getFourBitStore2()), websiteSettingsInfo.getUseragentText(), websiteSettingsInfo.getAdditionalResourceExtensions(), websiteSettingsInfo.getAdditionalResourceContentTypes(), Long.valueOf(websiteSettingsInfo.getId())});
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("domain", websiteSettingsInfo.getDomain());
        contentValues.put("features", Long.valueOf(websiteSettingsInfo.getFeatures()));
        contentValues.put("one_bit_store", Long.valueOf(websiteSettingsInfo.getOneBitStore()));
        contentValues.put("four_bit_store", Long.valueOf(websiteSettingsInfo.getFourBitStore()));
        contentValues.put("four_bit_store1", Long.valueOf(websiteSettingsInfo.getFourBitStore1()));
        contentValues.put("features1", Long.valueOf(websiteSettingsInfo.getFeatures1()));
        contentValues.put("one_bit_store1", Long.valueOf(websiteSettingsInfo.getOneBitStore1()));
        contentValues.put("four_bit_store2", Long.valueOf(websiteSettingsInfo.getFourBitStore2()));
        contentValues.put("useragent", websiteSettingsInfo.getUseragentText());
        contentValues.put("additional_extensions", websiteSettingsInfo.getAdditionalResourceExtensions());
        contentValues.put("additional_contenttypes", websiteSettingsInfo.getAdditionalResourceContentTypes());
        websiteSettingsInfo.setId(sQLiteDatabase.insert("site_settings", null, contentValues));
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public void m7740(HashMap hashMap) {
        try {
            if (hashMap.size() != 0) {
                SQLiteDatabase writableDatabase = ((cz) this.f10826).getWritableDatabase();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder("update browser_tab_urls set order_id = case");
                for (Map.Entry entry : hashMap.entrySet()) {
                    sb2.append(" when tab_id = ");
                    sb2.append(entry.getKey());
                    sb2.append(" then ");
                    sb2.append(entry.getValue());
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(entry.getKey());
                }
                sb2.append(" end where tab_id in(");
                sb2.append((CharSequence) sb);
                sb2.append(")");
                sb.setLength(0);
                writableDatabase.execSQL(sb2.toString());
                sb2.setLength(0);
            }
        } catch (Throwable unused) {
        }
    }
}
