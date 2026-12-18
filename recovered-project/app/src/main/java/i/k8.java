package i;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class k8 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Object f8259;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Object f8260;

    public k8(Context context) {
        this.f8260 = context;
    }

    public k8(n8 n8Var) {
        this.f8259 = n8Var;
    }

    /* renamed from: ۦۖ۠ */
    public abstract int mo6075();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public MenuItem m6482(MenuItem menuItem) {
        if (!(menuItem instanceof jk2)) {
            return menuItem;
        }
        jk2 jk2Var = (jk2) menuItem;
        if (((df2) this.f8259) == null) {
            this.f8259 = new df2(0);
        }
        MenuItem menuItem2 = (MenuItem) ((df2) this.f8259).get(jk2Var);
        if (menuItem2 == null) {
            menuItem2 = new cl1((Context) this.f8260, jk2Var);
            ((df2) this.f8259).put(jk2Var, menuItem2);
        }
        return menuItem2;
    }

    /* renamed from: ۦۖۢ */
    public abstract IntentFilter mo6076();

    /* renamed from: ۦۖۦ */
    public abstract void mo6077();

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m6483() {
        m6484();
        IntentFilter mo6076 = mo6076();
        if (mo6076.countActions() != 0) {
            if (((j8) this.f8260) == null) {
                this.f8260 = new j8(this, 0);
            }
            ((n8) this.f8259).f10057.registerReceiver((j8) this.f8260, mo6076);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void m6484() {
        j8 j8Var = (j8) this.f8260;
        if (j8Var != null) {
            try {
                ((n8) this.f8259).f10057.unregisterReceiver(j8Var);
            } catch (IllegalArgumentException unused) {
            }
            this.f8260 = null;
        }
    }
}
