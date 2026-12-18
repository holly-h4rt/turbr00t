package i;

import java.util.Arrays;
import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum cp2 extends mq2 {
    public cp2() {
        super("AttributeValue_unquoted", 39);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x006a. Please report as an issue. */
    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        int pos = characterReader.pos();
        characterReader.m11118();
        int i2 = characterReader.f18579;
        int i3 = characterReader.f18574;
        char[] cArr = characterReader.f18580;
        int i4 = i2;
        while (i4 < i3) {
            if (Arrays.binarySearch(mq2.f9811, cArr[i4]) >= 0) {
                break;
            } else {
                i4++;
            }
        }
        String m11117 = characterReader.m11117(i2, i4);
        if (m11117.length() > 0) {
            rn2 rn2Var = un2Var.f14762;
            int pos2 = characterReader.pos();
            rn2Var.f12986.m5370(m11117);
            rn2Var.m8843(pos, pos2);
        }
        int pos3 = characterReader.pos();
        char consume = characterReader.consume();
        if (consume == 0) {
            un2Var.m9503(this);
            un2Var.f14762.m8846(pos3, characterReader.pos(), (char) 65533);
            return;
        }
        if (consume != ' ') {
            if (consume != '\"' && consume != '`') {
                fo2 fo2Var = mq2.f9753;
                if (consume == 65535) {
                    un2Var.m9502(this);
                } else if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r') {
                    if (consume == '&') {
                        int[] m9513 = un2Var.m9513('>', true);
                        rn2 rn2Var2 = un2Var.f14762;
                        if (m9513 != null) {
                            rn2Var2.m8848(pos3, characterReader.pos(), m9513);
                            return;
                        } else {
                            rn2Var2.m8846(pos3, characterReader.pos(), '&');
                            return;
                        }
                    }
                    if (consume != '\'') {
                        switch (consume) {
                            case '<':
                            case '=':
                                break;
                            case '>':
                                un2Var.m9508();
                                break;
                            default:
                                un2Var.f14762.m8846(pos3, characterReader.pos(), consume);
                                return;
                        }
                    }
                }
                un2Var.m9501(fo2Var);
                return;
            }
            un2Var.m9503(this);
            un2Var.f14762.m8846(pos3, characterReader.pos(), consume);
            return;
        }
        un2Var.m9501(mq2.f9789);
    }
}
