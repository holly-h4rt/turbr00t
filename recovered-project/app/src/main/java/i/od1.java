package i;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class od1 implements wc0 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f10669;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Drawable f10670;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f10672;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int f10673;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public r60 f10674;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final DrawerLayout f10675;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final d2 f10676;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final tc0 f10677;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f10668 = true;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f10671 = false;

    public od1(MainActivity mainActivity, MainActivity mainActivity2, DrawerLayout drawerLayout, Toolbar toolbar) {
        d2 drawerToggleDelegate;
        this.f10672 = mainActivity;
        if (toolbar != null) {
            drawerToggleDelegate = new t80(toolbar);
            this.f10676 = drawerToggleDelegate;
            toolbar.setNavigationOnClickListener(new c2(this, 0));
        } else {
            drawerToggleDelegate = mainActivity2.getDrawerToggleDelegate();
            this.f10676 = drawerToggleDelegate;
        }
        this.f10675 = drawerLayout;
        this.f10669 = R.string.navigation_drawer_open;
        this.f10673 = R.string.navigation_drawer_close;
        this.f10677 = new tc0(drawerToggleDelegate.mo4188());
        this.f10670 = drawerToggleDelegate.mo4191();
    }

    @Override // i.wc0
    public final void onDrawerClosed(View view) {
        MainActivity mainActivity = this.f10672;
        m7652(0.0f);
        if (this.f10668) {
            this.f10676.mo4190(this.f10669);
        }
        try {
            if (this.f10668) {
                int i2 = MainActivity.f17890;
                MainActivity.m10776(mainActivity.m10779(R.id.action_add_torrent), d43.f4106.get());
            }
        } catch (Throwable unused) {
        }
        mainActivity.f17908.m11201(true);
        to1 to1Var = mainActivity.f17923;
        if (to1Var == null || !to1Var.f14202.get()) {
            return;
        }
        mainActivity.f17923.m9370(false);
        new sg1(mainActivity, true, false).execute();
    }

    @Override // i.wc0
    public final void onDrawerOpened(View view) {
        m7652(1.0f);
        if (this.f10668) {
            this.f10676.mo4190(this.f10673);
        }
        this.f10672.f17908.m11201(true);
    }

    @Override // i.wc0
    public final void onDrawerSlide(View view, float f) {
        m7652(Math.min(1.0f, Math.max(0.0f, f)));
    }

    @Override // i.wc0
    public final void onDrawerStateChanged(int i2) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7650(boolean z) {
        if (z != this.f10668) {
            if (z) {
                m7651(this.f10677, this.f10675.isDrawerOpen(8388611) ? this.f10673 : this.f10669);
            } else {
                m7651(this.f10670, 0);
            }
            this.f10668 = z;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7651(Drawable drawable, int i2) {
        boolean z = this.f10671;
        d2 d2Var = this.f10676;
        if (!z && !d2Var.mo4192()) {
            this.f10671 = true;
        }
        d2Var.mo4189(drawable, i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7652(float f) {
        tc0 tc0Var = this.f10677;
        if (f == 1.0f) {
            if (!tc0Var.f13958) {
                tc0Var.f13958 = true;
                tc0Var.invalidateSelf();
            }
        } else if (f == 0.0f && tc0Var.f13958) {
            tc0Var.f13958 = false;
            tc0Var.invalidateSelf();
        }
        tc0Var.m9299(f);
    }
}
