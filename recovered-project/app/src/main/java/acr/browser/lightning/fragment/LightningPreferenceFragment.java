package acr.browser.lightning.fragment;

import acr.browser.lightning.app.BrowserApp;
import android.R;
import android.os.Bundle;
import android.preference.PreferenceFragment;
import android.widget.ListView;
import i.lx1;
import i.y81;
import idm.internet.download.manager.AppSettingInfo;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LightningPreferenceFragment extends PreferenceFragment {
    private AppSettingInfo settingInfo;

    public /* synthetic */ void lambda$onResume$0(ListView listView, int i2, int i3, int i4, int i5) {
        try {
            Object itemAtPosition = listView.getItemAtPosition(i2);
            if (itemAtPosition instanceof lx1) {
                ((lx1) itemAtPosition).mo7044(getActivity().getTheme());
            }
        } catch (Throwable unused) {
        }
        if (i3 >= 0) {
            try {
                if (i3 < listView.getCount()) {
                    Object itemAtPosition2 = listView.getItemAtPosition(i3);
                    if (itemAtPosition2 instanceof lx1) {
                        ((lx1) itemAtPosition2).mo7044(getActivity().getTheme());
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (i4 >= 0) {
            try {
                if (i4 < listView.getCount()) {
                    Object itemAtPosition3 = listView.getItemAtPosition(i4);
                    if (itemAtPosition3 instanceof lx1) {
                        ((lx1) itemAtPosition3).mo7044(getActivity().getTheme());
                    }
                }
            } catch (Throwable unused3) {
            }
        }
        if (i5 >= 0) {
            try {
                if (i5 < listView.getCount()) {
                    Object itemAtPosition4 = listView.getItemAtPosition(i5);
                    if (itemAtPosition4 instanceof lx1) {
                        ((lx1) itemAtPosition4).mo7044(getActivity().getTheme());
                    }
                }
            } catch (Throwable unused4) {
            }
        }
    }

    public /* synthetic */ void lambda$onResume$1(int i2, ListView listView, int i3, int i4, int i5) {
        if (i2 > 0) {
            listView.setSelection(i2);
        }
        listView.postDelayed(new y81(this, listView, i2, i3, i4, i5), 250L);
    }

    public String getTAG() {
        return LightningPreferenceFragment.class.getName();
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        try {
            if (getArguments() != null) {
                this.settingInfo = (AppSettingInfo) getArguments().getParcelable("ext_app_setting");
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        LightningPreferenceFragment lightningPreferenceFragment;
        ListView listView;
        super.onResume();
        try {
            AppSettingInfo appSettingInfo = this.settingInfo;
            if (appSettingInfo != null) {
                int i2 = appSettingInfo.f17542;
                int i3 = appSettingInfo.f17543;
                int i4 = appSettingInfo.f17554;
                int i5 = appSettingInfo.f17555;
                if (getView() == null || i2 < 0 || (listView = (ListView) getView().findViewById(R.id.list)) == null) {
                    lightningPreferenceFragment = this;
                } else {
                    lightningPreferenceFragment = this;
                    listView.postDelayed(new y81(lightningPreferenceFragment, i2, listView, i3, i4, i5), 250L);
                }
                lightningPreferenceFragment.settingInfo = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
