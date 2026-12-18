package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.TemplateFilterBase;
import com.dropbox.core.v2.files.SharedLink;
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
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderArg {
    protected final boolean includeDeleted;
    protected final boolean includeHasExplicitSharedMembers;
    protected final boolean includeMediaInfo;
    protected final boolean includeMountedFolders;
    protected final boolean includeNonDownloadableFiles;
    protected final TemplateFilterBase includePropertyGroups;
    protected final Long limit;
    protected final String path;
    protected final boolean recursive;
    protected final SharedLink sharedLink;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected boolean includeDeleted;
        protected boolean includeHasExplicitSharedMembers;
        protected boolean includeMediaInfo;
        protected boolean includeMountedFolders;
        protected boolean includeNonDownloadableFiles;
        protected TemplateFilterBase includePropertyGroups;
        protected Long limit;
        protected final String path;
        protected boolean recursive;
        protected SharedLink sharedLink;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'path' is null");
                throw null;
            }
            if (!Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", str)) {
                jk.m6316("String 'path' does not match pattern");
                throw null;
            }
            this.path = str;
            this.recursive = false;
            this.includeMediaInfo = false;
            this.includeDeleted = false;
            this.includeHasExplicitSharedMembers = false;
            this.includeMountedFolders = true;
            this.limit = null;
            this.sharedLink = null;
            this.includePropertyGroups = null;
            this.includeNonDownloadableFiles = true;
        }

        public ListFolderArg build() {
            return new ListFolderArg(this.path, this.recursive, this.includeMediaInfo, this.includeDeleted, this.includeHasExplicitSharedMembers, this.includeMountedFolders, this.limit, this.sharedLink, this.includePropertyGroups, this.includeNonDownloadableFiles);
        }

        public Builder withIncludeDeleted(Boolean bool) {
            this.includeDeleted = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withIncludeHasExplicitSharedMembers(Boolean bool) {
            this.includeHasExplicitSharedMembers = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withIncludeMediaInfo(Boolean bool) {
            this.includeMediaInfo = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withIncludeMountedFolders(Boolean bool) {
            this.includeMountedFolders = bool != null ? bool.booleanValue() : true;
            return this;
        }

        public Builder withIncludeNonDownloadableFiles(Boolean bool) {
            this.includeNonDownloadableFiles = bool != null ? bool.booleanValue() : true;
            return this;
        }

        public Builder withIncludePropertyGroups(TemplateFilterBase templateFilterBase) {
            this.includePropertyGroups = templateFilterBase;
            return this;
        }

        public Builder withLimit(Long l) {
            String str;
            if (l != null) {
                if (l.longValue() >= 1) {
                    str = l.longValue() > 2000 ? "Number 'limit' is larger than 2000L" : "Number 'limit' is smaller than 1L";
                }
                jk.m6316(str);
                return null;
            }
            this.limit = l;
            return this;
        }

        public Builder withRecursive(Boolean bool) {
            this.recursive = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withSharedLink(SharedLink sharedLink) {
            this.sharedLink = sharedLink;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListFolderArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListFolderArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                Long l = null;
                SharedLink sharedLink = null;
                TemplateFilterBase templateFilterBase = null;
                Boolean bool2 = bool;
                Boolean bool3 = bool2;
                Boolean bool4 = Boolean.TRUE;
                Boolean bool5 = bool4;
                Boolean bool6 = bool3;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("recursive".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("include_media_info".equals(mo4081)) {
                        bool6 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("include_deleted".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("include_has_explicit_shared_members".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("include_mounted_folders".equals(mo4081)) {
                        bool4 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("limit".equals(mo4081)) {
                        l = (Long) StoneSerializers.nullable(StoneSerializers.uInt32()).deserialize(f61Var);
                    } else if ("shared_link".equals(mo4081)) {
                        sharedLink = (SharedLink) StoneSerializers.nullableStruct(SharedLink.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("include_property_groups".equals(mo4081)) {
                        templateFilterBase = (TemplateFilterBase) StoneSerializers.nullable(TemplateFilterBase.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("include_non_downloadable_files".equals(mo4081)) {
                        bool5 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    ListFolderArg listFolderArg = new ListFolderArg(str2, bool.booleanValue(), bool6.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), bool4.booleanValue(), l, sharedLink, templateFilterBase, bool5.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(listFolderArg, listFolderArg.toStringMultiline());
                    return listFolderArg;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListFolderArg listFolderArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            vs1.m9744(listFolderArg.includeHasExplicitSharedMembers, vs1.m9744(listFolderArg.includeDeleted, vs1.m9744(listFolderArg.includeMediaInfo, vs1.m9744(listFolderArg.recursive, zw1.m10443(StoneSerializers.string(), listFolderArg.path, w51Var, "recursive"), w51Var, "include_media_info"), w51Var, "include_deleted"), w51Var, "include_has_explicit_shared_members"), w51Var, "include_mounted_folders").serialize((StoneSerializer) Boolean.valueOf(listFolderArg.includeMountedFolders), w51Var);
            if (listFolderArg.limit != null) {
                w51Var.mo5803("limit");
                StoneSerializers.nullable(StoneSerializers.uInt32()).serialize((StoneSerializer) listFolderArg.limit, w51Var);
            }
            if (listFolderArg.sharedLink != null) {
                w51Var.mo5803("shared_link");
                StoneSerializers.nullableStruct(SharedLink.Serializer.INSTANCE).serialize((StructSerializer) listFolderArg.sharedLink, w51Var);
            }
            if (listFolderArg.includePropertyGroups != null) {
                w51Var.mo5803("include_property_groups");
                StoneSerializers.nullable(TemplateFilterBase.Serializer.INSTANCE).serialize((StoneSerializer) listFolderArg.includePropertyGroups, w51Var);
            }
            w51Var.mo5803("include_non_downloadable_files");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(listFolderArg.includeNonDownloadableFiles), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListFolderArg(String str) {
        this(str, false, false, false, false, true, null, null, null, true);
    }

    public ListFolderArg(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Long l, SharedLink sharedLink, TemplateFilterBase templateFilterBase, boolean z6) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        this.recursive = z;
        this.includeMediaInfo = z2;
        this.includeDeleted = z3;
        this.includeHasExplicitSharedMembers = z4;
        this.includeMountedFolders = z5;
        if (l != null) {
            if (l.longValue() < 1) {
                jk.m6316("Number 'limit' is smaller than 1L");
                throw null;
            }
            if (l.longValue() > 2000) {
                jk.m6316("Number 'limit' is larger than 2000L");
                throw null;
            }
        }
        this.limit = l;
        this.sharedLink = sharedLink;
        this.includePropertyGroups = templateFilterBase;
        this.includeNonDownloadableFiles = z6;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        ListFolderArg listFolderArg;
        String str;
        String str2;
        Long l;
        Long l2;
        SharedLink sharedLink;
        SharedLink sharedLink2;
        TemplateFilterBase templateFilterBase;
        TemplateFilterBase templateFilterBase2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (listFolderArg = (ListFolderArg) obj).path) || str.equals(str2)) && this.recursive == listFolderArg.recursive && this.includeMediaInfo == listFolderArg.includeMediaInfo && this.includeDeleted == listFolderArg.includeDeleted && this.includeHasExplicitSharedMembers == listFolderArg.includeHasExplicitSharedMembers && this.includeMountedFolders == listFolderArg.includeMountedFolders && (((l = this.limit) == (l2 = listFolderArg.limit) || (l != null && l.equals(l2))) && (((sharedLink = this.sharedLink) == (sharedLink2 = listFolderArg.sharedLink) || (sharedLink != null && sharedLink.equals(sharedLink2))) && (((templateFilterBase = this.includePropertyGroups) == (templateFilterBase2 = listFolderArg.includePropertyGroups) || (templateFilterBase != null && templateFilterBase.equals(templateFilterBase2))) && this.includeNonDownloadableFiles == listFolderArg.includeNonDownloadableFiles)));
        }
        return true;
    }

    public boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    public boolean getIncludeHasExplicitSharedMembers() {
        return this.includeHasExplicitSharedMembers;
    }

    public boolean getIncludeMediaInfo() {
        return this.includeMediaInfo;
    }

    public boolean getIncludeMountedFolders() {
        return this.includeMountedFolders;
    }

    public boolean getIncludeNonDownloadableFiles() {
        return this.includeNonDownloadableFiles;
    }

    public TemplateFilterBase getIncludePropertyGroups() {
        return this.includePropertyGroups;
    }

    public Long getLimit() {
        return this.limit;
    }

    public String getPath() {
        return this.path;
    }

    public boolean getRecursive() {
        return this.recursive;
    }

    public SharedLink getSharedLink() {
        return this.sharedLink;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, Boolean.valueOf(this.recursive), Boolean.valueOf(this.includeMediaInfo), Boolean.valueOf(this.includeDeleted), Boolean.valueOf(this.includeHasExplicitSharedMembers), Boolean.valueOf(this.includeMountedFolders), this.limit, this.sharedLink, this.includePropertyGroups, Boolean.valueOf(this.includeNonDownloadableFiles)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
