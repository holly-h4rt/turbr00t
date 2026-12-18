package i;

import java.util.Iterator;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum pv0 extends qv0 {
    public pv0() {
        super("InTableText", 8);
    }

    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        if (((Token$TokenType) u0Var.f14322) == Token$TokenType.Character) {
            htmlTreeBuilder.f18596.add(new ln2((ln2) u0Var));
            return true;
        }
        if (htmlTreeBuilder.f18596.size() > 0) {
            u0 u0Var2 = htmlTreeBuilder.f13073;
            Iterator it = htmlTreeBuilder.f18596.iterator();
            while (it.hasNext()) {
                ln2 ln2Var = (ln2) it.next();
                htmlTreeBuilder.f13073 = ln2Var;
                if (qv0.m8699(ln2Var)) {
                    htmlTreeBuilder.m11161(ln2Var, false);
                } else {
                    htmlTreeBuilder.m11135(this);
                    boolean inSorted = StringUtil.inSorted(htmlTreeBuilder.m8910().normalName(), bd3.f3211);
                    mv0 mv0Var = qv0.f12526;
                    if (inSorted) {
                        htmlTreeBuilder.O = true;
                        mv0Var.mo3549(ln2Var, htmlTreeBuilder);
                        htmlTreeBuilder.O = false;
                    } else {
                        mv0Var.mo3549(ln2Var, htmlTreeBuilder);
                    }
                }
            }
            htmlTreeBuilder.f13073 = u0Var2;
            htmlTreeBuilder.f18596.clear();
        }
        htmlTreeBuilder.f18590 = htmlTreeBuilder.f18587;
        return htmlTreeBuilder.mo8899(u0Var);
    }
}
