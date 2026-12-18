package i;

import android.view.View;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fo1 extends go1 implements jo1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ to1 f5694;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final CheckBox f5695;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo1(to1 to1Var, View view) {
        super(to1Var, view);
        this.f5694 = to1Var;
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.selection);
        this.f5695 = checkBox;
        checkBox.setOnCheckedChangeListener(new xh1(this, 10));
    }

    @Override // i.jo1
    public final void setSelected(boolean z) {
        CheckBox checkBox = this.f5695;
        if (z != checkBox.isChecked()) {
            checkBox.setChecked(z);
        }
    }
}
