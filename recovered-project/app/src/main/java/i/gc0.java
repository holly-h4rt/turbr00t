package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gc0 implements TextWatcher {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f6093;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6094;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TextView f6095;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f6096;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f6097;

    public gc0(MyAppCompatActivity myAppCompatActivity, TextView textView, MaterialEditText materialEditText, AtomicBoolean atomicBoolean) {
        this.f6094 = 1;
        this.f6096 = myAppCompatActivity;
        this.f6095 = textView;
        this.f6097 = materialEditText;
        this.f6093 = atomicBoolean;
    }

    public /* synthetic */ gc0(v7 v7Var, TextView textView, MaterialEditText materialEditText, DownloadInfo downloadInfo, int i2) {
        this.f6094 = i2;
        this.f6093 = v7Var;
        this.f6095 = textView;
        this.f6097 = materialEditText;
        this.f6096 = downloadInfo;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m5522(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m5523(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m5524(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m5525(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m5526(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m5527(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        AtomicBoolean atomicBoolean;
        int i2 = this.f6094;
        Object obj = this.f6096;
        MaterialEditText materialEditText = this.f6097;
        TextView textView = this.f6095;
        Object obj2 = this.f6093;
        if (i2 == 0) {
            Downloader downloader = (Downloader) obj2;
            rz0.m9079(downloader, textView, editable);
            if (materialEditText.isProgrammaticChange() || d43.m4273(editable, ((DownloadInfo) obj).getDir())) {
                return;
            } else {
                atomicBoolean = downloader.f17713;
            }
        } else if (i2 != 1) {
            MainActivity mainActivity = (MainActivity) obj2;
            rz0.m9079(mainActivity, textView, editable);
            if (materialEditText.isProgrammaticChange() || d43.m4273(editable, ((DownloadInfo) obj).getDir())) {
                return;
            } else {
                atomicBoolean = mainActivity.O;
            }
        } else {
            rz0.m9079((MyAppCompatActivity) obj, textView, editable);
            if (materialEditText.isProgrammaticChange()) {
                return;
            } else {
                atomicBoolean = (AtomicBoolean) obj2;
            }
        }
        atomicBoolean.set(true);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
