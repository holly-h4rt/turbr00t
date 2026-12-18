package i;

import androidx.appcompat.widget.SearchView;
import idm.internet.download.manager.MainActivity;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rf1 implements SearchView.OnQueryTextListener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f12906;

    public rf1(MainActivity mainActivity) {
        this.f12906 = mainActivity;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextChange(String str) {
        this.f12906.f17909 = d43.m4749(str) ? "" : str.toLowerCase(Locale.ROOT);
        MainActivity mainActivity = this.f12906;
        mainActivity.f17895.m10972(mainActivity.f17915, mainActivity.f17914, mainActivity.f17907, this.f12906.f17909, true);
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextSubmit(String str) {
        this.f12906.f17909 = d43.m4749(str) ? "" : str.toLowerCase(Locale.ROOT);
        MainActivity mainActivity = this.f12906;
        mainActivity.f17895.m10972(mainActivity.f17915, mainActivity.f17914, mainActivity.f17907, this.f12906.f17909, true);
        return true;
    }
}
