package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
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

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class BinderRenameSectionDetails {
    protected final String binderItemName;
    protected final String docTitle;
    protected final String eventUuid;
    protected final String previousBinderItemName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<BinderRenameSectionDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public BinderRenameSectionDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            BinderRenameSectionDetails binderRenameSectionDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("event_uuid".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("doc_title".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("binder_item_name".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_binder_item_name".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"event_uuid\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"doc_title\" missing.";
                } else {
                    if (str4 != null) {
                        binderRenameSectionDetails = new BinderRenameSectionDetails(str2, str3, str4, str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(binderRenameSectionDetails, binderRenameSectionDetails.toStringMultiline());
                        return binderRenameSectionDetails;
                    }
                    m5288 = "Required field \"binder_item_name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return binderRenameSectionDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(BinderRenameSectionDetails binderRenameSectionDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("event_uuid");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), binderRenameSectionDetails.eventUuid, w51Var, "doc_title"), binderRenameSectionDetails.docTitle, w51Var, "binder_item_name").serialize((StoneSerializer) binderRenameSectionDetails.binderItemName, w51Var);
            if (binderRenameSectionDetails.previousBinderItemName != null) {
                zw1.m10447("previous_binder_item_name", w51Var).serialize((StoneSerializer) binderRenameSectionDetails.previousBinderItemName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public BinderRenameSectionDetails(String str, String str2, String str3) {
        this(str, str2, str3, null);
    }

    public BinderRenameSectionDetails(String str, String str2, String str3, String str4) {
        if (str == null) {
            jk.m6316("Required value for 'eventUuid' is null");
            throw null;
        }
        this.eventUuid = str;
        if (str2 == null) {
            jk.m6316("Required value for 'docTitle' is null");
            throw null;
        }
        this.docTitle = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'binderItemName' is null");
            throw null;
        }
        this.binderItemName = str3;
        this.previousBinderItemName = str4;
    }

    public boolean equals(Object obj) {
        BinderRenameSectionDetails binderRenameSectionDetails;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.eventUuid) == (str2 = (binderRenameSectionDetails = (BinderRenameSectionDetails) obj).eventUuid) || str.equals(str2)) && (((str3 = this.docTitle) == (str4 = binderRenameSectionDetails.docTitle) || str3.equals(str4)) && ((str5 = this.binderItemName) == (str6 = binderRenameSectionDetails.binderItemName) || str5.equals(str6))))) {
            String str7 = this.previousBinderItemName;
            String str8 = binderRenameSectionDetails.previousBinderItemName;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public String getBinderItemName() {
        return this.binderItemName;
    }

    public String getDocTitle() {
        return this.docTitle;
    }

    public String getEventUuid() {
        return this.eventUuid;
    }

    public String getPreviousBinderItemName() {
        return this.previousBinderItemName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eventUuid, this.docTitle, this.binderItemName, this.previousBinderItemName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
