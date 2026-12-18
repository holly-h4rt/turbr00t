package i;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum sp2 extends mq2 {
    public sp2() {
        super("AfterDoctypeName", 54);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        mq2 mq2Var2;
        boolean isEmpty = characterReader.isEmpty();
        fo2 fo2Var = mq2.f9753;
        if (isEmpty) {
            un2Var.m9502(this);
            un2Var.f14760.f10323 = true;
            un2Var.m9507();
            un2Var.m9501(fo2Var);
            return;
        }
        if (characterReader.m11124('\t', '\n', '\r', '\f', ' ')) {
            characterReader.advance();
            return;
        }
        if (characterReader.m11119('>')) {
            un2Var.m9507();
            un2Var.m9512(fo2Var);
            return;
        }
        Document.OutputSettings.Syntax syntax = un2Var.f14772;
        nn2 nn2Var = un2Var.f14760;
        if (syntax != Document.OutputSettings.Syntax.xml || !characterReader.m11119('[')) {
            if (characterReader.m11121(DocumentType.PUBLIC_KEY)) {
                nn2Var.f10319 = DocumentType.PUBLIC_KEY;
                mq2Var2 = mq2.f9800;
            } else if (characterReader.m11121(DocumentType.SYSTEM_KEY)) {
                nn2Var.f10319 = DocumentType.SYSTEM_KEY;
                mq2Var2 = mq2.f9795;
            } else {
                un2Var.m9503(this);
                nn2Var.f10323 = true;
                mq2Var = mq2.f9816;
            }
            un2Var.m9501(mq2Var2);
            return;
        }
        nn2Var.f10325 = true;
        mq2Var = mq2.f9820;
        un2Var.m9512(mq2Var);
    }
}
