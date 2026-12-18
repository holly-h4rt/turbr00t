package i;

import android.view.View;
import android.widget.TextView;
import com.rengwuxian.materialedittext.EImageView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qz2 extends androidx.recyclerview.widget.y {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final EImageView f12626;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ fu0 f12627;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final EImageView f12628;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TextView f12629;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final EImageView f12630;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final TextView f12631;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz2(fu0 fu0Var, View view) {
        super(view);
        this.f12627 = fu0Var;
        this.f12628 = (EImageView) view.findViewById(R.id.sourceIcon);
        this.f12629 = (TextView) view.findViewById(R.id.sourceTitle);
        this.f12631 = (TextView) view.findViewById(R.id.sourceSubtitle);
        this.f12630 = (EImageView) view.findViewById(R.id.sourceEdit);
        this.f12626 = (EImageView) view.findViewById(R.id.sourceDelete);
    }
}
