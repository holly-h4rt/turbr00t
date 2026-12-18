package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.activity.TabsManager;
import acr.browser.lightning.adapters.SearchableAdapter;
import acr.browser.lightning.browser.BrowserView;
import acr.browser.lightning.dialog.BrowserDialog;
import acr.browser.lightning.fragment.BookmarkSettingsFragment;
import acr.browser.lightning.view.PinchWebview;
import android.os.Parcel;
import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.vending.licensing.util.Base64;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.ab2;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.ColorSelection;
import idm.internet.download.manager.CustomColor;
import idm.internet.download.manager.CustomThemePreviewActivity;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class bi1 implements di1, li1, uf, kj0, y1, TabsManager.TabNumberChangedListener, ar1, m01, yk2, f62 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3276;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f3277;

    public /* synthetic */ bi1(Object obj, int i2) {
        this.f3276 = i2;
        this.f3277 = obj;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        xg0 d9Var;
        int i2 = this.f3276;
        Object obj = this.f3277;
        int i3 = 2;
        int i4 = 0;
        if (i2 == 2) {
            int i5 = Archive.f17556;
            d9Var = new d9((Archive) obj, mi1Var, mi1Var, i4);
        } else {
            if (i2 == 3) {
                ((ib) obj).m6095(false);
                return;
            }
            int i6 = 1;
            if (i2 == 4) {
                int i7 = BackupRestoreActivity.f18095;
                ((lf) obj).mo5474(true);
                return;
            }
            if (i2 == 5) {
                PasswordManagerActivity.launch(((we) obj).f15734);
                return;
            }
            if (i2 == 20) {
                ColorSelection colorSelection = (ColorSelection) obj;
                colorSelection.f17596 = false;
                d43.m4566(colorSelection.getApplicationContext()).m7609(colorSelection.f17594 ? "theme_custom_dark_colors" : "theme_custom_light_colors");
                d43.m4567(colorSelection.getApplicationContext()).m7981(colorSelection.f17594);
                k9 k9Var = colorSelection.f17593;
                ArrayList arrayList = (ArrayList) k9Var.f8278;
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    try {
                        CustomColor customColor = (CustomColor) arrayList.get(i8);
                        customColor.f17598 = ((ColorSelection) k9Var.f8277).m10504(((CustomColor) arrayList.get(i8)).f17600, true);
                        customColor.f17604 = false;
                    } catch (Throwable unused) {
                    }
                }
                k9Var.notifyDataSetChanged();
                d43.m4561(colorSelection.getApplicationContext(), true);
                rz0.m9053(colorSelection.getApplicationContext());
                return;
            }
            if (i2 == 21) {
                is isVar = (is) obj;
                String substring = isVar.f7411.substring(2);
                ColorSelection colorSelection2 = isVar.f7412;
                d43.m4566(colorSelection2.getApplicationContext()).m7590(colorSelection2.f17594 ? "theme_custom_dark_colors" : "theme_custom_light_colors", substring);
                d43.m4567(colorSelection2.getApplicationContext()).m7981(colorSelection2.f17594);
                d43.m4567(colorSelection2.getApplicationContext()).m7972(substring, colorSelection2.f17594);
                d43.m4244(colorSelection2.getApplicationContext(), colorSelection2.getString(R.string.import_theme_success), 1);
                colorSelection2.f17593.replace(colorSelection2.m10502());
                colorSelection2.f17596 = true;
                return;
            }
            if (i2 == 24) {
                CustomThemePreviewActivity customThemePreviewActivity = (CustomThemePreviewActivity) obj;
                int i9 = CustomThemePreviewActivity.f17605;
                new w3(customThemePreviewActivity, customThemePreviewActivity, i3).execute();
                return;
            }
            switch (i2) {
                case 12:
                    int i10 = BadFiltersManagement.f17562;
                    d9Var = new w3((BadFiltersManagement) obj, mi1Var, i6);
                    break;
                case 13:
                    ug ugVar = (ug) obj;
                    ugVar.f14647.set(true);
                    try {
                        xm xmVar = (xm) ugVar.f14671.get();
                        if (xmVar != null) {
                            xmVar.cancel();
                        }
                    } catch (Throwable unused2) {
                    }
                    mi1Var.dismiss();
                    return;
                case 14:
                    ((BookmarkSettingsFragment) obj).lambda$showDeleteBookmarksDialog$1(mi1Var, m30Var);
                    return;
                default:
                    switch (i2) {
                        case 16:
                            ((qj) obj).run();
                            return;
                        case 17:
                            ((z4) obj).run();
                            return;
                        case 18:
                            BrowserDialog.lambda$showEditText$6((BrowserDialog.EditorListener) obj, mi1Var, m30Var);
                            return;
                        default:
                            DomainPartLimitActivity domainPartLimitActivity = (DomainPartLimitActivity) obj;
                            int i11 = DomainPartLimitActivity.f17619;
                            try {
                                new d60(domainPartLimitActivity, new l50(8)).execute();
                                return;
                            } catch (Exception e) {
                                d43.m4315(domainPartLimitActivity.getApplicationContext(), e.getMessage(), 1);
                                return;
                            }
                    }
            }
        }
        d9Var.execute();
    }

    @Override // i.y1
    public boolean perform(View view, q1 q1Var) {
        return BottomSheetDragHandleView.m2831((BottomSheetDragHandleView) this.f3277, view);
    }

    @Override // i.f62
    public Object run() {
        ym ymVar = (ym) this.f3277;
        kr2 kr2Var = DownloadService.f17625;
        ymVar.mo5751();
        return Boolean.TRUE;
    }

    @Override // acr.browser.lightning.activity.TabsManager.TabNumberChangedListener
    public void tabNumberChanged(int i2) {
        ((BrowserView) this.f3277).updateTabNumber(i2);
    }

    @Override // i.m01
    /* renamed from: ۦۖ۠ */
    public void mo1158(int i2, int i3, n01 n01Var) {
        int i4 = this.f3276;
        Object obj = this.f3277;
        if (i4 != 25) {
            ((MaterialBetterSpinner) obj).setSelectedIndexAndText(i3);
        } else {
            n01Var.setSelected(!n01Var.isSelected());
            ((SearchableAdapter) obj).notifyItemChanged(i2);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m3791(mc mcVar) {
        cf cfVar = (cf) this.f3277;
        df dfVar = cfVar.f3696;
        MaterialEditText materialEditText = dfVar.f4427;
        int i2 = BackupRestoreActivity.f18095;
        if (materialEditText != null) {
            materialEditText.clearFocus();
            rz0.m9020(materialEditText);
        }
        if (dfVar.f4418) {
            return;
        }
        BackupRestoreActivity backupRestoreActivity = dfVar.O;
        backupRestoreActivity.m10959(true, mcVar.f9549, null, mcVar.f9546, new g4(backupRestoreActivity, dfVar.f4417, mcVar, new bf(cfVar, 0), 3));
    }

    @Override // i.ar1
    /* renamed from: ۦۖۢ */
    public Object mo3545() {
        int i2 = this.f3276;
        Object obj = this.f3277;
        if (i2 != 22) {
            Class cls = (Class) obj;
            try {
                return kx2.f8703.mo5705(cls);
            } catch (Exception e) {
                throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
            }
        }
        Constructor constructor = (Constructor) obj;
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e2) {
            ji jiVar = e42.f4843;
            jk.m6320("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
            return null;
        } catch (InstantiationException e3) {
            throw new RuntimeException(ab2.AnonymousClass0.m("Failed to invoke constructor '", e42.m5074(constructor), "' with no args"), e3);
        } catch (InvocationTargetException e4) {
            jk.m6320("Failed to invoke constructor '" + e42.m5074(constructor) + "' with no args", e4.getCause());
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, i.i12] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m3792(boolean z) {
        MainActivity mainActivity = ((oc1) this.f3277).f10656;
        int i2 = MainActivity.f17890;
        int i3 = 10;
        if (!z) {
            MyAppCompatActivity myAppCompatActivity = d43.f4082;
            if (myAppCompatActivity == null) {
                myAppCompatActivity = mainActivity;
            }
            new ei1(myAppCompatActivity).autoDismiss(false).cancelable(false).content(d43.m4249(d43.m4341(Base64.parse(new String(MyAppCompatActivity.a1()))))).positiveText(d43.m4249(d43.m4341(Base64.parse(new String(MyAppCompatActivity.c1()))))).negativeText(d43.m4249(d43.m4341(Base64.parse(new String(MyAppCompatActivity.d1()))))).onNegative(new oc1(mainActivity, i3)).onPositive(new hb1(9)).dismissListener(new nd1(mainActivity, 2)).show();
            return;
        }
        try {
            ?? obj = new Object();
            obj.f6965 = 0;
            obj.f6962 = 0;
            obj.f6963 = 0;
            obj.f6958 = 0;
            obj.f6967 = mainActivity;
            obj.f6966 = mainActivity.getSharedPreferences("rate_me_maybe", 0);
            obj.f6965 = 10;
            obj.f6962 = 4;
            obj.f6963 = 20;
            obj.f6958 = 7;
            obj.f6961 = mainActivity.getString(R.string.rating_desc);
            obj.f6968 = mainActivity.getString(R.string.rate, mainActivity.getString(R.string.my_app_name));
            obj.f6959 = mainActivity.getString(R.string.sure);
            obj.f6960 = mainActivity.getString(R.string.later);
            obj.f6964 = mainActivity.getString(R.string.never);
            obj.m5972();
        } catch (Exception unused) {
        }
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        ei1 ei1Var = (ei1) this.f3277;
        d43.m4395(ei1Var.context, "&referrer=utm_source%3D" + ei1Var.context.getPackageName() + "%26utm_medium%3D" + ei1Var.context.getPackageName() + "%26utm_campaign%3DDialog");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.uf
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void mo3793(Parcel parcel) {
        int i2;
        int i3 = this.f3276;
        Object obj = this.f3277;
        if (i3 == 7) {
            s80 s80Var = (s80) obj;
            s80Var.f13383.writeToParcel(parcel, 0);
            parcel.writeTypedList(s80Var.f13385);
            return;
        }
        if (i3 == 8) {
            AdblockerListSource adblockerListSource = (AdblockerListSource) obj;
            parcel.writeString(adblockerListSource.getUuid());
            parcel.writeInt(adblockerListSource.isEnabled() ? 1 : 0);
            parcel.writeString(adblockerListSource.getName());
            parcel.writeInt(adblockerListSource.getSourceType());
            parcel.writeString(adblockerListSource.getSourceUrl());
            parcel.writeLong(adblockerListSource.getSourceSize());
            parcel.writeLong(adblockerListSource.getSourceLastModified());
            parcel.writeString(adblockerListSource.getLocalPath(false));
            parcel.writeLong(adblockerListSource.getLocalSize());
            parcel.writeLong(adblockerListSource.getLocalLastUpdated());
            parcel.writeInt(adblockerListSource.getTotalFilterCount());
            parcel.writeString(adblockerListSource.getLastStatusText());
            parcel.writeInt(adblockerListSource.getOrderId());
            i2 = adblockerListSource.isTrusted();
        } else if (i3 == 9) {
            ((WebsiteSettingsInfo) obj).writeToParcel(parcel, 0);
            return;
        } else {
            HostSource hostSource = (HostSource) obj;
            parcel.writeString(hostSource.getUrl());
            i2 = hostSource.isSelection();
        }
        parcel.writeInt(i2);
    }

    @Override // i.yk2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean mo3794(SwipeRefreshLayout swipeRefreshLayout, View view) {
        PinchWebview pinchWebview = (PinchWebview) this.f3277;
        try {
            if (!pinchWebview.isPinching()) {
                if (pinchWebview.getScrollY() <= 0) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    @Override // i.kj0
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean mo3795(lx0 lx0Var) {
        return lx0Var.f9191.getName().startsWith(((vf) this.f3277).f15225);
    }
}
