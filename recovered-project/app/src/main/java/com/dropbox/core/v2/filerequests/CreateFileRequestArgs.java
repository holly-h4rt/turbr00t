package com.dropbox.core.v2.filerequests;

import acr.browser.lightning.view.BookmarksWriter;
import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.filerequests.FileRequestDeadline;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateFileRequestArgs {
    protected final FileRequestDeadline deadline;
    protected final String description;
    protected final String destination;
    protected final boolean open;
    protected final String title;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected FileRequestDeadline deadline;
        protected String description;
        protected final String destination;
        protected boolean open;
        protected final String title;

        public Builder(String str, String str2) {
            if (str == null) {
                jk.m6316("Required value for 'title' is null");
                throw null;
            }
            if (str.length() < 1) {
                jk.m6316("String 'title' is shorter than 1");
                throw null;
            }
            this.title = str;
            if (str2 == null) {
                jk.m6316("Required value for 'destination' is null");
                throw null;
            }
            if (!Pattern.matches("/(.|[\\r\\n])*", str2)) {
                jk.m6316("String 'destination' does not match pattern");
                throw null;
            }
            this.destination = str2;
            this.deadline = null;
            this.open = true;
            this.description = null;
        }

        public CreateFileRequestArgs build() {
            return new CreateFileRequestArgs(this.title, this.destination, this.deadline, this.open, this.description);
        }

        public Builder withDeadline(FileRequestDeadline fileRequestDeadline) {
            this.deadline = fileRequestDeadline;
            return this;
        }

        public Builder withDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder withOpen(Boolean bool) {
            this.open = bool != null ? bool.booleanValue() : true;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<CreateFileRequestArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public CreateFileRequestArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.TRUE;
                String str2 = null;
                String str3 = null;
                FileRequestDeadline fileRequestDeadline = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if (BookmarksWriter.TITLE.equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("destination".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("deadline".equals(mo4081)) {
                        fileRequestDeadline = (FileRequestDeadline) StoneSerializers.nullableStruct(FileRequestDeadline.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("open".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("description".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"title\" missing.";
                } else {
                    if (str3 != null) {
                        CreateFileRequestArgs createFileRequestArgs = new CreateFileRequestArgs(str2, str3, fileRequestDeadline, bool.booleanValue(), str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(createFileRequestArgs, createFileRequestArgs.toStringMultiline());
                        return createFileRequestArgs;
                    }
                    m5288 = "Required field \"destination\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(CreateFileRequestArgs createFileRequestArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803(BookmarksWriter.TITLE);
            zw1.m10459(StoneSerializers.string(), createFileRequestArgs.title, w51Var, "destination").serialize((StoneSerializer) createFileRequestArgs.destination, w51Var);
            if (createFileRequestArgs.deadline != null) {
                w51Var.mo5803("deadline");
                StoneSerializers.nullableStruct(FileRequestDeadline.Serializer.INSTANCE).serialize((StructSerializer) createFileRequestArgs.deadline, w51Var);
            }
            w51Var.mo5803("open");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(createFileRequestArgs.open), w51Var);
            if (createFileRequestArgs.description != null) {
                zw1.m10447("description", w51Var).serialize((StoneSerializer) createFileRequestArgs.description, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public CreateFileRequestArgs(String str, String str2) {
        this(str, str2, null, true, null);
    }

    public CreateFileRequestArgs(String str, String str2, FileRequestDeadline fileRequestDeadline, boolean z, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'title' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'title' is shorter than 1");
            throw null;
        }
        this.title = str;
        if (str2 == null) {
            jk.m6316("Required value for 'destination' is null");
            throw null;
        }
        if (!Pattern.matches("/(.|[\\r\\n])*", str2)) {
            jk.m6316("String 'destination' does not match pattern");
            throw null;
        }
        this.destination = str2;
        this.deadline = fileRequestDeadline;
        this.open = z;
        this.description = str3;
    }

    public static Builder newBuilder(String str, String str2) {
        return new Builder(str, str2);
    }

    public boolean equals(Object obj) {
        CreateFileRequestArgs createFileRequestArgs;
        String str;
        String str2;
        String str3;
        String str4;
        FileRequestDeadline fileRequestDeadline;
        FileRequestDeadline fileRequestDeadline2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.title) == (str2 = (createFileRequestArgs = (CreateFileRequestArgs) obj).title) || str.equals(str2)) && (((str3 = this.destination) == (str4 = createFileRequestArgs.destination) || str3.equals(str4)) && (((fileRequestDeadline = this.deadline) == (fileRequestDeadline2 = createFileRequestArgs.deadline) || (fileRequestDeadline != null && fileRequestDeadline.equals(fileRequestDeadline2))) && this.open == createFileRequestArgs.open)))) {
            String str5 = this.description;
            String str6 = createFileRequestArgs.description;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public FileRequestDeadline getDeadline() {
        return this.deadline;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDestination() {
        return this.destination;
    }

    public boolean getOpen() {
        return this.open;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.destination, this.deadline, Boolean.valueOf(this.open), this.description});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
