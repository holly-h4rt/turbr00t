package idm.internet.download.manager;

import android.content.Intent;
import android.os.Bundle;
import i.v7;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class IDMTileSettingsActivity extends v7 {
    @Override // androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Bundle bundle2 = new Bundle();
            AppSettingInfo appSettingInfo = new AppSettingInfo();
            appSettingInfo.f17542 = 3;
            appSettingInfo.f17543 = 4;
            appSettingInfo.f17554 = 5;
            appSettingInfo.f17555 = 6;
            bundle2.putParcelable("ext_app_setting", appSettingInfo);
            startActivity(new Intent(this, (Class<?>) IDMSettingsActivity.class).putExtra(":android:show_fragment", IDMSettingsActivity.f17843).putExtra(":android:show_fragment_args", bundle2).addFlags(268435456));
        } finally {
            try {
            } finally {
            }
        }
    }
}
