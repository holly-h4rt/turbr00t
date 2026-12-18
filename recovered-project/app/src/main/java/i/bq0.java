package i;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bq0 implements Closeable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final s71 f3374;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final s71 f3376;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final SQLiteDatabase f3378;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final String[] f3375 = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final String[] f3377 = new String[0];

    static {
        qb qbVar = new qb(3);
        u71 u71Var = u71.f14477;
        f3376 = y21.m9989(u71Var, qbVar);
        f3374 = y21.m9989(u71Var, new qb(4));
    }

    public bq0(SQLiteDatabase sQLiteDatabase) {
        this.f3378 = sQLiteDatabase;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3378.close();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m3813(String str) {
        this.f3378.execSQL(str);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final iq0 m3814(String str) {
        str.getClass();
        SQLiteStatement compileStatement = this.f3378.compileStatement(str);
        compileStatement.getClass();
        return new iq0(compileStatement);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m3815() {
        this.f3378.endTransaction();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m3816() {
        this.f3378.beginTransactionNonExclusive();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m3817() {
        this.f3378.beginTransaction();
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m3818(Object[] objArr) {
        this.f3378.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void m3819() {
        this.f3378.setTransactionSuccessful();
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final boolean m3820() {
        return this.f3378.inTransaction();
    }
}
