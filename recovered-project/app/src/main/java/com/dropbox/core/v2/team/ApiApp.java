package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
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
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ApiApp {
    protected final String appId;
    protected final String appName;
    protected final boolean isAppFolder;
    protected final Date linked;
    protected final String publisher;
    protected final String publisherUrl;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected final String appId;
        protected final String appName;
        protected final boolean isAppFolder;
        protected Date linked;
        protected String publisher;
        protected String publisherUrl;

        public Builder(String str, String str2, boolean z) {
            if (str == null) {
                jk.m6316("Required value for 'appId' is null");
                throw null;
            }
            this.appId = str;
            if (str2 == null) {
                jk.m6316("Required value for 'appName' is null");
                throw null;
            }
            this.appName = str2;
            this.isAppFolder = z;
            this.publisher = null;
            this.publisherUrl = null;
            this.linked = null;
        }

        public ApiApp build() {
            return new ApiApp(this.appId, this.appName, this.isAppFolder, this.publisher, this.publisherUrl, this.linked);
        }

        public Builder withLinked(Date date) {
            this.linked = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withPublisher(String str) {
            this.publisher = str;
            return this;
        }

        public Builder withPublisherUrl(String str) {
            this.publisherUrl = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ApiApp> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ApiApp deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("app_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("app_name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("is_app_folder".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("publisher".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("publisher_url".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("linked".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"app_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"app_name\" missing.";
                } else {
                    if (bool != null) {
                        ApiApp apiApp = new ApiApp(str2, str3, bool.booleanValue(), str4, str5, date);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(apiApp, apiApp.toStringMultiline());
                        return apiApp;
                    }
                    m5288 = "Required field \"is_app_folder\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ApiApp apiApp, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("app_id");
            zw1.m10443(zw1.m10459(StoneSerializers.string(), apiApp.appId, w51Var, "app_name"), apiApp.appName, w51Var, "is_app_folder").serialize((StoneSerializer) Boolean.valueOf(apiApp.isAppFolder), w51Var);
            if (apiApp.publisher != null) {
                zw1.m10447("publisher", w51Var).serialize((StoneSerializer) apiApp.publisher, w51Var);
            }
            if (apiApp.publisherUrl != null) {
                zw1.m10447("publisher_url", w51Var).serialize((StoneSerializer) apiApp.publisherUrl, w51Var);
            }
            if (apiApp.linked != null) {
                vs1.m9740("linked", w51Var).serialize((StoneSerializer) apiApp.linked, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ApiApp(String str, String str2, boolean z) {
        this(str, str2, z, null, null, null);
    }

    public ApiApp(String str, String str2, boolean z, String str3, String str4, Date date) {
        if (str == null) {
            jk.m6316("Required value for 'appId' is null");
            throw null;
        }
        this.appId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'appName' is null");
            throw null;
        }
        this.appName = str2;
        this.publisher = str3;
        this.publisherUrl = str4;
        this.linked = LangUtil.truncateMillis(date);
        this.isAppFolder = z;
    }

    public static Builder newBuilder(String str, String str2, boolean z) {
        return new Builder(str, str2, z);
    }

    public boolean equals(Object obj) {
        ApiApp apiApp;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.appId) == (str2 = (apiApp = (ApiApp) obj).appId) || str.equals(str2)) && (((str3 = this.appName) == (str4 = apiApp.appName) || str3.equals(str4)) && this.isAppFolder == apiApp.isAppFolder && (((str5 = this.publisher) == (str6 = apiApp.publisher) || (str5 != null && str5.equals(str6))) && ((str7 = this.publisherUrl) == (str8 = apiApp.publisherUrl) || (str7 != null && str7.equals(str8))))))) {
            Date date = this.linked;
            Date date2 = apiApp.linked;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public boolean getIsAppFolder() {
        return this.isAppFolder;
    }

    public Date getLinked() {
        return this.linked;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public String getPublisherUrl() {
        return this.publisherUrl;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.appId, this.appName, this.publisher, this.publisherUrl, this.linked, Boolean.valueOf(this.isAppFolder)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
