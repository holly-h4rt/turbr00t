package i;

import acr.browser.lightning.activity.PageResourceListActivity;
import android.net.Uri;
import android.view.View;
import com.aspsine.multithreaddownload.core.Pair;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class oy2 implements n9 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Object f11405;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f11406;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f11407;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f11408;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f11409;

    public /* synthetic */ oy2(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f11408 = i2;
        this.f11407 = obj;
        this.f11409 = obj2;
        this.f11406 = obj3;
        this.f11405 = obj4;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f11408;
        Object obj2 = this.f11405;
        Object obj3 = this.f11406;
        Object obj4 = this.f11409;
        Object obj5 = this.f11407;
        if (i2 == 0) {
            ((lz2) obj5).m7143((az2) obj4, (r41) obj3, (Uri) obj2);
        } else if (i2 != 1) {
            ((PageResourceListActivity) obj5).lambda$showInfo$9((ai) obj4, (mi1) obj3, (View) obj2, (Pair) obj);
        } else {
            ((lz2) obj5).m7142((az2) obj4, (r41) obj3, (Uri) obj2);
        }
    }
}
