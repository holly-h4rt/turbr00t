package i;

import android.content.Context;
import java.util.function.Function;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class uy0 implements Function {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f14917;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14918;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f14919;

    public /* synthetic */ uy0(int i2, Object obj, Object obj2) {
        this.f14918 = i2;
        this.f14917 = obj;
        this.f14919 = obj2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i2 = this.f14918;
        Object obj2 = this.f14919;
        Object obj3 = this.f14917;
        if (i2 != 0) {
            return Boolean.valueOf(((qj2) obj3).f12343.m11181((Element) obj2, (Node) obj));
        }
        try {
            return rz0.m8956((Context) obj3, (String) obj2);
        } catch (Exception unused) {
            return null;
        }
    }
}
