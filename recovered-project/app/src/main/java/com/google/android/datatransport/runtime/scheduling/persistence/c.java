package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements SQLiteEventStore.Function {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ SQLiteEventStore f2064;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2065;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f2066;

    public /* synthetic */ c(SQLiteEventStore sQLiteEventStore, Object obj, int i2) {
        this.f2065 = i2;
        this.f2064 = sQLiteEventStore;
        this.f2066 = obj;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public final Object apply(Object obj) {
        Boolean lambda$hasPendingEventsFor$6;
        List lambda$loadBatch$8;
        Object lambda$recordFailure$4;
        int i2 = this.f2065;
        Object obj2 = this.f2066;
        SQLiteEventStore sQLiteEventStore = this.f2064;
        if (i2 == 0) {
            lambda$hasPendingEventsFor$6 = sQLiteEventStore.lambda$hasPendingEventsFor$6((TransportContext) obj2, (SQLiteDatabase) obj);
            return lambda$hasPendingEventsFor$6;
        }
        if (i2 != 1) {
            lambda$recordFailure$4 = sQLiteEventStore.lambda$recordFailure$4((String) obj2, "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", (SQLiteDatabase) obj);
            return lambda$recordFailure$4;
        }
        lambda$loadBatch$8 = sQLiteEventStore.lambda$loadBatch$8((TransportContext) obj2, (SQLiteDatabase) obj);
        return lambda$loadBatch$8;
    }
}
