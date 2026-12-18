package i;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF36' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:343)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class kc3 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final ic3 f8337;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ kc3[] f8338;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final hc3 f8339;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final gc3 f8340;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final lc3 f8341;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f8342;

    /* JADX INFO: Fake field, exist only in values array */
    kc3 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    kc3 EF24;

    /* JADX INFO: Fake field, exist only in values array */
    kc3 EF36;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [i.kc3, i.ic3] */
    /* JADX WARN: Type inference failed for: r0v8, types: [i.kc3, i.gc3] */
    /* JADX WARN: Type inference failed for: r0v9, types: [i.kc3, i.hc3] */
    static {
        kc3 kc3Var = new kc3("DOUBLE", 0, lc3.f8944, 1);
        lc3 lc3Var = lc3.f8943;
        lc3 lc3Var2 = lc3.f8942;
        ?? kc3Var2 = new kc3("STRING", 8, lc3.f8940, 2);
        f8340 = kc3Var2;
        lc3 lc3Var3 = lc3.f8948;
        ?? kc3Var3 = new kc3("GROUP", 9, lc3Var3, 3);
        f8339 = kc3Var3;
        ?? kc3Var4 = new kc3("MESSAGE", 10, lc3Var3, 2);
        f8337 = kc3Var4;
        f8338 = new kc3[]{kc3Var, new kc3("FLOAT", 1, lc3.f8945, 5), new kc3("INT64", 2, lc3Var, 0), new kc3("UINT64", 3, lc3Var, 0), new kc3("INT32", 4, lc3Var2, 0), new kc3("FIXED64", 5, lc3Var, 1), new kc3("FIXED32", 6, lc3Var2, 5), new kc3("BOOL", 7, lc3.f8939, 0), kc3Var2, kc3Var3, kc3Var4, new kc3("BYTES", 11, lc3.f8941, 2), new kc3("UINT32", 12, lc3Var2, 0), new kc3("ENUM", 13, lc3.f8947, 0), new kc3("SFIXED32", 14, lc3Var2, 5), new kc3("SFIXED64", 15, lc3Var, 1), new kc3("SINT32", 16, lc3Var2, 0), new kc3("SINT64", 17, lc3Var, 0)};
    }

    public kc3(String str, int i2, lc3 lc3Var, int i3) {
        this.f8341 = lc3Var;
        this.f8342 = i3;
    }

    public static kc3 valueOf(String str) {
        return (kc3) Enum.valueOf(kc3.class, str);
    }

    public static kc3[] values() {
        return (kc3[]) f8338.clone();
    }
}
