package i;

import android.content.Context;
import android.widget.CompoundButton;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.MaterialEditText;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dz0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f4738;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f4739;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Context f4740;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f4741;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f4742;

    public dz0(AtomicBoolean atomicBoolean, Context context, CheckBox checkBox, StringBuilder sb, MaterialEditText materialEditText) {
        this.f4741 = atomicBoolean;
        this.f4740 = context;
        this.f4742 = checkBox;
        this.f4739 = sb;
        this.f4738 = materialEditText;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        String m4505;
        String m7888;
        this.f4741.set(false);
        MaterialEditText materialEditText = this.f4738;
        CheckBox checkBox = this.f4742;
        StringBuilder sb = this.f4739;
        Context context = this.f4740;
        if (z) {
            m4505 = d43.m4505(context, d43.m4567(context).m7900(), 7, checkBox.isChecked());
            sb.setLength(0);
            m7888 = d43.m4567(context).m7900();
        } else {
            m4505 = d43.m4505(context, d43.m4567(context).m7888(true), 7, checkBox.isChecked());
            sb.setLength(0);
            m7888 = d43.m4567(context).m7888(true);
        }
        sb.append(m7888);
        materialEditText.setTextProgrammatically(m4505);
    }
}
