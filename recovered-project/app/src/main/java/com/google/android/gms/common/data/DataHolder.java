package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.sqlite.CursorWrapper;
import i.jk;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new zad();
    private static final Builder zak = new zab(new String[0], null);
    final int zaa;
    Bundle zab;
    int[] zac;
    int zad;
    boolean zae;
    private final String[] zaf;
    private final CursorWindow[] zag;
    private final int zah;
    private final Bundle zai;
    private boolean zaj;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        private final String[] zaa;
        private final ArrayList zab = new ArrayList();
        private final HashMap zac = new HashMap();

        public /* synthetic */ Builder(String[] strArr, String str, byte[] bArr) {
            this.zaa = (String[]) Preconditions.checkNotNull(strArr);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DataHolder build(int i2) {
            return new DataHolder(this, i2, (Bundle) null, (byte[]) (0 == true ? 1 : 0));
        }

        public DataHolder build(int i2, Bundle bundle) {
            return new DataHolder(this, i2, bundle, -1, (byte[]) null);
        }

        public Builder withRow(ContentValues contentValues) {
            Asserts.checkNotNull(contentValues);
            HashMap hashMap = new HashMap(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            return zaa(hashMap);
        }

        public Builder zaa(HashMap hashMap) {
            Asserts.checkNotNull(hashMap);
            this.zab.add(hashMap);
            return this;
        }

        public final /* synthetic */ String[] zab() {
            return this.zaa;
        }

        public final /* synthetic */ ArrayList zac() {
            return this.zab;
        }
    }

    public DataHolder(int i2, String[] strArr, CursorWindow[] cursorWindowArr, int i3, Bundle bundle) {
        this.zae = false;
        this.zaj = true;
        this.zaa = i2;
        this.zaf = strArr;
        this.zag = cursorWindowArr;
        this.zah = i3;
        this.zai = bundle;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DataHolder(Cursor cursor, int i2, Bundle bundle) {
        this(r8, (CursorWindow[]) r1.toArray(new CursorWindow[r1.size()]), i2, bundle);
        int i3;
        CursorWrapper cursorWrapper = new CursorWrapper(cursor);
        String[] columnNames = cursorWrapper.getColumnNames();
        ArrayList arrayList = new ArrayList();
        try {
            int count = cursorWrapper.getCount();
            CursorWindow window = cursorWrapper.getWindow();
            if (window == null || window.getStartPosition() != 0) {
                i3 = 0;
            } else {
                window.acquireReference();
                cursorWrapper.setWindow(null);
                arrayList.add(window);
                i3 = window.getNumRows();
            }
            while (i3 < count) {
                if (!cursorWrapper.moveToPosition(i3)) {
                    break;
                }
                CursorWindow window2 = cursorWrapper.getWindow();
                if (window2 != null) {
                    window2.acquireReference();
                    cursorWrapper.setWindow(null);
                } else {
                    window2 = new CursorWindow(false);
                    window2.setStartPosition(i3);
                    cursorWrapper.fillWindow(i3, window2);
                }
                if (window2.getNumRows() == 0) {
                    break;
                }
                arrayList.add(window2);
                i3 = window2.getStartPosition() + window2.getNumRows();
            }
            cursorWrapper.close();
        } catch (Throwable th) {
            cursorWrapper.close();
            throw th;
        }
    }

    private DataHolder(Builder builder, int i2, Bundle bundle) {
        this(builder.zab(), zae(builder, -1), i2, (Bundle) null);
    }

    public /* synthetic */ DataHolder(Builder builder, int i2, Bundle bundle, int i3, byte[] bArr) {
        this(builder.zab(), zae(builder, -1), i2, bundle);
    }

    public /* synthetic */ DataHolder(Builder builder, int i2, Bundle bundle, byte[] bArr) {
        this(builder, i2, (Bundle) null);
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.zae = false;
        this.zaj = true;
        this.zaa = 1;
        this.zaf = (String[]) Preconditions.checkNotNull(strArr);
        this.zag = (CursorWindow[]) Preconditions.checkNotNull(cursorWindowArr);
        this.zah = i2;
        this.zai = bundle;
        zaa();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Builder builder(String[] strArr) {
        return new Builder(strArr, null, 0 == true ? 1 : 0);
    }

    public static DataHolder empty(int i2) {
        return new DataHolder(zak, i2, (Bundle) null);
    }

    private static CursorWindow[] zae(Builder builder, int i2) {
        long j;
        if (builder.zab().length == 0) {
            return new CursorWindow[0];
        }
        ArrayList zac = builder.zac();
        int size = zac.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow);
        cursorWindow.setNumColumns(builder.zab().length);
        int i3 = 0;
        boolean z = false;
        while (i3 < size) {
            try {
                if (!cursorWindow.allocRow()) {
                    new StringBuilder(String.valueOf(i3).length() + 61);
                    cursorWindow = new CursorWindow(false);
                    cursorWindow.setStartPosition(i3);
                    cursorWindow.setNumColumns(builder.zab().length);
                    arrayList.add(cursorWindow);
                    if (!cursorWindow.allocRow()) {
                        arrayList.remove(cursorWindow);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) zac.get(i3);
                int i4 = 0;
                boolean z2 = true;
                while (true) {
                    if (i4 < builder.zab().length) {
                        if (!z2) {
                            break;
                        }
                        String str = builder.zab()[i4];
                        Object obj = map.get(str);
                        if (obj == null) {
                            z2 = cursorWindow.putNull(i3, i4);
                        } else if (obj instanceof String) {
                            z2 = cursorWindow.putString((String) obj, i3, i4);
                        } else {
                            if (obj instanceof Long) {
                                j = ((Long) obj).longValue();
                            } else if (obj instanceof Integer) {
                                z2 = cursorWindow.putLong(((Integer) obj).intValue(), i3, i4);
                            } else if (obj instanceof Boolean) {
                                j = true != ((Boolean) obj).booleanValue() ? 0L : 1L;
                            } else if (obj instanceof byte[]) {
                                z2 = cursorWindow.putBlob((byte[]) obj, i3, i4);
                            } else if (obj instanceof Double) {
                                z2 = cursorWindow.putDouble(((Double) obj).doubleValue(), i3, i4);
                            } else {
                                if (!(obj instanceof Float)) {
                                    String obj2 = obj.toString();
                                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 32 + obj2.length());
                                    sb.append("Unsupported object for column ");
                                    sb.append(str);
                                    sb.append(": ");
                                    sb.append(obj2);
                                    throw new IllegalArgumentException(sb.toString());
                                }
                                z2 = cursorWindow.putDouble(((Float) obj).floatValue(), i3, i4);
                            }
                            z2 = cursorWindow.putLong(j, i3, i4);
                        }
                        i4++;
                    } else if (z2) {
                        z = false;
                    }
                }
                if (z) {
                    throw new zac("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                }
                new StringBuilder(String.valueOf(i3).length() + 63);
                cursorWindow.freeLastRow();
                cursorWindow = new CursorWindow(false);
                cursorWindow.setStartPosition(i3);
                cursorWindow.setNumColumns(builder.zab().length);
                arrayList.add(cursorWindow);
                i3--;
                z = true;
                i3++;
            } catch (RuntimeException e) {
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    ((CursorWindow) arrayList.get(i5)).close();
                }
                throw e;
            }
        }
        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
    }

    private final void zaf(String str, int i2) {
        String concat;
        Bundle bundle = this.zab;
        if (bundle == null || !bundle.containsKey(str)) {
            concat = "No such column: ".concat(String.valueOf(str));
        } else {
            if (!isClosed()) {
                if (i2 < 0 || i2 >= this.zad) {
                    throw new CursorIndexOutOfBoundsException(i2, this.zad);
                }
                return;
            }
            concat = "Buffer is closed.";
        }
        jk.m6316(concat);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (!this.zae) {
                this.zae = true;
                int i2 = 0;
                while (true) {
                    CursorWindow[] cursorWindowArr = this.zag;
                    if (i2 >= cursorWindowArr.length) {
                        break;
                    }
                    cursorWindowArr[i2].close();
                    i2++;
                }
            }
        }
    }

    public final void finalize() {
        try {
            if (this.zaj && this.zag.length > 0 && !isClosed()) {
                close();
                new StringBuilder(String.valueOf(toString()).length() + 178);
            }
        } finally {
            super.finalize();
        }
    }

    public boolean getBoolean(String str, int i2, int i3) {
        zaf(str, i2);
        return this.zag[i3].getLong(i2, this.zab.getInt(str)) == 1;
    }

    public byte[] getByteArray(String str, int i2, int i3) {
        zaf(str, i2);
        return this.zag[i3].getBlob(i2, this.zab.getInt(str));
    }

    public int getCount() {
        return this.zad;
    }

    public int getInteger(String str, int i2, int i3) {
        zaf(str, i2);
        return this.zag[i3].getInt(i2, this.zab.getInt(str));
    }

    public long getLong(String str, int i2, int i3) {
        zaf(str, i2);
        return this.zag[i3].getLong(i2, this.zab.getInt(str));
    }

    public Bundle getMetadata() {
        return this.zai;
    }

    public int getStatusCode() {
        return this.zah;
    }

    public String getString(String str, int i2, int i3) {
        zaf(str, i2);
        return this.zag[i3].getString(i2, this.zab.getInt(str));
    }

    public int getWindowIndex(int i2) {
        int length;
        int i3 = 0;
        Preconditions.checkState(i2 >= 0 && i2 < this.zad);
        while (true) {
            int[] iArr = this.zac;
            length = iArr.length;
            if (i3 >= length) {
                break;
            }
            if (i2 < iArr[i3]) {
                i3--;
                break;
            }
            i3++;
        }
        return i3 == length ? i3 - 1 : i3;
    }

    public boolean hasColumn(String str) {
        return this.zab.containsKey(str);
    }

    public boolean hasNull(String str, int i2, int i3) {
        zaf(str, i2);
        return this.zag[i3].isNull(i2, this.zab.getInt(str));
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.zae;
        }
        return z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        String[] strArr = this.zaf;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeStringArray(parcel, 1, strArr, false);
        SafeParcelWriter.writeTypedArray(parcel, 2, this.zag, i2, false);
        SafeParcelWriter.writeInt(parcel, 3, getStatusCode());
        SafeParcelWriter.writeBundle(parcel, 4, getMetadata(), false);
        SafeParcelWriter.writeInt(parcel, 1000, this.zaa);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
        if ((i2 & 1) != 0) {
            close();
        }
    }

    public final void zaa() {
        this.zab = new Bundle();
        int i2 = 0;
        while (true) {
            String[] strArr = this.zaf;
            if (i2 >= strArr.length) {
                break;
            }
            this.zab.putInt(strArr[i2], i2);
            i2++;
        }
        CursorWindow[] cursorWindowArr = this.zag;
        int length = cursorWindowArr.length;
        this.zac = new int[length];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            this.zac[i4] = i3;
            i3 += cursorWindowArr[i4].getNumRows() - (i3 - cursorWindowArr[i4].getStartPosition());
        }
        this.zad = i3;
    }

    public final float zab(String str, int i2, int i3) {
        zaf(str, i2);
        return this.zag[i3].getFloat(i2, this.zab.getInt(str));
    }

    public final double zac(String str, int i2, int i3) {
        zaf(str, i2);
        return this.zag[i3].getDouble(i2, this.zab.getInt(str));
    }

    public final void zad(String str, int i2, int i3, CharArrayBuffer charArrayBuffer) {
        zaf(str, i2);
        this.zag[i3].copyStringToBuffer(i2, this.zab.getInt(str), charArrayBuffer);
    }
}
