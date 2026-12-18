package i;

import acr.browser.lightning.view.FileNameView;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.FolderPicker;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ib {
    public boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final CheckBox f7128;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final CheckBox f7129;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final CheckBox f7130;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final MaterialEditText f7131;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final View f7132;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final FileNameView f7133;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final TextView f7134;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final CheckBox f7135;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final View f7136;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final View f7137;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final TextView f7138;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final AtomicBoolean f7139;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final MaterialEditText f7140;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final MaterialProgressBar f7141;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final MaterialEditText f7142;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final MaterialEditText f7143;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Context f7144;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Downloader f7145;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final DownloadInfo f7146;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final y3 f7147;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public hb f7148;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f7149;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final ta f7150;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final mi1 f7151;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final StringBuilder f7153;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final CheckBox f7155;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f7156;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f7157;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final CheckBox f7160;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final CheckBox f7161;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final ExecutorService f7154 = Executors.newSingleThreadExecutor();

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final AtomicReference f7158 = new AtomicReference();

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final AtomicBoolean f7159 = new AtomicBoolean(false);

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final za f7152 = new za(this);

    public ib(Downloader downloader, DownloadInfo downloadInfo, AtomicBoolean atomicBoolean, z80 z80Var, ta taVar, y3 y3Var) {
        View view;
        final int i2 = 0;
        this.f7150 = taVar;
        this.f7147 = y3Var;
        this.f7145 = downloader;
        Context applicationContext = downloader.getApplicationContext();
        this.f7144 = applicationContext;
        this.f7146 = downloadInfo;
        this.f7139 = atomicBoolean;
        final int i3 = 3;
        final int i4 = 1;
        final int i5 = 4;
        downloadInfo.setLinkType(3).setSplitFileType(true).setType(4);
        downloadInfo.setConnectOk(false);
        downloadInfo.setConnecting(false);
        View inflate = downloader.getLayoutInflater().inflate(R.layout.new_download_audio_video, (ViewGroup) null, false);
        this.f7137 = inflate;
        rz0.m9074(downloader, inflate);
        rz0.m9070(inflate);
        this.f7138 = (TextView) inflate.findViewById(R.id.errorMessage);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.video_link);
        this.f7142 = materialEditText;
        MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.audio_link);
        this.f7143 = materialEditText2;
        MaterialEditText materialEditText3 = (MaterialEditText) inflate.findViewById(R.id.referrer);
        this.f7140 = materialEditText3;
        this.f7141 = (MaterialProgressBar) inflate.findViewById(R.id.progressWheel);
        FileNameView fileNameView = (FileNameView) inflate.findViewById(R.id.file_name_layout);
        this.f7133 = fileNameView;
        this.f7134 = (TextView) inflate.findViewById(R.id.size);
        this.f7131 = (MaterialEditText) inflate.findViewById(R.id.location);
        this.f7132 = inflate.findViewById(R.id.fmDestBrowse);
        this.f7136 = inflate.findViewById(R.id.fmDestRecent);
        this.f7135 = (CheckBox) inflate.findViewById(R.id.cbWifi);
        this.f7128 = (CheckBox) inflate.findViewById(R.id.cbRetry);
        this.f7129 = (CheckBox) inflate.findViewById(R.id.cbProxy);
        this.f7130 = (CheckBox) inflate.findViewById(R.id.cbHidden);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cbAdvanceDownload);
        this.f7160 = checkBox;
        this.f7161 = (CheckBox) inflate.findViewById(R.id.cbSdcard);
        this.f7155 = (CheckBox) inflate.findViewById(R.id.cbDisableFileMove);
        this.f7153 = new StringBuilder(d43.m4429(d43.m4567(applicationContext).m7897()));
        checkBox.setChecked(downloadInfo.isAdvanceDownloadMethod());
        materialEditText.setText(downloadInfo.getUri());
        materialEditText2.setText(downloadInfo.getAudioUri());
        materialEditText3.setText(downloadInfo.getRefererAny());
        fileNameView.setFileName(downloadInfo.getName());
        fileNameView.getExtensionView().setEnabled(false);
        final int i6 = 5;
        inflate.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener(this) { // from class: i.ua

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ib f14531;

            {
                this.f14531 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i6;
                ib ibVar = this.f14531;
                int i8 = 0;
                if (i7 == 0) {
                    String m6090 = ibVar.m6090();
                    if (TextUtils.isEmpty(m6090)) {
                        return;
                    }
                    d43.m4235(ibVar.f7145, m6090, null, false);
                    return;
                }
                if (i7 == 1) {
                    ibVar.m6086(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i7 == 2) {
                    ibVar.m6094(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i7 == 3) {
                    p7.m8078().m8122(new z4(2, ibVar, view2));
                    return;
                }
                if (i7 != 4) {
                    Downloader downloader2 = ibVar.f7145;
                    Context context = ibVar.f7144;
                    String m60902 = ibVar.m6090();
                    if (TextUtils.isEmpty(m60902)) {
                        return;
                    }
                    if (d43.m4371(context, m60902, false)) {
                        d43.m4244(context, downloader2.getString(R.string.download_link_copied), 1);
                        return;
                    } else {
                        d43.m4315(context, downloader2.getString(R.string.download_link_not_copied), 1);
                        return;
                    }
                }
                MaterialEditText materialEditText4 = ibVar.f7131;
                DownloadInfo downloadInfo2 = ibVar.f7146;
                hb hbVar = ibVar.f7148;
                if (hbVar == null || hbVar.f6553) {
                    hb hbVar2 = new hb(ibVar.f7145, materialEditText4.getText() != null ? materialEditText4.getText().toString() : "", downloadInfo2.getDir(), ibVar.f7147, new xa(ibVar, i8));
                    ibVar.f7148 = hbVar2;
                    try {
                        ibVar.f7150.execute(hbVar2);
                        return;
                    } catch (RejectedExecutionException unused) {
                        hbVar2.m5789();
                        ibVar.f7148 = null;
                    }
                } else {
                    if (hbVar.f6552) {
                        return;
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    hb hbVar3 = ibVar.f7148;
                    if (uptimeMillis - hbVar3.f6545 < 1000) {
                        return;
                    }
                    hbVar3.f6554 = true;
                    hbVar3.f6552 = true;
                }
                ibVar.m6093(downloadInfo2.getDir());
            }
        });
        inflate.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener(this) { // from class: i.ua

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ib f14531;

            {
                this.f14531 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i2;
                ib ibVar = this.f14531;
                int i8 = 0;
                if (i7 == 0) {
                    String m6090 = ibVar.m6090();
                    if (TextUtils.isEmpty(m6090)) {
                        return;
                    }
                    d43.m4235(ibVar.f7145, m6090, null, false);
                    return;
                }
                if (i7 == 1) {
                    ibVar.m6086(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i7 == 2) {
                    ibVar.m6094(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i7 == 3) {
                    p7.m8078().m8122(new z4(2, ibVar, view2));
                    return;
                }
                if (i7 != 4) {
                    Downloader downloader2 = ibVar.f7145;
                    Context context = ibVar.f7144;
                    String m60902 = ibVar.m6090();
                    if (TextUtils.isEmpty(m60902)) {
                        return;
                    }
                    if (d43.m4371(context, m60902, false)) {
                        d43.m4244(context, downloader2.getString(R.string.download_link_copied), 1);
                        return;
                    } else {
                        d43.m4315(context, downloader2.getString(R.string.download_link_not_copied), 1);
                        return;
                    }
                }
                MaterialEditText materialEditText4 = ibVar.f7131;
                DownloadInfo downloadInfo2 = ibVar.f7146;
                hb hbVar = ibVar.f7148;
                if (hbVar == null || hbVar.f6553) {
                    hb hbVar2 = new hb(ibVar.f7145, materialEditText4.getText() != null ? materialEditText4.getText().toString() : "", downloadInfo2.getDir(), ibVar.f7147, new xa(ibVar, i8));
                    ibVar.f7148 = hbVar2;
                    try {
                        ibVar.f7150.execute(hbVar2);
                        return;
                    } catch (RejectedExecutionException unused) {
                        hbVar2.m5789();
                        ibVar.f7148 = null;
                    }
                } else {
                    if (hbVar.f6552) {
                        return;
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    hb hbVar3 = ibVar.f7148;
                    if (uptimeMillis - hbVar3.f6545 < 1000) {
                        return;
                    }
                    hbVar3.f6554 = true;
                    hbVar3.f6552 = true;
                }
                ibVar.m6093(downloadInfo2.getDir());
            }
        });
        View findViewById = inflate.findViewById(R.id.linkStream);
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: i.ua

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ib f14531;

            {
                this.f14531 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i4;
                ib ibVar = this.f14531;
                int i8 = 0;
                if (i7 == 0) {
                    String m6090 = ibVar.m6090();
                    if (TextUtils.isEmpty(m6090)) {
                        return;
                    }
                    d43.m4235(ibVar.f7145, m6090, null, false);
                    return;
                }
                if (i7 == 1) {
                    ibVar.m6086(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i7 == 2) {
                    ibVar.m6094(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i7 == 3) {
                    p7.m8078().m8122(new z4(2, ibVar, view2));
                    return;
                }
                if (i7 != 4) {
                    Downloader downloader2 = ibVar.f7145;
                    Context context = ibVar.f7144;
                    String m60902 = ibVar.m6090();
                    if (TextUtils.isEmpty(m60902)) {
                        return;
                    }
                    if (d43.m4371(context, m60902, false)) {
                        d43.m4244(context, downloader2.getString(R.string.download_link_copied), 1);
                        return;
                    } else {
                        d43.m4315(context, downloader2.getString(R.string.download_link_not_copied), 1);
                        return;
                    }
                }
                MaterialEditText materialEditText4 = ibVar.f7131;
                DownloadInfo downloadInfo2 = ibVar.f7146;
                hb hbVar = ibVar.f7148;
                if (hbVar == null || hbVar.f6553) {
                    hb hbVar2 = new hb(ibVar.f7145, materialEditText4.getText() != null ? materialEditText4.getText().toString() : "", downloadInfo2.getDir(), ibVar.f7147, new xa(ibVar, i8));
                    ibVar.f7148 = hbVar2;
                    try {
                        ibVar.f7150.execute(hbVar2);
                        return;
                    } catch (RejectedExecutionException unused) {
                        hbVar2.m5789();
                        ibVar.f7148 = null;
                    }
                } else {
                    if (hbVar.f6552) {
                        return;
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    hb hbVar3 = ibVar.f7148;
                    if (uptimeMillis - hbVar3.f6545 < 1000) {
                        return;
                    }
                    hbVar3.f6554 = true;
                    hbVar3.f6552 = true;
                }
                ibVar.m6093(downloadInfo2.getDir());
            }
        });
        findViewById.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: i.va

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ib f15089;

            {
                this.f15089 = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                int i7 = i2;
                ib ibVar = this.f15089;
                if (i7 != 0) {
                    ibVar.m6094(d43.m4649(ibVar.f7143), true);
                } else {
                    ibVar.m6086(d43.m4649(ibVar.f7143), true);
                }
                return true;
            }
        });
        View findViewById2 = inflate.findViewById(R.id.preview_audio_video);
        final int i7 = 2;
        findViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: i.ua

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ib f14531;

            {
                this.f14531 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i72 = i7;
                ib ibVar = this.f14531;
                int i8 = 0;
                if (i72 == 0) {
                    String m6090 = ibVar.m6090();
                    if (TextUtils.isEmpty(m6090)) {
                        return;
                    }
                    d43.m4235(ibVar.f7145, m6090, null, false);
                    return;
                }
                if (i72 == 1) {
                    ibVar.m6086(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i72 == 2) {
                    ibVar.m6094(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i72 == 3) {
                    p7.m8078().m8122(new z4(2, ibVar, view2));
                    return;
                }
                if (i72 != 4) {
                    Downloader downloader2 = ibVar.f7145;
                    Context context = ibVar.f7144;
                    String m60902 = ibVar.m6090();
                    if (TextUtils.isEmpty(m60902)) {
                        return;
                    }
                    if (d43.m4371(context, m60902, false)) {
                        d43.m4244(context, downloader2.getString(R.string.download_link_copied), 1);
                        return;
                    } else {
                        d43.m4315(context, downloader2.getString(R.string.download_link_not_copied), 1);
                        return;
                    }
                }
                MaterialEditText materialEditText4 = ibVar.f7131;
                DownloadInfo downloadInfo2 = ibVar.f7146;
                hb hbVar = ibVar.f7148;
                if (hbVar == null || hbVar.f6553) {
                    hb hbVar2 = new hb(ibVar.f7145, materialEditText4.getText() != null ? materialEditText4.getText().toString() : "", downloadInfo2.getDir(), ibVar.f7147, new xa(ibVar, i8));
                    ibVar.f7148 = hbVar2;
                    try {
                        ibVar.f7150.execute(hbVar2);
                        return;
                    } catch (RejectedExecutionException unused) {
                        hbVar2.m5789();
                        ibVar.f7148 = null;
                    }
                } else {
                    if (hbVar.f6552) {
                        return;
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    hb hbVar3 = ibVar.f7148;
                    if (uptimeMillis - hbVar3.f6545 < 1000) {
                        return;
                    }
                    hbVar3.f6554 = true;
                    hbVar3.f6552 = true;
                }
                ibVar.m6093(downloadInfo2.getDir());
            }
        });
        findViewById2.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: i.va

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ib f15089;

            {
                this.f15089 = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                int i72 = i4;
                ib ibVar = this.f15089;
                if (i72 != 0) {
                    ibVar.m6094(d43.m4649(ibVar.f7143), true);
                } else {
                    ibVar.m6086(d43.m4649(ibVar.f7143), true);
                }
                return true;
            }
        });
        if (downloadInfo.isSecureUri()) {
            int[] iArr = {R.id.video_link, R.id.video_link_label, R.id.video_link_toggle, R.id.audio_link, R.id.audio_link_label, R.id.audio_link_toggle, R.id.linkCopy, R.id.linkShare, R.id.linkStream};
            int i8 = 0;
            while (true) {
                view = this.f7137;
                if (i8 >= 9) {
                    break;
                }
                view.findViewById(iArr[i8]).setVisibility(8);
                i8++;
            }
            ((TextView) view.findViewById(R.id.linkText)).setText(R.string.this_is_secure_url);
        }
        TextView textView = (TextView) this.f7137.findViewById(R.id.download_location);
        MaterialEditText materialEditText4 = this.f7131;
        materialEditText4.addTextChangedListener(new bb(this, textView, i2));
        materialEditText4.setTextProgrammatically(this.f7146.getDir());
        this.f7136.setOnClickListener(new View.OnClickListener(this) { // from class: i.ua

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ib f14531;

            {
                this.f14531 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i72 = i3;
                ib ibVar = this.f14531;
                int i82 = 0;
                if (i72 == 0) {
                    String m6090 = ibVar.m6090();
                    if (TextUtils.isEmpty(m6090)) {
                        return;
                    }
                    d43.m4235(ibVar.f7145, m6090, null, false);
                    return;
                }
                if (i72 == 1) {
                    ibVar.m6086(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i72 == 2) {
                    ibVar.m6094(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i72 == 3) {
                    p7.m8078().m8122(new z4(2, ibVar, view2));
                    return;
                }
                if (i72 != 4) {
                    Downloader downloader2 = ibVar.f7145;
                    Context context = ibVar.f7144;
                    String m60902 = ibVar.m6090();
                    if (TextUtils.isEmpty(m60902)) {
                        return;
                    }
                    if (d43.m4371(context, m60902, false)) {
                        d43.m4244(context, downloader2.getString(R.string.download_link_copied), 1);
                        return;
                    } else {
                        d43.m4315(context, downloader2.getString(R.string.download_link_not_copied), 1);
                        return;
                    }
                }
                MaterialEditText materialEditText42 = ibVar.f7131;
                DownloadInfo downloadInfo2 = ibVar.f7146;
                hb hbVar = ibVar.f7148;
                if (hbVar == null || hbVar.f6553) {
                    hb hbVar2 = new hb(ibVar.f7145, materialEditText42.getText() != null ? materialEditText42.getText().toString() : "", downloadInfo2.getDir(), ibVar.f7147, new xa(ibVar, i82));
                    ibVar.f7148 = hbVar2;
                    try {
                        ibVar.f7150.execute(hbVar2);
                        return;
                    } catch (RejectedExecutionException unused) {
                        hbVar2.m5789();
                        ibVar.f7148 = null;
                    }
                } else {
                    if (hbVar.f6552) {
                        return;
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    hb hbVar3 = ibVar.f7148;
                    if (uptimeMillis - hbVar3.f6545 < 1000) {
                        return;
                    }
                    hbVar3.f6554 = true;
                    hbVar3.f6552 = true;
                }
                ibVar.m6093(downloadInfo2.getDir());
            }
        });
        this.f7132.setOnClickListener(new View.OnClickListener(this) { // from class: i.ua

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ib f14531;

            {
                this.f14531 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i72 = i5;
                ib ibVar = this.f14531;
                int i82 = 0;
                if (i72 == 0) {
                    String m6090 = ibVar.m6090();
                    if (TextUtils.isEmpty(m6090)) {
                        return;
                    }
                    d43.m4235(ibVar.f7145, m6090, null, false);
                    return;
                }
                if (i72 == 1) {
                    ibVar.m6086(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i72 == 2) {
                    ibVar.m6094(d43.m4649(ibVar.f7142), false);
                    return;
                }
                if (i72 == 3) {
                    p7.m8078().m8122(new z4(2, ibVar, view2));
                    return;
                }
                if (i72 != 4) {
                    Downloader downloader2 = ibVar.f7145;
                    Context context = ibVar.f7144;
                    String m60902 = ibVar.m6090();
                    if (TextUtils.isEmpty(m60902)) {
                        return;
                    }
                    if (d43.m4371(context, m60902, false)) {
                        d43.m4244(context, downloader2.getString(R.string.download_link_copied), 1);
                        return;
                    } else {
                        d43.m4315(context, downloader2.getString(R.string.download_link_not_copied), 1);
                        return;
                    }
                }
                MaterialEditText materialEditText42 = ibVar.f7131;
                DownloadInfo downloadInfo2 = ibVar.f7146;
                hb hbVar = ibVar.f7148;
                if (hbVar == null || hbVar.f6553) {
                    hb hbVar2 = new hb(ibVar.f7145, materialEditText42.getText() != null ? materialEditText42.getText().toString() : "", downloadInfo2.getDir(), ibVar.f7147, new xa(ibVar, i82));
                    ibVar.f7148 = hbVar2;
                    try {
                        ibVar.f7150.execute(hbVar2);
                        return;
                    } catch (RejectedExecutionException unused) {
                        hbVar2.m5789();
                        ibVar.f7148 = null;
                    }
                } else {
                    if (hbVar.f6552) {
                        return;
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    hb hbVar3 = ibVar.f7148;
                    if (uptimeMillis - hbVar3.f6545 < 1000) {
                        return;
                    }
                    hbVar3.f6554 = true;
                    hbVar3.f6552 = true;
                }
                ibVar.m6093(downloadInfo2.getDir());
            }
        });
        CheckBox checkBox2 = this.f7155;
        CheckBox checkBox3 = this.f7161;
        CheckBox checkBox4 = this.f7130;
        Context context = this.f7144;
        int m4483 = d43.m4483(context);
        CheckBox checkBox5 = this.f7135;
        checkBox5.m2624(m4483);
        checkBox5.setTextColor(m4483);
        DownloadInfo downloadInfo2 = this.f7146;
        checkBox5.setChecked(downloadInfo2.isWifiOnly());
        this.f7128.setChecked(downloadInfo2.isRetry());
        this.f7129.setChecked(downloadInfo2.isProxy());
        if (!TextUtils.isEmpty(d43.m4567(context).f11188)) {
            checkBox2.setVisibility(0);
            checkBox2.setChecked(!d43.m4567(context).m7948(false));
        }
        if (d43.m4567(context).f11004) {
            downloadInfo2.setHidden(false);
            checkBox4.setChecked(false);
            checkBox4.setVisibility(8);
        } else {
            checkBox4.setChecked(downloadInfo2.isHidden());
            checkBox4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.wa

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ ib f15651;

                {
                    this.f15651 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i9 = i2;
                    ib ibVar = this.f15651;
                    if (i9 != 0) {
                        ibVar.f7139.set(false);
                        StringBuilder sb = ibVar.f7153;
                        sb.setLength(0);
                        Context context2 = ibVar.f7144;
                        sb.append(z ? d43.m4567(context2).m7900() : d43.m4567(context2).m7888(true));
                        ibVar.f7131.setTextProgrammatically(d43.m4505(context2, sb.toString(), 4, ibVar.f7130.isChecked()));
                        return;
                    }
                    ibVar.f7146.setHidden(z);
                    ibVar.f7139.set(false);
                    MaterialEditText materialEditText5 = ibVar.f7131;
                    materialEditText5.setEnabled(!z);
                    ibVar.f7132.setVisibility(z ? 8 : 0);
                    ibVar.f7136.setVisibility(z ? 8 : 0);
                    materialEditText5.setTextProgrammatically(d43.m4505(ibVar.f7144, ibVar.f7153.toString(), 4, z));
                }
            });
        }
        if (d43.m4567(context).m7925() && (d43.m4567(context).f11084 || d43.m4567(context).m7951(downloadInfo2.getDir()))) {
            checkBox3.setVisibility(0);
            checkBox3.setChecked(d43.m4567(context).m7951(downloadInfo2.getDir()));
            checkBox3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.wa

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ ib f15651;

                {
                    this.f15651 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i9 = i4;
                    ib ibVar = this.f15651;
                    if (i9 != 0) {
                        ibVar.f7139.set(false);
                        StringBuilder sb = ibVar.f7153;
                        sb.setLength(0);
                        Context context2 = ibVar.f7144;
                        sb.append(z ? d43.m4567(context2).m7900() : d43.m4567(context2).m7888(true));
                        ibVar.f7131.setTextProgrammatically(d43.m4505(context2, sb.toString(), 4, ibVar.f7130.isChecked()));
                        return;
                    }
                    ibVar.f7146.setHidden(z);
                    ibVar.f7139.set(false);
                    MaterialEditText materialEditText5 = ibVar.f7131;
                    materialEditText5.setEnabled(!z);
                    ibVar.f7132.setVisibility(z ? 8 : 0);
                    ibVar.f7136.setVisibility(z ? 8 : 0);
                    materialEditText5.setTextProgrammatically(d43.m4505(ibVar.f7144, ibVar.f7153.toString(), 4, z));
                }
            });
        }
        ab abVar = new ab(this, downloadInfo, downloader);
        this.f7142.addTextChangedListener(abVar);
        this.f7143.addTextChangedListener(abVar);
        mi1 build = new ei1(downloader).cancelable(false).autoDismiss(false).customView(this.f7137, false).positiveText(downloader.getString(R.string.connect)).neutralText(downloader.getString(R.string.add)).negativeText(downloader.getString(R.string.action_cancel)).onPositive(new s4(i7, this, downloadInfo)).onNeutral(new bi1(this, i3)).onNegative(new c5(7)).build();
        this.f7151 = build;
        build.f9646 = new ya(this, i2);
        build.setOnDismissListener(new vu1(this, downloader, downloadInfo, z80Var, 2));
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static MaterialEditText m6085(Downloader downloader, DownloadInfo downloadInfo, AtomicBoolean atomicBoolean, z80 z80Var) {
        p7 m8078 = p7.m8078();
        Objects.requireNonNull(m8078);
        ib ibVar = new ib(downloader, downloadInfo, atomicBoolean, z80Var, new ta(m8078, 0), new y3(1));
        mi1 mi1Var = ibVar.f7151;
        mi1Var.show();
        downloader.getLifecycle().mo5099(ibVar.f7152);
        if (!TextUtils.isEmpty(downloadInfo.getUri()) && !TextUtils.isEmpty(downloadInfo.getAudioUri())) {
            ibVar.f7157 = true;
            mi1Var.m7278(downloader.getString(R.string.start));
            ibVar.m6089();
        }
        return ibVar.f7131;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m6086(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z2 = false;
        if (z && !d43.m4273(d43.m4508(str), d43.m4508(d43.m4649(this.f7142)))) {
            z2 = true;
        }
        int i2 = z ? 3 : 4;
        String m4649 = d43.m4649(this.f7140);
        DownloadInfo downloadInfo = this.f7146;
        String m4480 = z2 ? d43.m4480(str) : downloadInfo.getCookies();
        String userAgent = downloadInfo.getUserAgent();
        Map<String, String> m4523 = z2 ? d43.m4523(downloadInfo.getAdditionalHeadersMap()) : downloadInfo.getAdditionalHeadersMap();
        Downloader downloader = this.f7145;
        String string = downloader.getString(R.string.stream_using);
        downloader.getString(R.string.err_stream_app_not_found);
        d43.m4515(this.f7145, str, i2, null, m4649, m4480, userAgent, m4523, string, z);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m6087(String str) {
        CharSequence concat = TextUtils.concat(this.f7145.getString(R.string.title_error), ": ", str);
        TextView textView = this.f7138;
        textView.setText(concat);
        textView.setVisibility(0);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m6088() {
        if (this.f7157) {
            this.f7157 = false;
            this.f7151.m7278(this.f7145.getString(R.string.connect));
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [i.gb, java.lang.Object, i.lu] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m6089() {
        String m4649 = d43.m4649(this.f7142);
        String m46492 = d43.m4649(this.f7143);
        this.f7138.setVisibility(8);
        if (!m6091(m4649, m46492)) {
            m6088();
            return;
        }
        m6097(m4649, m46492);
        m6092(false);
        DownloadInfo downloadInfo = this.f7146;
        downloadInfo.setConnecting(true);
        String m46493 = d43.m4649(this.f7131);
        String user = downloadInfo.getUser();
        String pass = downloadInfo.getPass();
        int i2 = this.f7149 + 1;
        this.f7149 = i2;
        ?? obj = new Object();
        obj.f6062 = this;
        obj.f6061 = i2;
        pu puVar = new pu(this.f7145, this.f7146, m4649, m46493, 0L, user, pass, obj, downloadInfo.getUserAgent(), downloadInfo.getCookies(), true, this.f7129.isChecked(), downloadInfo.getReferer(), downloadInfo.getRefererOriginal(), this.f7135.isChecked(), null, downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
        pu puVar2 = (pu) this.f7158.getAndSet(puVar);
        if (puVar2 != null) {
            puVar2.m8258();
        }
        try {
            this.f7154.execute(puVar);
        } catch (Throwable th) {
            m6096();
            m6088();
            m6087(d43.m4429(th.getMessage(), this.f7145.getString(R.string.some_error_occurred)));
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String m6090() {
        String m4649 = d43.m4649(this.f7142);
        String m46492 = d43.m4649(this.f7143);
        return (TextUtils.isEmpty(m4649) || TextUtils.isEmpty(m46492)) ? d43.m4429(m4649, m46492) : f30.m5296(m4649, "\n", m46492);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m6091(String str, String str2) {
        int i2;
        boolean isEmpty = TextUtils.isEmpty(str);
        Downloader downloader = this.f7145;
        if (isEmpty || TextUtils.isEmpty(str2)) {
            i2 = R.string.av_err_links_required;
        } else {
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            if (lowerCase.startsWith("http://") || lowerCase.startsWith("https://")) {
                String lowerCase2 = str2.toLowerCase(locale);
                if (lowerCase2.startsWith("http://") || lowerCase2.startsWith("https://")) {
                    if (!d43.m4204(str, str2)) {
                        return true;
                    }
                    i2 = R.string.av_err_same_links;
                }
            }
            i2 = R.string.err_invalid_url;
        }
        m6087(downloader.getString(i2));
        return false;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m6092(boolean z) {
        this.f7142.setEnabled(z);
        this.f7143.setEnabled(z);
        this.f7140.setEnabled(z);
        this.f7141.setVisibility(z ? 8 : 0);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m6093(String str) {
        if (this.f7151.isShowing()) {
            Downloader downloader = this.f7145;
            if (downloader.isFinishing() || downloader.isDestroyed()) {
                return;
            }
            downloader.startActivityForResult(new Intent(downloader, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", str), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m6094(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z2 = false;
        if (z && !d43.m4273(d43.m4508(str), d43.m4508(d43.m4649(this.f7142)))) {
            z2 = true;
        }
        String m4649 = d43.m4649(this.f7140);
        DownloadInfo downloadInfo = this.f7146;
        idm.internet.download.manager.a.m10876(this.f7145, false, str, m4649, z2 ? d43.m4480(str) : downloadInfo.getCookies(), downloadInfo.getUserAgent(), null, z2 ? d43.m4523(downloadInfo.getAdditionalHeadersMap()) : downloadInfo.getAdditionalHeadersMap(), z, false, null, downloadInfo.isSecureUri(), this.f7129.isChecked());
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6095(boolean z) {
        String m4649 = d43.m4649(this.f7142);
        String m46492 = d43.m4649(this.f7143);
        String m46493 = d43.m4649(this.f7131);
        this.f7138.setVisibility(8);
        if (m6091(m4649, m46492)) {
            boolean isEmpty = TextUtils.isEmpty(m46493);
            Downloader downloader = this.f7145;
            if (isEmpty) {
                m6087(downloader.getString(R.string.err_no_download_location));
                return;
            }
            m6097(m4649, m46492);
            DownloadInfo downloadInfo = this.f7146;
            downloadInfo.setDir(m46493);
            downloadInfo.setName(d43.m4354(this.f7133.getFileNameWithExtension()));
            downloadInfo.setWifiOnly(this.f7135.isChecked());
            downloadInfo.setRetry(this.f7128.isChecked());
            downloadInfo.setProxy(this.f7129.isChecked());
            downloadInfo.setHidden(this.f7130.isChecked());
            downloadInfo.setAdvanceDownloadMethod(this.f7160.isChecked());
            downloadInfo.setMoveFile(this.f7155.m2625());
            this.f7156 = true;
            new db(this, downloader, m46493, z).execute();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6096() {
        this.f7149++;
        this.f7146.setConnecting(false);
        pu puVar = (pu) this.f7158.getAndSet(null);
        if (puVar != null) {
            puVar.m8258();
        }
        m6092(true);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m6097(String str, String str2) {
        DownloadInfo downloadInfo = this.f7146;
        downloadInfo.setUri(str).setAudioUri(str2);
        downloadInfo.setInitialUrl(str);
        String m4649 = d43.m4649(this.f7140);
        if (d43.m4273(m4649, downloadInfo.getRefererAny())) {
            return;
        }
        downloadInfo.setReferer(m4649).setRefererOriginal("");
    }
}
