package i;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kg0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f8407;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public BufferedWriter f8408;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final lg0 f8409;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f8410;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f8411;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f8412;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final File f8413;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final zj0 f8414;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String[][] f8415;

    public kg0(zj0 zj0Var, File file, String[][] strArr) {
        this.f8414 = zj0Var;
        File file2 = new File(file, "ab_raw_filters.tmp");
        this.f8413 = file2;
        this.f8415 = strArr;
        this.f8409 = new lg0((strArr.length + 7) >> 3, 0);
        try {
            this.f8408 = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(new FileOutputStream(file2, false)), StandardCharsets.UTF_8));
        } catch (Throwable th) {
            mg0.m7238(th);
            m6530(th);
            m6532();
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m6528(int i2, int i3, String str) {
        int i4;
        if (str.charAt(i2) == '-') {
            i2++;
            i4 = -1;
        } else {
            i4 = 1;
        }
        int i5 = 0;
        while (i2 < i3) {
            i5 = (i5 * 10) + (str.charAt(i2) - '0');
            i2++;
        }
        return i5 * i4;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m6529(int i2, String str) {
        BufferedWriter bufferedWriter = this.f8408;
        if (bufferedWriter == null || this.f8411 || this.f8412) {
            return;
        }
        if (str != null) {
            try {
                bufferedWriter.write(Integer.toString(i2));
                this.f8408.write(9);
                this.f8408.write(Integer.toString(this.f8407));
                this.f8408.write(9);
                this.f8408.write(str);
                this.f8408.newLine();
                return;
            } catch (Throwable th) {
                mg0.m7238(th);
                m6530(th);
                return;
            }
        }
        int i3 = this.f8407;
        lg0 lg0Var = this.f8409;
        int i4 = lg0Var.f8971;
        float f = lg0Var.f8968 + 1;
        int[] iArr = lg0Var.f8970;
        int length = iArr.length;
        if (f > length * 0.65f) {
            boolean[] zArr = lg0Var.f8969;
            byte[] bArr = (byte[]) lg0Var.f8967;
            int i5 = length << 1;
            lg0Var.f8970 = new int[i5];
            lg0Var.f8969 = new boolean[i5];
            lg0Var.f8967 = new byte[i5 * i4];
            for (int i6 = 0; i6 < length; i6++) {
                if (zArr[i6]) {
                    int m6765 = lg0Var.m6765(iArr[i6]);
                    lg0Var.f8969[m6765] = true;
                    lg0Var.f8970[m6765] = iArr[i6];
                    System.arraycopy(bArr, i6 * i4, (byte[]) lg0Var.f8967, m6765 * i4, i4);
                }
            }
        }
        int m67652 = lg0Var.m6765(i2);
        boolean[] zArr2 = lg0Var.f8969;
        if (!zArr2[m67652]) {
            zArr2[m67652] = true;
            lg0Var.f8970[m67652] = i2;
            lg0Var.f8968++;
        }
        byte[] bArr2 = (byte[]) lg0Var.f8967;
        int i7 = (m67652 * i4) + (i3 >> 3);
        bArr2[i7] = (byte) (bArr2[i7] | ((byte) (1 << (i3 & 7))));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m6530(Throwable th) {
        this.f8411 = true;
        th.printStackTrace();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c7, code lost:
    
        throw new java.lang.IllegalStateException("Invalid raw filter spool record");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0108, code lost:
    
        if (r7 == false) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6531(boolean z) {
        boolean z2;
        BufferedReader bufferedReader;
        SQLiteStatement sQLiteStatement;
        SQLiteDatabase writableDatabase;
        boolean z3;
        BufferedReader bufferedReader2;
        lg0 lg0Var = this.f8409;
        zj0 zj0Var = this.f8414;
        m6534(z);
        if (!z || this.f8411 || this.f8410) {
            return;
        }
        File file = this.f8413;
        if (file.exists()) {
            byte b = 0;
            try {
                writableDatabase = zj0Var.getWritableDatabase();
                SQLiteDatabase writableDatabase2 = zj0Var.getWritableDatabase();
                if (writableDatabase2.inTransaction()) {
                    z3 = false;
                } else {
                    writableDatabase2.beginTransaction();
                    z3 = true;
                }
                try {
                    writableDatabase.delete("filters", null, null);
                    sQLiteStatement = writableDatabase.compileStatement("insert or ignore into filters(_id, filter, source_mask) values(?, ?, ?)");
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = null;
                    sQLiteStatement = null;
                }
            } catch (Throwable th2) {
                th = th2;
                z2 = false;
                bufferedReader = null;
                sQLiteStatement = null;
            }
            try {
                BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
                try {
                    byte[] bArr = new byte[lg0Var.f8971];
                    while (true) {
                        String readLine = bufferedReader3.readLine();
                        if (readLine != null) {
                            int indexOf = readLine.indexOf(9);
                            int i2 = indexOf + 1;
                            int indexOf2 = readLine.indexOf(9, i2);
                            int i3 = indexOf2 + 1;
                            if (indexOf <= 0 || i3 <= i2) {
                                break;
                            }
                            int m6528 = m6528(b, indexOf, readLine);
                            int m65282 = m6528(i2, indexOf2, readLine);
                            Arrays.fill(bArr, b);
                            int i4 = m65282 >> 3;
                            bArr[i4] = (byte) (bArr[i4] | ((byte) (1 << (m65282 & 7))));
                            int m6765 = lg0Var.m6765(m6528);
                            byte b2 = b;
                            if (lg0Var.f8969[m6765]) {
                                int i5 = b2;
                                while (true) {
                                    int i6 = lg0Var.f8971;
                                    if (i5 < i6) {
                                        bArr[i5] = (byte) (bArr[i5] | ((byte[]) lg0Var.f8967)[(i6 * m6765) + i5]);
                                        i5++;
                                    }
                                }
                            }
                            sQLiteStatement.clearBindings();
                            sQLiteStatement.bindLong(1, m6528);
                            sQLiteStatement.bindString(2, readLine.substring(i3));
                            sQLiteStatement.bindBlob(3, bArr);
                            sQLiteStatement.executeInsert();
                            b = b2;
                        } else {
                            byte b3 = b;
                            writableDatabase.delete("filter_sources", null, null);
                            int i7 = b3;
                            while (true) {
                                String[][] strArr = this.f8415;
                                if (i7 >= strArr.length) {
                                    break;
                                }
                                String[] strArr2 = strArr[i7];
                                writableDatabase.execSQL("insert into filter_sources(_id, name, mask) values(?, ?, ?)", new Object[]{strArr2[b3], strArr2[1], Integer.valueOf(i7)});
                                i7++;
                            }
                            if (z3) {
                                zj0Var.getWritableDatabase().setTransactionSuccessful();
                            }
                            this.f8410 = true;
                            d43.m4387(bufferedReader3);
                            if (sQLiteStatement != null) {
                                try {
                                    sQLiteStatement.close();
                                } catch (Throwable th3) {
                                    mg0.m7238(th3);
                                    m6530(th3);
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z2 = z3;
                    bufferedReader = bufferedReader3;
                    try {
                        mg0.m7238(th);
                        m6530(th);
                    } finally {
                        d43.m4387(bufferedReader);
                        if (sQLiteStatement != null) {
                            try {
                                sQLiteStatement.close();
                            } catch (Throwable th5) {
                                mg0.m7238(th5);
                                m6530(th5);
                            }
                        }
                        if (z2) {
                            try {
                                zj0Var.getWritableDatabase().endTransaction();
                            } catch (Throwable th6) {
                                mg0.m7238(th6);
                                m6530(th6);
                            }
                        }
                        m6533();
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedReader2 = null;
                bufferedReader = bufferedReader2;
                z2 = z3;
                mg0.m7238(th);
                m6530(th);
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6532() {
        m6534(false);
        m6533();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6533() {
        File file = this.f8413;
        try {
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            mg0.m7238(th);
            m6530(th);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m6534(boolean z) {
        if (this.f8412) {
            return;
        }
        try {
            BufferedWriter bufferedWriter = this.f8408;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
        } catch (Throwable th) {
            try {
                mg0.m7238(th);
                m6530(th);
                this.f8408 = null;
                this.f8412 = true;
                if (z && !this.f8411) {
                }
            } finally {
                this.f8408 = null;
                this.f8412 = true;
                if (!z || this.f8411) {
                    m6533();
                }
            }
        }
    }
}
