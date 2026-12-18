package idm.internet.download.manager;

import i.li1;
import i.m30;
import i.mi1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ EPreference f18181;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String[] f18182;

    public i(EPreference ePreference, String[] strArr) {
        this.f18181 = ePreference;
        this.f18182 = strArr;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        String str;
        Integer[] m7287 = mi1Var.m7287();
        EPreference ePreference = this.f18181;
        if (m7287 == null || (m7287.length) == 0) {
            str = "";
            ePreference.setSummary("");
        } else {
            Arrays.sort(m7287);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (Integer num : m7287) {
                int intValue = num.intValue();
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(intValue);
                if (sb2.length() > 0) {
                    sb2.append(", ");
                }
                sb2.append(this.f18182[intValue]);
            }
            ePreference.setSummary(sb2.toString());
            str = sb.toString();
        }
        ePreference.persistString(str);
    }
}
