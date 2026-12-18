package i;

import java.util.function.BinaryOperator;
import org.jsoup.internal.SoftPool;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class bj2 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        StringUtil.StringJoiner stringJoiner = (StringUtil.StringJoiner) obj;
        SoftPool softPool = StringUtil.f18484;
        stringJoiner.append(((StringUtil.StringJoiner) obj2).complete());
        return stringJoiner;
    }
}
