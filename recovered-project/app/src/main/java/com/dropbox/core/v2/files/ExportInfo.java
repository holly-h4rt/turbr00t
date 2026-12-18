package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ExportInfo {
    protected final String exportAs;
    protected final List<String> exportOptions;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String exportAs = null;
        protected List<String> exportOptions = null;

        public ExportInfo build() {
            return new ExportInfo(this.exportAs, this.exportOptions);
        }

        public Builder withExportAs(String str) {
            this.exportAs = str;
            return this;
        }

        public Builder withExportOptions(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'exportOptions' is null");
                        return null;
                    }
                }
            }
            this.exportOptions = list;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ExportInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExportInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            List list = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("export_as".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("export_options".equals(mo4081)) {
                    list = (List) zw1.m10452(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            ExportInfo exportInfo = new ExportInfo(str2, list);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(exportInfo, exportInfo.toStringMultiline());
            return exportInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExportInfo exportInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (exportInfo.exportAs != null) {
                zw1.m10447("export_as", w51Var).serialize((StoneSerializer) exportInfo.exportAs, w51Var);
            }
            if (exportInfo.exportOptions != null) {
                zw1.m10454("export_options", w51Var).serialize((StoneSerializer) exportInfo.exportOptions, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExportInfo() {
        this(null, null);
    }

    public ExportInfo(String str, List<String> list) {
        this.exportAs = str;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'exportOptions' is null");
                    throw null;
                }
            }
        }
        this.exportOptions = list;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        ExportInfo exportInfo;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.exportAs) == (str2 = (exportInfo = (ExportInfo) obj).exportAs) || (str != null && str.equals(str2)))) {
            List<String> list = this.exportOptions;
            List<String> list2 = exportInfo.exportOptions;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public String getExportAs() {
        return this.exportAs;
    }

    public List<String> getExportOptions() {
        return this.exportOptions;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.exportAs, this.exportOptions});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
