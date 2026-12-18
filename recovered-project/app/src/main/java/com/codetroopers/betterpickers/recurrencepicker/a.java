package com.codetroopers.betterpickers.recurrencepicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.Time;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r3v1, types: [com.codetroopers.betterpickers.recurrencepicker.RecurrencePickerDialogFragment$RecurrenceModel, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? obj = new Object();
        obj.f2003 = 2;
        obj.f2005 = 1;
        obj.f2000 = 5;
        obj.f2001 = new boolean[7];
        obj.f2002 = parcel.readInt();
        obj.f2003 = parcel.readInt();
        obj.f2005 = parcel.readInt();
        obj.f2004 = parcel.readInt();
        Time time = new Time();
        obj.f1999 = time;
        time.year = parcel.readInt();
        time.month = parcel.readInt();
        time.monthDay = parcel.readInt();
        obj.f2000 = parcel.readInt();
        obj.f2001 = parcel.createBooleanArray();
        obj.f2009 = parcel.readInt();
        obj.f2010 = parcel.readInt();
        obj.f2008 = parcel.readInt();
        obj.f2006 = parcel.readInt();
        obj.f2007 = parcel.readByte() != 0;
        return obj;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new RecurrencePickerDialogFragment$RecurrenceModel[i2];
    }
}
