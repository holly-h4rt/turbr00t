package i;

import android.widget.CompoundButton;
import android.widget.LinearLayout;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zy0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f17516;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f17517;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f17518;

    public /* synthetic */ zy0(LinearLayout linearLayout, AtomicBoolean atomicBoolean, int i2) {
        this.f17517 = i2;
        this.f17516 = linearLayout;
        this.f17518 = atomicBoolean;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.f17517;
        AtomicBoolean atomicBoolean = this.f17518;
        LinearLayout linearLayout = this.f17516;
        if (i2 == 0 ? !z : !z) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            atomicBoolean.set(true);
        }
    }
}
