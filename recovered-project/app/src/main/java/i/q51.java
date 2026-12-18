package i;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class q51 {
    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            JsonWriter jsonWriter = new JsonWriter(new xi2(sb));
            jsonWriter.setStrictness(yi2.f16770);
            s51.f13363.getClass();
            s51.m9105(jsonWriter, this);
            return sb.toString();
        } catch (IOException e) {
            jk.m6315(e);
            return null;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final m51 m8346() {
        if (this instanceof m51) {
            return (m51) this;
        }
        jw0.m6364(this, "Not a JSON Array: ");
        return null;
    }

    /* renamed from: ۦۖ۫ */
    public int mo5486() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: ۦۖ۬ */
    public String mo5487() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }
}
