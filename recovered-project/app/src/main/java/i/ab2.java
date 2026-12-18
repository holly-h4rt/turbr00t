package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.content.pm.ShortcutManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Insets;
import android.text.Editable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.transition.Transition;
import com.dropbox.core.DbxWrappedException;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.messaging.TopicSubscriptionClient;
import idm.internet.download.manager.SeekPreference;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.io.InvalidObjectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ab2 implements ge0, hi1, li1, TextInputLayout.LengthCounter, TopicSubscriptionClient.HttpConnectionFactory, vs2, y1, xw0 {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f2634;

    /* compiled from: RBMods */
    /* renamed from: i.ab2$0 */
    /* loaded from: classes3.dex */
    public abstract /* synthetic */ class AnonymousClass0 {
        public static String m(String str, DbxWrappedException dbxWrappedException) {
            return vs1.m9733(dbxWrappedException, new StringBuilder(str));
        }

        public static String m(String str, Object obj) {
            return str + obj;
        }

        public static String m(String str, String str2, String str3) {
            return str + str2 + str3;
        }

        public static String m(String str, String str2, String str3, String str4) {
            return str + str2 + str3 + str4;
        }

        public static StringBuffer m(String str) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            return stringBuffer;
        }

        public static void m(VideoPlayerOverlay videoPlayerOverlay, int i2, ImageView imageView) {
            imageView.setOnClickListener(new g53(videoPlayerOverlay, i2));
        }

        public static void m(TextView textView, String str, String str2, int i2) {
            textView.setText(str);
            textView.setTag(str2);
            textView.setVisibility(i2);
        }

        public static void m(Class cls, String str, String str2, int i2) {
            jk.m6316(zw1.m10445(str, String.valueOf(cls), str2, i2));
        }

        public static void m(String str, int i2, float f, Map map, String str2) {
            map.put(str2, new km2(str, i2, f));
        }
    }

    public /* synthetic */ ab2(int i2) {
        this.f2634 = i2;
    }

    /* renamed from: ۦۖۘ */
    public static /* synthetic */ void m3399(Object obj, String str) {
        throw new UnsupportedOperationException(AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖۚ */
    public static /* synthetic */ void m3400(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    /* renamed from: ۦۖۛ */
    public static /* bridge */ /* synthetic */ int m3401(Insets insets) {
        return insets.bottom;
    }

    /* renamed from: ۦۖ۠ */
    public static /* synthetic */ void m3402() {
        throw new IllegalArgumentException();
    }

    /* renamed from: ۦۖۡ */
    public static /* synthetic */ void m3403(int i2, String str) {
        throw new InvalidObjectException(str + i2 + '.');
    }

    /* renamed from: ۦۖۢ */
    public static /* bridge */ /* synthetic */ Class m3404() {
        return ShortcutManager.class;
    }

    /* renamed from: ۦۖۤ */
    public static /* synthetic */ void m3405(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) obj.toString());
        sb.append((Object) " must extend TorrentDetails");
        throw new RuntimeException(sb.toString());
    }

    /* renamed from: ۦۖۥ */
    public static /* synthetic */ void m3406(Object obj, String str) {
        throw new IllegalArgumentException(AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖۦ */
    public static /* synthetic */ void m3407(int i2, StringBuilder sb) {
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* renamed from: ۦۖۧ */
    public static /* synthetic */ void m3408(f61 f61Var, String str, Object obj) {
        throw new ri2(AnonymousClass0.m(str, obj), f61Var);
    }

    /* renamed from: ۦۖۨ */
    public static /* bridge */ /* synthetic */ int m3409(Insets insets) {
        return insets.left;
    }

    /* renamed from: ۦۖ۬ */
    public static /* bridge */ /* synthetic */ ShortcutManager m3410(Object obj) {
        return (ShortcutManager) obj;
    }

    @Override // com.google.android.material.textfield.TextInputLayout.LengthCounter
    public int countLength(Editable editable) {
        int lambda$new$0;
        lambda$new$0 = TextInputLayout.lambda$new$0(editable);
        return lambda$new$0;
    }

    @Override // com.google.firebase.messaging.TopicSubscriptionClient.HttpConnectionFactory
    public HttpURLConnection createConnection(URL url) {
        HttpURLConnection lambda$static$0;
        HttpURLConnection lambda$setConnectionFactoryForTesting$1;
        if (this.f2634 != 11) {
            lambda$setConnectionFactoryForTesting$1 = TopicSubscriptionClient.lambda$setConnectionFactoryForTesting$1(url);
            return lambda$setConnectionFactoryForTesting$1;
        }
        lambda$static$0 = TopicSubscriptionClient.lambda$static$0(url);
        return lambda$static$0;
    }

    @Override // i.xw0
    public boolean isCancelled() {
        Pattern pattern = p13.f11462;
        return false;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f2634;
        if (i2 == 6) {
            mi1Var.dismiss();
        } else if (i2 == 22) {
            mi1Var.dismiss();
        } else {
            int i3 = UserScriptLogActivity.f18282;
            mi1Var.dismiss();
        }
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        int i2 = SeekPreference.f17991;
    }

    @Override // i.y1
    public boolean perform(View view, q1 q1Var) {
        boolean performLongClick;
        performLongClick = view.performLongClick();
        return performLongClick;
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        SQLiteDatabase writableDatabase = ((cz) ((om2) t80.m9252().m9257().f9939).f10826).getWritableDatabase();
        writableDatabase.delete("credentials", null, null);
        d43.m4479(true);
        try {
            writableDatabase.execSQL("delete from sqlite_sequence where name='credentials'");
        } catch (Exception unused) {
        }
    }

    @Override // i.vs2
    /* renamed from: ۦۖ۫ */
    public void mo3411(us2 us2Var, Transition transition, boolean z) {
        switch (this.f2634) {
            case 14:
                us2Var.onTransitionStart(transition, z);
                return;
            case 15:
                us2Var.onTransitionEnd(transition, z);
                return;
            case 16:
                us2Var.onTransitionCancel(transition);
                return;
            case 17:
                us2Var.onTransitionPause(transition);
                return;
            default:
                us2Var.onTransitionResume(transition);
                return;
        }
    }
}
