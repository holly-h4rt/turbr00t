package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.activity.ReadingActivity;
import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.activity.TextViewerActivity;
import acr.browser.lightning.adapters.ActionableAdapter;
import acr.browser.lightning.adapters.AppListAdapter;
import acr.browser.lightning.adapters.SearchableAdapter;
import acr.browser.lightning.adapters.ShortcutMenuStripAdapter;
import acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet;
import acr.browser.lightning.bottomsheets.PopupBottomSheet;
import acr.browser.lightning.view.IDMMenu;
import acr.browser.lightning.view.SettingsSearchAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import androidx.media3.ui.PlayerControlView;
import com.google.android.material.button.MaterialButtonGroup;
import com.google.android.material.snackbar.Snackbar;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.SeekPreference;
import idm.internet.download.manager.TorrentDetails;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.regex.Matcher;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class n2 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9965;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f9966;

    public /* synthetic */ n2(Object obj, int i2) {
        this.f9965 = i2;
        this.f9966 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02da, code lost:
    
        if (r13.equals("nav_year_selection") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0111, code lost:
    
        if (r12.f17995 == 0) goto L57;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Archive archive;
        xg0 hVar;
        boolean z;
        androidx.recyclerview.widget.m mVar;
        ValueAnimator valueAnimator;
        String valueOf;
        int i2 = this.f9965;
        Object obj = this.f9966;
        char c = 3;
        int i3 = 6;
        Uri uri = null;
        int i4 = 4;
        int i5 = 0;
        int i6 = 1;
        try {
            switch (i2) {
                case 0:
                    ActionableAdapter.ViewHolder.m1162((ActionableAdapter.ViewHolder) obj, view);
                    return;
                case 1:
                    AppListAdapter.ViewHolder.m1167((AppListAdapter.ViewHolder) obj, view);
                    return;
                case 2:
                    Archive archive2 = (Archive) obj;
                    int i7 = Archive.f17556;
                    int size = ((LinkedHashMap) archive2.f17560.f8278).size();
                    archive = archive2;
                    if (size > 0) {
                        archive2.f17560.clearSelection();
                        return;
                    }
                    archive.finish();
                    return;
                case 3:
                    BadFiltersManagement badFiltersManagement = (BadFiltersManagement) obj;
                    int i8 = BadFiltersManagement.f17562;
                    e4 e4Var = badFiltersManagement.f17565;
                    archive = badFiltersManagement;
                    if (e4Var != null) {
                        archive = badFiltersManagement;
                        if (((LinkedHashMap) e4Var.f4833).size() > 0) {
                            badFiltersManagement.f17565.clearSelection();
                            return;
                        }
                    }
                    archive.finish();
                    return;
                case 4:
                    ((BrowserActivity.LinkAdapter.SelectionViewHolder) obj).lambda$new$0(view);
                    return;
                case 5:
                    ((BrowserHistoryActivity) obj).lambda$onCreate$0(view);
                    return;
                case 6:
                    IDMMenu.m1863((IDMMenu) obj, view);
                    return;
                case 7:
                    int i9 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                    Activity activity = ((IDMSettingsActivity.AdvancePreferenceFragment) obj).getActivity();
                    if (activity != 0) {
                        hVar = new idm.internet.download.manager.h((c01) activity, activity.getApplicationContext(), activity);
                        hVar.execute();
                        return;
                    }
                    return;
                case 8:
                    c01 c01Var = (c01) obj;
                    Activity activity2 = c01Var.getActivity2();
                    hVar = new j60(activity2, activity2, c01Var);
                    hVar.execute();
                    return;
                case 9:
                    MaterialButtonGroup.m2840((MaterialButtonGroup) obj, view);
                    return;
                case 10:
                    io1 io1Var = (io1) obj;
                    to1 to1Var = io1Var.f7377;
                    ArrayList arrayList = to1Var.f14205;
                    int adapterPosition = io1Var.getAdapterPosition();
                    if (adapterPosition >= 0) {
                        uo1 uo1Var = (uo1) arrayList.get(adapterPosition);
                        if (to1Var.f14207) {
                            z = !uo1Var.f14799;
                            uo1Var.f14799 = z;
                        } else {
                            z = !uo1Var.f14798;
                        }
                        uo1Var.f14798 = z;
                        d43.m4566(view.getContext()).m7591(uo1Var.f14793, uo1Var.f14798);
                        to1Var.notifyItemChanged(adapterPosition);
                        int i10 = adapterPosition + 1;
                        for (int i11 = i10; i11 < arrayList.size(); i11++) {
                            uo1 uo1Var2 = (uo1) arrayList.get(i11);
                            if (uo1Var2.f14794 == 1) {
                                int i12 = (i11 - adapterPosition) - 1;
                                if (i12 > 0) {
                                    to1Var.notifyItemRangeChanged(i10, i12);
                                    return;
                                }
                                return;
                            }
                            uo1Var2.f14798 = uo1Var.f14798;
                            if (to1Var.f14207) {
                                uo1Var2.f14799 = uo1Var.f14798;
                            }
                        }
                        int size2 = (arrayList.size() - adapterPosition) - 1;
                        if (size2 > 0) {
                            to1Var.notifyItemRangeChanged(i10, size2);
                            return;
                        }
                        return;
                    }
                    return;
                case 11:
                    qo1 qo1Var = (qo1) obj;
                    int adapterPosition2 = qo1Var.getAdapterPosition();
                    if (adapterPosition2 >= 0) {
                        to1 to1Var2 = qo1Var.f12420;
                        uo1 uo1Var3 = (uo1) to1Var2.f14205.get(adapterPosition2);
                        MainActivity mainActivity = to1Var2.f14208;
                        if (mainActivity != null) {
                            String str = uo1Var3.f14795;
                            int i13 = MainActivity.f17890;
                            if (!TextUtils.isEmpty(str)) {
                                str.getClass();
                                switch (str.hashCode()) {
                                    case -2022413149:
                                        if (str.equals("nav_photo_selection")) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1985040383:
                                        if (str.equals("nav_other_selection")) {
                                            c = 1;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1506883727:
                                        if (str.equals("nav_month_selection")) {
                                            c = 2;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1386510682:
                                        break;
                                    case -970261526:
                                        if (str.equals("nav_compressed_selection")) {
                                            c = 4;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -781403220:
                                        if (str.equals("nav_video_selection")) {
                                            c = 5;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -601307455:
                                        if (str.equals("nav_subtitle_selection")) {
                                            c = 6;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -165304931:
                                        if (str.equals("nav_week_selection")) {
                                            c = 7;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 17408257:
                                        if (str.equals("nav_torrent_selection")) {
                                            c = '\b';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 94512132:
                                        if (str.equals("nav_document_selection")) {
                                            c = '\t';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 230642258:
                                        if (str.equals("nav_all_selection")) {
                                            c = '\n';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 454100722:
                                        if (str.equals("nav_today_selection")) {
                                            c = 11;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 557387156:
                                        if (str.equals("nav_all_time_selection")) {
                                            c = '\f';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1197401461:
                                        if (str.equals("nav_program_selection")) {
                                            c = '\r';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1557596374:
                                        if (str.equals("nav_music_selection")) {
                                            c = 14;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    default:
                                        c = 65535;
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                    case 1:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case '\b':
                                    case '\t':
                                    case '\n':
                                    case '\r':
                                    case 14:
                                        i5 = 1;
                                        break;
                                    case 2:
                                    case 3:
                                    case 7:
                                    case 11:
                                    case '\f':
                                        i5 = 2;
                                        break;
                                }
                            }
                            mainActivity.m10781(str, i5, true, true);
                            return;
                        }
                        return;
                    }
                    return;
                case 12:
                    ((PasswordAutofillBottomSheet.Callback) obj).onOpenPasswordManager();
                    return;
                case 13:
                    ((PlayerControlView) obj).m2372(!r12.f1332);
                    return;
                case 14:
                    tv1 tv1Var = (tv1) obj;
                    PlayerControlView playerControlView = tv1Var.f14275;
                    int bindingAdapterPosition = tv1Var.getBindingAdapterPosition();
                    View view2 = playerControlView.f1313;
                    if (bindingAdapterPosition == 0) {
                        mVar = playerControlView.f1328;
                    } else {
                        if (bindingAdapterPosition != 1) {
                            playerControlView.f1321.dismiss();
                            return;
                        }
                        mVar = playerControlView.f1323;
                    }
                    view2.getClass();
                    playerControlView.m2374(mVar, view2);
                    return;
                case 15:
                    bw1 bw1Var = (bw1) obj;
                    bw1Var.m3863();
                    if (view.getId() == R.id.exo_overflow_show) {
                        valueAnimator = bw1Var.f3445;
                    } else if (view.getId() != R.id.exo_overflow_hide) {
                        return;
                    } else {
                        valueAnimator = bw1Var.f3446;
                    }
                    valueAnimator.start();
                    return;
                case 16:
                    PopupBottomSheet.m1208((PopupBottomSheet) obj, view);
                    return;
                case 17:
                    ((z81) obj).run();
                    return;
                case 18:
                    ((ReadingActivity) obj).lambda$onCreate$0(view);
                    return;
                case 19:
                    s62 s62Var = (s62) obj;
                    t62 t62Var = s62Var.f13372;
                    t62Var.m9236();
                    int adapterPosition3 = s62Var.getAdapterPosition();
                    t62Var.f13838 = adapterPosition3;
                    v62 v62Var = (v62) t62Var.f13837.get(adapterPosition3);
                    if (!TextUtils.isEmpty(v62Var.f15029)) {
                        try {
                            Ringtone ringtone = RingtoneManager.getRingtone(view.getContext(), Uri.parse(v62Var.f15029));
                            t62Var.f13839 = ringtone;
                            if (ringtone != null) {
                                ringtone.play();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    t62Var.notifyDataSetChanged();
                    return;
                case 20:
                    ((SearchableAdapter.ViewHolder) obj).lambda$new$0(view);
                    return;
                case 21:
                    SeekPreference seekPreference = (SeekPreference) obj;
                    int i14 = SeekPreference.f17991;
                    Activity m4457 = d43.m4457(seekPreference.getContext());
                    if (m4457 == null) {
                        d43.m4315(d43.f4112, view.getContext().getString(R.string.some_error_occurred_try_again), 1);
                        return;
                    }
                    if (seekPreference.f18007) {
                        valueOf = String.valueOf(d43.m4617(seekPreference.f17994, seekPreference.f18008));
                    } else {
                        int i15 = seekPreference.f17998;
                        if (i15 > 1) {
                            int i16 = seekPreference.f17994;
                            if (i16 != 0 || seekPreference.f17995 != 0) {
                                valueOf = String.valueOf(i15 * i16);
                            }
                            valueOf = null;
                        } else {
                            boolean z2 = seekPreference.f17993;
                            int i17 = seekPreference.f17994;
                            if (z2) {
                                if (i17 == 0) {
                                    break;
                                }
                                valueOf = String.valueOf(i17);
                            } else {
                                if (i17 != -1 || seekPreference.f17995 != -1) {
                                    i17++;
                                    valueOf = String.valueOf(i17);
                                }
                                valueOf = null;
                            }
                        }
                    }
                    new ei1(m4457).title(seekPreference.f18007 ? TextUtils.concat(seekPreference.getTitle(), " (KB/s)") : TextUtils.isEmpty(seekPreference.f17997) ? seekPreference.getTitle() : TextUtils.concat(seekPreference.getTitle(), " (", seekPreference.f17997, ")")).input((CharSequence) null, (CharSequence) valueOf, true, (hi1) new ab2(i6)).inputRange(0, 10).inputType(2).negativeText(R.string.action_cancel).positiveText(R.string.action_save).onPositive(new x12(i4, seekPreference, view)).show();
                    return;
                case 22:
                    SettingsSearchAdapter.ViewHolder.m2100((SettingsSearchAdapter.ViewHolder) obj, view);
                    return;
                case 23:
                    ((vd2) obj).dismiss();
                    return;
                case 24:
                    ((ShortcutMenuStripAdapter.ViewHolder) obj).lambda$new$0(view);
                    return;
                case 25:
                    ((ShortcutMenuStripSettingsActivity.ShortcutAdapter) obj).lambda$showSelectionDialog$13(view);
                    return;
                case 26:
                    ((Snackbar) obj).lambda$setCloseIconVisible$1(view);
                    return;
                case 27:
                    ((TextViewerActivity) obj).lambda$onCreate$0(view);
                    return;
                case 28:
                    TorrentDetails torrentDetails = (TorrentDetails) obj;
                    int i18 = TorrentDetails.f18018;
                    torrentDetails.finish();
                    return;
                default:
                    wq2 wq2Var = (wq2) obj;
                    if (wq2Var.m9827().f18019 != null) {
                        String comment = wq2Var.m9827().f18019.getTorrent().getComment();
                        try {
                            if (!d43.m4749(comment)) {
                                ed1 ed1Var = new ed1(comment.replace("\r", ""));
                                while (true) {
                                    if (((Matcher) ed1Var.f4996).find()) {
                                        Uri parse = Uri.parse(ed1Var.m5109());
                                        if (!d43.m4269(parse.getScheme())) {
                                            uri = parse;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused2) {
                        }
                        if (uri != null) {
                            PopupMenu popupMenu = new PopupMenu(wq2Var.getActivity(), view);
                            popupMenu.getMenu().add(1, 1, 1, wq2Var.getString(R.string.open_link_idm_browser, wq2Var.getString(R.string.my_app_name)));
                            popupMenu.getMenu().add(1, 2, 2, wq2Var.getString(R.string.open_link_other_browser));
                            popupMenu.setOnMenuItemClickListener(new x12(i3, wq2Var, uri));
                            popupMenu.show();
                            return;
                        }
                        return;
                    }
                    return;
            }
        } catch (Exception unused3) {
        }
    }
}
