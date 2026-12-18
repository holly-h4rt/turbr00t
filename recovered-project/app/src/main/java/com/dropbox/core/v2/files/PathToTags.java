package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.TagObject;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PathToTags {
    protected final String path;
    protected final List<TagObject> tags;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PathToTags> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PathToTags deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PathToTags pathToTags = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("tags".equals(mo4081)) {
                        list = (List) StoneSerializers.list(TagObject.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"path\" missing.";
                } else {
                    if (list != null) {
                        pathToTags = new PathToTags(str2, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(pathToTags, pathToTags.toStringMultiline());
                        return pathToTags;
                    }
                    m5288 = "Required field \"tags\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return pathToTags;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PathToTags pathToTags, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) pathToTags.path, w51Var);
            w51Var.mo5803("tags");
            StoneSerializers.list(TagObject.Serializer.INSTANCE).serialize((StoneSerializer) pathToTags.tags, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PathToTags(String str, List<TagObject> list) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("/(.|[\\r\\n])*", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (list == null) {
            jk.m6316("Required value for 'tags' is null");
            throw null;
        }
        Iterator<TagObject> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'tags' is null");
                throw null;
            }
        }
        this.tags = list;
    }

    public boolean equals(Object obj) {
        PathToTags pathToTags;
        String str;
        String str2;
        List<TagObject> list;
        List<TagObject> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (pathToTags = (PathToTags) obj).path) || str.equals(str2)) && ((list = this.tags) == (list2 = pathToTags.tags) || list.equals(list2));
        }
        return true;
    }

    public String getPath() {
        return this.path;
    }

    public List<TagObject> getTags() {
        return this.tags;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.tags});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
