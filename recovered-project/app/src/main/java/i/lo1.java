package i;

import android.view.View;
import com.rengwuxian.materialedittext.ESeekBar;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class lo1 extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ETextView f9070;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ESeekBar f9071;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ to1 f9072;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo1(to1 to1Var, View view) {
        super(view);
        this.f9072 = to1Var;
        this.f9070 = (ETextView) view.findViewById(R.id.title);
        ESeekBar eSeekBar = (ESeekBar) view.findViewById(R.id.seekBar);
        this.f9071 = eSeekBar;
        eSeekBar.setOnTouchListener(to1Var);
        eSeekBar.setOnSeekBarChangeListener(new wr(this, 1));
    }
}
