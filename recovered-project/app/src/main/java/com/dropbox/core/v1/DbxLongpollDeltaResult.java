package com.dropbox.core.v1;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import i.cu1;
import i.f61;
import i.mw;
import i.o61;
import i.z51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxLongpollDeltaResult {
    public static final JsonReader<DbxLongpollDeltaResult> Reader = new JsonReader<DbxLongpollDeltaResult>() { // from class: com.dropbox.core.v1.DbxLongpollDeltaResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public DbxLongpollDeltaResult read(f61 f61Var) {
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            long j = -1;
            Boolean bool = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                try {
                    if (mo4081.equals("changes")) {
                        bool = JsonReader.BooleanReader.readField(f61Var, mo4081, bool);
                    } else if (mo4081.equals("backoff")) {
                        j = JsonReader.readUnsignedLongField(f61Var, mo4081, j);
                    } else {
                        JsonReader.skipValue(f61Var);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (bool != null) {
                return new DbxLongpollDeltaResult(bool.booleanValue(), j);
            }
            mw.m7329("missing field \"changes\"", expectObjectStart);
            return null;
        }
    };
    public long backoff;
    public boolean mightHaveChanges;

    public DbxLongpollDeltaResult(boolean z, long j) {
        this.mightHaveChanges = z;
        this.backoff = j;
    }
}
