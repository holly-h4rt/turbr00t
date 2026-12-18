package i;

import android.view.KeyEvent;
import android.widget.CompoundButton;
import android.widget.ImageView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ic0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Object f7204;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ Object f7205;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f7206;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f7207;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f7208;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7209;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7210;

    public /* synthetic */ ic0(v7 v7Var, MaterialBetterSpinner materialBetterSpinner, DownloadInfo downloadInfo, StringBuilder sb, StringBuilder sb2, MaterialEditText materialEditText, int i2) {
        this.f7209 = i2;
        this.f7207 = v7Var;
        this.f7206 = materialBetterSpinner;
        this.f7204 = downloadInfo;
        this.f7208 = sb;
        this.f7205 = sb2;
        this.f7210 = materialEditText;
    }

    public ic0(AtomicBoolean atomicBoolean, CheckBox checkBox, StringBuilder sb, String str, MaterialEditText materialEditText, ImageView imageView) {
        this.f7209 = 1;
        this.f7206 = atomicBoolean;
        this.f7204 = checkBox;
        this.f7208 = sb;
        this.f7205 = str;
        this.f7210 = materialEditText;
        this.f7207 = imageView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006b, code lost:
    
        r9 = i.d43.m4505(r0.getApplicationContext(), i.d43.m4567(r0.getApplicationContext()).m7900(), i.d43.m4499(r1.getType(), r4.getTag()), r1.isHidden());
        r2.setLength(0);
        r2.append(i.d43.m4567(r0.getApplicationContext()).m7900());
        r3.setLength(0);
        r10 = i.d43.m4567(r0.getApplicationContext()).m7900();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (r10 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0021, code lost:
    
        if (r10 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x00b1, code lost:
    
        r9 = i.d43.m4505(r0.getApplicationContext(), i.d43.m4567(r0.getApplicationContext()).m7888(true), i.d43.m4499(r1.getType(), r4.getTag()), r1.isHidden());
        r2.setLength(0);
        r2.append(i.d43.m4567(r0.getApplicationContext()).m7888(true));
        r3.setLength(0);
        r10 = i.d43.m4567(r0.getApplicationContext()).m7888(true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        MaterialBetterSpinner materialBetterSpinner;
        StringBuilder sb;
        DownloadInfo downloadInfo;
        Downloader downloader;
        String m4505;
        String m7900;
        Downloader downloader2;
        int i2 = this.f7209;
        KeyEvent.Callback callback = this.f7207;
        Object obj = this.f7204;
        StringBuilder sb2 = this.f7208;
        Object obj2 = this.f7205;
        Object obj3 = this.f7206;
        MaterialEditText materialEditText = this.f7210;
        if (i2 == 0) {
            materialBetterSpinner = (MaterialBetterSpinner) obj3;
            sb = (StringBuilder) obj2;
            downloadInfo = (DownloadInfo) obj;
            Downloader downloader3 = (Downloader) callback;
            downloader3.f17713.set(false);
            downloader2 = downloader3;
            downloader = downloader3;
        } else {
            if (i2 == 1) {
                ImageView imageView = (ImageView) callback;
                ((AtomicBoolean) obj3).set(false);
                if (((CheckBox) obj).isChecked()) {
                    m4505 = ((Object) sb2) + "/.hidden";
                } else {
                    m4505 = (String) obj2;
                }
                if (z) {
                    materialEditText.setEnabled(false);
                    imageView.setVisibility(8);
                } else {
                    materialEditText.setEnabled(true);
                    imageView.setVisibility(0);
                }
                materialEditText.setTextProgrammatically(m4505);
            }
            materialBetterSpinner = (MaterialBetterSpinner) obj3;
            sb = (StringBuilder) obj2;
            downloadInfo = (DownloadInfo) obj;
            MainActivity mainActivity = (MainActivity) callback;
            mainActivity.O.set(false);
            downloader2 = mainActivity;
            downloader = mainActivity;
        }
        sb.append(m7900);
        materialEditText.setTextProgrammatically(m4505);
    }
}
