package i;

import acr.browser.lightning.view.FileNameView;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.constraintlayout.motion.widget.MotionLayout;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.Credential;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.SavedPasswords;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ma implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Object f9491;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Object f9492;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Object f9493;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9494;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f9495;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f9496;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f9497;

    public ma() {
        this.f9494 = 0;
        this.f9495 = new AtomicBoolean(false);
        this.f9497 = new CountDownLatch(1);
        this.f9493 = "PublicSuffixDatabase.list";
    }

    public ma(FileNameView fileNameView, Activity activity, DownloadInfo downloadInfo, c01 c01Var, g62 g62Var, n9 n9Var) {
        this.f9494 = 1;
        this.f9495 = fileNameView;
        this.f9497 = activity;
        this.f9496 = downloadInfo;
        this.f9491 = c01Var;
        this.f9492 = g62Var;
        this.f9493 = n9Var;
    }

    public ma(MotionLayout motionLayout) {
        this.f9494 = 4;
        this.f9497 = new ArrayList();
        this.f9493 = "ViewTransitionController";
        this.f9492 = new ArrayList();
        this.f9495 = motionLayout;
    }

    public ma(y42 y42Var) {
        this.f9494 = 2;
        y42Var.getClass();
        tw0 tw0Var = y42Var.f16556;
        if (tw0Var == null) {
            jk.m6318("url == null");
            throw null;
        }
        this.f9495 = tw0Var;
        this.f9493 = y42Var.f16555;
        this.f9497 = y42Var.f16557.m5163();
        this.f9496 = y42Var.f16554;
        this.f9491 = y42Var.f16553;
    }

    public ma(SavedPasswords savedPasswords, MaterialEditText materialEditText, MaterialEditText materialEditText2, MaterialEditText materialEditText3, CheckBox checkBox, Credential credential) {
        this.f9494 = 3;
        this.f9493 = savedPasswords;
        this.f9495 = materialEditText;
        this.f9497 = materialEditText2;
        this.f9496 = materialEditText3;
        this.f9491 = checkBox;
        this.f9492 = credential;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        String string;
        ei1 title;
        int i2;
        int i3 = this.f9494;
        Object obj = this.f9497;
        Object obj2 = this.f9495;
        Object obj3 = this.f9493;
        if (i3 != 1) {
            SavedPasswords savedPasswords = (SavedPasswords) obj3;
            String m9734 = vs1.m9734((MaterialEditText) obj2);
            String m97342 = vs1.m9734((MaterialEditText) obj);
            String m97343 = vs1.m9734((MaterialEditText) this.f9496);
            boolean isChecked = ((CheckBox) this.f9491).isChecked();
            if (m9734.length() <= 0 || (m97342.length() <= 0 && m97343.length() <= 0)) {
                title = new ei1(savedPasswords).title(savedPasswords.getString(R.string.title_error) + "!");
                i2 = R.string.err_fill_all_fields;
            } else {
                String m4514 = d43.m4514(m9734);
                if (!d43.m4749(m4514)) {
                    mi1Var.dismiss();
                    new d60(savedPasswords, new de((Credential) this.f9492, m4514, m97342, m97343, isChecked)).execute();
                    return;
                }
                title = new ei1(savedPasswords).title(savedPasswords.getString(R.string.title_error) + "!");
                i2 = R.string.invalid_url;
            }
            title.content(savedPasswords.getString(i2)).positiveText(savedPasswords.getString(R.string.action_ok)).show();
            return;
        }
        Activity activity = (Activity) obj;
        FileNameView fileNameView = (FileNameView) obj2;
        String fileName = fileNameView.getFileName();
        HashSet hashSet = new HashSet();
        for (int i4 = 0; i4 < fileName.length(); i4++) {
            int i5 = 0;
            while (true) {
                if (i5 >= 14) {
                    break;
                }
                if (fileName.charAt(i4) == "|\\?*\":/'!“”‘’#".charAt(i5)) {
                    hashSet.add(Character.toString("|\\?*\":/'!“”‘’#".charAt(i5)));
                    break;
                }
                i5++;
            }
        }
        if (hashSet.size() > 0) {
            string = activity.getString(R.string.characters_x_not_allowed_file_name, TextUtils.concat("  ", TextUtils.join(" ", hashSet), "  "));
        } else {
            String fileNameWithExtension = fileNameView.getFileNameWithExtension();
            if (fileNameWithExtension.length() <= 0) {
                string = activity.getString(R.string.please_enter_valid_x, activity.getString(R.string.file_name).toLowerCase(activity.getResources().getConfiguration().locale));
            } else {
                if (!fileNameWithExtension.equalsIgnoreCase(((DownloadInfo) this.f9496).getName())) {
                    try {
                        if (fileNameWithExtension.getBytes().length > 230) {
                            fileNameView.setError(activity.getString(R.string.err_length_more_than_x, 230));
                            return;
                        }
                    } catch (Throwable unused) {
                    }
                    c01 c01Var = (c01) this.f9491;
                    new t3(this, c01Var, fileNameWithExtension, mi1Var, new xd(this, c01Var, (g62) this.f9492, (n9) obj3, fileNameWithExtension), 2).execute();
                    return;
                }
                string = activity.getString(R.string.no_change_made);
            }
        }
        fileNameView.setError(string);
    }

    public String toString() {
        if (this.f9494 != 2) {
            return super.toString();
        }
        y21 y21Var = (y21) this.f9491;
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append((String) this.f9493);
        sb.append(", url=");
        sb.append((tw0) this.f9495);
        it0 it0Var = (it0) this.f9497;
        if (it0Var.size() != 0) {
            sb.append(", headers=[");
            int i2 = 0;
            for (Object obj : it0Var) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    mr.m7317();
                    throw null;
                }
                ut1 ut1Var = (ut1) obj;
                String str = (String) ut1Var.f14851;
                String str2 = (String) ut1Var.f14852;
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (te3.m9311(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i2 = i3;
            }
            sb.append(']');
        }
        if (!y21.m9980(y21Var, bg0.f3250)) {
            sb.append(", tags=");
            sb.append(y21Var);
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Object m7197() {
        KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(o22.class);
        orCreateKotlinClass.getClass();
        return gi.m5602(orCreateKotlinClass).cast(((y21) this.f9491).mo3785(orCreateKotlinClass));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i.y42] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public y42 m7198() {
        ?? obj = new Object();
        obj.f16556 = (tw0) this.f9495;
        obj.f16555 = (String) this.f9493;
        obj.f16554 = (h52) this.f9496;
        obj.f16553 = (y21) this.f9491;
        obj.f16557 = ((it0) this.f9497).m6157();
        return obj;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public i21 m7199() {
        Logger logger = lv1.f9168;
        Object obj = lv1.f9169;
        yw ywVar = obj != null ? (yw) obj : null;
        Context mo3673 = ywVar != null ? ywVar.mo3673() : null;
        AssetManager assets = mo3673 != null ? mo3673.getAssets() : null;
        if (assets == null) {
            vk0.m9708(Build.FINGERPRINT == null ? "Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test" : "Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
            return null;
        }
        InputStream open = assets.open((String) this.f9493);
        open.getClass();
        return lt2.m6904(open);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void m7200() {
        try {
            b22 b22Var = new b22(m7199());
            try {
                xl mo3603 = b22Var.mo3603(b22Var.readInt());
                xl mo36032 = b22Var.mo3603(b22Var.readInt());
                b22Var.close();
                synchronized (this) {
                    mo3603.getClass();
                    this.f9496 = mo3603;
                    mo36032.getClass();
                    this.f9491 = mo36032;
                }
            } finally {
            }
        } finally {
            ((CountDownLatch) this.f9497).countDown();
        }
    }
}
