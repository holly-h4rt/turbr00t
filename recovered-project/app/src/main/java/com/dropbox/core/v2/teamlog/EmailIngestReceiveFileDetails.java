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
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class EmailIngestReceiveFileDetails {
    protected final List<String> attachmentNames;
    protected final String fromEmail;
    protected final String fromName;
    protected final String inboxName;
    protected final String subject;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final List<String> attachmentNames;
        protected String fromEmail;
        protected String fromName;
        protected final String inboxName;
        protected String subject;

        public Builder(String str, List<String> list) {
            if (str == null) {
                jk.m6316("Required value for 'inboxName' is null");
                throw null;
            }
            this.inboxName = str;
            if (list == null) {
                jk.m6316("Required value for 'attachmentNames' is null");
                throw null;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'attachmentNames' is null");
                    throw null;
                }
            }
            this.attachmentNames = list;
            this.subject = null;
            this.fromName = null;
            this.fromEmail = null;
        }

        public EmailIngestReceiveFileDetails build() {
            return new EmailIngestReceiveFileDetails(this.inboxName, this.attachmentNames, this.subject, this.fromName, this.fromEmail);
        }

        public Builder withFromEmail(String str) {
            if (str == null || str.length() <= 255) {
                this.fromEmail = str;
                return this;
            }
            jk.m6316("String 'fromEmail' is longer than 255");
            return null;
        }

        public Builder withFromName(String str) {
            this.fromName = str;
            return this;
        }

        public Builder withSubject(String str) {
            this.subject = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<EmailIngestReceiveFileDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public EmailIngestReceiveFileDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                List list = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("inbox_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("attachment_names".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("subject".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("from_name".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("from_email".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"inbox_name\" missing.";
                } else {
                    if (list != null) {
                        EmailIngestReceiveFileDetails emailIngestReceiveFileDetails = new EmailIngestReceiveFileDetails(str2, list, str3, str4, str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(emailIngestReceiveFileDetails, emailIngestReceiveFileDetails.toStringMultiline());
                        return emailIngestReceiveFileDetails;
                    }
                    m5288 = "Required field \"attachment_names\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(EmailIngestReceiveFileDetails emailIngestReceiveFileDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("inbox_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) emailIngestReceiveFileDetails.inboxName, w51Var);
            w51Var.mo5803("attachment_names");
            StoneSerializers.list(StoneSerializers.string()).serialize((StoneSerializer) emailIngestReceiveFileDetails.attachmentNames, w51Var);
            if (emailIngestReceiveFileDetails.subject != null) {
                zw1.m10447("subject", w51Var).serialize((StoneSerializer) emailIngestReceiveFileDetails.subject, w51Var);
            }
            if (emailIngestReceiveFileDetails.fromName != null) {
                zw1.m10447("from_name", w51Var).serialize((StoneSerializer) emailIngestReceiveFileDetails.fromName, w51Var);
            }
            if (emailIngestReceiveFileDetails.fromEmail != null) {
                zw1.m10447("from_email", w51Var).serialize((StoneSerializer) emailIngestReceiveFileDetails.fromEmail, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public EmailIngestReceiveFileDetails(String str, List<String> list) {
        this(str, list, null, null, null);
    }

    public EmailIngestReceiveFileDetails(String str, List<String> list, String str2, String str3, String str4) {
        if (str == null) {
            jk.m6316("Required value for 'inboxName' is null");
            throw null;
        }
        this.inboxName = str;
        if (list == null) {
            jk.m6316("Required value for 'attachmentNames' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'attachmentNames' is null");
                throw null;
            }
        }
        this.attachmentNames = list;
        this.subject = str2;
        this.fromName = str3;
        if (str4 == null || str4.length() <= 255) {
            this.fromEmail = str4;
        } else {
            jk.m6316("String 'fromEmail' is longer than 255");
            throw null;
        }
    }

    public static Builder newBuilder(String str, List<String> list) {
        return new Builder(str, list);
    }

    public boolean equals(Object obj) {
        EmailIngestReceiveFileDetails emailIngestReceiveFileDetails;
        String str;
        String str2;
        List<String> list;
        List<String> list2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.inboxName) == (str2 = (emailIngestReceiveFileDetails = (EmailIngestReceiveFileDetails) obj).inboxName) || str.equals(str2)) && (((list = this.attachmentNames) == (list2 = emailIngestReceiveFileDetails.attachmentNames) || list.equals(list2)) && (((str3 = this.subject) == (str4 = emailIngestReceiveFileDetails.subject) || (str3 != null && str3.equals(str4))) && ((str5 = this.fromName) == (str6 = emailIngestReceiveFileDetails.fromName) || (str5 != null && str5.equals(str6))))))) {
            String str7 = this.fromEmail;
            String str8 = emailIngestReceiveFileDetails.fromEmail;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getAttachmentNames() {
        return this.attachmentNames;
    }

    public String getFromEmail() {
        return this.fromEmail;
    }

    public String getFromName() {
        return this.fromName;
    }

    public String getInboxName() {
        return this.inboxName;
    }

    public String getSubject() {
        return this.subject;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.inboxName, this.attachmentNames, this.subject, this.fromName, this.fromEmail});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
