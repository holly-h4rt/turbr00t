package i;

import android.content.DialogInterface;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class uc1 implements DialogInterface.OnShowListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14579;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f14580;

    public /* synthetic */ uc1(MainActivity mainActivity, int i2) {
        this.f14579 = i2;
        this.f14580 = mainActivity;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f14579;
        MainActivity mainActivity = this.f14580;
        if (i2 != 0) {
            int i3 = MainActivity.f17890;
            if (!(dialogInterface instanceof mi1)) {
                return;
            }
        } else {
            int i4 = MainActivity.f17890;
            if (!(dialogInterface instanceof mi1)) {
                return;
            }
        }
        ((mi1) dialogInterface).m7294(mainActivity.getString(R.string.select_all).toUpperCase(mainActivity.getResources().getConfiguration().locale), true);
    }
}
