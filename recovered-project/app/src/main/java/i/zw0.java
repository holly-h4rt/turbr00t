package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.database.passwords.PasswordEntry;
import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.PasswordManagerPasswordEditText;
import acr.browser.lightning.view.ServiceWorkerDownloadBridge;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.MaterialEditText;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class zw0 implements ServiceWorkerDownloadBridge.Callback, li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f17501;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f17502;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f17503;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ long f17504;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f17505;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f17506;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f17507;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f17508;

    public /* synthetic */ zw0(PasswordManagerActivity passwordManagerActivity, PasswordEntry passwordEntry, MaterialEditText materialEditText, MaterialEditText materialEditText2, PasswordManagerPasswordEditText passwordManagerPasswordEditText, MaterialEditText materialEditText3, ESwitch eSwitch, long j) {
        this.f17505 = passwordManagerActivity;
        this.f17507 = passwordEntry;
        this.f17506 = materialEditText;
        this.f17501 = materialEditText2;
        this.f17502 = passwordManagerPasswordEditText;
        this.f17503 = materialEditText3;
        this.f17508 = eSwitch;
        this.f17504 = j;
    }

    public /* synthetic */ zw0(IDMDownloadListener iDMDownloadListener, String str, String str2, String str3, String str4, String str5, long j, Map map) {
        this.f17505 = iDMDownloadListener;
        this.f17507 = str;
        this.f17506 = str2;
        this.f17501 = str3;
        this.f17502 = str4;
        this.f17503 = str5;
        this.f17504 = j;
        this.f17508 = map;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ((PasswordManagerActivity) this.f17505).lambda$showAddEditDialogInternal$30((PasswordEntry) this.f17507, (MaterialEditText) this.f17506, (MaterialEditText) this.f17501, (PasswordManagerPasswordEditText) this.f17502, (MaterialEditText) this.f17503, (ESwitch) this.f17508, this.f17504, mi1Var, m30Var);
    }

    @Override // acr.browser.lightning.view.ServiceWorkerDownloadBridge.Callback
    public void onResult(ServiceWorkerDownloadBridge.Prepared prepared) {
        ((IDMDownloadListener) this.f17505).lambda$onDownloadStart$3((String) this.f17507, (String) this.f17506, (String) this.f17501, (String) this.f17502, (String) this.f17503, this.f17504, (Map) this.f17508, prepared);
    }
}
