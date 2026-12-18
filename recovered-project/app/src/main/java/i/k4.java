package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.activity.PageResourceListActivity;
import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.bottomsheets.PopupBottomSheet;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import acr.browser.lightning.view.IDMDownloadListener;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class k4 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8165;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f8166;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f8167;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f8168;

    public /* synthetic */ k4(Object obj, Object obj2, Object obj3, int i2) {
        this.f8165 = i2;
        this.f8168 = obj;
        this.f8167 = obj2;
        this.f8166 = obj3;
    }

    public /* synthetic */ k4(Object obj, String str, Object obj2, int i2) {
        this.f8165 = i2;
        this.f8168 = obj;
        this.f8166 = str;
        this.f8167 = obj2;
    }

    public /* synthetic */ k4(String str, DownloadInfo downloadInfo, MaterialEditText materialEditText) {
        this.f8165 = 16;
        this.f8166 = str;
        this.f8168 = downloadInfo;
        this.f8167 = materialEditText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogInterface dialogInterface;
        Intent putExtra;
        String dir;
        int i2 = this.f8165;
        Object obj = this.f8167;
        Object obj2 = this.f8166;
        Object obj3 = this.f8168;
        switch (i2) {
            case 0:
                ((AdblockerSourceManagementActivity) obj3).lambda$setOnClickCopyOptionListener$32((TextView) obj, (String) obj2, view);
                return;
            case 1:
                ((BrowserActivity) obj3).lambda$showAddDialog$194((DownloadInfo) obj, (String) obj2, view);
                return;
            case 2:
                ((BrowserActivity) obj3).lambda$showHideElementFiltersOverlay$105((String) obj2, (HashSet) obj, view);
                return;
            case 3:
                ((BrowserActivity) obj3).lambda$showHideElementFiltersOverlay$106((String) obj2, (Map) obj, view);
                return;
            case 4:
                idm.internet.download.manager.a.m10884((Activity) obj3, (String) obj2, (n9) obj);
                return;
            case 5:
                Activity activity = (Activity) obj3;
                AtomicReference atomicReference = (AtomicReference) obj;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                String str = (String) atomicReference.get();
                if (!TextUtils.isEmpty(str)) {
                    new ei1(activity).canceledOnTouchOutside(false).title(R.string.feedback_device_info).content(str).positiveText(R.string.close).show();
                    return;
                } else if (atomicBoolean.getAndSet(true)) {
                    d43.m4315(activity, activity.getString(R.string.feedback_device_info_loading), 1);
                    return;
                } else {
                    d43.m4244(activity, activity.getString(R.string.feedback_device_info_loading), 1);
                    new d60(activity, atomicBoolean, atomicReference).execute();
                    return;
                }
            case 6:
                IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) obj;
                String str2 = (String) obj2;
                String trim = ((EditText) obj3).getText().toString().trim();
                iDMSettingsActivity.startActivityForResult((d43.m4749(trim) || !new lx0(trim).m7005()) ? new Intent(iDMSettingsActivity, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", str2) : new Intent(iDMSettingsActivity, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", trim), 140);
                return;
            case 7:
                Downloader downloader = (Downloader) obj3;
                dialogInterface = (DialogInterface) obj2;
                int i3 = Downloader.f17708;
                downloader.startActivity(new Intent(downloader.getApplicationContext(), (Class<?>) rz0.m8960(downloader.getApplicationContext(), false)).setData(Uri.parse(((MaterialEditText) obj).getText().toString().trim())).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(268566528));
                break;
            case 8:
                Downloader downloader2 = (Downloader) obj3;
                MaterialEditText materialEditText = (MaterialEditText) obj;
                DownloadInfo downloadInfo = (DownloadInfo) obj2;
                int i4 = Downloader.f17708;
                if (d43.m4747(materialEditText.getText()) || !new lx0(materialEditText.getText().toString()).m7005()) {
                    putExtra = new Intent(downloader2, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140);
                    dir = downloadInfo.getDir();
                } else {
                    putExtra = new Intent(downloader2, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140);
                    dir = materialEditText.getText().toString();
                }
                downloader2.startActivityForResult(putExtra.putExtra("path", dir), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
                return;
            case 9:
                ((GrabberActivity) obj3).lambda$showDialog$27((MaterialEditText) obj, (StringBuilder) obj2, view);
                return;
            case 10:
                ((IDMDownloadListener) obj3).lambda$showAddDialog$7((DownloadInfo) obj, (CheckBox) obj2, view);
                return;
            case 11:
                ((IDMDownloadListener) obj3).lambda$showAddDialog$24((mi1) obj, (CheckBox) obj2, view);
                return;
            case 12:
                ((IDMDownloadListener) obj3).lambda$showAddDialog$11((MaterialEditText) obj, (StringBuilder) obj2, view);
                return;
            case 13:
                ((LightningDialogBuilder) obj3).lambda$showLongPressImageDialog$14((Activity) obj, (MaterialEditText) obj2, view);
                return;
            case 14:
                LightningDialogBuilder.lambda$showLongPressImageDialog$15((MaterialEditText) obj3, (Activity) obj, (String) obj2, view);
                return;
            case 15:
                MainActivity mainActivity = (MainActivity) obj3;
                dialogInterface = (DialogInterface) obj2;
                int i5 = MainActivity.f17890;
                mainActivity.startActivityForResult(new Intent(mainActivity.getApplicationContext(), (Class<?>) rz0.m8960(mainActivity.getApplicationContext(), false)).setData(Uri.parse(((MaterialEditText) obj).getText().toString().trim())).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(131072), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor);
                break;
            case 16:
                int i6 = MainActivity.f17890;
                String m4466 = d43.m4466((String) obj2);
                ((DownloadInfo) obj3).setUri(m4466);
                ((MaterialEditText) obj).setTextProgrammatically(m4466);
                return;
            case 17:
                ((MultiPostSocialMediaDownloadDialog) obj3).lambda$showDialog$2((Activity) obj, (MaterialEditText) obj2, view);
                return;
            case 18:
                ((PageResourceListActivity) obj3).lambda$setOnClickCopyOptionListener$6((TextView) obj, (String) obj2, view);
                return;
            case 19:
                ((PasswordManagerActivity) obj3).lambda$showPinDialog$12((mi1) obj, (Runnable) obj2, view);
                return;
            case 20:
                PopupBottomSheet.m1210((PopupBottomSheet) obj3, (q) obj, (View) obj2, view);
                return;
            case 21:
                ((PreviewBottomSheet) obj3).lambda$onCreateSheetView$8((Activity) obj, (ImageView) obj2, view);
                return;
            case 22:
                wr2 wr2Var = (wr2) obj3;
                CheckBox checkBox = (CheckBox) obj;
                CheckBox checkBox2 = (CheckBox) obj2;
                lr2 lr2Var = wr2Var.f15889;
                if (wr2Var.m9834().f18019 != null) {
                    if (wr2Var.m9834().f18019.isTorrentFileSelectionLocked()) {
                        d43.m4315(wr2Var.getActivity(), wr2Var.getString(R.string.err_pause_torrent), 1);
                        return;
                    }
                    checkBox.setChecked(wr2Var.m9834().f18019.getTorrent().isSequential());
                    wr2Var.m9834().f18019.getTorrent().resetFolderView();
                    wr2Var.f15885.m9543();
                    wr2Var.f15885.m9542();
                    wr2Var.f15885.f14832 = "";
                    wr2Var.f15885.addAll(checkBox2.isChecked() ? wr2Var.m9834().f18019.getTorrent().getFilesListForPath("", lr2Var) : wr2Var.m9834().f18019.getTorrent().getFilesList(lr2Var));
                    wr2Var.f15885.m9537();
                    return;
                }
                return;
            default:
                lz2 lz2Var = (lz2) obj3;
                lz2Var.getClass();
                p7.m8078().m8121(new z81(lz2Var, obj2, (String) obj, 12));
                return;
        }
        dialogInterface.dismiss();
    }
}
