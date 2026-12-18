package i;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.ui.PlayerControlView;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pv1 extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public List f11861 = new ArrayList();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PlayerControlView f11862;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f11863;

    public pv1(PlayerControlView playerControlView, int i2) {
        this.f11863 = i2;
        this.f11862 = playerControlView;
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        if (this.f11861.isEmpty()) {
            return 0;
        }
        return this.f11861.size() + 1;
    }

    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new vv1(LayoutInflater.from(this.f11862.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.m
    /* renamed from: ۦۖ۫, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(vv1 vv1Var, int i2) {
        if (this.f11863 != 1) {
            float[] fArr = PlayerControlView.f1304;
            return;
        }
        float[] fArr2 = PlayerControlView.f1304;
        if (i2 <= 0) {
            return;
        }
        f30.m5295(this.f11861.get(i2 - 1));
        View view = vv1Var.f15452;
        throw null;
    }
}
