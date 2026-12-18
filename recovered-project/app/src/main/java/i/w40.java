package i;

import android.app.Activity;
import android.view.View;
import com.aspsine.multithreaddownload.core.TileInfo;
import com.turbr00t.idm.R;
import java.io.BufferedOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class w40 implements di1, fg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Serializable f15547;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f15548;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Serializable f15549;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15550;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f15551;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f15552;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f15553;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w40(mg0 mg0Var, int i2, RandomAccessFile randomAccessFile, eg0 eg0Var, int[][] iArr, int i3, BufferedOutputStream bufferedOutputStream, int[] iArr2) {
        this.f15550 = i2;
        this.f15553 = randomAccessFile;
        this.f15552 = eg0Var;
        this.f15547 = iArr;
        this.f15551 = i3;
        this.f15548 = bufferedOutputStream;
        this.f15549 = iArr2;
    }

    public /* synthetic */ w40(ArrayList arrayList, int i2, Activity activity, String str, AtomicReference atomicReference, String str2, int i3) {
        this.f15553 = arrayList;
        this.f15550 = i2;
        this.f15552 = activity;
        this.f15547 = str;
        this.f15549 = atomicReference;
        this.f15548 = str2;
        this.f15551 = i3;
    }

    @Override // i.fg0
    /* renamed from: ۦۖۦ */
    public void mo3961(cy cyVar) {
        int[][] iArr;
        char c;
        int m6766;
        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f15553;
        eg0 eg0Var = (eg0) this.f15552;
        int[][] iArr2 = (int[][]) this.f15547;
        BufferedOutputStream bufferedOutputStream = (BufferedOutputStream) this.f15548;
        int[] iArr3 = (int[]) this.f15549;
        if (mg0.m7224(cyVar) == this.f15550) {
            mg0.m7245(randomAccessFile, cyVar.m4146(), new z80(cyVar, 13));
            int[][] mo3577 = cyVar.mo3577();
            int length = mo3577.length;
            int i2 = 0;
            while (i2 < length) {
                int[] iArr4 = mo3577[i2];
                int i3 = eg0Var.f5023 + 1;
                int length2 = iArr4.length;
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    if (i4 >= length2) {
                        iArr = mo3577;
                        c = 0;
                        break;
                    }
                    int i6 = iArr4[i4];
                    c = 0;
                    lg0 lg0Var = (lg0) eg0Var.f5022;
                    if (lg0Var == null) {
                        iArr = mo3577;
                        m6766 = 0;
                    } else {
                        iArr = mo3577;
                        m6766 = lg0Var.m6766((i6 % eg0Var.f5025) + eg0Var.f5024);
                    }
                    if (m6766 < i3) {
                        if (m6766 == 1) {
                            i5 = i6;
                            break;
                        } else {
                            i3 = m6766;
                            i5 = i6;
                        }
                    }
                    i4++;
                    mo3577 = iArr;
                }
                int[] iArr5 = iArr2[c];
                int i7 = this.f15551 & i5;
                iArr5[i7] = iArr5[i7] + 1;
                mg0.m7242(bufferedOutputStream, i5);
                mg0.m7242(bufferedOutputStream, iArr3[c]);
                i2++;
                mo3577 = iArr;
            }
            iArr3[0] = iArr3[0] + 1;
            cyVar.f3920 = null;
        }
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        String string;
        int i2;
        ArrayList arrayList = (ArrayList) this.f15553;
        Activity activity = (Activity) this.f15552;
        String str = (String) this.f15547;
        AtomicReference atomicReference = (AtomicReference) this.f15549;
        String str2 = (String) this.f15548;
        if (mi1Var.m7286() != -1) {
            i2 = ((xm2) arrayList.get(mi1Var.m7286())).f16339;
            string = ((xm2) arrayList.get(mi1Var.m7286())).f16338.toString();
        } else {
            string = activity.getString(R.string.select_x_tile_action, str);
            i2 = this.f15550;
        }
        String str3 = string;
        int i3 = i2;
        if (i3 == 16) {
            he0.m5796(mi1Var.f9645, activity.getString(R.string.x_is_disabled, activity.getString(R.string.tile)), 5000).show();
        } else if (atomicReference.get() != null) {
            idm.internet.download.manager.a.m10866(activity, mi1Var, (TileInfo) atomicReference.get());
        } else {
            new d50(mi1Var, activity, str2, this.f15551, i3, str3, atomicReference, mi1Var).execute();
        }
    }
}
