package i;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import java.util.Map;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x60 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f16102;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final y60 f16105;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f16106;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public VelocityTracker f16107;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f16100 = -1;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f16101 = -1;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f16103 = -1;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int[] f16104 = {Integer.MAX_VALUE, 0};

    public x60(Context context, y60 y60Var) {
        this.f16106 = context;
        this.f16105 = y60Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x00b6, code lost:
    
        if (r5 >= 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0070, code lost:
    
        if (r10 >= 0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0224  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9887(MotionEvent motionEvent, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        long j;
        int i7;
        float f7;
        float[] fArr;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i8 = this.f16101;
        int[] iArr = this.f16104;
        if (i8 == source && this.f16103 == deviceId && this.f16100 == i2) {
            z = false;
            i3 = 1;
            i4 = 0;
        } else {
            Context context = this.f16106;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            i3 = 1;
            int source2 = motionEvent.getSource();
            i4 = 0;
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 34) {
                i5 = d1.m4165(viewConfiguration, deviceId2, i2, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device != null && device.getMotionRange(i2, source2) != null) {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i2 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier == -1) {
                        i5 = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier != 0) {
                        i5 = resources.getDimensionPixelSize(identifier);
                    }
                }
                i5 = Integer.MAX_VALUE;
            }
            iArr[0] = i5;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i9 >= 34) {
                i6 = d1.m4161(viewConfiguration, deviceId3, i2, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                if (device2 != null && device2.getMotionRange(i2, source3) != null) {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i2 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 == -1) {
                        i6 = viewConfiguration.getScaledMaximumFlingVelocity();
                    } else if (identifier2 != 0) {
                        i6 = resources2.getDimensionPixelSize(identifier2);
                    }
                }
                i6 = Integer.MIN_VALUE;
            }
            iArr[1] = i6;
            this.f16101 = source;
            this.f16103 = deviceId;
            this.f16100 = i2;
            z = true;
        }
        int i10 = iArr[i4];
        VelocityTracker velocityTracker = this.f16107;
        if (i10 == Integer.MAX_VALUE) {
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f16107 = null;
                return;
            }
            return;
        }
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.f16107 = velocityTracker;
        }
        Map map = v43.f14985;
        velocityTracker.addMovement(motionEvent);
        int i11 = 20;
        float f8 = 0.0f;
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            Map map2 = v43.f14985;
            if (!map2.containsKey(velocityTracker)) {
                map2.put(velocityTracker, new w43());
            }
            w43 w43Var = (w43) map2.get(velocityTracker);
            long[] jArr = w43Var.f15559;
            long eventTime = motionEvent.getEventTime();
            int i12 = w43Var.f15558;
            if (i12 != 0 && eventTime - jArr[w43Var.f15557] > 40) {
                w43Var.f15558 = i4;
                w43Var.f15561 = 0.0f;
                i12 = 0;
            }
            int i13 = (w43Var.f15557 + 1) % 20;
            w43Var.f15557 = i13;
            if (i12 != 20) {
                w43Var.f15558 = i12 + 1;
            }
            w43Var.f15560[i13] = motionEvent.getAxisValue(26);
            jArr[w43Var.f15557] = eventTime;
        }
        velocityTracker.computeCurrentVelocity(1000, Float.MAX_VALUE);
        w43 w43Var2 = (w43) v43.f14985.get(velocityTracker);
        if (w43Var2 != null) {
            float[] fArr2 = w43Var2.f15560;
            long[] jArr2 = w43Var2.f15559;
            int i14 = w43Var2.f15558;
            if (i14 >= 2) {
                int i15 = w43Var2.f15557;
                int i16 = ((i15 + 20) - (i14 - 1)) % 20;
                long j2 = jArr2[i15];
                while (true) {
                    j = jArr2[i16];
                    long j3 = j2 - j;
                    i7 = w43Var2.f15558;
                    if (j3 <= 100) {
                        break;
                    }
                    w43Var2.f15558 = i7 - 1;
                    i16 = (i16 + 1) % 20;
                }
                if (i7 >= 2) {
                    if (i7 == 2) {
                        int i17 = (i16 + 1) % 20;
                        long j4 = jArr2[i17];
                        if (j != j4) {
                            f4 = fArr2[i17] / ((float) (j4 - j));
                            f3 = Float.MAX_VALUE;
                            f = 0.0f;
                        }
                    } else {
                        f3 = Float.MAX_VALUE;
                        float f9 = 0.0f;
                        int i18 = 0;
                        int i19 = 0;
                        while (true) {
                            if (i19 >= w43Var2.f15558 - 1) {
                                break;
                            }
                            int i20 = i19 + i16;
                            long j5 = jArr2[i20 % 20];
                            int i21 = (i20 + 1) % i11;
                            if (jArr2[i21] == j5) {
                                f7 = f8;
                                fArr = fArr2;
                            } else {
                                i18++;
                                f7 = f8;
                                fArr = fArr2;
                                float sqrt = (f9 < f8 ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f9) * 2.0f));
                                float f10 = fArr[i21] / ((float) (jArr2[i21] - j5));
                                f9 += Math.abs(f10) * (f10 - sqrt);
                                if (i18 == i3) {
                                    f9 *= 0.5f;
                                }
                            }
                            i19++;
                            f8 = f7;
                            fArr2 = fArr;
                            i11 = 20;
                            i3 = 1;
                        }
                        f = f8;
                        f4 = (f9 < f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f9) * 2.0f));
                    }
                    f5 = f4 * 1000.0f;
                    w43Var2.f15561 = f5;
                    if (f5 >= -3.4028235E38f) {
                        f6 = f5 > f3 ? f3 : -3.4028235E38f;
                    }
                    w43Var2.f15561 = f6;
                }
            }
            f3 = Float.MAX_VALUE;
            f = 0.0f;
            f4 = 0.0f;
            f5 = f4 * 1000.0f;
            w43Var2.f15561 = f5;
            if (f5 >= -3.4028235E38f) {
            }
            w43Var2.f15561 = f6;
        } else {
            f = 0.0f;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            f2 = d1.m4169(velocityTracker, i2);
        } else if (i2 == 0) {
            f2 = velocityTracker.getXVelocity();
        } else if (i2 == 1) {
            f2 = velocityTracker.getYVelocity();
        } else {
            w43 w43Var3 = (w43) v43.f14985.get(velocityTracker);
            f2 = (w43Var3 == null || i2 != 26) ? f : w43Var3.f15561;
        }
        y60 y60Var = this.f16105;
        float mo2518 = y60Var.mo2518() * f2;
        float signum = Math.signum(mo2518);
        if (z || (signum != Math.signum(this.f16102) && signum != f)) {
            y60Var.mo2517();
        }
        if (Math.abs(mo2518) >= iArr[0]) {
            float max = Math.max(-r1, Math.min(mo2518, iArr[1]));
            this.f16102 = y60Var.mo2520(max) ? max : f;
        }
    }
}
