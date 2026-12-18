package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.team.TeamMemberStatus;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldHeldRevisionMetadata {
    protected final String authorEmail;
    protected final String authorMemberId;
    protected final TeamMemberStatus authorMemberStatus;
    protected final String contentHash;
    protected final String fileType;
    protected final String newFilename;
    protected final String originalFilePath;
    protected final String originalRevisionId;
    protected final Date serverModified;
    protected final long size;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LegalHoldHeldRevisionMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldHeldRevisionMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                Date date = null;
                String str5 = null;
                TeamMemberStatus teamMemberStatus = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_filename".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("original_revision_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("original_file_path".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("server_modified".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("author_member_id".equals(mo4081)) {
                        str5 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("author_member_status".equals(mo4081)) {
                        teamMemberStatus = TeamMemberStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("author_email".equals(mo4081)) {
                        str6 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("file_type".equals(mo4081)) {
                        str7 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("size".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("content_hash".equals(mo4081)) {
                        str8 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"new_filename\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"original_revision_id\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"original_file_path\" missing.";
                } else if (date == null) {
                    m5288 = "Required field \"server_modified\" missing.";
                } else if (str5 == null) {
                    m5288 = "Required field \"author_member_id\" missing.";
                } else if (teamMemberStatus == null) {
                    m5288 = "Required field \"author_member_status\" missing.";
                } else if (str6 == null) {
                    m5288 = "Required field \"author_email\" missing.";
                } else if (str7 == null) {
                    m5288 = "Required field \"file_type\" missing.";
                } else if (l == null) {
                    m5288 = "Required field \"size\" missing.";
                } else {
                    if (str8 != null) {
                        LegalHoldHeldRevisionMetadata legalHoldHeldRevisionMetadata = new LegalHoldHeldRevisionMetadata(str2, str3, str4, date, str5, teamMemberStatus, str6, str7, l.longValue(), str8);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(legalHoldHeldRevisionMetadata, legalHoldHeldRevisionMetadata.toStringMultiline());
                        return legalHoldHeldRevisionMetadata;
                    }
                    m5288 = "Required field \"content_hash\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldHeldRevisionMetadata legalHoldHeldRevisionMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_filename");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), legalHoldHeldRevisionMetadata.newFilename, w51Var, "original_revision_id"), legalHoldHeldRevisionMetadata.originalRevisionId, w51Var, "original_file_path").serialize((StoneSerializer) legalHoldHeldRevisionMetadata.originalFilePath, w51Var);
            w51Var.mo5803("server_modified");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) legalHoldHeldRevisionMetadata.serverModified, w51Var);
            w51Var.mo5803("author_member_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) legalHoldHeldRevisionMetadata.authorMemberId, w51Var);
            w51Var.mo5803("author_member_status");
            TeamMemberStatus.Serializer.INSTANCE.serialize(legalHoldHeldRevisionMetadata.authorMemberStatus, w51Var);
            w51Var.mo5803("author_email");
            zw1.m10459(StoneSerializers.string(), legalHoldHeldRevisionMetadata.authorEmail, w51Var, "file_type").serialize((StoneSerializer) legalHoldHeldRevisionMetadata.fileType, w51Var);
            w51Var.mo5803("size");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(legalHoldHeldRevisionMetadata.size), w51Var);
            w51Var.mo5803("content_hash");
            StoneSerializers.string().serialize((StoneSerializer<String>) legalHoldHeldRevisionMetadata.contentHash, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldHeldRevisionMetadata(String str, String str2, String str3, Date date, String str4, TeamMemberStatus teamMemberStatus, String str5, String str6, long j, String str7) {
        if (str == null) {
            jk.m6316("Required value for 'newFilename' is null");
            throw null;
        }
        this.newFilename = str;
        if (str2 == null) {
            jk.m6316("Required value for 'originalRevisionId' is null");
            throw null;
        }
        if (str2.length() < 9) {
            jk.m6316("String 'originalRevisionId' is shorter than 9");
            throw null;
        }
        if (!Pattern.matches("[0-9a-f]+", str2)) {
            jk.m6316("String 'originalRevisionId' does not match pattern");
            throw null;
        }
        this.originalRevisionId = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'originalFilePath' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*)?", str3)) {
            jk.m6316("String 'originalFilePath' does not match pattern");
            throw null;
        }
        this.originalFilePath = str3;
        if (date == null) {
            jk.m6316("Required value for 'serverModified' is null");
            throw null;
        }
        this.serverModified = LangUtil.truncateMillis(date);
        if (str4 == null) {
            jk.m6316("Required value for 'authorMemberId' is null");
            throw null;
        }
        this.authorMemberId = str4;
        if (teamMemberStatus == null) {
            jk.m6316("Required value for 'authorMemberStatus' is null");
            throw null;
        }
        this.authorMemberStatus = teamMemberStatus;
        if (str5 == null) {
            jk.m6316("Required value for 'authorEmail' is null");
            throw null;
        }
        if (str5.length() > 255) {
            jk.m6316("String 'authorEmail' is longer than 255");
            throw null;
        }
        if (!Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str5)) {
            jk.m6316("String 'authorEmail' does not match pattern");
            throw null;
        }
        this.authorEmail = str5;
        if (str6 == null) {
            jk.m6316("Required value for 'fileType' is null");
            throw null;
        }
        this.fileType = str6;
        this.size = j;
        if (str7 == null) {
            jk.m6316("Required value for 'contentHash' is null");
            throw null;
        }
        if (str7.length() < 64) {
            jk.m6316("String 'contentHash' is shorter than 64");
            throw null;
        }
        if (str7.length() <= 64) {
            this.contentHash = str7;
        } else {
            jk.m6316("String 'contentHash' is longer than 64");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        LegalHoldHeldRevisionMetadata legalHoldHeldRevisionMetadata;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Date date;
        Date date2;
        String str7;
        String str8;
        TeamMemberStatus teamMemberStatus;
        TeamMemberStatus teamMemberStatus2;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.newFilename) == (str2 = (legalHoldHeldRevisionMetadata = (LegalHoldHeldRevisionMetadata) obj).newFilename) || str.equals(str2)) && (((str3 = this.originalRevisionId) == (str4 = legalHoldHeldRevisionMetadata.originalRevisionId) || str3.equals(str4)) && (((str5 = this.originalFilePath) == (str6 = legalHoldHeldRevisionMetadata.originalFilePath) || str5.equals(str6)) && (((date = this.serverModified) == (date2 = legalHoldHeldRevisionMetadata.serverModified) || date.equals(date2)) && (((str7 = this.authorMemberId) == (str8 = legalHoldHeldRevisionMetadata.authorMemberId) || str7.equals(str8)) && (((teamMemberStatus = this.authorMemberStatus) == (teamMemberStatus2 = legalHoldHeldRevisionMetadata.authorMemberStatus) || teamMemberStatus.equals(teamMemberStatus2)) && (((str9 = this.authorEmail) == (str10 = legalHoldHeldRevisionMetadata.authorEmail) || str9.equals(str10)) && (((str11 = this.fileType) == (str12 = legalHoldHeldRevisionMetadata.fileType) || str11.equals(str12)) && this.size == legalHoldHeldRevisionMetadata.size && ((str13 = this.contentHash) == (str14 = legalHoldHeldRevisionMetadata.contentHash) || str13.equals(str14)))))))));
        }
        return true;
    }

    public String getAuthorEmail() {
        return this.authorEmail;
    }

    public String getAuthorMemberId() {
        return this.authorMemberId;
    }

    public TeamMemberStatus getAuthorMemberStatus() {
        return this.authorMemberStatus;
    }

    public String getContentHash() {
        return this.contentHash;
    }

    public String getFileType() {
        return this.fileType;
    }

    public String getNewFilename() {
        return this.newFilename;
    }

    public String getOriginalFilePath() {
        return this.originalFilePath;
    }

    public String getOriginalRevisionId() {
        return this.originalRevisionId;
    }

    public Date getServerModified() {
        return this.serverModified;
    }

    public long getSize() {
        return this.size;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newFilename, this.originalRevisionId, this.originalFilePath, this.serverModified, this.authorMemberId, this.authorMemberStatus, this.authorEmail, this.fileType, Long.valueOf(this.size), this.contentHash});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
