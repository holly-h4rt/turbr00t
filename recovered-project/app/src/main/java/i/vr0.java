package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.database.passwords.GeneratedPasswordRecovery;
import acr.browser.lightning.view.PasswordManagerPasswordEditText;
import android.text.TextUtils;
import com.google.android.material.card.MaterialCardViewHelper;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vr0 implements wr0, li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ long f15404;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f15405;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f15406;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15407;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f15408;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f15409;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f15410;

    public /* synthetic */ vr0(PasswordManagerActivity passwordManagerActivity, GeneratedPasswordRecovery generatedPasswordRecovery, MaterialEditText materialEditText, PasswordManagerPasswordEditText passwordManagerPasswordEditText, ESwitch eSwitch, long j) {
        this.f15407 = 2;
        this.f15408 = passwordManagerActivity;
        this.f15410 = generatedPasswordRecovery;
        this.f15409 = materialEditText;
        this.f15405 = passwordManagerPasswordEditText;
        this.f15406 = eSwitch;
        this.f15404 = j;
    }

    public /* synthetic */ vr0(yr0 yr0Var, String str, lx0 lx0Var, long j, je jeVar, aj0 aj0Var, int i2) {
        this.f15407 = i2;
        this.f15408 = yr0Var;
        this.f15410 = str;
        this.f15409 = lx0Var;
        this.f15404 = j;
        this.f15405 = jeVar;
        this.f15406 = aj0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8  */
    @Override // i.wr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute() {
        qm qmVar;
        FileInputStream fileInputStream;
        FileInputStream m7012;
        String optString;
        qm qmVar2;
        FileOutputStream fileOutputStream;
        int i2 = this.f15407;
        Object obj = this.f15406;
        Object obj2 = this.f15405;
        long j = this.f15404;
        Object obj3 = this.f15409;
        Object obj4 = this.f15410;
        Object obj5 = this.f15408;
        Object obj6 = null;
        int i3 = MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION;
        int i4 = m31.DEFAULT_DRAG_ANIMATION_DURATION;
        if (i2 != 0) {
            yr0 yr0Var = (yr0) obj5;
            lx0 lx0Var = (lx0) obj3;
            je jeVar = (je) obj2;
            ue ueVar = (ue) obj;
            try {
                qmVar2 = yr0Var.m10207("https://www.googleapis.com/drive/v3/files/" + ((String) obj4) + "?alt=media", ueVar);
            } catch (Throwable th) {
                th = th;
                qmVar2 = null;
            }
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) qmVar2.f12394;
                httpURLConnection.setRequestMethod("GET");
                int m8654 = qmVar2.m8654();
                yr0.m10204(m8654, qmVar2);
                if (m8654 < 200 || m8654 >= 300) {
                    throw new IOException(yr0Var.m10209(R.string.backup_download_failed_x, m8654 + " " + qmVar2.m8649()));
                }
                long contentLength = httpURLConnection.getContentLength();
                ueVar.m3507();
                FileOutputStream m7025 = lx0Var.m7025(null);
                try {
                    ueVar.m3507();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        byte[] bArr = new byte[8192];
                        long j2 = 0;
                        while (true) {
                            ueVar.m3507();
                            int read = inputStream.read(bArr);
                            ueVar.m3507();
                            if (read < 0) {
                                inputStream.close();
                                ueVar.m3507();
                                m7025.flush();
                                d43.m4387(m7025);
                                qmVar2.m8651();
                                return obj6;
                            }
                            m7025.write(bArr, 0, read);
                            j2 += read;
                            jeVar.m6244(j2, contentLength > 0 ? contentLength : j);
                            obj6 = null;
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = m7025;
                    d43.m4387(fileOutputStream);
                    if (qmVar2 != null) {
                        qmVar2.m8651();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                d43.m4387(fileOutputStream);
                if (qmVar2 != null) {
                }
                throw th;
            }
        } else {
            long j3 = 0;
            yr0 yr0Var2 = (yr0) obj5;
            String str = (String) obj4;
            lx0 lx0Var2 = (lx0) obj3;
            je jeVar2 = (je) obj2;
            td tdVar = (td) obj;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", str);
                jSONObject.put("parents", new JSONArray().put("appDataFolder"));
                qmVar = yr0Var2.m10207("https://www.googleapis.com/upload/drive/v3/files?uploadType=resumable", tdVar);
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) qmVar.f12394;
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setRequestProperty(HttpConnection.CONTENT_TYPE, "application/json; charset=utf-8");
                    qmVar.m8648(jSONObject.toString().getBytes("UTF-8"));
                    int m86542 = qmVar.m8654();
                    yr0.m10204(m86542, qmVar);
                    if (m86542 < 200 || m86542 >= 300) {
                        throw new IOException(yr0Var2.m10209(R.string.backup_initiate_upload_failed_x, m86542 + " " + qmVar.m8649()));
                    }
                    String headerField = httpURLConnection2.getHeaderField("Location");
                    qmVar.m8651();
                    if (TextUtils.isEmpty(headerField)) {
                        throw new IOException(yr0Var2.m10209(R.string.backup_no_upload_url_returned, new Object[0]));
                    }
                    tdVar.m3507();
                    HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(headerField).openConnection();
                    qm qmVar3 = new qm(httpURLConnection3, tdVar);
                    try {
                        httpURLConnection3.setRequestMethod("PUT");
                        httpURLConnection3.setConnectTimeout(30000);
                        httpURLConnection3.setReadTimeout(120000);
                        httpURLConnection3.setDoOutput(true);
                        if (j > 0) {
                            httpURLConnection3.setFixedLengthStreamingMode(j);
                        } else {
                            httpURLConnection3.setChunkedStreamingMode(0);
                        }
                        httpURLConnection3.setRequestProperty(HttpConnection.CONTENT_TYPE, "application/vnd.1dm.backup");
                        tdVar.m3507();
                        m7012 = lx0Var2.m7012();
                    } catch (Throwable th4) {
                        th = th4;
                        qmVar = qmVar3;
                        fileInputStream = null;
                        d43.m4387(fileInputStream);
                        if (qmVar != null) {
                            qmVar.m8651();
                        }
                        throw th;
                    }
                    try {
                        tdVar.m3507();
                        OutputStream outputStream = httpURLConnection3.getOutputStream();
                        try {
                            byte[] bArr2 = new byte[8192];
                            while (true) {
                                tdVar.m3507();
                                int read2 = m7012.read(bArr2);
                                tdVar.m3507();
                                if (read2 < 0) {
                                    break;
                                }
                                outputStream.write(bArr2, 0, read2);
                                long j4 = j3 + read2;
                                if (jeVar2 != null) {
                                    jeVar2.m6244(j4, j);
                                }
                                j3 = j4;
                                i3 = MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION;
                                i4 = m31.DEFAULT_DRAG_ANIMATION_DURATION;
                            }
                            tdVar.m3507();
                            outputStream.flush();
                            outputStream.close();
                            int m86543 = qmVar3.m8654();
                            yr0.m10204(m86543, qmVar3);
                            if (m86543 < i4 || m86543 >= i3) {
                                throw new IOException(yr0Var2.m10209(R.string.backup_upload_failed_x, m86543 + " " + qmVar3.m8649()));
                            }
                            String m8649 = qmVar3.m8649();
                            if (!TextUtils.isEmpty(m8649)) {
                                try {
                                    optString = new JSONObject(m8649).optString("id", str);
                                } catch (Exception unused) {
                                }
                                d43.m4387(m7012);
                                qmVar3.m8651();
                                return optString;
                            }
                            optString = str;
                            d43.m4387(m7012);
                            qmVar3.m8651();
                            return optString;
                        } finally {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        qmVar = qmVar3;
                        fileInputStream = m7012;
                        d43.m4387(fileInputStream);
                        if (qmVar != null) {
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                qmVar = null;
            }
        }
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ((PasswordManagerActivity) this.f15408).lambda$showGeneratedPasswordRecoverySaveDialog$25((GeneratedPasswordRecovery) this.f15410, (MaterialEditText) this.f15409, (PasswordManagerPasswordEditText) this.f15405, (ESwitch) this.f15406, this.f15404, mi1Var, m30Var);
    }
}
