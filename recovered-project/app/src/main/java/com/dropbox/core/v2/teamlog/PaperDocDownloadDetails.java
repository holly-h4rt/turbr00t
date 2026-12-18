package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.PaperDownloadFormat;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class PaperDocDownloadDetails {
    protected final String eventUuid;
    protected final PaperDownloadFormat exportFileFormat;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperDocDownloadDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocDownloadDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDocDownloadDetails paperDocDownloadDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                PaperDownloadFormat paperDownloadFormat = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("event_uuid".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("export_file_format".equals(mo4081)) {
                        paperDownloadFormat = PaperDownloadFormat.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"event_uuid\" missing.";
                } else {
                    if (paperDownloadFormat != null) {
                        paperDocDownloadDetails = new PaperDocDownloadDetails(str2, paperDownloadFormat);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperDocDownloadDetails, paperDocDownloadDetails.toStringMultiline());
                        return paperDocDownloadDetails;
                    }
                    m5288 = "Required field \"export_file_format\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDocDownloadDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocDownloadDetails paperDocDownloadDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("event_uuid");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocDownloadDetails.eventUuid, w51Var);
            w51Var.mo5803("export_file_format");
            PaperDownloadFormat.Serializer.INSTANCE.serialize(paperDocDownloadDetails.exportFileFormat, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocDownloadDetails(String str, PaperDownloadFormat paperDownloadFormat) {
        if (str == null) {
            jk.m6316("Required value for 'eventUuid' is null");
            throw null;
        }
        this.eventUuid = str;
        if (paperDownloadFormat != null) {
            this.exportFileFormat = paperDownloadFormat;
        } else {
            jk.m6316("Required value for 'exportFileFormat' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperDocDownloadDetails paperDocDownloadDetails;
        String str;
        String str2;
        PaperDownloadFormat paperDownloadFormat;
        PaperDownloadFormat paperDownloadFormat2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.eventUuid) == (str2 = (paperDocDownloadDetails = (PaperDocDownloadDetails) obj).eventUuid) || str.equals(str2)) && ((paperDownloadFormat = this.exportFileFormat) == (paperDownloadFormat2 = paperDocDownloadDetails.exportFileFormat) || paperDownloadFormat.equals(paperDownloadFormat2));
        }
        return true;
    }

    public String getEventUuid() {
        return this.eventUuid;
    }

    public PaperDownloadFormat getExportFileFormat() {
        return this.exportFileFormat;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eventUuid, this.exportFileFormat});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
