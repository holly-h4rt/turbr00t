package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.LogicalOperator;
import com.dropbox.core.v2.fileproperties.PropertiesSearchMode;
import com.google.android.gms.actions.SearchIntents;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertiesSearchQuery {
    protected final LogicalOperator logicalOperator;
    protected final PropertiesSearchMode mode;
    protected final String query;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PropertiesSearchQuery> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PropertiesSearchQuery deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PropertiesSearchQuery propertiesSearchQuery = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                LogicalOperator logicalOperator = LogicalOperator.OR_OPERATOR;
                String str2 = null;
                PropertiesSearchMode propertiesSearchMode = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if (SearchIntents.EXTRA_QUERY.equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("mode".equals(mo4081)) {
                        propertiesSearchMode = PropertiesSearchMode.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("logical_operator".equals(mo4081)) {
                        logicalOperator = LogicalOperator.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"query\" missing.";
                } else {
                    if (propertiesSearchMode != null) {
                        propertiesSearchQuery = new PropertiesSearchQuery(str2, propertiesSearchMode, logicalOperator);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(propertiesSearchQuery, propertiesSearchQuery.toStringMultiline());
                        return propertiesSearchQuery;
                    }
                    m5288 = "Required field \"mode\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return propertiesSearchQuery;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PropertiesSearchQuery propertiesSearchQuery, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803(SearchIntents.EXTRA_QUERY);
            StoneSerializers.string().serialize((StoneSerializer<String>) propertiesSearchQuery.query, w51Var);
            w51Var.mo5803("mode");
            PropertiesSearchMode.Serializer.INSTANCE.serialize(propertiesSearchQuery.mode, w51Var);
            w51Var.mo5803("logical_operator");
            LogicalOperator.Serializer.INSTANCE.serialize(propertiesSearchQuery.logicalOperator, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PropertiesSearchQuery(String str, PropertiesSearchMode propertiesSearchMode) {
        this(str, propertiesSearchMode, LogicalOperator.OR_OPERATOR);
    }

    public PropertiesSearchQuery(String str, PropertiesSearchMode propertiesSearchMode, LogicalOperator logicalOperator) {
        if (str == null) {
            jk.m6316("Required value for 'query' is null");
            throw null;
        }
        this.query = str;
        if (propertiesSearchMode == null) {
            jk.m6316("Required value for 'mode' is null");
            throw null;
        }
        this.mode = propertiesSearchMode;
        if (logicalOperator != null) {
            this.logicalOperator = logicalOperator;
        } else {
            jk.m6316("Required value for 'logicalOperator' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PropertiesSearchQuery propertiesSearchQuery;
        String str;
        String str2;
        PropertiesSearchMode propertiesSearchMode;
        PropertiesSearchMode propertiesSearchMode2;
        LogicalOperator logicalOperator;
        LogicalOperator logicalOperator2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.query) == (str2 = (propertiesSearchQuery = (PropertiesSearchQuery) obj).query) || str.equals(str2)) && (((propertiesSearchMode = this.mode) == (propertiesSearchMode2 = propertiesSearchQuery.mode) || propertiesSearchMode.equals(propertiesSearchMode2)) && ((logicalOperator = this.logicalOperator) == (logicalOperator2 = propertiesSearchQuery.logicalOperator) || logicalOperator.equals(logicalOperator2)));
        }
        return true;
    }

    public LogicalOperator getLogicalOperator() {
        return this.logicalOperator;
    }

    public PropertiesSearchMode getMode() {
        return this.mode;
    }

    public String getQuery() {
        return this.query;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.query, this.mode, this.logicalOperator});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
