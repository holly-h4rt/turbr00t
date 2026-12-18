package i;

import android.content.Context;
import android.os.Parcelable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface hl1 {
    boolean collapseItemActionView(tk1 tk1Var, zk1 zk1Var);

    boolean expandItemActionView(tk1 tk1Var, zk1 zk1Var);

    boolean flagActionItems();

    int getId();

    void initForMenu(Context context, tk1 tk1Var);

    void onCloseMenu(tk1 tk1Var, boolean z);

    void onRestoreInstanceState(Parcelable parcelable);

    Parcelable onSaveInstanceState();

    boolean onSubMenuSelected(rj2 rj2Var);

    void setCallback(gl1 gl1Var);

    void updateMenuView(boolean z);
}
