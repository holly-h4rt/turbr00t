package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.sql.Timestamp;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yg2 extends ku2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final xg2 f16752 = new xg2();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ku2 f16753;

    public yg2(ku2 ku2Var) {
        this.f16753 = ku2Var;
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        Date date = (Date) this.f16753.mo3551(jsonReader);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        this.f16753.mo3552(jsonWriter, (Timestamp) obj);
    }
}
