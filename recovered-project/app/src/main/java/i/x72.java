package i;

import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.xml.sax.SAXException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class x72 extends w82 implements u82 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f16118;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public String f16119;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public Boolean f16120;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public Matrix f16121;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public List f16122 = new ArrayList();

    @Override // i.u82
    /* renamed from: ۦۖۦ */
    public final void mo6206(y82 y82Var) {
        if (y82Var instanceof p82) {
            this.f16122.add(y82Var);
            return;
        }
        throw new SAXException("Gradient elements cannot contain " + y82Var + " elements.");
    }

    @Override // i.u82
    /* renamed from: ۦۖ۫ */
    public final List mo7634() {
        return this.f16122;
    }
}
