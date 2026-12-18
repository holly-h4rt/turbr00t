package i;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xg extends ov {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final j8 f16266;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ int f16267;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg(Context context, rr rrVar, int i2) {
        super(context, rrVar);
        this.f16267 = i2;
        this.f16266 = new j8(this, 1);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final IntentFilter m9918() {
        IntentFilter intentFilter;
        String str;
        int i2 = this.f16267;
        if (i2 == 0) {
            intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.CHARGING");
            str = "android.os.action.DISCHARGING";
        } else if (i2 != 1) {
            intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
            str = "android.intent.action.DEVICE_STORAGE_LOW";
        } else {
            intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_OKAY");
            str = "android.intent.action.BATTERY_LOW";
        }
        intentFilter.addAction(str);
        return intentFilter;
    }

    @Override // i.ov
    /* renamed from: ۦۖۢ */
    public final void mo7563() {
        qb1 m8390 = qb1.m8390();
        int i2 = li.f8998;
        m8390.getClass();
        this.f10895.unregisterReceiver(this.f16266);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r7.equals("android.intent.action.DEVICE_STORAGE_OK") != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r1 <= 0.15f) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        if (r7 != 5) goto L35;
     */
    @Override // i.ov
    /* renamed from: ۦۖ۫ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo7564() {
        qb1 m8390;
        String str;
        int i2 = this.f16267;
        Context context = this.f10895;
        boolean z = true;
        if (i2 == 0) {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                int intExtra = registerReceiver.getIntExtra("status", -1);
                if (intExtra != 2) {
                }
                return Boolean.valueOf(z);
            }
            m8390 = qb1.m8390();
            str = yg.f16746;
            m8390.m8394(str, "getInitialState - null intent received");
            return Boolean.FALSE;
        }
        if (i2 != 1) {
            Intent registerReceiver2 = context.registerReceiver(null, m9918());
            if (registerReceiver2 != null && registerReceiver2.getAction() != null) {
                String action = registerReceiver2.getAction();
                if (action != null) {
                    int hashCode = action.hashCode();
                    if (hashCode == -1181163412) {
                        action.equals("android.intent.action.DEVICE_STORAGE_LOW");
                    } else if (hashCode == -730838620) {
                    }
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }
        Intent registerReceiver3 = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver3 == null) {
            m8390 = qb1.m8390();
            str = zg.f17306;
            m8390.m8394(str, "getInitialState - null intent received");
            return Boolean.FALSE;
        }
        float intExtra2 = registerReceiver3.getIntExtra("level", -1) / registerReceiver3.getIntExtra("scale", -1);
        if (registerReceiver3.getIntExtra("status", -1) != 1) {
        }
        return Boolean.valueOf(z);
    }

    @Override // i.ov
    /* renamed from: ۦۖ۬ */
    public final void mo7565() {
        qb1 m8390 = qb1.m8390();
        int i2 = li.f8998;
        m8390.getClass();
        this.f10895.registerReceiver(this.f16266, m9918());
    }
}
