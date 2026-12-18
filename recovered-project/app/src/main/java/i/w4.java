package i;

import com.frostwire.jlibtorrent.AddTorrentParams;
import com.frostwire.jlibtorrent.TcpEndpoint;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.android.material.color.utilities.TonalPalette;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.parser.TokenQueue;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class w4 implements Function {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15546;

    public /* synthetic */ w4(int i2) {
        this.f15546 = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ConcurrentHashMap concurrentHashMap;
        TonalPalette tonalPalette;
        TonalPalette tonalPalette2;
        Double lambda$onSecondary$71;
        TonalPalette tonalPalette3;
        Double lambda$secondary$68;
        TonalPalette tonalPalette4;
        Double lambda$surfaceContainerLowest$22;
        TonalPalette tonalPalette5;
        Double lambda$outline$43;
        TonalPalette tonalPalette6;
        TonalPalette tonalPalette7;
        Double lambda$surfaceTint$51;
        TonalPalette tonalPalette8;
        Double lambda$onSecondaryFixed$124;
        TonalPalette tonalPalette9;
        Double lambda$inverseOnSurface$40;
        TonalPalette tonalPalette10;
        switch (this.f15546) {
            case 0:
                return AddTorrentParams.m2711((TcpEndpoint) obj);
            case 1:
                return Collections.unmodifiableList((List) obj);
            case 2:
                Node node = (Node) obj;
                List list = Element.f18517;
                return node instanceof TextNode ? ((TextNode) node).getWholeText() : node.nameIs("br") ? "\n" : "";
            case 3:
                return TokenQueue.escapeCssIdentifier((String) obj);
            case 4:
                return ((Element) obj).html();
            case 5:
                return ((Element) obj).text();
            case 6:
                return new ArrayList();
            case 7:
                return new HashSet();
            case 8:
                return new HashMap();
            case 9:
                return new IdentityHashMap();
            case 10:
                concurrentHashMap = new ConcurrentHashMap();
                break;
            case 11:
                concurrentHashMap = new ConcurrentHashMap();
                break;
            case 12:
                return new ArrayList();
            case 13:
                tonalPalette = ((DynamicScheme) obj).neutralPalette;
                return tonalPalette;
            case 14:
                tonalPalette2 = ((DynamicScheme) obj).secondaryPalette;
                return tonalPalette2;
            case 15:
                lambda$onSecondary$71 = MaterialDynamicColors.lambda$onSecondary$71((DynamicScheme) obj);
                return lambda$onSecondary$71;
            case 16:
                tonalPalette3 = ((DynamicScheme) obj).secondaryPalette;
                return tonalPalette3;
            case 17:
                lambda$secondary$68 = MaterialDynamicColors.lambda$secondary$68((DynamicScheme) obj);
                return lambda$secondary$68;
            case 18:
                tonalPalette4 = ((DynamicScheme) obj).neutralPalette;
                return tonalPalette4;
            case 19:
                lambda$surfaceContainerLowest$22 = MaterialDynamicColors.lambda$surfaceContainerLowest$22((DynamicScheme) obj);
                return lambda$surfaceContainerLowest$22;
            case 20:
                tonalPalette5 = ((DynamicScheme) obj).neutralVariantPalette;
                return tonalPalette5;
            case 21:
                lambda$outline$43 = MaterialDynamicColors.lambda$outline$43((DynamicScheme) obj);
                return lambda$outline$43;
            case 22:
                tonalPalette6 = ((DynamicScheme) obj).neutralPalette;
                return tonalPalette6;
            case 23:
                tonalPalette7 = ((DynamicScheme) obj).primaryPalette;
                return tonalPalette7;
            case 24:
                lambda$surfaceTint$51 = MaterialDynamicColors.lambda$surfaceTint$51((DynamicScheme) obj);
                return lambda$surfaceTint$51;
            case 25:
                tonalPalette8 = ((DynamicScheme) obj).secondaryPalette;
                return tonalPalette8;
            case 26:
                lambda$onSecondaryFixed$124 = MaterialDynamicColors.lambda$onSecondaryFixed$124((DynamicScheme) obj);
                return lambda$onSecondaryFixed$124;
            case 27:
                tonalPalette9 = ((DynamicScheme) obj).neutralPalette;
                return tonalPalette9;
            case 28:
                lambda$inverseOnSurface$40 = MaterialDynamicColors.lambda$inverseOnSurface$40((DynamicScheme) obj);
                return lambda$inverseOnSurface$40;
            default:
                tonalPalette10 = ((DynamicScheme) obj).tertiaryPalette;
                return tonalPalette10;
        }
        return Collections.newSetFromMap(concurrentHashMap);
    }
}
