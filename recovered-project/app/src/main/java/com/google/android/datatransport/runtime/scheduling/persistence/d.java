package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements SQLiteEventStore.Function {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ long f2067;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2068 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f2069;

    public /* synthetic */ d(TransportContext transportContext, long j) {
        this.f2067 = j;
        this.f2069 = transportContext;
    }

    public /* synthetic */ d(SQLiteEventStore sQLiteEventStore, long j) {
        this.f2069 = sQLiteEventStore;
        this.f2067 = j;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public final Object apply(Object obj) {
        Object lambda$recordNextCallTime$7;
        Integer lambda$cleanUp$12;
        int i2 = this.f2068;
        long j = this.f2067;
        Object obj2 = this.f2069;
        if (i2 != 0) {
            lambda$cleanUp$12 = ((SQLiteEventStore) obj2).lambda$cleanUp$12(j, (SQLiteDatabase) obj);
            return lambda$cleanUp$12;
        }
        lambda$recordNextCallTime$7 = SQLiteEventStore.lambda$recordNextCallTime$7(j, (TransportContext) obj2, (SQLiteDatabase) obj);
        return lambda$recordNextCallTime$7;
    }
}
