package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import i.t02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AlertController$RecycleListView extends ListView {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f587;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f588;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t02.f13758);
        this.f588 = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f587 = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
