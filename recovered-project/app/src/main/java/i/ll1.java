package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ll1 extends k8 implements Menu {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final tk1 f9031;

    public ll1(Context context, tk1 tk1Var) {
        super(context);
        if (tk1Var != null) {
            this.f9031 = tk1Var;
        } else {
            jk.m6316("Wrapped Object can not be null.");
            throw null;
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2) {
        return m6482(this.f9031.add(i2));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2, int i3, int i4, int i5) {
        return m6482(this.f9031.add(i2, i3, i4, i5));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2, int i3, int i4, CharSequence charSequence) {
        return m6482(this.f9031.add(i2, i3, i4, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m6482(this.f9031.add(charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i2, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f9031.addIntentOptions(i2, i3, i4, componentName, intentArr, intent, i5, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i6 = 0; i6 < length; i6++) {
                menuItemArr[i6] = m6482(menuItemArr2[i6]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2) {
        return this.f9031.addSubMenu(i2);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2, int i3, int i4, int i5) {
        return this.f9031.addSubMenu(i2, i3, i4, i5);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        return this.f9031.addSubMenu(i2, i3, i4, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f9031.addSubMenu(charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        df2 df2Var = (df2) this.f8259;
        if (df2Var != null) {
            df2Var.clear();
        }
        this.f9031.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f9031.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i2) {
        return m6482(this.f9031.findItem(i2));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i2) {
        return m6482(this.f9031.getItem(i2));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f9031.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i2, KeyEvent keyEvent) {
        return this.f9031.isShortcutKey(i2, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i2, int i3) {
        return this.f9031.performIdentifierAction(i2, i3);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i2, KeyEvent keyEvent, int i3) {
        return this.f9031.performShortcut(i2, keyEvent, i3);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i2) {
        if (((df2) this.f8259) != null) {
            int i3 = 0;
            while (true) {
                df2 df2Var = (df2) this.f8259;
                if (i3 >= df2Var.f4431) {
                    break;
                }
                if (((jk2) df2Var.m4823(i3)).getGroupId() == i2) {
                    ((df2) this.f8259).m4826(i3);
                    i3--;
                }
                i3++;
            }
        }
        this.f9031.removeGroup(i2);
    }

    @Override // android.view.Menu
    public final void removeItem(int i2) {
        if (((df2) this.f8259) != null) {
            int i3 = 0;
            while (true) {
                df2 df2Var = (df2) this.f8259;
                if (i3 >= df2Var.f4431) {
                    break;
                }
                if (((jk2) df2Var.m4823(i3)).getItemId() == i2) {
                    ((df2) this.f8259).m4826(i3);
                    break;
                }
                i3++;
            }
        }
        this.f9031.removeItem(i2);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i2, boolean z, boolean z2) {
        this.f9031.setGroupCheckable(i2, z, z2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i2, boolean z) {
        this.f9031.setGroupEnabled(i2, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i2, boolean z) {
        this.f9031.setGroupVisible(i2, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f9031.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f9031.size();
    }
}
