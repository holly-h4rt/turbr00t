package i;

import android.os.Parcel;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class pf implements uf {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11670;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Map.Entry f11671;

    public /* synthetic */ pf(Map.Entry entry, int i2) {
        this.f11670 = i2;
        this.f11671 = entry;
    }

    @Override // i.uf
    /* renamed from: ۦۖۨ */
    public final void mo3793(Parcel parcel) {
        int i2 = this.f11670;
        Map.Entry entry = this.f11671;
        if (i2 != 0) {
            parcel.writeString((String) entry.getKey());
            parcel.writeString((String) entry.getValue());
        } else {
            parcel.writeString((String) entry.getKey());
            parcel.writeInt(((Integer) entry.getValue()).intValue());
        }
    }
}
