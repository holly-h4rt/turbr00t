package com.dropbox.core.v1;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.util.DumpWriter;
import com.dropbox.core.util.Dumpable;
import com.google.android.gms.common.Scopes;
import i.cu1;
import i.f61;
import i.mw;
import i.o61;
import i.z51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxAccountInfo extends Dumpable {
    private static final JsonReader.FieldMapping FM;
    private static final int FM_country = 2;
    private static final int FM_display_name = 1;
    private static final int FM_email = 6;
    private static final int FM_email_verified = 7;
    private static final int FM_name_details = 5;
    private static final int FM_quota_info = 4;
    private static final int FM_referral_link = 3;
    private static final int FM_uid = 0;
    public static final JsonReader<DbxAccountInfo> Reader = new JsonReader<DbxAccountInfo>() { // from class: com.dropbox.core.v1.DbxAccountInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public final DbxAccountInfo read(f61 f61Var) {
            String str;
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            long j = -1;
            Boolean bool = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            Quota quota = null;
            String str5 = null;
            NameDetails nameDetails = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                try {
                    int i2 = DbxAccountInfo.FM.get(mo4081);
                    switch (i2) {
                        case -1:
                            JsonReader.skipValue(f61Var);
                            break;
                        case 0:
                            j = JsonReader.readUnsignedLongField(f61Var, mo4081, j);
                            break;
                        case 1:
                            str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                            break;
                        case 2:
                            str3 = JsonReader.StringReader.readField(f61Var, mo4081, str3);
                            break;
                        case 3:
                            str4 = JsonReader.StringReader.readField(f61Var, mo4081, str4);
                            break;
                        case 4:
                            quota = Quota.Reader.readField(f61Var, mo4081, quota);
                            break;
                        case 5:
                            nameDetails = NameDetails.Reader.readField(f61Var, mo4081, nameDetails);
                            break;
                        case 6:
                            str5 = JsonReader.StringReader.readField(f61Var, mo4081, str5);
                            break;
                        case 7:
                            bool = JsonReader.BooleanReader.readField(f61Var, mo4081, bool);
                            break;
                        default:
                            throw new AssertionError("bad index: " + i2 + ", field = \"" + mo4081 + "\"");
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (j < 0) {
                str = "missing field \"uid\"";
            } else if (str2 == null) {
                str = "missing field \"display_name\"";
            } else if (str3 == null) {
                str = "missing field \"country\"";
            } else if (str4 == null) {
                str = "missing field \"referral_link\"";
            } else if (quota == null) {
                str = "missing field \"quota_info\"";
            } else if (str5 == null) {
                str = "missing field \"email\"";
            } else if (nameDetails == null) {
                str = "missing field \"nameDetails\"";
            } else {
                if (bool != null) {
                    return new DbxAccountInfo(j, str2, str3, str4, quota, str5, nameDetails, bool.booleanValue());
                }
                str = "missing field \"emailVerified\"";
            }
            mw.m7329(str, expectObjectStart);
            return null;
        }
    };
    public final String country;
    public final String displayName;
    public final String email;
    public final boolean emailVerified;
    public final NameDetails nameDetails;
    public final Quota quota;
    public final String referralLink;
    public final long userId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class NameDetails extends Dumpable {
        private static final JsonReader.FieldMapping FM;
        private static final int FM_familiar_name = 0;
        private static final int FM_given_name = 1;
        private static final int FM_surname = 2;
        public static final JsonReader<NameDetails> Reader = new JsonReader<NameDetails>() { // from class: com.dropbox.core.v1.DbxAccountInfo.NameDetails.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.json.JsonReader
            public final NameDetails read(f61 f61Var) {
                String str;
                z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    int i2 = NameDetails.FM.get(mo4081);
                    if (i2 == -1) {
                        JsonReader.skipValue(f61Var);
                    } else if (i2 == 0) {
                        str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new AssertionError("bad index: " + i2 + ", field = \"" + mo4081 + "\"");
                            }
                            try {
                                str3 = JsonReader.StringReader.readField(f61Var, mo4081, str3);
                            } catch (JsonReadException e) {
                                throw e.addFieldContext(mo4081);
                            }
                            throw e.addFieldContext(mo4081);
                        }
                        str4 = JsonReader.StringReader.readField(f61Var, mo4081, str4);
                    }
                }
                JsonReader.expectObjectEnd(f61Var);
                if (str2 == null) {
                    str = "missing field \"familiarName\"";
                } else if (str3 == null) {
                    str = "missing field \"surname\"";
                } else {
                    if (str4 != null) {
                        return new NameDetails(str2, str4, str3);
                    }
                    str = "missing field \"givenName\"";
                }
                mw.m7329(str, expectObjectStart);
                return null;
            }
        };
        public final String familiarName;
        public final String givenName;
        public final String surname;

        static {
            JsonReader.FieldMapping.Builder builder = new JsonReader.FieldMapping.Builder();
            builder.add("familiar_name", 0);
            builder.add("given_name", 1);
            builder.add("surname", 2);
            FM = builder.build();
        }

        public NameDetails(String str, String str2, String str3) {
            this.familiarName = str;
            this.givenName = str2;
            this.surname = str3;
        }

        @Override // com.dropbox.core.util.Dumpable
        public void dumpFields(DumpWriter dumpWriter) {
            dumpWriter.f("familiarName").v(this.familiarName);
            dumpWriter.f("givenName").v(this.givenName);
            dumpWriter.f("surname").v(this.surname);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Quota extends Dumpable {
        private static final JsonReader.FieldMapping FM;
        private static final int FM_normal = 1;
        private static final int FM_quota = 0;
        private static final int FM_shared = 2;
        public static final JsonReader<Quota> Reader = new JsonReader<Quota>() { // from class: com.dropbox.core.v1.DbxAccountInfo.Quota.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.json.JsonReader
            public final Quota read(f61 f61Var) {
                String str;
                z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
                long j = -1;
                long j2 = -1;
                long j3 = -1;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    int i2 = Quota.FM.get(mo4081);
                    if (i2 == -1) {
                        JsonReader.skipValue(f61Var);
                    } else if (i2 == 0) {
                        j3 = JsonReader.readUnsignedLongField(f61Var, mo4081, j3);
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new AssertionError("bad index: " + i2 + ", field = \"" + mo4081 + "\"");
                            }
                            try {
                                j2 = JsonReader.readUnsignedLongField(f61Var, mo4081, j2);
                            } catch (JsonReadException e) {
                                throw e.addFieldContext(mo4081);
                            }
                            throw e.addFieldContext(mo4081);
                        }
                        j = JsonReader.readUnsignedLongField(f61Var, mo4081, j);
                    }
                }
                JsonReader.expectObjectEnd(f61Var);
                if (j3 < 0) {
                    str = "missing field \"quota\"";
                } else if (j < 0) {
                    str = "missing field \"normal\"";
                } else {
                    if (j2 >= 0) {
                        return new Quota(j3, j, j2);
                    }
                    str = "missing field \"shared\"";
                }
                mw.m7329(str, expectObjectStart);
                return null;
            }
        };
        public final long normal;
        public final long shared;
        public final long total;

        static {
            JsonReader.FieldMapping.Builder builder = new JsonReader.FieldMapping.Builder();
            builder.add("quota", 0);
            builder.add("normal", 1);
            builder.add("shared", 2);
            FM = builder.build();
        }

        public Quota(long j, long j2, long j3) {
            this.total = j;
            this.normal = j2;
            this.shared = j3;
        }

        @Override // com.dropbox.core.util.Dumpable
        public void dumpFields(DumpWriter dumpWriter) {
            dumpWriter.f("total").v(this.total);
            dumpWriter.f("normal").v(this.normal);
            dumpWriter.f("shared").v(this.shared);
        }
    }

    static {
        JsonReader.FieldMapping.Builder builder = new JsonReader.FieldMapping.Builder();
        builder.add("uid", 0);
        builder.add("display_name", 1);
        builder.add("country", 2);
        builder.add("referral_link", 3);
        builder.add("quota_info", 4);
        builder.add("name_details", 5);
        builder.add(Scopes.EMAIL, 6);
        builder.add("email_verified", 7);
        FM = builder.build();
    }

    public DbxAccountInfo(long j, String str, String str2, String str3, Quota quota, String str4, NameDetails nameDetails, boolean z) {
        this.userId = j;
        this.displayName = str;
        this.country = str2;
        this.referralLink = str3;
        this.quota = quota;
        this.email = str4;
        this.nameDetails = nameDetails;
        this.emailVerified = z;
    }

    @Override // com.dropbox.core.util.Dumpable
    public void dumpFields(DumpWriter dumpWriter) {
        dumpWriter.f("userId").v(this.userId);
        dumpWriter.f("displayName").v(this.displayName);
        dumpWriter.f("country").v(this.country);
        dumpWriter.f("referralLink").v(this.referralLink);
        dumpWriter.f("quota").v(this.quota);
        dumpWriter.f("nameDetails").v(this.nameDetails);
        dumpWriter.f(Scopes.EMAIL).v(this.email);
        dumpWriter.f("emailVerified").v(this.emailVerified);
    }
}
