package i;

import android.view.View;
import carbon.widget.RadioButton;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s62 extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final RadioButton f13371;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ t62 f13372;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s62(t62 t62Var, View view) {
        super(view);
        this.f13372 = t62Var;
        this.f13371 = (RadioButton) view.findViewById(R.id.selection);
        view.setOnClickListener(new n2(this, 19));
    }
}
