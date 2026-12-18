package i;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rk2 extends tk2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public long[] f12945;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public double[] f12946;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public String[] f12947;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int[] f12948;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public byte[][] f12949;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public Cursor f12950;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m8836(Cursor cursor, int i2) {
        if (i2 < 0 || i2 >= cursor.getColumnCount()) {
            uv2.m9594(25, "column index out of range");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.f14142) {
            m9343();
            this.f12948 = new int[0];
            this.f12945 = new long[0];
            this.f12946 = new double[0];
            this.f12947 = new String[0];
            this.f12949 = new byte[0];
            reset();
        }
        this.f14142 = true;
    }

    @Override // i.p72
    public final byte[] getBlob(int i2) {
        m9343();
        Cursor m8837 = m8837();
        m8836(m8837, i2);
        byte[] blob = m8837.getBlob(i2);
        blob.getClass();
        return blob;
    }

    @Override // i.p72
    public final int getColumnCount() {
        m9343();
        m8838();
        Cursor cursor = this.f12950;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // i.p72
    public final String getColumnName(int i2) {
        m9343();
        m8838();
        Cursor cursor = this.f12950;
        if (cursor == null) {
            jk.m6318("Required value was null.");
            return null;
        }
        m8836(cursor, i2);
        String columnName = cursor.getColumnName(i2);
        columnName.getClass();
        return columnName;
    }

    @Override // i.p72
    public final long getLong(int i2) {
        m9343();
        Cursor m8837 = m8837();
        m8836(m8837, i2);
        return m8837.getLong(i2);
    }

    @Override // i.p72
    public final String getText(int i2) {
        m9343();
        Cursor m8837 = m8837();
        m8836(m8837, i2);
        String string = m8837.getString(i2);
        string.getClass();
        return string;
    }

    @Override // i.p72
    public final boolean isNull(int i2) {
        m9343();
        Cursor m8837 = m8837();
        m8836(m8837, i2);
        return m8837.isNull(i2);
    }

    @Override // i.p72
    public final void reset() {
        m9343();
        Cursor cursor = this.f12950;
        if (cursor != null) {
            cursor.close();
        }
        this.f12950 = null;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Cursor m8837() {
        Cursor cursor = this.f12950;
        if (cursor != null) {
            return cursor;
        }
        uv2.m9594(21, "no row");
        throw null;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m8838() {
        if (this.f12950 == null) {
            ed1 ed1Var = new ed1(this, 23);
            bq0 bq0Var = this.f14140;
            bq0Var.getClass();
            final zp0 zp0Var = new zp0(ed1Var);
            Cursor rawQueryWithFactory = bq0Var.f3378.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: i.aq0
                @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                    ed1 ed1Var2 = zp0.this.f17433;
                    sQLiteQuery.getClass();
                    hq0 hq0Var = new hq0(sQLiteQuery);
                    rk2 rk2Var = (rk2) ed1Var2.f4996;
                    int length = rk2Var.f12948.length;
                    for (int i2 = 1; i2 < length; i2++) {
                        int i3 = rk2Var.f12948[i2];
                        if (i3 == 1) {
                            hq0Var.mo5886(i2, rk2Var.f12945[i2]);
                        } else if (i3 == 2) {
                            hq0Var.mo5883(i2, rk2Var.f12946[i2]);
                        } else if (i3 == 3) {
                            String str2 = rk2Var.f12947[i2];
                            str2.getClass();
                            hq0Var.mo5884(i2, str2);
                        } else if (i3 == 4) {
                            byte[] bArr = rk2Var.f12949[i2];
                            bArr.getClass();
                            hq0Var.mo5885(i2, bArr);
                        } else if (i3 == 5) {
                            hq0Var.mo5887(i2);
                        }
                    }
                    return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
                }
            }, ((rk2) ed1Var.f4996).f14141, bq0.f3377, null);
            rawQueryWithFactory.getClass();
            this.f12950 = rawQueryWithFactory;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8839(int i2, int i3) {
        int i4 = i3 + 1;
        int[] iArr = this.f12948;
        if (iArr.length < i4) {
            this.f12948 = Arrays.copyOf(iArr, i4);
        }
        if (i2 == 1) {
            long[] jArr = this.f12945;
            if (jArr.length < i4) {
                this.f12945 = Arrays.copyOf(jArr, i4);
                return;
            }
            return;
        }
        if (i2 == 2) {
            double[] dArr = this.f12946;
            if (dArr.length < i4) {
                this.f12946 = Arrays.copyOf(dArr, i4);
                return;
            }
            return;
        }
        if (i2 == 3) {
            String[] strArr = this.f12947;
            if (strArr.length < i4) {
                this.f12947 = (String[]) Arrays.copyOf(strArr, i4);
                return;
            }
            return;
        }
        if (i2 == 4) {
            byte[][] bArr = this.f12949;
            if (bArr.length < i4) {
                this.f12949 = (byte[][]) Arrays.copyOf(bArr, i4);
            }
        }
    }

    @Override // i.p72
    /* renamed from: ۦۖۨ */
    public final void mo6372(int i2, byte[] bArr) {
        m9343();
        m8839(4, i2);
        this.f12948[i2] = 4;
        this.f12949[i2] = bArr;
    }

    @Override // i.p72
    /* renamed from: ۦۖ۫ */
    public final void mo6373(int i2, long j) {
        m9343();
        m8839(1, i2);
        this.f12948[i2] = 1;
        this.f12945[i2] = j;
    }

    @Override // i.p72
    /* renamed from: ۦۖ۬ */
    public final void mo6374(int i2) {
        m9343();
        m8839(5, i2);
        this.f12948[i2] = 5;
    }

    @Override // i.p72
    /* renamed from: ۦۗۨ */
    public final void mo6375(int i2, String str) {
        str.getClass();
        m9343();
        m8839(3, i2);
        this.f12948[i2] = 3;
        this.f12947[i2] = str;
    }

    @Override // i.p72
    /* renamed from: ۦۘۡ */
    public final boolean mo6376() {
        m9343();
        m8838();
        Cursor cursor = this.f12950;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        jk.m6318("Required value was null.");
        return false;
    }
}
