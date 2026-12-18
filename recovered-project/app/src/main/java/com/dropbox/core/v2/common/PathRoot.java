package com.dropbox.core.v2.common;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PathRoot {
    public static final PathRoot HOME = new PathRoot().withTag(Tag.HOME);
    public static final PathRoot OTHER = new PathRoot().withTag(Tag.OTHER);
    private Tag _tag;
    private String namespaceIdValue;
    private String rootValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.common.PathRoot$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$common$PathRoot$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$common$PathRoot$Tag = iArr;
            try {
                iArr[Tag.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$common$PathRoot$Tag[Tag.ROOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$common$PathRoot$Tag[Tag.NAMESPACE_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$common$PathRoot$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PathRoot> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PathRoot deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            PathRoot root = "home".equals(readTag) ? PathRoot.HOME : "root".equals(readTag) ? PathRoot.root((String) f30.m5273("root", f61Var, f61Var)) : "namespace_id".equals(readTag) ? PathRoot.namespaceId((String) f30.m5273("namespace_id", f61Var, f61Var)) : PathRoot.OTHER;
            if (z) {
                return root;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return root;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PathRoot pathRoot, w51 w51Var) {
            String str;
            StoneSerializer<String> string;
            String str2;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$common$PathRoot$Tag[pathRoot.tag().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    w51Var.mo5816();
                    writeTag("root", w51Var);
                    w51Var.mo5803("root");
                    string = StoneSerializers.string();
                    str2 = pathRoot.rootValue;
                } else if (i2 != 3) {
                    str = "other";
                } else {
                    w51Var.mo5816();
                    writeTag("namespace_id", w51Var);
                    w51Var.mo5803("namespace_id");
                    string = StoneSerializers.string();
                    str2 = pathRoot.namespaceIdValue;
                }
                string.serialize((StoneSerializer<String>) str2, w51Var);
                w51Var.mo5798();
                return;
            }
            str = "home";
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        HOME,
        ROOT,
        NAMESPACE_ID,
        OTHER
    }

    private PathRoot() {
    }

    public static PathRoot namespaceId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                return new PathRoot().withTagAndNamespaceId(Tag.NAMESPACE_ID, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static PathRoot root(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                return new PathRoot().withTagAndRoot(Tag.ROOT, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private PathRoot withTag(Tag tag) {
        PathRoot pathRoot = new PathRoot();
        pathRoot._tag = tag;
        return pathRoot;
    }

    private PathRoot withTagAndNamespaceId(Tag tag, String str) {
        PathRoot pathRoot = new PathRoot();
        pathRoot._tag = tag;
        pathRoot.namespaceIdValue = str;
        return pathRoot;
    }

    private PathRoot withTagAndRoot(Tag tag, String str) {
        PathRoot pathRoot = new PathRoot();
        pathRoot._tag = tag;
        pathRoot.rootValue = str;
        return pathRoot;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof PathRoot)) {
            PathRoot pathRoot = (PathRoot) obj;
            Tag tag = this._tag;
            if (tag == pathRoot._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$common$PathRoot$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    String str = this.rootValue;
                    String str2 = pathRoot.rootValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    String str3 = this.namespaceIdValue;
                    String str4 = pathRoot.namespaceIdValue;
                    if (str3 == str4 || str3.equals(str4)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getNamespaceIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.NAMESPACE_ID) {
            return this.namespaceIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.NAMESPACE_ID, but was Tag.");
        return null;
    }

    public String getRootValue() {
        Tag tag = this._tag;
        if (tag == Tag.ROOT) {
            return this.rootValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ROOT, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.rootValue, this.namespaceIdValue});
    }

    public boolean isHome() {
        return this._tag == Tag.HOME;
    }

    public boolean isNamespaceId() {
        return this._tag == Tag.NAMESPACE_ID;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isRoot() {
        return this._tag == Tag.ROOT;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
