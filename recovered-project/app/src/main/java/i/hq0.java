package i;

import android.database.sqlite.SQLiteProgram;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class hq0 implements qk2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final SQLiteProgram f6807;

    public hq0(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.f6807 = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6807.close();
    }

    @Override // i.qk2
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void mo5883(int i2, double d) {
        this.f6807.bindDouble(i2, d);
    }

    @Override // i.qk2
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void mo5884(int i2, String str) {
        str.getClass();
        this.f6807.bindString(i2, str);
    }

    @Override // i.qk2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo5885(int i2, byte[] bArr) {
        this.f6807.bindBlob(i2, bArr);
    }

    @Override // i.qk2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo5886(int i2, long j) {
        this.f6807.bindLong(i2, j);
    }

    @Override // i.qk2
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo5887(int i2) {
        this.f6807.bindNull(i2);
    }
}
