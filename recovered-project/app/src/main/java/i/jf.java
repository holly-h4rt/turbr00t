package i;

import android.view.View;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jf extends androidx.recyclerview.widget.y {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final CheckBox f7780;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ETextView f7781;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ETextView f7782;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final EImageView f7783;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ETextView f7784;

    public jf(View view) {
        super(view);
        this.f7781 = (ETextView) view.findViewById(R.id.tvName);
        this.f7782 = (ETextView) view.findViewById(R.id.tvMeta);
        this.f7784 = (ETextView) view.findViewById(R.id.tvSize);
        this.f7783 = (EImageView) view.findViewById(R.id.ivLock);
        this.f7780 = (CheckBox) view.findViewById(R.id.cbSelect);
    }
}
