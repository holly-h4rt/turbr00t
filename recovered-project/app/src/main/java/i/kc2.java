package i;

import android.view.View;
import com.google.android.material.search.SearchView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc2 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8335;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ SearchView f8336;

    public /* synthetic */ kc2(SearchView searchView, int i2) {
        this.f8335 = i2;
        this.f8336 = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f8335;
        SearchView searchView = this.f8336;
        if (i2 == 0) {
            searchView.lambda$setUpBackButton$2(view);
        } else if (i2 != 1) {
            searchView.lambda$setupWithSearchBar$8(view);
        } else {
            searchView.lambda$setUpClearButton$3(view);
        }
    }
}
