package i;

import android.view.MenuItem;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dd1 implements MenuItem.OnActionExpandListener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f4365;

    public dd1(MainActivity mainActivity) {
        this.f4365 = mainActivity;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        MainActivity mainActivity = this.f4365;
        mainActivity.f17909 = "";
        mainActivity.m10780();
        return true;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        MainActivity mainActivity = this.f4365;
        mainActivity.f17909 = "";
        MainActivity.m10776(mainActivity.m10779(R.id.action_add_torrent), false);
        MainActivity.m10776(this.f4365.m10779(R.id.action_open_browser), false);
        MainActivity.m10776(this.f4365.m10779(R.id.action_sort), false);
        MainActivity.m10776(this.f4365.m10779(R.id.action_remove), false);
        MainActivity.m10776(this.f4365.m10779(R.id.action_resume), false);
        MainActivity.m10776(this.f4365.m10779(R.id.action_up), false);
        MainActivity.m10776(this.f4365.m10779(R.id.action_down), false);
        MainActivity mainActivity2 = this.f4365;
        mainActivity2.f17895.m10971(mainActivity2.f17915, mainActivity2.f17914, mainActivity2.f17907, this.f4365.f17909, true, false);
        return true;
    }
}
