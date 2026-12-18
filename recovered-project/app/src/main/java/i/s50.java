package i;

import android.widget.EditText;
import com.aspsine.multithreaddownload.util.AdblockerSettingsInfo;
import com.rengwuxian.materialedittext.ESwitch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s50 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ ESwitch f13353;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ ESwitch f13354;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ ESwitch f13355;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerSettingsInfo f13356;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ESwitch f13357;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ ESwitch f13358;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f13359;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f13360;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ EditText f13361;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ EditText f13362;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s50(mi1 mi1Var, AdblockerSettingsInfo adblockerSettingsInfo, ESwitch eSwitch, AtomicBoolean atomicBoolean, ESwitch eSwitch2, ESwitch eSwitch3, ESwitch eSwitch4, ESwitch eSwitch5, EditText editText, EditText editText2, mi1 mi1Var2) {
        super(mi1Var);
        this.f13356 = adblockerSettingsInfo;
        this.f13357 = eSwitch;
        this.f13359 = atomicBoolean;
        this.f13358 = eSwitch2;
        this.f13353 = eSwitch3;
        this.f13354 = eSwitch4;
        this.f13355 = eSwitch5;
        this.f13361 = editText;
        this.f13362 = editText2;
        this.f13360 = mi1Var2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        AdblockerSettingsInfo adblockerSettingsInfo = this.f13356;
        boolean isSaveRawFilterLines = adblockerSettingsInfo.isSaveRawFilterLines();
        ESwitch eSwitch = this.f13357;
        if (isSaveRawFilterLines != eSwitch.isChecked()) {
            this.f13359.set(true);
        }
        adblockerSettingsInfo.setUseHostEntriesToBlockWebsites(this.f13358.isChecked());
        adblockerSettingsInfo.setUseCosmeticFilters(this.f13353.isChecked());
        adblockerSettingsInfo.setUseGenericCosmeticFilters(this.f13354.isChecked());
        adblockerSettingsInfo.setSaveRawFilterLines(eSwitch.isChecked());
        adblockerSettingsInfo.setEnableAutoUpdate(this.f13355.isChecked());
        adblockerSettingsInfo.setFilterAutoUpdateIntervalInDays(d43.m4499(0, d43.m4649(this.f13361)));
        adblockerSettingsInfo.setNumberOfPartsForDownload(d43.m4499(0, d43.m4649(this.f13362)));
        ox0 m4567 = d43.m4567(d43.f4112);
        m4567.f11361 = adblockerSettingsInfo;
        m4567.f11357 = ((y92) p7.m8078().f11545).m10100(adblockerSettingsInfo);
        d43.m4566(d43.f4112).m7590("abfs", m4567.f11357);
        return null;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        this.f13360.dismiss();
    }
}
