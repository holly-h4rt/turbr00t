package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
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
import idm.internet.download.manager.MainActivity;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yd1 implements TextWatcher {
    public final /* synthetic */ CheckBox O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ List f16708;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ View f16709;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ TextView f16710;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f16711;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f16712;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16713;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f16714;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16715;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ TextView f16716;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f16717;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f16718;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f16719;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f16720;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f16721;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f16722;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f16723;

    public yd1(MainActivity mainActivity, MaterialEditText materialEditText, DownloadInfo downloadInfo, AtomicBoolean atomicBoolean, boolean z, List list, View view, TextView textView, AppCompatButton appCompatButton, AppCompatButton appCompatButton2, mi1 mi1Var, CheckBox checkBox, TextView textView2, FileNameView fileNameView, MaterialEditText materialEditText2, MaterialEditText materialEditText3, CheckBox checkBox2) {
        this.f16719 = mainActivity;
        this.f16711 = materialEditText;
        this.f16712 = downloadInfo;
        this.f16714 = atomicBoolean;
        this.f16713 = z;
        this.f16708 = list;
        this.f16709 = view;
        this.f16710 = textView;
        this.f16722 = appCompatButton;
        this.f16723 = appCompatButton2;
        this.f16717 = mi1Var;
        this.f16715 = checkBox;
        this.f16716 = textView2;
        this.f16720 = fileNameView;
        this.f16721 = materialEditText2;
        this.f16718 = materialEditText3;
        this.O = checkBox2;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        CheckBox checkBox = this.f16715;
        AtomicBoolean atomicBoolean = this.f16714;
        MainActivity mainActivity = this.f16719;
        DownloadInfo downloadInfo = this.f16712;
        if (this.f16711.isProgrammaticChange()) {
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
                    torrent.setSequential(d43.m4567(mainActivity.getApplicationContext()).f11080);
                }
                d43.m4228(downloadInfo, trim);
            }
        } catch (Exception unused2) {
        }
        try {
            downloadInfo.setConnectOk(false);
            downloadInfo.setConnecting(false);
            downloadInfo.setAudioUri("");
            downloadInfo.resetDynamicData(true, this.f16713);
            this.f16708.clear();
            downloadInfo.setM3u8DecryptionKeyRequired(false);
            MyAppCompatActivity.setVisibility(this.f16709, 8);
            this.f16710.setText(mainActivity.getString(R.string.link) + ":");
            this.f16722.setVisibility(8);
            this.f16723.setVisibility(8);
            mi1 mi1Var = this.f16717;
            mi1Var.m7278(mainActivity.getString(checkBox.isChecked() ? R.string.start : R.string.connect));
            mi1Var.m7277(checkBox.isChecked() ? null : mainActivity.getString(R.string.add));
            this.f16716.setText(mainActivity.getString(R.string.size_1) + ":");
            this.f16720.setFileName("");
            boolean m4431 = d43.m4431(d43.m4508(editable.toString()), d43.m4508(downloadInfo.getUri()));
            MaterialEditText materialEditText = this.f16721;
            MaterialEditText materialEditText2 = this.f16718;
            if (!m4431 || materialEditText.getText().length() == 0 || materialEditText2.getText().length() == 0) {
                Credential m4478 = d43.m4478(editable.toString());
                CheckBox checkBox2 = this.O;
                if (m4478 != null) {
                    materialEditText.setTextProgrammatically(m4478.getUsername());
                    materialEditText2.setTextProgrammatically(m4478.getPassword());
                    checkBox2.setChecked(m4478.isUse4SubDomain());
                } else {
                    materialEditText.setTextProgrammatically("");
                    materialEditText2.setTextProgrammatically("");
                    checkBox2.setChecked(false);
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
