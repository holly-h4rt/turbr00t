package com.dropbox.core.v2.teamlog;

import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.v2.DbxRawClientV2;
import com.dropbox.core.v2.teamlog.GetTeamEventsArg;
import com.dropbox.core.v2.teamlog.GetTeamEventsContinueArg;
import com.dropbox.core.v2.teamlog.GetTeamEventsContinueError;
import com.dropbox.core.v2.teamlog.GetTeamEventsError;
import com.dropbox.core.v2.teamlog.GetTeamEventsResult;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DbxTeamTeamLogRequests {
    private final DbxRawClientV2 client;

    public DbxTeamTeamLogRequests(DbxRawClientV2 dbxRawClientV2) {
        this.client = dbxRawClientV2;
    }

    public GetTeamEventsResult getEvents() {
        return getEvents(new GetTeamEventsArg());
    }

    public GetTeamEventsResult getEvents(GetTeamEventsArg getTeamEventsArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (GetTeamEventsResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/team_log/get_events", getTeamEventsArg, false, GetTeamEventsArg.Serializer.INSTANCE, GetTeamEventsResult.Serializer.INSTANCE, GetTeamEventsError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new GetTeamEventsErrorException("2/team_log/get_events", e.getRequestId(), e.getUserMessage(), (GetTeamEventsError) e.getErrorValue());
        }
    }

    public GetEventsBuilder getEventsBuilder() {
        return new GetEventsBuilder(this, GetTeamEventsArg.newBuilder());
    }

    public GetTeamEventsResult getEventsContinue(GetTeamEventsContinueArg getTeamEventsContinueArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (GetTeamEventsResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/team_log/get_events/continue", getTeamEventsContinueArg, false, GetTeamEventsContinueArg.Serializer.INSTANCE, GetTeamEventsResult.Serializer.INSTANCE, GetTeamEventsContinueError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new GetTeamEventsContinueErrorException("2/team_log/get_events/continue", e.getRequestId(), e.getUserMessage(), (GetTeamEventsContinueError) e.getErrorValue());
        }
    }

    public GetTeamEventsResult getEventsContinue(String str) {
        return getEventsContinue(new GetTeamEventsContinueArg(str));
    }
}
