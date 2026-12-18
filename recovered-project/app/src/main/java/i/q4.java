package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.util.AdblockerListSource;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class q4 implements PopupMenu.OnMenuItemClickListener, li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerListSource f12008;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12009;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerSourceManagementActivity f12010;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f12011;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ View f12012;

    public /* synthetic */ q4(int i2, AdblockerSourceManagementActivity adblockerSourceManagementActivity, View view, AdblockerListSource adblockerListSource) {
        this.f12009 = 0;
        this.f12010 = adblockerSourceManagementActivity;
        this.f12011 = i2;
        this.f12008 = adblockerListSource;
        this.f12012 = view;
    }

    public /* synthetic */ q4(AdblockerSourceManagementActivity adblockerSourceManagementActivity, View view, int i2, AdblockerListSource adblockerListSource, int i3) {
        this.f12009 = i3;
        this.f12010 = adblockerSourceManagementActivity;
        this.f12012 = view;
        this.f12011 = i2;
        this.f12008 = adblockerListSource;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f12009;
        int i3 = this.f12011;
        AdblockerListSource adblockerListSource = this.f12008;
        AdblockerSourceManagementActivity adblockerSourceManagementActivity = this.f12010;
        if (i2 != 1) {
            adblockerSourceManagementActivity.lambda$showManualFilterSourceInfo$28(this.f12012, i3, adblockerListSource, mi1Var, m30Var);
        } else {
            adblockerSourceManagementActivity.lambda$showFilterSourceInfo$29(this.f12012, i3, adblockerListSource, mi1Var, m30Var);
        }
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$showFilterSourceMenu$30;
        lambda$showFilterSourceMenu$30 = this.f12010.lambda$showFilterSourceMenu$30(this.f12011, this.f12008, this.f12012, menuItem);
        return lambda$showFilterSourceMenu$30;
    }
}
