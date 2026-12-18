package i;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.ui.PlayerControlView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tv1 extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final TextView f14273;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TextView f14274;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ PlayerControlView f14275;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ImageView f14276;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv1(PlayerControlView playerControlView, View view) {
        super(view);
        this.f14275 = playerControlView;
        this.f14273 = (TextView) view.findViewById(R.id.exo_main_text);
        this.f14274 = (TextView) view.findViewById(R.id.exo_sub_text);
        this.f14276 = (ImageView) view.findViewById(R.id.exo_icon);
        view.setOnClickListener(new n2(this, 14));
    }
}
