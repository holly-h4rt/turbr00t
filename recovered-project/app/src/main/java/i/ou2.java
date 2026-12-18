package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ou2 extends ku2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ku2 f10891;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f10892;

    public /* synthetic */ ou2(ku2 ku2Var, int i2) {
        this.f10892 = i2;
        this.f10891 = ku2Var;
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        int i2 = this.f10892;
        ku2 ku2Var = this.f10891;
        if (i2 != 0) {
            return new AtomicLong(((Number) ku2Var.mo3551(jsonReader)).longValue());
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(Long.valueOf(((Number) ku2Var.mo3551(jsonReader)).longValue()));
        }
        jsonReader.endArray();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i3 = 0; i3 < size; i3++) {
            atomicLongArray.set(i3, ((Long) arrayList.get(i3)).longValue());
        }
        return atomicLongArray;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        int i2 = this.f10892;
        ku2 ku2Var = this.f10891;
        if (i2 != 0) {
            ku2Var.mo3552(jsonWriter, Long.valueOf(((AtomicLong) obj).get()));
            return;
        }
        AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
        jsonWriter.beginArray();
        int length = atomicLongArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            ku2Var.mo3552(jsonWriter, Long.valueOf(atomicLongArray.get(i3)));
        }
        jsonWriter.endArray();
    }
}
