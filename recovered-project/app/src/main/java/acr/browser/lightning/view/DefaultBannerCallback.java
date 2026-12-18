package acr.browser.lightning.view;

import com.aspsine.multithreaddownload.core.BannerInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DefaultBannerCallback {
    private final Integer activityHashCode;
    private final BannerInfo bannerInfo;

    public DefaultBannerCallback(Integer num, BannerInfo bannerInfo) {
        this.activityHashCode = num;
        this.bannerInfo = bannerInfo;
    }

    public Integer getActivityHashCode() {
        return this.activityHashCode;
    }

    public BannerInfo getBannerInfo() {
        return this.bannerInfo;
    }
}
