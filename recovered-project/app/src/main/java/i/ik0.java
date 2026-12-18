package i;

import android.os.Build;
import androidx.biometric.internal.ui.FingerprintDialogActivity;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ik0 extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7296;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f7297;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ FingerprintDialogActivity f7298;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ik0(FingerprintDialogActivity fingerprintDialogActivity, bx bxVar, int i2) {
        super(2, bxVar);
        this.f7296 = i2;
        this.f7298 = fingerprintDialogActivity;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f7296;
        FingerprintDialogActivity fingerprintDialogActivity = this.f7298;
        switch (i2) {
            case 0:
                return new ik0(fingerprintDialogActivity, bxVar, 0);
            case 1:
                return new ik0(fingerprintDialogActivity, bxVar, 1);
            case 2:
                return new ik0(fingerprintDialogActivity, bxVar, 2);
            case 3:
                return new ik0(fingerprintDialogActivity, bxVar, 3);
            case 4:
                return new ik0(fingerprintDialogActivity, bxVar, 4);
            case 5:
                return new ik0(fingerprintDialogActivity, bxVar, 5);
            case 6:
                return new ik0(fingerprintDialogActivity, bxVar, 6);
            case 7:
                return new ik0(fingerprintDialogActivity, bxVar, 7);
            case 8:
                return new ik0(fingerprintDialogActivity, bxVar, 8);
            case 9:
                return new ik0(fingerprintDialogActivity, bxVar, 9);
            case 10:
                return new ik0(fingerprintDialogActivity, bxVar, 10);
            default:
                return new ik0(fingerprintDialogActivity, bxVar, 11);
        }
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f7296;
        ux uxVar = ux.f14912;
        zw2 zw2Var = zw2.f17509;
        tx txVar = (tx) obj;
        bx bxVar = (bx) obj2;
        if (i2 != 2 && i2 != 3 && i2 != 4) {
            return ((ik0) create(txVar, bxVar)).invokeSuspend(zw2Var);
        }
        ((ik0) create(txVar, bxVar)).invokeSuspend(zw2Var);
        return uxVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        if (i.gi.m5574(500, r8) != r3) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r0 == 1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0197, code lost:
    
        i.qk0.m8597(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r0 == 1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008b, code lost:
    
        if (i.gi.m5574(r4, r8) != r3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0095, code lost:
    
        if (r0 == 1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b4, code lost:
    
        if (r0 == 1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d2, code lost:
    
        if (r0 == 1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0170, code lost:
    
        if (i.gi.m5574(2000, r8) != r3) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0195, code lost:
    
        if (r0 == 1) goto L78;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        yv yvVar;
        hk0 hk0Var;
        zh2 zh2Var;
        hk0 hk0Var2;
        y12 y12Var;
        hk0 hk0Var3;
        int i2 = this.f7296;
        zw2 zw2Var = zw2.f17509;
        FingerprintDialogActivity fingerprintDialogActivity = this.f7298;
        ux uxVar = ux.f14912;
        int i3 = 1;
        switch (i2) {
            case 0:
                int i4 = this.f7297;
                if (i4 == 0) {
                    qk0.m8597(obj);
                    int i5 = FingerprintDialogActivity.f623;
                    yvVar = fingerprintDialogActivity.m2125().f11722;
                    hk0Var = new hk0(fingerprintDialogActivity, r4);
                    this.f7297 = 1;
                    yvVar.mo3458(hk0Var, this);
                    return uxVar;
                }
                break;
            case 1:
                int i6 = this.f7297;
                if (i6 == 0) {
                    qk0.m8597(obj);
                    this.f7297 = 1;
                    break;
                } else {
                    if (i6 == 1) {
                        qk0.m8597(obj);
                    }
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i7 = FingerprintDialogActivity.f623;
                pk0 m2125 = fingerprintDialogActivity.m2125();
                String string = fingerprintDialogActivity.getString(R.string.fingerprint_dialog_touch_sensor);
                string.getClass();
                m2125.getClass();
                m2125.f11723 = mk0.f9677;
                m2125.m8215(mk0.f9678, string);
                fingerprintDialogActivity.f628 = null;
                return zw2Var;
            case 2:
                int i8 = this.f7297;
                if (i8 != 0) {
                    if (i8 == 1) {
                        qk0.m8597(obj);
                        throw new RuntimeException();
                    }
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qk0.m8597(obj);
                int i9 = FingerprintDialogActivity.f623;
                zh2Var = fingerprintDialogActivity.m2125().f11728;
                hk0Var2 = new hk0(fingerprintDialogActivity, i3);
                this.f7297 = 1;
                zh2Var.mo3458(hk0Var2, this);
                return uxVar;
            case 3:
                int i10 = this.f7297;
                if (i10 != 0) {
                    if (i10 == 1) {
                        qk0.m8597(obj);
                        throw new RuntimeException();
                    }
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qk0.m8597(obj);
                int i11 = FingerprintDialogActivity.f623;
                zh2Var = fingerprintDialogActivity.m2125().f11721;
                hk0Var2 = new hk0(fingerprintDialogActivity, 2);
                this.f7297 = 1;
                zh2Var.mo3458(hk0Var2, this);
                return uxVar;
            case 4:
                int i12 = this.f7297;
                if (i12 != 0) {
                    if (i12 == 1) {
                        qk0.m8597(obj);
                        throw new RuntimeException();
                    }
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qk0.m8597(obj);
                int i13 = FingerprintDialogActivity.f623;
                zh2Var = fingerprintDialogActivity.m2125().f11726;
                hk0Var2 = new hk0(fingerprintDialogActivity, 3);
                this.f7297 = 1;
                zh2Var.mo3458(hk0Var2, this);
                return uxVar;
            case 5:
                int i14 = this.f7297;
                if (i14 == 0) {
                    qk0.m8597(obj);
                    int i15 = FingerprintDialogActivity.f623;
                    y12Var = ((tb) fingerprintDialogActivity.m2124().f17229).f13910;
                    hk0Var3 = new hk0(fingerprintDialogActivity, 4);
                    this.f7297 = 1;
                    y12Var.f16507.mo3458(hk0Var3, this);
                    return uxVar;
                }
                break;
            case 6:
                int i16 = this.f7297;
                if (i16 == 0) {
                    qk0.m8597(obj);
                    int i17 = FingerprintDialogActivity.f623;
                    y12Var = ((tb) fingerprintDialogActivity.m2124().f17229).f13912;
                    hk0Var3 = new hk0(fingerprintDialogActivity, 5);
                    this.f7297 = 1;
                    y12Var.f16507.mo3458(hk0Var3, this);
                    return uxVar;
                }
                break;
            case 7:
                int i18 = this.f7297;
                if (i18 == 0) {
                    qk0.m8597(obj);
                    int i19 = FingerprintDialogActivity.f623;
                    yvVar = ((tb) fingerprintDialogActivity.m2124().f17229).f13917;
                    hk0Var = new hk0(fingerprintDialogActivity, 6);
                    this.f7297 = 1;
                    yvVar.mo3458(hk0Var, this);
                    return uxVar;
                }
                break;
            case 8:
                int i20 = this.f7297;
                if (i20 == 0) {
                    qk0.m8597(obj);
                    String str = Build.MODEL;
                    r4 = e10.m5052(fingerprintDialogActivity) ? 0 : 2000;
                    this.f7297 = 1;
                    break;
                } else {
                    if (i20 == 1) {
                        qk0.m8597(obj);
                    }
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fingerprintDialogActivity.finish();
                return zw2Var;
            case 9:
                int i21 = this.f7297;
                if (i21 == 0) {
                    qk0.m8597(obj);
                    int i22 = FingerprintDialogActivity.f623;
                    yvVar = ((tb) fingerprintDialogActivity.m2124().f17229).f13909;
                    hk0Var = new hk0(fingerprintDialogActivity, 7);
                    this.f7297 = 1;
                    yvVar.mo3458(hk0Var, this);
                    return uxVar;
                }
                break;
            case 10:
                int i23 = this.f7297;
                if (i23 == 0) {
                    qk0.m8597(obj);
                    int i24 = FingerprintDialogActivity.f623;
                    y12Var = ((tb) fingerprintDialogActivity.m2124().f17229).f13914;
                    hk0Var3 = new hk0(fingerprintDialogActivity, 8);
                    this.f7297 = 1;
                    y12Var.f16507.mo3458(hk0Var3, this);
                    return uxVar;
                }
                break;
            default:
                int i25 = this.f7297;
                if (i25 == 0) {
                    qk0.m8597(obj);
                    this.f7297 = 1;
                    break;
                } else {
                    if (i25 == 1) {
                        qk0.m8597(obj);
                    }
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i26 = FingerprintDialogActivity.f623;
                fingerprintDialogActivity.m2125().f11730 = false;
                return zw2Var;
        }
    }
}
