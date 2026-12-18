package i;

import java.util.Arrays;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.CharacterReader;
import org.jsoup.parser.ParseError;
import org.jsoup.parser.ParseErrorList;
import org.jsoup.parser.Token$TokenType;
import org.jsoup.parser.XmlTreeBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class un2 {

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final int[] f14755 = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final char[] f14756;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f14757;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public rn2 f14762;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f14764;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final sn2 f14765;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final qn2 f14769;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final pn2 f14770;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Document.OutputSettings.Syntax f14772;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ParseErrorList f14773;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final CharacterReader f14774;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final rt2 f14775;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public mq2 f14768 = mq2.f9753;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public u0 f14766 = null;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f14767 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final fd1 f14771 = new fd1(17, false);

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final ln2 f14763 = new ln2();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final nn2 f14760 = new nn2();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final mn2 f14761 = new mn2();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f14758 = 0;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int[] f14759 = new int[1];

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final int[] f14776 = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        f14756 = cArr;
        Arrays.sort(cArr);
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [i.sn2, i.rn2] */
    public un2(rt2 rt2Var) {
        this.f14775 = rt2Var;
        this.f14772 = rt2Var instanceof XmlTreeBuilder ? Document.OutputSettings.Syntax.xml : Document.OutputSettings.Syntax.html;
        qn2 qn2Var = new qn2(rt2Var);
        this.f14769 = qn2Var;
        this.f14762 = qn2Var;
        this.f14770 = new pn2(rt2Var);
        ?? rn2Var = new rn2(Token$TokenType.XmlDecl, rt2Var);
        rn2Var.f13553 = true;
        this.f14765 = rn2Var;
        this.f14774 = rt2Var.f13075;
        this.f14773 = rt2Var.f13076.getErrors();
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m9501(mq2 mq2Var) {
        if (mq2Var == mq2.f9773) {
            this.f14757 = this.f14774.pos();
        }
        this.f14768 = mq2Var;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m9502(mq2 mq2Var) {
        ParseErrorList parseErrorList = this.f14773;
        if (parseErrorList.m11164()) {
            parseErrorList.add(new ParseError(this.f14774, "Unexpectedly reached end of file (EOF) in input state [%s]", mq2Var));
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m9503(mq2 mq2Var) {
        ParseErrorList parseErrorList = this.f14773;
        if (parseErrorList.m11164()) {
            CharacterReader characterReader = this.f14774;
            parseErrorList.add(new ParseError(characterReader, "Unexpected character '%s' in input state [%s]", Character.valueOf(characterReader.current()), mq2Var));
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9504(char c) {
        ln2 ln2Var = this.f14763;
        ln2Var.f9061.m5367(c);
        ln2Var.f14320 = this.f14758;
        ln2Var.f14321 = this.f14774.pos();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m9505(u0 u0Var) {
        Validate.isFalse(this.f14767);
        this.f14766 = u0Var;
        this.f14767 = true;
        u0Var.f14320 = this.f14757;
        CharacterReader characterReader = this.f14774;
        u0Var.f14321 = characterReader.pos();
        this.f14758 = characterReader.pos();
        Token$TokenType token$TokenType = (Token$TokenType) u0Var.f14322;
        if (token$TokenType == Token$TokenType.StartTag) {
            this.f14764 = ((qn2) u0Var).f12975.m5364();
            return;
        }
        if (token$TokenType == Token$TokenType.EndTag) {
            pn2 pn2Var = (pn2) u0Var;
            if (pn2Var.f12974 != null) {
                Object[] objArr = {pn2Var.m8851()};
                ParseErrorList parseErrorList = this.f14773;
                if (parseErrorList.m11164()) {
                    parseErrorList.add(new ParseError(characterReader, "Attributes incorrectly present on end tag [/%s]", objArr));
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9506(boolean z) {
        rn2 rn2Var;
        if (z) {
            rn2Var = this.f14769;
            rn2Var.mo6777();
        } else {
            rn2Var = this.f14770;
            rn2Var.mo6777();
        }
        this.f14762 = rn2Var;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m9507() {
        m9505(this.f14760);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m9508() {
        rn2 rn2Var = this.f14762;
        if (rn2Var.f12985.m5369()) {
            rn2Var.m8850();
        }
        m9505(this.f14762);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9509(String str) {
        ln2 ln2Var = this.f14763;
        ln2Var.f9061.m5370(str);
        ln2Var.f14320 = this.f14758;
        ln2Var.f14321 = this.f14774.pos();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m9510() {
        m9505(this.f14761);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9511(String str, Object... objArr) {
        ParseErrorList parseErrorList = this.f14773;
        if (parseErrorList.m11164()) {
            parseErrorList.add(new ParseError(this.f14774, String.format("Invalid character reference: ".concat(str), objArr)));
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9512(mq2 mq2Var) {
        m9501(mq2Var);
        this.f14774.advance();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0195, code lost:
    
        if (r0.m11124('=', '-', '_') == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        if (java.util.Arrays.binarySearch(i.un2.f14756, r0.f18580[r0.f18579]) < 0) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] m9513(Character ch, boolean z) {
        String m11114;
        int i2;
        CharacterReader characterReader = this.f14774;
        if (!characterReader.isEmpty() && (ch == null || ch.charValue() != characterReader.current())) {
            characterReader.m11118();
            if (!characterReader.isEmpty()) {
            }
            if (characterReader.f18574 - characterReader.f18579 < 1024) {
                characterReader.f18575 = 0;
            }
            characterReader.m11118();
            characterReader.f18582 = characterReader.f18579;
            boolean m11122 = characterReader.m11122("#");
            int[] iArr = this.f14759;
            if (!m11122) {
                characterReader.m11118();
                int i3 = characterReader.f18579;
                while (true) {
                    int i4 = characterReader.f18579;
                    if (i4 >= characterReader.f18574 || !StringUtil.isAsciiLetter(characterReader.f18580[i4])) {
                        break;
                    }
                    characterReader.f18579++;
                }
                while (true) {
                    int i5 = characterReader.f18579;
                    if (i5 >= characterReader.f18574 || !StringUtil.isDigit(characterReader.f18580[i5])) {
                        break;
                    }
                    characterReader.f18579++;
                }
                String m111142 = CharacterReader.m11114(characterReader.f18580, characterReader.f18577, i3, characterReader.f18579 - i3);
                boolean m11119 = characterReader.m11119(';');
                if (!Entities.isBaseNamedEntity(m111142) && (!Entities.isNamedEntity(m111142) || !m11119)) {
                    characterReader.m11126();
                    if (m11119) {
                        m9511("invalid named reference [%s]", m111142);
                    }
                    if (!z) {
                        m111142 = Entities.findPrefix(m111142);
                        if (!m111142.isEmpty()) {
                            characterReader.m11122(m111142);
                        }
                    }
                }
                if (z) {
                    if (!characterReader.m11123()) {
                        if (!(characterReader.isEmpty() ? false : StringUtil.isDigit(characterReader.f18580[characterReader.f18579]))) {
                        }
                    }
                }
                characterReader.f18582 = -1;
                if (!characterReader.m11122(";")) {
                    m9511("missing semicolon on [&%s]", m111142);
                }
                int[] iArr2 = this.f14776;
                int codepointsForName = Entities.codepointsForName(m111142, iArr2);
                if (codepointsForName == 1) {
                    iArr[0] = iArr2[0];
                    return iArr;
                }
                if (codepointsForName != 2) {
                    Validate.fail("Unexpected characters returned for ".concat(m111142));
                }
                return iArr2;
            }
            boolean m11121 = characterReader.m11121("X");
            characterReader.m11118();
            int i6 = characterReader.f18579;
            int i7 = characterReader.f18574;
            char[] cArr = characterReader.f18580;
            int i8 = i6;
            if (m11121) {
                while (i8 < i7 && StringUtil.isHexDigit(cArr[i8])) {
                    i8++;
                }
                characterReader.f18579 = i8;
                if (i8 > i6) {
                    m11114 = CharacterReader.m11114(characterReader.f18580, characterReader.f18577, i6, i8 - i6);
                    if (m11114.isEmpty()) {
                        characterReader.f18582 = -1;
                        if (!characterReader.m11122(";")) {
                            m9511("missing semicolon on [&#%s]", m11114);
                        }
                        try {
                            i2 = Integer.valueOf(m11114, m11121 ? 16 : 10).intValue();
                        } catch (NumberFormatException unused) {
                            i2 = -1;
                        }
                        if (i2 == -1 || i2 > 1114111) {
                            m9511("character [%s] outside of valid range", Integer.valueOf(i2));
                            iArr[0] = 65533;
                            return iArr;
                        }
                        if (i2 >= 128 && i2 < 160) {
                            m9511("character [%s] is not a valid unicode code point", Integer.valueOf(i2));
                            i2 = f14755[i2 - 128];
                        }
                        iArr[0] = i2;
                        return iArr;
                    }
                    m9511("numeric reference with no numerals", new Object[0]);
                }
                m11114 = "";
                if (m11114.isEmpty()) {
                }
            } else {
                while (i8 < i7) {
                    char c = cArr[i8];
                    if (c < '0' || c > '9') {
                        break;
                    }
                    i8++;
                }
                characterReader.f18579 = i8;
                if (i8 > i6) {
                    m11114 = CharacterReader.m11114(characterReader.f18580, characterReader.f18577, i6, i8 - i6);
                    if (m11114.isEmpty()) {
                    }
                }
                m11114 = "";
                if (m11114.isEmpty()) {
                }
            }
            characterReader.m11126();
        }
        return null;
    }
}
