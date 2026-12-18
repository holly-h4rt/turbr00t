package i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hk2 {
    public CharSequence O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f6688;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f6689;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f6690;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f6691;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public char f6692;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public CharSequence f6693;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public CharSequence f6694;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public char f6695;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f6696;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f6700;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f6701;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f6703;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Menu f6705;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ ik2 f6708;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f6709;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public String f6710;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f6711;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public CharSequence f6712;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public String f6714;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public m2 f6715;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f6716;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f6717;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public ColorStateList f6713 = null;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public PorterDuff.Mode f6707 = null;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f6704 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f6706 = 0;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f6699 = 0;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f6697 = 0;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f6698 = true;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f6702 = true;

    public hk2(ik2 ik2Var, Menu menu) {
        this.f6708 = ik2Var;
        this.f6705 = menu;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5850(MenuItem menuItem) {
        ik2 ik2Var = this.f6708;
        Context context = ik2Var.f7307;
        boolean z = false;
        menuItem.setChecked(this.f6690).setVisible(this.f6716).setEnabled(this.f6717).setCheckable(this.f6689 >= 1).setTitleCondensed(this.f6694).setIcon(this.f6691);
        int i2 = this.f6711;
        if (i2 >= 0) {
            menuItem.setShowAsAction(i2);
        }
        if (this.f6714 != null) {
            if (context.isRestricted()) {
                jk.m6318("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            Object obj = ik2Var.f7304;
            if (obj == null) {
                obj = ik2.m6128(context);
                ik2Var.f7304 = obj;
            }
            String str = this.f6714;
            gk2 gk2Var = new gk2();
            gk2Var.f6216 = obj;
            Class<?> cls = obj.getClass();
            try {
                gk2Var.f6218 = cls.getMethod(str, gk2.f6215);
                menuItem.setOnMenuItemClickListener(gk2Var);
            } catch (Exception e) {
                StringBuilder m9758 = vs1.m9758("Couldn't resolve menu item onClick handler ", str, " in class ");
                m9758.append(cls.getName());
                InflateException inflateException = new InflateException(m9758.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.f6689 >= 2) {
            if (menuItem instanceof zk1) {
                ((zk1) menuItem).m10418(true);
            } else if (menuItem instanceof cl1) {
                cl1 cl1Var = (cl1) menuItem;
                jk2 jk2Var = cl1Var.f3779;
                try {
                    Method method = cl1Var.f3778;
                    if (method == null) {
                        method = jk2Var.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        cl1Var.f3778 = method;
                    }
                    method.invoke(jk2Var, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        String str2 = this.f6710;
        if (str2 != null) {
            menuItem.setActionView((View) m5851(str2, ik2.f7302, ik2Var.f7306));
            z = true;
        }
        int i3 = this.f6709;
        if (i3 > 0 && !z) {
            menuItem.setActionView(i3);
        }
        m2 m2Var = this.f6715;
        if (m2Var != null && (menuItem instanceof jk2)) {
            ((jk2) menuItem).mo5254(m2Var);
        }
        CharSequence charSequence = this.f6712;
        boolean z2 = menuItem instanceof jk2;
        if (z2) {
            ((jk2) menuItem).setContentDescription(charSequence);
        } else {
            pe2.m8189(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.O;
        if (z2) {
            ((jk2) menuItem).setTooltipText(charSequence2);
        } else {
            pe2.m8205(menuItem, charSequence2);
        }
        char c = this.f6692;
        int i4 = this.f6696;
        if (z2) {
            ((jk2) menuItem).setAlphabeticShortcut(c, i4);
        } else {
            pe2.m8186(menuItem, c, i4);
        }
        char c2 = this.f6695;
        int i5 = this.f6688;
        if (z2) {
            ((jk2) menuItem).setNumericShortcut(c2, i5);
        } else {
            pe2.m8207(menuItem, c2, i5);
        }
        PorterDuff.Mode mode = this.f6707;
        if (mode != null) {
            if (z2) {
                ((jk2) menuItem).setIconTintMode(mode);
            } else {
                pe2.m8184(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f6713;
        if (colorStateList != null) {
            if (z2) {
                ((jk2) menuItem).setIconTintList(colorStateList);
            } else {
                pe2.m8183(menuItem, colorStateList);
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object m5851(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f6708.f7307.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
