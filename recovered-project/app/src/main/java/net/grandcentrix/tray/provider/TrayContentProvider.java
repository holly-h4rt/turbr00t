package net.grandcentrix.tray.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.MergeCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import i.e10;
import i.mt2;
import i.vk0;
import java.util.Date;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TrayContentProvider extends ContentProvider {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static UriMatcher f18371;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public mt2 f18372;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public mt2 f18373;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m11021(Uri uri) {
        if (uri == null) {
            return null;
        }
        int match = f18371.match(uri);
        return (match == 110 || match == 120 || match == 130) ? "TrayInternal" : "TrayPreferences";
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        String str = providerInfo.authority;
        UriMatcher uriMatcher = new UriMatcher(-1);
        f18371 = uriMatcher;
        uriMatcher.addURI(str, "preferences", 30);
        f18371.addURI(str, "preferences/*", 20);
        f18371.addURI(str, "preferences/*/*", 10);
        f18371.addURI(str, "internal_preferences", 130);
        f18371.addURI(str, "internal_preferences/*", R.styleable.AppCompatTheme_windowFixedHeightMajor);
        f18371.addURI(str, "internal_preferences/*/*", R.styleable.AppCompatTheme_textColorAlertDialogListItem);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int delete(Uri uri, String str, String[] strArr) {
        int delete;
        int match = f18371.match(uri);
        if (match != 10) {
            if (match != 20) {
                if (match != 30) {
                    if (match != 110) {
                        if (match != 120) {
                            if (match != 130) {
                                vk0.m9707(uri, "Delete is not supported for Uri: ");
                                return 0;
                            }
                        }
                    }
                }
                if (uri.getQueryParameter("backup") == null) {
                    delete = this.f18372.getWritableDatabase().delete(m11021(uri), str, strArr) + this.f18373.getWritableDatabase().delete(m11021(uri), str, strArr);
                } else {
                    delete = (!"false".equals(uri.getQueryParameter("backup")) ? this.f18373 : this.f18372).getWritableDatabase().delete(m11021(uri), str, strArr);
                }
                if (delete > 0) {
                    getContext().getContentResolver().notifyChange(uri, null);
                }
                return delete;
            }
            str = e10.m5029(str, "MODULE = ?");
            strArr = e10.m5021(strArr, new String[]{uri.getPathSegments().get(1)});
            if (uri.getQueryParameter("backup") == null) {
            }
            if (delete > 0) {
            }
            return delete;
        }
        str = e10.m5029(str, "KEY = ?");
        strArr = e10.m5021(strArr, new String[]{uri.getPathSegments().get(2)});
        str = e10.m5029(str, "MODULE = ?");
        strArr = e10.m5021(strArr, new String[]{uri.getPathSegments().get(1)});
        if (uri.getQueryParameter("backup") == null) {
        }
        if (delete > 0) {
        }
        return delete;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0097, code lost:
    
        if (r4.insert(r5, null, r14) == (-1)) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri insert(Uri uri, ContentValues contentValues) {
        Date date = new Date();
        int match = f18371.match(uri);
        if (match == 10 || match == 110) {
            contentValues.put("CREATED", Long.valueOf(date.getTime()));
            contentValues.put("UPDATED", Long.valueOf(date.getTime()));
            char c = 1;
            contentValues.put("MODULE", uri.getPathSegments().get(1));
            contentValues.put("KEY", uri.getPathSegments().get(2));
            String[] strArr = {contentValues.getAsString("MODULE"), contentValues.getAsString("KEY")};
            String[] strArr2 = {"CREATED"};
            SQLiteDatabase writableDatabase = (!"false".equals(uri.getQueryParameter("backup")) ? this.f18373 : this.f18372).getWritableDatabase();
            String m11021 = m11021(uri);
            if (writableDatabase != null) {
                if (DatabaseUtils.queryNumEntries(writableDatabase, m11021, "MODULE = ?AND KEY = ?", strArr) != 0) {
                    c = 0;
                    contentValues.remove(strArr2[0]);
                    writableDatabase.update(m11021, contentValues, "MODULE = ?AND KEY = ?", strArr);
                }
                if (c < 0) {
                    getContext().getContentResolver().notifyChange(uri, null);
                    return uri;
                }
                if (c == 65535) {
                    uri.toString();
                }
            }
            c = 65535;
            if (c < 0) {
            }
        } else {
            vk0.m9707(uri, "Insert is not supported for Uri: ");
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        this.f18373 = new mt2(getContext(), true);
        this.f18372 = new mt2(getContext(), false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor query;
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        int match = f18371.match(uri);
        if (match != 10) {
            if (match != 20) {
                if (match != 30) {
                    if (match != 110) {
                        if (match != 120) {
                            if (match != 130) {
                                vk0.m9707(uri, "Query is not supported for Uri: ");
                                return null;
                            }
                        }
                    }
                }
                sQLiteQueryBuilder.setTables(m11021(uri));
                if (uri.getQueryParameter("backup") == null) {
                    query = new MergeCursor(new Cursor[]{sQLiteQueryBuilder.query(this.f18373.getReadableDatabase(), strArr, str, strArr2, null, null, str2), sQLiteQueryBuilder.query(this.f18372.getReadableDatabase(), strArr, str, strArr2, null, null, str2)});
                } else {
                    query = sQLiteQueryBuilder.query((!"false".equals(uri.getQueryParameter("backup")) ? this.f18373 : this.f18372).getReadableDatabase(), strArr, str, strArr2, null, null, str2);
                }
                if (query != null) {
                    query.setNotificationUri(getContext().getContentResolver(), uri);
                }
                return query;
            }
            if (match != 10 || match == 110) {
                sQLiteQueryBuilder.appendWhere(" AND ");
            }
            sQLiteQueryBuilder.appendWhere("MODULE = " + DatabaseUtils.sqlEscapeString(uri.getPathSegments().get(1)));
            sQLiteQueryBuilder.setTables(m11021(uri));
            if (uri.getQueryParameter("backup") == null) {
            }
            if (query != null) {
            }
            return query;
        }
        sQLiteQueryBuilder.appendWhere("KEY = " + DatabaseUtils.sqlEscapeString(uri.getPathSegments().get(2)));
        if (match != 10) {
        }
        sQLiteQueryBuilder.appendWhere(" AND ");
        sQLiteQueryBuilder.appendWhere("MODULE = " + DatabaseUtils.sqlEscapeString(uri.getPathSegments().get(1)));
        sQLiteQueryBuilder.setTables(m11021(uri));
        if (uri.getQueryParameter("backup") == null) {
        }
        if (query != null) {
        }
        return query;
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        this.f18373.close();
        this.f18372.close();
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("not implemented");
    }
}
