package i;

import android.view.View;
import android.widget.TextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k03 extends androidx.recyclerview.widget.y {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final TextView f8089;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final TextView f8090;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ l03 f8091;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final TextView f8092;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TextView f8093;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final TextView f8094;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final TextView f8095;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k03(l03 l03Var, View view) {
        super(view);
        this.f8091 = l03Var;
        this.f8092 = (TextView) view.findViewById(R.id.tvLogLevel);
        this.f8093 = (TextView) view.findViewById(R.id.tvLogMethod);
        this.f8095 = (TextView) view.findViewById(R.id.tvLogMessage);
        this.f8094 = (TextView) view.findViewById(R.id.tvLogTime);
        this.f8089 = (TextView) view.findViewById(R.id.tvLogUrl);
        this.f8090 = (TextView) view.findViewById(R.id.tvScriptName);
        this.itemView.setOnClickListener(new nr2(this, 7));
        this.itemView.setOnLongClickListener(new c4(this, 14));
    }
}
