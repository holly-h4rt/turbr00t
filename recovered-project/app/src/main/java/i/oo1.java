package i;

import android.view.View;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oo1 extends qo1 implements jo1 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ to1 f10831;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final CheckBox f10832;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo1(to1 to1Var, View view) {
        super(to1Var, view);
        this.f10831 = to1Var;
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.selection);
        this.f10832 = checkBox;
        checkBox.setOnCheckedChangeListener(new xh1(this, 15));
    }

    @Override // i.jo1
    public final void setSelected(boolean z) {
        CheckBox checkBox = this.f10832;
        if (z != checkBox.isChecked()) {
            checkBox.setChecked(z);
        }
    }
}
