package i;

import android.view.View;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ko1 extends lo1 implements jo1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ to1 f8490;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final CheckBox f8491;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko1(to1 to1Var, View view) {
        super(to1Var, view);
        this.f8490 = to1Var;
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.selection);
        this.f8491 = checkBox;
        checkBox.setOnCheckedChangeListener(new xh1(this, 12));
    }

    @Override // i.jo1
    public final void setSelected(boolean z) {
        CheckBox checkBox = this.f8491;
        if (z != checkBox.isChecked()) {
            checkBox.setChecked(z);
        }
    }
}
