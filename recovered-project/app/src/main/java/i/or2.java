package i;

import android.view.View;
import android.widget.ImageView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MyTextView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class or2 extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ur2 f10866;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or2(ur2 ur2Var, View view) {
        super(view);
        this.f10866 = ur2Var;
        ImageView imageView = (ImageView) view.findViewById(R.id.icon);
        ((MyTextView) view.findViewById(R.id.name)).setText("../");
        imageView.setImageResource(rz0.m9005(0, d43.m4716(imageView.getContext()), true, true));
        view.setOnClickListener(new nr2(this, 0));
    }
}
