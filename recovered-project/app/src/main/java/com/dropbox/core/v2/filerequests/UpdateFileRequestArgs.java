package com.dropbox.core.v2.filerequests;

import acr.browser.lightning.view.BookmarksWriter;
import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.filerequests.UpdateFileRequestDeadline;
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
public class UpdateFileRequestArgs {
    protected final UpdateFileRequestDeadline deadline;
    protected final String description;
    protected final String destination;
    protected final String id;
    protected final Boolean open;
    protected final String title;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected UpdateFileRequestDeadline deadline;
        protected String description;
        protected String destination;
        protected final String id;
        protected Boolean open;
        protected String title;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'id' is null");
                throw null;
            }
            if (str.length() < 1) {
                jk.m6316("String 'id' is shorter than 1");
                throw null;
            }
            if (!Pattern.matches("[-_0-9a-zA-Z]+", str)) {
                jk.m6316("String 'id' does not match pattern");
                throw null;
            }
            this.id = str;
            this.title = null;
            this.destination = null;
            this.deadline = UpdateFileRequestDeadline.NO_UPDATE;
            this.open = null;
            this.description = null;
        }

        public UpdateFileRequestArgs build() {
            return new UpdateFileRequestArgs(this.id, this.title, this.destination, this.deadline, this.open, this.description);
        }

        public Builder withDeadline(UpdateFileRequestDeadline updateFileRequestDeadline) {
            if (updateFileRequestDeadline == null) {
                updateFileRequestDeadline = UpdateFileRequestDeadline.NO_UPDATE;
            }
            this.deadline = updateFileRequestDeadline;
            return this;
        }

        public Builder withDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder withDestination(String str) {
            if (str == null || Pattern.matches("/(.|[\\r\\n])*", str)) {
                this.destination = str;
                return this;
            }
            jk.m6316("String 'destination' does not match pattern");
            return null;
        }

        public Builder withOpen(Boolean bool) {
            this.open = bool;
            return this;
        }

        public Builder withTitle(String str) {
            if (str == null || str.length() >= 1) {
                this.title = str;
                return this;
            }
            jk.m6316("String 'title' is shorter than 1");
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UpdateFileRequestArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UpdateFileRequestArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            String str2;
            Boolean bool;
            String str3;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool2 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                UpdateFileRequestDeadline updateFileRequestDeadline = UpdateFileRequestDeadline.NO_UPDATE;
                String str7 = null;
                loop0: while (true) {
                    str2 = str6;
                    bool = bool2;
                    str3 = str7;
                    while (((cu1) f61Var).f3865 == o61.f10578) {
                        String mo4081 = f61Var.mo4081();
                        f61Var.mo5318();
                        if ("id".equals(mo4081)) {
                            str3 = StoneSerializers.string().deserialize(f61Var);
                        } else if (BookmarksWriter.TITLE.equals(mo4081)) {
                            str4 = (String) zw1.m10448(f61Var);
                        } else if ("destination".equals(mo4081)) {
                            str5 = (String) zw1.m10448(f61Var);
                        } else {
                            if ("deadline".equals(mo4081)) {
                                break;
                            }
                            if ("open".equals(mo4081)) {
                                bool = (Boolean) zw1.m10456(f61Var);
                            } else if ("description".equals(mo4081)) {
                                str2 = (String) zw1.m10448(f61Var);
                            } else {
                                StoneSerializer.skipValue(f61Var);
                            }
                        }
                    }
                    updateFileRequestDeadline = UpdateFileRequestDeadline.Serializer.INSTANCE.deserialize(f61Var);
                    str7 = str3;
                    bool2 = bool;
                    str6 = str2;
                }
                if (str3 != null) {
                    UpdateFileRequestArgs updateFileRequestArgs = new UpdateFileRequestArgs(str3, str4, str5, updateFileRequestDeadline, bool, str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(updateFileRequestArgs, updateFileRequestArgs.toStringMultiline());
                    return updateFileRequestArgs;
                }
                m5288 = "Required field \"id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UpdateFileRequestArgs updateFileRequestArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            StoneSerializers.string().serialize((StoneSerializer<String>) updateFileRequestArgs.id, w51Var);
            if (updateFileRequestArgs.title != null) {
                zw1.m10447(BookmarksWriter.TITLE, w51Var).serialize((StoneSerializer) updateFileRequestArgs.title, w51Var);
            }
            if (updateFileRequestArgs.destination != null) {
                zw1.m10447("destination", w51Var).serialize((StoneSerializer) updateFileRequestArgs.destination, w51Var);
            }
            w51Var.mo5803("deadline");
            UpdateFileRequestDeadline.Serializer.INSTANCE.serialize(updateFileRequestArgs.deadline, w51Var);
            if (updateFileRequestArgs.open != null) {
                zw1.m10453("open", w51Var).serialize((StoneSerializer) updateFileRequestArgs.open, w51Var);
            }
            if (updateFileRequestArgs.description != null) {
                zw1.m10447("description", w51Var).serialize((StoneSerializer) updateFileRequestArgs.description, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UpdateFileRequestArgs(String str) {
        this(str, null, null, UpdateFileRequestDeadline.NO_UPDATE, null, null);
    }

    public UpdateFileRequestArgs(String str, String str2, String str3, UpdateFileRequestDeadline updateFileRequestDeadline, Boolean bool, String str4) {
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'id' is shorter than 1");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z]+", str)) {
            jk.m6316("String 'id' does not match pattern");
            throw null;
        }
        this.id = str;
        if (str2 != null && str2.length() < 1) {
            jk.m6316("String 'title' is shorter than 1");
            throw null;
        }
        this.title = str2;
        if (str3 != null && !Pattern.matches("/(.|[\\r\\n])*", str3)) {
            jk.m6316("String 'destination' does not match pattern");
            throw null;
        }
        this.destination = str3;
        if (updateFileRequestDeadline == null) {
            jk.m6316("Required value for 'deadline' is null");
            throw null;
        }
        this.deadline = updateFileRequestDeadline;
        this.open = bool;
        this.description = str4;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        UpdateFileRequestArgs updateFileRequestArgs;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        UpdateFileRequestDeadline updateFileRequestDeadline;
        UpdateFileRequestDeadline updateFileRequestDeadline2;
        Boolean bool;
        Boolean bool2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.id) == (str2 = (updateFileRequestArgs = (UpdateFileRequestArgs) obj).id) || str.equals(str2)) && (((str3 = this.title) == (str4 = updateFileRequestArgs.title) || (str3 != null && str3.equals(str4))) && (((str5 = this.destination) == (str6 = updateFileRequestArgs.destination) || (str5 != null && str5.equals(str6))) && (((updateFileRequestDeadline = this.deadline) == (updateFileRequestDeadline2 = updateFileRequestArgs.deadline) || updateFileRequestDeadline.equals(updateFileRequestDeadline2)) && ((bool = this.open) == (bool2 = updateFileRequestArgs.open) || (bool != null && bool.equals(bool2)))))))) {
            String str7 = this.description;
            String str8 = updateFileRequestArgs.description;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public UpdateFileRequestDeadline getDeadline() {
        return this.deadline;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDestination() {
        return this.destination;
    }

    public String getId() {
        return this.id;
    }

    public Boolean getOpen() {
        return this.open;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.title, this.destination, this.deadline, this.open, this.description});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
