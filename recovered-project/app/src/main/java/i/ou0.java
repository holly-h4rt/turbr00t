package i;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ou0 {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f10884;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f10885;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final zk f10887;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f10888;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f10886 = Integer.MAX_VALUE;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f10883 = 4096;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public bt0[] f10881 = new bt0[8];

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f10882 = 7;

    public ou0(zk zkVar) {
        this.f10887 = zkVar;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m7759(int i2, int i3, int i4) {
        int i5;
        zk zkVar = this.f10887;
        if (i2 < i3) {
            i5 = i2 | i4;
        } else {
            zkVar.m10413(i4 | i3);
            i5 = i2 - i3;
            while (i5 >= 128) {
                zkVar.m10413((i5 & 127) | 128);
                i5 >>>= 7;
            }
        }
        zkVar.m10413(i5);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7760(ArrayList arrayList) {
        int i2;
        int i3;
        if (this.f10888) {
            int i4 = this.f10886;
            if (i4 < this.f10883) {
                m7759(i4, 31, 32);
            }
            this.f10888 = false;
            this.f10886 = Integer.MAX_VALUE;
            m7759(this.f10883, 31, 32);
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            bt0 bt0Var = (bt0) arrayList.get(i5);
            xl mo9126 = bt0Var.f3417.mo9126();
            xl xlVar = bt0Var.f3416;
            Integer num = (Integer) pu0.f11856.get(mo9126);
            if (num != null) {
                int intValue = num.intValue();
                i3 = intValue + 1;
                if (2 <= i3 && i3 < 8) {
                    bt0[] bt0VarArr = pu0.f11857;
                    if (y21.m9980(bt0VarArr[intValue].f3416, xlVar)) {
                        i2 = i3;
                    } else if (y21.m9980(bt0VarArr[i3].f3416, xlVar)) {
                        i3 = intValue + 2;
                        i2 = i3;
                    }
                }
                i2 = i3;
                i3 = -1;
            } else {
                i2 = -1;
                i3 = -1;
            }
            if (i3 == -1) {
                int i6 = this.f10882 + 1;
                int length = this.f10881.length;
                while (true) {
                    if (i6 >= length) {
                        break;
                    }
                    bt0 bt0Var2 = this.f10881[i6];
                    bt0Var2.getClass();
                    if (y21.m9980(bt0Var2.f3417, mo9126)) {
                        bt0 bt0Var3 = this.f10881[i6];
                        bt0Var3.getClass();
                        if (y21.m9980(bt0Var3.f3416, xlVar)) {
                            i3 = pu0.f11857.length + (i6 - this.f10882);
                            break;
                        } else if (i2 == -1) {
                            i2 = (i6 - this.f10882) + pu0.f11857.length;
                        }
                    }
                    i6++;
                }
            }
            if (i3 != -1) {
                m7759(i3, 127, 128);
            } else {
                if (i2 == -1) {
                    this.f10887.m10413(64);
                    m7763(mo9126);
                } else {
                    xl xlVar2 = bt0.f3412;
                    mo9126.getClass();
                    xlVar2.getClass();
                    if (!mo9126.mo9130(0, xlVar2, xlVar2.mo9134()) || y21.m9980(bt0.f3413, mo9126)) {
                        m7759(i2, 63, 64);
                    } else {
                        m7759(i2, 15, 0);
                        m7763(xlVar);
                    }
                }
                m7763(xlVar);
                m7761(bt0Var);
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7761(bt0 bt0Var) {
        int i2 = bt0Var.f3418;
        int i3 = this.f10883;
        if (i2 > i3) {
            bt0[] bt0VarArr = this.f10881;
            ja.m6210(bt0VarArr, null, 0, bt0VarArr.length);
            this.f10882 = this.f10881.length - 1;
            this.f10884 = 0;
            this.f10885 = 0;
            return;
        }
        m7762((this.f10885 + i2) - i3);
        int i4 = this.f10884 + 1;
        bt0[] bt0VarArr2 = this.f10881;
        int length = bt0VarArr2.length;
        if (i4 > length) {
            bt0[] bt0VarArr3 = new bt0[length << 1];
            System.arraycopy(bt0VarArr2, 0, bt0VarArr3, length, length);
            this.f10882 = this.f10881.length - 1;
            this.f10881 = bt0VarArr3;
            bt0VarArr2 = bt0VarArr3;
        }
        int i5 = this.f10882;
        this.f10882 = i5 - 1;
        bt0VarArr2[i5] = bt0Var;
        this.f10884++;
        this.f10885 += i2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7762(int i2) {
        int i3;
        if (i2 > 0) {
            int length = this.f10881.length - 1;
            int i4 = 0;
            while (true) {
                i3 = this.f10882;
                if (length < i3 || i2 <= 0) {
                    break;
                }
                bt0 bt0Var = this.f10881[length];
                bt0Var.getClass();
                i2 -= bt0Var.f3418;
                int i5 = this.f10885;
                bt0 bt0Var2 = this.f10881[length];
                bt0Var2.getClass();
                this.f10885 = i5 - bt0Var2.f3418;
                this.f10884--;
                i4++;
                length--;
            }
            bt0[] bt0VarArr = this.f10881;
            int i6 = i3 + 1;
            System.arraycopy(bt0VarArr, i6, bt0VarArr, i6 + i4, this.f10884);
            bt0[] bt0VarArr2 = this.f10881;
            int i7 = this.f10882 + 1;
            Arrays.fill(bt0VarArr2, i7, i7 + i4, (Object) null);
            this.f10882 += i4;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7763(xl xlVar) {
        xlVar.getClass();
        byte[] bArr = uw0.f14907;
        int mo9134 = xlVar.mo9134();
        long j = 0;
        long j2 = 0;
        for (int i2 = 0; i2 < mo9134; i2++) {
            byte mo9135 = xlVar.mo9135(i2);
            byte[] bArr2 = te3.f14049;
            j2 += uw0.f14907[mo9135 & 255];
        }
        int i3 = (int) ((j2 + 7) >> 3);
        int mo91342 = xlVar.mo9134();
        zk zkVar = this.f10887;
        if (i3 < mo91342) {
            ?? obj = new Object();
            byte[] bArr3 = uw0.f14907;
            int mo91343 = xlVar.mo9134();
            int i4 = 0;
            for (int i5 = 0; i5 < mo91343; i5++) {
                byte mo91352 = xlVar.mo9135(i5);
                byte[] bArr4 = te3.f14049;
                int i6 = mo91352 & 255;
                int i7 = uw0.f14908[i6];
                byte b = uw0.f14907[i6];
                j = (j << b) | i7;
                i4 += b;
                while (i4 >= 8) {
                    i4 -= 8;
                    obj.m10413((int) (j >> i4));
                }
            }
            if (i4 > 0) {
                obj.m10413((int) ((j << (8 - i4)) | (255 >>> i4)));
            }
            xlVar = obj.mo3603(obj.f17356);
            m7759(xlVar.mo9134(), 127, 128);
        } else {
            m7759(xlVar.mo9134(), 127, 0);
        }
        zkVar.m10410(xlVar);
    }
}
