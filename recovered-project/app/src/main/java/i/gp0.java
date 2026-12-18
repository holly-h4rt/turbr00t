package i;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class gp0 extends PagerAdapter {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f6270;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final FragmentManager f6272;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public FragmentTransaction f6271 = null;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Fragment f6273 = null;

    public gp0(FragmentManager fragmentManager) {
        this.f6272 = fragmentManager;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
        Fragment fragment = (Fragment) obj;
        FragmentTransaction fragmentTransaction = this.f6271;
        if (fragmentTransaction == null) {
            fragmentTransaction = this.f6272.beginTransaction();
            this.f6271 = fragmentTransaction;
        }
        fragmentTransaction.detach(fragment);
        if (fragment.equals(this.f6273)) {
            this.f6273 = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f6271;
        if (fragmentTransaction != null) {
            if (!this.f6270) {
                try {
                    this.f6270 = true;
                    fragmentTransaction.commitNowAllowingStateLoss();
                } finally {
                    this.f6270 = false;
                }
            }
            this.f6271 = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i2) {
        FragmentTransaction fragmentTransaction = this.f6271;
        FragmentManager fragmentManager = this.f6272;
        if (fragmentTransaction == null) {
            this.f6271 = fragmentManager.beginTransaction();
        }
        long j = i2;
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag("android:switcher:" + viewGroup.getId() + ":" + j);
        if (findFragmentByTag != null) {
            this.f6271.attach(findFragmentByTag);
        } else {
            findFragmentByTag = mo5683(i2);
            this.f6271.add(viewGroup.getId(), findFragmentByTag, "android:switcher:" + viewGroup.getId() + ":" + j);
        }
        if (findFragmentByTag != this.f6273) {
            findFragmentByTag.setMenuVisibility(false);
            findFragmentByTag.setUserVisibleHint(false);
        }
        return findFragmentByTag;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i2, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f6273;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.f6273.setUserVisibleHint(false);
            }
            fragment.setMenuVisibility(true);
            fragment.setUserVisibleHint(true);
            this.f6273 = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            mw.m7325(this, "ViewPager with adapter ", " requires a view id");
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public abstract Fragment mo5683(int i2);
}
