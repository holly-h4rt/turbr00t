package acr.browser.lightning.view;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.view.BannerManager;
import android.app.Activity;
import com.aspsine.multithreaddownload.core.BannerInfo;
import i.cz;
import i.d43;
import i.mz;
import i.n1;
import i.om2;
import i.p7;
import i.rz0;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BannerManager {
    private static BannerManager INSTANCE;
    private BannerInfo currentBannerInfo;
    private ExecutorService mIOThread;
    private Timer mTimer;
    private final ConcurrentHashMap<Integer, Boolean> networkAdShowing = new ConcurrentHashMap<>();
    private final AtomicBoolean mLoaded = new AtomicBoolean(false);
    private final AtomicBoolean mDisabled = new AtomicBoolean(false);
    private final List<BannerInfo> bannerInfoList = new ArrayList();

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.BannerManager$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends TimerTask {
        private long lastTime;

        public AnonymousClass1() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                if (!BannerManager.this.mLoaded.get()) {
                    this.lastTime = 0L;
                    return;
                }
                if (BannerManager.this.mDisabled.get() || BannerManager.this.bannerInfoList.size() == 0) {
                    try {
                        cancel();
                        BrowserApp.getBus(d43.f4112).m7683(new DefaultBannerCallback(null, null));
                        return;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
                if (BannerManager.this.currentBannerInfo == null || BannerManager.this.currentBannerInfo.getRuntime() >= BannerManager.this.currentBannerInfo.getRefreshInterval()) {
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    BannerManager bannerManager = BannerManager.this;
                    bannerManager.currentBannerInfo = bannerManager.getNewBannerInfo(atomicBoolean);
                    if (BannerManager.this.currentBannerInfo != null && atomicBoolean.get()) {
                        BannerManager.this.postAd();
                    }
                } else if (BannerManager.this.currentBannerInfo != null && this.lastTime > 0) {
                    BannerManager.this.currentBannerInfo.setRuntime((BannerManager.this.currentBannerInfo.getRuntime() + System.currentTimeMillis()) - this.lastTime);
                }
                this.lastTime = System.currentTimeMillis();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    private BannerManager() {
    }

    private ExecutorService getIOThread() {
        ExecutorService executorService = this.mIOThread;
        if (executorService == null || executorService.isTerminated() || this.mIOThread.isShutdown()) {
            this.mIOThread = Executors.newSingleThreadExecutor();
        }
        return this.mIOThread;
    }

    public static BannerManager getInstance() {
        BannerManager bannerManager = INSTANCE;
        if (bannerManager == null) {
            synchronized (BannerManager.class) {
                bannerManager = INSTANCE;
                if (bannerManager == null) {
                    bannerManager = new BannerManager();
                    INSTANCE = bannerManager;
                }
            }
        }
        return bannerManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005c, code lost:
    
        if (r2.getId() == r9.currentBannerInfo.getId()) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008e, code lost:
    
        if (r2.getId() == r9.currentBannerInfo.getId()) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized BannerInfo getNewBannerInfo(AtomicBoolean atomicBoolean) {
        BannerInfo bannerInfo;
        int size = this.bannerInfoList.size();
        List<BannerInfo> list = this.bannerInfoList;
        BannerInfo bannerInfo2 = null;
        boolean z = true;
        if (size <= 1) {
            if (list.size() > 0 && this.bannerInfoList.get(0).shouldShowBasedOnTime()) {
                bannerInfo2 = this.bannerInfoList.get(0);
                if (this.currentBannerInfo != null) {
                }
                atomicBoolean.set(z);
            }
            return bannerInfo2;
        }
        for (BannerInfo bannerInfo3 : list) {
            if (bannerInfo3.shouldShowBasedOnTime() && (((bannerInfo = this.currentBannerInfo) == null || bannerInfo.getId() != bannerInfo3.getId()) && (bannerInfo2 == null || bannerInfo3.getShownCounter() < bannerInfo2.getShownCounter()))) {
                bannerInfo2 = bannerInfo3;
            }
        }
        if (bannerInfo2 == null) {
            bannerInfo2 = rz0.m9018();
        }
        BannerInfo bannerInfo4 = this.currentBannerInfo;
        if (bannerInfo2 == null) {
            return bannerInfo4;
        }
        if (bannerInfo4 != null) {
        }
        atomicBoolean.set(z);
        return bannerInfo2;
    }

    public static void lambda$postAd$0(long j, long j2) {
        try {
            om2 om2Var = (om2) mz.m7342(d43.f4112).f9939;
            om2Var.getClass();
            try {
                ((cz) om2Var.f10826).getWritableDatabase().execSQL("update banner_details set shown_counter = ? where id = ?", new Object[]{Long.valueOf(j2), Long.valueOf(j)});
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void lambda$postAd$1() {
        try {
            if (this.currentBannerInfo != null) {
                BrowserApp.getBus(d43.f4112).m7683(new DefaultBannerCallback(null, this.currentBannerInfo));
                BannerInfo bannerInfo = this.currentBannerInfo;
                bannerInfo.setShownCounter(bannerInfo.getShownCounter() + 1);
                final long id = this.currentBannerInfo.getId();
                final long shownCounter = this.currentBannerInfo.getShownCounter();
                getIOThread().execute(new Runnable() { // from class: i.eg
                    @Override // java.lang.Runnable
                    public final void run() {
                        BannerManager.lambda$postAd$0(id, shownCounter);
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void postAd() {
        this.currentBannerInfo.setRuntime(0L);
        p7.m8078().m8117(new n1(this, 4));
    }

    public void disable() {
        try {
            this.mDisabled.set(true);
            this.mLoaded.set(true);
            this.bannerInfoList.clear();
            this.currentBannerInfo = null;
            Timer timer = this.mTimer;
            if (timer != null) {
                timer.cancel();
                this.mTimer = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public BannerInfo getCurrentAd() {
        return this.currentBannerInfo;
    }

    public boolean isNetworkAdShowing(Activity activity) {
        return this.networkAdShowing.size() > 0;
    }

    public synchronized void load(boolean z) {
        BannerInfo m9018;
        if (z) {
            this.mDisabled.set(false);
        }
        this.mLoaded.set(false);
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.currentBannerInfo = null;
        this.bannerInfoList.clear();
        this.bannerInfoList.addAll(rz0.m8959());
        if (this.bannerInfoList.size() == 0 && (m9018 = rz0.m9018()) != null) {
            this.bannerInfoList.add(m9018);
        }
        this.mLoaded.set(true);
    }

    public void pause() {
        try {
            Timer timer = this.mTimer;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void repostAd() {
        try {
            BannerInfo bannerInfo = this.currentBannerInfo;
            if (bannerInfo != null) {
                bannerInfo.setShownCounter(bannerInfo.getShownCounter() - 1);
                postAd();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void resetNetworkAdShowing(Activity activity) {
        if (activity != null) {
            this.networkAdShowing.remove(Integer.valueOf(activity.hashCode()));
        }
    }

    public void resetRuntimeForCurrentAd(int i2) {
        BannerInfo bannerInfo = this.currentBannerInfo;
        if (bannerInfo != null) {
            bannerInfo.setRuntime(bannerInfo.getRefreshInterval() - i2);
        }
    }

    public void resume() {
        try {
            Timer timer = this.mTimer;
            if (timer != null) {
                timer.cancel();
            }
            if (this.mDisabled.get()) {
                return;
            }
            if (this.mLoaded.get() && this.bannerInfoList.size() == 0) {
                return;
            }
            Timer timer2 = new Timer();
            this.mTimer = timer2;
            timer2.schedule(new TimerTask() { // from class: acr.browser.lightning.view.BannerManager.1
                private long lastTime;

                public AnonymousClass1() {
                }

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    try {
                        if (!BannerManager.this.mLoaded.get()) {
                            this.lastTime = 0L;
                            return;
                        }
                        if (BannerManager.this.mDisabled.get() || BannerManager.this.bannerInfoList.size() == 0) {
                            try {
                                cancel();
                                BrowserApp.getBus(d43.f4112).m7683(new DefaultBannerCallback(null, null));
                                return;
                            } catch (Throwable th) {
                                th.printStackTrace();
                                return;
                            }
                        }
                        if (BannerManager.this.currentBannerInfo == null || BannerManager.this.currentBannerInfo.getRuntime() >= BannerManager.this.currentBannerInfo.getRefreshInterval()) {
                            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                            BannerManager bannerManager = BannerManager.this;
                            bannerManager.currentBannerInfo = bannerManager.getNewBannerInfo(atomicBoolean);
                            if (BannerManager.this.currentBannerInfo != null && atomicBoolean.get()) {
                                BannerManager.this.postAd();
                            }
                        } else if (BannerManager.this.currentBannerInfo != null && this.lastTime > 0) {
                            BannerManager.this.currentBannerInfo.setRuntime((BannerManager.this.currentBannerInfo.getRuntime() + System.currentTimeMillis()) - this.lastTime);
                        }
                        this.lastTime = System.currentTimeMillis();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }, 0L, 500L);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setNetworkAdShowingAndNotify(Activity activity, boolean z) {
        int i2;
        if (activity != null) {
            i2 = activity.hashCode();
            this.networkAdShowing.put(Integer.valueOf(i2), Boolean.valueOf(z));
        } else {
            i2 = 0;
        }
        try {
            BrowserApp.getBus(d43.f4112).m7683(new DefaultBannerCallback(Integer.valueOf(i2), z ? null : getInstance().getCurrentAd()));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
