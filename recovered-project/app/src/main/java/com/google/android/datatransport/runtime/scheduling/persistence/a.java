package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements SQLiteEventStore.Function {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f2059;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ SQLiteEventStore f2060;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2061;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f2062;

    public /* synthetic */ a(SQLiteEventStore sQLiteEventStore, Object obj, Object obj2, int i2) {
        this.f2061 = i2;
        this.f2060 = sQLiteEventStore;
        this.f2062 = obj;
        this.f2059 = obj2;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public final Object apply(Object obj) {
        ClientMetrics lambda$loadClientMetrics$20;
        Object lambda$loadEvents$14;
        Long lambda$persist$1;
        ClientMetrics lambda$loadClientMetrics$19;
        int i2 = this.f2061;
        Object obj2 = this.f2059;
        Object obj3 = this.f2062;
        SQLiteEventStore sQLiteEventStore = this.f2060;
        if (i2 == 0) {
            lambda$loadClientMetrics$20 = sQLiteEventStore.lambda$loadClientMetrics$20("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", (HashMap) obj3, (ClientMetrics.Builder) obj2, (SQLiteDatabase) obj);
            return lambda$loadClientMetrics$20;
        }
        if (i2 == 1) {
            lambda$loadEvents$14 = sQLiteEventStore.lambda$loadEvents$14((ArrayList) obj3, (TransportContext) obj2, (Cursor) obj);
            return lambda$loadEvents$14;
        }
        if (i2 != 2) {
            lambda$loadClientMetrics$19 = sQLiteEventStore.lambda$loadClientMetrics$19((Map) obj3, (ClientMetrics.Builder) obj2, (Cursor) obj);
            return lambda$loadClientMetrics$19;
        }
        lambda$persist$1 = sQLiteEventStore.lambda$persist$1((EventInternal) obj3, (TransportContext) obj2, (SQLiteDatabase) obj);
        return lambda$persist$1;
    }
}
