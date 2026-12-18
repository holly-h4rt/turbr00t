package i;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.ViewUtils;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d8 implements tr1, d2, gl1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4268;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ n8 f4269;

    public /* synthetic */ d8(n8 n8Var, int i2) {
        this.f4268 = i2;
        this.f4269 = n8Var;
    }

    @Override // i.tr1
    public ac3 onApplyWindowInsets(View view, ac3 ac3Var) {
        boolean z;
        int m3444 = ac3Var.m3444();
        int m34442 = ac3Var.m3444();
        n8 n8Var = this.f4269;
        ActionBarContextView actionBarContextView = n8Var.f10055;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n8Var.f10055.getLayoutParams();
            boolean z2 = false;
            if (n8Var.f10055.isShown()) {
                if (n8Var.f10087 == null) {
                    n8Var.f10087 = new Rect();
                    n8Var.f10088 = new Rect();
                }
                Rect rect = n8Var.f10087;
                Rect rect2 = n8Var.f10088;
                rect.set(ac3Var.m3446(), ac3Var.m3444(), ac3Var.m3448(), ac3Var.m3447());
                j21 mo8815 = ac3Var.f2670.mo8815(2);
                ViewUtils.computeFitSystemWindows(n8Var.f10081, rect, rect2);
                j21 m6189 = j21.m6189(Math.max(0, mo8815.f7524 - rect2.left), Math.max(0, mo8815.f7523 - rect2.top), Math.max(0, mo8815.f7525 - rect2.right), Math.max(0, mo8815.f7522 - rect2.bottom));
                int i2 = m6189.f7525;
                int i3 = marginLayoutParams.leftMargin;
                int i4 = m6189.f7524;
                if (i3 == i4 && marginLayoutParams.rightMargin == i2) {
                    z = false;
                } else {
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i2;
                    z = true;
                }
                n8Var.f10055.setPaddingForInsets(rect.left - i4, rect.top, rect.right - i2, 0);
                if (!n8Var.f10077 && rect.top > 0) {
                    m34442 = 0;
                }
                z2 = z;
            }
            if (z2) {
                n8Var.f10055.setLayoutParams(marginLayoutParams);
            }
        }
        if (m3444 != m34442) {
            ac3Var = ac3Var.m3443(ac3Var.m3446(), m34442, ac3Var.m3448(), ac3Var.m3447());
        }
        return i63.m6035(view, ac3Var);
    }

    @Override // i.gl1
    public void onCloseMenu(tk1 tk1Var, boolean z) {
        m8 m8Var;
        int i2 = this.f4268;
        n8 n8Var = this.f4269;
        if (i2 == 2) {
            n8Var.m7514(tk1Var);
            return;
        }
        tk1 rootMenu = tk1Var.getRootMenu();
        int i3 = 0;
        boolean z2 = rootMenu != tk1Var;
        if (z2) {
            tk1Var = rootMenu;
        }
        m8[] m8VarArr = n8Var.f10069;
        int length = m8VarArr != null ? m8VarArr.length : 0;
        while (true) {
            if (i3 < length) {
                m8Var = m8VarArr[i3];
                if (m8Var != null && m8Var.f9476 == tk1Var) {
                    break;
                } else {
                    i3++;
                }
            } else {
                m8Var = null;
                break;
            }
        }
        if (m8Var != null) {
            if (!z2) {
                n8Var.m7515(m8Var, z);
            } else {
                n8Var.m7497(m8Var.f9478, m8Var, rootMenu);
                n8Var.m7515(m8Var, true);
            }
        }
    }

    @Override // i.gl1
    public boolean onOpenSubMenu(tk1 tk1Var) {
        Window.Callback callback;
        int i2 = this.f4268;
        n8 n8Var = this.f4269;
        if (i2 == 2) {
            Window.Callback callback2 = n8Var.f10058.getCallback();
            if (callback2 != null) {
                callback2.onMenuOpened(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, tk1Var);
            }
        } else if (tk1Var == tk1Var.getRootMenu() && n8Var.f10074 && (callback = n8Var.f10058.getCallback()) != null && !n8Var.f10067) {
            callback.onMenuOpened(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, tk1Var);
        }
        return true;
    }

    @Override // i.d2
    /* renamed from: ۦۖ۠ */
    public Context mo4188() {
        return this.f4269.m7510();
    }

    @Override // i.d2
    /* renamed from: ۦۖۡ */
    public void mo4189(Drawable drawable, int i2) {
        n8 n8Var = this.f4269;
        n8Var.m7504();
        b2 b2Var = n8Var.f10060;
        if (b2Var != null) {
            b2Var.mo3434(drawable);
            b2Var.mo3414(i2);
        }
    }

    @Override // i.d2
    /* renamed from: ۦۖۤ */
    public void mo4190(int i2) {
        n8 n8Var = this.f4269;
        n8Var.m7504();
        b2 b2Var = n8Var.f10060;
        if (b2Var != null) {
            b2Var.mo3414(i2);
        }
    }

    @Override // i.d2
    /* renamed from: ۦۖۧ */
    public Drawable mo4191() {
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.f4269.m7510(), (AttributeSet) null, new int[]{com.turbr00t.idm.R.attr.homeAsUpIndicator});
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        return drawable;
    }

    @Override // i.d2
    /* renamed from: ۦۖ۫ */
    public boolean mo4192() {
        n8 n8Var = this.f4269;
        n8Var.m7504();
        b2 b2Var = n8Var.f10060;
        return (b2Var == null || (b2Var.mo3419() & 4) == 0) ? false : true;
    }
}
