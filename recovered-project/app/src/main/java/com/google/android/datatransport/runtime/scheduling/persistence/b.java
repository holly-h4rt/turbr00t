package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements SQLiteEventStore.Function {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2063;

    public /* synthetic */ b(int i2) {
        this.f2063 = i2;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public final Object apply(Object obj) {
        switch (this.f2063) {
            case 0:
                return SQLiteEventStore.m2815((Cursor) obj);
            case 1:
                return SQLiteEventStore.m2812((Cursor) obj);
            case 2:
                return SQLiteEventStore.m2792((Cursor) obj);
            case 3:
                return SQLiteEventStore.m2801((Cursor) obj);
            case 4:
                return SQLiteEventStore.m2800((SQLiteDatabase) obj);
            case 5:
                return SQLiteEventStore.m2803((Cursor) obj);
            case 6:
                return SQLiteEventStore.m2805((Throwable) obj);
            case 7:
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            case 8:
                return SQLiteEventStore.m2813((SQLiteDatabase) obj);
            default:
                return SQLiteEventStore.m2791((Throwable) obj);
        }
    }
}
