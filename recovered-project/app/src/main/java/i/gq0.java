package i;

import android.content.Context;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gq0 implements nk2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean f6277;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final al2 f6278;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f6279;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f6280;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f6281;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean f6282;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final gb f6283;

    public gq0(Context context, String str, gb gbVar, boolean z, boolean z2) {
        context.getClass();
        gbVar.getClass();
        this.f6280 = context;
        this.f6281 = str;
        this.f6283 = gbVar;
        this.f6282 = z;
        this.f6277 = z2;
        this.f6278 = new al2(new ga(this, 4));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f6278.f2778 != p12.f11456) {
            ((fq0) this.f6278.getValue()).close();
        }
    }

    @Override // i.nk2
    public final String getDatabaseName() {
        return this.f6281;
    }

    @Override // i.nk2
    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.f6278.f2778 != p12.f11456) {
            ((fq0) this.f6278.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.f6279 = z;
    }

    @Override // i.nk2
    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final bq0 mo5686() {
        return ((fq0) this.f6278.getValue()).m5428(true);
    }
}
