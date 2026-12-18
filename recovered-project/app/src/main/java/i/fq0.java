package i;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fq0 extends SQLiteOpenHelper {

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ int f5710 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f5711;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ky1 f5712;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f5713;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f5714;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final mz f5715;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean f5716;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final gb f5717;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq0(Context context, String str, final mz mzVar, final gb gbVar, boolean z) {
        super(context, str, null, gbVar.f6061, new DatabaseErrorHandler() { // from class: i.cq0
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                String path;
                int i2 = fq0.f5710;
                sQLiteDatabase.getClass();
                mz mzVar2 = mzVar;
                bq0 bq0Var = (bq0) mzVar2.f9939;
                if (bq0Var == null || !bq0Var.f3378.equals(sQLiteDatabase)) {
                    bq0Var = new bq0(sQLiteDatabase);
                    mzVar2.f9939 = bq0Var;
                }
                SQLiteDatabase sQLiteDatabase2 = bq0Var.f3378;
                gb.this.getClass();
                bq0Var.toString();
                if (sQLiteDatabase2.isOpen()) {
                    List<Pair<String, String>> list = null;
                    try {
                        try {
                            list = sQLiteDatabase2.getAttachedDbs();
                        } catch (SQLiteException unused) {
                        }
                        try {
                            bq0Var.close();
                        } catch (IOException unused2) {
                            if (list != null) {
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    Object obj = ((Pair) it.next()).second;
                                    obj.getClass();
                                    gb.m5498((String) obj);
                                }
                                return;
                            }
                            path = sQLiteDatabase2.getPath();
                            if (path == null) {
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        if (list != null) {
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                Object obj2 = ((Pair) it2.next()).second;
                                obj2.getClass();
                                gb.m5498((String) obj2);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                gb.m5498(path2);
                            }
                        }
                        throw th;
                    }
                } else {
                    path = sQLiteDatabase2.getPath();
                    if (path == null) {
                        return;
                    }
                }
                gb.m5498(path);
            }
        });
        String str2;
        context.getClass();
        gbVar.getClass();
        this.f5714 = context;
        this.f5715 = mzVar;
        this.f5717 = gbVar;
        this.f5716 = z;
        if (str == null) {
            str2 = UUID.randomUUID().toString();
            str2.getClass();
        } else {
            str2 = str;
        }
        this.f5712 = new ky1(str2, context.getCacheDir(), false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        ky1 ky1Var = this.f5712;
        try {
            ky1Var.m6641(ky1Var.f8709);
            super.close();
            this.f5715.f9939 = null;
            this.f5713 = false;
        } finally {
            ky1Var.m6640();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.f5711;
        gb gbVar = this.f5717;
        if (!z && gbVar.f6061 != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            m5427(sQLiteDatabase);
            gbVar.getClass();
        } catch (Throwable th) {
            throw new dq0(eq0.f5179, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            ((x62) this.f5717.f6062).m9892(new kk2(m5427(sQLiteDatabase)));
        } catch (Throwable th) {
            throw new dq0(eq0.f5180, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.getClass();
        this.f5711 = true;
        try {
            this.f5717.m5504(m5427(sQLiteDatabase), i2, i3);
        } catch (Throwable th) {
            throw new dq0(eq0.f5181, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.f5711) {
            try {
                gb gbVar = this.f5717;
                bq0 m5427 = m5427(sQLiteDatabase);
                x62 x62Var = (x62) gbVar.f6062;
                x62Var.m9891(new kk2(m5427));
                x62Var.f16112 = m5427;
            } catch (Throwable th) {
                throw new dq0(eq0.f5177, th);
            }
        }
        this.f5713 = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.getClass();
        this.f5711 = true;
        try {
            this.f5717.m5504(m5427(sQLiteDatabase), i2, i3);
        } catch (Throwable th) {
            throw new dq0(eq0.f5182, th);
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final SQLiteDatabase m5426(boolean z) {
        SQLiteDatabase writableDatabase;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.f5713;
        Context context = this.f5714;
        if (databaseName != null && !z2 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                parentFile.toString();
            }
        }
        try {
            SQLiteDatabase writableDatabase2 = z ? getWritableDatabase() : getReadableDatabase();
            writableDatabase2.getClass();
            return writableDatabase2;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                SQLiteDatabase writableDatabase3 = z ? getWritableDatabase() : getReadableDatabase();
                writableDatabase3.getClass();
                return writableDatabase3;
            } catch (Throwable th) {
                th = th;
                if (th instanceof dq0) {
                    dq0 dq0Var = (dq0) th;
                    int ordinal = dq0Var.f4562.ordinal();
                    th = dq0Var.f4563;
                    if (ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3) {
                        throw th;
                    }
                    if (ordinal != 4) {
                        jw0.m6365();
                        writableDatabase = null;
                        return writableDatabase;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                if (!(th instanceof SQLiteException) || databaseName == null || !this.f5716) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    writableDatabase = z ? getWritableDatabase() : getReadableDatabase();
                    writableDatabase.getClass();
                    return writableDatabase;
                } catch (dq0 e) {
                    throw e.f4563;
                }
            }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final bq0 m5427(SQLiteDatabase sQLiteDatabase) {
        mz mzVar = this.f5715;
        mzVar.getClass();
        bq0 bq0Var = (bq0) mzVar.f9939;
        if (bq0Var != null && bq0Var.f3378.equals(sQLiteDatabase)) {
            return bq0Var;
        }
        bq0 bq0Var2 = new bq0(sQLiteDatabase);
        mzVar.f9939 = bq0Var2;
        return bq0Var2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final bq0 m5428(boolean z) {
        bq0 m5427;
        ky1 ky1Var = this.f5712;
        try {
            ky1Var.m6641((this.f5713 || getDatabaseName() == null) ? false : true);
            this.f5711 = false;
            SQLiteDatabase m5426 = m5426(z);
            if (this.f5711) {
                close();
                m5427 = m5428(z);
            } else {
                m5427 = m5427(m5426);
            }
            return m5427;
        } finally {
            ky1Var.m6640();
        }
    }
}
