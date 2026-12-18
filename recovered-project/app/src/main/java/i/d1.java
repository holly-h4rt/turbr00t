package i;

import android.app.ActivityOptions;
import android.app.job.JobScheduler;
import android.graphics.Rect;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class d1 {
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m4159(SurfaceView surfaceView) {
        surfaceView.setSurfaceLifecycle(2);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static CharSequence m4160(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m4161(ViewConfiguration viewConfiguration, int i2, int i3, int i4) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i2, i3, i4);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m4162(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m4163(TextView textView, int i2, float f) {
        textView.setLineHeight(i2, f);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m4164(ActivityOptions activityOptions) {
        activityOptions.setShareIdentityEnabled(false);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m4165(ViewConfiguration viewConfiguration, int i2, int i3, int i4) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i2, i3, i4);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static boolean m4166(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static AccessibilityNodeInfo.AccessibilityAction m4167() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static JobScheduler m4168(JobScheduler jobScheduler) {
        JobScheduler forNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        forNamespace.getClass();
        return forNamespace;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static float m4169(VelocityTracker velocityTracker, int i2) {
        return velocityTracker.getAxisVelocity(i2);
    }
}
