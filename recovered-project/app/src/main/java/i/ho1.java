package i;

import android.view.View;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ho1 extends io1 implements jo1 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ to1 f6802;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final CheckBox f6803;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho1(to1 to1Var, View view) {
        super(to1Var, view);
        this.f6802 = to1Var;
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.selection);
        this.f6803 = checkBox;
        checkBox.setOnCheckedChangeListener(new xh1(this, 11));
    }

    @Override // i.jo1
    public final void setSelected(boolean z) {
        CheckBox checkBox = this.f6803;
        if (z != checkBox.isChecked()) {
            checkBox.setChecked(z);
        }
    }
}
