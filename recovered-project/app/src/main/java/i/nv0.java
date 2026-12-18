package i;

import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum nv0 extends qv0 {
    public nv0() {
        super("Text", 6);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (((Token$TokenType) u0Var.f14322) == Token$TokenType.Character) {
            htmlTreeBuilder.m11161((ln2) u0Var, false);
        } else {
            if (u0Var.m9416()) {
                htmlTreeBuilder.m11135(this);
                htmlTreeBuilder.mo8906();
                qv0 qv0Var = htmlTreeBuilder.f18587;
                htmlTreeBuilder.f18590 = qv0Var;
                if (qv0Var == qv0.f12527) {
                    htmlTreeBuilder.f18590 = qv0.f12526;
                }
                return htmlTreeBuilder.mo8899(u0Var);
            }
            if (u0Var.m9412()) {
                htmlTreeBuilder.mo8906();
                htmlTreeBuilder.f18590 = htmlTreeBuilder.f18587;
            }
        }
        return true;
    }
}
