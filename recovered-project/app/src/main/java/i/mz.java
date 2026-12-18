package i;

import acr.browser.lightning.view.BookmarksWriter;
import android.content.ClipDescription;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.net.Network;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.GestureDetector;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.MenuItemHoverListener;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebArchive;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.BannerInfo;
import com.aspsine.multithreaddownload.core.DownloadButtonInjectionInfo;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.aspsine.multithreaddownload.util.Credential;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.aspsine.multithreaddownload.util.Resume;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.google.android.material.card.MaterialCardViewHelper;
import com.google.firebase.messaging.Constants;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.ab2;
import idm.internet.download.manager.EEditTextPreference;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.HostsManagement;
import idm.internet.download.manager.IDMVpnService;
import idm.internet.download.manager.MyToolbar;
import java.io.EOFException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.parser.Tag;
import org.jsoup.select.NodeVisitor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mz implements yw0, ae0, MenuItemHoverListener, ou, tr1, nr1, li1, NodeVisitor, ul2, sq0, d80, bc {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static mz f9937;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9938;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f9939;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final cr0 f9936 = new cr0(1);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final mz f9935 = new mz((char) 0, 2);

    public /* synthetic */ mz(char c, int i2) {
        this.f9938 = i2;
    }

    public mz(int i2) {
        this.f9938 = 12;
        TimeUnit.MINUTES.getClass();
        em2 em2Var = em2.f5136;
        em2Var.getClass();
        this.f9939 = new h22(em2Var, i2);
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [i.wg1, java.lang.Object] */
    public mz(int i2, byte b) {
        Object obj;
        ol1 ol1Var;
        this.f9938 = i2;
        if (i2 == 6) {
            obj = new AtomicInteger(0);
        } else if (i2 == 7) {
            obj = new AtomicReference(null);
        } else if (i2 == 14) {
            obj = i7.m6050(Looper.getMainLooper());
        } else {
            if (i2 == 22) {
                this.f9939 = null;
                return;
            }
            if (i2 != 29) {
                oz1 oz1Var = oz1.f11418;
                try {
                    ol1Var = (ol1) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    ol1Var = f9936;
                }
                ol1[] ol1VarArr = {cr0.f3828, ol1Var};
                ?? obj2 = new Object();
                obj2.f15751 = ol1VarArr;
                byte[] bArr = w21.f15530;
                obj = obj2;
            } else {
                obj = d80.f4270;
            }
        }
        this.f9939 = obj;
    }

    public mz(Context context) {
        this.f9938 = 0;
        this.f9939 = new om2(context);
    }

    public mz(Context context, MyToolbar myToolbar) {
        this.f9938 = 23;
        this.f9939 = new GestureDetector(context, myToolbar, null);
    }

    public mz(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f9938 = 28;
        this.f9939 = new f21(uri, clipDescription, uri2);
    }

    public mz(hr hrVar) {
        this.f9938 = 10;
        w21.m9768(hrVar, "output");
        this.f9939 = hrVar;
        hrVar.f6816 = this;
    }

    public mz(IDMVpnService iDMVpnService, Network network) {
        this.f9938 = 26;
        this.f9939 = network;
    }

    public /* synthetic */ mz(Object obj, int i2) {
        this.f9938 = i2;
        this.f9939 = obj;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static InetAddress m7341(Proxy proxy, tw0 tw0Var, d80 d80Var) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : p41.f11496[type.ordinal()]) == 1) {
            return (InetAddress) lr.m6823(d80Var.mo4783(tw0Var.f14279));
        }
        SocketAddress address = proxy.address();
        address.getClass();
        InetAddress address2 = ((InetSocketAddress) address).getAddress();
        address2.getClass();
        return address2;
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static mz m7342(Context context) {
        mz mzVar = f9937;
        if (mzVar == null) {
            synchronized (mz.class) {
                mzVar = f9937;
                if (mzVar == null) {
                    mzVar = new mz(context);
                    f9937 = mzVar;
                }
            }
        }
        return mzVar;
    }

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public static long m7343() {
        while (true) {
            long leastSignificantBits = UUID.randomUUID().getLeastSignificantBits();
            if (leastSignificantBits != 0 && leastSignificantBits != -1 && leastSignificantBits != Long.MIN_VALUE) {
                return leastSignificantBits;
            }
        }
    }

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    private final void m7344(ce0 ce0Var) {
    }

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    private final void m7345(ce0 ce0Var) {
    }

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public static String m7346(String str) {
        if (str != null && !str.isEmpty()) {
            return str.toUpperCase(Locale.ROOT);
        }
        jk.m6316("Missing download work ID");
        return null;
    }

    public void O(HashSet hashSet) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            if (hashSet.size() != 0) {
                ((cz) om2Var.f10826).getWritableDatabase().execSQL(TextUtils.concat("update banner_details set disable = 0 where ", d43.m4487(hashSet.size(), "id")).toString(), hashSet.toArray(new Long[0]));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // i.sq0
    public Object apply() {
        return (e3) this.f9939;
    }

    @Override // i.ou
    public void fetched(String str, String str2, String str3, vb1 vb1Var, String str4, int i2, int i3, String str5) {
        pu puVar = (pu) this.f9939;
        if (puVar.f11852 != 3) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(vb1Var);
            try {
                puVar.f11833.onResponse(null, puVar.f11825, puVar.f11846, 103, "Connected", str, vb1Var.f15132, str2, vb1Var.f15133, vb1Var.f15138, vb1Var.f15136, true, puVar.f11828, puVar.f11823, arrayList, str4, false, puVar.f11832, puVar.f11830, i2, i3, str5, true, null, null);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // org.jsoup.select.NodeVisitor
    public void head(Node node, int i2) {
        StringBuilder sb = (StringBuilder) this.f9939;
        if (node instanceof TextNode) {
            Element.m11071(sb, (TextNode) node);
            return;
        }
        if (node instanceof Element) {
            Element element = (Element) node;
            if (sb.length() > 0) {
                if ((element.isBlock() || element.nameIs("br") || (element.f18522.is(Tag.TextBoundary) && element.childNodeSize() > 0 && element.hasText())) && !TextNode.m11098(sb)) {
                    sb.append(' ');
                }
            }
        }
    }

    public void linkError(String str) {
        ((bi1) this.f9939).m3792(false);
    }

    public void linked(String str) {
        ((bi1) this.f9939).m3792(true);
    }

    public void notLinked(String str) {
        ((bi1) this.f9939).m3792(false);
    }

    @Override // i.tr1
    public ac3 onApplyWindowInsets(View view, ac3 ac3Var) {
        return ((CoordinatorLayout) this.f9939).setWindowInsets(ac3Var);
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        String str;
        int i2 = this.f9938;
        if (i2 == 17) {
            EEditTextPreference eEditTextPreference = (EEditTextPreference) this.f9939;
            try {
                String obj = mi1Var.f9660.getText().toString();
                if (EEditTextPreference.m10713(eEditTextPreference, obj)) {
                    eEditTextPreference.setText(obj);
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        int i3 = 0;
        if (i2 != 24) {
            xt0 xt0Var = ((wt0) this.f9939).f15902;
            try {
                new vt0(this, (HostsManagement) xt0Var.f16384.f5395, i3).execute();
                return;
            } catch (Exception e) {
                d43.m4315(((HostsManagement) xt0Var.f16384.f5395).getApplicationContext(), e.getMessage(), 1);
                return;
            }
        }
        int m4499 = d43.m4499(0, mi1Var.f9660.getText().toString().trim());
        HostsManagement hostsManagement = (HostsManagement) this.f9939;
        d43.m4567(hostsManagement.getApplicationContext()).f11259 = m4499;
        nx0 m4566 = d43.m4566(hostsManagement.getApplicationContext());
        if (m4499 > 0) {
            m4566.m7594(m4499, "hosts_auto_download_period");
        } else {
            m4566.m7609("hosts_auto_download_period");
        }
        MenuItem findItem = hostsManagement.f17828.getMenu().findItem(R.id.action_download_rebuild_hosts_auto);
        if (findItem != null) {
            if (m4499 > 0) {
                str = String.valueOf(m4499);
            } else {
                str = "(" + hostsManagement.getString(R.string.never) + ")";
            }
            findItem.setTitle(d43.m4451(hostsManagement, R.string.auto_download_rebuild_hosts_every_x_days, str));
        }
    }

    @Override // i.ae0
    public void onDismiss(ce0 ce0Var) {
    }

    @Override // i.ae0
    public void onIconClick(ce0 ce0Var, int i2, CharSequence charSequence) {
        p7 m8078;
        cb cbVar;
        if (this.f9938 != 8) {
            m8078 = p7.m8078();
            cbVar = new cb(2, charSequence);
        } else {
            m8078 = p7.m8078();
            cbVar = new cb(0, charSequence);
        }
        m8078.m8122(cbVar);
        ce0Var.m3954(i2);
    }

    @Override // i.ae0
    public void onItemClick(ce0 ce0Var, int i2, CharSequence charSequence) {
        int i3 = this.f9938;
        Object obj = this.f9939;
        if (i3 == 8) {
            ib ibVar = (ib) obj;
            ibVar.f7139.set(true);
            MaterialEditText materialEditText = ibVar.f7131;
            materialEditText.setEnabled(true);
            materialEditText.setTextProgrammatically(charSequence);
            ce0Var.dismiss();
            return;
        }
        MaterialEditText materialEditText2 = (MaterialEditText) obj;
        materialEditText2.setEnabled(true);
        materialEditText2.setText(charSequence);
        try {
            ce0Var.dismiss();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // androidx.appcompat.widget.MenuItemHoverListener
    public void onItemHoverEnter(tk1 tk1Var, MenuItem menuItem) {
        ho hoVar = (ho) this.f9939;
        Handler handler = hoVar.f6774;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = hoVar.f6795;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (tk1Var == ((go) arrayList.get(i2)).f6259) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            int i3 = i2 + 1;
            handler.postAtTime(new fo(this, i3 < arrayList.size() ? (go) arrayList.get(i3) : null, menuItem, tk1Var), tk1Var, SystemClock.uptimeMillis() + 200);
        }
    }

    @Override // androidx.appcompat.widget.MenuItemHoverListener
    public void onItemHoverExit(tk1 tk1Var, MenuItem menuItem) {
        ((ho) this.f9939).f6774.removeCallbacksAndMessages(tk1Var);
    }

    @Override // i.ou
    public void resourcesNotFetched(Set set, boolean z) {
        try {
            pu puVar = (pu) this.f9939;
            puVar.f11833.onResourcesNotFetched(puVar.f11846, set, z);
        } catch (Throwable unused) {
        }
    }

    @Override // org.jsoup.select.NodeVisitor
    public void tail(Node node, int i2) {
        StringBuilder sb = (StringBuilder) this.f9939;
        if (node instanceof Element) {
            Element element = (Element) node;
            Node nextSibling = node.nextSibling();
            if (!element.f18522.is(Tag.TextBoundary) && element.f18522.isInline()) {
                for (int i3 = 0; i3 < element.childNodeSize(); i3++) {
                    Node childNode = element.childNode(i3);
                    if (!(childNode instanceof Element) || !((Element) childNode).isBlock()) {
                    }
                }
                return;
            }
            if (((nextSibling instanceof TextNode) || ((nextSibling instanceof Element) && ((Element) nextSibling).f18522.isInline())) && !TextNode.m11098(sb)) {
                sb.append(' ');
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:5:0x000b, B:11:0x002f, B:13:0x0034, B:16:0x0046, B:19:0x0053, B:27:0x0060, B:28:0x0063, B:8:0x0015, B:24:0x002c), top: B:4:0x000b, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0046 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:5:0x000b, B:11:0x002f, B:13:0x0034, B:16:0x0046, B:19:0x0053, B:27:0x0060, B:28:0x0063, B:8:0x0015, B:24:0x002c), top: B:4:0x000b, inners: #1, #2 }] */
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m7347(int i2, String str, String str2, boolean z, int i3) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (str == null) {
            str = "";
        }
        try {
            SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
            boolean z2 = false;
            Cursor cursor = null;
            try {
                cursor = writableDatabase.rawQuery("select tab_id from browser_tab_urls where tab_id = ? limit 1", new String[]{String.valueOf(i2)});
                if (cursor.getCount() > 0) {
                    z2 = true;
                }
            } finally {
                try {
                    if (!z2) {
                    }
                } finally {
                }
            }
            if (!z2) {
                writableDatabase.execSQL("update browser_tab_urls set url = ?, title = ?, d_mode = ? where tab_id = ?", new Object[]{str, str2, Integer.valueOf(z ? 1 : 0), Integer.valueOf(i2)});
                return;
            }
            Integer valueOf = Integer.valueOf(i2);
            Integer valueOf2 = Integer.valueOf(z ? 1 : 0);
            if (i3 > 0) {
                i2 = i3;
            }
            writableDatabase.execSQL("insert into browser_tab_urls(tab_id, url, title, d_mode, order_id) values(?, ?, ?, ?, ?)", new Object[]{valueOf, str, str2, valueOf2, Integer.valueOf(i2)});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public void m7348(String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
            writableDatabase.execSQL("delete from recent_folders where upper(path) = ?", new Object[]{str.toUpperCase(Locale.ROOT)});
            writableDatabase.execSQL("insert into recent_folders(path) values(?)", new Object[]{str});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public void m7349(String str) {
        SQLiteDatabase writableDatabase = ((cz) ((om2) this.f9939).f10826).getWritableDatabase();
        writableDatabase.execSQL("delete from protected_content_consent where host = ?", new Object[]{str});
        writableDatabase.execSQL("insert into protected_content_consent(host, selected) values(?, 1)", new Object[]{str});
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m7350(HashSet hashSet) {
        boolean z;
        SQLiteDatabase writableDatabase = ((cz) ((om2) this.f9939).f10826).getWritableDatabase();
        StringBuilder sb = new StringBuilder("insert into host_whitelist(host) select ");
        if (writableDatabase.inTransaction()) {
            z = false;
        } else {
            writableDatabase.beginTransaction();
            z = true;
        }
        try {
            Iterator it = hashSet.iterator();
            Boolean bool = null;
            loop0: while (true) {
                int i2 = 0;
                while (it.hasNext()) {
                    String str = (String) it.next();
                    sb.append("'");
                    sb.append(str.replaceAll("'", "''"));
                    sb.append("' as host union all select ");
                    i2++;
                    if (i2 >= 450) {
                        break;
                    } else {
                        bool = Boolean.FALSE;
                    }
                }
                bool = Boolean.TRUE;
                writableDatabase.execSQL(sb.substring(0, sb.length() - 18));
                sb.setLength(0);
                sb.append("insert into host_whitelist(host) select ");
            }
            if (bool != null && !bool.booleanValue()) {
                writableDatabase.execSQL(sb.substring(0, sb.length() - 18));
            }
            if (z) {
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            }
        } catch (Throwable th) {
            if (z) {
                writableDatabase.endTransaction();
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int m7351(String str) {
        SQLiteDatabase writableDatabase = ((cz) ((om2) this.f9939).f10826).getWritableDatabase();
        writableDatabase.execSQL("insert into host_sources(host) values(?)", new Object[]{str});
        Cursor rawQuery = writableDatabase.rawQuery("select _id from host_sources where host = ?", new String[]{str});
        try {
            if (rawQuery.moveToNext()) {
                return rawQuery.getInt(rawQuery.getColumnIndex("_id"));
            }
            d43.m4385(rawQuery);
            return -1;
        } finally {
            d43.m4385(rawQuery);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int m7352(String str) {
        SQLiteDatabase writableDatabase = ((cz) ((om2) this.f9939).f10826).getWritableDatabase();
        writableDatabase.execSQL("insert into host_whitelist(host) values(?)", new Object[]{str});
        Cursor rawQuery = writableDatabase.rawQuery("select _id from host_whitelist where host = ?", new String[]{str});
        try {
            if (rawQuery.moveToNext()) {
                return rawQuery.getInt(rawQuery.getColumnIndex("_id"));
            }
            d43.m4385(rawQuery);
            return -1;
        } finally {
            d43.m4385(rawQuery);
        }
    }

    @Override // i.yw0
    /* renamed from: ۦۖۛ */
    public Cursor mo6412(String str, String str2) {
        String m;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        SQLiteDatabase readableDatabase = ((cz) om2Var.f10826).getReadableDatabase();
        if (TextUtils.isEmpty(str2)) {
            m = "select * from " + str;
        } else {
            m = ab2.AnonymousClass0.m("select * from ", str, " order by ", str2);
        }
        return readableDatabase.rawQuery(m, null);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public void m7353(Collection collection) {
        boolean z;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (collection == null || collection.size() == 0) {
            return;
        }
        SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
        if (writableDatabase.inTransaction()) {
            z = false;
        } else {
            writableDatabase.beginTransaction();
            z = true;
        }
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                om2Var.m7714((AdblockerListSource) it.next(), writableDatabase);
            }
            if (z) {
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            }
        } catch (Throwable th) {
            if (z) {
                writableDatabase.endTransaction();
            }
            throw th;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public void m7354(AdblockerListSource adblockerListSource) {
        ((om2) this.f9939).m7714(adblockerListSource, null);
    }

    @Override // i.yw0
    /* renamed from: ۦۖ۠ */
    public void mo6414(String str, HashSet hashSet) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (TextUtils.isEmpty(str) || hashSet.size() == 0) {
            return;
        }
        ((cz) om2Var.f10826).getWritableDatabase().delete(str, TextUtils.concat("_id in(", TextUtils.join(",", hashSet), ")").toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /* JADX WARN: Type inference failed for: r9v2, types: [i.zk, java.lang.Object] */
    @Override // i.bc
    /* renamed from: ۦۖۡ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ma mo3539(f72 f72Var, v52 v52Var) {
        String str;
        List<oo> list;
        PasswordAuthentication requestPasswordAuthentication;
        Charset forName;
        d80 d80Var;
        it0 it0Var = v52Var.f15008;
        int i2 = v52Var.f15012;
        if (i2 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i2 != 407) {
                list = xf0.f16260;
                ma maVar = v52Var.f15010;
                tw0 tw0Var = (tw0) maVar.f9495;
                boolean z = v52Var.f15012 == 407;
                Proxy proxy = f72Var == null ? f72Var.f5425 : Proxy.NO_PROXY;
                for (oo ooVar : list) {
                    if ("Basic".equalsIgnoreCase(ooVar.f10829)) {
                        d80 d80Var2 = (f72Var == null || (d80Var = f72Var.f5426.f16065) == null) ? (d80) this.f9939 : d80Var;
                        if (z) {
                            SocketAddress address = proxy.address();
                            address.getClass();
                            InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                            requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), m7341(proxy, tw0Var, d80Var2), inetSocketAddress.getPort(), tw0Var.f14283, (String) ooVar.f10828.get("realm"), ooVar.f10829, tw0Var.m9396(), Authenticator.RequestorType.PROXY);
                        } else {
                            String str2 = tw0Var.f14279;
                            proxy.getClass();
                            requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(str2, m7341(proxy, tw0Var, d80Var2), tw0Var.f14277, tw0Var.f14283, (String) ooVar.f10828.get("realm"), ooVar.f10829, tw0Var.m9396(), Authenticator.RequestorType.SERVER);
                        }
                        if (requestPasswordAuthentication != null) {
                            String str3 = z ? "Proxy-Authorization" : "Authorization";
                            String userName = requestPasswordAuthentication.getUserName();
                            userName.getClass();
                            char[] password = requestPasswordAuthentication.getPassword();
                            password.getClass();
                            String str4 = new String(password);
                            String str5 = (String) ooVar.f10828.get("charset");
                            if (str5 != null) {
                                try {
                                    forName = Charset.forName(str5);
                                    forName.getClass();
                                } catch (Exception unused) {
                                }
                                String m3629 = b23.m3629(userName, str4, forName);
                                y42 m7198 = maVar.m7198();
                                m7198.m10032(str3, m3629);
                                return new ma(m7198);
                            }
                            forName = yp.f16916;
                            String m36292 = b23.m3629(userName, str4, forName);
                            y42 m71982 = maVar.m7198();
                            m71982.m10032(str3, m36292);
                            return new ma(m71982);
                        }
                    }
                }
                return null;
            }
            str = "Proxy-Authenticate";
        }
        xl xlVar = rw0.f13119;
        ArrayList arrayList = new ArrayList();
        int size = it0Var.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (str.equalsIgnoreCase(it0Var.m6155(i3))) {
                ?? obj = new Object();
                obj.m10406(it0Var.m6152(i3));
                try {
                    rw0.m8926(obj, arrayList);
                } catch (EOFException unused2) {
                    Logger logger = lv1.f9168;
                    lv1.f9169.mo3671(5, "Unable to parse challenge");
                }
            }
        }
        list = arrayList;
        ma maVar2 = v52Var.f15010;
        tw0 tw0Var2 = (tw0) maVar2.f9495;
        if (v52Var.f15012 == 407) {
        }
        if (f72Var == null) {
        }
        while (r2.hasNext()) {
        }
        return null;
    }

    @Override // i.yw0
    /* renamed from: ۦۖۢ */
    public void mo6415(String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
        writableDatabase.delete(str, null, null);
        try {
            writableDatabase.execSQL("delete from sqlite_sequence where name=?", new Object[]{str});
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean m7355(AdblockerListSource adblockerListSource) {
        boolean z;
        om2 om2Var = (om2) this.f9939;
        SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
        if (writableDatabase.inTransaction()) {
            z = false;
        } else {
            writableDatabase.beginTransaction();
            z = true;
        }
        try {
            Cursor rawQuery = writableDatabase.rawQuery("select uuid from adblocker_filter_source_details where source_type = ? and source_url = ? limit 1", new String[]{String.valueOf(adblockerListSource.getSourceType()), d43.m4429(adblockerListSource.getSourceUrl())});
            try {
                if (rawQuery.getCount() > 0) {
                    return false;
                }
                d43.m4385(rawQuery);
                om2Var.m7714(adblockerListSource, writableDatabase);
                if (!z) {
                    return true;
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                return true;
            } finally {
                d43.m4385(rawQuery);
            }
        } finally {
            if (z) {
                writableDatabase.endTransaction();
            }
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void m7356(String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            ((cz) om2Var.f10826).getWritableDatabase().execSQL("insert into domain_disable_context_menu(domain) values(?)", new Object[]{str.toLowerCase(Locale.ROOT)});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public long m7357(String str, int i2, int i3, boolean z, long j, long j2, long j3) {
        if (i2 < 0 || i2 > 2) {
            jk.m6316("Unknown download work operation");
            return 0L;
        }
        String m7346 = m7346(str);
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f9939;
        rr rrVar = new rr(sQLiteDatabase);
        try {
            sQLiteDatabase.beginTransaction();
            try {
                long m8893 = rrVar.m8893(m7346, i2, i3, z, j, j2, j3);
                if (m8893 == 0) {
                    throw new IllegalStateException("Accepted download has no durable row");
                }
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                return m8893;
            } catch (Throwable th) {
                sQLiteDatabase.endTransaction();
                throw th;
            }
        } finally {
            rrVar.m8894();
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public yy m7358(ArrayList arrayList, long j) {
        SQLiteDatabase sQLiteDatabase;
        int i2;
        String m7346;
        int i3;
        int i4;
        long[] jArr;
        boolean z;
        int i5;
        long j2;
        long j3;
        int i6;
        int i7;
        SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) this.f9939;
        long[] jArr2 = new long[arrayList.size()];
        Arrays.fill(jArr2, -1L);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i8 = ((sa0) it.next()).f13409;
            if (i8 < 0 || i8 > 2) {
                jk.m6316("Unknown download work operation");
                return null;
            }
        }
        rr rrVar = new rr(sQLiteDatabase2);
        int i9 = 0;
        while (i9 < arrayList.size()) {
            try {
                int size = arrayList.size();
                int i10 = i9 + m31.DEFAULT_DRAG_ANIMATION_DURATION;
                int min = Math.min(size, i10);
                int i11 = min - i9;
                long[] jArr3 = new long[i11];
                sQLiteDatabase2.beginTransaction();
                int i12 = i9;
                while (i12 < min) {
                    try {
                        sa0 sa0Var = (sa0) arrayList.get(i12);
                        i2 = i12 - i9;
                        m7346 = m7346(sa0Var.f13410);
                        i3 = i10;
                        i4 = sa0Var.f13409;
                        jArr = jArr3;
                        z = sa0Var.f13411;
                        i5 = i12;
                        j2 = sa0Var.f13408;
                        rr rrVar2 = rrVar;
                        try {
                            j3 = sa0Var.f13407;
                            i6 = i11;
                            i7 = min;
                            sQLiteDatabase = sQLiteDatabase2;
                            rrVar = rrVar2;
                        } catch (Throwable th) {
                            th = th;
                            rrVar = rrVar2;
                            sQLiteDatabase = sQLiteDatabase2;
                            sQLiteDatabase.endTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        jArr[i2] = rrVar.m8893(m7346, i4, 0, z, j2, j3, j);
                        i12 = i5 + 1;
                        i11 = i6;
                        jArr3 = jArr;
                        i10 = i3;
                        min = i7;
                        sQLiteDatabase2 = sQLiteDatabase;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteDatabase.endTransaction();
                        throw th;
                    }
                }
                SQLiteDatabase sQLiteDatabase3 = sQLiteDatabase2;
                int i13 = i10;
                int i14 = i11;
                long[] jArr4 = jArr3;
                sQLiteDatabase3.setTransactionSuccessful();
                sQLiteDatabase3.endTransaction();
                System.arraycopy(jArr4, 0, jArr2, i9, i14);
                i9 = i13;
                sQLiteDatabase2 = sQLiteDatabase3;
            } catch (RuntimeException e) {
                return new yy(jArr2, e, false);
            } finally {
                rrVar.m8894();
            }
        }
        return new yy(jArr2, null, false);
    }

    @Override // i.d80
    /* renamed from: ۦۖۨ */
    public List mo4783(String str) {
        return IDMVpnService.m10740(str, (Network) this.f9939);
    }

    @Override // i.nr1
    /* renamed from: ۦۖ۫ */
    public void mo6107(Object obj) {
        k81 k81Var = (k81) obj;
        androidx.fragment.app.g gVar = (androidx.fragment.app.g) this.f9939;
        if (k81Var == null || !androidx.fragment.app.g.access$200(gVar)) {
            return;
        }
        View requireView = gVar.requireView();
        if (requireView.getParent() != null) {
            jk.m6318("DialogFragment can not be attached to a container view");
        } else if (androidx.fragment.app.g.access$000(gVar) != null) {
            if (FragmentManager.isLoggingEnabled(3)) {
                Objects.toString(androidx.fragment.app.g.access$000(gVar));
            }
            androidx.fragment.app.g.access$000(gVar).setContentView(requireView);
        }
    }

    @Override // i.ul2
    /* renamed from: ۦۖ۬ */
    public void mo5795() {
        d43.m4567(((FolderPicker) this.f9939).getApplicationContext()).f11356 = true;
        d43.m4566(d43.f4112).m7591("fptswn", true);
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public ArrayList m7359() {
        ArrayList arrayList;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select tab_id, url, title, d_mode, order_id from incognito_browser_tab_urls order by order_id, tab_id", null);
                arrayList = new ArrayList(cursor.getCount());
                while (cursor.moveToNext()) {
                    arrayList.add(new ll2(cursor.getInt(cursor.getColumnIndex("tab_id")), cursor.getString(cursor.getColumnIndex("url")), cursor.getString(cursor.getColumnIndex(BookmarksWriter.TITLE)), cursor.getInt(cursor.getColumnIndex("d_mode")) == 1, cursor.getInt(cursor.getColumnIndex("order_id"))));
                }
            } catch (Exception unused) {
                arrayList = new ArrayList(0);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public HashSet m7360() {
        HashSet hashSet;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select domain from url_app_mapping_details", null);
                hashSet = new HashSet(cursor.getCount());
                while (cursor.moveToNext()) {
                    hashSet.add(cursor.getString(cursor.getColumnIndex("domain")));
                }
            } catch (Exception unused) {
                hashSet = new HashSet(0);
            }
            return hashSet;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public HashMap m7361() {
        HashMap hashMap;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select domain, mapping from url_app_mapping_details", null);
                hashMap = new HashMap(cursor.getCount());
                while (cursor.moveToNext()) {
                    hashMap.put(cursor.getString(cursor.getColumnIndex("domain")), cursor.getString(cursor.getColumnIndex("mapping")));
                }
            } catch (Exception unused) {
                hashMap = new HashMap(0);
            }
            return hashMap;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public HashSet m7362(l50 l50Var) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashSet hashSet = new HashSet();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select host from host_whitelist where selected > 0 order by _id asc", null);
            while (cursor.moveToNext()) {
                hashSet.add(Integer.valueOf(d43.m4432(cursor.getString(cursor.getColumnIndex("host")))));
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return hashSet;
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public AdblockerListSource m7363(String str) {
        Throwable th;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        AdblockerListSource adblockerListSource = null;
        try {
            Cursor rawQuery = ((cz) om2Var.f10826).getWritableDatabase().rawQuery("select * from adblocker_filter_source_details where uuid = ? order by order_id limit 1", new String[]{str});
            try {
                if (rawQuery.moveToNext()) {
                    adblockerListSource = new AdblockerListSource(rawQuery.getString(rawQuery.getColumnIndex("uuid")), rawQuery.getInt(rawQuery.getColumnIndex("order_id")));
                    adblockerListSource.setEnabled(rawQuery.getInt(rawQuery.getColumnIndex("enabled")) == 1);
                    adblockerListSource.setTrusted(rawQuery.getInt(rawQuery.getColumnIndex("trusted")) == 1);
                    adblockerListSource.setName(rawQuery.getString(rawQuery.getColumnIndex("name")));
                    adblockerListSource.setSourceType(rawQuery.getInt(rawQuery.getColumnIndex("source_type")));
                    adblockerListSource.setSourceUrl(rawQuery.getString(rawQuery.getColumnIndex("source_url")));
                    adblockerListSource.setSourceSize(rawQuery.getLong(rawQuery.getColumnIndex("source_size")));
                    adblockerListSource.setSourceLastModified(rawQuery.getLong(rawQuery.getColumnIndex("source_last_modified")));
                    adblockerListSource.setLocalPath(rawQuery.getString(rawQuery.getColumnIndex("local_path")));
                    adblockerListSource.setLocalSize(rawQuery.getLong(rawQuery.getColumnIndex("local_size")));
                    adblockerListSource.setLocalLastUpdated(rawQuery.getLong(rawQuery.getColumnIndex("local_last_updated")));
                    adblockerListSource.setTotalFilterCount(rawQuery.getInt(rawQuery.getColumnIndex("total_filter_count")));
                    adblockerListSource.setLastStatusText(rawQuery.getString(rawQuery.getColumnIndex("last_status_text")));
                    adblockerListSource.setLocalFileExists(d43.m4423(adblockerListSource.getLocalPath(true)));
                    if (TextUtils.isEmpty(adblockerListSource.getLocalPath(false))) {
                        String m7846 = d43.m4567(d43.f4112).m7846(adblockerListSource.getUuid());
                        if (!TextUtils.isEmpty(m7846)) {
                            adblockerListSource.setLocalPath(m7846);
                        }
                    }
                }
                d43.m4385(rawQuery);
                return adblockerListSource;
            } catch (Throwable th2) {
                th = th2;
                cursor = rawQuery;
                d43.m4385(cursor);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public void m7364(long j, String str) {
        SQLiteStatement compileStatement = ((SQLiteDatabase) this.f9939).compileStatement("DELETE FROM download_service_work WHERE tag = ? AND token = ?");
        try {
            compileStatement.bindString(1, m7346(str));
            compileStatement.bindLong(2, j);
            compileStatement.executeUpdateDelete();
        } finally {
            compileStatement.close();
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public ArrayList m7365() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select host from host_sources where selected > 0 order by _id asc", null);
            while (cursor.moveToNext()) {
                arrayList.add(cursor.getString(cursor.getColumnIndex("host")));
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return arrayList;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public HashMap m7366() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getWritableDatabase().rawQuery("select uuid, source_url from adblocker_filter_source_details", null);
            HashMap hashMap = new HashMap(cursor.getCount());
            while (cursor.moveToNext()) {
                hashMap.put(cursor.getString(cursor.getColumnIndex("source_url")), cursor.getString(cursor.getColumnIndex("uuid")));
            }
            return hashMap;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public ArrayList m7367(AtomicInteger atomicInteger) {
        return om2.m7690(((cz) ((om2) this.f9939).f10826).getWritableDatabase(), true, atomicInteger);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public void m7368() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            ((cz) om2Var.f10826).getWritableDatabase().delete("browser_tab_urls", null, null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public void m7369(String str, String str2) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        if (d43.m4749(str) || d43.m4749(str2)) {
            return;
        }
        SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
        ArrayList arrayList = new ArrayList();
        Locale locale = Locale.ROOT;
        cursor = writableDatabase.rawQuery("select tag from downloads where upper(path) = ? and upper(name) = ?", new String[]{str.toUpperCase(locale), str2.toUpperCase(locale)});
        while (cursor.moveToNext()) {
            arrayList.add(cursor.getString(cursor.getColumnIndex("tag")).toUpperCase(Locale.ROOT));
        }
        d43.m4385(cursor);
        if (arrayList.size() > 0) {
            String join = TextUtils.join("','", arrayList);
            arrayList.clear();
            StringBuilder sb = new StringBuilder();
            sb.append("delete from downloads where upper(tag) in('");
            sb.append(join);
            sb.append("')");
            writableDatabase.execSQL(sb.toString());
            sb.setLength(0);
            sb.append("delete from threads where upper(tag) in('");
            sb.append(join);
            sb.append("')");
            writableDatabase.execSQL(sb.toString());
            sb.setLength(0);
        }
        d43.m4385(cursor);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public synchronized boolean m7370(List list) {
        return ((om2) this.f9939).m7712(list);
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public void m7371(HashSet hashSet) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            if (hashSet.size() != 0) {
                ((cz) om2Var.f10826).getWritableDatabase().execSQL(TextUtils.concat("update banner_details set disable = 1 where ", d43.m4487(hashSet.size(), "id")).toString(), hashSet.toArray(new Long[0]));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public void m7372() {
        Socket socket;
        h22 h22Var = (h22) this.f9939;
        Iterator it = h22Var.f6421.iterator();
        it.getClass();
        while (it.hasNext()) {
            g22 g22Var = (g22) it.next();
            g22Var.getClass();
            synchronized (g22Var) {
                if (g22Var.f5889.isEmpty()) {
                    it.remove();
                    g22Var.f5895 = true;
                    socket = g22Var.f5891;
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                ve3.m9672(socket);
            }
        }
        if (h22Var.f6421.isEmpty()) {
            h22Var.f6425.m4867();
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public void m7373(int i2, boolean z) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (i2 < 0) {
            HashMap hashMap = d43.O;
            return;
        }
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
                HashSet hashSet = new HashSet();
                long m4645 = d43.m4645() - TimeUnit.DAYS.toMillis(i2);
                cursor = z ? writableDatabase.rawQuery("select tag, state from downloads where state = ? and cast(addedon as long) < ?", new String[]{String.valueOf(105), String.valueOf(m4645)}) : writableDatabase.rawQuery("select tag, state from downloads where cast(addedon as long) < ?", new String[]{String.valueOf(m4645)});
                while (cursor.moveToNext()) {
                    hashSet.add(cursor.getString(cursor.getColumnIndex("tag")).toUpperCase(Locale.ROOT));
                }
                d43.m4385(cursor);
                if (hashSet.size() > 0) {
                    String join = TextUtils.join("','", hashSet);
                    hashSet.clear();
                    StringBuilder sb = new StringBuilder();
                    sb.append("delete from downloads where upper(tag) in('");
                    sb.append(join);
                    sb.append("')");
                    writableDatabase.execSQL(sb.toString());
                    sb.setLength(0);
                    sb.append("delete from threads where upper(tag) in('");
                    sb.append(join);
                    sb.append("')");
                    writableDatabase.execSQL(sb.toString());
                    sb.setLength(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public void m7374(String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
            writableDatabase.execSQL("delete from protected_content_consent where host = ?", new Object[]{str});
            writableDatabase.execSQL("insert into protected_content_consent(host, selected) values(?, 0)", new Object[]{str});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public synchronized void m7375(String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
            Locale locale = Locale.ROOT;
            writableDatabase.execSQL("delete from threads where upper(tag) = ?", new Object[]{str.toUpperCase(locale)});
            writableDatabase.execSQL("delete from downloads where upper(tag) = ?", new Object[]{str.toUpperCase(locale)});
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public HashMap m7376(HashSet hashSet) {
        String str;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashMap hashMap = new HashMap();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select tag, path, name, info_hash from downloads where state not in(?, ?)", new String[]{String.valueOf(105), String.valueOf(135)});
            while (cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndex("path"));
                Set set = (Set) hashMap.get(string);
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(string, set);
                }
                String string2 = cursor.getString(cursor.getColumnIndex("tag"));
                hashSet.add(string2);
                String string3 = cursor.getString(cursor.getColumnIndex("info_hash"));
                if (TextUtils.isEmpty(string3)) {
                    set.add(string2);
                    str = cursor.getString(cursor.getColumnIndex("name"));
                } else {
                    str = "." + string3;
                }
                set.add(str);
            }
            return hashMap;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public HashSet m7377() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashSet hashSet = new HashSet();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select upper(tag) from downloads", null);
            while (cursor.moveToNext()) {
                hashSet.add(cursor.getString(0));
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return hashSet;
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public ArrayList m7378() {
        ArrayList arrayList;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select script_id from browser_download_button_injection", null);
                arrayList = new ArrayList(cursor.getCount());
                while (cursor.moveToNext()) {
                    arrayList.add(cursor.getString(cursor.getColumnIndex("script_id")));
                }
            } catch (Throwable unused) {
                arrayList = new ArrayList(0);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public HashSet m7379() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashSet hashSet = new HashSet();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select uri, referer from downloads", null);
            while (cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndex("uri"));
                hashSet.add(string);
                String string2 = cursor.getString(cursor.getColumnIndex("referer"));
                if (d43.m4263(string, string2) || d43.m4585(string2)) {
                    hashSet.add(string2);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return hashSet;
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public HashSet m7380(String str, String str2) {
        Cursor rawQuery;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            if (d43.m4749(str)) {
                return new HashSet(0);
            }
            SQLiteDatabase readableDatabase = ((cz) om2Var.f10826).getReadableDatabase();
            if (TextUtils.isEmpty(str2)) {
                rawQuery = readableDatabase.rawQuery("select name from downloads where upper(path) = ?", new String[]{str.toUpperCase(Locale.ROOT)});
            } else {
                Locale locale = Locale.ROOT;
                rawQuery = readableDatabase.rawQuery("select name from downloads where upper(path) = ? and upper(tag) <> ?", new String[]{str.toUpperCase(locale), str2.toUpperCase(locale)});
            }
            Cursor cursor = rawQuery;
            HashSet hashSet = new HashSet(cursor.getCount());
            while (cursor.moveToNext()) {
                hashSet.add(Integer.valueOf(d43.m4421(cursor.getString(cursor.getColumnIndex("name")))));
            }
            d43.m4385(cursor);
            return hashSet;
        } catch (Exception unused) {
            d43.m4385(null);
            return new HashSet(0);
        } catch (Throwable th) {
            d43.m4385(null);
            throw th;
        }
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public HashSet m7381() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashSet hashSet = new HashSet();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select distinct path from downloads", null);
            while (cursor.moveToNext()) {
                hashSet.add(cursor.getString(cursor.getColumnIndex("path")));
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return hashSet;
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public HashMap m7382() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select * from browser_download_button_injection", null);
            HashMap hashMap = new HashMap(cursor.getCount());
            while (cursor.moveToNext()) {
                DownloadButtonInjectionInfo downloadButtonInjectionInfo = new DownloadButtonInjectionInfo();
                downloadButtonInjectionInfo.setScriptId(cursor.getInt(cursor.getColumnIndex("script_id")));
                downloadButtonInjectionInfo.setUrl(cursor.getString(cursor.getColumnIndex("url")));
                downloadButtonInjectionInfo.setDomain(cursor.getString(cursor.getColumnIndex("domain")));
                downloadButtonInjectionInfo.setMatchCondition(cursor.getString(cursor.getColumnIndex("match_condition")));
                downloadButtonInjectionInfo.setDisableDefaultAVCapture(cursor.getInt(cursor.getColumnIndex("disable_def_av_capture")));
                downloadButtonInjectionInfo.setScript(cursor.getString(cursor.getColumnIndex("script")));
                if (TextUtils.isEmpty(downloadButtonInjectionInfo.getDomain())) {
                    downloadButtonInjectionInfo.setDomain(d43.m4508(downloadButtonInjectionInfo.getUrl()));
                }
                List list = (List) hashMap.get(downloadButtonInjectionInfo.getDomain());
                if (list == null) {
                    list = new ArrayList();
                    hashMap.put(downloadButtonInjectionInfo.getDomain(), list);
                }
                list.add(downloadButtonInjectionInfo);
            }
            return hashMap;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public HashMap m7383() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashMap hashMap = new HashMap();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select tag, path from downloads where lower(path) like 'content%'", null);
            while (cursor.moveToNext()) {
                hashMap.put(cursor.getString(cursor.getColumnIndex("tag")), cursor.getString(cursor.getColumnIndex("path")));
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return hashMap;
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public ArrayList m7384(LinkedHashMap linkedHashMap, xw0 xw0Var) {
        Throwable th;
        HashSet hashSet;
        Cursor rawQuery;
        ArrayList arrayList;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Cursor cursor = null;
        try {
            hashSet = new HashSet(linkedHashMap.keySet());
            rawQuery = ((cz) om2Var.f10826).getReadableDatabase().rawQuery(TextUtils.concat("select * from threads where ", d43.m4487(hashSet.size(), "upper(tag)"), " order by id asc").toString(), (String[]) hashSet.toArray(new String[0]));
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            hashSet.clear();
            while (true) {
                if (!rawQuery.moveToNext()) {
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            arrayList = new ArrayList(linkedHashMap2.values());
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        if (xw0Var.isCancelled()) {
                            arrayList = new ArrayList(0);
                            break;
                        }
                        if (!linkedHashMap2.containsKey(entry.getKey())) {
                            linkedHashMap2.put((String) entry.getKey(), new s80((DownloadInfo) entry.getValue(), null));
                        }
                    }
                } else {
                    if (xw0Var.isCancelled()) {
                        arrayList = new ArrayList(0);
                        break;
                    }
                    ThreadInfo threadInfo = new ThreadInfo();
                    threadInfo.f1790 = rawQuery.getInt(rawQuery.getColumnIndex("id"));
                    threadInfo.m2644(rawQuery.getString(rawQuery.getColumnIndex("tag")));
                    threadInfo.f1792 = rawQuery.getLong(rawQuery.getColumnIndex("end"));
                    threadInfo.f1793 = rawQuery.getLong(rawQuery.getColumnIndex("start"));
                    threadInfo.f1787 = rawQuery.getLong(rawQuery.getColumnIndex("finished"));
                    threadInfo.f1788 = rawQuery.getLong(rawQuery.getColumnIndex("length"));
                    threadInfo.f1802 = rawQuery.getString(rawQuery.getColumnIndex("uri"));
                    threadInfo.f1803 = rawQuery.getString(rawQuery.getColumnIndex("uri_resoluted"));
                    threadInfo.f1789 = rawQuery.getLong(rawQuery.getColumnIndex("position"));
                    try {
                        threadInfo.f1797 = rawQuery.getString(rawQuery.getColumnIndex("m3u8key"));
                    } catch (Throwable unused) {
                    }
                    threadInfo.f1795 = rawQuery.getString(rawQuery.getColumnIndex("m3u8iv"));
                    threadInfo.f1796 = rawQuery.getInt(rawQuery.getColumnIndex("split_file_type"));
                    threadInfo.f1798 = rawQuery.getInt(rawQuery.getColumnIndex("has_byte_range")) == 1;
                    threadInfo.O = rawQuery.getString(rawQuery.getColumnIndex("content_encoding"));
                    threadInfo.f1799 = rawQuery.getInt(rawQuery.getColumnIndex("m3u8_thread_type"));
                    threadInfo.f1794 = rawQuery.getString(rawQuery.getColumnIndex("m3u8_raw_url"));
                    s80 s80Var = (s80) linkedHashMap2.get(threadInfo.f1791);
                    if (s80Var == null) {
                        DownloadInfo downloadInfo = (DownloadInfo) linkedHashMap.get(threadInfo.f1791);
                        if (downloadInfo != null) {
                            ArrayList arrayList2 = new ArrayList(downloadInfo.getTotalPartsCountOrThreadCountForSave());
                            arrayList2.add(threadInfo);
                            linkedHashMap2.put(downloadInfo.getUUID(), new s80(downloadInfo, arrayList2));
                        }
                    } else {
                        s80Var.f13385.add(threadInfo);
                    }
                }
            }
            d43.m4385(rawQuery);
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursor = rawQuery;
            d43.m4385(cursor);
            throw th;
        }
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public DownloadInfo m7385(String str) {
        return ((om2) this.f9939).m7707(str, null, null);
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public HashSet m7386() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashSet hashSet = new HashSet();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select domain from domain_disable_context_menu order by domain asc", null);
            while (cursor.moveToNext()) {
                hashSet.add(cursor.getString(cursor.getColumnIndex("domain")));
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return hashSet;
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public ArrayList m7387() {
        ArrayList arrayList;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select url, title, d_mode from browser_tab_urls order by order_id, tab_id", null);
                arrayList = new ArrayList(cursor.getCount());
                while (cursor.moveToNext()) {
                    String string = cursor.getString(cursor.getColumnIndex("url"));
                    String string2 = cursor.getString(cursor.getColumnIndex(BookmarksWriter.TITLE));
                    boolean z = true;
                    if (cursor.getInt(cursor.getColumnIndex("d_mode")) != 1) {
                        z = false;
                    }
                    arrayList.add(new StringPair(string, string2, z));
                }
            } catch (Exception unused) {
                arrayList = new ArrayList(0);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public ArrayList m7388() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select * from banner_details", null);
            ArrayList arrayList = new ArrayList(cursor.getCount());
            while (cursor.moveToNext()) {
                if (cursor.getInt(cursor.getColumnIndex("disable")) != 1) {
                    BannerInfo bannerInfo = new BannerInfo();
                    bannerInfo.setId(cursor.getLong(cursor.getColumnIndex("id")));
                    bannerInfo.setShownCounter(cursor.getLong(cursor.getColumnIndex("shown_counter")));
                    bannerInfo.setIcon(cursor.getString(cursor.getColumnIndex("icon")));
                    bannerInfo.setTitle(cursor.getString(cursor.getColumnIndex(BookmarksWriter.TITLE)));
                    bannerInfo.setActionText(cursor.getString(cursor.getColumnIndex("action_text")));
                    bannerInfo.setBackgroundColor(cursor.getString(cursor.getColumnIndex("bg_color")));
                    bannerInfo.setActionBackgroundColor(cursor.getString(cursor.getColumnIndex("a_bg_color")));
                    bannerInfo.setTitleTextColor(cursor.getString(cursor.getColumnIndex("t_text_color")));
                    bannerInfo.setActionTextColor(cursor.getString(cursor.getColumnIndex("a_text_color")));
                    bannerInfo.setRefreshInterval(cursor.getInt(cursor.getColumnIndex("ref_interval")));
                    bannerInfo.setDisable(false);
                    bannerInfo.setUrl(cursor.getString(cursor.getColumnIndex("url")));
                    bannerInfo.setPackageName(cursor.getString(cursor.getColumnIndex("package_name")));
                    bannerInfo.setTracking(cursor.getString(cursor.getColumnIndex("tracking")));
                    bannerInfo.setIgnoreIfInstalled(cursor.getInt(cursor.getColumnIndex("ignore_installed")) == 1);
                    bannerInfo.setCountries(cursor.getString(cursor.getColumnIndex("countries")));
                    bannerInfo.setNoCountries(cursor.getString(cursor.getColumnIndex("no_countries")));
                    bannerInfo.setShowIfPackagesInstalled(cursor.getString(cursor.getColumnIndex("showIfPackagesInstalled")));
                    bannerInfo.setShowIfPackagesNotInstalled(cursor.getString(cursor.getColumnIndex("showIfPackagesNotInstalled")));
                    bannerInfo.setOpenWithPackageName(cursor.getString(cursor.getColumnIndex("o_package_name")));
                    bannerInfo.setDeepLink(cursor.getString(cursor.getColumnIndex("deep_link")));
                    bannerInfo.setStrictCountryMatch(cursor.getInt(cursor.getColumnIndex("strict_country")) == 1);
                    bannerInfo.setVersion(cursor.getInt(cursor.getColumnIndex("version")));
                    bannerInfo.setAdType(cursor.getInt(cursor.getColumnIndex("is_ad")));
                    bannerInfo.setStartTimeEpoch(cursor.getLong(cursor.getColumnIndex("start_time_epoch")));
                    bannerInfo.setEndTimeEpoch(cursor.getLong(cursor.getColumnIndex("end_time_epoch")));
                    if (bannerInfo.decode()) {
                        arrayList.add(bannerInfo);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                d43.m4385(cursor);
                return new ArrayList(0);
            } finally {
                d43.m4385(cursor);
            }
        }
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public ArrayList m7389() {
        ArrayList arrayList;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select _id, domain, username, password, use_for_subdomain from credentials", null);
                arrayList = new ArrayList(cursor.getCount());
                while (cursor.moveToNext()) {
                    arrayList.add(new Credential(cursor.getLong(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex("domain")).toLowerCase(Locale.ROOT), cursor.getString(cursor.getColumnIndex("username")), cursor.getString(cursor.getColumnIndex("password")), cursor.getInt(cursor.getColumnIndex("use_for_subdomain")) == 1));
                }
            } catch (Exception unused) {
                arrayList = new ArrayList(0);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public HashMap m7390() {
        HashMap hashMap;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select _id, domain, part_limit, use_for_subdomain from domain_part_limit", null);
                hashMap = new HashMap(cursor.getCount());
                while (cursor.moveToNext()) {
                    hashMap.put(cursor.getString(cursor.getColumnIndex("domain")), new DomainPartLimit(cursor.getLong(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex("domain")), cursor.getInt(cursor.getColumnIndex("part_limit")), cursor.getInt(cursor.getColumnIndex("use_for_subdomain")) == 1));
                }
            } catch (Exception unused) {
                hashMap = new HashMap(0);
            }
            return hashMap;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public HashMap m7391() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashMap hashMap = new HashMap();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select _id, domain, username, password, use_for_subdomain from credentials", null);
            while (cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndex("domain"));
                Locale locale = Locale.ROOT;
                String lowerCase = string.toLowerCase(locale);
                long j = cursor.getLong(cursor.getColumnIndex("_id"));
                String lowerCase2 = cursor.getString(cursor.getColumnIndex("domain")).toLowerCase(locale);
                String m4413 = d43.m4413(cursor.getString(cursor.getColumnIndex("username")));
                String m44132 = d43.m4413(cursor.getString(cursor.getColumnIndex("password")));
                boolean z = true;
                if (cursor.getInt(cursor.getColumnIndex("use_for_subdomain")) != 1) {
                    z = false;
                }
                hashMap.put(lowerCase, new Credential(j, lowerCase2, m4413, m44132, z));
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return hashMap;
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int m7392() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        int i2 = 0;
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select count(1) from browser_tab_urls", null);
            if (cursor.moveToNext()) {
                i2 = cursor.getInt(0);
            }
        } catch (Throwable unused) {
        }
        d43.m4385(cursor);
        return i2;
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public ArrayList m7393() {
        ArrayList arrayList;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select tab_id, url, title, d_mode, order_id from browser_tab_urls order by order_id, tab_id", null);
                arrayList = new ArrayList(cursor.getCount());
                while (cursor.moveToNext()) {
                    arrayList.add(new ll2(cursor.getInt(cursor.getColumnIndex("tab_id")), cursor.getString(cursor.getColumnIndex("url")), cursor.getString(cursor.getColumnIndex(BookmarksWriter.TITLE)), cursor.getInt(cursor.getColumnIndex("d_mode")) == 1, cursor.getInt(cursor.getColumnIndex("order_id"))));
                }
            } catch (Exception unused) {
                arrayList = new ArrayList(0);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public ArrayList m7394() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select * from downloads where is_torrent <> 1 and secure_uri == 1 and state <> ?", new String[]{String.valueOf(105)});
            while (cursor.moveToNext()) {
                DownloadInfo downloadInfo = new DownloadInfo();
                downloadInfo.setId(cursor.getInt(cursor.getColumnIndex("_id")));
                downloadInfo.setKey(cursor.getString(cursor.getColumnIndex("tag")));
                downloadInfo.setUri(cursor.getString(cursor.getColumnIndex("uri")));
                downloadInfo.setDir(cursor.getString(cursor.getColumnIndex("path")));
                downloadInfo.setName(cursor.getString(cursor.getColumnIndex("name")));
                boolean z = false;
                downloadInfo.setThreadnum(cursor.getInt(cursor.getColumnIndex("threadnum")), false);
                downloadInfo.setResume(cursor.getInt(cursor.getColumnIndex("resume")));
                downloadInfo.setAcceptRanges(downloadInfo.getResume() == Resume.YES);
                downloadInfo.setState(cursor.getInt(cursor.getColumnIndex("state")));
                downloadInfo.setOriginalState(downloadInfo.getState());
                downloadInfo.setCredentials(cursor.getString(cursor.getColumnIndex("user")), d43.m4413(cursor.getString(cursor.getColumnIndex("pass"))));
                downloadInfo.setType(cursor.getInt(cursor.getColumnIndex("type")));
                downloadInfo.setAddedOn(cursor.getString(cursor.getColumnIndex("addedon")));
                downloadInfo.setCompletedOn(cursor.getString(cursor.getColumnIndex("completedon")));
                downloadInfo.setScheduled(cursor.getInt(cursor.getColumnIndex("scheduled")) == 1);
                downloadInfo.setDownLimit(cursor.getInt(cursor.getColumnIndex("speedlimit")));
                downloadInfo.setUpLimit(cursor.getInt(cursor.getColumnIndex("torrent_up_limit")));
                downloadInfo.setWifiOnly(cursor.getInt(cursor.getColumnIndex("wifionly")) == 1);
                downloadInfo.setProxy(cursor.getInt(cursor.getColumnIndex("proxy")) == 1);
                downloadInfo.setRetry(cursor.getInt(cursor.getColumnIndex("retry")) == 1);
                downloadInfo.setUserAgent(cursor.getString(cursor.getColumnIndex("useragent")));
                downloadInfo.setReferer(cursor.getString(cursor.getColumnIndex("referer")));
                downloadInfo.setContentType(cursor.getString(cursor.getColumnIndex("contenttype")));
                downloadInfo.setMaxRetries(cursor.getInt(cursor.getColumnIndex("maxretries")));
                downloadInfo.setHidden(cursor.getInt(cursor.getColumnIndex("hidden")) == 1);
                downloadInfo.setM3u8Threadnum(cursor.getInt(cursor.getColumnIndex("m3u8threadnum")));
                downloadInfo.setOrderNum(cursor.getInt(cursor.getColumnIndex("ordernum")));
                downloadInfo.setUseReferer(cursor.getInt(cursor.getColumnIndex("use_referer")));
                downloadInfo.setUseDBResume(cursor.getInt(cursor.getColumnIndex("use_db_resume")) == 1);
                downloadInfo.setThreadCountUser(cursor.getInt(cursor.getColumnIndex("thread_count_user")));
                downloadInfo.setNameOrig(cursor.getString(cursor.getColumnIndex("original_name")));
                downloadInfo.setOldPartsType(cursor.getInt(cursor.getColumnIndex("old_parts_type")) == 1);
                downloadInfo.setOldM3u8Type(cursor.getInt(cursor.getColumnIndex("old_m3u8_type")) == 1);
                downloadInfo.setHasNoAudio(cursor.getInt(cursor.getColumnIndex("has_no_audio")) == 1);
                downloadInfo.setAdvanceDownloadMethod(cursor.getInt(cursor.getColumnIndex("advance_download_method")) == 1);
                downloadInfo.setLinkType(cursor.getInt(cursor.getColumnIndex("link_type")));
                downloadInfo.setSpecialType(cursor.getInt(cursor.getColumnIndex("special_type")));
                downloadInfo.setUseUuidForPartsName(cursor.getInt(cursor.getColumnIndex("use_uuid4_parts")) == 1);
                downloadInfo.setConversionNeeded(cursor.getInt(cursor.getColumnIndex("conversion_needed")) == 1);
                downloadInfo.setRuntime(cursor.getDouble(cursor.getColumnIndex("runtime")));
                downloadInfo.setCookies(cursor.getString(cursor.getColumnIndex("cookies")));
                downloadInfo.setRefererOriginal(cursor.getString(cursor.getColumnIndex("referer_orig")));
                downloadInfo.setContentEncoding(cursor.getString(cursor.getColumnIndex("content_encoding")));
                downloadInfo.setActiveTime(cursor.getLong(cursor.getColumnIndex("active_time")));
                downloadInfo.setAudioUri(cursor.getString(cursor.getColumnIndex("audio_uri")));
                downloadInfo.setM3u8(cursor.getInt(cursor.getColumnIndex("is_m3u8")) == 1);
                downloadInfo.setM3u8EncryptedStream(cursor.getInt(cursor.getColumnIndex("is_m3u8_encrypted")) == 1);
                downloadInfo.setSplitFileType(cursor.getInt(cursor.getColumnIndex("is_split_type")) == 1);
                downloadInfo.setTotalPartsCount(cursor.getInt(cursor.getColumnIndex("part_count")));
                downloadInfo.setTotalPartsFinished(cursor.getInt(cursor.getColumnIndex("m3u8_percent_completeion")));
                downloadInfo.setVersion(cursor.getInt(cursor.getColumnIndex("version")));
                downloadInfo.setfFmpegConcatRequired(cursor.getInt(cursor.getColumnIndex("ffmpeg_concat_required")) == 1);
                downloadInfo.setIdentifier(cursor.getString(cursor.getColumnIndex("identifier")));
                downloadInfo.setfFmpegConcatRequiredForAudio(cursor.getInt(cursor.getColumnIndex("ffmpeg_concat_required_audio")) == 1);
                downloadInfo.setfFmpegConcatRequiredForVideo(cursor.getInt(cursor.getColumnIndex("ffmpeg_concat_required_video")) == 1);
                downloadInfo.setAdditionalHeaders(cursor.getString(cursor.getColumnIndex("additional_headers")));
                downloadInfo.setM3u8DecryptionKeyRequired(cursor.getInt(cursor.getColumnIndex("m3u8_key_req")) == 1);
                downloadInfo.setInitialUrl(cursor.getString(cursor.getColumnIndex("initial_url")));
                downloadInfo.setSecureUri(cursor.getInt(cursor.getColumnIndex("secure_uri")) == 1);
                downloadInfo.setAdditionalFields(cursor.getString(cursor.getColumnIndex("additional_fields")));
                downloadInfo.setFlags(cursor.getInt(cursor.getColumnIndex("flags")));
                downloadInfo.setThreadCount(downloadInfo.getTotalPartsCount());
                downloadInfo.setPercents(d43.m4312(cursor.getString(cursor.getColumnIndex("thread_percents"))));
                if (downloadInfo.isDecryptStateAny()) {
                    downloadInfo.setState(171);
                } else if (downloadInfo.isMergeStateAny(true, false)) {
                    downloadInfo.setState(145);
                } else if (downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading()) {
                    downloadInfo.setState(0);
                }
                downloadInfo.setLength(cursor.getLong(cursor.getColumnIndex("length")));
                downloadInfo.setFinished((downloadInfo.isM3u8() && downloadInfo.isFinished() && downloadInfo.getLength() > 0) ? downloadInfo.getLength() : cursor.getLong(cursor.getColumnIndex("torrent_finished")));
                downloadInfo.setMoveFile(cursor.getInt(cursor.getColumnIndex("move_file")) == 1);
                downloadInfo.setMoved(cursor.getInt(cursor.getColumnIndex("moved")) == 1);
                downloadInfo.setDirIsFolder(cursor.getInt(cursor.getColumnIndex("dir_is_folder")) == 1);
                downloadInfo.setScriptId(cursor.getString(cursor.getColumnIndex("script_id")));
                downloadInfo.setScriptDownloadId(cursor.getString(cursor.getColumnIndex("script_download_id")));
                if (cursor.getInt(cursor.getColumnIndex("system_download")) == 1) {
                    z = true;
                }
                downloadInfo.setSystemDownload(z);
                downloadInfo.setSystemDownloadId(cursor.getLong(cursor.getColumnIndex("system_download_id")));
                arrayList.add(downloadInfo);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public HashMap m7395() {
        HashMap hashMap;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select * from site_settings", null);
                hashMap = new HashMap(cursor.getCount());
                while (cursor.moveToNext()) {
                    String string = cursor.getString(cursor.getColumnIndex("domain"));
                    WebsiteSettingsInfo websiteSettingsInfo = new WebsiteSettingsInfo();
                    websiteSettingsInfo.setDomain(string);
                    websiteSettingsInfo.setId(cursor.getLong(cursor.getColumnIndex("_id")));
                    websiteSettingsInfo.setFeatures(cursor.getLong(cursor.getColumnIndex("features")));
                    websiteSettingsInfo.setOneBitStore(cursor.getLong(cursor.getColumnIndex("one_bit_store")));
                    websiteSettingsInfo.setFourBitStore(cursor.getLong(cursor.getColumnIndex("four_bit_store")));
                    websiteSettingsInfo.setFourBitStore1(cursor.getLong(cursor.getColumnIndex("four_bit_store1")));
                    websiteSettingsInfo.setFeatures1(cursor.getLong(cursor.getColumnIndex("features1")));
                    websiteSettingsInfo.setOneBitStore1(cursor.getLong(cursor.getColumnIndex("one_bit_store1")));
                    websiteSettingsInfo.setFourBitStore2(cursor.getLong(cursor.getColumnIndex("four_bit_store2")));
                    websiteSettingsInfo.setUseragentText(cursor.getString(cursor.getColumnIndex("useragent")));
                    websiteSettingsInfo.setAdditionalResourceExtensions(cursor.getString(cursor.getColumnIndex("additional_extensions")));
                    websiteSettingsInfo.setAdditionalResourceContentTypes(cursor.getString(cursor.getColumnIndex("additional_contenttypes")));
                    hashMap.put(string, websiteSettingsInfo);
                }
            } catch (Exception unused) {
                hashMap = new HashMap(0);
            }
            return hashMap;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public SQLiteDatabase m7396() {
        return ((cz) ((om2) this.f9939).f10826).getWritableDatabase();
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public ArrayList m7397() {
        ArrayList arrayList;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select _id, saved, url, title, path, icon_path, uuid from saved_pages order by _id desc", null);
                arrayList = new ArrayList(cursor.getCount());
                while (cursor.moveToNext()) {
                    arrayList.add(new WebArchive(cursor.getString(cursor.getColumnIndex("uuid")), cursor.getInt(cursor.getColumnIndex("_id")), cursor.getLong(cursor.getColumnIndex("saved")), cursor.getString(cursor.getColumnIndex("url")), cursor.getString(cursor.getColumnIndex(BookmarksWriter.TITLE)), cursor.getString(cursor.getColumnIndex("path")), cursor.getString(cursor.getColumnIndex("icon_path"))));
                }
            } catch (Exception unused) {
                arrayList = new ArrayList(0);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public HashMap m7398() {
        boolean z;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashMap hashMap = new HashMap();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select _id, domain, download_limit, download_link, referer_link from website_download_limit", null);
            while (cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndex("domain"));
                Locale locale = Locale.ROOT;
                String lowerCase = string.toLowerCase(locale);
                long j = cursor.getLong(cursor.getColumnIndex("_id"));
                String lowerCase2 = cursor.getString(cursor.getColumnIndex("domain")).toLowerCase(locale);
                int i2 = cursor.getInt(cursor.getColumnIndex("download_limit"));
                boolean z2 = false;
                boolean z3 = true;
                if (cursor.getInt(cursor.getColumnIndex("download_link")) == 1) {
                    z = false;
                    z2 = true;
                } else {
                    z = false;
                }
                if (cursor.getInt(cursor.getColumnIndex("referer_link")) != 1) {
                    z3 = z;
                }
                hashMap.put(lowerCase, new WebsiteLimit(j, lowerCase2, i2, z2, z3));
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return hashMap;
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public HashMap m7399() {
        HashMap hashMap;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select host, selected from protected_content_consent", null);
                hashMap = new HashMap(cursor.getCount());
                while (cursor.moveToNext()) {
                    hashMap.put(cursor.getString(cursor.getColumnIndex("host")).toLowerCase(Locale.ROOT), Integer.valueOf(cursor.getInt(cursor.getColumnIndex("selected"))));
                }
            } catch (Exception unused) {
                hashMap = new HashMap(0);
            }
            return hashMap;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public ArrayList m7400() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select path from recent_folders order by _id desc limit 0, 10", null);
            while (cursor.moveToNext()) {
                arrayList.add(cursor.getString(cursor.getColumnIndex("path")));
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return arrayList;
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public ThreadInfo m7401(int i2, String str) {
        Throwable th;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        ThreadInfo threadInfo = null;
        try {
            Cursor rawQuery = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select * from threads where upper(tag) = ? and id = ? limit 1", new String[]{str.toUpperCase(Locale.ROOT), String.valueOf(i2)});
            try {
                if (rawQuery.moveToNext()) {
                    threadInfo = new ThreadInfo();
                    threadInfo.f1790 = rawQuery.getInt(rawQuery.getColumnIndex("id"));
                    threadInfo.m2644(rawQuery.getString(rawQuery.getColumnIndex("tag")));
                    threadInfo.f1792 = rawQuery.getLong(rawQuery.getColumnIndex("end"));
                    threadInfo.f1793 = rawQuery.getLong(rawQuery.getColumnIndex("start"));
                    threadInfo.f1787 = rawQuery.getLong(rawQuery.getColumnIndex("finished"));
                    threadInfo.f1788 = rawQuery.getLong(rawQuery.getColumnIndex("length"));
                    threadInfo.f1802 = rawQuery.getString(rawQuery.getColumnIndex("uri"));
                    threadInfo.f1803 = rawQuery.getString(rawQuery.getColumnIndex("uri_resoluted"));
                    threadInfo.f1789 = rawQuery.getLong(rawQuery.getColumnIndex("position"));
                    try {
                        threadInfo.f1797 = rawQuery.getString(rawQuery.getColumnIndex("m3u8key"));
                    } catch (Throwable unused) {
                    }
                    threadInfo.f1795 = rawQuery.getString(rawQuery.getColumnIndex("m3u8iv"));
                    threadInfo.f1796 = rawQuery.getInt(rawQuery.getColumnIndex("split_file_type"));
                    threadInfo.f1798 = rawQuery.getInt(rawQuery.getColumnIndex("has_byte_range")) == 1;
                    threadInfo.O = rawQuery.getString(rawQuery.getColumnIndex("content_encoding"));
                    threadInfo.f1799 = rawQuery.getInt(rawQuery.getColumnIndex("m3u8_thread_type"));
                    threadInfo.f1794 = rawQuery.getString(rawQuery.getColumnIndex("m3u8_raw_url"));
                }
                d43.m4385(rawQuery);
                return threadInfo;
            } catch (Throwable th2) {
                th = th2;
                cursor = rawQuery;
                d43.m4385(cursor);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public LinkedList m7402(String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        LinkedList linkedList = new LinkedList();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select * from threads where upper(tag) = ? order by id asc", new String[]{str.toUpperCase(Locale.ROOT)});
            while (cursor.moveToNext()) {
                ThreadInfo threadInfo = new ThreadInfo();
                threadInfo.f1790 = cursor.getInt(cursor.getColumnIndex("id"));
                threadInfo.m2644(cursor.getString(cursor.getColumnIndex("tag")));
                threadInfo.f1792 = cursor.getLong(cursor.getColumnIndex("end"));
                threadInfo.f1793 = cursor.getLong(cursor.getColumnIndex("start"));
                threadInfo.f1787 = cursor.getLong(cursor.getColumnIndex("finished"));
                threadInfo.f1788 = cursor.getLong(cursor.getColumnIndex("length"));
                threadInfo.f1802 = cursor.getString(cursor.getColumnIndex("uri"));
                threadInfo.f1803 = cursor.getString(cursor.getColumnIndex("uri_resoluted"));
                threadInfo.f1789 = cursor.getLong(cursor.getColumnIndex("position"));
                try {
                    threadInfo.f1797 = cursor.getString(cursor.getColumnIndex("m3u8key"));
                } catch (Throwable unused) {
                }
                threadInfo.f1795 = cursor.getString(cursor.getColumnIndex("m3u8iv"));
                threadInfo.f1796 = cursor.getInt(cursor.getColumnIndex("split_file_type"));
                boolean z = true;
                if (cursor.getInt(cursor.getColumnIndex("has_byte_range")) != 1) {
                    z = false;
                }
                threadInfo.f1798 = z;
                threadInfo.O = cursor.getString(cursor.getColumnIndex("content_encoding"));
                threadInfo.f1799 = cursor.getInt(cursor.getColumnIndex("m3u8_thread_type"));
                threadInfo.f1794 = cursor.getString(cursor.getColumnIndex("m3u8_raw_url"));
                linkedList.add(threadInfo);
            }
            return linkedList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public HashSet m7403() {
        HashSet hashSet;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select uuid, url from saved_pages", null);
                hashSet = new HashSet(cursor.getCount() << 1);
                while (cursor.moveToNext()) {
                    hashSet.add(cursor.getString(cursor.getColumnIndex("url")));
                    String string = cursor.getString(cursor.getColumnIndex("uuid"));
                    if (!TextUtils.isEmpty(string)) {
                        hashSet.add(string);
                    }
                }
            } catch (Exception unused) {
                hashSet = new HashSet(0);
            }
            return hashSet;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public HashMap m7404() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        HashMap hashMap = new HashMap();
        Cursor rawQuery = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select type, value from start_page_news_filters", null);
        while (rawQuery.moveToNext()) {
            try {
                ((Set) hashMap.computeIfAbsent(rawQuery.getString(0), new si1(21))).add(rawQuery.getString(1));
            } catch (Throwable th) {
                if (rawQuery != null) {
                    try {
                        rawQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        rawQuery.close();
        return hashMap;
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public ArrayList m7405() {
        ArrayList arrayList;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select _id, host, selected from host_whitelist order by _id asc", null);
                arrayList = new ArrayList(cursor.getCount());
                while (cursor.moveToNext()) {
                    arrayList.add(new HostSource(cursor.getInt(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex("host")), cursor.getInt(cursor.getColumnIndex("selected"))));
                }
            } catch (Exception unused) {
                arrayList = new ArrayList(0);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public HashSet m7406() {
        HashSet hashSet;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select host from host_whitelist order by _id asc", null);
                hashSet = new HashSet(cursor.getCount());
                while (cursor.moveToNext()) {
                    hashSet.add(cursor.getString(cursor.getColumnIndex("host")));
                }
            } catch (Exception unused) {
                hashSet = new HashSet(0);
            }
            return hashSet;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public ArrayList m7407() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select * from browser_shortcut_menu_strip order by _id", null);
            ArrayList arrayList = new ArrayList(cursor.getCount());
            while (cursor.moveToNext()) {
                MenuStripInfo menuStripInfo = new MenuStripInfo();
                menuStripInfo.setActionId(cursor.getInt(cursor.getColumnIndex("action_id")));
                menuStripInfo.setLabel(cursor.getString(cursor.getColumnIndex(Constants.ScionAnalytics.PARAM_LABEL)));
                menuStripInfo.setData(cursor.getString(cursor.getColumnIndex(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)));
                boolean z = false;
                menuStripInfo.setData2(cursor.getInt(cursor.getColumnIndex("data2")) == 1);
                if (cursor.getInt(cursor.getColumnIndex("apply_icon_color")) == 1) {
                    z = true;
                }
                menuStripInfo.setApplyIconColor(z);
                arrayList.add(menuStripInfo);
            }
            return arrayList;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public String m7408(Context context, String str, String str2) {
        Throwable th;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            HashSet m4448 = str2.contains(".") ? d43.m4448(str2) : new HashSet(1);
            m4448.add(str2);
            Cursor rawQuery = ((cz) om2Var.f10826).getReadableDatabase().rawQuery(TextUtils.concat("select mapping from url_app_mapping_details where domain in(", TextUtils.join(",", Collections.nCopies(m4448.size(), "?")), ") limit 1").toString(), (String[]) m4448.toArray(new String[0]));
            try {
                String string = rawQuery.moveToNext() ? rawQuery.getString(rawQuery.getColumnIndex("mapping")) : null;
                try {
                    if (!TextUtils.isEmpty(str)) {
                        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.parse(str)), 64)) {
                            if (resolveInfo.filter != null && resolveInfo.activityInfo != null) {
                                for (int i2 = 0; i2 < resolveInfo.filter.countDataAuthorities(); i2++) {
                                    String m4508 = d43.m4508(resolveInfo.filter.getDataAuthority(i2).getHost());
                                    if (!m4508.equals(str2)) {
                                        if (!m4508.startsWith("*." + str2)) {
                                        }
                                    }
                                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                                    String str3 = activityInfo.packageName;
                                    String str4 = activityInfo.name;
                                    if (!TextUtils.isEmpty(str4)) {
                                        str3 = str3 + "/" + str4;
                                    }
                                    if (TextUtils.isEmpty(string) || str3.equals(string)) {
                                        d43.m4385(rawQuery);
                                        return str3;
                                    }
                                    string = string + "," + str3;
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                d43.m4385(rawQuery);
                return string;
            } catch (Throwable th2) {
                th = th2;
                cursor = rawQuery;
                d43.m4385(cursor);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00fb, code lost:
    
        r9.set(true);
        r8 = new java.util.ArrayList(0);
     */
    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList m7409(AtomicBoolean atomicBoolean) {
        ArrayList arrayList;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getWritableDatabase().rawQuery("select * from adblocker_filter_source_details where enabled = 1 order by order_id", null);
            arrayList = new ArrayList(cursor.getCount());
            while (true) {
                if (!cursor.moveToNext()) {
                    break;
                }
                AdblockerListSource adblockerListSource = new AdblockerListSource(cursor.getString(cursor.getColumnIndex("uuid")), cursor.getInt(cursor.getColumnIndex("order_id")));
                adblockerListSource.setEnabled(cursor.getInt(cursor.getColumnIndex("enabled")) == 1);
                adblockerListSource.setTrusted(cursor.getInt(cursor.getColumnIndex("trusted")) == 1);
                adblockerListSource.setName(cursor.getString(cursor.getColumnIndex("name")));
                adblockerListSource.setSourceType(cursor.getInt(cursor.getColumnIndex("source_type")));
                adblockerListSource.setSourceUrl(cursor.getString(cursor.getColumnIndex("source_url")));
                adblockerListSource.setSourceSize(cursor.getLong(cursor.getColumnIndex("source_size")));
                adblockerListSource.setSourceLastModified(cursor.getLong(cursor.getColumnIndex("source_last_modified")));
                adblockerListSource.setLocalPath(cursor.getString(cursor.getColumnIndex("local_path")));
                adblockerListSource.setLocalSize(cursor.getLong(cursor.getColumnIndex("local_size")));
                adblockerListSource.setLocalLastUpdated(cursor.getLong(cursor.getColumnIndex("local_last_updated")));
                adblockerListSource.setTotalFilterCount(cursor.getInt(cursor.getColumnIndex("total_filter_count")));
                adblockerListSource.setLastStatusText(cursor.getString(cursor.getColumnIndex("last_status_text")));
                adblockerListSource.setLocalFileExists(d43.m4423(adblockerListSource.getLocalPath(true)));
                String localPath = adblockerListSource.getLocalPath(true);
                if (TextUtils.isEmpty(localPath)) {
                    break;
                }
                lx0 lx0Var = new lx0(localPath);
                if (!lx0Var.m7014() || lx0Var.m7021(false) <= 0) {
                    arrayList.add(adblockerListSource);
                }
            }
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public ArrayList m7410() {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select _id, name, file_name, added from hosts_files order by added asc", null);
            while (cursor.moveToNext()) {
                arrayList.add(new qt0(cursor.getInt(cursor.getColumnIndex("_id")), cursor.getLong(cursor.getColumnIndex("added")), cursor.getString(cursor.getColumnIndex("name")), cursor.getString(cursor.getColumnIndex("file_name"))));
            }
            Collections.sort(arrayList, new i6(15));
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return arrayList;
    }

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public void m7411(String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from recent_folders where upper(path) = ?", new Object[]{str.toUpperCase(Locale.ROOT)});
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public synchronized void m7412(String str, List list) {
        om2 om2Var = (om2) this.f9939;
        SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            writableDatabase.execSQL("delete from threads where upper(tag) = ?", new Object[]{str.toUpperCase(Locale.ROOT)});
            om2Var.m7725(str, list);
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public void m7413(HashSet hashSet) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            if (hashSet.size() != 0) {
                ((cz) om2Var.f10826).getWritableDatabase().execSQL(TextUtils.concat("delete from banner_details where ", d43.m4487(hashSet.size(), "id")).toString(), hashSet.toArray(new Long[0]));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public synchronized void m7414(DownloadInfo downloadInfo, boolean z) {
        ((om2) this.f9939).m7727(downloadInfo, false, z);
    }

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public synchronized boolean m7415(DownloadInfo downloadInfo, List list, boolean z) {
        try {
            if (((om2) this.f9939).m7727(downloadInfo, false, z)) {
                if (list != null && list.size() > 0) {
                    om2 om2Var = (om2) this.f9939;
                    String uuid = downloadInfo.getUUID();
                    om2Var.getClass();
                    try {
                        ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from threads where upper(tag) = ?", new Object[]{uuid.toUpperCase(Locale.ROOT)});
                    } catch (Exception unused) {
                    }
                    ((om2) this.f9939).m7725(downloadInfo.getUUID(), list);
                }
                return true;
            }
        } catch (Exception unused2) {
        }
        return false;
    }

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public void m7416(ArrayList arrayList) {
        int i2;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f9939;
        SQLiteStatement compileStatement = sQLiteDatabase.compileStatement("UPDATE downloads SET state = ? WHERE tag = ?");
        int i3 = 0;
        while (i3 < arrayList.size()) {
            try {
                sQLiteDatabase.beginTransaction();
                int i4 = i3;
                while (true) {
                    try {
                        int size = arrayList.size();
                        i2 = i3 + m31.DEFAULT_DRAG_ANIMATION_DURATION;
                        if (i4 >= Math.min(size, i2)) {
                            break;
                        }
                        compileStatement.bindLong(1, 116L);
                        compileStatement.bindString(2, m7346((String) arrayList.get(i4)));
                        compileStatement.executeUpdateDelete();
                        i4++;
                    } finally {
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                i3 = i2;
            } finally {
                compileStatement.close();
            }
        }
    }

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public boolean m7417(String str, String str2, String str3, boolean z) {
        Cursor rawQuery;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (d43.m4749(str) || d43.m4749(str2)) {
            return false;
        }
        int m4421 = d43.m4421(str2);
        Cursor cursor = null;
        try {
            SQLiteDatabase readableDatabase = ((cz) om2Var.f10826).getReadableDatabase();
            if (TextUtils.isEmpty(str3)) {
                rawQuery = readableDatabase.rawQuery("select name, state, is_torrent from downloads where upper(path) = ?", new String[]{str.toUpperCase(Locale.ROOT)});
            } else {
                Locale locale = Locale.ROOT;
                rawQuery = readableDatabase.rawQuery("select name, state, is_torrent from downloads where upper(path) = ? and upper(tag) <> ?", new String[]{str.toUpperCase(locale), str3.toUpperCase(locale)});
            }
            cursor = rawQuery;
            while (cursor.moveToNext()) {
                String string = cursor.getString(0);
                if (string != null && d43.m4421(string) == m4421 && (!z || cursor.getInt(1) != 105 || cursor.getInt(2) == 1)) {
                    d43.m4385(cursor);
                    return true;
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return false;
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public boolean m7418(String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        boolean z = false;
        Cursor cursor = null;
        try {
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        if (!d43.m4749(str)) {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select info_hash from downloads where upper(info_hash) = ? limit 1", new String[]{str.toUpperCase(Locale.ROOT)});
            if (cursor.getCount() > 0) {
                z = true;
            }
            d43.m4385(cursor);
        }
        return z;
    }

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public synchronized void m7419(DownloadInfo downloadInfo) {
        ((om2) this.f9939).m7727(downloadInfo, false, true);
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public boolean m7420(String str) {
        Cursor cursor = null;
        try {
            cursor = ((cz) ((om2) this.f9939).f10826).getReadableDatabase().rawQuery("select * from threads where upper(tag) = ? and m3u8key is not null and length(m3u8key) > 0 limit 1", new String[]{str.toUpperCase(Locale.ROOT)});
            return cursor.getCount() > 0;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public boolean m7421(String str) {
        Cursor cursor = null;
        try {
            cursor = ((cz) ((om2) this.f9939).f10826).getReadableDatabase().rawQuery("select * from threads where upper(tag) = ? and length(uri) > 0 limit 1", new String[]{str.toUpperCase(Locale.ROOT)});
            return cursor.getCount() > 0;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public synchronized boolean m7422(DownloadInfo downloadInfo, List list) {
        return m7415(downloadInfo, list, true);
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public synchronized void m7423(DownloadInfo downloadInfo, boolean z) {
        ((om2) this.f9939).m7727(downloadInfo, z, true);
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public boolean m7424(String str, String str2) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (d43.m4749(str)) {
            return false;
        }
        Cursor cursor = null;
        try {
            SQLiteDatabase readableDatabase = ((cz) om2Var.f10826).getReadableDatabase();
            Locale locale = Locale.ROOT;
            cursor = readableDatabase.rawQuery("select info_hash from downloads where upper(info_hash) = ? and upper(tag) <> ? limit 1", new String[]{str.toUpperCase(locale), str2.toUpperCase(locale)});
            return cursor.getCount() > 0;
        } catch (Exception unused) {
            return true;
        } finally {
            d43.m4385(cursor);
        }
    }

    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    public synchronized void m7425(DownloadInfo downloadInfo) {
        ((om2) this.f9939).m7732(downloadInfo);
    }

    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    public void m7426(List list, Map map) {
        if (list != null) {
            int i2 = 0;
            while (i2 < list.size()) {
                int size = list.size();
                int i3 = i2 + MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION;
                List subList = list.subList(i2, Math.min(size, i3));
                synchronized (this) {
                    ((om2) this.f9939).m7738(subList, map);
                }
                i2 = i3;
            }
        }
    }

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public synchronized void m7427(int i2, String str) {
        ((om2) this.f9939).m7733(i2, str);
    }

    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    public void m7428(DownloadInfo downloadInfo, String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
            if (downloadInfo.isM3u8()) {
                writableDatabase.execSQL("update downloads set active_time = ?, torrent_finished = ?, m3u8_percent_completeion = ? where tag = ?", new Object[]{Long.valueOf(downloadInfo.getActiveTimeForSave()), Long.valueOf(downloadInfo.getFinished()), Integer.valueOf(downloadInfo.getTotalPartsFinishedUpToDate()), downloadInfo.getUUID()});
            } else {
                writableDatabase.execSQL("update downloads set active_time = ?, torrent_finished = ?, thread_percents = ? where tag = ?", new Object[]{Long.valueOf(downloadInfo.getActiveTimeForSave()), Long.valueOf(downloadInfo.getFinished()), str, downloadInfo.getUUID()});
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    public void m7429(HashMap hashMap) {
        boolean z;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            if (hashMap.size() != 0) {
                SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
                if (writableDatabase.inTransaction()) {
                    z = false;
                } else {
                    writableDatabase.beginTransaction();
                    z = true;
                }
                try {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        writableDatabase.execSQL("update downloads set path = ? where upper(tag) = ?", new Object[]{entry.getValue(), ((String) entry.getKey()).toUpperCase(Locale.ROOT)});
                    }
                    if (z) {
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    }
                } catch (Throwable th) {
                    if (z) {
                        writableDatabase.endTransaction();
                    }
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    public boolean m7430(String str, HashMap hashMap) {
        SQLiteDatabase sQLiteDatabase;
        boolean z;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        boolean z2 = false;
        try {
            try {
                String upperCase = str.toUpperCase(Locale.ROOT);
                sQLiteDatabase = ((cz) om2Var.f10826).getWritableDatabase();
                try {
                    if (sQLiteDatabase.inTransaction()) {
                        z = false;
                    } else {
                        sQLiteDatabase.beginTransaction();
                        z = true;
                    }
                    try {
                        for (Map.Entry entry : hashMap.entrySet()) {
                            try {
                                sQLiteDatabase.execSQL("update threads set finished = ? where upper(tag) = ? and id = ?", new Object[]{entry.getValue(), upperCase, entry.getKey()});
                            } catch (Exception unused) {
                                z2 = true;
                            }
                        }
                        if (z) {
                            sQLiteDatabase.setTransactionSuccessful();
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Throwable unused2) {
                        z2 = z;
                        if (sQLiteDatabase != null && z2) {
                            sQLiteDatabase.endTransaction();
                        }
                        z2 = true;
                        return !z2;
                    }
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
                sQLiteDatabase = null;
            }
        } catch (Throwable unused5) {
        }
        return !z2;
    }

    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    public void m7431(AdblockerListSource adblockerListSource) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (TextUtils.isEmpty(adblockerListSource.getUuid())) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("total_filter_count", Integer.valueOf(adblockerListSource.getTotalFilterCount()));
        ((cz) om2Var.f10826).getWritableDatabase().update("adblocker_filter_source_details", contentValues, "uuid = ?", new String[]{adblockerListSource.getUuid()});
    }

    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    public boolean m7432(WebArchive webArchive) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (d43.m4749(webArchive.getUrl()) || d43.m4749(webArchive.getPath())) {
            return false;
        }
        if (d43.m4749(webArchive.getUuid())) {
            webArchive.setUuid(UUID.randomUUID().toString());
        }
        ((cz) om2Var.f10826).getWritableDatabase().execSQL("insert into saved_pages(saved, url, title, path, icon_path, uuid) values(?, ?, ?, ?, ?, ?)", new Object[]{Long.valueOf(webArchive.getSaved()), webArchive.getUrl(), webArchive.getTitle(), webArchive.getPath(), webArchive.getIcon_path(), webArchive.getUuid()});
        return true;
    }

    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public void m7433(WebsiteLimit websiteLimit, boolean z) {
        cz czVar = (cz) ((om2) this.f9939).f10826;
        if (websiteLimit != null) {
            if (d43.m4749(websiteLimit.getDomain())) {
                return;
            }
            SQLiteDatabase writableDatabase = czVar.getWritableDatabase();
            if (websiteLimit.getId() > 0) {
                writableDatabase.execSQL("update website_download_limit set domain = ?, download_limit = ?, download_link = ?, referer_link = ? where _id = ?", new Object[]{websiteLimit.getDomain(), Integer.valueOf(websiteLimit.getLimit()), Integer.valueOf(websiteLimit.isDownloadLink() ? 1 : 0), Integer.valueOf(websiteLimit.isRefererLink() ? 1 : 0), Long.valueOf(websiteLimit.getId())});
            } else {
                String domain = websiteLimit.getDomain();
                if (!d43.m4749(domain)) {
                    Cursor cursor = null;
                    try {
                        cursor = czVar.getReadableDatabase().rawQuery("select domain from website_download_limit where lower(domain) = ? limit 1", new String[]{domain});
                        r4 = cursor.getCount() > 0;
                        d43.m4385(cursor);
                    } catch (Throwable th) {
                        d43.m4385(cursor);
                        throw th;
                    }
                }
                if (r4) {
                    writableDatabase.execSQL("update website_download_limit set download_limit = ?, download_link = ?, referer_link = ? where lower(domain) = ?", new Object[]{Integer.valueOf(websiteLimit.getLimit()), Integer.valueOf(websiteLimit.isDownloadLink() ? 1 : 0), Integer.valueOf(websiteLimit.isRefererLink() ? 1 : 0), websiteLimit.getDomain()});
                } else {
                    writableDatabase.execSQL("insert into website_download_limit(domain, download_limit, download_link, referer_link) values(?, ?, ?, ?)", new Object[]{websiteLimit.getDomain(), Integer.valueOf(websiteLimit.getLimit()), Integer.valueOf(websiteLimit.isDownloadLink() ? 1 : 0), Integer.valueOf(websiteLimit.isRefererLink() ? 1 : 0)});
                }
            }
            if (z) {
                d43.m4685(true);
            }
        }
    }

    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    public void m7434(Collection collection) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (collection == null || collection.size() == 0) {
            return;
        }
        SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
        boolean z = false;
        try {
            if (!writableDatabase.inTransaction()) {
                writableDatabase.beginTransaction();
                z = true;
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                WebsiteSettingsInfo websiteSettingsInfo = (WebsiteSettingsInfo) it.next();
                if (websiteSettingsInfo.isValid()) {
                    om2Var.m7739(writableDatabase, websiteSettingsInfo);
                } else if (websiteSettingsInfo.getId() > 0) {
                    long id = websiteSettingsInfo.getId();
                    if (id > 0) {
                        writableDatabase.execSQL("delete from site_settings where _id = ?", new Object[]{Long.valueOf(id)});
                    }
                } else {
                    String domain = websiteSettingsInfo.getDomain();
                    if (!d43.m4749(domain)) {
                        writableDatabase.execSQL("delete from site_settings where domain = ?", new Object[]{domain});
                    }
                }
            }
            if (z) {
                writableDatabase.setTransactionSuccessful();
                try {
                    writableDatabase.endTransaction();
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            if (z) {
                try {
                    writableDatabase.endTransaction();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public boolean m7435(int i2, String str) {
        Cursor cursor;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        boolean z = true;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select max(id) from threads where tag = ?", new String[]{str});
            try {
                if (cursor.moveToNext()) {
                    if (i2 >= cursor.getInt(0)) {
                        z = false;
                    }
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        d43.m4385(cursor);
        return z;
    }

    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    public void m7436(WebsiteSettingsInfo websiteSettingsInfo) {
        ((om2) this.f9939).m7739(null, websiteSettingsInfo);
    }

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public void m7437(long j, String str, String str2, String str3, boolean z) {
        ((om2) this.f9939).m7715(j, str, str2, str3, z, true, true);
    }

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public void m7438(long j, String str, int i2, boolean z, boolean z2) {
        cz czVar = (cz) ((om2) this.f9939).f10826;
        if (d43.m4749(str)) {
            return;
        }
        SQLiteDatabase writableDatabase = czVar.getWritableDatabase();
        if (j > 0) {
            writableDatabase.execSQL("update domain_part_limit set domain = ?, part_limit = ?, use_for_subdomain = ? where _id = ?", new Object[]{str, Integer.valueOf(i2), Integer.valueOf(z ? 1 : 0), Long.valueOf(j)});
        } else {
            if (!d43.m4749(str)) {
                Cursor cursor = null;
                try {
                    cursor = czVar.getReadableDatabase().rawQuery("select domain from domain_part_limit where domain = ? limit 1", new String[]{str});
                    r6 = cursor.getCount() > 0;
                } finally {
                    d43.m4385(cursor);
                }
            }
            Integer valueOf = Integer.valueOf(i2);
            Integer valueOf2 = Integer.valueOf(z ? 1 : 0);
            if (r6) {
                writableDatabase.execSQL("update domain_part_limit set part_limit = ?, use_for_subdomain = ? where domain = ?", new Object[]{valueOf, valueOf2, str});
            } else {
                writableDatabase.execSQL("insert into domain_part_limit(domain, part_limit, use_for_subdomain) values(?, ?, ?)", new Object[]{str, valueOf, valueOf2});
            }
        }
        if (z2) {
            d43.m4513(true);
        }
    }

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public void m7439(long j) {
        SQLiteStatement compileStatement = ((SQLiteDatabase) this.f9939).compileStatement("DELETE FROM download_service_work WHERE generation != ?");
        try {
            compileStatement.bindLong(1, j);
            compileStatement.executeUpdateDelete();
        } finally {
            compileStatement.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:15:0x0028, B:16:0x002c, B:18:0x0032, B:25:0x0054, B:27:0x0065, B:30:0x00f8, B:37:0x005f, B:40:0x0194, B:41:0x0197, B:48:0x019a, B:36:0x005c), top: B:14:0x0028, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f8 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:15:0x0028, B:16:0x002c, B:18:0x0032, B:25:0x0054, B:27:0x0065, B:30:0x00f8, B:37:0x005f, B:40:0x0194, B:41:0x0197, B:48:0x019a, B:36:0x005c), top: B:14:0x0028, inners: #1 }] */
    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m7440(List list) {
        boolean z;
        Cursor cursor;
        boolean z2;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (list != null) {
            SQLiteDatabase sQLiteDatabase = null;
            boolean z3 = false;
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                }
                if (list.size() != 0) {
                    SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
                    try {
                        if (writableDatabase.inTransaction()) {
                            z = false;
                        } else {
                            writableDatabase.beginTransaction();
                            z = true;
                        }
                        try {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                BannerInfo bannerInfo = (BannerInfo) it.next();
                                try {
                                    cursor = writableDatabase.rawQuery("select id from banner_details where id = ? limit 1", new String[]{String.valueOf(bannerInfo.getId())});
                                    try {
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            th.printStackTrace();
                                            d43.m4385(cursor);
                                            z2 = false;
                                            if (z2) {
                                            }
                                        } finally {
                                            d43.m4385(cursor);
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor = null;
                                }
                                if (z2) {
                                    writableDatabase.execSQL("insert into banner_details(id, shown_counter, icon, title, action_text, bg_color, a_bg_color, t_text_color, a_text_color, ref_interval, disable, url, package_name, tracking, ignore_installed, countries, no_countries, showIfPackagesInstalled, showIfPackagesNotInstalled, o_package_name, deep_link, strict_country, version, is_ad, start_time_epoch, end_time_epoch) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{Long.valueOf(bannerInfo.getId()), Long.valueOf(bannerInfo.getShownCounter()), bannerInfo.getIcon(), bannerInfo.getTitle(), bannerInfo.getActionText(), bannerInfo.getBackgroundColor(), bannerInfo.getActionBackgroundColor(), bannerInfo.getTitleTextColor(), bannerInfo.getActionTextColor(), Integer.valueOf(bannerInfo.getRefreshInterval()), Integer.valueOf(bannerInfo.isDisable() ? 1 : 0), bannerInfo.getUrl(), bannerInfo.getPackageName(), bannerInfo.getTracking(), Integer.valueOf(bannerInfo.isIgnoreIfInstalled() ? 1 : 0), bannerInfo.getCountriesText(), bannerInfo.getNoCountriesText(), bannerInfo.getShowIfPackagesInstalled(), bannerInfo.getShowIfPackagesNotInstalled(), bannerInfo.getOpenWithPackageName(), bannerInfo.getDeepLink(), Integer.valueOf(bannerInfo.isStrictCountryMatch() ? 1 : 0), Integer.valueOf(bannerInfo.getVersion()), Integer.valueOf(bannerInfo.getAdType()), Long.valueOf(bannerInfo.getStartTimeEpoch()), Long.valueOf(bannerInfo.getEndTimeEpoch())});
                                } else {
                                    writableDatabase.execSQL("update banner_details set icon = ?, title = ?, action_text = ?, bg_color = ?, a_bg_color = ?, t_text_color = ?, a_text_color = ?, ref_interval = ?, disable = ?, url = ?, package_name = ?, tracking = ?, ignore_installed = ?, countries = ?, no_countries = ?, showIfPackagesInstalled = ?, showIfPackagesNotInstalled = ?, o_package_name = ?, deep_link = ?, strict_country = ?, version = ?, is_ad = ?, start_time_epoch = ?, end_time_epoch = ? where id = ?", new Object[]{bannerInfo.getIcon(), bannerInfo.getTitle(), bannerInfo.getActionText(), bannerInfo.getBackgroundColor(), bannerInfo.getActionBackgroundColor(), bannerInfo.getTitleTextColor(), bannerInfo.getActionTextColor(), Integer.valueOf(bannerInfo.getRefreshInterval()), Integer.valueOf(bannerInfo.isDisable() ? 1 : 0), bannerInfo.getUrl(), bannerInfo.getPackageName(), bannerInfo.getTracking(), Integer.valueOf(bannerInfo.isIgnoreIfInstalled() ? 1 : 0), bannerInfo.getCountriesText(), bannerInfo.getNoCountriesText(), bannerInfo.getShowIfPackagesInstalled(), bannerInfo.getShowIfPackagesNotInstalled(), bannerInfo.getOpenWithPackageName(), bannerInfo.getDeepLink(), Integer.valueOf(bannerInfo.isStrictCountryMatch() ? 1 : 0), Integer.valueOf(bannerInfo.getVersion()), Integer.valueOf(bannerInfo.getAdType()), Long.valueOf(bannerInfo.getStartTimeEpoch()), Long.valueOf(bannerInfo.getEndTimeEpoch()), Long.valueOf(bannerInfo.getId())});
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            sQLiteDatabase = writableDatabase;
                            z3 = z;
                            try {
                                th.printStackTrace();
                                if (sQLiteDatabase == null || !z3) {
                                    return;
                                }
                                sQLiteDatabase.endTransaction();
                            } finally {
                                if (sQLiteDatabase != null && z3) {
                                    try {
                                        sQLiteDatabase.endTransaction();
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        sQLiteDatabase = writableDatabase;
                    }
                    if (z) {
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public void m7441(qt0 qt0Var) {
        Cursor cursor;
        long j = qt0Var.f12505;
        String str = qt0Var.f12508;
        String str2 = qt0Var.f12510;
        cz czVar = (cz) ((om2) this.f9939).f10826;
        try {
            if (!d43.m4749(str2)) {
                SQLiteDatabase writableDatabase = czVar.getWritableDatabase();
                if (qt0Var.f12506 == 3) {
                    boolean z = false;
                    try {
                        cursor = czVar.getReadableDatabase().rawQuery("select * from hosts_files where upper(file_name) = ? limit 1", new String[]{str2.toUpperCase(Locale.ROOT)});
                        try {
                            if (cursor.getCount() > 0) {
                                z = true;
                            }
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        cursor = null;
                    }
                    d43.m4385(cursor);
                    if (z) {
                        writableDatabase.execSQL("update hosts_files set name = ?, added = ? where upper(file_name) = ?", new Object[]{str, Long.valueOf(j), str2.toUpperCase(Locale.ROOT)});
                    } else {
                        writableDatabase.execSQL("insert into hosts_files(name, file_name, added) values(?, ?, ?)", new Object[]{str, str2, Long.valueOf(j)});
                    }
                } else {
                    writableDatabase.execSQL("insert into hosts_files(name, file_name, added) values(?, ?, ?)", new Object[]{str, str2, Long.valueOf(j)});
                }
            }
        } catch (Exception unused3) {
        }
    }

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public void m7442(zx2 zx2Var, String str) {
        om2 om2Var = (om2) this.f9939;
        SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
        long j = zx2Var.f17514;
        String str2 = zx2Var.f17515;
        String str3 = zx2Var.f17513;
        if (j > 0) {
            if (om2Var.m7719("_id != ? and domain = ?", String.valueOf(j), str3)) {
                throw new Exception(d43.m4429(str, "Record already exists"));
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("domain", str3);
            contentValues.put("mapping", str2);
            writableDatabase.update("url_app_mapping_details", contentValues, "_id = ?", new String[]{String.valueOf(zx2Var.f17514)});
            return;
        }
        if (om2Var.m7719("domain = ?", str3)) {
            throw new Exception(d43.m4429(str, "Record already exists"));
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("domain", str3);
        contentValues2.put("mapping", str2);
        zx2Var.f17514 = writableDatabase.insert("url_app_mapping_details", null, contentValues2);
    }

    /* renamed from: ۦۜ۟, reason: contains not printable characters */
    public synchronized int m7443(DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        return ((om2) this.f9939).m7734(downloadInfo, threadInfo);
    }

    /* renamed from: ۦۜ۠, reason: contains not printable characters */
    public synchronized void m7444(long j, String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            ((cz) om2Var.f10826).getWritableDatabase().execSQL("update downloads set length = ? where upper(tag) = ?", new Object[]{Long.valueOf(j), str.toUpperCase(Locale.ROOT)});
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۜۡ, reason: contains not printable characters */
    public void m7445(List list) {
        boolean z;
        SQLiteDatabase writableDatabase = ((cz) ((om2) this.f9939).f10826).getWritableDatabase();
        if (writableDatabase.inTransaction()) {
            z = false;
        } else {
            writableDatabase.beginTransaction();
            z = true;
        }
        try {
            writableDatabase.delete("browser_shortcut_menu_strip", null, null);
            try {
                writableDatabase.execSQL("delete from sqlite_sequence where name='browser_shortcut_menu_strip'");
            } catch (Throwable unused) {
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    MenuStripInfo menuStripInfo = (MenuStripInfo) it.next();
                    writableDatabase.execSQL("insert into browser_shortcut_menu_strip(action_id, label, data, data2, apply_icon_color) values(?, ?, ?, ?, ?)", new Object[]{Integer.valueOf(menuStripInfo.getActionId()), menuStripInfo.getLabel(), menuStripInfo.getData(), Integer.valueOf(menuStripInfo.getData2() ? 1 : 0), Integer.valueOf(menuStripInfo.isApplyIconColor() ? 1 : 0)});
                }
            }
            if (z) {
                writableDatabase.setTransactionSuccessful();
                try {
                    writableDatabase.endTransaction();
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable th) {
            if (z) {
                try {
                    writableDatabase.endTransaction();
                } catch (Throwable unused3) {
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۜۢ, reason: contains not printable characters */
    public void m7446(int i2, Object obj, xb2 xb2Var) {
        hr hrVar = (hr) this.f9939;
        hrVar.O(i2, 3);
        xb2Var.mo8621((e0) obj, hrVar.f6816);
        hrVar.O(i2, 4);
    }

    /* renamed from: ۦۜۤ, reason: contains not printable characters */
    public synchronized void m7447(String str, DownloadInfo downloadInfo, List list) {
        ((om2) this.f9939).m7730(str, downloadInfo, list);
    }

    /* renamed from: ۦۜۥ, reason: contains not printable characters */
    public boolean m7448(String str) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        boolean z = false;
        Cursor cursor = null;
        try {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select * from downloads where uri = ? limit 1", new String[]{str});
            if (cursor.getCount() > 0) {
                z = true;
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        d43.m4385(cursor);
        return z;
    }

    /* renamed from: ۦۜۦ, reason: contains not printable characters */
    public void m7449(String str, String str2) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        try {
            ((cz) om2Var.f10826).getWritableDatabase().execSQL("update downloads set uri = ? where upper(tag) = ?", new Object[]{str2, str.toUpperCase(Locale.ROOT)});
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۜۧ, reason: contains not printable characters */
    public int m7450(String str, String str2, String str3) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", str2);
        contentValues.put("name", str3);
        return ((cz) om2Var.f10826).getWritableDatabase().update("downloads", contentValues, "upper(tag) = ?", new String[]{str.toUpperCase(Locale.ROOT)});
    }

    /* renamed from: ۦۜۨ, reason: contains not printable characters */
    public void m7451(Collection collection) {
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (collection == null || collection.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
            StringBuilder sb = new StringBuilder("update downloads set ordernum = case _id");
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                DownloadInfo downloadInfo = (DownloadInfo) it.next();
                sb.append(" when ");
                sb.append(downloadInfo.getId());
                sb.append(" then ");
                sb.append(downloadInfo.getOrderNum());
            }
            sb.append(" else ordernum end");
            String sb2 = sb.toString();
            sb.setLength(0);
            writableDatabase.execSQL(sb2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۜ۫, reason: contains not printable characters */
    public void m7452(HostSource hostSource) {
        ((cz) ((om2) this.f9939).f10826).getWritableDatabase().execSQL("update host_sources set selected = ?, host = ? where _id = ? or host = ?", new Object[]{Integer.valueOf(hostSource.isSelection() ? 1 : 0), hostSource.getUrl(), Integer.valueOf(hostSource.getId()), hostSource.getUrl()});
    }

    /* renamed from: ۦۜ۬, reason: contains not printable characters */
    public void m7453(HostSource hostSource) {
        ((cz) ((om2) this.f9939).f10826).getWritableDatabase().execSQL("update host_whitelist set selected = ?, host = ? where _id = ? or host = ?", new Object[]{Integer.valueOf(hostSource.isSelection() ? 1 : 0), hostSource.getUrl(), Integer.valueOf(hostSource.getId()), hostSource.getUrl()});
    }

    /* renamed from: ۦۥۗۗ, reason: contains not printable characters */
    public void m7454(Collection collection) {
        boolean z;
        om2 om2Var = (om2) this.f9939;
        om2Var.getClass();
        if (collection == null || collection.size() == 0) {
            return;
        }
        SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
        if (writableDatabase.inTransaction()) {
            z = false;
        } else {
            writableDatabase.beginTransaction();
            z = true;
        }
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                DownloadButtonInjectionInfo downloadButtonInjectionInfo = (DownloadButtonInjectionInfo) it.next();
                try {
                    writableDatabase.delete("browser_download_button_injection", "script_id = ?", new String[]{String.valueOf(downloadButtonInjectionInfo.getScriptId())});
                    if (!TextUtils.isEmpty(downloadButtonInjectionInfo.getScript())) {
                        writableDatabase.execSQL("insert into browser_download_button_injection(script_id, url, domain, match_condition, disable_def_av_capture, script) values(?, ?, ?, ?, ?, ?)", new Object[]{Integer.valueOf(downloadButtonInjectionInfo.getScriptId()), downloadButtonInjectionInfo.getUrl(), downloadButtonInjectionInfo.getDomain(), downloadButtonInjectionInfo.getMatchCondition(), Integer.valueOf(downloadButtonInjectionInfo.getDisableDefaultAVCapture()), new String(Base64.decode(d43.m4341(downloadButtonInjectionInfo.getScript()), 2))});
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (z) {
                writableDatabase.setTransactionSuccessful();
            }
            try {
                d43.m4294(true);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (z) {
                try {
                    writableDatabase.endTransaction();
                } catch (Throwable unused) {
                }
            }
        } finally {
        }
    }
}
