package i;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u73 extends gp0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public SparseArray f14480;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public ArrayList f14481;

    @Override // i.gp0, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
        this.f14480.remove(i2);
        super.destroyItem(viewGroup, i2, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f14481.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i2) {
        return i2 < 0 ? "" : (CharSequence) this.f14481.get(i2);
    }

    @Override // i.gp0, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i2) {
        Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i2);
        this.f14480.put(i2, fragment);
        return fragment;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9451(xq2 xq2Var, int i2, String str) {
        this.f14480.put(i2, xq2Var);
        this.f14481.add(str);
    }

    @Override // i.gp0
    /* renamed from: ۦۖ۫ */
    public final Fragment mo5683(int i2) {
        return i2 < 0 ? new Fragment() : (Fragment) this.f14480.get(i2);
    }
}
