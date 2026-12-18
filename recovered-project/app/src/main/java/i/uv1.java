package i;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.ui.PlayerControlView;
import androidx.recyclerview.widget.RecyclerView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uv1 extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String[] f14884;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String[] f14885;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ PlayerControlView f14886;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Drawable[] f14887;

    public uv1(PlayerControlView playerControlView, String[] strArr, Drawable[] drawableArr) {
        this.f14886 = playerControlView;
        this.f14884 = strArr;
        this.f14885 = new String[strArr.length];
        this.f14887 = drawableArr;
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f14884.length;
    }

    @Override // androidx.recyclerview.widget.m
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // androidx.recyclerview.widget.m
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        tv1 tv1Var = (tv1) yVar;
        float[] fArr = PlayerControlView.f1304;
        tv1Var.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
        tv1Var.f14273.setText(this.f14884[i2]);
        String str = this.f14885[i2];
        TextView textView = tv1Var.f14274;
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
        Drawable drawable = this.f14887[i2];
        ImageView imageView = tv1Var.f14276;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        PlayerControlView playerControlView = this.f14886;
        return new tv1(playerControlView, LayoutInflater.from(playerControlView.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
    }
}
