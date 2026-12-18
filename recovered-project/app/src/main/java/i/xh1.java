package i;

import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.adapters.ActionableAdapter;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import acr.browser.lightning.utils.ProxyChangeEvent;
import acr.browser.lightning.utils.ProxyUtils;
import acr.browser.lightning.view.IDMDownloadListener;
import android.app.Activity;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.google.android.material.chip.Chip;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;
import idm.internet.download.manager.IntegerPair;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class xh1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f16268;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16269;

    public /* synthetic */ xh1(Object obj, int i2) {
        this.f16269 = i2;
        this.f16268 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013c  */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        String str;
        uo1 uo1Var;
        int i2;
        uo1 m9514;
        IntegerPair integerPair;
        int i3;
        int i4;
        IntegerPair integerPair2;
        int i5;
        int i6;
        int i7 = this.f16269;
        Object obj = this.f16268;
        r1 = false;
        boolean z2 = false;
        r1 = false;
        boolean z3 = false;
        switch (i7) {
            case 0:
                mi1 mi1Var = (mi1) obj;
                ei1 ei1Var = mi1Var.f9647;
                int i8 = mi1Var.f9649;
                if (!z) {
                    if (i8 == 0 || i8 != 3) {
                        str = "You can only use clearSelectedIndices() with multi choice list dialogs.";
                    } else {
                        ListAdapter listAdapter = ei1Var.adapter;
                        if (listAdapter != null && (listAdapter instanceof f10)) {
                            ArrayList arrayList = mi1Var.f9650;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            ((f10) ei1Var.adapter).notifyDataSetChanged();
                            if (ei1Var.listCallbackMultiChoice == null) {
                                return;
                            }
                            mi1Var.m7282();
                            return;
                        }
                        str = "You can only use clearSelectedIndices() with the default adapter implementation.";
                    }
                    jk.m6318(str);
                    return;
                }
                if (i8 == 0 || i8 != 3) {
                    str = "You can only use selectAllIndicies() with multi choice list dialogs.";
                } else {
                    ListAdapter listAdapter2 = ei1Var.adapter;
                    if (listAdapter2 != null && (listAdapter2 instanceof f10)) {
                        if (mi1Var.f9650 == null) {
                            mi1Var.f9650 = new ArrayList();
                        }
                        for (int i9 = 0; i9 < ei1Var.adapter.getCount(); i9++) {
                            if (!mi1Var.f9650.contains(Integer.valueOf(i9))) {
                                mi1Var.f9650.add(Integer.valueOf(i9));
                            }
                        }
                        ((f10) ei1Var.adapter).notifyDataSetChanged();
                        if (ei1Var.listCallbackMultiChoice == null) {
                            return;
                        }
                        mi1Var.m7282();
                        return;
                    }
                    str = "You can only use selectAllIndicies() with the default adapter implementation.";
                }
                jk.m6318(str);
                return;
            case 1:
                Chip.m2847((Chip) obj, compoundButton, z);
                return;
            case 2:
                ((ESwitch) obj).setEnabled(z);
                return;
            case 3:
                ((ActionableAdapter) obj).selectAll(z);
                return;
            case 4:
                ((ke) obj).run();
                return;
            case 5:
                IDMDownloadListener.lambda$showAddDialog$14((LinearLayout) obj, compoundButton, z);
                return;
            case 6:
                d43.m4567((Activity) obj).f11053 = z;
                d43.m4566(d43.f4112).m7591("idm_pref_use_phone_storage_for_multi_part_files", z);
                return;
            case 7:
                mg1 mg1Var = (mg1) obj;
                if (mg1Var.getCount() > 0) {
                    for (int i10 = 0; i10 < mg1Var.getCount(); i10++) {
                        lg1 lg1Var = (lg1) mg1Var.getItem(i10);
                        if (lg1Var.f8975) {
                            lg1Var.f8972 = z;
                        }
                    }
                    mg1Var.notifyDataSetChanged();
                    return;
                }
                return;
            case 8:
                jk1 jk1Var = (jk1) obj;
                Iterator<Object> it = jk1Var.getValues().iterator();
                while (it.hasNext()) {
                    ((ck1) it.next()).f3766 = z;
                }
                jk1Var.m6324();
                jk1Var.notifyDataSetChanged();
                return;
            case 9:
                MultiPostSocialMediaDownloadDialog.lambda$showDialog$0((ln1) obj, compoundButton, z);
                return;
            case 10:
                fo1 fo1Var = (fo1) obj;
                int adapterPosition = fo1Var.getAdapterPosition();
                if (adapterPosition < 0) {
                    return;
                }
                uo1Var = (uo1) fo1Var.f5694.f14205.get(adapterPosition);
                if (uo1Var.f14792) {
                    return;
                }
                break;
            case 11:
                ho1 ho1Var = (ho1) obj;
                int adapterPosition2 = ho1Var.getAdapterPosition();
                if (adapterPosition2 < 0) {
                    return;
                }
                uo1Var = (uo1) ho1Var.f6802.f14205.get(adapterPosition2);
                if (uo1Var.f14792) {
                    return;
                }
                break;
            case 12:
                ko1 ko1Var = (ko1) obj;
                int adapterPosition3 = ko1Var.getAdapterPosition();
                if (adapterPosition3 < 0) {
                    return;
                }
                uo1Var = (uo1) ko1Var.f8490.f14205.get(adapterPosition3);
                if (uo1Var.f14792) {
                    return;
                }
                break;
            case 13:
                mo1 mo1Var = (mo1) obj;
                int adapterPosition4 = mo1Var.getAdapterPosition();
                if (adapterPosition4 < 0) {
                    return;
                }
                uo1Var = (uo1) mo1Var.f9737.f14205.get(adapterPosition4);
                if (uo1Var.f14792) {
                    return;
                }
                break;
            case 14:
                no1 no1Var = (no1) obj;
                to1 to1Var = no1Var.f10330;
                int adapterPosition5 = no1Var.getAdapterPosition();
                if (adapterPosition5 >= 0) {
                    uo1 uo1Var2 = (uo1) to1Var.f14205.get(adapterPosition5);
                    if (uo1Var2.f14791) {
                        return;
                    }
                    uo1Var2.f14789 = z;
                    ESwitch eSwitch = (ESwitch) compoundButton;
                    ArrayList arrayList2 = to1Var.f14206;
                    HashMap hashMap = to1Var.f14203;
                    if (!d43.m4749(uo1Var2.f14793)) {
                        d43.m4566(eSwitch.getContext()).m7591(uo1Var2.f14793, uo1Var2.f14789);
                        to1Var.m9370(true);
                    }
                    MainActivity mainActivity = to1Var.f14208;
                    if (mainActivity != null) {
                        if ("idm_pref_smart_download".equals(uo1Var2.f14793)) {
                            if (uo1Var2.f14789) {
                                rz0.m9064(mainActivity);
                                return;
                            }
                            return;
                        }
                        if ("idm_pref_disable_cataloguing".equals(uo1Var2.f14793)) {
                            d43.m4567(mainActivity.getApplicationContext()).f11004 = uo1Var2.f14789;
                            return;
                        }
                        if (!"disable_torrent".equals(uo1Var2.f14793)) {
                            if ("idm_pref_speed_limiter".equals(uo1Var2.f14793)) {
                                ox0 m4567 = d43.m4567(mainActivity.getApplicationContext());
                                boolean z4 = uo1Var2.f14789;
                                m4567.f11057 = z4;
                                to1Var.m9366("idm_pref_speed_limit", z4);
                                if (uo1Var2.f14789 && d43.f4106.get()) {
                                    z3 = true;
                                }
                                to1Var.m9366("idm_pref_up_speed_limit", z3);
                                to1Var.m9366("idm_pref_speed_limiter_cascade", uo1Var2.f14789);
                                return;
                            }
                            if ("idm_pref_proxy".equals(uo1Var2.f14793)) {
                                d43.m4567(mainActivity.getApplicationContext()).m7975(uo1Var2.f14789);
                                ProxyUtils proxyUtils = mainActivity.f17919;
                                if (proxyUtils != null) {
                                    proxyUtils.resetInitialization();
                                }
                                rz0.m9086(mainActivity.getApplicationContext(), new ProxyChangeEvent());
                                return;
                            }
                            if ("folsystm".equals(uo1Var2.f14793)) {
                                to1Var.m9366("idm_pref_theme", !uo1Var2.f14789);
                                if (d43.m4567(mainActivity.getApplicationContext()).m7978(mainActivity.getApplicationContext(), new zf(d43.m4576("idm_pref_theme", "folsystm", d43.m4566(mainActivity.getApplicationContext()).m7603("idm_pref_theme", ""), String.valueOf(uo1Var2.f14789))))) {
                                    rz0.m9053(mainActivity.getApplicationContext());
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (d43.f4101.get()) {
                            d43.m4469(!uo1Var2.f14789);
                            if (uo1Var2.f14789) {
                                IntegerPair integerPair3 = (IntegerPair) hashMap.get("nav_torrent_selection");
                                if (integerPair3 != null && (i6 = integerPair3.f17888) >= 0) {
                                    arrayList2.remove(i6);
                                    to1Var.m9364(to1Var.f14207, true, false);
                                    if ("nav_torrent_selection".equals(mainActivity.f17923.f14204)) {
                                        mainActivity.f17923.f14204 = "nav_all_selection";
                                        mainActivity.m10781("nav_all_selection", 1, false, false);
                                    }
                                    to1Var.notifyDataSetChanged();
                                }
                            } else {
                                String string = mainActivity.getString(R.string.torrents);
                                Collection values = mainActivity.f17892.values();
                                if (values != null) {
                                    if (values.size() != 0) {
                                        Iterator it2 = values.iterator();
                                        i2 = 0;
                                        while (it2.hasNext()) {
                                            if (8 == ((DownloadInfo) it2.next()).getType()) {
                                                i2++;
                                            }
                                        }
                                        m9514 = uo1.m9514("nav_torrent_selection", MainActivity.m10774(i2, string), !mainActivity.isDarkTheme() ? R.drawable.ic_action_torrent_file_format_dark : R.drawable.ic_action_torrent_file_format_light);
                                        m9514.f14796 = d43.m4566(mainActivity.getApplicationContext()).m7605(m9514.f14795, true);
                                        if (!hashMap.containsKey(m9514.f14795) && (integerPair = (IntegerPair) hashMap.get("idm_pref_show_file_types_filter")) != null && (i3 = integerPair.f17888) >= 0 && ((uo1) arrayList2.get(i3)) != null) {
                                            i4 = integerPair.f17888 + 1;
                                            integerPair2 = (IntegerPair) hashMap.get("nav_all_selection");
                                            if (integerPair2 != null && (i5 = integerPair2.f17888) >= 0) {
                                                i4 = i5 + 1;
                                            }
                                            if (i4 < arrayList2.size()) {
                                                arrayList2.add(m9514);
                                            } else {
                                                arrayList2.add(i4, m9514);
                                            }
                                            to1Var.m9364(to1Var.f14207, true, true);
                                        }
                                    }
                                }
                                i2 = 0;
                                m9514 = uo1.m9514("nav_torrent_selection", MainActivity.m10774(i2, string), !mainActivity.isDarkTheme() ? R.drawable.ic_action_torrent_file_format_dark : R.drawable.ic_action_torrent_file_format_light);
                                m9514.f14796 = d43.m4566(mainActivity.getApplicationContext()).m7605(m9514.f14795, true);
                                if (!hashMap.containsKey(m9514.f14795)) {
                                    i4 = integerPair.f17888 + 1;
                                    integerPair2 = (IntegerPair) hashMap.get("nav_all_selection");
                                    if (integerPair2 != null) {
                                        i4 = i5 + 1;
                                    }
                                    if (i4 < arrayList2.size()) {
                                    }
                                    to1Var.m9364(to1Var.f14207, true, true);
                                }
                            }
                            to1Var.m9366("seed_finished_torrent", !uo1Var2.f14789);
                            to1Var.m9366("sequential_download", !uo1Var2.f14789);
                            to1Var.m9366("folder_view_default", !uo1Var2.f14789);
                            if (!uo1Var2.f14789 && d43.m4567(mainActivity.getApplicationContext()).f11057) {
                                z2 = true;
                            }
                            to1Var.m9366("idm_pref_up_speed_limit", z2);
                            mainActivity.m10797(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                oo1 oo1Var = (oo1) obj;
                int adapterPosition6 = oo1Var.getAdapterPosition();
                if (adapterPosition6 < 0) {
                    return;
                }
                uo1Var = (uo1) oo1Var.f10831.f14205.get(adapterPosition6);
                if (uo1Var.f14792) {
                    return;
                }
                break;
            case 16:
                po1 po1Var = (po1) obj;
                int adapterPosition7 = po1Var.getAdapterPosition();
                if (adapterPosition7 < 0) {
                    return;
                }
                uo1Var = (uo1) po1Var.f11770.f14205.get(adapterPosition7);
                if (uo1Var.f14792) {
                    return;
                }
                break;
            case 17:
                compoundButton.post(new j1(2, (w13) obj, z));
                return;
            default:
                ((WebSiteSettingsActivity) obj).lambda$onCreate$1(compoundButton, z);
                return;
        }
        uo1Var.f14796 = z;
        d43.m4566(compoundButton.getContext()).m7591(uo1Var.f14795, z);
    }
}
