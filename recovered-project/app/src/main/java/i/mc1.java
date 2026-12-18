package i;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import toan.android.floatingactionmenu.FloatingActionButton;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class mc1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9553;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f9554;

    public /* synthetic */ mc1(MainActivity mainActivity, int i2) {
        this.f9553 = i2;
        this.f9554 = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f9553;
        if (i2 == 0) {
            MainActivity mainActivity = this.f9554;
            int i3 = MainActivity.f17890;
            rz0.m9084(mainActivity.getApplicationContext(), mainActivity.f17907);
            t80.m9252().m9257().m7451(mainActivity.f17892.values());
            return;
        }
        if (i2 == 1) {
            MainActivity mainActivity2 = this.f9554;
            if (mainActivity2.f17927 || mainActivity2.isFinishing()) {
                return;
            }
            mainActivity2.m10778(true, true);
            return;
        }
        if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                this.f9554.f17904.closeDrawer(8388611);
                return;
            }
            MainActivity mainActivity3 = this.f9554;
            if (i2 != 5) {
                int i4 = MainActivity.f17890;
                mainActivity3.m10785();
                return;
            }
            int i5 = MainActivity.f17890;
            try {
                qg1 qg1Var = mainActivity3.f17916;
                if (qg1Var != null) {
                    qg1Var.m8547(mainActivity3, (DownloadInfo) mainActivity3.f17892.get(qg1Var.f12315));
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        MainActivity mainActivity4 = this.f9554;
        int i6 = MainActivity.f17890;
        try {
            d43.m4567(mainActivity4.getApplicationContext()).f11165 = false;
            ArrayList arrayList = new ArrayList(3);
            View findViewById = mainActivity4.f17896.findViewById(R.id.action_open_browser);
            if (findViewById != null) {
                arrayList.add(mainActivity4.setColorsForDarkTheme(new p83(findViewById, mainActivity4.getString(R.string.browser_help_note, mainActivity4.getString(R.string.app_name_browser)))));
            }
            View findViewById2 = mainActivity4.f17896.findViewById(R.id.action_add_torrent);
            if (findViewById2 != null) {
                arrayList.add(mainActivity4.setColorsForDarkTheme(new p83(findViewById2, mainActivity4.getString(R.string.torrent_help_note))));
            }
            FloatingActionButton floatingActionButton = mainActivity4.f17912;
            if (floatingActionButton != null) {
                p83 p83Var = new p83(floatingActionButton, mainActivity4.getString(R.string.add_link_help_note));
                Drawable drawable = ContextCompat.getDrawable(mainActivity4, R.drawable.ic_action_plus_dark);
                if (drawable == null) {
                    throw new IllegalArgumentException("Cannot use null drawable");
                }
                p83Var.f14174 = drawable;
                drawable.setBounds(new Rect(0, 0, p83Var.f14174.getIntrinsicWidth(), p83Var.f14174.getIntrinsicHeight()));
                arrayList.add(mainActivity4.setColorsForDarkTheme(p83Var));
            }
            if (arrayList.size() > 0) {
                vl2 vl2Var = new vl2(mainActivity4);
                LinkedList linkedList = vl2Var.f15317;
                linkedList.addAll(arrayList);
                vl2Var.f15314 = true;
                vl2Var.f15313 = true;
                vl2Var.f15315 = new hd1(mainActivity4, 6);
                if (!linkedList.isEmpty() && !vl2Var.f15319) {
                    vl2Var.f15319 = true;
                    vl2Var.m9720();
                }
            }
        } catch (Throwable unused2) {
        }
        d43.m4567(mainActivity4.getApplicationContext()).f11165 = false;
        d43.m4566(d43.f4112).m7591("init_app_tut", false);
    }
}
