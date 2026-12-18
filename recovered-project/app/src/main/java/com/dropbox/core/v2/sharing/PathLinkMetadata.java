package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.Visibility;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PathLinkMetadata extends LinkMetadata {
    protected final String path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PathLinkMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("path".equals(r1) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public PathLinkMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PathLinkMetadata pathLinkMetadata = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                String str2 = null;
                Visibility visibility = null;
                String str3 = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("url".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("visibility".equals(mo4081)) {
                        visibility = Visibility.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("path".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("expires".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"url\" missing.";
                } else if (visibility == null) {
                    m5288 = "Required field \"visibility\" missing.";
                } else {
                    if (str3 != null) {
                        pathLinkMetadata = new PathLinkMetadata(str2, visibility, str3, date);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(pathLinkMetadata, pathLinkMetadata.toStringMultiline());
                        return pathLinkMetadata;
                    }
                    m5288 = "Required field \"path\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return pathLinkMetadata;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PathLinkMetadata pathLinkMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("path", w51Var);
            w51Var.mo5803("url");
            StoneSerializers.string().serialize((StoneSerializer<String>) pathLinkMetadata.url, w51Var);
            w51Var.mo5803("visibility");
            Visibility.Serializer.INSTANCE.serialize(pathLinkMetadata.visibility, w51Var);
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) pathLinkMetadata.path, w51Var);
            if (pathLinkMetadata.expires != null) {
                vs1.m9740("expires", w51Var).serialize((StoneSerializer) pathLinkMetadata.expires, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PathLinkMetadata(String str, Visibility visibility, String str2) {
        this(str, visibility, str2, null);
    }

    public PathLinkMetadata(String str, Visibility visibility, String str2, Date date) {
        super(str, visibility, date);
        if (str2 != null) {
            this.path = str2;
        } else {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public boolean equals(Object obj) {
        PathLinkMetadata pathLinkMetadata;
        String str;
        String str2;
        Visibility visibility;
        Visibility visibility2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.url) == (str2 = (pathLinkMetadata = (PathLinkMetadata) obj).url) || str.equals(str2)) && (((visibility = this.visibility) == (visibility2 = pathLinkMetadata.visibility) || visibility.equals(visibility2)) && ((str3 = this.path) == (str4 = pathLinkMetadata.path) || str3.equals(str4))))) {
            Date date = this.expires;
            Date date2 = pathLinkMetadata.expires;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public Date getExpires() {
        return this.expires;
    }

    public String getPath() {
        return this.path;
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public String getUrl() {
        return this.url;
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public Visibility getVisibility() {
        return this.visibility;
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.path});
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
