package i;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.android.material.color.utilities.TonalPalette;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Node;
import org.jsoup.parser.TagSet;
import org.jsoup.safety.Safelist;
import org.jsoup.select.Evaluator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class si1 implements Function {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13489;

    public /* synthetic */ si1(int i2) {
        this.f13489 = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        TonalPalette tonalPalette;
        Double lambda$textHintInverse$161;
        TonalPalette tonalPalette2;
        Double lambda$shadow$47;
        TonalPalette tonalPalette3;
        Double lambda$onSurface$32;
        Double lambda$surfaceContainerHighest$30;
        TonalPalette tonalPalette4;
        Double lambda$primaryFixed$104;
        TonalPalette tonalPalette5;
        Double lambda$primaryFixedDim$107;
        TonalPalette tonalPalette6;
        switch (this.f13489) {
            case 0:
                tonalPalette = ((DynamicScheme) obj).neutralPalette;
                return tonalPalette;
            case 1:
                lambda$textHintInverse$161 = MaterialDynamicColors.lambda$textHintInverse$161((DynamicScheme) obj);
                return lambda$textHintInverse$161;
            case 2:
                tonalPalette2 = ((DynamicScheme) obj).neutralPalette;
                return tonalPalette2;
            case 3:
                lambda$shadow$47 = MaterialDynamicColors.lambda$shadow$47((DynamicScheme) obj);
                return lambda$shadow$47;
            case 4:
                tonalPalette3 = ((DynamicScheme) obj).neutralPalette;
                return tonalPalette3;
            case 5:
                lambda$onSurface$32 = MaterialDynamicColors.lambda$onSurface$32((DynamicScheme) obj);
                return lambda$onSurface$32;
            case 6:
                lambda$surfaceContainerHighest$30 = MaterialDynamicColors.lambda$surfaceContainerHighest$30((DynamicScheme) obj);
                return lambda$surfaceContainerHighest$30;
            case 7:
                tonalPalette4 = ((DynamicScheme) obj).primaryPalette;
                return tonalPalette4;
            case 8:
                lambda$primaryFixed$104 = MaterialDynamicColors.lambda$primaryFixed$104((DynamicScheme) obj);
                return lambda$primaryFixed$104;
            case 9:
                tonalPalette5 = ((DynamicScheme) obj).primaryPalette;
                return tonalPalette5;
            case 10:
                lambda$primaryFixedDim$107 = MaterialDynamicColors.lambda$primaryFixedDim$107((DynamicScheme) obj);
                return lambda$primaryFixedDim$107;
            case 11:
                tonalPalette6 = ((DynamicScheme) obj).tertiaryPalette;
                return tonalPalette6;
            case 12:
                return ((Node) obj).outerHtml();
            case 13:
                return new lj2((Evaluator) obj);
            case 14:
                wa2 wa2Var = Safelist.f18633;
                return new HashSet();
            case 15:
                wa2 wa2Var2 = Safelist.f18633;
                return new HashMap();
            case 16:
                wa2 wa2Var3 = Safelist.f18633;
                return new HashSet();
            case 17:
                wa2 wa2Var4 = Safelist.f18633;
                return new HashMap();
            case 18:
                return ((StringUtil.StringJoiner) obj).complete();
            case 19:
                return new WeakHashMap();
            case 20:
                TagSet tagSet = TagSet.f18624;
                return new HashMap();
            case 21:
                return new HashSet();
            case 22:
                return new Object();
            case 23:
                return new ArrayList();
            case 24:
                return new ConcurrentHashMap();
            case 25:
                return new ConcurrentHashMap();
            case 26:
                return new ConcurrentHashMap();
            default:
                return new ArrayList();
        }
    }
}
