package kotlin.reflect.jvm.internal.impl.renderer;

import i.jj2;
import i.lq0;
import i.mq0;
import i.vs1;
import i.zw1;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class RenderingUtilsKt {
    public static final String render(FqNameUnsafe fqNameUnsafe) {
        fqNameUnsafe.getClass();
        return renderFqName(fqNameUnsafe.pathSegments());
    }

    public static final String render(Name name, boolean z) {
        name.getClass();
        String asStringStripSpecialMarkers = z ? name.asStringStripSpecialMarkers() : name.asString();
        asStringStripSpecialMarkers.getClass();
        return (!(z && name.isSpecial()) && shouldBeEscaped(asStringStripSpecialMarkers)) ? "`".concat(asStringStripSpecialMarkers).concat("`") : asStringStripSpecialMarkers;
    }

    public static /* synthetic */ String render$default(Name name, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        return render(name, z);
    }

    public static final String renderFlexibleMutabilityOrArrayElementVarianceType(String str, String str2, lq0 lq0Var, lq0 lq0Var2, mq0 mq0Var) {
        str.getClass();
        str2.getClass();
        lq0Var.getClass();
        lq0Var2.getClass();
        mq0Var.getClass();
        String str3 = (String) lq0Var.invoke();
        String replacePrefixesInTypeRepresentations = replacePrefixesInTypeRepresentations(str, vs1.m9737(str3, "Mutable"), str2, str3, vs1.m9737(str3, "(Mutable)"));
        if (replacePrefixesInTypeRepresentations != null) {
            return replacePrefixesInTypeRepresentations;
        }
        String replacePrefixesInTypeRepresentations2 = replacePrefixesInTypeRepresentations(str, vs1.m9737(str3, "MutableMap.MutableEntry"), str2, vs1.m9737(str3, "Map.Entry"), vs1.m9737(str3, "(Mutable)Map.(Mutable)Entry"));
        if (replacePrefixesInTypeRepresentations2 != null) {
            return replacePrefixesInTypeRepresentations2;
        }
        String str4 = (String) lq0Var2.invoke();
        StringBuilder m10436 = zw1.m10436(str4);
        m10436.append((String) mq0Var.invoke("Array<"));
        String sb = m10436.toString();
        StringBuilder m104362 = zw1.m10436(str4);
        m104362.append((String) mq0Var.invoke("Array<out "));
        String sb2 = m104362.toString();
        StringBuilder m104363 = zw1.m10436(str4);
        m104363.append((String) mq0Var.invoke("Array<(out) "));
        String replacePrefixesInTypeRepresentations3 = replacePrefixesInTypeRepresentations(str, sb, str2, sb2, m104363.toString());
        if (replacePrefixesInTypeRepresentations3 == null) {
            return null;
        }
        return replacePrefixesInTypeRepresentations3;
    }

    public static /* synthetic */ String renderFlexibleMutabilityOrArrayElementVarianceType$default(String str, String str2, lq0 lq0Var, lq0 lq0Var2, mq0 mq0Var, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            mq0Var = new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.RenderingUtilsKt$$Lambda$0
                @Override // i.mq0
                public Object invoke(Object obj2) {
                    String renderFlexibleMutabilityOrArrayElementVarianceType$lambda$0;
                    renderFlexibleMutabilityOrArrayElementVarianceType$lambda$0 = RenderingUtilsKt.renderFlexibleMutabilityOrArrayElementVarianceType$lambda$0((String) obj2);
                    return renderFlexibleMutabilityOrArrayElementVarianceType$lambda$0;
                }
            };
        }
        return renderFlexibleMutabilityOrArrayElementVarianceType(str, str2, lq0Var, lq0Var2, mq0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String renderFlexibleMutabilityOrArrayElementVarianceType$lambda$0(String str) {
        str.getClass();
        return str;
    }

    public static final String renderFqName(List<Name> list) {
        list.getClass();
        StringBuilder sb = new StringBuilder();
        for (Name name : list) {
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(render$default(name, false, 1, null));
        }
        return sb.toString();
    }

    public static final String replacePrefixesInTypeRepresentations(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        if (jj2.m6307(str, str2, false) && jj2.m6307(str3, str4, false)) {
            String substring = str.substring(str2.length());
            String substring2 = str3.substring(str4.length());
            String concat = str5.concat(substring);
            if (substring.equals(substring2)) {
                return concat;
            }
            if (typeStringsDifferOnlyInNullability(substring, substring2)) {
                return concat.concat("!");
            }
        }
        return null;
    }

    private static final boolean shouldBeEscaped(String str) {
        if (!KeywordStringsGenerated.KEYWORDS.contains(str)) {
            int i2 = 0;
            while (true) {
                if (i2 >= str.length()) {
                    if (str.length() == 0 || !Character.isJavaIdentifierStart(str.codePointAt(0))) {
                        break;
                    }
                    return false;
                }
                char charAt = str.charAt(i2);
                if (!Character.isLetterOrDigit(charAt) && charAt != '_') {
                    break;
                }
                i2++;
            }
        }
        return true;
    }

    public static final boolean typeStringsDifferOnlyInNullability(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!str.equals(jj2.m6308(str2, "?", "")) && (!jj2.m6306(str2, "?", false) || !str.concat("?").equals(str2))) {
            if (!("(" + str + ")?").equals(str2)) {
                return false;
            }
        }
        return true;
    }
}
