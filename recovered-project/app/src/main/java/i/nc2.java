package i;

import android.view.View;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.search.SearchView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc2 implements ViewUtils.OnApplyWindowInsetsListener, tr1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ SearchView f10201;

    public /* synthetic */ nc2(SearchView searchView) {
        this.f10201 = searchView;
    }

    @Override // i.tr1
    public ac3 onApplyWindowInsets(View view, ac3 ac3Var) {
        ac3 lambda$setUpStatusBarSpacerInsetListener$6;
        lambda$setUpStatusBarSpacerInsetListener$6 = this.f10201.lambda$setUpStatusBarSpacerInsetListener$6(view, ac3Var);
        return lambda$setUpStatusBarSpacerInsetListener$6;
    }

    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public ac3 onApplyWindowInsets(View view, ac3 ac3Var, ViewUtils.RelativePadding relativePadding) {
        ac3 lambda$setUpToolbarInsetListener$5;
        lambda$setUpToolbarInsetListener$5 = this.f10201.lambda$setUpToolbarInsetListener$5(view, ac3Var, relativePadding);
        return lambda$setUpToolbarInsetListener$5;
    }
}
