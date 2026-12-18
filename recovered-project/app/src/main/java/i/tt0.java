package i;

import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.Utils;
import android.text.Html;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsManagement;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tt0 extends xg0 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ HostsManagement f14244;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f14242 = new ArrayList();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f14243 = 0;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public long f14245 = 0;

    public tt0(HostsManagement hostsManagement) {
        this.f14244 = hostsManagement;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        Object obj;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        HostsManagement hostsManagement = this.f14244;
        try {
            HashSet hashSet = new HashSet();
            if (!d43.m4567(hostsManagement.getApplicationContext()).f11149) {
                try {
                    bufferedReader2 = new BufferedReader(new InputStreamReader(hostsManagement.getAssets().open(AdBlock.BLOCKED_DOMAINS_LIST_FILE_NAME)));
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            String trim = readLine.trim();
                            if (!d43.m4749(trim)) {
                                hashSet.add(trim);
                            }
                        } catch (Exception unused) {
                        } catch (Throwable th) {
                            th = th;
                            Utils.close(bufferedReader2);
                            throw th;
                        }
                    }
                } catch (Exception unused2) {
                    bufferedReader2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = null;
                }
                Utils.close(bufferedReader2);
                this.f14245 = hashSet.size();
            }
            ArrayList m7410 = t80.m9252().m9257().m7410();
            Iterator it = m7410.iterator();
            while (it.hasNext()) {
                qt0 qt0Var = (qt0) it.next();
                long j = 0;
                try {
                } catch (Exception unused3) {
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
                try {
                    if (!d43.m4749(qt0Var.f12510)) {
                        lx0 lx0Var = new lx0(hostsManagement.getFilesDir(), qt0Var.f12510);
                        if (lx0Var.m7014()) {
                            bufferedReader = new BufferedReader(new InputStreamReader(lx0Var.m7012()));
                            while (true) {
                                try {
                                    String readLine2 = bufferedReader.readLine();
                                    if (readLine2 == null) {
                                        break;
                                    }
                                    String trim2 = readLine2.trim();
                                    if (!d43.m4749(trim2)) {
                                        hashSet.add(trim2);
                                        j++;
                                    }
                                } catch (Exception unused4) {
                                } catch (Throwable th4) {
                                    th = th4;
                                    Utils.close(bufferedReader);
                                    throw th;
                                }
                            }
                            long j2 = j;
                            Utils.close(bufferedReader);
                            HashSet hashSet2 = hashSet;
                            obj = null;
                            this.f14242.add(new qt0(qt0Var.f12506, qt0Var.f12509, qt0Var.f12508, qt0Var.f12510, j2, qt0Var.f12505));
                            hashSet = hashSet2;
                        }
                    }
                    this.f14242.add(new qt0(qt0Var.f12506, qt0Var.f12509, qt0Var.f12508, qt0Var.f12510, j2, qt0Var.f12505));
                    hashSet = hashSet2;
                } catch (Throwable unused5) {
                    return obj;
                }
                bufferedReader = null;
                long j22 = j;
                Utils.close(bufferedReader);
                HashSet hashSet22 = hashSet;
                obj = null;
            }
            obj = null;
            m7410.clear();
            this.f14243 = r17.size();
            hashSet.clear();
            return null;
        } catch (Throwable unused6) {
            return null;
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        String str;
        HostsManagement hostsManagement = this.f14244;
        hostsManagement.f17825.setVisibility(8);
        hostsManagement.f17823.clear();
        f5 f5Var = hostsManagement.f17823;
        StringBuilder sb = new StringBuilder();
        sb.append(hostsManagement.getString(R.string.agent_default));
        if (d43.m4567(hostsManagement.getApplicationContext()).f11149) {
            str = " <font color='" + d43.m4482(hostsManagement.getApplicationContext()) + "'>(" + hostsManagement.getString(R.string.state_disabled) + ")</font>";
        } else {
            str = "";
        }
        sb.append(str);
        f5Var.add(new qt0(2, -1, sb.toString(), hostsManagement.getString(R.string.internal), this.f14245, 1503989302000L));
        ArrayList arrayList = this.f14242;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hostsManagement.f17823.add((qt0) it.next());
        }
        arrayList.clear();
        hostsManagement.f17826.setText(Html.fromHtml(hostsManagement.getString(R.string.total_unique_domains, "<b>" + this.f14243 + "</b>")));
        hostsManagement.f17821.setVisibility(0);
        hostsManagement.f17822.setVisibility(0);
        hostsManagement.f17826.setVisibility(0);
        hostsManagement.f17827.setVisibility(0);
        hostsManagement.f17824.setVisibility(0);
        hostsManagement.f17823.notifyDataSetChanged();
    }

    @Override // i.xg0
    public final void onPreExecute() {
        HostsManagement hostsManagement = this.f14244;
        hostsManagement.f17825.setVisibility(0);
        hostsManagement.f17821.setVisibility(8);
        hostsManagement.f17822.setVisibility(8);
        hostsManagement.f17826.setVisibility(8);
        hostsManagement.f17827.setVisibility(8);
        hostsManagement.f17824.setVisibility(8);
    }
}
