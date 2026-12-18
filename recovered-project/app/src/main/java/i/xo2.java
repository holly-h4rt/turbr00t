package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum xo2 extends mq2 {
    public xo2() {
        super("AfterAttributeName", 35);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0030. Please report as an issue. */
    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        rn2 rn2Var;
        int pos;
        mq2 mq2Var;
        char consume = characterReader.consume();
        wo2 wo2Var = mq2.f9781;
        if (consume == 0) {
            un2Var.m9503(this);
            rn2Var = un2Var.f14762;
            int pos2 = characterReader.pos() - 1;
            pos = characterReader.pos();
            rn2Var.f12985.m5367((char) 65533);
            if (rn2Var.f12979) {
                int i2 = rn2Var.f12983;
                if (i2 > -1) {
                    pos2 = i2;
                }
                rn2Var.f12983 = pos2;
                rn2Var.f12984 = pos;
            }
        } else {
            if (consume == ' ') {
                return;
            }
            if (consume != '\"' && consume != '\'') {
                if (consume != '/') {
                    fo2 fo2Var = mq2.f9753;
                    if (consume == 65535) {
                        un2Var.m9502(this);
                    } else if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r') {
                        switch (consume) {
                            case '<':
                                break;
                            case '=':
                                mq2Var = mq2.f9780;
                                break;
                            case '>':
                                un2Var.m9508();
                                break;
                            default:
                                un2Var.f14762.m8850();
                                characterReader.m11125();
                                break;
                        }
                    } else {
                        return;
                    }
                    un2Var.m9501(fo2Var);
                    return;
                }
                mq2Var = mq2.f9778;
                un2Var.m9501(mq2Var);
                return;
            }
            un2Var.m9503(this);
            un2Var.f14762.m8850();
            rn2Var = un2Var.f14762;
            int pos3 = characterReader.pos() - 1;
            pos = characterReader.pos();
            rn2Var.f12985.m5367(consume);
            if (rn2Var.f12979) {
                int i3 = rn2Var.f12983;
                if (i3 > -1) {
                    pos3 = i3;
                }
                rn2Var.f12983 = pos3;
                rn2Var.f12984 = pos;
            }
        }
        un2Var.m9501(wo2Var);
    }
}
