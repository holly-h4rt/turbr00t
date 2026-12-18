package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum e61 {
    AUTO_CLOSE_SOURCE(true),
    ALLOW_COMMENTS(false),
    ALLOW_YAML_COMMENTS(false),
    ALLOW_UNQUOTED_FIELD_NAMES(false),
    ALLOW_SINGLE_QUOTES(false),
    ALLOW_UNQUOTED_CONTROL_CHARS(false),
    ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
    ALLOW_NUMERIC_LEADING_ZEROS(false),
    ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS(false),
    ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS(false),
    ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS(false),
    ALLOW_NON_NUMERIC_NUMBERS(false),
    ALLOW_MISSING_VALUES(false),
    ALLOW_TRAILING_COMMA(false),
    STRICT_DUPLICATE_DETECTION(false),
    IGNORE_UNDEFINED(false),
    INCLUDE_SOURCE_IN_LOCATION(true),
    USE_FAST_DOUBLE_PARSER(false),
    USE_FAST_BIG_NUMBER_PARSER(false);


    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean f4894;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f4895 = 1 << ordinal();

    e61(boolean z) {
        this.f4894 = z;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m5080(int i2) {
        return (this.f4895 & i2) != 0;
    }
}
