package i;

import acr.browser.lightning.view.Barcode;
import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.WeakHashMap;
import java.util.function.Supplier;
import org.jsoup.internal.SoftPool;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Entities;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.NodeIterator;
import org.jsoup.nodes.TextNode;
import org.jsoup.parser.CharacterReader;
import org.jsoup.select.Elements;
import org.jsoup.select.Nodes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class up implements Supplier {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14803;

    public /* synthetic */ up(int i2) {
        this.f14803 = i2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i2;
        switch (this.f14803) {
            case 0:
                SoftPool softPool = CharacterReader.f18572;
                return new String[512];
            case 1:
                SoftPool softPool2 = CharacterReader.f18572;
                i2 = 2048;
                break;
            case 2:
                return new Nodes();
            case 3:
                return new Elements();
            case 4:
                ThreadLocal threadLocal = Entities.f18523;
                i2 = 2;
                break;
            case 5:
                return new byte[8192];
            case 6:
                return new SoftReference(new ArrayDeque());
            case 7:
                SoftPool softPool3 = StringUtil.f18484;
                return new StringBuilder(Barcode.UPC_E);
            case 8:
                return new WeakHashMap();
            default:
                return new NodeIterator(new TextNode(""), Node.class);
        }
        return new char[i2];
    }
}
