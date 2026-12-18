package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum v51 {
    AUTO_CLOSE_TARGET(true),
    AUTO_CLOSE_JSON_CONTENT(true),
    FLUSH_PASSED_TO_STREAM(true),
    QUOTE_FIELD_NAMES(true),
    QUOTE_NON_NUMERIC_NUMBERS(true),
    ESCAPE_NON_ASCII(false),
    WRITE_NUMBERS_AS_STRINGS(false),
    /* JADX INFO: Fake field, exist only in values array */
    WRITE_BIGDECIMAL_AS_PLAIN(false),
    STRICT_DUPLICATE_DETECTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    IGNORE_UNKNOWN(false),
    USE_FAST_DOUBLE_WRITER(false),
    WRITE_HEX_UPPER_CASE(true);


    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean f15005;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f15006 = 1 << ordinal();

    v51(boolean z) {
        this.f15005 = z;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m9609(int i2) {
        return (this.f15006 & i2) != 0;
    }
}
