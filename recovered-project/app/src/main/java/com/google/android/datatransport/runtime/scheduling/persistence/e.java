package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements SQLiteEventStore.Function {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ SQLiteEventStore f2070;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2071;

    public /* synthetic */ e(SQLiteEventStore sQLiteEventStore, int i2) {
        this.f2071 = i2;
        this.f2070 = sQLiteEventStore;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public final Object apply(Object obj) {
        int i2 = this.f2071;
        SQLiteEventStore sQLiteEventStore = this.f2070;
        if (i2 == 0) {
            return SQLiteEventStore.m2808(sQLiteEventStore, (SQLiteDatabase) obj);
        }
        Cursor cursor = (Cursor) obj;
        return i2 != 1 ? SQLiteEventStore.m2793(sQLiteEventStore, cursor) : SQLiteEventStore.m2797(sQLiteEventStore, cursor);
    }
}
