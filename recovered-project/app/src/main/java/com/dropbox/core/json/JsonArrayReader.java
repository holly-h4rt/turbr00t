package com.dropbox.core.json;

import com.dropbox.core.util.Collector;
import i.f61;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class JsonArrayReader<T, L> extends JsonReader<L> {
    public final Collector<T, ? extends L> collector;
    public final JsonReader<? extends T> elementReader;

    public JsonArrayReader(JsonReader<? extends T> jsonReader, Collector<T, ? extends L> collector) {
        this.elementReader = jsonReader;
        this.collector = collector;
    }

    public static <T> JsonArrayReader<T, List<T>> mk(JsonReader<? extends T> jsonReader) {
        return new JsonArrayReader<>(jsonReader, new Collector.ArrayListCollector());
    }

    public static <T, L> JsonArrayReader<T, L> mk(JsonReader<? extends T> jsonReader, Collector<T, ? extends L> collector) {
        return new JsonArrayReader<>(jsonReader, collector);
    }

    public static <T, L> L read(JsonReader<? extends T> jsonReader, Collector<T, ? extends L> collector, f61 f61Var) {
        JsonReader.expectArrayStart(f61Var);
        int i2 = 0;
        while (!JsonReader.isArrayEnd(f61Var)) {
            try {
                collector.add(jsonReader.read(f61Var));
                i2++;
            } catch (JsonReadException e) {
                throw e.addArrayContext(i2);
            }
        }
        f61Var.mo5318();
        return collector.finish();
    }

    @Override // com.dropbox.core.json.JsonReader
    public L read(f61 f61Var) {
        return (L) read(this.elementReader, this.collector, f61Var);
    }
}
