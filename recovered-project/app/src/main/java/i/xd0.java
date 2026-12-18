package i;

import android.view.View;
import idm.internet.download.manager.EListPreference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xd0 implements li1, ki1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ EListPreference f16211;

    public /* synthetic */ xd0(EListPreference eListPreference) {
        this.f16211 = eListPreference;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        EListPreference eListPreference = this.f16211;
        try {
            String charSequence = eListPreference.getEntryValues()[mi1Var.m7286()].toString();
            if (EListPreference.m10715(eListPreference, charSequence)) {
                eListPreference.setValue(charSequence);
            }
        } catch (Exception unused) {
        }
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        EListPreference eListPreference = this.f16211;
        try {
            String charSequence2 = eListPreference.getEntryValues()[i2].toString();
            if (!EListPreference.m10716(eListPreference, charSequence2)) {
                return false;
            }
            eListPreference.setValue(charSequence2);
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
