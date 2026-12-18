package i;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pn0 implements Callable {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Object f11761;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ int f11762;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ String f11763;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f11764;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Context f11765;

    public /* synthetic */ pn0(String str, Context context, Object obj, int i2, int i3) {
        this.f11764 = i3;
        this.f11763 = str;
        this.f11765 = context;
        this.f11761 = obj;
        this.f11762 = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f11764;
        int i3 = this.f11762;
        Object obj = this.f11761;
        Context context = this.f11765;
        String str = this.f11763;
        if (i2 != 0) {
            try {
                return sn0.m9182(str, context, (List) obj, i3);
            } catch (Throwable unused) {
                return new rn0(-3);
            }
        }
        Object[] objArr = {(mn0) obj};
        ArrayList arrayList = new ArrayList(1);
        Object obj2 = objArr[0];
        Objects.requireNonNull(obj2);
        arrayList.add(obj2);
        return sn0.m9182(str, context, Collections.unmodifiableList(arrayList), i3);
    }
}
