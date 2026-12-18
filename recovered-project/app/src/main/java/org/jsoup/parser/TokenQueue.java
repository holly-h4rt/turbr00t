package org.jsoup.parser;

import i.jk;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TokenQueue implements AutoCloseable {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final char[] f18629 = {'*', '|', '_', '-'};

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CharacterReader f18630;

    public TokenQueue(String str) {
        this.f18630 = new CharacterReader(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0036, code lost:
    
        if (org.jsoup.internal.StringUtil.isDigit(r5.current()) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003f, code lost:
    
        m11175(r0, r1.consume());
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x003d, code lost:
    
        if (org.jsoup.internal.StringUtil.isDigit(r2) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String escapeCssIdentifier(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        TokenQueue tokenQueue = new TokenQueue(str);
        CharacterReader characterReader = tokenQueue.f18630;
        char current = characterReader.current();
        if (current == '-') {
            tokenQueue.advance();
            if (tokenQueue.isEmpty()) {
                borrowBuilder.append('\\');
                borrowBuilder.append('-');
            } else {
                borrowBuilder.append('-');
            }
        }
        while (!tokenQueue.isEmpty()) {
            char consume = tokenQueue.consume();
            if (consume == 0) {
                consume = 65533;
            } else if (consume <= 31 || consume == 127) {
                m11175(borrowBuilder, consume);
            } else if (!m11174(consume)) {
                borrowBuilder.append('\\');
            }
            borrowBuilder.append(consume);
        }
        tokenQueue.close();
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public static String unescape(String str) {
        if (str.indexOf(92) == -1) {
            return str;
        }
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        char c = 0;
        for (char c2 : str.toCharArray()) {
            if (c2 != '\\') {
                borrowBuilder.append(c2);
            } else if (c == '\\') {
                borrowBuilder.append(c2);
                c = 0;
            }
            c = c2;
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static boolean m11174(char c) {
        return c == '-' || StringUtil.isDigit(c) || c == '_' || StringUtil.isAsciiLetter(c) || c >= 128;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m11175(StringBuilder sb, char c) {
        sb.append('\\');
        sb.append(Integer.toHexString(c));
        sb.append(' ');
    }

    public void advance() {
        if (isEmpty()) {
            return;
        }
        this.f18630.advance();
    }

    public String chompBalanced(char c, char c2) {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        CharacterReader characterReader = this.f18630;
        if (characterReader.f18574 - characterReader.f18579 < 1024) {
            characterReader.f18575 = 0;
        }
        characterReader.m11118();
        characterReader.f18582 = characterReader.f18579;
        char c3 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = 0;
        while (!isEmpty()) {
            char consume = consume();
            if (c3 != '\\') {
                if (consume == '\'' && consume != c && !z) {
                    z2 = !z2;
                } else if (consume == '\"' && consume != c && !z2) {
                    z = !z;
                }
                if (!z2) {
                    if (!z && !z3) {
                        if (consume == c) {
                        }
                    }
                }
            } else if (consume == 'Q') {
                z3 = true;
            } else if (consume == 'E') {
                z3 = false;
            }
            borrowBuilder.append(consume);
            if (i2 <= 0) {
                break;
            }
            c3 = consume;
        }
        String releaseBuilder = StringUtil.releaseBuilder(borrowBuilder);
        if (i2 > 0) {
            characterReader.m11126();
            Validate.fail("Did not find balanced marker at '" + releaseBuilder + "'");
        }
        return releaseBuilder;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f18630.close();
    }

    public char consume() {
        return this.f18630.consume();
    }

    public void consume(String str) {
        if (this.f18630.m11121(str)) {
            return;
        }
        jk.m6318("Queue did not match expected sequence");
    }

    public String consumeCssIdentifier() {
        char consume;
        char current;
        if (isEmpty()) {
            jk.m6316("CSS identifier expected, but end of input found");
            return null;
        }
        CharacterReader characterReader = this.f18630;
        characterReader.m11118();
        int i2 = characterReader.f18579;
        int i3 = characterReader.f18574;
        char[] cArr = characterReader.f18580;
        int i4 = i2;
        while (i4 < i3 && m11174(cArr[i4])) {
            i4++;
        }
        characterReader.f18579 = i4;
        String m11114 = i4 > i2 ? CharacterReader.m11114(characterReader.f18580, characterReader.f18577, i2, i4 - i2) : "";
        char current2 = characterReader.current();
        if (current2 != '\\' && current2 != 0) {
            return m11114;
        }
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        if (!m11114.isEmpty()) {
            borrowBuilder.append(m11114);
        }
        while (!isEmpty()) {
            char current3 = characterReader.current();
            if (m11174(current3)) {
                consume = consume();
            } else {
                if (current3 != 0) {
                    if (current3 != '\\') {
                        break;
                    }
                    advance();
                    if (!isEmpty() && ((current = characterReader.current()) == '\n' || current == '\r' || current == '\f')) {
                        characterReader.m11125();
                        break;
                    }
                    if (!isEmpty()) {
                        consume = consume();
                        if (StringUtil.isHexDigit(consume)) {
                            characterReader.m11125();
                            characterReader.m11118();
                            int i5 = characterReader.f18579;
                            int i6 = characterReader.f18574;
                            char[] cArr2 = characterReader.f18580;
                            int i7 = i5;
                            while (i7 < i6 && i7 - i5 < 6 && StringUtil.isHexDigit(cArr2[i7])) {
                                i7++;
                            }
                            characterReader.f18579 = i7;
                            String m111142 = i7 > i5 ? CharacterReader.m11114(characterReader.f18580, characterReader.f18577, i5, i7 - i5) : "";
                            try {
                                int parseInt = Integer.parseInt(m111142, 16);
                                if (parseInt == 0 || !Character.isValidCodePoint(parseInt) || Character.isSurrogate((char) parseInt)) {
                                    borrowBuilder.append((char) 65533);
                                } else {
                                    borrowBuilder.appendCodePoint(parseInt);
                                }
                                if (!isEmpty()) {
                                    char current4 = characterReader.current();
                                    if (current4 == '\r') {
                                        advance();
                                        if (!isEmpty() && characterReader.current() == '\n') {
                                            advance();
                                        }
                                    } else {
                                        if (current4 != ' ' && current4 != '\t' && current4 != '\n' && current4 != '\r' && current4 != '\f') {
                                        }
                                        advance();
                                    }
                                }
                            } catch (NumberFormatException e) {
                                throw new IllegalArgumentException("Invalid escape sequence: ".concat(m111142), e);
                            }
                        }
                    }
                } else {
                    advance();
                }
                borrowBuilder.append((char) 65533);
            }
            borrowBuilder.append(consume);
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public String consumeElementSelector() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        while (!isEmpty()) {
            CharacterReader characterReader = this.f18630;
            char current = characterReader.current();
            if (current != '\\') {
                if (!matchesWord() && !characterReader.m11124(f18629)) {
                    break;
                }
                borrowBuilder.append(current);
                advance();
            } else {
                advance();
                if (isEmpty()) {
                    break;
                }
                borrowBuilder.append(consume());
            }
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public String consumeTo(String str) {
        return this.f18630.consumeTo(str);
    }

    public String consumeToAny(String... strArr) {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        loop0: while (!isEmpty()) {
            for (String str : strArr) {
                if (this.f18630.m11128(str)) {
                    break loop0;
                }
            }
            borrowBuilder.append(consume());
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public boolean consumeWhitespace() {
        boolean z = false;
        while (matchesWhitespace()) {
            advance();
            z = true;
        }
        return z;
    }

    public boolean isEmpty() {
        return this.f18630.isEmpty();
    }

    public boolean matchChomp(char c) {
        if (!this.f18630.m11119(c)) {
            return false;
        }
        consume();
        return true;
    }

    public boolean matchChomp(String str) {
        return this.f18630.m11121(str);
    }

    public boolean matches(char c) {
        return this.f18630.m11119(c);
    }

    public boolean matches(String str) {
        return this.f18630.m11128(str);
    }

    public boolean matchesAny(char... cArr) {
        return this.f18630.m11124(cArr);
    }

    public boolean matchesWhitespace() {
        return StringUtil.isWhitespace(this.f18630.current());
    }

    public boolean matchesWord() {
        return Character.isLetterOrDigit(this.f18630.current());
    }

    public String remainder() {
        return this.f18630.m11120();
    }

    public String toString() {
        return this.f18630.toString();
    }
}
