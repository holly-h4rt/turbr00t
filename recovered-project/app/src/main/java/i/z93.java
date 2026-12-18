package i;

import android.os.Build;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class z93 {
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static y93 m10344(WebSettings webSettings) {
        try {
            return new y93((WebSettingsBoundaryInterface) ji.m6273(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) ha3.f6544.f16662).convertSettings(webSettings)), 2);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT == 30 && "android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                return new y93(null, 2);
            }
            throw e;
        }
    }
}
