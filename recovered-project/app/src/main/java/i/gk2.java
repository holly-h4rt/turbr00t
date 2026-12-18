package i;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gk2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Class[] f6215 = {MenuItem.class};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Object f6216;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f6217 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Object f6218;

    public /* synthetic */ gk2() {
    }

    public gk2(cl1 cl1Var, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f6218 = cl1Var;
        this.f6216 = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        boolean z;
        int i2 = this.f6217;
        Object obj = this.f6216;
        if (i2 != 0) {
            return ((MenuItem.OnMenuItemClickListener) obj).onMenuItemClick(((cl1) this.f6218).m6482(menuItem));
        }
        Method method = (Method) this.f6218;
        try {
            if (method.getReturnType() == Boolean.TYPE) {
                z = ((Boolean) method.invoke(obj, menuItem)).booleanValue();
            } else {
                method.invoke(obj, menuItem);
                z = true;
            }
            return z;
        } catch (Exception e) {
            jw0.m6359(e);
            return false;
        }
    }
}
