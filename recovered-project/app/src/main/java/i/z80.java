package i;

import acr.browser.lightning.database.passwords.PasswordDatabase;
import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.LightningView;
import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.drawerlayout.widget.DrawerLayout;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.ERingtonePreference;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.IntegerPair;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import me.zhanghai.android.materialprogressbar.R;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeVisitor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class z80 implements v91, ra0, li1, y1, u62, NodeVisitor, ig0, fg0, f62, nz0, ge0, z1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17182;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f17183;

    public /* synthetic */ z80(Object obj, int i2) {
        this.f17182 = i2;
        this.f17183 = obj;
    }

    @Override // org.jsoup.select.NodeVisitor
    public void head(Node node, int i2) {
        String wholeText;
        StringBuilder sb = (StringBuilder) this.f17183;
        List list = Element.f18517;
        if (node instanceof DataNode) {
            wholeText = ((DataNode) node).getWholeData();
        } else if (node instanceof Comment) {
            wholeText = ((Comment) node).getData();
        } else if (!(node instanceof CDataNode)) {
            return;
        } else {
            wholeText = ((CDataNode) node).getWholeText();
        }
        sb.append(wholeText);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0019. Please report as an issue. */
    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f17182;
        Object obj = this.f17183;
        if (i2 != 4) {
            int i3 = 5;
            if (i2 != 5) {
                if (i2 == 6) {
                    lc0 lc0Var = (lc0) obj;
                    lc0Var.cancel();
                    try {
                        xm xmVar = (xm) lc0Var.f8925.get();
                        if (xmVar != null) {
                            xmVar.cancel();
                        }
                    } catch (Throwable unused) {
                    }
                    mi1Var.dismiss();
                    return;
                }
                if (i2 == 20) {
                    ((o11) obj).f10506 = mi1Var.m7286();
                    return;
                }
                if (i2 == 21) {
                    mi1Var.dismiss();
                    ((r11) obj).f12658.onDismissed();
                    return;
                }
                if (i2 == 24) {
                    ((HttpAuthHandler) obj).cancel();
                    return;
                }
                switch (i2) {
                    case 15:
                        kr0 kr0Var = (kr0) obj;
                        kr0Var.cancel();
                        kr0Var.onCancelled2();
                        return;
                    case 16:
                        jr0 jr0Var = (jr0) obj;
                        jr0Var.cancel();
                        try {
                            xm xmVar2 = (xm) jr0Var.f7957.get();
                            if (xmVar2 != null) {
                                xmVar2.cancel();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return;
                        }
                    case 17:
                        int i4 = HostsWhitelistManagement.f17835;
                        new w3((HostsWhitelistManagement) obj, mi1Var, i3).execute();
                        return;
                    case 18:
                        IDMDownloadListener.lambda$showAddDialog$18((DownloadInfo) obj, mi1Var, m30Var);
                        return;
                    default:
                        if (i2 == 26) {
                            int i5 = MainActivity.f17890;
                            mi1Var.dismiss();
                            ((tc1) obj).mo1159(Boolean.FALSE);
                            return;
                        } else if (i2 == 27) {
                            WebView webView = (WebView) obj;
                            int i6 = MainActivity.f17890;
                            if (webView.canGoBack()) {
                                webView.goBack();
                                return;
                            }
                            return;
                        }
                        break;
                }
            }
        }
        ((xd) obj).run();
    }

    @Override // i.z1
    public void onSubscribe(uj2 uj2Var) {
        ((acr.browser.lightning.activity.MainActivity) this.f17183).lambda$updateCookiePreference$0((hr1) uj2Var);
    }

    @Override // i.y1
    public boolean perform(View view, q1 q1Var) {
        DrawerLayout drawerLayout = (DrawerLayout) this.f17183;
        int i2 = DrawerLayout.LOCK_MODE_LOCKED_CLOSED;
        if (!drawerLayout.isDrawerOpen(view) || drawerLayout.getDrawerLockMode(view) == 2) {
            return false;
        }
        drawerLayout.closeDrawer(view);
        return true;
    }

    @Override // i.f62
    public Object run() {
        ((xg0) this.f17183).onPreExecute();
        return Boolean.TRUE;
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        ((LightningView) this.f17183).reload();
    }

    @Override // i.nz0
    /* renamed from: ۦۖ۠ */
    public Object mo6371(PasswordDatabase passwordDatabase) {
        return Integer.valueOf(passwordDatabase.deletePasswords((ArrayList) this.f17183));
    }

    @Override // i.u62
    /* renamed from: ۦۖۡ */
    public void mo6760(String str, String str2) {
        ERingtonePreference eRingtonePreference = (ERingtonePreference) this.f17183;
        int i2 = ERingtonePreference.f17774;
        eRingtonePreference.persistString(str);
        eRingtonePreference.setSummary(str2);
    }

    @Override // i.ra0
    /* renamed from: ۦۖۢ */
    public fq mo6678(fq fqVar) {
        Collection<?> collection = (Collection) this.f17183;
        ArrayList arrayList = new ArrayList((List) fqVar.f5709);
        if (arrayList.removeAll(collection)) {
            return new fq(fqVar.f5708, arrayList);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r6v6, types: [int, byte] */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public void m10335(gb gbVar) {
        byte b;
        int i2;
        byte b2;
        int i3 = this.f17182;
        Object obj = this.f17183;
        if (i3 != 11) {
            cy cyVar = (cy) obj;
            String str = cyVar.f3917;
            String str2 = cyVar.f3919;
            int i4 = cyVar.f3924;
            gbVar.m5500(i4 & 255);
            int i5 = gbVar.f6061;
            gbVar.m5500(0);
            boolean m4993 = e.m4993(i4, 4);
            String str3 = cyVar.f3923;
            if (m4993) {
                gbVar.m5507(str3);
            } else {
                gbVar.m5502(str3);
            }
            l80 l80Var = cyVar.f3925;
            if (l80Var != null) {
                l80Var.m6715(gbVar);
                b2 = 1;
            } else {
                b2 = 0;
            }
            byte b3 = cyVar.f3921;
            byte b4 = b3;
            if (b3 == 0) {
                ?? r6 = 2 >>> (cy.m4129(str2, str) ? 1 : 0);
                cyVar.f3921 = r6;
                b4 = r6;
            }
            i2 = b4 == 2 ? 1 : 0;
            if (str2 != null || i2 != 0) {
                b2 = (byte) (b2 | 2);
                gbVar.m5502(i2 != 0 ? "" : oy.m8013(str2));
            }
            if (str != null && i2 == 0) {
                b2 = (byte) (b2 | 4);
                gbVar.m5502(oy.m8013(str));
            }
            if (cyVar.f3918) {
                b2 = (byte) (b2 | 8);
            }
            if (i2 != 0) {
                b2 = (byte) (b2 | 16);
            }
            if (cyVar.m4143()) {
                b2 = (byte) (b2 | 32);
            }
            ((ql) gbVar.f6062).m8603(i5, b2);
            return;
        }
        cp1 cp1Var = (cp1) obj;
        int i6 = cp1Var.f3823;
        gbVar.m5506(i6);
        int i7 = gbVar.f6061;
        gbVar.m5500(0);
        String str4 = cp1Var.f3817;
        if (str4 != null) {
            if (e.m4993(i6, 16777216)) {
                gbVar.m5507(str4);
            } else {
                gbVar.m5502(str4);
            }
            b = 1;
        } else {
            b = 0;
        }
        String str5 = cp1Var.f3815;
        if (str5 != null) {
            b = (byte) (b | 2);
            gbVar.m5502(str5);
        }
        l80 l80Var2 = cp1Var.f3820;
        if (l80Var2 != null) {
            b = (byte) (b | 4);
            l80Var2.m6715(gbVar);
        }
        l80 l80Var3 = cp1Var.f3821;
        if (l80Var3 != null) {
            b = (byte) (b | 8);
            l80Var3.m6715(gbVar);
        }
        String str6 = cp1Var.f3818;
        if (str6 != null) {
            b = (byte) (b | 16);
            gbVar.m5502(str6);
        }
        if (cp1Var.f3822) {
            b = (byte) (b | 32);
        }
        if (cp1Var.f3824) {
            b = (byte) (b | 64);
        }
        fp1 fp1Var = cp1Var.f3812;
        if (fp1Var != null) {
            int i8 = fp1Var.f5706;
            int i9 = fp1Var.f5704;
            b = (byte) (b | Byte.MIN_VALUE);
            String str7 = fp1Var.f5702;
            int i10 = fp1Var.f5701;
            i2 = (i9 == 0 && i8 == 0) ? 0 : 1;
            l80 l80Var4 = fp1Var.f5703;
            if (l80Var4 != null) {
                i2 |= 2;
            }
            if (i10 != 0) {
                i2 |= 4;
            }
            if (str7 != null) {
                i2 |= 8;
            }
            gbVar.m5500(fp1Var.f5705);
            gbVar.m5500(i2);
            if ((i2 & 1) != 0) {
                gbVar.m5500(i9);
                gbVar.m5500(i8);
            }
            if ((i2 & 2) != 0) {
                l80Var4.m6715(gbVar);
            }
            if ((i2 & 4) != 0) {
                gbVar.m5506(i10);
            }
            if ((i2 & 8) != 0) {
                gbVar.m5507(str7);
            }
        }
        ((ql) gbVar.f6062).m8603(i7, b);
    }

    @Override // i.fg0
    /* renamed from: ۦۖۦ */
    public void mo3961(cy cyVar) {
        eg0 eg0Var = (eg0) this.f17183;
        int m7224 = mg0.m7224(cyVar);
        if (m7224 == 0) {
            eg0Var.f5025++;
        } else if (m7224 == 1) {
            eg0Var.f5024++;
        } else if (m7224 == 2) {
            eg0Var.f5026++;
        } else if (m7224 == 3) {
            eg0Var.f5023++;
        } else {
            if (m7224 != 4) {
                jk.m6316(f30.m5276(m7224, "Unknown cosmetic component: "));
                return;
            }
            eg0Var.f5021++;
        }
        if (m7224 == 4) {
            ((ArrayList) eg0Var.f5022).add(cyVar);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean m10336(mz mzVar, int i2, Bundle bundle) {
        rw rwVar;
        AppCompatEditText appCompatEditText = (AppCompatEditText) this.f17183;
        int i3 = Build.VERSION.SDK_INT;
        if ((i2 & 1) != 0) {
            try {
                ((g21) mzVar.f9939).mo5259();
                Parcelable parcelable = (Parcelable) ((g21) mzVar.f9939).mo5257();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception unused) {
            }
        }
        g21 g21Var = (g21) mzVar.f9939;
        ClipData clipData = new ClipData(g21Var.getDescription(), new ClipData.Item(g21Var.mo5258()));
        if (i3 >= 31) {
            rwVar = new qw(clipData, 2);
        } else {
            sw swVar = new sw();
            swVar.f13635 = clipData;
            swVar.f13637 = 2;
            rwVar = swVar;
        }
        rwVar.mo8704(g21Var.mo5256());
        rwVar.setExtras(bundle);
        return i63.m6027(appCompatEditText, rwVar.build()) == null;
    }

    @Override // i.v91
    /* renamed from: ۦۖۨ */
    public void mo8827(Object obj) {
        int i2 = this.f17182;
        Object obj2 = this.f17183;
        if (i2 == 0) {
            DownloadInfo downloadInfo = (DownloadInfo) obj;
            kr2 kr2Var = DownloadService.f17625;
            ((HashMap) obj2).put(Integer.valueOf(downloadInfo.getId()), new IntegerPair(R.styleable.AppCompatTheme_viewInflaterClass, downloadInfo.getRetries()));
            return;
        }
        HashSet hashSet = (HashSet) obj2;
        DownloadInfo downloadInfo2 = (DownloadInfo) obj;
        kr2 kr2Var2 = DownloadService.f17625;
        if (!downloadInfo2.isSystemDownload() || downloadInfo2.getSystemDownloadId() < 0) {
            return;
        }
        hashSet.add(Long.valueOf(downloadInfo2.getSystemDownloadId()));
    }

    @Override // i.ig0
    /* renamed from: ۦۖ۬ */
    public void mo3962(cp1 cp1Var) {
        hg0 hg0Var = (hg0) this.f17183;
        if (cp1Var.mo3575()) {
            hg0Var.f6633++;
            hg0Var.f6634.m5554(cp1.m4033(cp1Var.f3823 & (-262145), cp1Var.f3824, cp1Var.f3817, cp1Var.f3815, cp1Var.f3820, cp1Var.f3821, cp1Var.f3818, cp1Var.f3812));
            return;
        }
        hg0Var.f6632++;
        int[][] mo3577 = cp1Var.mo3577();
        hg0Var.f6636 = hg0Var.f6636 + mo3577.length;
        for (int[] iArr : mo3577) {
            hg0Var.f6635 = hg0Var.f6635 + iArr.length;
            for (int i2 : iArr) {
                hg0Var.f6639.m6768((i2 % hg0Var.f6638) + hg0Var.f6637);
            }
        }
        cp1Var.f3819 = null;
    }
}
