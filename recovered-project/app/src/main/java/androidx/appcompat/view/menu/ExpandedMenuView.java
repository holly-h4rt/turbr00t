package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.TintTypedArray;
import i.kl1;
import i.sk1;
import i.tk1;
import i.zk1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements sk1, kl1, AdapterView.OnItemClickListener {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final int[] f603 = {R.attr.background, R.attr.divider};

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public tk1 f604;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, f603, i2, 0);
        if (obtainStyledAttributes.hasValue(0)) {
            setBackgroundDrawable(obtainStyledAttributes.getDrawable(0));
        }
        if (obtainStyledAttributes.hasValue(1)) {
            setDivider(obtainStyledAttributes.getDrawable(1));
        }
        obtainStyledAttributes.recycle();
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // i.kl1
    public final void initialize(tk1 tk1Var) {
        this.f604 = tk1Var;
    }

    @Override // i.sk1
    public final boolean invokeItem(zk1 zk1Var) {
        return this.f604.performItemAction(zk1Var, 0);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        invokeItem((zk1) getAdapter().getItem(i2));
    }
}
