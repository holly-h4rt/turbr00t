package acr.browser.lightning.view;

import android.content.Context;
import android.util.AttributeSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ESearchView extends androidx.appcompat.widget.SearchView {
    private boolean programmaticCollapse;

    public ESearchView(Context context) {
        super(context);
        this.programmaticCollapse = false;
    }

    public ESearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.programmaticCollapse = false;
    }

    public ESearchView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.programmaticCollapse = false;
    }

    public boolean isProgrammaticCollapse() {
        return this.programmaticCollapse;
    }

    public void setProgrammaticCollapse(boolean z) {
        this.programmaticCollapse = z;
    }
}
