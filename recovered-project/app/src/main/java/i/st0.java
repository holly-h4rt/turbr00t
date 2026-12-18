package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.content.Context;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsManagement;
import idm.internet.download.manager.TorrentDetails;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class st0 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ MyAppCompatActivity f13610;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13611 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f13612;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Serializable f13613;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Serializable f13614;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(HostsManagement hostsManagement, HostsManagement hostsManagement2) {
        super(hostsManagement2, true, 0, hostsManagement2.getString(R.string.working));
        this.f13610 = hostsManagement;
        this.f13614 = null;
        this.f13613 = new HashSet();
        this.f13612 = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(TorrentDetails torrentDetails, TorrentDetails torrentDetails2, File file, File file2) {
        super(torrentDetails2, false, -1);
        this.f13610 = torrentDetails;
        this.f13614 = file;
        this.f13613 = file2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:21|(4:55|(1:57)|58|(3:60|61|(2:62|(2:64|(3:72|73|74)(3:66|(2:68|69)(1:71)|70))(0)))(2:75|29))(1:24)|25|26|27|28|29) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0222, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x021d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x021e, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x011f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0133, code lost:
    
        if (i.d43.m4567(r4.getApplicationContext()).m7973() == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0147, code lost:
    
        if ((r0 instanceof java.net.ProtocolException) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0149, code lost:
    
        r10 = i.d43.m4596();
        r11 = r4.getString(com.turbr00t.idm.R.string.protocol_error);
        r12 = r4.getString(com.turbr00t.idm.R.string.protocol_error_proxy);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0185, code lost:
    
        r15.f13614 = i.d43.m4548(r4, r10, r0, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0191, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x015e, code lost:
    
        if ((r0 instanceof java.net.UnknownHostException) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0160, code lost:
    
        r10 = i.d43.m4596();
        r11 = r4.getString(com.turbr00t.idm.R.string.unable_resolve_host);
        r12 = r4.getString(com.turbr00t.idm.R.string.unable_resolve_host_proxy);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0173, code lost:
    
        r10 = i.d43.m4596();
        r11 = r4.getString(com.turbr00t.idm.R.string.unable_connect_host);
        r12 = r4.getString(com.turbr00t.idm.R.string.unable_connect_host_proxy);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x018c, code lost:
    
        r15.f13614 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x018f, code lost:
    
        r15.f13614 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x019c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x019d, code lost:
    
        i.d43.m4387(r8);
        i.d43.m4387(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a3, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a8, code lost:
    
        if (r1.size() != 0) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ae, code lost:
    
        if (((java.lang.Throwable) r15.f13614) != null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01bc, code lost:
    
        throw new java.lang.Exception(r4.getString(com.turbr00t.idm.R.string.err_no_host_url));
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01bd, code lost:
    
        r15.f13612 = true;
        r0 = new i.lx0(r4.getFilesDir(), "hosts-online.txt");
        r3 = r0.m7025(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ce, code lost:
    
        r5 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d6, code lost:
    
        if (r5.hasNext() == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d8, code lost:
    
        r3.write(((java.lang.String) r5.next()).getBytes());
        r3.write("\n".getBytes());
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ef, code lost:
    
        r3.flush();
        i.t80.m9252().m9257().m7441(new i.qt0(3, -1, r4.getString(com.turbr00t.idm.R.string.online_hosts_repository), r0.f9191.getName(), 0, java.lang.System.currentTimeMillis()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0217, code lost:
    
        i.d43.m4387(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x021b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x021f, code lost:
    
        i.d43.m4387(r3);
     */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        HashSet hashSet;
        BufferedInputStream bufferedInputStream;
        w52 w52Var;
        int mo8313;
        int i2 = this.f13611;
        Serializable serializable = this.f13613;
        if (i2 != 0) {
            this.f13612 = new lx0((File) this.f13614).m7004((File) serializable);
            return null;
        }
        hashSet = (HashSet) serializable;
        HostsManagement hostsManagement = (HostsManagement) this.f13610;
        try {
            ArrayList m7365 = mz.m7342(hostsManagement.getApplicationContext()).m7365();
            if (m7365.size() == 0) {
                throw new Exception(hostsManagement.getString(R.string.err_no_hosts_sources));
            }
            hostsManagement.runOnUiThread(new ja0(7, this, m7365));
            AtomicInteger atomicInteger = new AtomicInteger(0);
            Iterator it = m7365.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                try {
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = null;
                    w52Var = null;
                }
                if (isCancelled()) {
                    HashMap hashMap = d43.O;
                    break;
                }
                URL m4694 = d43.m4694(str);
                z42 z42Var = new z42();
                z42Var.m10302(m4694);
                z42Var.m10306("Accept-Encoding", "gzip, deflate");
                z42Var.m10306("CONNECT_TIMEOUT", "120000");
                z42Var.m10306("READ_TIMEOUT", "120000");
                w52Var = d43.m4589(d43.m4567(hostsManagement.getApplicationContext()).m7973()).mo8060(z42Var.m10313()).execute();
                try {
                    mo8313 = w52Var.mo8313();
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = null;
                }
                if (isCancelled()) {
                    d43.m4387(w52Var);
                    break;
                }
                if (mo8313 == 200 || mo8313 == 206) {
                    if (d43.m4471(d43.m4429(w52Var.mo8325(), w52Var.mo8315()), w52Var, d43.m4484(w52Var, mo8313 == 206), 0).contains("text/html")) {
                        continue;
                        d43.m4387(w52Var);
                    } else {
                        bufferedInputStream = new BufferedInputStream(w52Var.body().mo8306(), 8192);
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream));
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                if (isCancelled()) {
                                    return null;
                                }
                                String m4569 = d43.m4569(readLine);
                                if (!d43.m4749(m4569)) {
                                    hashSet.add(m4569);
                                }
                            }
                        }
                    }
                } else {
                    bufferedInputStream = null;
                }
                atomicInteger.incrementAndGet();
                hostsManagement.runOnUiThread(new ja0(8, this, atomicInteger));
                d43.m4387(bufferedInputStream);
                d43.m4387(w52Var);
            }
        } catch (Throwable th3) {
            this.f13614 = th3;
        }
        hashSet.clear();
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r5) {
        Context applicationContext;
        String string;
        int i2 = this.f13611;
        MyAppCompatActivity myAppCompatActivity = this.f13610;
        if (i2 != 0) {
            File file = (File) this.f13613;
            super.onPostExecute(r5);
            TorrentDetails torrentDetails = (TorrentDetails) myAppCompatActivity;
            if (!this.f13612) {
                d43.m4315(torrentDetails.getApplicationContext(), torrentDetails.getString(R.string.err_torrent_not_saved, "\"" + file.getAbsolutePath() + "\""), 1);
                return;
            }
            applicationContext = torrentDetails.getApplicationContext();
            string = torrentDetails.getString(R.string.torrent_saved_at_location, "\"" + file.getAbsolutePath() + "\"");
        } else {
            HostsManagement hostsManagement = (HostsManagement) myAppCompatActivity;
            super.onPostExecute(r5);
            if (isCancelled()) {
                return;
            }
            if (((Throwable) this.f13614) == null || this.f13612) {
                new tt0(hostsManagement).execute();
            }
            if (((Throwable) this.f13614) != null) {
                if (this.f13612) {
                    new ei1(hostsManagement).title(R.string.information).canceledOnTouchOutside(false).content(hostsManagement.getBoldString(R.string.partial_success_action_error_message_x, ((Throwable) this.f13614).getMessage())).positiveText(R.string.action_ok).show();
                    return;
                } else {
                    d43.m4315(hostsManagement.getApplicationContext(), ((Throwable) this.f13614).getMessage(), 1);
                    return;
                }
            }
            applicationContext = hostsManagement.getApplicationContext();
            string = hostsManagement.getString(R.string.success_action);
        }
        d43.m4244(applicationContext, string, 1);
    }
}
