package i;

import java.sql.Timestamp;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zg2 extends j10 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ int f17313;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zg2(int i2, Class cls) {
        super(cls);
        this.f17313 = i2;
    }

    @Override // i.j10
    /* renamed from: ۦۖ۫ */
    public final Date mo5970(Date date) {
        return this.f17313 != 0 ? new Timestamp(date.getTime()) : new java.sql.Date(date.getTime());
    }
}
