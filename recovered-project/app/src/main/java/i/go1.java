package i;

import android.view.View;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class go1 extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ETextView f6264;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final MaterialBetterSpinner f6265;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ to1 f6266;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go1(to1 to1Var, View view) {
        super(view);
        this.f6266 = to1Var;
        this.f6264 = (ETextView) view.findViewById(R.id.title);
        MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) view.findViewById(R.id.dropdown);
        this.f6265 = materialBetterSpinner;
        Integer m7854 = d43.m4567(view.getContext()).m7854(null);
        if (m7854 != null) {
            materialBetterSpinner.setBaseColor(m7854.intValue());
        }
        materialBetterSpinner.setOnItemClickListener(new mx0(this, 1));
    }
}
