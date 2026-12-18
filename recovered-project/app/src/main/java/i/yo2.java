package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum yo2 extends mq2 {
    public yo2() {
        super("BeforeAttributeValue", 36);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        char consume = characterReader.consume();
        cp2 cp2Var = mq2.f9782;
        if (consume != 0) {
            if (consume != ' ') {
                if (consume != '\"') {
                    if (consume != '`') {
                        fo2 fo2Var = mq2.f9753;
                        if (consume == 65535) {
                            un2Var.m9502(this);
                        } else {
                            if (consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r') {
                                return;
                            }
                            if (consume != '&') {
                                if (consume != '\'') {
                                    switch (consume) {
                                        case '>':
                                            un2Var.m9503(this);
                                            break;
                                    }
                                } else {
                                    mq2Var = mq2.f9784;
                                }
                            }
                            characterReader.m11125();
                        }
                        un2Var.m9508();
                        un2Var.m9501(fo2Var);
                        return;
                    }
                    un2Var.m9503(this);
                    un2Var.f14762.m8846(characterReader.pos() - 1, characterReader.pos(), consume);
                } else {
                    mq2Var = mq2.f9783;
                }
                un2Var.m9501(mq2Var);
                return;
            }
            return;
        }
        un2Var.m9503(this);
        un2Var.f14762.m8846(characterReader.pos() - 1, characterReader.pos(), (char) 65533);
        un2Var.m9501(cp2Var);
    }
}
