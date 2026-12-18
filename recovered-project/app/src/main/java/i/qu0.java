package i;

import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class qu0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int[] f12520;

    static {
        int[] iArr = new int[Token$TokenType.values().length];
        f12520 = iArr;
        try {
            iArr[Token$TokenType.StartTag.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f12520[Token$TokenType.EndTag.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f12520[Token$TokenType.Comment.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f12520[Token$TokenType.Character.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f12520[Token$TokenType.Doctype.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f12520[Token$TokenType.EOF.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
