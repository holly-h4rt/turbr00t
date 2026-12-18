package i;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.preference.PreferenceFragment;
import android.util.TypedValue;
import android.widget.ListView;
import idm.internet.download.manager.AppSettingInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ee0 extends PreferenceFragment {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public AppSettingInfo f5003;

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        Integer num;
        Activity activity;
        super.onCreate(bundle);
        try {
            Integer m7838 = d43.m4567(getActivity().getApplicationContext()).m7838(null);
            if (m7838 != null) {
                getActivity().getWindow().getDecorView().setBackgroundColor(m7838.intValue());
            }
        } catch (Throwable unused) {
        }
        try {
            if (getArguments() != null) {
                this.f5003 = (AppSettingInfo) getArguments().getParcelable("ext_app_setting");
            }
        } catch (Throwable unused2) {
        }
        try {
            Integer m7872 = d43.m4567(getActivity().getApplicationContext()).m7872(null);
            Integer m7883 = d43.m4567(getActivity().getApplicationContext()).m7883(null);
            Integer m7857 = d43.m4567(getActivity().getApplicationContext()).m7857(null);
            if ((m7883 == null || m7883.intValue() == 0) && m7872 == null) {
                try {
                    TypedValue typedValue = new TypedValue();
                    getActivity().getTheme().resolveAttribute(R.attr.colorPrimaryDark, typedValue, true);
                    num = Integer.valueOf(typedValue.data);
                } catch (Throwable unused3) {
                    num = null;
                }
                int intValue = num.intValue();
                int statusBarColor = getActivity().getWindow().getStatusBarColor();
                if (statusBarColor != 0 || intValue == 0) {
                    intValue = statusBarColor;
                }
                activity = getActivity();
                m7872 = Integer.valueOf(intValue);
            } else {
                if (m7883 != null && m7883.intValue() != 0) {
                    rz0.m9078(getActivity(), null, m7883, m7857, false);
                    return;
                }
                activity = getActivity();
            }
            rz0.m9078(activity, null, m7872, m7857, false);
        } catch (Throwable unused4) {
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        ee0 ee0Var;
        ListView listView;
        super.onResume();
        try {
            AppSettingInfo appSettingInfo = this.f5003;
            if (appSettingInfo != null) {
                int i2 = appSettingInfo.f17542;
                int i3 = appSettingInfo.f17543;
                int i4 = appSettingInfo.f17554;
                int i5 = appSettingInfo.f17555;
                if (getView() == null || i2 < 0 || (listView = (ListView) getView().findViewById(R.id.list)) == null) {
                    ee0Var = this;
                } else {
                    ee0Var = this;
                    listView.postDelayed(new de0(ee0Var, i2, listView, i3, i4, i5), 250L);
                }
                ee0Var.f5003 = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
        } catch (Throwable unused) {
        }
    }
}
