package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements SQLiteEventStore.Function, SQLiteEventStore.Producer {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f2072;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2073;

    public /* synthetic */ f(Object obj, int i2) {
        this.f2073 = i2;
        this.f2072 = obj;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        Object lambda$loadMetadata$16;
        lambda$loadMetadata$16 = SQLiteEventStore.lambda$loadMetadata$16((HashMap) this.f2072, (Cursor) obj);
        return lambda$loadMetadata$16;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Producer
    public Object produce() {
        Object lambda$ensureBeginTransaction$24;
        int i2 = this.f2073;
        Object obj = this.f2072;
        if (i2 != 1) {
            return ((SchemaManager) obj).getWritableDatabase();
        }
        lambda$ensureBeginTransaction$24 = SQLiteEventStore.lambda$ensureBeginTransaction$24((SQLiteDatabase) obj);
        return lambda$ensureBeginTransaction$24;
    }
}
