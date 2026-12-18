package i;

import android.view.KeyEvent;
import android.widget.CompoundButton;
import carbon.widget.CheckBox;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.util.TreeSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ boolean f15154;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15155 = 1;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f15156;

    public /* synthetic */ vc1(UserScriptPermissionActivity userScriptPermissionActivity, boolean z) {
        this.f15156 = userScriptPermissionActivity;
        this.f15154 = z;
    }

    public /* synthetic */ vc1(boolean z, CheckBox checkBox) {
        this.f15154 = z;
        this.f15156 = checkBox;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.f15155;
        boolean z2 = this.f15154;
        KeyEvent.Callback callback = this.f15156;
        if (i2 == 0) {
            CheckBox checkBox = (CheckBox) callback;
            int i3 = MainActivity.f17890;
            if (z2 || !z) {
                return;
            }
            checkBox.setChecked(true);
            return;
        }
        UserScriptPermissionActivity userScriptPermissionActivity = (UserScriptPermissionActivity) callback;
        TreeSet treeSet = userScriptPermissionActivity.f18315;
        TreeSet treeSet2 = userScriptPermissionActivity.f18314;
        if (z) {
            treeSet2.remove("*");
            if (z2) {
                return;
            }
            treeSet.add("*");
            return;
        }
        treeSet.remove("*");
        if (z2) {
            treeSet2.add("*");
        }
    }
}
