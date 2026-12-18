package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import android.app.Activity;
import android.view.View;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class rj implements View.OnLongClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12937;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f12938;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f12939;

    public /* synthetic */ rj(int i2, Object obj, Object obj2) {
        this.f12937 = i2;
        this.f12938 = obj;
        this.f12939 = obj2;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean lambda$setupToolbarShortcuts$29;
        boolean lambda$onCreateSheetView$4;
        boolean lambda$bindLongPressLabel$89;
        int i2 = this.f12937;
        Object obj = this.f12939;
        Object obj2 = this.f12938;
        if (i2 == 0) {
            lambda$setupToolbarShortcuts$29 = ((BrowserActivity) obj2).lambda$setupToolbarShortcuts$29((ToolbarMenuInfo) obj, view);
            return lambda$setupToolbarShortcuts$29;
        }
        if (i2 != 1) {
            lambda$bindLongPressLabel$89 = ((VideoPlayerOverlay) obj2).lambda$bindLongPressLabel$89((String) obj, view);
            return lambda$bindLongPressLabel$89;
        }
        lambda$onCreateSheetView$4 = ((PreviewBottomSheet) obj2).lambda$onCreateSheetView$4((Activity) obj, view);
        return lambda$onCreateSheetView$4;
    }
}
