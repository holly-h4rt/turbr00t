package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.TimeWindow;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements SQLiteEventStore.Function {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ long f2077;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2078;

    public /* synthetic */ h(long j, int i2) {
        this.f2078 = i2;
        this.f2077 = j;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public final Object apply(Object obj) {
        TimeWindow lambda$getTimeWindow$22;
        TimeWindow lambda$getTimeWindow$21;
        int i2 = this.f2078;
        long j = this.f2077;
        if (i2 != 0) {
            lambda$getTimeWindow$21 = SQLiteEventStore.lambda$getTimeWindow$21(j, (Cursor) obj);
            return lambda$getTimeWindow$21;
        }
        lambda$getTimeWindow$22 = SQLiteEventStore.lambda$getTimeWindow$22(j, (SQLiteDatabase) obj);
        return lambda$getTimeWindow$22;
    }
}
