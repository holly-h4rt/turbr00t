package i;

import android.widget.CompoundButton;
import android.widget.ImageView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hc0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f6575;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f6576;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f6577;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final /* synthetic */ v7 f6578;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ ImageView f6579;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ ImageView f6580;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f6581;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f6582;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f6583;

    public /* synthetic */ hc0(v7 v7Var, DownloadInfo downloadInfo, StringBuilder sb, StringBuilder sb2, MaterialBetterSpinner materialBetterSpinner, MaterialEditText materialEditText, ImageView imageView, ImageView imageView2, int i2) {
        this.f6582 = i2;
        this.f6578 = v7Var;
        this.f6581 = downloadInfo;
        this.f6583 = sb;
        this.f6577 = sb2;
        this.f6575 = materialBetterSpinner;
        this.f6576 = materialEditText;
        this.f6579 = imageView;
        this.f6580 = imageView2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006d, code lost:
    
        if (r10 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0041, code lost:
    
        if (r10 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x007b, code lost:
    
        r0.setEnabled(true);
        r6.setVisibility(0);
        r8.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x006f, code lost:
    
        r0.setEnabled(false);
        r6.setVisibility(8);
        r8.setVisibility(8);
     */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        String m4505;
        int i2 = this.f6582;
        MaterialEditText materialEditText = this.f6576;
        MaterialBetterSpinner materialBetterSpinner = this.f6575;
        StringBuilder sb = this.f6577;
        StringBuilder sb2 = this.f6583;
        v7 v7Var = this.f6578;
        DownloadInfo downloadInfo = this.f6581;
        ImageView imageView = this.f6579;
        ImageView imageView2 = this.f6580;
        downloadInfo.setHidden(z);
        if (i2 != 0) {
            MainActivity mainActivity = (MainActivity) v7Var;
            mainActivity.O.set(false);
            sb2.setLength(0);
            sb2.append((CharSequence) sb);
            m4505 = d43.m4505(mainActivity.getApplicationContext(), sb.toString(), d43.m4499(downloadInfo.getType(), materialBetterSpinner.getTag()), downloadInfo.isHidden());
        } else {
            Downloader downloader = (Downloader) v7Var;
            downloader.f17713.set(false);
            sb2.setLength(0);
            sb2.append((CharSequence) sb);
            m4505 = d43.m4505(downloader.getApplicationContext(), sb.toString(), d43.m4499(downloadInfo.getType(), materialBetterSpinner.getTag()), downloadInfo.isHidden());
        }
        materialEditText.setTextProgrammatically(m4505);
    }
}
