package i;

import java.util.function.Consumer;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class xa implements Consumer {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f16156;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16157;

    public /* synthetic */ xa(Object obj, int i2) {
        this.f16157 = i2;
        this.f16156 = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f16157;
        Object obj2 = this.f16156;
        if (i2 != 0) {
            ((Elements) obj2).add((Element) obj);
            return;
        }
        ib ibVar = (ib) obj2;
        ibVar.f7148 = null;
        ibVar.m6093((String) obj);
    }
}
