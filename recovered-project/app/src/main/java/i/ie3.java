package i;

import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class ie3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int[] f7238;

    static {
        int[] iArr = new int[Token$TokenType.values().length];
        f7238 = iArr;
        try {
            iArr[Token$TokenType.StartTag.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7238[Token$TokenType.EndTag.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7238[Token$TokenType.Comment.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7238[Token$TokenType.Character.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7238[Token$TokenType.Doctype.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f7238[Token$TokenType.XmlDecl.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f7238[Token$TokenType.EOF.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
