package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.files.FileMetadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListRevisionsResult {
    protected final List<FileMetadata> entries;
    protected final boolean isDeleted;
    protected final Date serverDeleted;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListRevisionsResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListRevisionsResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListRevisionsResult listRevisionsResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                List list = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("is_deleted".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("entries".equals(mo4081)) {
                        list = (List) StoneSerializers.list(FileMetadata.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("server_deleted".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (bool == null) {
                    m5288 = "Required field \"is_deleted\" missing.";
                } else {
                    if (list != null) {
                        listRevisionsResult = new ListRevisionsResult(bool.booleanValue(), list, date);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(listRevisionsResult, listRevisionsResult.toStringMultiline());
                        return listRevisionsResult;
                    }
                    m5288 = "Required field \"entries\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listRevisionsResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListRevisionsResult listRevisionsResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("is_deleted");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(listRevisionsResult.isDeleted), w51Var);
            w51Var.mo5803("entries");
            StoneSerializers.list(FileMetadata.Serializer.INSTANCE).serialize((StoneSerializer) listRevisionsResult.entries, w51Var);
            if (listRevisionsResult.serverDeleted != null) {
                vs1.m9740("server_deleted", w51Var).serialize((StoneSerializer) listRevisionsResult.serverDeleted, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListRevisionsResult(boolean z, List<FileMetadata> list) {
        this(z, list, null);
    }

    public ListRevisionsResult(boolean z, List<FileMetadata> list, Date date) {
        this.isDeleted = z;
        this.serverDeleted = LangUtil.truncateMillis(date);
        if (list == null) {
            jk.m6316("Required value for 'entries' is null");
            throw null;
        }
        Iterator<FileMetadata> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'entries' is null");
                throw null;
            }
        }
        this.entries = list;
    }

    public boolean equals(Object obj) {
        List<FileMetadata> list;
        List<FileMetadata> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            ListRevisionsResult listRevisionsResult = (ListRevisionsResult) obj;
            if (this.isDeleted == listRevisionsResult.isDeleted && ((list = this.entries) == (list2 = listRevisionsResult.entries) || list.equals(list2))) {
                Date date = this.serverDeleted;
                Date date2 = listRevisionsResult.serverDeleted;
                if (date == date2) {
                    return true;
                }
                if (date != null && date.equals(date2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<FileMetadata> getEntries() {
        return this.entries;
    }

    public boolean getIsDeleted() {
        return this.isDeleted;
    }

    public Date getServerDeleted() {
        return this.serverDeleted;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.isDeleted), this.serverDeleted, this.entries});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
