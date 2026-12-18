package i;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jg0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f7795;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f7796;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f7797;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public Throwable f7798;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final File[] f7800 = new File[7];

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final BufferedWriter[] f7799 = new BufferedWriter[7];

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int[] f7801 = new int[7];

    public jg0(File file, int i2) {
        this.f7797 = i2;
        for (int i3 = 0; i3 < 7; i3++) {
            try {
                this.f7800[i3] = new File(file, mg0.f9608[i3]);
                this.f7799[i3] = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(new FileOutputStream(this.f7800[i3], false)), StandardCharsets.UTF_8));
            } catch (Throwable th) {
                mg0.m7238(th);
                this.f7795 = true;
                if (this.f7798 == null) {
                    this.f7798 = th;
                }
                th.printStackTrace();
                m6255(false);
                for (File file2 : this.f7800) {
                    if (file2 != null && file2.exists()) {
                        file2.delete();
                    }
                }
                return;
            }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m6252(int i2, String str) {
        if (this.f7795 || this.f7796) {
            return;
        }
        BufferedWriter[] bufferedWriterArr = this.f7799;
        for (BufferedWriter bufferedWriter : bufferedWriterArr) {
            if (bufferedWriter == null) {
                return;
            }
        }
        try {
            bufferedWriterArr[i2].write(str);
            bufferedWriterArr[i2].newLine();
            int[] iArr = this.f7801;
            iArr[i2] = iArr[i2] + 1;
        } catch (IOException e) {
            this.f7795 = true;
            if (this.f7798 == null) {
                this.f7798 = e;
            }
            e.printStackTrace();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m6253() {
        if (this.f7795) {
            throw new IOException("Parsed filter spool failed", this.f7798);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6254(xw0 xw0Var, fg0 fg0Var) {
        BufferedReader bufferedReader;
        m6253();
        try {
            File file = this.f7800[6];
            if (!xw0Var.isCancelled()) {
                int[] iArr = this.f7801;
                if (file != null && file.exists()) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
                    int i2 = 0;
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null || xw0Var.isCancelled()) {
                                break;
                            }
                            cy m4140 = cy.m4140(this.f7797, readLine, true);
                            if (m4140 != null) {
                                i2++;
                                fg0Var.mo3961(m4140);
                            }
                        } catch (Throwable th) {
                            th = th;
                            d43.m4387(bufferedReader);
                            throw th;
                        }
                    }
                    if (xw0Var.isCancelled() || i2 == iArr[6]) {
                        d43.m4387(bufferedReader);
                        return;
                    }
                    throw new IOException("Parsed cosmetic filter spool count changed: expected " + iArr[6] + ", got " + i2);
                }
                if (iArr[6] != 0) {
                    throw new IOException("Missing parsed cosmetic filter spool");
                }
            }
            HashMap hashMap = d43.O;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6255(boolean z) {
        if (this.f7796) {
            return;
        }
        int i2 = 0;
        while (true) {
            BufferedWriter[] bufferedWriterArr = this.f7799;
            if (i2 >= bufferedWriterArr.length) {
                break;
            }
            try {
                BufferedWriter bufferedWriter = bufferedWriterArr[i2];
                if (bufferedWriter != null) {
                    bufferedWriter.close();
                }
            } catch (IOException e) {
                this.f7795 = true;
                if (this.f7798 == null) {
                    this.f7798 = e;
                }
                e.printStackTrace();
            } finally {
                bufferedWriterArr[i2] = null;
            }
            i2++;
        }
        this.f7796 = true;
        if (!z || this.f7795) {
            for (File file : this.f7800) {
                if (file != null && file.exists()) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m6256(int i2, xw0 xw0Var, ig0 ig0Var) {
        BufferedReader bufferedReader;
        m6253();
        try {
            File file = this.f7800[i2];
            if (!xw0Var.isCancelled()) {
                int[] iArr = this.f7801;
                if (file != null && file.exists()) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
                    int i3 = 0;
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null || xw0Var.isCancelled()) {
                                break;
                            }
                            cp1 m4034 = cp1.m4034(readLine);
                            if (m4034 != null) {
                                i3++;
                                ig0Var.mo3962(m4034);
                            }
                        } catch (Throwable th) {
                            th = th;
                            d43.m4387(bufferedReader);
                            throw th;
                        }
                    }
                    if (xw0Var.isCancelled() || i3 == iArr[i2]) {
                        d43.m4387(bufferedReader);
                        return;
                    }
                    throw new IOException("Parsed network filter spool count changed for category " + i2 + ": expected " + iArr[i2] + ", got " + i3);
                }
                if (iArr[i2] != 0) {
                    throw new IOException("Missing parsed network filter spool for category " + i2);
                }
            }
            HashMap hashMap = d43.O;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }
}
