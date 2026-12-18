package i;

import android.view.View;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sp0 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f13575;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13576;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f13577;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f13578;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f13579;

    public sp0(int i2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f13576 = i2;
        this.f13577 = arrayList;
        this.f13579 = arrayList2;
        this.f13578 = arrayList3;
        this.f13575 = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i2 = 0; i2 < this.f13576; i2++) {
            View view = (View) this.f13577.get(i2);
            String str = (String) this.f13579.get(i2);
            u53 u53Var = i63.f7043;
            z53.m10316(view, str);
            z53.m10316((View) this.f13578.get(i2), (String) this.f13575.get(i2));
        }
    }
}
