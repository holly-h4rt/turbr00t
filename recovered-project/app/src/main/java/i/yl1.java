package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class yl1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f16826;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f16827;

    public yl1(int i2, int i3) {
        this.f16827 = i2;
        this.f16826 = i3;
    }

    /* renamed from: ۦۖۨ */
    public void mo8824(n72 n72Var) {
        n72Var.getClass();
        if (!(n72Var instanceof kk2)) {
            throw new Error("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        mo6680(((kk2) n72Var).f8454);
    }

    /* renamed from: ۦۖ۫ */
    public void mo6680(bq0 bq0Var) {
        bq0Var.getClass();
        throw new Error("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
