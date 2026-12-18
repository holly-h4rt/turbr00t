package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.v2.fileproperties.UpdateTemplateArg;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TemplatesUpdateForUserBuilder {
    private final UpdateTemplateArg.Builder _builder;
    private final DbxUserFilePropertiesRequests _client;

    public TemplatesUpdateForUserBuilder(DbxUserFilePropertiesRequests dbxUserFilePropertiesRequests, UpdateTemplateArg.Builder builder) {
        if (dbxUserFilePropertiesRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserFilePropertiesRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public UpdateTemplateResult start() {
        return this._client.templatesUpdateForUser(this._builder.build());
    }

    public TemplatesUpdateForUserBuilder withAddFields(List<PropertyFieldTemplate> list) {
        this._builder.withAddFields(list);
        return this;
    }

    public TemplatesUpdateForUserBuilder withDescription(String str) {
        this._builder.withDescription(str);
        return this;
    }

    public TemplatesUpdateForUserBuilder withName(String str) {
        this._builder.withName(str);
        return this;
    }
}
