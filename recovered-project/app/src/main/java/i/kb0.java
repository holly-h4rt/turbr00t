package i;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kb0 implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8320;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f8321;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f8322;

    public /* synthetic */ kb0(MaterialEditText materialEditText, DownloadInfo downloadInfo, int i2) {
        this.f8320 = i2;
        this.f8321 = materialEditText;
        this.f8322 = downloadInfo;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m6496(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m6497(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m6498(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m6499(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = this.f8320;
        MaterialEditText materialEditText = this.f8321;
        DownloadInfo downloadInfo = this.f8322;
        if (i2 != 0) {
            if (materialEditText.isProgrammaticChange()) {
                return;
            }
        } else if (materialEditText.isProgrammaticChange()) {
            return;
        }
        downloadInfo.setReferer(editable.toString().trim());
        downloadInfo.setUseReferer(!TextUtils.isEmpty(downloadInfo.getReferer()) ? 1 : 0);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
