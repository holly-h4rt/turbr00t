package i;

import android.widget.CompoundButton;
import android.widget.LinearLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jc0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f7690;

    public jc0(LinearLayout linearLayout) {
        this.f7690 = linearLayout;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.f7690.setVisibility(z ? 0 : 8);
    }
}
