package i;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qz0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f12610;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f12611;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f12612;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f12613;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f12614;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Drawable f12615;

    public qz0(Context context, PackageManager packageManager, ResolveInfo resolveInfo, int i2) {
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        ApplicationInfo applicationInfo = activityInfo.applicationInfo;
        String str = activityInfo.packageName;
        this.f12614 = str;
        this.f12613 = applicationInfo != null ? rz0.m8958(packageManager, applicationInfo) : str;
        this.f12615 = applicationInfo != null ? rz0.m8957(context, packageManager, applicationInfo) : ContextCompat.getDrawable(context, R.drawable.ic_android_icon);
        this.f12612 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        this.f12610 = resolveInfo.priority;
        this.f12611 = i2;
    }
}
