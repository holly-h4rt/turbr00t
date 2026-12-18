package i;

import android.view.View;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class po1 extends so1 implements jo1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ to1 f11770;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final CheckBox f11771;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po1(to1 to1Var, View view) {
        super(to1Var, view);
        this.f11770 = to1Var;
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.selection);
        this.f11771 = checkBox;
        checkBox.setOnCheckedChangeListener(new xh1(this, 16));
    }

    @Override // i.jo1
    public final void setSelected(boolean z) {
        CheckBox checkBox = this.f11771;
        if (z != checkBox.isChecked()) {
            checkBox.setChecked(z);
        }
    }
}
