package i;

import android.view.View;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class qo1 extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ETextView f12419;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ to1 f12420;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo1(to1 to1Var, View view) {
        super(view);
        this.f12420 = to1Var;
        ETextView eTextView = (ETextView) view.findViewById(R.id.title);
        this.f12419 = eTextView;
        eTextView.setOnClickListener(new n2(this, 11));
    }
}
