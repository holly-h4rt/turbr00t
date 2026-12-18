package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum vo2 extends mq2 {
    public vo2() {
        super("BeforeAttributeName", 33);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x002f. Please report as an issue. */
    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char consume = characterReader.consume();
        wo2 wo2Var = mq2.f9781;
        if (consume == 0) {
            characterReader.m11125();
            un2Var.m9503(this);
            un2Var.f14762.m8850();
        } else {
            if (consume == ' ') {
                return;
            }
            if (consume != '\"' && consume != '\'') {
                if (consume == '/') {
                    un2Var.m9501(mq2.f9778);
                    return;
                }
                fo2 fo2Var = mq2.f9753;
                if (consume == 65535) {
                    un2Var.m9502(this);
                } else if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r') {
                    switch (consume) {
                        case '=':
                            break;
                        case '>':
                            un2Var.m9508();
                            break;
                        case '?':
                            if (un2Var.f14762 instanceof sn2) {
                                return;
                            }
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
            un2Var.m9503(this);
            un2Var.f14762.m8850();
            rn2 rn2Var = un2Var.f14762;
            int pos = characterReader.pos() - 1;
            int pos2 = characterReader.pos();
            rn2Var.f12985.m5367(consume);
            if (rn2Var.f12979) {
                int i2 = rn2Var.f12983;
                if (i2 > -1) {
                    pos = i2;
                }
                rn2Var.f12983 = pos;
                rn2Var.f12984 = pos2;
            }
        }
        un2Var.m9501(wo2Var);
    }
}
