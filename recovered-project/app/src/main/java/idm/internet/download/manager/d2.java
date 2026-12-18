package idm.internet.download.manager;

import android.content.Intent;
import android.text.Html;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.turbr00t.idm.R;
import i.c01;
import i.d43;
import i.ei1;
import i.gp0;
import i.hb1;
import i.li1;
import i.ma1;
import i.o80;
import i.rz0;
import i.xg0;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d2 extends gp0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final SparseArray f18158;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ArrayList f18159;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ArrayList f18160;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f18161;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(MainActivity mainActivity, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f18161 = mainActivity;
        this.f18158 = new SparseArray();
        this.f18159 = new ArrayList();
        this.f18160 = new ArrayList();
    }

    @Override // i.gp0, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
        this.f18158.remove(i2);
        super.destroyItem(viewGroup, i2, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f18159.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i2) {
        return i2 < 0 ? "" : (CharSequence) this.f18159.get(i2);
    }

    @Override // i.gp0, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i2) {
        MainActivity.a aVar = (MainActivity.a) super.instantiateItem(viewGroup, i2);
        this.f18158.put(i2, aVar);
        return aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x036a, code lost:
    
        if (i.d43.m4371(r1.getActivity().getApplicationContext(), r0.toString().trim(), false) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x03e5, code lost:
    
        i.d43.m4315(r1.getActivity(), r1.getString(com.turbr00t.idm.R.string.download_link_not_copied), 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x03d6, code lost:
    
        i.d43.m4244(r1.getActivity(), r1.getString(com.turbr00t.idm.R.string.download_link_copied), 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03d4, code lost:
    
        if (i.d43.m4371(r1.getActivity().getApplicationContext(), r0.toString().trim(), false) != false) goto L120;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v24, types: [i.ji1, java.lang.Object] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10966(MenuItem menuItem) {
        boolean z;
        xg0 j1Var;
        ei1 onPositive;
        ei1 negativeText;
        li1 a1Var;
        CheckBox checkBox;
        CheckBox checkBox2;
        MainActivity mainActivity;
        String[] strArr;
        MainActivity.a m10974 = m10974(this.f18161.f17894.getCurrentItem());
        if (m10974 != null) {
            AtomicBoolean atomicBoolean = m10974.f17956;
            if (m10974.f17957.f18151.size() != 0) {
                if (menuItem.getItemId() == R.id.action_merge_audio_video) {
                    DownloadInfo[] m10819 = m10974.m10819();
                    if (m10819 == null) {
                        return;
                    }
                    DownloadInfo downloadInfo = m10819[0];
                    DownloadInfo downloadInfo2 = m10819[1];
                    onPositive = new ei1(m10974.getActivity()).title(m10974.getString(R.string.av_merge_audio_video)).content(TextUtils.concat(downloadInfo.getName(), "\n", downloadInfo2.getName())).items(m10974.getString(R.string.av_delete_old_links), m10974.getString(R.string.av_delete_old_files)).itemsCallbackMultiChoice(null, new hb1(16)).positiveText(m10974.getString(R.string.action_ok)).negativeText(m10974.getString(R.string.action_cancel)).onPositive(new ma1(m10974, downloadInfo, downloadInfo2, 4));
                } else {
                    if (menuItem.getItemId() != R.id.action_copy_move_rename) {
                        try {
                            if (menuItem.getItemId() == R.id.action_up) {
                                mainActivity = (MainActivity) m10974.getActivity();
                                Iterator it = m10974.f17957.m10962(false).entrySet().iterator();
                                while (it.hasNext()) {
                                    int intValue = ((Integer) ((Map.Entry) it.next()).getKey()).intValue();
                                    if (intValue > 0 && intValue < m10974.f17957.f18152.size()) {
                                        int i2 = intValue - 1;
                                        DownloadInfo downloadInfo3 = (DownloadInfo) m10974.f17957.f18152.get(i2);
                                        if (m10974.f17957.f18151.get(downloadInfo3.getUUID()) == null) {
                                            atomicBoolean.set(true);
                                            mainActivity.f17932.set(true);
                                            m10974.f17957.f18152.set(i2, (DownloadInfo) m10974.f17957.f18152.get(intValue));
                                            m10974.f17957.f18152.set(intValue, downloadInfo3);
                                        }
                                    }
                                }
                            } else {
                                if (menuItem.getItemId() != R.id.action_down) {
                                    if (m10974.f17957.f18151.size() <= 1 && menuItem.getItemId() != R.id.action_redownload) {
                                        if (m10974.m10817((DownloadInfo) m10974.f17957.f18151.values().iterator().next(), menuItem)) {
                                            m10974.m10806(false, true);
                                            return;
                                        }
                                        return;
                                    }
                                    if (menuItem.getItemId() == R.id.action_share) {
                                        try {
                                            c2 c2Var = m10974.f17957;
                                            c2Var.getClass();
                                            ArrayList arrayList = new ArrayList();
                                            for (DownloadInfo downloadInfo4 : c2Var.f18151.values()) {
                                                if (downloadInfo4.isFinished() && !downloadInfo4.isDirIsFolder()) {
                                                    arrayList.add(downloadInfo4);
                                                }
                                            }
                                            if (arrayList.size() > 0) {
                                                d43.m4233(m10974.getActivity().getApplicationContext(), arrayList);
                                            }
                                        } catch (Exception e) {
                                            d43.m4315(m10974.getActivity(), e.getMessage(), 1);
                                        }
                                    } else if (menuItem.getItemId() == R.id.action_copy_url) {
                                        StringBuilder sb = new StringBuilder();
                                        for (DownloadInfo downloadInfo5 : m10974.f17957.f18151.values()) {
                                            if (!downloadInfo5.isSecureUri() && !d43.m4749(downloadInfo5.getUri())) {
                                                if (sb.length() > 0) {
                                                    sb.append("\n");
                                                }
                                                sb.append(downloadInfo5.getUri());
                                            }
                                        }
                                    } else if (menuItem.getItemId() == R.id.action_copy_url_and_file_name) {
                                        StringBuilder sb2 = new StringBuilder();
                                        for (DownloadInfo downloadInfo6 : m10974.f17957.f18151.values()) {
                                            if (!downloadInfo6.isSecureUri() && !d43.m4749(downloadInfo6.getUri())) {
                                                if (sb2.length() > 0) {
                                                    sb2.append("\n");
                                                }
                                                sb2.append(downloadInfo6.getUri());
                                                sb2.append("\t");
                                                sb2.append(downloadInfo6.getName());
                                            }
                                        }
                                    } else if (menuItem.getItemId() == R.id.action_change_settings) {
                                        View inflate = m10974.getActivity().getLayoutInflater().inflate(R.layout.change_settings_dialog, (ViewGroup) null, false);
                                        CheckBox checkBox3 = (CheckBox) inflate.findViewById(R.id.cbWifi);
                                        CheckBox checkBox4 = (CheckBox) inflate.findViewById(R.id.cbRetry);
                                        CheckBox checkBox5 = (CheckBox) inflate.findViewById(R.id.cbProxy);
                                        TextView textView = (TextView) inflate.findViewById(R.id.speedText);
                                        SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.sliderSpeed);
                                        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.upLimitLL);
                                        TextView textView2 = (TextView) inflate.findViewById(R.id.upSpeedText);
                                        SeekBar seekBar2 = (SeekBar) inflate.findViewById(R.id.sliderUpSpeed);
                                        SeekBar seekBar3 = (SeekBar) inflate.findViewById(R.id.sliderThreadNum);
                                        CheckBox checkBox6 = (CheckBox) inflate.findViewById(R.id.cbDisableFileMove);
                                        if (!TextUtils.isEmpty(d43.m4567(m10974.getActivity()).f11188)) {
                                            checkBox6.setVisibility(0);
                                            checkBox6.setChecked(!d43.m4567(m10974.getActivity()).m7948(false));
                                        }
                                        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                                        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
                                        AtomicInteger atomicInteger = new AtomicInteger(0);
                                        checkBox3.setChecked(d43.m4567(m10974.getActivity()).f11001);
                                        checkBox4.setChecked(d43.m4567(m10974.getActivity()).f11024);
                                        checkBox5.setChecked(d43.m4567(m10974.getActivity()).m7973());
                                        try {
                                            for (DownloadInfo downloadInfo7 : m10974.f17957.f18151.values()) {
                                                checkBox = checkBox5;
                                                try {
                                                    if (downloadInfo7.isFinished() || downloadInfo7.isBlob()) {
                                                        checkBox2 = checkBox3;
                                                    } else {
                                                        checkBox2 = checkBox3;
                                                        try {
                                                            if (!downloadInfo7.isMergeStateAny(true, true) && !downloadInfo7.isTorrent() && !downloadInfo7.isDecryptStateAny()) {
                                                                atomicInteger.set(m10974.f17957.m10965(m10974.getActivity()));
                                                                atomicBoolean3.set(true);
                                                                seekBar3.setProgress(atomicInteger.get() - 1);
                                                                TextView textView3 = (TextView) inflate.findViewById(R.id.threadText);
                                                                inflate.findViewById(R.id.threadLL).setVisibility(0);
                                                                textView3.setText(Html.fromHtml(m10974.getString(R.string.no_of_parts, "<b>" + atomicInteger.get() + "</b>")));
                                                                seekBar3.setOnSeekBarChangeListener(new r0(m10974, textView3));
                                                                break;
                                                            }
                                                        } catch (Throwable unused) {
                                                        }
                                                    }
                                                    checkBox3 = checkBox2;
                                                    checkBox5 = checkBox;
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                        } catch (Throwable unused3) {
                                        }
                                        checkBox = checkBox5;
                                        checkBox2 = checkBox3;
                                        try {
                                            seekBar.setOnSeekBarChangeListener(new s0(m10974, textView));
                                        } catch (Throwable unused4) {
                                        }
                                        try {
                                            seekBar2.setOnSeekBarChangeListener(new t0(m10974, textView2));
                                        } catch (Throwable unused5) {
                                        }
                                        seekBar.setProgress(d43.m4602(d43.m4567(m10974.getActivity()).f11086, false));
                                        Iterator it2 = m10974.f17957.f18151.values().iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                break;
                                            }
                                            if (((DownloadInfo) it2.next()).isTorrent()) {
                                                if (d43.f4106.get()) {
                                                    linearLayout.setVisibility(0);
                                                    seekBar2.setProgress(d43.m4602(d43.m4567(m10974.getActivity()).f11083, true));
                                                }
                                            }
                                        }
                                        linearLayout.setVisibility(8);
                                        onPositive = new ei1(m10974.getActivity()).title(m10974.getString(R.string.change_settings) + "!").negativeText(m10974.getString(R.string.action_cancel)).positiveText(m10974.getString(R.string.action_ok)).customView(inflate, true).onPositive(new w0(m10974, atomicBoolean2, checkBox2, checkBox4, checkBox, checkBox6, seekBar3, seekBar, seekBar2, atomicBoolean3, atomicInteger)).dismissListener(new u0(m10974, atomicBoolean2));
                                    } else {
                                        if (menuItem.getItemId() == R.id.action_resume) {
                                            Iterator it3 = m10974.f17957.f18151.values().iterator();
                                            while (true) {
                                                if (!it3.hasNext()) {
                                                    break;
                                                }
                                                DownloadInfo downloadInfo8 = (DownloadInfo) it3.next();
                                                if (!downloadInfo8.isFinished() && !downloadInfo8.isBlob() && !downloadInfo8.isMergeStateAny(true, true) && downloadInfo8.isWifiOnly() && !downloadInfo8.isDecryptStateAny()) {
                                                    if (!d43.m4288(m10974.getActivity().getApplicationContext())) {
                                                        negativeText = new ei1(m10974.getActivity()).title(m10974.getString(R.string.wifi_not_connected) + "!").content(m10974.getString(R.string.wifi_only_warning)).neutralText(m10974.getString(R.string.action_cancel)).positiveText(m10974.getString(R.string.action_yes)).negativeText(m10974.getString(R.string.action_no)).onNegative(new y0(m10974));
                                                        a1Var = new x0(m10974);
                                                    }
                                                }
                                            }
                                            j1Var = new n0(m10974, m10974.getActivity(), false);
                                            j1Var.execute();
                                            return;
                                        }
                                        if (menuItem.getItemId() == R.id.action_redownload) {
                                            negativeText = new ei1(m10974.getActivity()).canceledOnTouchOutside(false).title(m10974.getString(R.string.confirm)).content(m10974.getString(R.string.q_redownload_selected_files)).positiveText(m10974.getString(R.string.action_yes)).negativeText(m10974.getString(R.string.action_no));
                                            a1Var = new a1(m10974);
                                            onPositive = negativeText.onPositive(a1Var);
                                        } else {
                                            if (menuItem.getItemId() != R.id.action_remove) {
                                                if (menuItem.getItemId() == R.id.action_seed) {
                                                    j1Var = new f1(m10974, m10974.getActivity());
                                                } else if (menuItem.getItemId() == R.id.action_force_recheck) {
                                                    j1Var = new g1(m10974, m10974.getActivity());
                                                } else if (menuItem.getItemId() == R.id.action_force_start) {
                                                    j1Var = new h1(m10974, m10974.getActivity());
                                                } else if (menuItem.getItemId() == R.id.action_add_scheduler) {
                                                    j1Var = new i1(m10974, m10974.getActivity());
                                                } else {
                                                    if (menuItem.getItemId() != R.id.action_remove_scheduler) {
                                                        if (menuItem.getItemId() != R.id.action_refresh_browser) {
                                                            if (menuItem.getItemId() == R.id.action_update_decryption_key) {
                                                                new y(m10974, (c01) m10974.getActivity(), m10974.f17957.f18151.values()).execute();
                                                                return;
                                                            }
                                                            return;
                                                        } else {
                                                            try {
                                                                m10974.getActivity().startActivityForResult(new Intent(m10974.getActivity().getApplicationContext(), (Class<?>) rz0.m8960(m10974.getActivity(), false)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(131072).putExtra("extra_download_info_list", m10974.f17957.m10961()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor);
                                                                z = true;
                                                            } finally {
                                                                try {
                                                                    try {
                                                                        m10974.m10806(false, z);
                                                                        return;
                                                                    } catch (Throwable th) {
                                                                    }
                                                                } catch (Throwable th2) {
                                                                }
                                                            }
                                                            m10974.m10806(false, z);
                                                            return;
                                                        }
                                                    }
                                                    j1Var = new j1(m10974, m10974.getActivity());
                                                }
                                                j1Var.execute();
                                                return;
                                            }
                                            ArrayList arrayList2 = new ArrayList(m10974.f17957.f18151.values());
                                            onPositive = new ei1(m10974.getActivity()).title(m10974.getString(R.string.confirm)).items(m10974.getString(R.string.delete_file_from_storage)).itemsCallbackMultiChoice(null, new Object()).content(d43.m4451(m10974.getActivity(), R.string.delete_selected_x_download, String.valueOf(arrayList2.size()), m10974.getString(R.string.my_app_name))).positiveText(m10974.getString(R.string.action_delete)).negativeText(m10974.getString(R.string.action_no)).onPositive(new d1(m10974, arrayList2));
                                        }
                                    }
                                    m10974.m10806(false, true);
                                    return;
                                }
                                mainActivity = (MainActivity) m10974.getActivity();
                                Iterator it4 = m10974.f17957.m10962(true).entrySet().iterator();
                                while (it4.hasNext()) {
                                    int intValue2 = ((Integer) ((Map.Entry) it4.next()).getKey()).intValue();
                                    if (intValue2 >= 0 && intValue2 < m10974.f17957.f18152.size() - 1) {
                                        int i3 = intValue2 + 1;
                                        DownloadInfo downloadInfo9 = (DownloadInfo) m10974.f17957.f18152.get(i3);
                                        if (m10974.f17957.f18151.get(downloadInfo9.getUUID()) == null) {
                                            atomicBoolean.set(true);
                                            mainActivity.f17932.set(true);
                                            m10974.f17957.f18152.set(i3, (DownloadInfo) m10974.f17957.f18152.get(intValue2));
                                            m10974.f17957.f18152.set(intValue2, downloadInfo9);
                                        }
                                    }
                                }
                            }
                            m10974.m10808(mainActivity, true);
                            m10974.f17957.notifyDataSetChanged();
                            return;
                        } catch (Exception unused6) {
                            return;
                        }
                    }
                    DownloadInfo downloadInfo10 = (DownloadInfo) m10974.f17957.f18151.values().iterator().next();
                    if (m10974.f17957.f18151.size() == 1 && !downloadInfo10.isMovingOrDecryptingAny() && !downloadInfo10.isTorrent() && !downloadInfo10.isFinished()) {
                        m10974.m10805(downloadInfo10);
                        return;
                    }
                    ei1 negativeText2 = new ei1(m10974.getActivity()).canceledOnTouchOutside(false).title(m10974.getString(R.string.action) + "!").negativeText(m10974.getString(R.string.action_cancel));
                    if (m10974.f17957.f18151.size() <= 1) {
                        Iterator it5 = m10974.f17957.f18151.values().iterator();
                        while (it5.hasNext()) {
                            if (!((DownloadInfo) it5.next()).isTorrent()) {
                            }
                        }
                        strArr = new String[]{m10974.getString(R.string.copy_files), m10974.getString(R.string.move_files), m10974.getString(R.string.rename_file)};
                        onPositive = negativeText2.items(strArr).content(d43.m4327(m10974.getString(R.string.note_existing_files_will_be_overwritten))).itemsCallback(new q0(m10974, downloadInfo10));
                    }
                    strArr = new String[]{m10974.getString(R.string.copy_files), m10974.getString(R.string.move_files)};
                    onPositive = negativeText2.items(strArr).content(d43.m4327(m10974.getString(R.string.note_existing_files_will_be_overwritten))).itemsCallback(new q0(m10974, downloadInfo10));
                }
                onPositive.show();
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m10967() {
        RecyclerView recyclerView;
        AtomicBoolean atomicBoolean = this.f18161.f17942;
        try {
            if (atomicBoolean.get()) {
                atomicBoolean.set(false);
                for (int i2 = 0; i2 < this.f18159.size(); i2++) {
                    MainActivity.a m10974 = m10974(i2);
                    if (m10974 != null && m10974.f17957 != null && (recyclerView = m10974.f17949) != null && recyclerView.getLayoutManager() != null) {
                        m10974.f17949.getRecycledViewPool().m7459();
                        m10974.f17957.notifyDataSetChanged();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String m10968(int i2) {
        return (String) this.f18160.get(i2);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m10969() {
        SwipeRefreshLayout swipeRefreshLayout;
        boolean z = false;
        for (int i2 = 0; i2 < this.f18159.size() && !z; i2++) {
            try {
                MainActivity.a m10974 = m10974(i2);
                if (m10974 != null) {
                    try {
                        SwipeRefreshLayout swipeRefreshLayout2 = m10974.f17955;
                        if (swipeRefreshLayout2 != null) {
                            z = swipeRefreshLayout2.f1568;
                        }
                    } catch (Throwable unused) {
                    }
                    z = false;
                }
            } catch (Throwable unused2) {
                return;
            }
        }
        MainActivity.a m109742 = m10974(this.f18161.f17894.getCurrentItem());
        if (m109742 == null || (swipeRefreshLayout = m109742.f17955) == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(z);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m10970(boolean z) {
        for (int i2 = 0; i2 < this.f18159.size(); i2++) {
            try {
                MainActivity.a m10974 = m10974(i2);
                if (m10974 != null) {
                    m10974.m10813(z);
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m10971(int i2, int i3, int i4, String str, boolean z, boolean z2) {
        int i5;
        int i6;
        int i7;
        String str2;
        boolean z3;
        boolean z4;
        ArrayList arrayList = this.f18159;
        try {
            if (i2 < 0 || i2 > 4) {
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    MainActivity.a m10974 = m10974(i8);
                    if (m10974 != null) {
                        i5 = i3;
                        m10974.m10810(m10973(m10968(i8), false), i5, i4, str, z, z2);
                    } else {
                        i5 = i3;
                    }
                    i8++;
                    i3 = i5;
                }
                return;
            }
            int i9 = 0;
            while (i9 < arrayList.size()) {
                MainActivity.a m109742 = m10974(i9);
                if (m109742 != null) {
                    i6 = i2;
                    i7 = i4;
                    str2 = str;
                    z3 = z;
                    z4 = z2;
                    m109742.m10818(m10973(m10968(i9), false), i6, i7, str2, z3, z4);
                } else {
                    i6 = i2;
                    i7 = i4;
                    str2 = str;
                    z3 = z;
                    z4 = z2;
                }
                i9++;
                i2 = i6;
                i4 = i7;
                str = str2;
                z = z3;
                z2 = z4;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10972(int i2, int i3, int i4, String str, boolean z) {
        try {
            int currentItem = this.f18161.f17894.getCurrentItem();
            if (i2 < 0 || i2 > 4) {
                MainActivity.a m10974 = m10974(currentItem);
                if (m10974 != null) {
                    m10974.m10810(m10973(m10968(currentItem), false), i3, i4, str, z, false);
                }
            } else {
                MainActivity.a m109742 = m10974(currentItem);
                if (m109742 != null) {
                    m109742.m10818(m10973(m10968(currentItem), false), i2, i4, str, z, false);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList m10973(String str, boolean z) {
        if (TextUtils.isEmpty(str) || str.equals(HomeTabInfo.SCHEDULER_FRAG_POS)) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList();
        for (DownloadInfo downloadInfo : this.f18161.f17892.values()) {
            if (str.equals(HomeTabInfo.ALL_FRAG_POS) || ((str.equals(HomeTabInfo.DOWNLOADING_FRAG_POS) && !downloadInfo.isFinished() && !downloadInfo.isError()) || ((str.equals(HomeTabInfo.ACTIVE_FRAG_POS) && downloadInfo.isInProgressTorrent()) || ((str.equals(HomeTabInfo.INACTIVE_FRAG_POS) && !downloadInfo.isFinished() && !downloadInfo.isError() && !downloadInfo.isInProgressTorrent()) || ((str.equals(HomeTabInfo.FINISHED_FRAG_POS) && downloadInfo.isFinished()) || ((str.equals(HomeTabInfo.UNFINISHED_FRAG_POS) && !downloadInfo.isFinished()) || ((str.equals(HomeTabInfo.STARTED_FRAG_POS) && !downloadInfo.isFinished() && downloadInfo.getFinished() > 0) || ((str.equals(HomeTabInfo.ERROR_FRAG_POS) && downloadInfo.isError()) || ((str.equals(HomeTabInfo.SCHEDULED_FILES_FRAG_POS) && downloadInfo.isScheduled() && downloadInfo.isSchedulable(this.f18161.getApplicationContext())) || (str.equals(HomeTabInfo.MISSING_FILES_FRAG_POS) && downloadInfo.isMissing())))))))))) {
                arrayList.add(downloadInfo);
            }
        }
        if (!z) {
            return arrayList;
        }
        try {
            Collections.sort(arrayList, new o80(this.f18161.f17907, 0));
            return arrayList;
        } catch (Throwable unused) {
            return arrayList;
        }
    }

    @Override // i.gp0
    /* renamed from: ۦۖ۫ */
    public final Fragment mo5683(int i2) {
        return i2 < 0 ? new Fragment() : (Fragment) this.f18158.get(i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final MainActivity.a m10974(int i2) {
        return (MainActivity.a) this.f18158.get(i2);
    }
}
