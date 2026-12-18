package i;

import com.google.android.material.search.SearchView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8937;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ SearchView f8938;

    public /* synthetic */ lc2(SearchView searchView, int i2) {
        this.f8937 = i2;
        this.f8938 = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f8937;
        SearchView searchView = this.f8938;
        if (i2 == 0) {
            searchView.lambda$clearFocusAndHideKeyboard$11();
            return;
        }
        if (i2 == 1) {
            searchView.lambda$requestFocusAndShowKeyboard$10();
            return;
        }
        if (i2 == 2) {
            searchView.show();
        } else if (i2 != 3) {
            searchView.requestFocusAndShowKeyboardIfNeeded();
        } else {
            searchView.lambda$requestFocusAndShowKeyboardIfNeeded$9();
        }
    }
}
