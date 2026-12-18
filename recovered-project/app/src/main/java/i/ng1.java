package i;

import android.os.Bundle;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ng1 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f10239;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f10240;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f10241;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean f10242;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f10243;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final AtomicBoolean f10244;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f10245;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f10246;

    public ng1(MainActivity mainActivity, boolean z) {
        this.f10246 = mainActivity;
        this.f10245 = false;
        this.f10244 = new AtomicBoolean();
        this.f10242 = z;
    }

    public ng1(MainActivity mainActivity, boolean z, int i2) {
        this.f10246 = mainActivity;
        this.f10245 = false;
        this.f10244 = new AtomicBoolean();
        this.f10242 = false;
        this.f10243 = z;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:8:0x002c
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:275)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:68)
        */
    @Override // i.xg0
    public final java.lang.Object doInBackground() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i.ng1.doInBackground():java.lang.Object");
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        if (this.f10245) {
            if (!d43.m4729()) {
                String m7897 = d43.m4567(this.f10246.getApplicationContext()).m7897();
                if (m7897.startsWith("/storage/emulated/") || m7897.startsWith("/mnt/shell/emulated/")) {
                    MainActivity mainActivity = this.f10246;
                    mainActivity.f17924.setText(TextUtils.concat(mainActivity.getString(R.string.war_download_location_not_writable), "\n\n", this.f10246.getString(R.string.reinstall_needed)));
                    this.f10246.f17924.setVisibility(0);
                }
            }
            this.f10246.f17924.setText(R.string.war_download_location_not_writable);
            this.f10246.f17924.setVisibility(0);
        } else {
            this.f10246.f17924.setVisibility(8);
        }
        this.f10246.f17911.setVisibility(8);
        this.f10246.f17894.setVisibility(0);
        if (this.f10246.f17895.f18159.size() != 1) {
            this.f10246.f17897.setVisibility(0);
        }
        this.f10246.m10797(true);
        int size = this.f10246.f17895.f18159.size();
        MainActivity mainActivity2 = this.f10246;
        if (size == 0) {
            mainActivity2.getClass();
            Iterator it = rz0.m9004(mainActivity2).iterator();
            int i2 = -1;
            HomeTabInfo homeTabInfo = null;
            while (it.hasNext()) {
                HomeTabInfo homeTabInfo2 = (HomeTabInfo) it.next();
                if (homeTabInfo2.isSelected() && (!homeTabInfo2.getKey().equals(HomeTabInfo.SCHEDULED_FILES_FRAG_POS) || d43.m4625(mainActivity2.getApplicationContext(), false).isEnabled())) {
                    if (homeTabInfo == null) {
                        homeTabInfo = homeTabInfo2;
                    }
                    idm.internet.download.manager.d2 d2Var = mainActivity2.f17895;
                    String key = homeTabInfo2.getKey();
                    int i3 = mainActivity2.f17907;
                    MainActivity.a aVar = new MainActivity.a();
                    Bundle bundle = new Bundle();
                    bundle.putInt("sort_id", i3);
                    bundle.putString("section_number", key);
                    aVar.setArguments(bundle);
                    i2++;
                    String key2 = homeTabInfo2.getKey();
                    String charSequence = homeTabInfo2.getName(mainActivity2).toString();
                    d2Var.f18158.put(i2, aVar);
                    d2Var.f18160.add(key2);
                    d2Var.f18159.add(charSequence);
                }
            }
            if (homeTabInfo != null && homeTabInfo.getKey().equals(HomeTabInfo.SCHEDULER_FRAG_POS)) {
                mainActivity2.f17908.setVisibility(8);
            }
            mainActivity2.m10801(false);
            if (mainActivity2.f17895.f18159.size() == 1) {
                mainActivity2.f17897.setVisibility(8);
            } else if (mainActivity2.f17895.f18159.size() <= 2) {
                mainActivity2.f17897.setTabMode(1);
            }
            mainActivity2.f17895.notifyDataSetChanged();
            mainActivity2.m10797(false);
            MainActivity mainActivity3 = this.f10246;
            mainActivity3.f17894.setOffscreenPageLimit(mainActivity3.f17895.f18159.size());
        } else {
            mainActivity2.f17895.m10971(mainActivity2.f17915, mainActivity2.f17914, mainActivity2.f17907, this.f10246.f17909, true, false);
            MainActivity mainActivity4 = this.f10246;
            mainActivity4.m10796(mainActivity4.f17894.getCurrentItem());
        }
        if (this.f10242) {
            MainActivity mainActivity5 = this.f10246;
            if (!mainActivity5.f17928) {
                q2.m8304(mainActivity5, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, this.f10240 ? 149 : me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor);
            } else if (mainActivity5.f17901) {
                mainActivity5.m10782(false, this.f10240);
            }
            this.f10240 = false;
        }
        if (this.f10244.get()) {
            new sg1(this.f10246, false, false).execute();
            MainActivity mainActivity6 = this.f10246;
            mainActivity6.f17923.m9365("nav_download_location_selection", rz0.m8976(mainActivity6));
        }
        if (this.f10240 && d43.m4567(this.f10246.getApplicationContext()).f11165) {
            MainActivity mainActivity7 = this.f10246;
            mainActivity7.f17943 = true;
            mainActivity7.m10793(false);
        }
    }

    @Override // i.xg0
    public final void onPreExecute() {
        boolean z = this.f10241;
        MainActivity mainActivity = this.f10246;
        if (!z) {
            int i2 = MainActivity.f17890;
            mainActivity.m10785();
        }
        mainActivity.f17911.setVisibility(0);
        mainActivity.f17894.setVisibility(8);
        if (mainActivity.f17895.f18159.size() != 1) {
            mainActivity.f17897.setVisibility(8);
        }
        mainActivity.f17908.setVisibility(8);
        mainActivity.m10801(true);
    }
}
