package i;

import java.util.Iterator;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.NodeInternals;
import org.jsoup.nodes.Range;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Token$TokenType;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class qv0 {
    public static final yu0 O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final lv0 f12525;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final mv0 f12526;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final nv0 f12527;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final cv0 f12528;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final iv0 f12529;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final kv0 f12530;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final jv0 f12531;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final /* synthetic */ qv0[] f12532;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final dv0 f12533;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static final ev0 f12534;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final av0 f12535;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final bv0 f12536;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static final fv0 f12537;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final gv0 f12538;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final tu0 f12539;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final uu0 f12540;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final su0 f12541;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final xu0 f12542;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static final zu0 f12543;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final vu0 f12544;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final wu0 f12545;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final ov0 f12546;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final pv0 f12547;

    static {
        cv0 cv0Var = new cv0();
        f12528 = cv0Var;
        iv0 iv0Var = new iv0();
        f12529 = iv0Var;
        jv0 jv0Var = new jv0();
        f12531 = jv0Var;
        kv0 kv0Var = new kv0();
        f12530 = kv0Var;
        lv0 lv0Var = new lv0();
        f12525 = lv0Var;
        mv0 mv0Var = new mv0();
        f12526 = mv0Var;
        nv0 nv0Var = new nv0();
        f12527 = nv0Var;
        ov0 ov0Var = new ov0();
        f12546 = ov0Var;
        pv0 pv0Var = new pv0();
        f12547 = pv0Var;
        su0 su0Var = new su0();
        f12541 = su0Var;
        tu0 tu0Var = new tu0();
        f12539 = tu0Var;
        uu0 uu0Var = new uu0();
        f12540 = uu0Var;
        vu0 vu0Var = new vu0();
        f12544 = vu0Var;
        wu0 wu0Var = new wu0();
        f12545 = wu0Var;
        xu0 xu0Var = new xu0();
        f12542 = xu0Var;
        yu0 yu0Var = new yu0();
        O = yu0Var;
        zu0 zu0Var = new zu0();
        f12543 = zu0Var;
        av0 av0Var = new av0();
        f12535 = av0Var;
        bv0 bv0Var = new bv0();
        f12536 = bv0Var;
        dv0 dv0Var = new dv0();
        f12533 = dv0Var;
        ev0 ev0Var = new ev0();
        f12534 = ev0Var;
        fv0 fv0Var = new fv0();
        f12537 = fv0Var;
        gv0 gv0Var = new gv0();
        f12538 = gv0Var;
        f12532 = new qv0[]{cv0Var, iv0Var, jv0Var, kv0Var, lv0Var, mv0Var, nv0Var, ov0Var, pv0Var, su0Var, tu0Var, uu0Var, vu0Var, wu0Var, xu0Var, yu0Var, zu0Var, av0Var, bv0Var, dv0Var, ev0Var, fv0Var, gv0Var};
        String.valueOf((char) 0);
    }

    public static qv0 valueOf(String str) {
        return (qv0) Enum.valueOf(qv0.class, str);
    }

    public static qv0[] values() {
        return (qv0[]) f12532.clone();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m8698(qn2 qn2Var, HtmlTreeBuilder htmlTreeBuilder, mq2 mq2Var) {
        if (mq2Var != null) {
            htmlTreeBuilder.f13077.m9501(mq2Var);
        }
        htmlTreeBuilder.f18587 = htmlTreeBuilder.f18590;
        htmlTreeBuilder.f18590 = f12527;
        htmlTreeBuilder.m11154(qn2Var);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m8699(u0 u0Var) {
        if (((Token$TokenType) u0Var.f14322) == Token$TokenType.Character) {
            return StringUtil.isBlank(((ln2) u0Var).f9061.m5364());
        }
        return false;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m8700(qn2 qn2Var, Element element) {
        if (qn2Var.f12974 != null) {
            qn2Var.m8844(qn2Var.f12978.f13074);
            Iterator<Attribute> it = qn2Var.f12974.iterator();
            while (it.hasNext()) {
                Attribute next = it.next();
                Attributes attributes = element.attributes();
                if (!attributes.hasKey(next.getKey())) {
                    Range.AttributeRange sourceRange = next.sourceRange();
                    attributes.put(next);
                    NodeInternals.attributeRange(attributes, next.getKey(), sourceRange);
                }
            }
        }
    }

    /* renamed from: ۦۖۢ */
    public abstract boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder);
}
