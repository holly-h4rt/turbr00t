package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.search.SearchView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ay1 implements View.OnTouchListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2903;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f2904;

    public /* synthetic */ ay1(Object obj, int i2) {
        this.f2903 = i2;
        this.f2904 = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean lambda$onCreateSheetView$0;
        boolean lambda$setUpContentOnTouchListener$4;
        boolean onToolbarDragHandleTouch;
        int i2 = this.f2903;
        Object obj = this.f2904;
        if (i2 == 0) {
            lambda$onCreateSheetView$0 = ((PreviewBottomSheet) obj).lambda$onCreateSheetView$0(view, motionEvent);
            return lambda$onCreateSheetView$0;
        }
        if (i2 != 1) {
            onToolbarDragHandleTouch = ((VideoPlayerOverlay) obj).onToolbarDragHandleTouch(view, motionEvent);
            return onToolbarDragHandleTouch;
        }
        lambda$setUpContentOnTouchListener$4 = ((SearchView) obj).lambda$setUpContentOnTouchListener$4(view, motionEvent);
        return lambda$setUpContentOnTouchListener$4;
    }
}
