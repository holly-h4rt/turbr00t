package com.dropbox.core.v2.team;

import com.dropbox.core.v2.fileproperties.PropertyFieldTemplate;
import com.dropbox.core.v2.fileproperties.UpdateTemplateArg;
import com.dropbox.core.v2.fileproperties.UpdateTemplateResult;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertiesTemplateUpdateBuilder {
    private final UpdateTemplateArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public PropertiesTemplateUpdateBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, UpdateTemplateArg.Builder builder) {
        if (dbxTeamTeamRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxTeamTeamRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public UpdateTemplateResult start() {
        return this._client.propertiesTemplateUpdate(this._builder.build());
    }

    public PropertiesTemplateUpdateBuilder withAddFields(List<PropertyFieldTemplate> list) {
        this._builder.withAddFields(list);
        return this;
    }

    public PropertiesTemplateUpdateBuilder withDescription(String str) {
        this._builder.withDescription(str);
        return this;
    }

    public PropertiesTemplateUpdateBuilder withName(String str) {
        this._builder.withName(str);
        return this;
    }
}
