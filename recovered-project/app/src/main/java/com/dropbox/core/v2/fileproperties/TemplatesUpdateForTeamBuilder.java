package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.v2.fileproperties.UpdateTemplateArg;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TemplatesUpdateForTeamBuilder {
    private final UpdateTemplateArg.Builder _builder;
    private final DbxTeamFilePropertiesRequests _client;

    public TemplatesUpdateForTeamBuilder(DbxTeamFilePropertiesRequests dbxTeamFilePropertiesRequests, UpdateTemplateArg.Builder builder) {
        if (dbxTeamFilePropertiesRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxTeamFilePropertiesRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public UpdateTemplateResult start() {
        return this._client.templatesUpdateForTeam(this._builder.build());
    }

    public TemplatesUpdateForTeamBuilder withAddFields(List<PropertyFieldTemplate> list) {
        this._builder.withAddFields(list);
        return this;
    }

    public TemplatesUpdateForTeamBuilder withDescription(String str) {
        this._builder.withDescription(str);
        return this;
    }

    public TemplatesUpdateForTeamBuilder withName(String str) {
        this._builder.withName(str);
        return this;
    }
}
