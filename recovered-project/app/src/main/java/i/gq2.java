package i;

import org.jsoup.internal.StringUtil;
import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum gq2 extends mq2 {
    public gq2() {
        super("DoctypeInternalSubset", 67);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        fo2 fo2Var;
        char c;
        fd1 fd1Var = un2Var.f14760.f10324;
        loop0: while (true) {
            char c2 = 0;
            while (true) {
                char consume = characterReader.consume();
                if (consume == 0) {
                    un2Var.m9503(this);
                    consume = 65533;
                } else if (consume == '\"') {
                    fd1Var.m5367(consume);
                    c = 2;
                    if (c2 == 0) {
                        c2 = c;
                    } else if (c2 == 2) {
                        break;
                    }
                } else if (consume == '\'') {
                    fd1Var.m5367(consume);
                    c = 1;
                    if (c2 == 0) {
                        c2 = c;
                    } else if (c2 == 1) {
                        break;
                    }
                } else if (consume == '-') {
                    fd1Var.m5367(consume);
                    if (c2 == 3 && characterReader.m11122("->")) {
                        fd1Var.m5370("->");
                        break;
                    }
                } else if (consume == '<') {
                    fd1Var.m5367(consume);
                    if (c2 == 0) {
                        if (characterReader.m11122("!--")) {
                            fd1Var.m5370("!--");
                            c2 = 3;
                        } else if (characterReader.m11122("?")) {
                            fd1Var.m5367('?');
                            c2 = 4;
                        }
                    }
                } else if (consume == '?') {
                    fd1Var.m5367(consume);
                    if (c2 == 4 && characterReader.m11119('>')) {
                        characterReader.advance();
                        fd1Var.m5367('>');
                        break;
                    }
                } else {
                    fo2Var = mq2.f9753;
                    if (consume != ']') {
                        if (consume == 65535) {
                            un2Var.m9502(this);
                            break loop0;
                        }
                    } else if (c2 == 0) {
                        characterReader.m11118();
                        int i2 = characterReader.f18579;
                        int i3 = characterReader.f18574;
                        char[] cArr = characterReader.f18580;
                        int i4 = i2;
                        while (i4 < i3 && StringUtil.isWhitespace(cArr[i4])) {
                            i4++;
                        }
                        characterReader.f18579 = i4;
                        String m11114 = i4 > i2 ? CharacterReader.m11114(characterReader.f18580, characterReader.f18577, i2, i4 - i2) : "";
                        if (characterReader.m11119('>')) {
                            characterReader.advance();
                            break loop0;
                        } else {
                            fd1Var.m5367(consume);
                            fd1Var.m5370(m11114);
                        }
                    }
                }
                fd1Var.m5367(consume);
            }
        }
        un2Var.m9507();
        un2Var.m9501(fo2Var);
    }
}
