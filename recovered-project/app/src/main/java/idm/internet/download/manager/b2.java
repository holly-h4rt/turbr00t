package idm.internet.download.manager;

import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.Resume;
import com.turbr00t.idm.R;
import i.c4;
import i.d43;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.TorrentDetails;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b2 extends androidx.recyclerview.widget.y {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final TextView f18075;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final TextView f18076;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ImageView f18077;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ProgressView f18078;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ImageView f18079;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final TextView f18080;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final MyTextView f18081;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ImageView f18082;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ c2 f18083;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(1:5)(1:6))|7|(1:9)|10|(1:12)(5:(3:24|(1:26)(1:28)|27)|14|15|16|17)|13|14|15|16|17) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b2(c2 c2Var, View view) {
        super(view);
        int color;
        this.f18083 = c2Var;
        MainActivity.a aVar = c2Var.f18153;
        boolean z = c2Var.f18154;
        int i2 = d43.m4567(aVar.getActivity()).f11140;
        ProgressView progressView = (ProgressView) view.findViewById(R.id.progressView);
        this.f18078 = progressView;
        final int i3 = 1;
        progressView.setRespectGlobalCustomProgressHeightSettings(true);
        if (i2 > 0) {
            if (d43.m4567(aVar.getActivity()).f11197) {
                progressView.setPadding(progressView.getLeft(), d43.m4383(aVar.getActivity(), 5) + progressView.getTop(), progressView.getRight(), d43.m4383(aVar.getActivity(), 5) + progressView.getBottom() + i2);
            } else {
                progressView.setPadding(progressView.getLeft(), d43.m4383(aVar.getActivity(), 5) + progressView.getTop() + i2, progressView.getRight(), d43.m4383(aVar.getActivity(), 8) + progressView.getBottom());
            }
        }
        Integer m7882 = d43.m4567(aVar.getActivity()).m7882(null);
        Integer m7885 = d43.m4567(aVar.getActivity()).m7885(null);
        if (m7882 != null) {
            int intValue = m7882.intValue();
            progressView.f17979 = intValue;
            progressView.setProgressColor(intValue);
        }
        MyTextView myTextView = (MyTextView) view.findViewById(R.id.name);
        this.f18081 = myTextView;
        this.f18079 = (ImageView) view.findViewById(R.id.icon);
        this.f18077 = (ImageView) view.findViewById(R.id.action);
        this.f18082 = (ImageView) view.findViewById(R.id.more);
        TextView textView = (TextView) view.findViewById(R.id.sizeInfo);
        this.f18080 = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.status);
        this.f18075 = textView2;
        TextView textView3 = (TextView) view.findViewById(R.id.eta);
        this.f18076 = textView3;
        if (m7885 == null) {
            if (z || d43.m4567(aVar.getActivity()).m7879(null) != null) {
                color = aVar.getResources().getColor(z ? R.color.ddd : R.color.de000000);
                myTextView.setTextColor(color);
                textView.setTextColor(color);
                textView2.setTextColor(color);
            }
            int i4 = Resources.getSystem().getDisplayMetrics().widthPixels;
            textView.setMaxWidth((int) Math.max(textView.getMaxWidth(), i4 / 2.8d));
            textView3.setMaxWidth(Math.max(textView3.getMaxWidth(), i4 / 4));
            final int i5 = 0;
            this.f18079.setOnClickListener(new View.OnClickListener(this) { // from class: i.hg1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ idm.internet.download.manager.b2 f6641;

                {
                    this.f6641 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:122:0x05b9  */
                /* JADX WARN: Removed duplicated region for block: B:135:0x05f9  */
                /* JADX WARN: Removed duplicated region for block: B:138:0x061e  */
                /* JADX WARN: Removed duplicated region for block: B:141:0x0698  */
                /* JADX WARN: Removed duplicated region for block: B:165:0x0543  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view2) {
                    MenuItem findItem;
                    MenuItem findItem2;
                    ei1 onNegative;
                    ei1 negativeText;
                    li1 a2Var;
                    int i6 = i5;
                    idm.internet.download.manager.b2 b2Var = this.f6641;
                    int i7 = 1;
                    if (i6 == 0) {
                        idm.internet.download.manager.c2 c2Var2 = b2Var.f18083;
                        LinkedHashMap linkedHashMap = c2Var2.f18151;
                        int adapterPosition = b2Var.getAdapterPosition();
                        if (adapterPosition != -1) {
                            ArrayList arrayList = c2Var2.f18152;
                            MainActivity.a aVar2 = c2Var2.f18153;
                            if (adapterPosition < arrayList.size()) {
                                DownloadInfo m10963 = c2Var2.m10963(adapterPosition);
                                if (!d43.m4567(aVar2.getActivity()).f11314) {
                                    if (m10963.getExpandDetails() == 0) {
                                        m10963.setExpandDetails(1);
                                    } else {
                                        m10963.setExpandDetails(m10963.getExpandDetails() != 1 ? !d43.m4567(aVar2.getActivity()).f11275 ? 1 : 0 : 0);
                                    }
                                    c2Var2.notifyItemChanged(adapterPosition);
                                    return;
                                }
                                if (m10963.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (m10963.isInProgress()) {
                                    aVar2.m10812(m10963, false);
                                    return;
                                }
                                if (linkedHashMap.get(m10963.getUUID()) != null) {
                                    linkedHashMap.remove(m10963.getUUID());
                                } else {
                                    linkedHashMap.put(m10963.getUUID(), m10963);
                                }
                                c2Var2.notifyItemChanged(adapterPosition);
                                aVar2.m10806(true, false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i6 == 1) {
                        idm.internet.download.manager.c2 c2Var3 = b2Var.f18083;
                        int adapterPosition2 = b2Var.getAdapterPosition();
                        if (adapterPosition2 != -1) {
                            ArrayList arrayList2 = c2Var3.f18152;
                            MainActivity.a aVar3 = c2Var3.f18153;
                            if (adapterPosition2 < arrayList2.size()) {
                                DownloadInfo m109632 = c2Var3.m10963(adapterPosition2);
                                if (m109632.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (!m109632.isInProgress()) {
                                    aVar3.m10814(m109632, false);
                                    return;
                                } else if (m109632.isTorrent() || m109632.getResume() != Resume.NO) {
                                    DownloadService.m10556(aVar3.getActivity().getApplicationContext(), m109632);
                                    return;
                                } else {
                                    new ei1(aVar3.getActivity()).title(aVar3.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar3.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109632, 5)).content(aVar3.getString(R.string.warn_resume_not_supported)).positiveText(aVar3.getString(R.string.action_yes)).negativeText(aVar3.getString(R.string.action_no)).onPositive(new ig1(b2Var, m109632, 6)).show();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    int i8 = 2;
                    if (i6 != 2) {
                        idm.internet.download.manager.c2 c2Var4 = b2Var.f18083;
                        LinkedHashMap linkedHashMap2 = c2Var4.f18151;
                        int adapterPosition3 = b2Var.getAdapterPosition();
                        if (adapterPosition3 != -1) {
                            ArrayList arrayList3 = c2Var4.f18152;
                            MainActivity.a aVar4 = c2Var4.f18153;
                            if (adapterPosition3 < arrayList3.size()) {
                                DownloadInfo m109633 = c2Var4.m10963(adapterPosition3);
                                try {
                                    if (m109633.isTorrent() && linkedHashMap2.size() <= 0 && d43.f4106.get()) {
                                        aVar4.getActivity().startActivityForResult(new Intent(aVar4.getActivity().getApplicationContext(), (Class<?>) TorrentDetails.class).putExtra("extra_title", m109633.getName()).putExtra("extra_download_info_uuid", m109633.getUUID()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor);
                                        return;
                                    }
                                    if (m109633.isPausingOrCancelingOrMergingOrMoving()) {
                                        return;
                                    }
                                    if (m109633.isInProgress()) {
                                        aVar4.m10812(m109633, false);
                                        return;
                                    }
                                    if (linkedHashMap2.size() > 0) {
                                        if (linkedHashMap2.get(m109633.getUUID()) != null) {
                                            linkedHashMap2.remove(m109633.getUUID());
                                        } else {
                                            linkedHashMap2.put(m109633.getUUID(), m109633);
                                        }
                                        c2Var4.notifyItemChanged(adapterPosition3);
                                        aVar4.m10806(true, false);
                                        return;
                                    }
                                    aVar4.m10806(false, false);
                                    if (m109633.isDecryptStateAny()) {
                                        negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 9)).content(aVar4.getString(R.string.decrypt_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                        a2Var = new idm.internet.download.manager.y1(b2Var, m109633);
                                    } else {
                                        if (!m109633.isMergeStateAny(true, true)) {
                                            if (m109633.isFinished()) {
                                                d43.m4297(aVar4.getActivity(), m109633);
                                                return;
                                            }
                                            if (m109633.isBlob()) {
                                                return;
                                            }
                                            String str = null;
                                            if (m109633.isSecureUri() || m109633.isAudioVideo() || !(m109633.hasValidReferer() || m109633.getState() == 117 || m109633.getState() == 127)) {
                                                ei1 positiveText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, i7)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                                if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                    str = aVar4.getString(R.string.redownload);
                                                }
                                                onNegative = positiveText.negativeText(str).neutralText(R.string.action_cancel).onPositive(new ig1(b2Var, m109633, i8)).onNegative(new ig1(b2Var, m109633, 3));
                                            } else {
                                                ei1 positiveText2 = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 11)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                                if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                    str = aVar4.getString(R.string.redownload);
                                                }
                                                onNegative = positiveText2.negativeText(str).neutralText(aVar4.getString(R.string.open_browser)).onPositive(new ig1(b2Var, m109633, 12)).onNegative(new ig1(b2Var, m109633, 13)).onNeutral(new ig1(b2Var, m109633, r4));
                                            }
                                            onNegative.show();
                                            return;
                                        }
                                        negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 10)).content(aVar4.getString(R.string.merge_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                        a2Var = new idm.internet.download.manager.a2(b2Var, m109633);
                                    }
                                    onNegative = negativeText.onPositive(a2Var);
                                    onNegative.show();
                                    return;
                                } catch (Exception e) {
                                    d43.m4315(aVar4.getActivity(), e.getMessage(), 1);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    idm.internet.download.manager.c2 c2Var5 = b2Var.f18083;
                    int adapterPosition4 = b2Var.getAdapterPosition();
                    if (adapterPosition4 != -1) {
                        ArrayList arrayList4 = c2Var5.f18152;
                        MainActivity.a aVar5 = c2Var5.f18153;
                        if (adapterPosition4 < arrayList4.size()) {
                            DownloadInfo m109634 = c2Var5.m10963(adapterPosition4);
                            if (c2Var5.f18151.get(m109634.getUUID()) == null) {
                                PopupMenu popupMenu = new PopupMenu(aVar5.getActivity(), view2);
                                aVar5.getActivity().getMenuInflater().inflate(R.menu.menu_download_row, popupMenu.getMenu());
                                if (m109634.isTorrent() && d43.f4106.get()) {
                                    popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_force_recheck).setVisible(true);
                                    if (m109634.isFinished()) {
                                        popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                        popupMenu.getMenu().findItem(R.id.action_seed).setVisible(d43.m4567(aVar5.getActivity()).f11075);
                                    } else {
                                        popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                    findItem = popupMenu.getMenu().findItem(R.id.action_refresh_browser);
                                } else {
                                    popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(false);
                                    if (!m109634.isFinished()) {
                                        if (m109634.isMega()) {
                                            String m7889 = d43.m4567(aVar5.getActivity()).m7889();
                                            if (TextUtils.isEmpty(m7889)) {
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_register), R.string.create_x_account, "Mega");
                                            } else if ("E".equals(m7889)) {
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                            }
                                        }
                                        if (!m109634.isDecryptStateAny()) {
                                            if (!m109634.isMergeStateAny(true, true)) {
                                                if (m109634.isForceMergeAllowed()) {
                                                    popupMenu.getMenu().findItem(R.id.action_force_merge).setVisible(true);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                                if (!m109634.isBlob() && !m109634.isM3u8()) {
                                                    popupMenu.getMenu().findItem(R.id.action_export_download).setVisible(true);
                                                }
                                                if (m109634.getFinished() <= 0) {
                                                    popupMenu.getMenu().findItem(R.id.action_resume).setTitle(aVar5.getString(R.string.start));
                                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible((m109634.isSecureUri() || m109634.isMega() || m109634.isAudioVideo()) ? false : true);
                                                if (!m109634.isMovingOrDecryptingAny()) {
                                                    MenuItem findItem3 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                    findItem3.setTitle(R.string.rename_file);
                                                    findItem3.setVisible(true);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                                if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                                }
                                                if (m109634.isBlob()) {
                                                }
                                                if (!m109634.isSplitFileType()) {
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                                popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                                popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                                popupMenu.show();
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_merge).setVisible(true);
                                            if (m109634.isMergeInitialState() && m109634.isNotDownloadingOnPhoneStorage(aVar5.getActivity())) {
                                                findItem2 = popupMenu.getMenu().findItem(R.id.action_merge_phone_storage);
                                                findItem2.setTitle(d43.m4451(aVar5.getActivity(), R.string.merge_file_on_x, aVar5.getString(R.string.phone_storage)));
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                            if (!m109634.isMovingOrDecryptingAny() && !m109634.isTorrent()) {
                                                MenuItem findItem32 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                findItem32.setTitle(R.string.rename_file);
                                                findItem32.setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                                popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(!m109634.isScheduled());
                                                popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(m109634.isScheduled());
                                            }
                                            if (m109634.isBlob()) {
                                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(false);
                                            }
                                            if (!m109634.isSplitFileType() || m109634.isMpd()) {
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                            popupMenu.show();
                                        }
                                        findItem2 = popupMenu.getMenu().findItem(R.id.action_decrypt);
                                        findItem2.setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                        if (!m109634.isMovingOrDecryptingAny()) {
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                        if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                        }
                                        if (m109634.isBlob()) {
                                        }
                                        if (!m109634.isSplitFileType()) {
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                        popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                        popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                        popupMenu.show();
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                    findItem = popupMenu.getMenu().findItem(R.id.action_resume);
                                }
                                findItem.setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                }
                                if (m109634.isBlob()) {
                                }
                                if (!m109634.isSplitFileType()) {
                                }
                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                popupMenu.show();
                            }
                        }
                    }
                }
            });
            this.f18077.setOnClickListener(new View.OnClickListener(this) { // from class: i.hg1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ idm.internet.download.manager.b2 f6641;

                {
                    this.f6641 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:122:0x05b9  */
                /* JADX WARN: Removed duplicated region for block: B:135:0x05f9  */
                /* JADX WARN: Removed duplicated region for block: B:138:0x061e  */
                /* JADX WARN: Removed duplicated region for block: B:141:0x0698  */
                /* JADX WARN: Removed duplicated region for block: B:165:0x0543  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view2) {
                    MenuItem findItem;
                    MenuItem findItem2;
                    ei1 onNegative;
                    ei1 negativeText;
                    li1 a2Var;
                    int i6 = i3;
                    idm.internet.download.manager.b2 b2Var = this.f6641;
                    int i7 = 1;
                    if (i6 == 0) {
                        idm.internet.download.manager.c2 c2Var2 = b2Var.f18083;
                        LinkedHashMap linkedHashMap = c2Var2.f18151;
                        int adapterPosition = b2Var.getAdapterPosition();
                        if (adapterPosition != -1) {
                            ArrayList arrayList = c2Var2.f18152;
                            MainActivity.a aVar2 = c2Var2.f18153;
                            if (adapterPosition < arrayList.size()) {
                                DownloadInfo m10963 = c2Var2.m10963(adapterPosition);
                                if (!d43.m4567(aVar2.getActivity()).f11314) {
                                    if (m10963.getExpandDetails() == 0) {
                                        m10963.setExpandDetails(1);
                                    } else {
                                        m10963.setExpandDetails(m10963.getExpandDetails() != 1 ? !d43.m4567(aVar2.getActivity()).f11275 ? 1 : 0 : 0);
                                    }
                                    c2Var2.notifyItemChanged(adapterPosition);
                                    return;
                                }
                                if (m10963.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (m10963.isInProgress()) {
                                    aVar2.m10812(m10963, false);
                                    return;
                                }
                                if (linkedHashMap.get(m10963.getUUID()) != null) {
                                    linkedHashMap.remove(m10963.getUUID());
                                } else {
                                    linkedHashMap.put(m10963.getUUID(), m10963);
                                }
                                c2Var2.notifyItemChanged(adapterPosition);
                                aVar2.m10806(true, false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i6 == 1) {
                        idm.internet.download.manager.c2 c2Var3 = b2Var.f18083;
                        int adapterPosition2 = b2Var.getAdapterPosition();
                        if (adapterPosition2 != -1) {
                            ArrayList arrayList2 = c2Var3.f18152;
                            MainActivity.a aVar3 = c2Var3.f18153;
                            if (adapterPosition2 < arrayList2.size()) {
                                DownloadInfo m109632 = c2Var3.m10963(adapterPosition2);
                                if (m109632.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (!m109632.isInProgress()) {
                                    aVar3.m10814(m109632, false);
                                    return;
                                } else if (m109632.isTorrent() || m109632.getResume() != Resume.NO) {
                                    DownloadService.m10556(aVar3.getActivity().getApplicationContext(), m109632);
                                    return;
                                } else {
                                    new ei1(aVar3.getActivity()).title(aVar3.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar3.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109632, 5)).content(aVar3.getString(R.string.warn_resume_not_supported)).positiveText(aVar3.getString(R.string.action_yes)).negativeText(aVar3.getString(R.string.action_no)).onPositive(new ig1(b2Var, m109632, 6)).show();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    int i8 = 2;
                    if (i6 != 2) {
                        idm.internet.download.manager.c2 c2Var4 = b2Var.f18083;
                        LinkedHashMap linkedHashMap2 = c2Var4.f18151;
                        int adapterPosition3 = b2Var.getAdapterPosition();
                        if (adapterPosition3 != -1) {
                            ArrayList arrayList3 = c2Var4.f18152;
                            MainActivity.a aVar4 = c2Var4.f18153;
                            if (adapterPosition3 < arrayList3.size()) {
                                DownloadInfo m109633 = c2Var4.m10963(adapterPosition3);
                                try {
                                    if (m109633.isTorrent() && linkedHashMap2.size() <= 0 && d43.f4106.get()) {
                                        aVar4.getActivity().startActivityForResult(new Intent(aVar4.getActivity().getApplicationContext(), (Class<?>) TorrentDetails.class).putExtra("extra_title", m109633.getName()).putExtra("extra_download_info_uuid", m109633.getUUID()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor);
                                        return;
                                    }
                                    if (m109633.isPausingOrCancelingOrMergingOrMoving()) {
                                        return;
                                    }
                                    if (m109633.isInProgress()) {
                                        aVar4.m10812(m109633, false);
                                        return;
                                    }
                                    if (linkedHashMap2.size() > 0) {
                                        if (linkedHashMap2.get(m109633.getUUID()) != null) {
                                            linkedHashMap2.remove(m109633.getUUID());
                                        } else {
                                            linkedHashMap2.put(m109633.getUUID(), m109633);
                                        }
                                        c2Var4.notifyItemChanged(adapterPosition3);
                                        aVar4.m10806(true, false);
                                        return;
                                    }
                                    aVar4.m10806(false, false);
                                    if (m109633.isDecryptStateAny()) {
                                        negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 9)).content(aVar4.getString(R.string.decrypt_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                        a2Var = new idm.internet.download.manager.y1(b2Var, m109633);
                                    } else {
                                        if (!m109633.isMergeStateAny(true, true)) {
                                            if (m109633.isFinished()) {
                                                d43.m4297(aVar4.getActivity(), m109633);
                                                return;
                                            }
                                            if (m109633.isBlob()) {
                                                return;
                                            }
                                            String str = null;
                                            if (m109633.isSecureUri() || m109633.isAudioVideo() || !(m109633.hasValidReferer() || m109633.getState() == 117 || m109633.getState() == 127)) {
                                                ei1 positiveText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, i7)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                                if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                    str = aVar4.getString(R.string.redownload);
                                                }
                                                onNegative = positiveText.negativeText(str).neutralText(R.string.action_cancel).onPositive(new ig1(b2Var, m109633, i8)).onNegative(new ig1(b2Var, m109633, 3));
                                            } else {
                                                ei1 positiveText2 = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 11)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                                if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                    str = aVar4.getString(R.string.redownload);
                                                }
                                                onNegative = positiveText2.negativeText(str).neutralText(aVar4.getString(R.string.open_browser)).onPositive(new ig1(b2Var, m109633, 12)).onNegative(new ig1(b2Var, m109633, 13)).onNeutral(new ig1(b2Var, m109633, r4));
                                            }
                                            onNegative.show();
                                            return;
                                        }
                                        negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 10)).content(aVar4.getString(R.string.merge_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                        a2Var = new idm.internet.download.manager.a2(b2Var, m109633);
                                    }
                                    onNegative = negativeText.onPositive(a2Var);
                                    onNegative.show();
                                    return;
                                } catch (Exception e) {
                                    d43.m4315(aVar4.getActivity(), e.getMessage(), 1);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    idm.internet.download.manager.c2 c2Var5 = b2Var.f18083;
                    int adapterPosition4 = b2Var.getAdapterPosition();
                    if (adapterPosition4 != -1) {
                        ArrayList arrayList4 = c2Var5.f18152;
                        MainActivity.a aVar5 = c2Var5.f18153;
                        if (adapterPosition4 < arrayList4.size()) {
                            DownloadInfo m109634 = c2Var5.m10963(adapterPosition4);
                            if (c2Var5.f18151.get(m109634.getUUID()) == null) {
                                PopupMenu popupMenu = new PopupMenu(aVar5.getActivity(), view2);
                                aVar5.getActivity().getMenuInflater().inflate(R.menu.menu_download_row, popupMenu.getMenu());
                                if (m109634.isTorrent() && d43.f4106.get()) {
                                    popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_force_recheck).setVisible(true);
                                    if (m109634.isFinished()) {
                                        popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                        popupMenu.getMenu().findItem(R.id.action_seed).setVisible(d43.m4567(aVar5.getActivity()).f11075);
                                    } else {
                                        popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                    findItem = popupMenu.getMenu().findItem(R.id.action_refresh_browser);
                                } else {
                                    popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(false);
                                    if (!m109634.isFinished()) {
                                        if (m109634.isMega()) {
                                            String m7889 = d43.m4567(aVar5.getActivity()).m7889();
                                            if (TextUtils.isEmpty(m7889)) {
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_register), R.string.create_x_account, "Mega");
                                            } else if ("E".equals(m7889)) {
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                            }
                                        }
                                        if (!m109634.isDecryptStateAny()) {
                                            if (!m109634.isMergeStateAny(true, true)) {
                                                if (m109634.isForceMergeAllowed()) {
                                                    popupMenu.getMenu().findItem(R.id.action_force_merge).setVisible(true);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                                if (!m109634.isBlob() && !m109634.isM3u8()) {
                                                    popupMenu.getMenu().findItem(R.id.action_export_download).setVisible(true);
                                                }
                                                if (m109634.getFinished() <= 0) {
                                                    popupMenu.getMenu().findItem(R.id.action_resume).setTitle(aVar5.getString(R.string.start));
                                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible((m109634.isSecureUri() || m109634.isMega() || m109634.isAudioVideo()) ? false : true);
                                                if (!m109634.isMovingOrDecryptingAny()) {
                                                    MenuItem findItem32 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                    findItem32.setTitle(R.string.rename_file);
                                                    findItem32.setVisible(true);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                                if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                                }
                                                if (m109634.isBlob()) {
                                                }
                                                if (!m109634.isSplitFileType()) {
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                                popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                                popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                                popupMenu.show();
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_merge).setVisible(true);
                                            if (m109634.isMergeInitialState() && m109634.isNotDownloadingOnPhoneStorage(aVar5.getActivity())) {
                                                findItem2 = popupMenu.getMenu().findItem(R.id.action_merge_phone_storage);
                                                findItem2.setTitle(d43.m4451(aVar5.getActivity(), R.string.merge_file_on_x, aVar5.getString(R.string.phone_storage)));
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                            if (!m109634.isMovingOrDecryptingAny() && !m109634.isTorrent()) {
                                                MenuItem findItem322 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                findItem322.setTitle(R.string.rename_file);
                                                findItem322.setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                                popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(!m109634.isScheduled());
                                                popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(m109634.isScheduled());
                                            }
                                            if (m109634.isBlob()) {
                                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(false);
                                            }
                                            if (!m109634.isSplitFileType() || m109634.isMpd()) {
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                            popupMenu.show();
                                        }
                                        findItem2 = popupMenu.getMenu().findItem(R.id.action_decrypt);
                                        findItem2.setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                        if (!m109634.isMovingOrDecryptingAny()) {
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                        if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                        }
                                        if (m109634.isBlob()) {
                                        }
                                        if (!m109634.isSplitFileType()) {
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                        popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                        popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                        popupMenu.show();
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                    findItem = popupMenu.getMenu().findItem(R.id.action_resume);
                                }
                                findItem.setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                }
                                if (m109634.isBlob()) {
                                }
                                if (!m109634.isSplitFileType()) {
                                }
                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                popupMenu.show();
                            }
                        }
                    }
                }
            });
            final int i6 = 2;
            this.f18082.setOnClickListener(new View.OnClickListener(this) { // from class: i.hg1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ idm.internet.download.manager.b2 f6641;

                {
                    this.f6641 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:122:0x05b9  */
                /* JADX WARN: Removed duplicated region for block: B:135:0x05f9  */
                /* JADX WARN: Removed duplicated region for block: B:138:0x061e  */
                /* JADX WARN: Removed duplicated region for block: B:141:0x0698  */
                /* JADX WARN: Removed duplicated region for block: B:165:0x0543  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view2) {
                    MenuItem findItem;
                    MenuItem findItem2;
                    ei1 onNegative;
                    ei1 negativeText;
                    li1 a2Var;
                    int i62 = i6;
                    idm.internet.download.manager.b2 b2Var = this.f6641;
                    int i7 = 1;
                    if (i62 == 0) {
                        idm.internet.download.manager.c2 c2Var2 = b2Var.f18083;
                        LinkedHashMap linkedHashMap = c2Var2.f18151;
                        int adapterPosition = b2Var.getAdapterPosition();
                        if (adapterPosition != -1) {
                            ArrayList arrayList = c2Var2.f18152;
                            MainActivity.a aVar2 = c2Var2.f18153;
                            if (adapterPosition < arrayList.size()) {
                                DownloadInfo m10963 = c2Var2.m10963(adapterPosition);
                                if (!d43.m4567(aVar2.getActivity()).f11314) {
                                    if (m10963.getExpandDetails() == 0) {
                                        m10963.setExpandDetails(1);
                                    } else {
                                        m10963.setExpandDetails(m10963.getExpandDetails() != 1 ? !d43.m4567(aVar2.getActivity()).f11275 ? 1 : 0 : 0);
                                    }
                                    c2Var2.notifyItemChanged(adapterPosition);
                                    return;
                                }
                                if (m10963.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (m10963.isInProgress()) {
                                    aVar2.m10812(m10963, false);
                                    return;
                                }
                                if (linkedHashMap.get(m10963.getUUID()) != null) {
                                    linkedHashMap.remove(m10963.getUUID());
                                } else {
                                    linkedHashMap.put(m10963.getUUID(), m10963);
                                }
                                c2Var2.notifyItemChanged(adapterPosition);
                                aVar2.m10806(true, false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i62 == 1) {
                        idm.internet.download.manager.c2 c2Var3 = b2Var.f18083;
                        int adapterPosition2 = b2Var.getAdapterPosition();
                        if (adapterPosition2 != -1) {
                            ArrayList arrayList2 = c2Var3.f18152;
                            MainActivity.a aVar3 = c2Var3.f18153;
                            if (adapterPosition2 < arrayList2.size()) {
                                DownloadInfo m109632 = c2Var3.m10963(adapterPosition2);
                                if (m109632.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (!m109632.isInProgress()) {
                                    aVar3.m10814(m109632, false);
                                    return;
                                } else if (m109632.isTorrent() || m109632.getResume() != Resume.NO) {
                                    DownloadService.m10556(aVar3.getActivity().getApplicationContext(), m109632);
                                    return;
                                } else {
                                    new ei1(aVar3.getActivity()).title(aVar3.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar3.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109632, 5)).content(aVar3.getString(R.string.warn_resume_not_supported)).positiveText(aVar3.getString(R.string.action_yes)).negativeText(aVar3.getString(R.string.action_no)).onPositive(new ig1(b2Var, m109632, 6)).show();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    int i8 = 2;
                    if (i62 != 2) {
                        idm.internet.download.manager.c2 c2Var4 = b2Var.f18083;
                        LinkedHashMap linkedHashMap2 = c2Var4.f18151;
                        int adapterPosition3 = b2Var.getAdapterPosition();
                        if (adapterPosition3 != -1) {
                            ArrayList arrayList3 = c2Var4.f18152;
                            MainActivity.a aVar4 = c2Var4.f18153;
                            if (adapterPosition3 < arrayList3.size()) {
                                DownloadInfo m109633 = c2Var4.m10963(adapterPosition3);
                                try {
                                    if (m109633.isTorrent() && linkedHashMap2.size() <= 0 && d43.f4106.get()) {
                                        aVar4.getActivity().startActivityForResult(new Intent(aVar4.getActivity().getApplicationContext(), (Class<?>) TorrentDetails.class).putExtra("extra_title", m109633.getName()).putExtra("extra_download_info_uuid", m109633.getUUID()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor);
                                        return;
                                    }
                                    if (m109633.isPausingOrCancelingOrMergingOrMoving()) {
                                        return;
                                    }
                                    if (m109633.isInProgress()) {
                                        aVar4.m10812(m109633, false);
                                        return;
                                    }
                                    if (linkedHashMap2.size() > 0) {
                                        if (linkedHashMap2.get(m109633.getUUID()) != null) {
                                            linkedHashMap2.remove(m109633.getUUID());
                                        } else {
                                            linkedHashMap2.put(m109633.getUUID(), m109633);
                                        }
                                        c2Var4.notifyItemChanged(adapterPosition3);
                                        aVar4.m10806(true, false);
                                        return;
                                    }
                                    aVar4.m10806(false, false);
                                    if (m109633.isDecryptStateAny()) {
                                        negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 9)).content(aVar4.getString(R.string.decrypt_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                        a2Var = new idm.internet.download.manager.y1(b2Var, m109633);
                                    } else {
                                        if (!m109633.isMergeStateAny(true, true)) {
                                            if (m109633.isFinished()) {
                                                d43.m4297(aVar4.getActivity(), m109633);
                                                return;
                                            }
                                            if (m109633.isBlob()) {
                                                return;
                                            }
                                            String str = null;
                                            if (m109633.isSecureUri() || m109633.isAudioVideo() || !(m109633.hasValidReferer() || m109633.getState() == 117 || m109633.getState() == 127)) {
                                                ei1 positiveText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, i7)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                                if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                    str = aVar4.getString(R.string.redownload);
                                                }
                                                onNegative = positiveText.negativeText(str).neutralText(R.string.action_cancel).onPositive(new ig1(b2Var, m109633, i8)).onNegative(new ig1(b2Var, m109633, 3));
                                            } else {
                                                ei1 positiveText2 = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 11)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                                if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                    str = aVar4.getString(R.string.redownload);
                                                }
                                                onNegative = positiveText2.negativeText(str).neutralText(aVar4.getString(R.string.open_browser)).onPositive(new ig1(b2Var, m109633, 12)).onNegative(new ig1(b2Var, m109633, 13)).onNeutral(new ig1(b2Var, m109633, r4));
                                            }
                                            onNegative.show();
                                            return;
                                        }
                                        negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 10)).content(aVar4.getString(R.string.merge_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                        a2Var = new idm.internet.download.manager.a2(b2Var, m109633);
                                    }
                                    onNegative = negativeText.onPositive(a2Var);
                                    onNegative.show();
                                    return;
                                } catch (Exception e) {
                                    d43.m4315(aVar4.getActivity(), e.getMessage(), 1);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    idm.internet.download.manager.c2 c2Var5 = b2Var.f18083;
                    int adapterPosition4 = b2Var.getAdapterPosition();
                    if (adapterPosition4 != -1) {
                        ArrayList arrayList4 = c2Var5.f18152;
                        MainActivity.a aVar5 = c2Var5.f18153;
                        if (adapterPosition4 < arrayList4.size()) {
                            DownloadInfo m109634 = c2Var5.m10963(adapterPosition4);
                            if (c2Var5.f18151.get(m109634.getUUID()) == null) {
                                PopupMenu popupMenu = new PopupMenu(aVar5.getActivity(), view2);
                                aVar5.getActivity().getMenuInflater().inflate(R.menu.menu_download_row, popupMenu.getMenu());
                                if (m109634.isTorrent() && d43.f4106.get()) {
                                    popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_force_recheck).setVisible(true);
                                    if (m109634.isFinished()) {
                                        popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                        popupMenu.getMenu().findItem(R.id.action_seed).setVisible(d43.m4567(aVar5.getActivity()).f11075);
                                    } else {
                                        popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                    findItem = popupMenu.getMenu().findItem(R.id.action_refresh_browser);
                                } else {
                                    popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(false);
                                    if (!m109634.isFinished()) {
                                        if (m109634.isMega()) {
                                            String m7889 = d43.m4567(aVar5.getActivity()).m7889();
                                            if (TextUtils.isEmpty(m7889)) {
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_register), R.string.create_x_account, "Mega");
                                            } else if ("E".equals(m7889)) {
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                            }
                                        }
                                        if (!m109634.isDecryptStateAny()) {
                                            if (!m109634.isMergeStateAny(true, true)) {
                                                if (m109634.isForceMergeAllowed()) {
                                                    popupMenu.getMenu().findItem(R.id.action_force_merge).setVisible(true);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                                if (!m109634.isBlob() && !m109634.isM3u8()) {
                                                    popupMenu.getMenu().findItem(R.id.action_export_download).setVisible(true);
                                                }
                                                if (m109634.getFinished() <= 0) {
                                                    popupMenu.getMenu().findItem(R.id.action_resume).setTitle(aVar5.getString(R.string.start));
                                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible((m109634.isSecureUri() || m109634.isMega() || m109634.isAudioVideo()) ? false : true);
                                                if (!m109634.isMovingOrDecryptingAny()) {
                                                    MenuItem findItem322 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                    findItem322.setTitle(R.string.rename_file);
                                                    findItem322.setVisible(true);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                                if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                                }
                                                if (m109634.isBlob()) {
                                                }
                                                if (!m109634.isSplitFileType()) {
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                                popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                                popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                                popupMenu.show();
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_merge).setVisible(true);
                                            if (m109634.isMergeInitialState() && m109634.isNotDownloadingOnPhoneStorage(aVar5.getActivity())) {
                                                findItem2 = popupMenu.getMenu().findItem(R.id.action_merge_phone_storage);
                                                findItem2.setTitle(d43.m4451(aVar5.getActivity(), R.string.merge_file_on_x, aVar5.getString(R.string.phone_storage)));
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                            if (!m109634.isMovingOrDecryptingAny() && !m109634.isTorrent()) {
                                                MenuItem findItem3222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                findItem3222.setTitle(R.string.rename_file);
                                                findItem3222.setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                                popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(!m109634.isScheduled());
                                                popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(m109634.isScheduled());
                                            }
                                            if (m109634.isBlob()) {
                                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(false);
                                            }
                                            if (!m109634.isSplitFileType() || m109634.isMpd()) {
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                            popupMenu.show();
                                        }
                                        findItem2 = popupMenu.getMenu().findItem(R.id.action_decrypt);
                                        findItem2.setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                        if (!m109634.isMovingOrDecryptingAny()) {
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                        if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                        }
                                        if (m109634.isBlob()) {
                                        }
                                        if (!m109634.isSplitFileType()) {
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                        popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                        popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                        popupMenu.show();
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                    findItem = popupMenu.getMenu().findItem(R.id.action_resume);
                                }
                                findItem.setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                }
                                if (m109634.isBlob()) {
                                }
                                if (!m109634.isSplitFileType()) {
                                }
                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                popupMenu.show();
                            }
                        }
                    }
                }
            });
            final int i7 = 3;
            view.setOnClickListener(new View.OnClickListener(this) { // from class: i.hg1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ idm.internet.download.manager.b2 f6641;

                {
                    this.f6641 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:122:0x05b9  */
                /* JADX WARN: Removed duplicated region for block: B:135:0x05f9  */
                /* JADX WARN: Removed duplicated region for block: B:138:0x061e  */
                /* JADX WARN: Removed duplicated region for block: B:141:0x0698  */
                /* JADX WARN: Removed duplicated region for block: B:165:0x0543  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view2) {
                    MenuItem findItem;
                    MenuItem findItem2;
                    ei1 onNegative;
                    ei1 negativeText;
                    li1 a2Var;
                    int i62 = i7;
                    idm.internet.download.manager.b2 b2Var = this.f6641;
                    int i72 = 1;
                    if (i62 == 0) {
                        idm.internet.download.manager.c2 c2Var2 = b2Var.f18083;
                        LinkedHashMap linkedHashMap = c2Var2.f18151;
                        int adapterPosition = b2Var.getAdapterPosition();
                        if (adapterPosition != -1) {
                            ArrayList arrayList = c2Var2.f18152;
                            MainActivity.a aVar2 = c2Var2.f18153;
                            if (adapterPosition < arrayList.size()) {
                                DownloadInfo m10963 = c2Var2.m10963(adapterPosition);
                                if (!d43.m4567(aVar2.getActivity()).f11314) {
                                    if (m10963.getExpandDetails() == 0) {
                                        m10963.setExpandDetails(1);
                                    } else {
                                        m10963.setExpandDetails(m10963.getExpandDetails() != 1 ? !d43.m4567(aVar2.getActivity()).f11275 ? 1 : 0 : 0);
                                    }
                                    c2Var2.notifyItemChanged(adapterPosition);
                                    return;
                                }
                                if (m10963.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (m10963.isInProgress()) {
                                    aVar2.m10812(m10963, false);
                                    return;
                                }
                                if (linkedHashMap.get(m10963.getUUID()) != null) {
                                    linkedHashMap.remove(m10963.getUUID());
                                } else {
                                    linkedHashMap.put(m10963.getUUID(), m10963);
                                }
                                c2Var2.notifyItemChanged(adapterPosition);
                                aVar2.m10806(true, false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i62 == 1) {
                        idm.internet.download.manager.c2 c2Var3 = b2Var.f18083;
                        int adapterPosition2 = b2Var.getAdapterPosition();
                        if (adapterPosition2 != -1) {
                            ArrayList arrayList2 = c2Var3.f18152;
                            MainActivity.a aVar3 = c2Var3.f18153;
                            if (adapterPosition2 < arrayList2.size()) {
                                DownloadInfo m109632 = c2Var3.m10963(adapterPosition2);
                                if (m109632.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (!m109632.isInProgress()) {
                                    aVar3.m10814(m109632, false);
                                    return;
                                } else if (m109632.isTorrent() || m109632.getResume() != Resume.NO) {
                                    DownloadService.m10556(aVar3.getActivity().getApplicationContext(), m109632);
                                    return;
                                } else {
                                    new ei1(aVar3.getActivity()).title(aVar3.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar3.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109632, 5)).content(aVar3.getString(R.string.warn_resume_not_supported)).positiveText(aVar3.getString(R.string.action_yes)).negativeText(aVar3.getString(R.string.action_no)).onPositive(new ig1(b2Var, m109632, 6)).show();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    int i8 = 2;
                    if (i62 != 2) {
                        idm.internet.download.manager.c2 c2Var4 = b2Var.f18083;
                        LinkedHashMap linkedHashMap2 = c2Var4.f18151;
                        int adapterPosition3 = b2Var.getAdapterPosition();
                        if (adapterPosition3 != -1) {
                            ArrayList arrayList3 = c2Var4.f18152;
                            MainActivity.a aVar4 = c2Var4.f18153;
                            if (adapterPosition3 < arrayList3.size()) {
                                DownloadInfo m109633 = c2Var4.m10963(adapterPosition3);
                                try {
                                    if (m109633.isTorrent() && linkedHashMap2.size() <= 0 && d43.f4106.get()) {
                                        aVar4.getActivity().startActivityForResult(new Intent(aVar4.getActivity().getApplicationContext(), (Class<?>) TorrentDetails.class).putExtra("extra_title", m109633.getName()).putExtra("extra_download_info_uuid", m109633.getUUID()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor);
                                        return;
                                    }
                                    if (m109633.isPausingOrCancelingOrMergingOrMoving()) {
                                        return;
                                    }
                                    if (m109633.isInProgress()) {
                                        aVar4.m10812(m109633, false);
                                        return;
                                    }
                                    if (linkedHashMap2.size() > 0) {
                                        if (linkedHashMap2.get(m109633.getUUID()) != null) {
                                            linkedHashMap2.remove(m109633.getUUID());
                                        } else {
                                            linkedHashMap2.put(m109633.getUUID(), m109633);
                                        }
                                        c2Var4.notifyItemChanged(adapterPosition3);
                                        aVar4.m10806(true, false);
                                        return;
                                    }
                                    aVar4.m10806(false, false);
                                    if (m109633.isDecryptStateAny()) {
                                        negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 9)).content(aVar4.getString(R.string.decrypt_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                        a2Var = new idm.internet.download.manager.y1(b2Var, m109633);
                                    } else {
                                        if (!m109633.isMergeStateAny(true, true)) {
                                            if (m109633.isFinished()) {
                                                d43.m4297(aVar4.getActivity(), m109633);
                                                return;
                                            }
                                            if (m109633.isBlob()) {
                                                return;
                                            }
                                            String str = null;
                                            if (m109633.isSecureUri() || m109633.isAudioVideo() || !(m109633.hasValidReferer() || m109633.getState() == 117 || m109633.getState() == 127)) {
                                                ei1 positiveText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, i72)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                                if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                    str = aVar4.getString(R.string.redownload);
                                                }
                                                onNegative = positiveText.negativeText(str).neutralText(R.string.action_cancel).onPositive(new ig1(b2Var, m109633, i8)).onNegative(new ig1(b2Var, m109633, 3));
                                            } else {
                                                ei1 positiveText2 = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 11)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                                if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                    str = aVar4.getString(R.string.redownload);
                                                }
                                                onNegative = positiveText2.negativeText(str).neutralText(aVar4.getString(R.string.open_browser)).onPositive(new ig1(b2Var, m109633, 12)).onNegative(new ig1(b2Var, m109633, 13)).onNeutral(new ig1(b2Var, m109633, r4));
                                            }
                                            onNegative.show();
                                            return;
                                        }
                                        negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 10)).content(aVar4.getString(R.string.merge_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                        a2Var = new idm.internet.download.manager.a2(b2Var, m109633);
                                    }
                                    onNegative = negativeText.onPositive(a2Var);
                                    onNegative.show();
                                    return;
                                } catch (Exception e) {
                                    d43.m4315(aVar4.getActivity(), e.getMessage(), 1);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    idm.internet.download.manager.c2 c2Var5 = b2Var.f18083;
                    int adapterPosition4 = b2Var.getAdapterPosition();
                    if (adapterPosition4 != -1) {
                        ArrayList arrayList4 = c2Var5.f18152;
                        MainActivity.a aVar5 = c2Var5.f18153;
                        if (adapterPosition4 < arrayList4.size()) {
                            DownloadInfo m109634 = c2Var5.m10963(adapterPosition4);
                            if (c2Var5.f18151.get(m109634.getUUID()) == null) {
                                PopupMenu popupMenu = new PopupMenu(aVar5.getActivity(), view2);
                                aVar5.getActivity().getMenuInflater().inflate(R.menu.menu_download_row, popupMenu.getMenu());
                                if (m109634.isTorrent() && d43.f4106.get()) {
                                    popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_force_recheck).setVisible(true);
                                    if (m109634.isFinished()) {
                                        popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                        popupMenu.getMenu().findItem(R.id.action_seed).setVisible(d43.m4567(aVar5.getActivity()).f11075);
                                    } else {
                                        popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                    findItem = popupMenu.getMenu().findItem(R.id.action_refresh_browser);
                                } else {
                                    popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(false);
                                    if (!m109634.isFinished()) {
                                        if (m109634.isMega()) {
                                            String m7889 = d43.m4567(aVar5.getActivity()).m7889();
                                            if (TextUtils.isEmpty(m7889)) {
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_register), R.string.create_x_account, "Mega");
                                            } else if ("E".equals(m7889)) {
                                                aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                            }
                                        }
                                        if (!m109634.isDecryptStateAny()) {
                                            if (!m109634.isMergeStateAny(true, true)) {
                                                if (m109634.isForceMergeAllowed()) {
                                                    popupMenu.getMenu().findItem(R.id.action_force_merge).setVisible(true);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                                if (!m109634.isBlob() && !m109634.isM3u8()) {
                                                    popupMenu.getMenu().findItem(R.id.action_export_download).setVisible(true);
                                                }
                                                if (m109634.getFinished() <= 0) {
                                                    popupMenu.getMenu().findItem(R.id.action_resume).setTitle(aVar5.getString(R.string.start));
                                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible((m109634.isSecureUri() || m109634.isMega() || m109634.isAudioVideo()) ? false : true);
                                                if (!m109634.isMovingOrDecryptingAny()) {
                                                    MenuItem findItem3222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                    findItem3222.setTitle(R.string.rename_file);
                                                    findItem3222.setVisible(true);
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                                if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                                }
                                                if (m109634.isBlob()) {
                                                }
                                                if (!m109634.isSplitFileType()) {
                                                }
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                                popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                                popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                                popupMenu.show();
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_merge).setVisible(true);
                                            if (m109634.isMergeInitialState() && m109634.isNotDownloadingOnPhoneStorage(aVar5.getActivity())) {
                                                findItem2 = popupMenu.getMenu().findItem(R.id.action_merge_phone_storage);
                                                findItem2.setTitle(d43.m4451(aVar5.getActivity(), R.string.merge_file_on_x, aVar5.getString(R.string.phone_storage)));
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                            if (!m109634.isMovingOrDecryptingAny() && !m109634.isTorrent()) {
                                                MenuItem findItem32222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                findItem32222.setTitle(R.string.rename_file);
                                                findItem32222.setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                                popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(!m109634.isScheduled());
                                                popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(m109634.isScheduled());
                                            }
                                            if (m109634.isBlob()) {
                                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(false);
                                            }
                                            if (!m109634.isSplitFileType() || m109634.isMpd()) {
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                            popupMenu.show();
                                        }
                                        findItem2 = popupMenu.getMenu().findItem(R.id.action_decrypt);
                                        findItem2.setVisible(true);
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                        if (!m109634.isMovingOrDecryptingAny()) {
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                        if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                        }
                                        if (m109634.isBlob()) {
                                        }
                                        if (!m109634.isSplitFileType()) {
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                        popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                        popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                        popupMenu.show();
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                    findItem = popupMenu.getMenu().findItem(R.id.action_resume);
                                }
                                findItem.setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                }
                                if (m109634.isBlob()) {
                                }
                                if (!m109634.isSplitFileType()) {
                                }
                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                popupMenu.show();
                            }
                        }
                    }
                }
            });
            view.setOnLongClickListener(new c4(this, 9));
        }
        myTextView.setTextColor(m7885.intValue());
        textView.setTextColor(m7885.intValue());
        textView2.setTextColor(m7885.intValue());
        color = m7885.intValue();
        textView3.setTextColor(color);
        int i42 = Resources.getSystem().getDisplayMetrics().widthPixels;
        textView.setMaxWidth((int) Math.max(textView.getMaxWidth(), i42 / 2.8d));
        textView3.setMaxWidth(Math.max(textView3.getMaxWidth(), i42 / 4));
        final int i52 = 0;
        this.f18079.setOnClickListener(new View.OnClickListener(this) { // from class: i.hg1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ idm.internet.download.manager.b2 f6641;

            {
                this.f6641 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:122:0x05b9  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x05f9  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x061e  */
            /* JADX WARN: Removed duplicated region for block: B:141:0x0698  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0543  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view2) {
                MenuItem findItem;
                MenuItem findItem2;
                ei1 onNegative;
                ei1 negativeText;
                li1 a2Var;
                int i62 = i52;
                idm.internet.download.manager.b2 b2Var = this.f6641;
                int i72 = 1;
                if (i62 == 0) {
                    idm.internet.download.manager.c2 c2Var2 = b2Var.f18083;
                    LinkedHashMap linkedHashMap = c2Var2.f18151;
                    int adapterPosition = b2Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        ArrayList arrayList = c2Var2.f18152;
                        MainActivity.a aVar2 = c2Var2.f18153;
                        if (adapterPosition < arrayList.size()) {
                            DownloadInfo m10963 = c2Var2.m10963(adapterPosition);
                            if (!d43.m4567(aVar2.getActivity()).f11314) {
                                if (m10963.getExpandDetails() == 0) {
                                    m10963.setExpandDetails(1);
                                } else {
                                    m10963.setExpandDetails(m10963.getExpandDetails() != 1 ? !d43.m4567(aVar2.getActivity()).f11275 ? 1 : 0 : 0);
                                }
                                c2Var2.notifyItemChanged(adapterPosition);
                                return;
                            }
                            if (m10963.isPausingOrCancelingOrMergingOrMoving()) {
                                return;
                            }
                            if (m10963.isInProgress()) {
                                aVar2.m10812(m10963, false);
                                return;
                            }
                            if (linkedHashMap.get(m10963.getUUID()) != null) {
                                linkedHashMap.remove(m10963.getUUID());
                            } else {
                                linkedHashMap.put(m10963.getUUID(), m10963);
                            }
                            c2Var2.notifyItemChanged(adapterPosition);
                            aVar2.m10806(true, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i62 == 1) {
                    idm.internet.download.manager.c2 c2Var3 = b2Var.f18083;
                    int adapterPosition2 = b2Var.getAdapterPosition();
                    if (adapterPosition2 != -1) {
                        ArrayList arrayList2 = c2Var3.f18152;
                        MainActivity.a aVar3 = c2Var3.f18153;
                        if (adapterPosition2 < arrayList2.size()) {
                            DownloadInfo m109632 = c2Var3.m10963(adapterPosition2);
                            if (m109632.isPausingOrCancelingOrMergingOrMoving()) {
                                return;
                            }
                            if (!m109632.isInProgress()) {
                                aVar3.m10814(m109632, false);
                                return;
                            } else if (m109632.isTorrent() || m109632.getResume() != Resume.NO) {
                                DownloadService.m10556(aVar3.getActivity().getApplicationContext(), m109632);
                                return;
                            } else {
                                new ei1(aVar3.getActivity()).title(aVar3.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar3.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109632, 5)).content(aVar3.getString(R.string.warn_resume_not_supported)).positiveText(aVar3.getString(R.string.action_yes)).negativeText(aVar3.getString(R.string.action_no)).onPositive(new ig1(b2Var, m109632, 6)).show();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                int i8 = 2;
                if (i62 != 2) {
                    idm.internet.download.manager.c2 c2Var4 = b2Var.f18083;
                    LinkedHashMap linkedHashMap2 = c2Var4.f18151;
                    int adapterPosition3 = b2Var.getAdapterPosition();
                    if (adapterPosition3 != -1) {
                        ArrayList arrayList3 = c2Var4.f18152;
                        MainActivity.a aVar4 = c2Var4.f18153;
                        if (adapterPosition3 < arrayList3.size()) {
                            DownloadInfo m109633 = c2Var4.m10963(adapterPosition3);
                            try {
                                if (m109633.isTorrent() && linkedHashMap2.size() <= 0 && d43.f4106.get()) {
                                    aVar4.getActivity().startActivityForResult(new Intent(aVar4.getActivity().getApplicationContext(), (Class<?>) TorrentDetails.class).putExtra("extra_title", m109633.getName()).putExtra("extra_download_info_uuid", m109633.getUUID()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor);
                                    return;
                                }
                                if (m109633.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (m109633.isInProgress()) {
                                    aVar4.m10812(m109633, false);
                                    return;
                                }
                                if (linkedHashMap2.size() > 0) {
                                    if (linkedHashMap2.get(m109633.getUUID()) != null) {
                                        linkedHashMap2.remove(m109633.getUUID());
                                    } else {
                                        linkedHashMap2.put(m109633.getUUID(), m109633);
                                    }
                                    c2Var4.notifyItemChanged(adapterPosition3);
                                    aVar4.m10806(true, false);
                                    return;
                                }
                                aVar4.m10806(false, false);
                                if (m109633.isDecryptStateAny()) {
                                    negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 9)).content(aVar4.getString(R.string.decrypt_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                    a2Var = new idm.internet.download.manager.y1(b2Var, m109633);
                                } else {
                                    if (!m109633.isMergeStateAny(true, true)) {
                                        if (m109633.isFinished()) {
                                            d43.m4297(aVar4.getActivity(), m109633);
                                            return;
                                        }
                                        if (m109633.isBlob()) {
                                            return;
                                        }
                                        String str = null;
                                        if (m109633.isSecureUri() || m109633.isAudioVideo() || !(m109633.hasValidReferer() || m109633.getState() == 117 || m109633.getState() == 127)) {
                                            ei1 positiveText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, i72)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                            if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                str = aVar4.getString(R.string.redownload);
                                            }
                                            onNegative = positiveText.negativeText(str).neutralText(R.string.action_cancel).onPositive(new ig1(b2Var, m109633, i8)).onNegative(new ig1(b2Var, m109633, 3));
                                        } else {
                                            ei1 positiveText2 = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 11)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                            if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                str = aVar4.getString(R.string.redownload);
                                            }
                                            onNegative = positiveText2.negativeText(str).neutralText(aVar4.getString(R.string.open_browser)).onPositive(new ig1(b2Var, m109633, 12)).onNegative(new ig1(b2Var, m109633, 13)).onNeutral(new ig1(b2Var, m109633, r4));
                                        }
                                        onNegative.show();
                                        return;
                                    }
                                    negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 10)).content(aVar4.getString(R.string.merge_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                    a2Var = new idm.internet.download.manager.a2(b2Var, m109633);
                                }
                                onNegative = negativeText.onPositive(a2Var);
                                onNegative.show();
                                return;
                            } catch (Exception e) {
                                d43.m4315(aVar4.getActivity(), e.getMessage(), 1);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                idm.internet.download.manager.c2 c2Var5 = b2Var.f18083;
                int adapterPosition4 = b2Var.getAdapterPosition();
                if (adapterPosition4 != -1) {
                    ArrayList arrayList4 = c2Var5.f18152;
                    MainActivity.a aVar5 = c2Var5.f18153;
                    if (adapterPosition4 < arrayList4.size()) {
                        DownloadInfo m109634 = c2Var5.m10963(adapterPosition4);
                        if (c2Var5.f18151.get(m109634.getUUID()) == null) {
                            PopupMenu popupMenu = new PopupMenu(aVar5.getActivity(), view2);
                            aVar5.getActivity().getMenuInflater().inflate(R.menu.menu_download_row, popupMenu.getMenu());
                            if (m109634.isTorrent() && d43.f4106.get()) {
                                popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_force_recheck).setVisible(true);
                                if (m109634.isFinished()) {
                                    popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                    popupMenu.getMenu().findItem(R.id.action_seed).setVisible(d43.m4567(aVar5.getActivity()).f11075);
                                } else {
                                    popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                }
                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                findItem = popupMenu.getMenu().findItem(R.id.action_refresh_browser);
                            } else {
                                popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(false);
                                if (!m109634.isFinished()) {
                                    if (m109634.isMega()) {
                                        String m7889 = d43.m4567(aVar5.getActivity()).m7889();
                                        if (TextUtils.isEmpty(m7889)) {
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_register), R.string.create_x_account, "Mega");
                                        } else if ("E".equals(m7889)) {
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                        }
                                    }
                                    if (!m109634.isDecryptStateAny()) {
                                        if (!m109634.isMergeStateAny(true, true)) {
                                            if (m109634.isForceMergeAllowed()) {
                                                popupMenu.getMenu().findItem(R.id.action_force_merge).setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                            if (!m109634.isBlob() && !m109634.isM3u8()) {
                                                popupMenu.getMenu().findItem(R.id.action_export_download).setVisible(true);
                                            }
                                            if (m109634.getFinished() <= 0) {
                                                popupMenu.getMenu().findItem(R.id.action_resume).setTitle(aVar5.getString(R.string.start));
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible((m109634.isSecureUri() || m109634.isMega() || m109634.isAudioVideo()) ? false : true);
                                            if (!m109634.isMovingOrDecryptingAny()) {
                                                MenuItem findItem32222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                findItem32222.setTitle(R.string.rename_file);
                                                findItem32222.setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                            }
                                            if (m109634.isBlob()) {
                                            }
                                            if (!m109634.isSplitFileType()) {
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                            popupMenu.show();
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_merge).setVisible(true);
                                        if (m109634.isMergeInitialState() && m109634.isNotDownloadingOnPhoneStorage(aVar5.getActivity())) {
                                            findItem2 = popupMenu.getMenu().findItem(R.id.action_merge_phone_storage);
                                            findItem2.setTitle(d43.m4451(aVar5.getActivity(), R.string.merge_file_on_x, aVar5.getString(R.string.phone_storage)));
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                        if (!m109634.isMovingOrDecryptingAny() && !m109634.isTorrent()) {
                                            MenuItem findItem322222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                            findItem322222.setTitle(R.string.rename_file);
                                            findItem322222.setVisible(true);
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                        if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                            popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(!m109634.isScheduled());
                                            popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(m109634.isScheduled());
                                        }
                                        if (m109634.isBlob()) {
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(false);
                                        }
                                        if (!m109634.isSplitFileType() || m109634.isMpd()) {
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                        popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                        popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                        popupMenu.show();
                                    }
                                    findItem2 = popupMenu.getMenu().findItem(R.id.action_decrypt);
                                    findItem2.setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                    if (!m109634.isMovingOrDecryptingAny()) {
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                    if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                    }
                                    if (m109634.isBlob()) {
                                    }
                                    if (!m109634.isSplitFileType()) {
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                    popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                    popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                    popupMenu.show();
                                }
                                popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                findItem = popupMenu.getMenu().findItem(R.id.action_resume);
                            }
                            findItem.setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                            }
                            if (m109634.isBlob()) {
                            }
                            if (!m109634.isSplitFileType()) {
                            }
                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                            popupMenu.show();
                        }
                    }
                }
            }
        });
        this.f18077.setOnClickListener(new View.OnClickListener(this) { // from class: i.hg1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ idm.internet.download.manager.b2 f6641;

            {
                this.f6641 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:122:0x05b9  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x05f9  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x061e  */
            /* JADX WARN: Removed duplicated region for block: B:141:0x0698  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0543  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view2) {
                MenuItem findItem;
                MenuItem findItem2;
                ei1 onNegative;
                ei1 negativeText;
                li1 a2Var;
                int i62 = i3;
                idm.internet.download.manager.b2 b2Var = this.f6641;
                int i72 = 1;
                if (i62 == 0) {
                    idm.internet.download.manager.c2 c2Var2 = b2Var.f18083;
                    LinkedHashMap linkedHashMap = c2Var2.f18151;
                    int adapterPosition = b2Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        ArrayList arrayList = c2Var2.f18152;
                        MainActivity.a aVar2 = c2Var2.f18153;
                        if (adapterPosition < arrayList.size()) {
                            DownloadInfo m10963 = c2Var2.m10963(adapterPosition);
                            if (!d43.m4567(aVar2.getActivity()).f11314) {
                                if (m10963.getExpandDetails() == 0) {
                                    m10963.setExpandDetails(1);
                                } else {
                                    m10963.setExpandDetails(m10963.getExpandDetails() != 1 ? !d43.m4567(aVar2.getActivity()).f11275 ? 1 : 0 : 0);
                                }
                                c2Var2.notifyItemChanged(adapterPosition);
                                return;
                            }
                            if (m10963.isPausingOrCancelingOrMergingOrMoving()) {
                                return;
                            }
                            if (m10963.isInProgress()) {
                                aVar2.m10812(m10963, false);
                                return;
                            }
                            if (linkedHashMap.get(m10963.getUUID()) != null) {
                                linkedHashMap.remove(m10963.getUUID());
                            } else {
                                linkedHashMap.put(m10963.getUUID(), m10963);
                            }
                            c2Var2.notifyItemChanged(adapterPosition);
                            aVar2.m10806(true, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i62 == 1) {
                    idm.internet.download.manager.c2 c2Var3 = b2Var.f18083;
                    int adapterPosition2 = b2Var.getAdapterPosition();
                    if (adapterPosition2 != -1) {
                        ArrayList arrayList2 = c2Var3.f18152;
                        MainActivity.a aVar3 = c2Var3.f18153;
                        if (adapterPosition2 < arrayList2.size()) {
                            DownloadInfo m109632 = c2Var3.m10963(adapterPosition2);
                            if (m109632.isPausingOrCancelingOrMergingOrMoving()) {
                                return;
                            }
                            if (!m109632.isInProgress()) {
                                aVar3.m10814(m109632, false);
                                return;
                            } else if (m109632.isTorrent() || m109632.getResume() != Resume.NO) {
                                DownloadService.m10556(aVar3.getActivity().getApplicationContext(), m109632);
                                return;
                            } else {
                                new ei1(aVar3.getActivity()).title(aVar3.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar3.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109632, 5)).content(aVar3.getString(R.string.warn_resume_not_supported)).positiveText(aVar3.getString(R.string.action_yes)).negativeText(aVar3.getString(R.string.action_no)).onPositive(new ig1(b2Var, m109632, 6)).show();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                int i8 = 2;
                if (i62 != 2) {
                    idm.internet.download.manager.c2 c2Var4 = b2Var.f18083;
                    LinkedHashMap linkedHashMap2 = c2Var4.f18151;
                    int adapterPosition3 = b2Var.getAdapterPosition();
                    if (adapterPosition3 != -1) {
                        ArrayList arrayList3 = c2Var4.f18152;
                        MainActivity.a aVar4 = c2Var4.f18153;
                        if (adapterPosition3 < arrayList3.size()) {
                            DownloadInfo m109633 = c2Var4.m10963(adapterPosition3);
                            try {
                                if (m109633.isTorrent() && linkedHashMap2.size() <= 0 && d43.f4106.get()) {
                                    aVar4.getActivity().startActivityForResult(new Intent(aVar4.getActivity().getApplicationContext(), (Class<?>) TorrentDetails.class).putExtra("extra_title", m109633.getName()).putExtra("extra_download_info_uuid", m109633.getUUID()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor);
                                    return;
                                }
                                if (m109633.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (m109633.isInProgress()) {
                                    aVar4.m10812(m109633, false);
                                    return;
                                }
                                if (linkedHashMap2.size() > 0) {
                                    if (linkedHashMap2.get(m109633.getUUID()) != null) {
                                        linkedHashMap2.remove(m109633.getUUID());
                                    } else {
                                        linkedHashMap2.put(m109633.getUUID(), m109633);
                                    }
                                    c2Var4.notifyItemChanged(adapterPosition3);
                                    aVar4.m10806(true, false);
                                    return;
                                }
                                aVar4.m10806(false, false);
                                if (m109633.isDecryptStateAny()) {
                                    negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 9)).content(aVar4.getString(R.string.decrypt_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                    a2Var = new idm.internet.download.manager.y1(b2Var, m109633);
                                } else {
                                    if (!m109633.isMergeStateAny(true, true)) {
                                        if (m109633.isFinished()) {
                                            d43.m4297(aVar4.getActivity(), m109633);
                                            return;
                                        }
                                        if (m109633.isBlob()) {
                                            return;
                                        }
                                        String str = null;
                                        if (m109633.isSecureUri() || m109633.isAudioVideo() || !(m109633.hasValidReferer() || m109633.getState() == 117 || m109633.getState() == 127)) {
                                            ei1 positiveText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, i72)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                            if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                str = aVar4.getString(R.string.redownload);
                                            }
                                            onNegative = positiveText.negativeText(str).neutralText(R.string.action_cancel).onPositive(new ig1(b2Var, m109633, i8)).onNegative(new ig1(b2Var, m109633, 3));
                                        } else {
                                            ei1 positiveText2 = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 11)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                            if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                str = aVar4.getString(R.string.redownload);
                                            }
                                            onNegative = positiveText2.negativeText(str).neutralText(aVar4.getString(R.string.open_browser)).onPositive(new ig1(b2Var, m109633, 12)).onNegative(new ig1(b2Var, m109633, 13)).onNeutral(new ig1(b2Var, m109633, r4));
                                        }
                                        onNegative.show();
                                        return;
                                    }
                                    negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 10)).content(aVar4.getString(R.string.merge_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                    a2Var = new idm.internet.download.manager.a2(b2Var, m109633);
                                }
                                onNegative = negativeText.onPositive(a2Var);
                                onNegative.show();
                                return;
                            } catch (Exception e) {
                                d43.m4315(aVar4.getActivity(), e.getMessage(), 1);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                idm.internet.download.manager.c2 c2Var5 = b2Var.f18083;
                int adapterPosition4 = b2Var.getAdapterPosition();
                if (adapterPosition4 != -1) {
                    ArrayList arrayList4 = c2Var5.f18152;
                    MainActivity.a aVar5 = c2Var5.f18153;
                    if (adapterPosition4 < arrayList4.size()) {
                        DownloadInfo m109634 = c2Var5.m10963(adapterPosition4);
                        if (c2Var5.f18151.get(m109634.getUUID()) == null) {
                            PopupMenu popupMenu = new PopupMenu(aVar5.getActivity(), view2);
                            aVar5.getActivity().getMenuInflater().inflate(R.menu.menu_download_row, popupMenu.getMenu());
                            if (m109634.isTorrent() && d43.f4106.get()) {
                                popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_force_recheck).setVisible(true);
                                if (m109634.isFinished()) {
                                    popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                    popupMenu.getMenu().findItem(R.id.action_seed).setVisible(d43.m4567(aVar5.getActivity()).f11075);
                                } else {
                                    popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                }
                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                findItem = popupMenu.getMenu().findItem(R.id.action_refresh_browser);
                            } else {
                                popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(false);
                                if (!m109634.isFinished()) {
                                    if (m109634.isMega()) {
                                        String m7889 = d43.m4567(aVar5.getActivity()).m7889();
                                        if (TextUtils.isEmpty(m7889)) {
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_register), R.string.create_x_account, "Mega");
                                        } else if ("E".equals(m7889)) {
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                        }
                                    }
                                    if (!m109634.isDecryptStateAny()) {
                                        if (!m109634.isMergeStateAny(true, true)) {
                                            if (m109634.isForceMergeAllowed()) {
                                                popupMenu.getMenu().findItem(R.id.action_force_merge).setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                            if (!m109634.isBlob() && !m109634.isM3u8()) {
                                                popupMenu.getMenu().findItem(R.id.action_export_download).setVisible(true);
                                            }
                                            if (m109634.getFinished() <= 0) {
                                                popupMenu.getMenu().findItem(R.id.action_resume).setTitle(aVar5.getString(R.string.start));
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible((m109634.isSecureUri() || m109634.isMega() || m109634.isAudioVideo()) ? false : true);
                                            if (!m109634.isMovingOrDecryptingAny()) {
                                                MenuItem findItem322222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                findItem322222.setTitle(R.string.rename_file);
                                                findItem322222.setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                            }
                                            if (m109634.isBlob()) {
                                            }
                                            if (!m109634.isSplitFileType()) {
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                            popupMenu.show();
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_merge).setVisible(true);
                                        if (m109634.isMergeInitialState() && m109634.isNotDownloadingOnPhoneStorage(aVar5.getActivity())) {
                                            findItem2 = popupMenu.getMenu().findItem(R.id.action_merge_phone_storage);
                                            findItem2.setTitle(d43.m4451(aVar5.getActivity(), R.string.merge_file_on_x, aVar5.getString(R.string.phone_storage)));
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                        if (!m109634.isMovingOrDecryptingAny() && !m109634.isTorrent()) {
                                            MenuItem findItem3222222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                            findItem3222222.setTitle(R.string.rename_file);
                                            findItem3222222.setVisible(true);
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                        if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                            popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(!m109634.isScheduled());
                                            popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(m109634.isScheduled());
                                        }
                                        if (m109634.isBlob()) {
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(false);
                                        }
                                        if (!m109634.isSplitFileType() || m109634.isMpd()) {
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                        popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                        popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                        popupMenu.show();
                                    }
                                    findItem2 = popupMenu.getMenu().findItem(R.id.action_decrypt);
                                    findItem2.setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                    if (!m109634.isMovingOrDecryptingAny()) {
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                    if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                    }
                                    if (m109634.isBlob()) {
                                    }
                                    if (!m109634.isSplitFileType()) {
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                    popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                    popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                    popupMenu.show();
                                }
                                popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                findItem = popupMenu.getMenu().findItem(R.id.action_resume);
                            }
                            findItem.setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                            }
                            if (m109634.isBlob()) {
                            }
                            if (!m109634.isSplitFileType()) {
                            }
                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                            popupMenu.show();
                        }
                    }
                }
            }
        });
        final int i62 = 2;
        this.f18082.setOnClickListener(new View.OnClickListener(this) { // from class: i.hg1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ idm.internet.download.manager.b2 f6641;

            {
                this.f6641 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:122:0x05b9  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x05f9  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x061e  */
            /* JADX WARN: Removed duplicated region for block: B:141:0x0698  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0543  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view2) {
                MenuItem findItem;
                MenuItem findItem2;
                ei1 onNegative;
                ei1 negativeText;
                li1 a2Var;
                int i622 = i62;
                idm.internet.download.manager.b2 b2Var = this.f6641;
                int i72 = 1;
                if (i622 == 0) {
                    idm.internet.download.manager.c2 c2Var2 = b2Var.f18083;
                    LinkedHashMap linkedHashMap = c2Var2.f18151;
                    int adapterPosition = b2Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        ArrayList arrayList = c2Var2.f18152;
                        MainActivity.a aVar2 = c2Var2.f18153;
                        if (adapterPosition < arrayList.size()) {
                            DownloadInfo m10963 = c2Var2.m10963(adapterPosition);
                            if (!d43.m4567(aVar2.getActivity()).f11314) {
                                if (m10963.getExpandDetails() == 0) {
                                    m10963.setExpandDetails(1);
                                } else {
                                    m10963.setExpandDetails(m10963.getExpandDetails() != 1 ? !d43.m4567(aVar2.getActivity()).f11275 ? 1 : 0 : 0);
                                }
                                c2Var2.notifyItemChanged(adapterPosition);
                                return;
                            }
                            if (m10963.isPausingOrCancelingOrMergingOrMoving()) {
                                return;
                            }
                            if (m10963.isInProgress()) {
                                aVar2.m10812(m10963, false);
                                return;
                            }
                            if (linkedHashMap.get(m10963.getUUID()) != null) {
                                linkedHashMap.remove(m10963.getUUID());
                            } else {
                                linkedHashMap.put(m10963.getUUID(), m10963);
                            }
                            c2Var2.notifyItemChanged(adapterPosition);
                            aVar2.m10806(true, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i622 == 1) {
                    idm.internet.download.manager.c2 c2Var3 = b2Var.f18083;
                    int adapterPosition2 = b2Var.getAdapterPosition();
                    if (adapterPosition2 != -1) {
                        ArrayList arrayList2 = c2Var3.f18152;
                        MainActivity.a aVar3 = c2Var3.f18153;
                        if (adapterPosition2 < arrayList2.size()) {
                            DownloadInfo m109632 = c2Var3.m10963(adapterPosition2);
                            if (m109632.isPausingOrCancelingOrMergingOrMoving()) {
                                return;
                            }
                            if (!m109632.isInProgress()) {
                                aVar3.m10814(m109632, false);
                                return;
                            } else if (m109632.isTorrent() || m109632.getResume() != Resume.NO) {
                                DownloadService.m10556(aVar3.getActivity().getApplicationContext(), m109632);
                                return;
                            } else {
                                new ei1(aVar3.getActivity()).title(aVar3.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar3.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109632, 5)).content(aVar3.getString(R.string.warn_resume_not_supported)).positiveText(aVar3.getString(R.string.action_yes)).negativeText(aVar3.getString(R.string.action_no)).onPositive(new ig1(b2Var, m109632, 6)).show();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                int i8 = 2;
                if (i622 != 2) {
                    idm.internet.download.manager.c2 c2Var4 = b2Var.f18083;
                    LinkedHashMap linkedHashMap2 = c2Var4.f18151;
                    int adapterPosition3 = b2Var.getAdapterPosition();
                    if (adapterPosition3 != -1) {
                        ArrayList arrayList3 = c2Var4.f18152;
                        MainActivity.a aVar4 = c2Var4.f18153;
                        if (adapterPosition3 < arrayList3.size()) {
                            DownloadInfo m109633 = c2Var4.m10963(adapterPosition3);
                            try {
                                if (m109633.isTorrent() && linkedHashMap2.size() <= 0 && d43.f4106.get()) {
                                    aVar4.getActivity().startActivityForResult(new Intent(aVar4.getActivity().getApplicationContext(), (Class<?>) TorrentDetails.class).putExtra("extra_title", m109633.getName()).putExtra("extra_download_info_uuid", m109633.getUUID()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor);
                                    return;
                                }
                                if (m109633.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (m109633.isInProgress()) {
                                    aVar4.m10812(m109633, false);
                                    return;
                                }
                                if (linkedHashMap2.size() > 0) {
                                    if (linkedHashMap2.get(m109633.getUUID()) != null) {
                                        linkedHashMap2.remove(m109633.getUUID());
                                    } else {
                                        linkedHashMap2.put(m109633.getUUID(), m109633);
                                    }
                                    c2Var4.notifyItemChanged(adapterPosition3);
                                    aVar4.m10806(true, false);
                                    return;
                                }
                                aVar4.m10806(false, false);
                                if (m109633.isDecryptStateAny()) {
                                    negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 9)).content(aVar4.getString(R.string.decrypt_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                    a2Var = new idm.internet.download.manager.y1(b2Var, m109633);
                                } else {
                                    if (!m109633.isMergeStateAny(true, true)) {
                                        if (m109633.isFinished()) {
                                            d43.m4297(aVar4.getActivity(), m109633);
                                            return;
                                        }
                                        if (m109633.isBlob()) {
                                            return;
                                        }
                                        String str = null;
                                        if (m109633.isSecureUri() || m109633.isAudioVideo() || !(m109633.hasValidReferer() || m109633.getState() == 117 || m109633.getState() == 127)) {
                                            ei1 positiveText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, i72)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                            if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                str = aVar4.getString(R.string.redownload);
                                            }
                                            onNegative = positiveText.negativeText(str).neutralText(R.string.action_cancel).onPositive(new ig1(b2Var, m109633, i8)).onNegative(new ig1(b2Var, m109633, 3));
                                        } else {
                                            ei1 positiveText2 = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 11)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                            if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                str = aVar4.getString(R.string.redownload);
                                            }
                                            onNegative = positiveText2.negativeText(str).neutralText(aVar4.getString(R.string.open_browser)).onPositive(new ig1(b2Var, m109633, 12)).onNegative(new ig1(b2Var, m109633, 13)).onNeutral(new ig1(b2Var, m109633, r4));
                                        }
                                        onNegative.show();
                                        return;
                                    }
                                    negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 10)).content(aVar4.getString(R.string.merge_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                    a2Var = new idm.internet.download.manager.a2(b2Var, m109633);
                                }
                                onNegative = negativeText.onPositive(a2Var);
                                onNegative.show();
                                return;
                            } catch (Exception e) {
                                d43.m4315(aVar4.getActivity(), e.getMessage(), 1);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                idm.internet.download.manager.c2 c2Var5 = b2Var.f18083;
                int adapterPosition4 = b2Var.getAdapterPosition();
                if (adapterPosition4 != -1) {
                    ArrayList arrayList4 = c2Var5.f18152;
                    MainActivity.a aVar5 = c2Var5.f18153;
                    if (adapterPosition4 < arrayList4.size()) {
                        DownloadInfo m109634 = c2Var5.m10963(adapterPosition4);
                        if (c2Var5.f18151.get(m109634.getUUID()) == null) {
                            PopupMenu popupMenu = new PopupMenu(aVar5.getActivity(), view2);
                            aVar5.getActivity().getMenuInflater().inflate(R.menu.menu_download_row, popupMenu.getMenu());
                            if (m109634.isTorrent() && d43.f4106.get()) {
                                popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_force_recheck).setVisible(true);
                                if (m109634.isFinished()) {
                                    popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                    popupMenu.getMenu().findItem(R.id.action_seed).setVisible(d43.m4567(aVar5.getActivity()).f11075);
                                } else {
                                    popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                }
                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                findItem = popupMenu.getMenu().findItem(R.id.action_refresh_browser);
                            } else {
                                popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(false);
                                if (!m109634.isFinished()) {
                                    if (m109634.isMega()) {
                                        String m7889 = d43.m4567(aVar5.getActivity()).m7889();
                                        if (TextUtils.isEmpty(m7889)) {
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_register), R.string.create_x_account, "Mega");
                                        } else if ("E".equals(m7889)) {
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                        }
                                    }
                                    if (!m109634.isDecryptStateAny()) {
                                        if (!m109634.isMergeStateAny(true, true)) {
                                            if (m109634.isForceMergeAllowed()) {
                                                popupMenu.getMenu().findItem(R.id.action_force_merge).setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                            if (!m109634.isBlob() && !m109634.isM3u8()) {
                                                popupMenu.getMenu().findItem(R.id.action_export_download).setVisible(true);
                                            }
                                            if (m109634.getFinished() <= 0) {
                                                popupMenu.getMenu().findItem(R.id.action_resume).setTitle(aVar5.getString(R.string.start));
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible((m109634.isSecureUri() || m109634.isMega() || m109634.isAudioVideo()) ? false : true);
                                            if (!m109634.isMovingOrDecryptingAny()) {
                                                MenuItem findItem3222222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                findItem3222222.setTitle(R.string.rename_file);
                                                findItem3222222.setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                            }
                                            if (m109634.isBlob()) {
                                            }
                                            if (!m109634.isSplitFileType()) {
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                            popupMenu.show();
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_merge).setVisible(true);
                                        if (m109634.isMergeInitialState() && m109634.isNotDownloadingOnPhoneStorage(aVar5.getActivity())) {
                                            findItem2 = popupMenu.getMenu().findItem(R.id.action_merge_phone_storage);
                                            findItem2.setTitle(d43.m4451(aVar5.getActivity(), R.string.merge_file_on_x, aVar5.getString(R.string.phone_storage)));
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                        if (!m109634.isMovingOrDecryptingAny() && !m109634.isTorrent()) {
                                            MenuItem findItem32222222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                            findItem32222222.setTitle(R.string.rename_file);
                                            findItem32222222.setVisible(true);
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                        if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                            popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(!m109634.isScheduled());
                                            popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(m109634.isScheduled());
                                        }
                                        if (m109634.isBlob()) {
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(false);
                                        }
                                        if (!m109634.isSplitFileType() || m109634.isMpd()) {
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                        popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                        popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                        popupMenu.show();
                                    }
                                    findItem2 = popupMenu.getMenu().findItem(R.id.action_decrypt);
                                    findItem2.setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                    if (!m109634.isMovingOrDecryptingAny()) {
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                    if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                    }
                                    if (m109634.isBlob()) {
                                    }
                                    if (!m109634.isSplitFileType()) {
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                    popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                    popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                    popupMenu.show();
                                }
                                popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                findItem = popupMenu.getMenu().findItem(R.id.action_resume);
                            }
                            findItem.setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                            }
                            if (m109634.isBlob()) {
                            }
                            if (!m109634.isSplitFileType()) {
                            }
                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                            popupMenu.show();
                        }
                    }
                }
            }
        });
        final int i72 = 3;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: i.hg1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ idm.internet.download.manager.b2 f6641;

            {
                this.f6641 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:122:0x05b9  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x05f9  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x061e  */
            /* JADX WARN: Removed duplicated region for block: B:141:0x0698  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0543  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view2) {
                MenuItem findItem;
                MenuItem findItem2;
                ei1 onNegative;
                ei1 negativeText;
                li1 a2Var;
                int i622 = i72;
                idm.internet.download.manager.b2 b2Var = this.f6641;
                int i722 = 1;
                if (i622 == 0) {
                    idm.internet.download.manager.c2 c2Var2 = b2Var.f18083;
                    LinkedHashMap linkedHashMap = c2Var2.f18151;
                    int adapterPosition = b2Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        ArrayList arrayList = c2Var2.f18152;
                        MainActivity.a aVar2 = c2Var2.f18153;
                        if (adapterPosition < arrayList.size()) {
                            DownloadInfo m10963 = c2Var2.m10963(adapterPosition);
                            if (!d43.m4567(aVar2.getActivity()).f11314) {
                                if (m10963.getExpandDetails() == 0) {
                                    m10963.setExpandDetails(1);
                                } else {
                                    m10963.setExpandDetails(m10963.getExpandDetails() != 1 ? !d43.m4567(aVar2.getActivity()).f11275 ? 1 : 0 : 0);
                                }
                                c2Var2.notifyItemChanged(adapterPosition);
                                return;
                            }
                            if (m10963.isPausingOrCancelingOrMergingOrMoving()) {
                                return;
                            }
                            if (m10963.isInProgress()) {
                                aVar2.m10812(m10963, false);
                                return;
                            }
                            if (linkedHashMap.get(m10963.getUUID()) != null) {
                                linkedHashMap.remove(m10963.getUUID());
                            } else {
                                linkedHashMap.put(m10963.getUUID(), m10963);
                            }
                            c2Var2.notifyItemChanged(adapterPosition);
                            aVar2.m10806(true, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i622 == 1) {
                    idm.internet.download.manager.c2 c2Var3 = b2Var.f18083;
                    int adapterPosition2 = b2Var.getAdapterPosition();
                    if (adapterPosition2 != -1) {
                        ArrayList arrayList2 = c2Var3.f18152;
                        MainActivity.a aVar3 = c2Var3.f18153;
                        if (adapterPosition2 < arrayList2.size()) {
                            DownloadInfo m109632 = c2Var3.m10963(adapterPosition2);
                            if (m109632.isPausingOrCancelingOrMergingOrMoving()) {
                                return;
                            }
                            if (!m109632.isInProgress()) {
                                aVar3.m10814(m109632, false);
                                return;
                            } else if (m109632.isTorrent() || m109632.getResume() != Resume.NO) {
                                DownloadService.m10556(aVar3.getActivity().getApplicationContext(), m109632);
                                return;
                            } else {
                                new ei1(aVar3.getActivity()).title(aVar3.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar3.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109632, 5)).content(aVar3.getString(R.string.warn_resume_not_supported)).positiveText(aVar3.getString(R.string.action_yes)).negativeText(aVar3.getString(R.string.action_no)).onPositive(new ig1(b2Var, m109632, 6)).show();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                int i8 = 2;
                if (i622 != 2) {
                    idm.internet.download.manager.c2 c2Var4 = b2Var.f18083;
                    LinkedHashMap linkedHashMap2 = c2Var4.f18151;
                    int adapterPosition3 = b2Var.getAdapterPosition();
                    if (adapterPosition3 != -1) {
                        ArrayList arrayList3 = c2Var4.f18152;
                        MainActivity.a aVar4 = c2Var4.f18153;
                        if (adapterPosition3 < arrayList3.size()) {
                            DownloadInfo m109633 = c2Var4.m10963(adapterPosition3);
                            try {
                                if (m109633.isTorrent() && linkedHashMap2.size() <= 0 && d43.f4106.get()) {
                                    aVar4.getActivity().startActivityForResult(new Intent(aVar4.getActivity().getApplicationContext(), (Class<?>) TorrentDetails.class).putExtra("extra_title", m109633.getName()).putExtra("extra_download_info_uuid", m109633.getUUID()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor);
                                    return;
                                }
                                if (m109633.isPausingOrCancelingOrMergingOrMoving()) {
                                    return;
                                }
                                if (m109633.isInProgress()) {
                                    aVar4.m10812(m109633, false);
                                    return;
                                }
                                if (linkedHashMap2.size() > 0) {
                                    if (linkedHashMap2.get(m109633.getUUID()) != null) {
                                        linkedHashMap2.remove(m109633.getUUID());
                                    } else {
                                        linkedHashMap2.put(m109633.getUUID(), m109633);
                                    }
                                    c2Var4.notifyItemChanged(adapterPosition3);
                                    aVar4.m10806(true, false);
                                    return;
                                }
                                aVar4.m10806(false, false);
                                if (m109633.isDecryptStateAny()) {
                                    negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 9)).content(aVar4.getString(R.string.decrypt_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                    a2Var = new idm.internet.download.manager.y1(b2Var, m109633);
                                } else {
                                    if (!m109633.isMergeStateAny(true, true)) {
                                        if (m109633.isFinished()) {
                                            d43.m4297(aVar4.getActivity(), m109633);
                                            return;
                                        }
                                        if (m109633.isBlob()) {
                                            return;
                                        }
                                        String str = null;
                                        if (m109633.isSecureUri() || m109633.isAudioVideo() || !(m109633.hasValidReferer() || m109633.getState() == 117 || m109633.getState() == 127)) {
                                            ei1 positiveText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, i722)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                            if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                str = aVar4.getString(R.string.redownload);
                                            }
                                            onNegative = positiveText.negativeText(str).neutralText(R.string.action_cancel).onPositive(new ig1(b2Var, m109633, i8)).onNegative(new ig1(b2Var, m109633, 3));
                                        } else {
                                            ei1 positiveText2 = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 11)).content(aVar4.getString(R.string.q_retry_download)).positiveText(m109633.getFinished() <= 0 ? aVar4.getString(R.string.start) : aVar4.getString(R.string.resume));
                                            if (!m109633.isSplitFileType() && !m109633.isMpd()) {
                                                str = aVar4.getString(R.string.redownload);
                                            }
                                            onNegative = positiveText2.negativeText(str).neutralText(aVar4.getString(R.string.open_browser)).onPositive(new ig1(b2Var, m109633, 12)).onNegative(new ig1(b2Var, m109633, 13)).onNeutral(new ig1(b2Var, m109633, r4));
                                        }
                                        onNegative.show();
                                        return;
                                    }
                                    negativeText = new ei1(aVar4.getActivity()).title(aVar4.getString(R.string.confirm)).titleRightIcon(d43.m4716(aVar4.getActivity()) ? R.drawable.ic_action_show_property_dark : R.drawable.ic_action_show_property_light, new ig1(b2Var, m109633, 10)).content(aVar4.getString(R.string.merge_file) + "?").positiveText(aVar4.getString(R.string.action_yes)).negativeText(aVar4.getString(R.string.action_no));
                                    a2Var = new idm.internet.download.manager.a2(b2Var, m109633);
                                }
                                onNegative = negativeText.onPositive(a2Var);
                                onNegative.show();
                                return;
                            } catch (Exception e) {
                                d43.m4315(aVar4.getActivity(), e.getMessage(), 1);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                idm.internet.download.manager.c2 c2Var5 = b2Var.f18083;
                int adapterPosition4 = b2Var.getAdapterPosition();
                if (adapterPosition4 != -1) {
                    ArrayList arrayList4 = c2Var5.f18152;
                    MainActivity.a aVar5 = c2Var5.f18153;
                    if (adapterPosition4 < arrayList4.size()) {
                        DownloadInfo m109634 = c2Var5.m10963(adapterPosition4);
                        if (c2Var5.f18151.get(m109634.getUUID()) == null) {
                            PopupMenu popupMenu = new PopupMenu(aVar5.getActivity(), view2);
                            aVar5.getActivity().getMenuInflater().inflate(R.menu.menu_download_row, popupMenu.getMenu());
                            if (m109634.isTorrent() && d43.f4106.get()) {
                                popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_force_recheck).setVisible(true);
                                if (m109634.isFinished()) {
                                    popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                    popupMenu.getMenu().findItem(R.id.action_seed).setVisible(d43.m4567(aVar5.getActivity()).f11075);
                                } else {
                                    popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                }
                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                findItem = popupMenu.getMenu().findItem(R.id.action_refresh_browser);
                            } else {
                                popupMenu.getMenu().findItem(R.id.action_view_torrent_details).setVisible(false);
                                if (!m109634.isFinished()) {
                                    if (m109634.isMega()) {
                                        String m7889 = d43.m4567(aVar5.getActivity()).m7889();
                                        if (TextUtils.isEmpty(m7889)) {
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_register), R.string.create_x_account, "Mega");
                                        } else if ("E".equals(m7889)) {
                                            aVar5.m10809(popupMenu.getMenu().findItem(R.id.action_login), R.string.login_x_account, "Mega");
                                        }
                                    }
                                    if (!m109634.isDecryptStateAny()) {
                                        if (!m109634.isMergeStateAny(true, true)) {
                                            if (m109634.isForceMergeAllowed()) {
                                                popupMenu.getMenu().findItem(R.id.action_force_merge).setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(true);
                                            if (!m109634.isBlob() && !m109634.isM3u8()) {
                                                popupMenu.getMenu().findItem(R.id.action_export_download).setVisible(true);
                                            }
                                            if (m109634.getFinished() <= 0) {
                                                popupMenu.getMenu().findItem(R.id.action_resume).setTitle(aVar5.getString(R.string.start));
                                                popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible((m109634.isSecureUri() || m109634.isMega() || m109634.isAudioVideo()) ? false : true);
                                            if (!m109634.isMovingOrDecryptingAny()) {
                                                MenuItem findItem32222222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                                findItem32222222.setTitle(R.string.rename_file);
                                                findItem32222222.setVisible(true);
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                            }
                                            if (m109634.isBlob()) {
                                            }
                                            if (!m109634.isSplitFileType()) {
                                            }
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                            popupMenu.show();
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_merge).setVisible(true);
                                        if (m109634.isMergeInitialState() && m109634.isNotDownloadingOnPhoneStorage(aVar5.getActivity())) {
                                            findItem2 = popupMenu.getMenu().findItem(R.id.action_merge_phone_storage);
                                            findItem2.setTitle(d43.m4451(aVar5.getActivity(), R.string.merge_file_on_x, aVar5.getString(R.string.phone_storage)));
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                        popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                        if (!m109634.isMovingOrDecryptingAny() && !m109634.isTorrent()) {
                                            MenuItem findItem322222222 = popupMenu.getMenu().findItem(R.id.action_copy_move_rename);
                                            findItem322222222.setTitle(R.string.rename_file);
                                            findItem322222222.setVisible(true);
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                        if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                            popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(!m109634.isScheduled());
                                            popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(m109634.isScheduled());
                                        }
                                        if (m109634.isBlob()) {
                                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_refresh_browser).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_change_settings).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_add_scheduler).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_remove_scheduler).setVisible(false);
                                        }
                                        if (!m109634.isSplitFileType() || m109634.isMpd()) {
                                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                        }
                                        popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                        popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                        popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                        popupMenu.show();
                                    }
                                    findItem2 = popupMenu.getMenu().findItem(R.id.action_decrypt);
                                    findItem2.setVisible(true);
                                    popupMenu.getMenu().findItem(R.id.action_resume).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                                    if (!m109634.isMovingOrDecryptingAny()) {
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                                    if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                                    }
                                    if (m109634.isBlob()) {
                                    }
                                    if (!m109634.isSplitFileType()) {
                                    }
                                    popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                                    popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                                    popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                                    popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                                    popupMenu.show();
                                }
                                popupMenu.getMenu().findItem(R.id.action_copy_move_rename).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_open).setVisible(true);
                                popupMenu.getMenu().findItem(R.id.action_share).setVisible(!m109634.isDirIsFolder());
                                findItem = popupMenu.getMenu().findItem(R.id.action_resume);
                            }
                            findItem.setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_refresh).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_update_referrer).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_force_start).setVisible((m109634.isWifiOnly() || m109634.isFinished() || m109634.isBlob() || m109634.isMergeStateAny(true, true) || m109634.isDecryptStateAny() || d43.m4288(aVar5.getActivity().getApplicationContext())) ? false : true);
                            if (m109634.isSchedulable(aVar5.getActivity().getApplicationContext())) {
                            }
                            if (m109634.isBlob()) {
                            }
                            if (!m109634.isSplitFileType()) {
                            }
                            popupMenu.getMenu().findItem(R.id.action_redownload).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_redownload_additional).setVisible(false);
                            popupMenu.getMenu().findItem(R.id.action_update_decryption_key).setVisible(m109634.isDecryptionKeyUpdateAllowed());
                            popupMenu.getMenu().findItem(R.id.action_copy_url).setVisible(!m109634.isSecureUri());
                            popupMenu.setOnMenuItemClickListener(new ig1(b2Var, m109634, 4));
                            popupMenu.show();
                        }
                    }
                }
            }
        });
        view.setOnLongClickListener(new c4(this, 9));
    }
}
