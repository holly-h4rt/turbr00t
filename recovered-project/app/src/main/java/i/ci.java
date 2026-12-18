package i;

import acr.browser.lightning.fragment.BookmarkSettingsFragment;
import android.widget.ListView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ci implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f3727;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ int f3728;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ int f3729;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3730 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BookmarkSettingsFragment f3731;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f3732;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ListView f3733;

    public /* synthetic */ ci(BookmarkSettingsFragment bookmarkSettingsFragment, int i2, ListView listView, int i3, int i4, int i5) {
        this.f3731 = bookmarkSettingsFragment;
        this.f3732 = i2;
        this.f3733 = listView;
        this.f3727 = i3;
        this.f3728 = i4;
        this.f3729 = i5;
    }

    public /* synthetic */ ci(BookmarkSettingsFragment bookmarkSettingsFragment, ListView listView, int i2, int i3, int i4, int i5) {
        this.f3731 = bookmarkSettingsFragment;
        this.f3733 = listView;
        this.f3732 = i2;
        this.f3727 = i3;
        this.f3728 = i4;
        this.f3729 = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f3730;
        int i3 = this.f3728;
        int i4 = this.f3729;
        BookmarkSettingsFragment bookmarkSettingsFragment = this.f3731;
        int i5 = this.f3732;
        ListView listView = this.f3733;
        int i6 = this.f3727;
        if (i2 != 0) {
            BookmarkSettingsFragment.m1571(bookmarkSettingsFragment, i5, listView, i6, i3, i4);
        } else {
            BookmarkSettingsFragment.m1572(bookmarkSettingsFragment, i5, listView, i6, i3, i4);
        }
    }
}
