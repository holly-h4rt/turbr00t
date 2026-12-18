package i;

import acr.browser.lightning.view.FileNameView;
import android.net.Uri;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.util.Credential;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jb0 implements TextWatcher {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ View f7668;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ TextView f7669;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f7670;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7671;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f7672;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ List f7673;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f7674;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f7675;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7676;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ TextView f7677;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ Downloader f7678;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7679;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7680;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f7681;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ mi1 f7682;

    public jb0(Downloader downloader, MaterialEditText materialEditText, DownloadInfo downloadInfo, AtomicBoolean atomicBoolean, List list, View view, TextView textView, AppCompatButton appCompatButton, AppCompatButton appCompatButton2, mi1 mi1Var, TextView textView2, FileNameView fileNameView, MaterialEditText materialEditText2, MaterialEditText materialEditText3, CheckBox checkBox) {
        this.f7678 = downloader;
        this.f7671 = materialEditText;
        this.f7672 = downloadInfo;
        this.f7674 = atomicBoolean;
        this.f7673 = list;
        this.f7668 = view;
        this.f7669 = textView;
        this.f7670 = appCompatButton;
        this.f7681 = appCompatButton2;
        this.f7682 = mi1Var;
        this.f7677 = textView2;
        this.f7675 = fileNameView;
        this.f7676 = materialEditText2;
        this.f7679 = materialEditText3;
        this.f7680 = checkBox;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        AtomicBoolean atomicBoolean = this.f7674;
        Downloader downloader = this.f7678;
        DownloadInfo downloadInfo = this.f7672;
        if (this.f7671.isProgrammaticChange()) {
            return;
        }
        try {
            if (!downloadInfo.getUri().equals(editable.toString())) {
                downloadInfo.setTorrent(null);
            }
        } catch (Throwable unused) {
        }
        try {
            String trim = editable.toString().trim();
            Uri parse = Uri.parse(trim);
            atomicBoolean.set((parse == null || parse.getScheme() == null || !parse.getScheme().equalsIgnoreCase("magnet")) ? false : true);
            if (atomicBoolean.get()) {
                if (!downloadInfo.isTorrent()) {
                    Torrent torrent = new Torrent();
                    downloadInfo.setTorrent(torrent);
                    torrent.setSequential(d43.m4567(downloader.getApplicationContext()).f11080);
                }
                d43.m4228(downloadInfo, trim);
            }
        } catch (Exception unused2) {
        }
        try {
            downloadInfo.setConnectOk(false);
            downloadInfo.setConnecting(false);
            downloadInfo.setAudioUri("");
            downloadInfo.resetDynamicData(true, false);
            this.f7673.clear();
            downloadInfo.setM3u8DecryptionKeyRequired(false);
            View view = this.f7668;
            int i2 = Downloader.f17708;
            if (view != null && view.getVisibility() != 8) {
                view.setVisibility(8);
            }
            this.f7669.setText(downloader.getString(R.string.link) + ":");
            this.f7670.setVisibility(8);
            this.f7681.setVisibility(8);
            mi1 mi1Var = this.f7682;
            mi1Var.m7278(downloader.getString(R.string.connect));
            mi1Var.m7277(downloader.getString(R.string.add));
            this.f7677.setText(downloader.getString(R.string.size_1) + ":");
            this.f7675.setFileName("");
            boolean m4431 = d43.m4431(d43.m4508(editable.toString()), d43.m4508(downloadInfo.getUri()));
            MaterialEditText materialEditText = this.f7676;
            MaterialEditText materialEditText2 = this.f7679;
            if (!m4431 || materialEditText.getText().length() == 0 || materialEditText2.getText().length() == 0) {
                Credential m4478 = d43.m4478(editable.toString());
                CheckBox checkBox = this.f7680;
                if (m4478 != null) {
                    materialEditText.setTextProgrammatically(m4478.getUsername());
                    materialEditText2.setTextProgrammatically(m4478.getPassword());
                    checkBox.setChecked(m4478.isUse4SubDomain());
                } else {
                    materialEditText.setTextProgrammatically("");
                    materialEditText2.setTextProgrammatically("");
                    checkBox.setChecked(false);
                }
            }
        } catch (Throwable unused3) {
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
