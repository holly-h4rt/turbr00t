package org.chromium.support_lib_boundary;

import android.content.Context;
import android.webkit.WebView;
import i.f30;
import i.jk;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface WebViewBuilderBoundaryInterface {

    /* compiled from: RBMods */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface Baseline {
        public static final int DEFAULT = 0;
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class Config implements Consumer<BiConsumer<Integer, Object>> {
        public String profileName;
        public boolean restrictJavascriptInterface;
        public int baseline = 0;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final ArrayList f18375 = new ArrayList();

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public final LinkedHashMap f18374 = new LinkedHashMap();

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public final ArrayList f18376 = new ArrayList();

        @Override // java.util.function.Consumer
        public void accept(BiConsumer<Integer, Object> biConsumer) {
            biConsumer.accept(0, Integer.valueOf(this.baseline));
            biConsumer.accept(2, Boolean.valueOf(this.restrictJavascriptInterface));
            biConsumer.accept(1, new Object[]{this.f18375, new ArrayList(this.f18374.keySet()), this.f18376});
            if (this.profileName != null) {
                biConsumer.accept(3, this.profileName);
            }
        }

        public void addJavascriptInterface(Object obj, String str, List<String> list) {
            LinkedHashMap linkedHashMap = this.f18374;
            if (linkedHashMap.containsKey(str)) {
                jk.m6316(f30.m5288("A duplicate JavaScript interface was provided for \"", str, "\""));
                return;
            }
            this.f18375.add(obj);
            linkedHashMap.put(str, Boolean.TRUE);
            this.f18376.add(list);
        }
    }

    /* compiled from: RBMods */
    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface ConfigField {
        public static final int BASELINE = 0;
        public static final int JAVASCRIPT_INTERFACE = 1;
        public static final int PROFILE_NAME = 3;
        public static final int RESTRICT_JAVASCRIPT_INTERFACE = 2;
    }

    void applyTo(WebView webView, Consumer<BiConsumer<Integer, Object>> consumer);

    WebView build(Context context, Consumer<BiConsumer<Integer, Object>> consumer);
}
