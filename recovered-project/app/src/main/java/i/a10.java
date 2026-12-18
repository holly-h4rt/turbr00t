package i;

import android.view.View;
import android.widget.EditText;
import com.google.android.material.datepicker.DateSelector;
import com.google.android.material.search.SearchView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class a10 implements View.OnFocusChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2486;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f2487;

    public /* synthetic */ a10(Object obj, int i2) {
        this.f2486 = i2;
        this.f2487 = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i2 = this.f2486;
        Object obj = this.f2487;
        if (i2 != 0) {
            SearchView.m3046((SearchView) obj, view, z);
        } else {
            DateSelector.m3015((EditText[]) obj, view, z);
        }
    }
}
