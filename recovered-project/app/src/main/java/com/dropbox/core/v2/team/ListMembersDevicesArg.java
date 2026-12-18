package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListMembersDevicesArg {
    protected final String cursor;
    protected final boolean includeDesktopClients;
    protected final boolean includeMobileClients;
    protected final boolean includeWebSessions;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String cursor = null;
        protected boolean includeWebSessions = true;
        protected boolean includeDesktopClients = true;
        protected boolean includeMobileClients = true;

        public ListMembersDevicesArg build() {
            return new ListMembersDevicesArg(this.cursor, this.includeWebSessions, this.includeDesktopClients, this.includeMobileClients);
        }

        public Builder withCursor(String str) {
            this.cursor = str;
            return this;
        }

        public Builder withIncludeDesktopClients(Boolean bool) {
            this.includeDesktopClients = bool != null ? bool.booleanValue() : true;
            return this;
        }

        public Builder withIncludeMobileClients(Boolean bool) {
            this.includeMobileClients = bool != null ? bool.booleanValue() : true;
            return this;
        }

        public Builder withIncludeWebSessions(Boolean bool) {
            this.includeWebSessions = bool != null ? bool.booleanValue() : true;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListMembersDevicesArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListMembersDevicesArg deserialize(f61 f61Var, boolean z) {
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
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = bool;
            Boolean bool3 = bool2;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("cursor".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("include_web_sessions".equals(mo4081)) {
                    bool = StoneSerializers.boolean_().deserialize(f61Var);
                } else if ("include_desktop_clients".equals(mo4081)) {
                    bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                } else if ("include_mobile_clients".equals(mo4081)) {
                    bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            ListMembersDevicesArg listMembersDevicesArg = new ListMembersDevicesArg(str2, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue());
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(listMembersDevicesArg, listMembersDevicesArg.toStringMultiline());
            return listMembersDevicesArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListMembersDevicesArg listMembersDevicesArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (listMembersDevicesArg.cursor != null) {
                zw1.m10447("cursor", w51Var).serialize((StoneSerializer) listMembersDevicesArg.cursor, w51Var);
            }
            w51Var.mo5803("include_web_sessions");
            vs1.m9744(listMembersDevicesArg.includeDesktopClients, vs1.m9744(listMembersDevicesArg.includeWebSessions, StoneSerializers.boolean_(), w51Var, "include_desktop_clients"), w51Var, "include_mobile_clients").serialize((StoneSerializer) Boolean.valueOf(listMembersDevicesArg.includeMobileClients), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListMembersDevicesArg() {
        this(null, true, true, true);
    }

    public ListMembersDevicesArg(String str, boolean z, boolean z2, boolean z3) {
        this.cursor = str;
        this.includeWebSessions = z;
        this.includeDesktopClients = z2;
        this.includeMobileClients = z3;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        ListMembersDevicesArg listMembersDevicesArg;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.cursor) == (str2 = (listMembersDevicesArg = (ListMembersDevicesArg) obj).cursor) || (str != null && str.equals(str2))) && this.includeWebSessions == listMembersDevicesArg.includeWebSessions && this.includeDesktopClients == listMembersDevicesArg.includeDesktopClients && this.includeMobileClients == listMembersDevicesArg.includeMobileClients;
        }
        return true;
    }

    public String getCursor() {
        return this.cursor;
    }

    public boolean getIncludeDesktopClients() {
        return this.includeDesktopClients;
    }

    public boolean getIncludeMobileClients() {
        return this.includeMobileClients;
    }

    public boolean getIncludeWebSessions() {
        return this.includeWebSessions;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.cursor, Boolean.valueOf(this.includeWebSessions), Boolean.valueOf(this.includeDesktopClients), Boolean.valueOf(this.includeMobileClients)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
