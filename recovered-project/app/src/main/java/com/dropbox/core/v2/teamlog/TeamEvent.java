package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.teamlog.ActorLogInfo;
import com.dropbox.core.v2.teamlog.AssetLogInfo;
import com.dropbox.core.v2.teamlog.ContextLogInfo;
import com.dropbox.core.v2.teamlog.EventCategory;
import com.dropbox.core.v2.teamlog.EventDetails;
import com.dropbox.core.v2.teamlog.EventType;
import com.dropbox.core.v2.teamlog.OriginLogInfo;
import com.dropbox.core.v2.teamlog.ParticipantLogInfo;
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
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TeamEvent {
    protected final ActorLogInfo actor;
    protected final List<AssetLogInfo> assets;
    protected final ContextLogInfo context;
    protected final EventDetails details;
    protected final EventCategory eventCategory;
    protected final EventType eventType;
    protected final Boolean involveNonTeamMember;
    protected final OriginLogInfo origin;
    protected final List<ParticipantLogInfo> participants;
    protected final Date timestamp;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected ActorLogInfo actor;
        protected List<AssetLogInfo> assets;
        protected ContextLogInfo context;
        protected final EventDetails details;
        protected final EventCategory eventCategory;
        protected final EventType eventType;
        protected Boolean involveNonTeamMember;
        protected OriginLogInfo origin;
        protected List<ParticipantLogInfo> participants;
        protected final Date timestamp;

        public Builder(Date date, EventCategory eventCategory, EventType eventType, EventDetails eventDetails) {
            if (date == null) {
                jk.m6316("Required value for 'timestamp' is null");
                throw null;
            }
            this.timestamp = LangUtil.truncateMillis(date);
            if (eventCategory == null) {
                jk.m6316("Required value for 'eventCategory' is null");
                throw null;
            }
            this.eventCategory = eventCategory;
            if (eventType == null) {
                jk.m6316("Required value for 'eventType' is null");
                throw null;
            }
            this.eventType = eventType;
            if (eventDetails == null) {
                jk.m6316("Required value for 'details' is null");
                throw null;
            }
            this.details = eventDetails;
            this.actor = null;
            this.origin = null;
            this.involveNonTeamMember = null;
            this.context = null;
            this.participants = null;
            this.assets = null;
        }

        public TeamEvent build() {
            return new TeamEvent(this.timestamp, this.eventCategory, this.eventType, this.details, this.actor, this.origin, this.involveNonTeamMember, this.context, this.participants, this.assets);
        }

        public Builder withActor(ActorLogInfo actorLogInfo) {
            this.actor = actorLogInfo;
            return this;
        }

        public Builder withAssets(List<AssetLogInfo> list) {
            if (list != null) {
                Iterator<AssetLogInfo> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'assets' is null");
                        return null;
                    }
                }
            }
            this.assets = list;
            return this;
        }

        public Builder withContext(ContextLogInfo contextLogInfo) {
            this.context = contextLogInfo;
            return this;
        }

        public Builder withInvolveNonTeamMember(Boolean bool) {
            this.involveNonTeamMember = bool;
            return this;
        }

        public Builder withOrigin(OriginLogInfo originLogInfo) {
            this.origin = originLogInfo;
            return this;
        }

        public Builder withParticipants(List<ParticipantLogInfo> list) {
            if (list != null) {
                Iterator<ParticipantLogInfo> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'participants' is null");
                        return null;
                    }
                }
            }
            this.participants = list;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamEvent> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamEvent deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Date date = null;
                EventCategory eventCategory = null;
                EventType eventType = null;
                EventDetails eventDetails = null;
                ActorLogInfo actorLogInfo = null;
                OriginLogInfo originLogInfo = null;
                Boolean bool = null;
                ContextLogInfo contextLogInfo = null;
                List list = null;
                List list2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("timestamp".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("event_category".equals(mo4081)) {
                        eventCategory = EventCategory.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("event_type".equals(mo4081)) {
                        eventType = EventType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("details".equals(mo4081)) {
                        eventDetails = EventDetails.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("actor".equals(mo4081)) {
                        actorLogInfo = (ActorLogInfo) StoneSerializers.nullable(ActorLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("origin".equals(mo4081)) {
                        originLogInfo = (OriginLogInfo) StoneSerializers.nullableStruct(OriginLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("involve_non_team_member".equals(mo4081)) {
                        bool = (Boolean) zw1.m10456(f61Var);
                    } else if ("context".equals(mo4081)) {
                        contextLogInfo = (ContextLogInfo) StoneSerializers.nullable(ContextLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("participants".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(ParticipantLogInfo.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("assets".equals(mo4081)) {
                        list2 = (List) StoneSerializers.nullable(StoneSerializers.list(AssetLogInfo.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (date == null) {
                    m5288 = "Required field \"timestamp\" missing.";
                } else if (eventCategory == null) {
                    m5288 = "Required field \"event_category\" missing.";
                } else if (eventType == null) {
                    m5288 = "Required field \"event_type\" missing.";
                } else {
                    if (eventDetails != null) {
                        TeamEvent teamEvent = new TeamEvent(date, eventCategory, eventType, eventDetails, actorLogInfo, originLogInfo, bool, contextLogInfo, list, list2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamEvent, teamEvent.toStringMultiline());
                        return teamEvent;
                    }
                    m5288 = "Required field \"details\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamEvent teamEvent, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("timestamp");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) teamEvent.timestamp, w51Var);
            w51Var.mo5803("event_category");
            EventCategory.Serializer.INSTANCE.serialize(teamEvent.eventCategory, w51Var);
            w51Var.mo5803("event_type");
            EventType.Serializer.INSTANCE.serialize(teamEvent.eventType, w51Var);
            w51Var.mo5803("details");
            EventDetails.Serializer.INSTANCE.serialize(teamEvent.details, w51Var);
            if (teamEvent.actor != null) {
                w51Var.mo5803("actor");
                StoneSerializers.nullable(ActorLogInfo.Serializer.INSTANCE).serialize((StoneSerializer) teamEvent.actor, w51Var);
            }
            if (teamEvent.origin != null) {
                w51Var.mo5803("origin");
                StoneSerializers.nullableStruct(OriginLogInfo.Serializer.INSTANCE).serialize((StructSerializer) teamEvent.origin, w51Var);
            }
            if (teamEvent.involveNonTeamMember != null) {
                zw1.m10453("involve_non_team_member", w51Var).serialize((StoneSerializer) teamEvent.involveNonTeamMember, w51Var);
            }
            if (teamEvent.context != null) {
                w51Var.mo5803("context");
                StoneSerializers.nullable(ContextLogInfo.Serializer.INSTANCE).serialize((StoneSerializer) teamEvent.context, w51Var);
            }
            if (teamEvent.participants != null) {
                w51Var.mo5803("participants");
                StoneSerializers.nullable(StoneSerializers.list(ParticipantLogInfo.Serializer.INSTANCE)).serialize((StoneSerializer) teamEvent.participants, w51Var);
            }
            if (teamEvent.assets != null) {
                w51Var.mo5803("assets");
                StoneSerializers.nullable(StoneSerializers.list(AssetLogInfo.Serializer.INSTANCE)).serialize((StoneSerializer) teamEvent.assets, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamEvent(Date date, EventCategory eventCategory, EventType eventType, EventDetails eventDetails) {
        this(date, eventCategory, eventType, eventDetails, null, null, null, null, null, null);
    }

    public TeamEvent(Date date, EventCategory eventCategory, EventType eventType, EventDetails eventDetails, ActorLogInfo actorLogInfo, OriginLogInfo originLogInfo, Boolean bool, ContextLogInfo contextLogInfo, List<ParticipantLogInfo> list, List<AssetLogInfo> list2) {
        if (date == null) {
            jk.m6316("Required value for 'timestamp' is null");
            throw null;
        }
        this.timestamp = LangUtil.truncateMillis(date);
        if (eventCategory == null) {
            jk.m6316("Required value for 'eventCategory' is null");
            throw null;
        }
        this.eventCategory = eventCategory;
        this.actor = actorLogInfo;
        this.origin = originLogInfo;
        this.involveNonTeamMember = bool;
        this.context = contextLogInfo;
        if (list != null) {
            Iterator<ParticipantLogInfo> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'participants' is null");
                    throw null;
                }
            }
        }
        this.participants = list;
        if (list2 != null) {
            Iterator<AssetLogInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'assets' is null");
                    throw null;
                }
            }
        }
        this.assets = list2;
        if (eventType == null) {
            jk.m6316("Required value for 'eventType' is null");
            throw null;
        }
        this.eventType = eventType;
        if (eventDetails != null) {
            this.details = eventDetails;
        } else {
            jk.m6316("Required value for 'details' is null");
            throw null;
        }
    }

    public static Builder newBuilder(Date date, EventCategory eventCategory, EventType eventType, EventDetails eventDetails) {
        return new Builder(date, eventCategory, eventType, eventDetails);
    }

    public boolean equals(Object obj) {
        TeamEvent teamEvent;
        Date date;
        Date date2;
        EventCategory eventCategory;
        EventCategory eventCategory2;
        EventType eventType;
        EventType eventType2;
        EventDetails eventDetails;
        EventDetails eventDetails2;
        ActorLogInfo actorLogInfo;
        ActorLogInfo actorLogInfo2;
        OriginLogInfo originLogInfo;
        OriginLogInfo originLogInfo2;
        Boolean bool;
        Boolean bool2;
        ContextLogInfo contextLogInfo;
        ContextLogInfo contextLogInfo2;
        List<ParticipantLogInfo> list;
        List<ParticipantLogInfo> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((date = this.timestamp) == (date2 = (teamEvent = (TeamEvent) obj).timestamp) || date.equals(date2)) && (((eventCategory = this.eventCategory) == (eventCategory2 = teamEvent.eventCategory) || eventCategory.equals(eventCategory2)) && (((eventType = this.eventType) == (eventType2 = teamEvent.eventType) || eventType.equals(eventType2)) && (((eventDetails = this.details) == (eventDetails2 = teamEvent.details) || eventDetails.equals(eventDetails2)) && (((actorLogInfo = this.actor) == (actorLogInfo2 = teamEvent.actor) || (actorLogInfo != null && actorLogInfo.equals(actorLogInfo2))) && (((originLogInfo = this.origin) == (originLogInfo2 = teamEvent.origin) || (originLogInfo != null && originLogInfo.equals(originLogInfo2))) && (((bool = this.involveNonTeamMember) == (bool2 = teamEvent.involveNonTeamMember) || (bool != null && bool.equals(bool2))) && (((contextLogInfo = this.context) == (contextLogInfo2 = teamEvent.context) || (contextLogInfo != null && contextLogInfo.equals(contextLogInfo2))) && ((list = this.participants) == (list2 = teamEvent.participants) || (list != null && list.equals(list2)))))))))))) {
            List<AssetLogInfo> list3 = this.assets;
            List<AssetLogInfo> list4 = teamEvent.assets;
            if (list3 == list4) {
                return true;
            }
            if (list3 != null && list3.equals(list4)) {
                return true;
            }
        }
        return false;
    }

    public ActorLogInfo getActor() {
        return this.actor;
    }

    public List<AssetLogInfo> getAssets() {
        return this.assets;
    }

    public ContextLogInfo getContext() {
        return this.context;
    }

    public EventDetails getDetails() {
        return this.details;
    }

    public EventCategory getEventCategory() {
        return this.eventCategory;
    }

    public EventType getEventType() {
        return this.eventType;
    }

    public Boolean getInvolveNonTeamMember() {
        return this.involveNonTeamMember;
    }

    public OriginLogInfo getOrigin() {
        return this.origin;
    }

    public List<ParticipantLogInfo> getParticipants() {
        return this.participants;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.timestamp, this.eventCategory, this.actor, this.origin, this.involveNonTeamMember, this.context, this.participants, this.assets, this.eventType, this.details});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
