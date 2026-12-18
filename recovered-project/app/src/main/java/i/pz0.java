package i;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pz0 extends androidx.recyclerview.widget.y {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ImageView f11909;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ImageView f11910;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TextView f11911;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final TextView f11912;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final TextView f11913;

    public pz0(View view) {
        super(view);
        this.f11910 = (ImageView) view.findViewById(R.id.icon);
        this.f11911 = (TextView) view.findViewById(R.id.name);
        this.f11913 = (TextView) view.findViewById(R.id.packageName);
        this.f11912 = (TextView) view.findViewById(R.id.appType);
        this.f11909 = (ImageView) view.findViewById(R.id.settings);
    }
}
