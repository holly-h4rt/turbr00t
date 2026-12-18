package i;

import android.view.View;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class no1 extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ESwitch f10329;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ to1 f10330;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no1(to1 to1Var, View view) {
        super(view);
        this.f10330 = to1Var;
        ESwitch eSwitch = (ESwitch) view.findViewById(R.id.eSwitch);
        this.f10329 = eSwitch;
        eSwitch.setOnCheckedChangeListener(new xh1(this, 14));
    }
}
