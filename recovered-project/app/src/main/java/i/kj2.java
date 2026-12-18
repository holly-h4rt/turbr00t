package i;

import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Evaluator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kj2 extends qj2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ int f8449;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj2(Evaluator evaluator, int i2) {
        super(evaluator);
        this.f8449 = i2;
    }

    public final String toString() {
        int i2 = this.f8449;
        Evaluator evaluator = this.f12343;
        return i2 != 0 ? i2 != 1 ? String.format(":not(%s)", evaluator) : String.format(":is(%s)", evaluator) : String.format("%s ", evaluator);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r4 != r5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0017, code lost:
    
        r5 = r5.parent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (r5 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        if (m8549(r4, r5) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        if (r5 == r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0027, code lost:
    
        return false;
     */
    @Override // i.qj2
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo6555(Element element, Node node) {
        int i2 = this.f8449;
        if (i2 != 0) {
            return i2 != 1 ? true ^ m8549(element, node) : this.f12343.m11181(element, node);
        }
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int mo6556() {
        int i2 = this.f8449;
        int mo6556 = this.f12343.mo6556();
        return i2 != 0 ? mo6556 + 2 : mo6556 << 3;
    }
}
