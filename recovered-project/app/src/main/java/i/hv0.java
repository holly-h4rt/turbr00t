package i;

import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class hv0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int[] f6863;

    static {
        int[] iArr = new int[Token$TokenType.values().length];
        f6863 = iArr;
        try {
            iArr[Token$TokenType.Comment.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6863[Token$TokenType.Doctype.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f6863[Token$TokenType.StartTag.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f6863[Token$TokenType.EndTag.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f6863[Token$TokenType.Character.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f6863[Token$TokenType.EOF.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
