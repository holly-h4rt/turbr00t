package acr.browser.lightning.utils;

import acr.browser.lightning.utils.PageTranslator;
import acr.browser.lightning.utils.TranslateHtmlProtocol;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.turbr00t.idm.R;
import i.bk1;
import i.d43;
import i.h91;
import i.i52;
import i.jo;
import i.ox0;
import i.p7;
import i.rz0;
import i.w52;
import i.xm;
import i.z42;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PageTranslator {
    private static final long COLLECT_CALLBACK_TIMEOUT_MS = 20000;
    private static final int COLLECT_CHUNK_CHARS = 32768;
    private static final String COLLECT_OBJECT = "window.__idmPageTranslatorCollect";
    private static final String CONNECT_TIMEOUT_MS = "15000";
    private static final String DETECT_LANGUAGE_JS = "(function() {var languageMeta=document.querySelector('meta[name=\"language\"]');var contentLanguageMeta=document.querySelector('meta[http-equiv=\"content-language\"]');var lang=document.documentElement.lang||(languageMeta===null?undefined:languageMeta.content)||(contentLanguageMeta===null?undefined:contentLanguageMeta.content)||'';if(!lang){var text='';try{text=document.body?String(document.body.innerText||'').substring(0,3000):'';}catch(e){}var scripts=[[0xAC00,0xD7AF,'ko'],[0x1100,0x11FF,'ko'],[0x3130,0x318F,'ko'],[0x3040,0x30FF,'ja'],[0x0E00,0x0E7F,'th'],[0x0E80,0x0EFF,'lo'],[0x1780,0x17FF,'km'],[0x10A0,0x10FF,'ka'],[0x0530,0x058F,'hy'],[0x0370,0x03FF,'el'],[0x0D80,0x0DFF,'si'],[0x0B80,0x0BFF,'ta'],[0x0C00,0x0C7F,'te'],[0x0D00,0x0D7F,'ml'],[0x0A80,0x0AFF,'gu'],[0x0A00,0x0A7F,'pa'],[0x0B00,0x0B7F,'or'],[0x0780,0x07BF,'dv']];var counts={},letters=0,han=0;for(var i=0;i<text.length;i++){var c=text.charCodeAt(i);if((c>=0x41&&c<=0x5A)||(c>=0x61&&c<=0x7A)||(c>=0xC0&&c<=0x24F)||(c>=0x400&&c<=0x4FF)||(c>=0x590&&c<=0x6FF)||(c>=0x750&&c<=0x77F)||(c>=0x900&&c<=0x9FF)||(c>=0xC80&&c<=0xCFF)||(c>=0xF00&&c<=0x109F)||(c>=0x1200&&c<=0x137F)){letters++;continue;}if(c>=0x4E00&&c<=0x9FFF){letters++;han++;continue;}for(var j=0;j<scripts.length;j++){if(c>=scripts[j][0]&&c<=scripts[j][1]){counts[scripts[j][2]]=(counts[scripts[j][2]]||0)+1;letters++;break;}}}if(counts.ja){counts.ja+=han;}for(var code in counts){if(counts[code]>=20&&counts[code]>=letters*0.6){lang=code;}}}lang=String(lang).toLowerCase();return typeof lang==='string'&&lang.length<=35?lang:'';})();";
    public static final String ERROR_INCOMPLETE = "translation_incomplete";
    public static final String ERROR_PAGE = "page_unsupported";
    public static final String ERROR_UNAVAILABLE = "translation_unavailable";
    private static final LinkedHashMap<String, String> LANGUAGES;
    private static final int MAX_COLLECT_RESULT_CHARS = 3000000;
    private static final long MAX_PAGE_CHARS = 1000000;
    private static final int MAX_PENDING_COLLECTS = 33;
    private static final int MAX_REQUEST_CHARS = 5000;
    private static final int MAX_REQUEST_SEGMENTS = 100;
    private static final ArrayDeque<Collection> PENDING_COLLECTS;
    private static final String READ_TIMEOUT_MS = "20000";
    private static final long RETRY_DELAY_MS = 1000;
    private static final String REVERT_JS = "(function(){var t=window.__idmPageTranslator,n=t?t.revert():0;return typeof n==='number'?n:0;})();";
    private static final String SCRIPT_ASSET = "page_translator.js";
    private static final String SCRIPT_OBJECT = "window.__idmPageTranslator";
    private static final Map<LightningView, Session> SESSIONS;
    private static final String STATUS_JS = "(function(){var t=window.__idmPageTranslator,s=t?t.status():null,a=s?s.translated:false,l=s?s.language:'';return{translated:a===true,language:typeof l==='string'&&l.length<=20?l:''};})();";
    private static final String STOP_JS = "(function(){var t=window.__idmPageTranslator;if(t)t.stop();return true;})();";
    private static final Pattern TRANSLATE_API_HOST;
    private static final long UPDATE_INTERVAL_MS = 1000;
    private static Collection activeCollect;
    private static int lastCollectId;
    private static int lastToken;
    private static String pageScript;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class CollectWorker {
        static final ThreadPoolExecutor EXECUTOR = create();

        private CollectWorker() {
        }

        private static ThreadPoolExecutor create() {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(4), new g(0));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return threadPoolExecutor;
        }

        public static /* synthetic */ Thread lambda$create$0(Runnable runnable) {
            Thread thread = new Thread(runnable, "PageTranslatorCollect");
            thread.setDaemon(true);
            return thread;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Collection {
        private static final Handler TIMEOUTS = new Handler(Looper.getMainLooper());

        /* renamed from: ۦۖ۫ */
        public static final /* synthetic */ int f419 = 0;
        volatile boolean done;
        final boolean full;
        final int id;
        final String script;
        int sequence;
        final Session session;
        boolean started;
        volatile StringBuilder text;
        Runnable timeout;
        boolean waiting;

        public Collection(Session session, String str, boolean z, int i2) {
            this.session = session;
            this.script = str;
            this.full = z;
            this.id = i2;
        }

        public /* synthetic */ void lambda$accept$3(int i2) {
            request(PageTranslator.collectChunkCall(this.id, i2));
        }

        public /* synthetic */ void lambda$accept$4(List list, long j) {
            PageTranslator.translateBatch(this.session, this.full, list, 0, j);
        }

        public /* synthetic */ void lambda$accept$5(List list, long j) {
            if (current()) {
                release();
                PageTranslator.submit(this.session, this.full, new k(this, list, j, 0));
            }
        }

        public /* synthetic */ void lambda$accept$6() {
            fail(PageTranslator.ERROR_PAGE);
        }

        public /* synthetic */ void lambda$request$0() {
            fail(PageTranslator.ERROR_PAGE);
        }

        public /* synthetic */ void lambda$request$2(int i2, final String str) {
            String str2;
            if (current() && this.waiting && this.sequence == i2) {
                this.waiting = false;
                TIMEOUTS.removeCallbacks(this.timeout);
                if (str == null || "null".equals(str)) {
                    str2 = PageTranslator.ERROR_PAGE;
                } else {
                    try {
                        CollectWorker.EXECUTOR.execute(new Runnable() { // from class: acr.browser.lightning.utils.h
                            @Override // java.lang.Runnable
                            public final void run() {
                                PageTranslator.Collection.this.lambda$request$1(str);
                            }
                        });
                        return;
                    } catch (RejectedExecutionException unused) {
                        str2 = PageTranslator.ERROR_UNAVAILABLE;
                    }
                }
                fail(str2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* renamed from: accept */
        public void lambda$request$1(String str) {
            Object obj;
            StringBuilder sb = this.text;
            if (this.done || sb == null) {
                return;
            }
            try {
                String parseCollectChunk = TranslateHtmlProtocol.parseCollectChunk(str, PageTranslator.COLLECT_CHUNK_CHARS);
                obj = 3000000;
                try {
                    if (sb.length() + parseCollectChunk.length() > PageTranslator.MAX_COLLECT_RESULT_CHARS) {
                        throw new IllegalStateException("collect result too long");
                    }
                    sb.append(parseCollectChunk);
                    if (parseCollectChunk.length() >= 32767) {
                        final int length = sb.length();
                        PageTranslator.post(new Runnable() { // from class: acr.browser.lightning.utils.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                PageTranslator.Collection.this.lambda$accept$3(length);
                            }
                        });
                    } else {
                        List<List<TranslateHtmlProtocol.Segment>> batches = TranslateHtmlProtocol.batches(TranslateHtmlProtocol.parseCollect(sb.toString(), this.session.token), PageTranslator.MAX_REQUEST_CHARS, 100);
                        this.text = null;
                        int sendableBatches = PageTranslator.sendableBatches(batches, PageTranslator.MAX_PAGE_CHARS - this.session.sentChars.get());
                        PageTranslator.post(new k(this, new ArrayList(batches.subList(0, sendableBatches)), sendableBatches < batches.size() ? TranslateHtmlProtocol.chars(batches.get(sendableBatches)) : 0L, 1));
                    }
                } catch (RuntimeException unused) {
                    PageTranslator.post(new i(obj, 1));
                }
            } catch (RuntimeException unused2) {
                obj = this;
            }
        }

        public boolean current() {
            if (this.done) {
                return false;
            }
            if (this.session.isCurrent()) {
                return true;
            }
            release();
            return false;
        }

        public void fail(String str) {
            if (current()) {
                release();
                PageTranslator.finishRound(this.session, this.full, str);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.lang.Runnable] */
        public void release() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.text = null;
            this.waiting = false;
            Runnable runnable = this.timeout;
            if (runnable != null) {
                TIMEOUTS.removeCallbacks(runnable);
            }
            Session session = this.session;
            if (session.collection == this) {
                session.collection = null;
            }
            PageTranslator.PENDING_COLLECTS.remove(this);
            if (PageTranslator.activeCollect == this) {
                PageTranslator.activeCollect = null;
            }
            if (this.started) {
                rz0.m8940(this.session.webView.get(), "(function(){var r=window.__idmPageTranslatorCollect;if(r&&r.t===" + this.id + ")delete window.__idmPageTranslatorCollect;return true;})();", null);
            }
            p7.m8078().m8118(new Object(), 0L);
        }

        public void request(String str) {
            if (current()) {
                this.waiting = true;
                this.started = true;
                final int i2 = this.sequence + 1;
                this.sequence = i2;
                i iVar = new i(this, 0);
                this.timeout = iVar;
                TIMEOUTS.postDelayed(iVar, 20000L);
                rz0.m8934(this.session.webView.get(), str, new ValueCallback() { // from class: acr.browser.lightning.utils.j
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        PageTranslator.Collection.this.lambda$request$2(i2, (String) obj);
                    }
                });
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Session {
        volatile boolean cancelled;
        Collection collection;
        boolean failed;
        final int generation;
        long lastRoundEnd;
        boolean reported;
        boolean roundRunning;
        final WeakReference<LightningView> tab;
        final String target;
        final int token;
        boolean updateRequested;
        boolean updateScheduled;
        final boolean useProxy;
        final WeakReference<WebView> webView;
        final AtomicReference<xm> call = new AtomicReference<>();
        final AtomicLong sentChars = new AtomicLong();

        public Session(LightningView lightningView, WebView webView, int i2, String str, boolean z) {
            this.tab = new WeakReference<>(lightningView);
            this.webView = new WeakReference<>(webView);
            this.token = i2;
            this.target = str;
            this.generation = lightningView.getTranslationPageGeneration();
            this.useProxy = z;
        }

        public void cancel() {
            this.cancelled = true;
            Collection collection = this.collection;
            if (collection != null) {
                collection.release();
            }
            xm andSet = this.call.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.cancel();
                } catch (Throwable unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [int, boolean] */
        public boolean isBudgetSpent() {
            return (~(this.sentChars.get() > PageTranslator.MAX_PAGE_CHARS ? 1 : (this.sentChars.get() == PageTranslator.MAX_PAGE_CHARS ? 0 : -1))) >>> 31;
        }

        public boolean isCurrent() {
            LightningView lightningView = this.tab.get();
            WebView webView = this.webView.get();
            return !this.cancelled && lightningView != null && webView != null && PageTranslator.SESSIONS.get(lightningView) == this && lightningView.getWebView() == webView && lightningView.getTranslationPageGeneration() == this.generation;
        }

        public boolean spend(long j) {
            return this.sentChars.addAndGet(j) <= PageTranslator.MAX_PAGE_CHARS;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface TranslationStatusCallback {
        void onStatus(boolean z, String str);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Worker {
        static final ThreadPoolExecutor EXECUTOR = create();

        private Worker() {
        }

        private static ThreadPoolExecutor create() {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(32), new g(1));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return threadPoolExecutor;
        }

        public static /* synthetic */ Thread lambda$create$0(Runnable runnable) {
            Thread thread = new Thread(runnable, "PageTranslator");
            thread.setDaemon(true);
            return thread;
        }
    }

    static {
        jo joVar = new jo();
        LANGUAGES = joVar;
        PENDING_COLLECTS = new ArrayDeque<>();
        SESSIONS = new WeakHashMap();
        TRANSLATE_API_HOST = Pattern.compile("(?i)^translate(-[a-z]+)?\\.googleapis\\.com$");
        joVar.put("en", "English");
        joVar.put("ab", "Abkhaz");
        joVar.put("ace", "Acehnese");
        joVar.put("ach", "Acholi");
        joVar.put("aa", "Afar");
        joVar.put("af", "Afrikaans");
        joVar.put("sq", "Albanian");
        joVar.put("alz", "Alur");
        joVar.put("am", "Amharic");
        joVar.put("ar", "Arabic");
        joVar.put("hy", "Armenian");
        joVar.put("as", "Assamese");
        joVar.put("av", "Avar");
        joVar.put("awa", "Awadhi");
        joVar.put("ay", "Aymara");
        joVar.put("az", "Azerbaijani");
        joVar.put("ban", "Balinese");
        joVar.put("bal", "Baluchi");
        joVar.put("bm", "Bambara");
        joVar.put("bci", "Baoulé");
        joVar.put("ba", "Bashkir");
        joVar.put("eu", "Basque");
        joVar.put("btx", "Batak Karo");
        joVar.put("bts", "Batak Simalungun");
        joVar.put("bbc", "Batak Toba");
        joVar.put("be", "Belarusian");
        joVar.put("bem", "Bemba");
        joVar.put("bn", "Bengali");
        joVar.put("bew", "Betawi");
        joVar.put("bho", "Bhojpuri");
        joVar.put("bik", "Bikol");
        joVar.put("bs", "Bosnian");
        joVar.put("br", "Breton");
        joVar.put("bg", "Bulgarian");
        joVar.put("bua", "Buryat");
        joVar.put("yue", "Cantonese");
        joVar.put("ca", "Catalan");
        joVar.put("ceb", "Cebuano");
        joVar.put("ch", "Chamorro");
        joVar.put("ce", "Chechen");
        joVar.put("ny", "Chichewa");
        joVar.put("zh-CN", "Chinese (Simplified)");
        joVar.put("zh-TW", "Chinese (Traditional)");
        joVar.put("chk", "Chuukese");
        joVar.put("cv", "Chuvash");
        joVar.put("co", "Corsican");
        joVar.put("crh", "Crimean Tatar (Cyrillic)");
        joVar.put("crh-Latn", "Crimean Tatar (Latin)");
        joVar.put("hr", "Croatian");
        joVar.put("cs", "Czech");
        joVar.put("da", "Danish");
        joVar.put("fa-AF", "Dari");
        joVar.put("dv", "Dhivehi");
        joVar.put("din", "Dinka");
        joVar.put("doi", "Dogri");
        joVar.put("dov", "Dombe");
        joVar.put("nl", "Dutch");
        joVar.put("dyu", "Dyula");
        joVar.put("dz", "Dzongkha");
        joVar.put("eo", "Esperanto");
        joVar.put("et", "Estonian");
        joVar.put("ee", "Ewe");
        joVar.put("fo", "Faroese");
        joVar.put("fj", "Fijian");
        joVar.put("tl", "Filipino");
        joVar.put("fi", "Finnish");
        joVar.put("fon", "Fon");
        joVar.put("fr", "French");
        joVar.put("fr-CA", "French (Canada)");
        joVar.put("fy", "Frisian");
        joVar.put("fur", "Friulian");
        joVar.put("ff", "Fulani");
        joVar.put("gaa", "Ga");
        joVar.put("gl", "Galician");
        joVar.put("ka", "Georgian");
        joVar.put("de", "German");
        joVar.put("el", "Greek");
        joVar.put("gn", "Guarani");
        joVar.put("gu", "Gujarati");
        joVar.put("ht", "Haitian Creole");
        joVar.put("cnh", "Hakha Chin");
        joVar.put("ha", "Hausa");
        joVar.put("haw", "Hawaiian");
        joVar.put("iw", "Hebrew");
        joVar.put("hil", "Hiligaynon");
        joVar.put("hi", "Hindi");
        joVar.put("hmn", "Hmong");
        joVar.put("hu", "Hungarian");
        joVar.put("hrx", "Hunsrik");
        joVar.put("iba", "Iban");
        joVar.put("is", "Icelandic");
        joVar.put("ig", "Igbo");
        joVar.put("ilo", "Ilocano");
        joVar.put("id", "Indonesian");
        joVar.put("iu-Latn", "Inuktut (Latin)");
        joVar.put("iu", "Inuktut (Syllabics)");
        joVar.put("ga", "Irish Gaelic");
        joVar.put("it", "Italian");
        joVar.put("jam", "Jamaican Patois");
        joVar.put("ja", "Japanese");
        joVar.put("jw", "Javanese");
        joVar.put("kac", "Jingpo");
        joVar.put("kl", "Kalaallisut");
        joVar.put("kn", "Kannada");
        joVar.put("kr", "Kanuri");
        joVar.put("pam", "Kapampangan");
        joVar.put("kk", "Kazakh");
        joVar.put("kha", "Khasi");
        joVar.put("km", "Khmer");
        joVar.put("cgg", "Kiga");
        joVar.put("kg", "Kikongo");
        joVar.put("rw", "Kinyarwanda");
        joVar.put("ktu", "Kituba");
        joVar.put("trp", "Kokborok");
        joVar.put("kv", "Komi");
        joVar.put("gom", "Konkani");
        joVar.put("ko", "Korean");
        joVar.put("kri", "Krio");
        joVar.put("ku", "Kurdish (Kurmanji)");
        joVar.put("ckb", "Kurdish (Sorani)");
        joVar.put("ky", "Kyrgyz");
        joVar.put("lo", "Lao");
        joVar.put("ltg", "Latgalian");
        joVar.put("la", "Latin");
        joVar.put("lv", "Latvian");
        joVar.put("lij", "Ligurian");
        joVar.put("li", "Limburgish");
        joVar.put("ln", "Lingala");
        joVar.put("lt", "Lithuanian");
        joVar.put("lmo", "Lombard");
        joVar.put("lg", "Luganda");
        joVar.put("luo", "Luo");
        joVar.put("lb", "Luxembourgish");
        joVar.put("mk", "Macedonian");
        joVar.put("mad", "Madurese");
        joVar.put("mai", "Maithili");
        joVar.put("mak", "Makassar");
        joVar.put("mg", "Malagasy");
        joVar.put("ms", "Malay");
        joVar.put("ms-Arab", "Malay (Jawi)");
        joVar.put("ml", "Malayalam");
        joVar.put("mt", "Maltese");
        joVar.put("mam", "Mam");
        joVar.put("gv", "Manx");
        joVar.put("mi", "Maori");
        joVar.put("mr", "Marathi");
        joVar.put("mh", "Marshallese");
        joVar.put("mwr", "Marwadi");
        joVar.put("mfe", "Mauritian Creole");
        joVar.put("chm", "Meadow Mari");
        joVar.put("mni-Mtei", "Meiteilon (Manipuri)");
        joVar.put("min", "Minang");
        joVar.put("lus", "Mizo");
        joVar.put("mn", "Mongolian");
        joVar.put("my", "Myanmar (Burmese)");
        joVar.put("bm-Nkoo", "N'Ko");
        joVar.put("nhe", "Nahuatl (Eastern Huasteca)");
        joVar.put("ndc-ZW", "Ndau");
        joVar.put("nr", "Ndebele (South)");
        joVar.put("new", "Nepal Bhasa (Newari)");
        joVar.put("ne", "Nepali");
        joVar.put("no", "Norwegian");
        joVar.put("nus", "Nuer");
        joVar.put("oc", "Occitan");
        joVar.put("or", "Odia (Oriya)");
        joVar.put("om", "Oromo");
        joVar.put("os", "Ossetian");
        joVar.put("pag", "Pangasinan");
        joVar.put("pap", "Papiamento");
        joVar.put("ps", "Pashto");
        joVar.put("fa", "Persian");
        joVar.put("pl", "Polish");
        joVar.put("pt", "Portuguese (Brazil)");
        joVar.put("pt-PT", "Portuguese (Portugal)");
        joVar.put("pa", "Punjabi (Gurmukhi)");
        joVar.put("pa-Arab", "Punjabi (Shahmukhi)");
        joVar.put("qu", "Quechua");
        joVar.put("kek", "Qʼeqchiʼ");
        joVar.put("rom", "Romani");
        joVar.put("ro", "Romanian");
        joVar.put("rn", "Rundi");
        joVar.put("ru", "Russian");
        joVar.put("se", "Sami (North)");
        joVar.put("sm", "Samoan");
        joVar.put("sg", "Sango");
        joVar.put("sa", "Sanskrit");
        joVar.put("sat-Latn", "Santali (Latin)");
        joVar.put("sat", "Santali (Ol Chiki)");
        joVar.put("gd", "Scots Gaelic");
        joVar.put("nso", "Sepedi");
        joVar.put("sr", "Serbian");
        joVar.put("st", "Sesotho");
        joVar.put("crs", "Seychellois Creole");
        joVar.put("shn", "Shan");
        joVar.put("sn", "Shona");
        joVar.put("scn", "Sicilian");
        joVar.put("szl", "Silesian");
        joVar.put("sd", "Sindhi");
        joVar.put("si", "Sinhala");
        joVar.put("sk", "Slovak");
        joVar.put("sl", "Slovenian");
        joVar.put("so", "Somali");
        joVar.put("es", "Spanish");
        joVar.put("su", "Sundanese");
        joVar.put("sus", "Susu");
        joVar.put("sw", "Swahili");
        joVar.put("ss", "Swati");
        joVar.put("sv", "Swedish");
        joVar.put("ty", "Tahitian");
        joVar.put("tg", "Tajik");
        joVar.put("ber-Latn", "Tamazight");
        joVar.put("ber", "Tamazight (Tifinagh)");
        joVar.put("ta", "Tamil");
        joVar.put("tt", "Tatar");
        joVar.put("te", "Telugu");
        joVar.put("tet", "Tetum");
        joVar.put("th", "Thai");
        joVar.put("bo", "Tibetan");
        joVar.put("ti", "Tigrinya");
        joVar.put("tiv", "Tiv");
        joVar.put("tpi", "Tok Pisin");
        joVar.put("to", "Tongan");
        joVar.put("lua", "Tshiluba");
        joVar.put("ts", "Tsonga");
        joVar.put("tn", "Tswana");
        joVar.put("tcy", "Tulu");
        joVar.put("tum", "Tumbuka");
        joVar.put("tr", "Turkish");
        joVar.put("tk", "Turkmen");
        joVar.put("tyv", "Tuvan");
        joVar.put("ak", "Twi");
        joVar.put("udm", "Udmurt");
        joVar.put("uk", "Ukrainian");
        joVar.put("ur", "Urdu");
        joVar.put("ug", "Uyghur");
        joVar.put("uz", "Uzbek");
        joVar.put("ve", "Venda");
        joVar.put("vec", "Venetian");
        joVar.put("vi", "Vietnamese");
        joVar.put("war", "Waray");
        joVar.put("cy", "Welsh");
        joVar.put("wo", "Wolof");
        joVar.put("xh", "Xhosa");
        joVar.put("sah", "Yakut");
        joVar.put("yi", "Yiddish");
        joVar.put("yo", "Yoruba");
        joVar.put("yua", "Yucatec Maya");
        joVar.put("zap", "Zapotec");
        joVar.put("zu", "Zulu");
    }

    public static void applyBatch(final Session session, String str, String str2) {
        WebView webView = session.webView.get();
        LightningView lightningView = session.tab.get();
        if (webView == null || lightningView == null || !session.isCurrent()) {
            return;
        }
        String normalizeLanguageTag = normalizeLanguageTag(str2);
        if (normalizeLanguageTag != null && !isSameLang(normalizeLanguageTag, session.target)) {
            lightningView.setTranslationSourceLanguage(normalizeLanguageTag);
        }
        rz0.m8934(webView, "(function(){var t=window.__idmPageTranslator,n=t?t.apply(" + session.token + "," + str + "):-1;return typeof n==='number'?n:-1;})();", new ValueCallback() { // from class: acr.browser.lightning.utils.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                PageTranslator.lambda$applyBatch$8(PageTranslator.Session.this, (String) obj);
            }
        });
    }

    public static void cancel(LightningView lightningView) {
        Session remove = SESSIONS.remove(lightningView);
        if (remove != null) {
            remove.cancel();
        }
    }

    private static void collect(Session session, String str, boolean z) {
        if (session.isCurrent()) {
            collectNext();
            ArrayDeque<Collection> arrayDeque = PENDING_COLLECTS;
            if (arrayDeque.size() >= 33) {
                finishRound(session, z, ERROR_UNAVAILABLE);
                return;
            }
            int i2 = lastCollectId + 1;
            lastCollectId = i2;
            Collection collection = new Collection(session, str, z, i2);
            session.collection = collection;
            arrayDeque.addLast(collection);
            collectNext();
        }
    }

    private static String collectCall(int i2, String str, boolean z, int i3) {
        return "(function(){var t=window.__idmPageTranslator,r=t?t.collect(" + i2 + ",'" + str + "'," + z + "):null;if(!r||r.t!==" + i2 + ")return null;var s=r.s,n=s?s.length:0,o='{\"t\":" + i2 + ",\"s\":[',i,e,d,h,m;if(typeof n!=='number')return null;for(i=0;i<n;i++){e=s[i];if(!e)return null;d=e[0];h=e[1];m=e[2];if(typeof d!=='number'||d-d!==0||typeof h!=='string'||typeof m!=='string'||o.length+h.length+m.length>3000000)return null;o+=(i?',[':'[')+d+','+JSON.stringify(h)+','+JSON.stringify(m)+']';}o+=']}';if(typeof o!=='string'||o.length>3000000)return null;var e=32768;if(e<o.length&&(o.charCodeAt(e-1)&0xFC00)===0xD800&&(o.charCodeAt(e)&0xFC00)===0xDC00)e--;var c=o.substring(0,e);if(typeof c!=='string'||c.length>32768)return null;window.__idmPageTranslatorCollect={t:" + i3 + ",v:c.length>=32767?o:''};return c;})();";
    }

    public static String collectChunkCall(int i2, int i3) {
        return "(function(){var r=window.__idmPageTranslatorCollect,o=r?r.v:null;if(!r||r.t!==" + i2 + "||typeof o!=='string'||o.length>3000000)return null;var b=" + i3 + ",e=b+32768;if(e<o.length&&(o.charCodeAt(e-1)&0xFC00)===0xD800&&(o.charCodeAt(e)&0xFC00)===0xDC00)e--;var c=o.substring(b,e);if(typeof c!=='string'||c.length>32768)return null;if(c.length<32767)delete window.__idmPageTranslatorCollect;return c;})();";
    }

    public static void collectNext() {
        while (activeCollect == null) {
            ArrayDeque<Collection> arrayDeque = PENDING_COLLECTS;
            if (arrayDeque.isEmpty()) {
                return;
            }
            Collection removeFirst = arrayDeque.removeFirst();
            if (removeFirst.session.isCurrent()) {
                activeCollect = removeFirst;
                removeFirst.text = new StringBuilder();
                StringBuilder sb = new StringBuilder();
                sb.append(removeFirst.script);
                sb.append("\n;");
                Session session = removeFirst.session;
                sb.append(collectCall(session.token, session.target, removeFirst.full, removeFirst.id));
                removeFirst.request(sb.toString());
            } else {
                removeFirst.release();
            }
        }
    }

    private static void end(Session session, WebView webView) {
        LightningView lightningView = session.tab.get();
        if (lightningView != null) {
            Map<LightningView, Session> map = SESSIONS;
            if (map.get(lightningView) == session) {
                map.remove(lightningView);
            }
        }
        session.cancel();
        rz0.m8940(webView, STOP_JS, null);
    }

    private static String findLanguageKey(String str) {
        for (String str2 : LANGUAGES.keySet()) {
            if (str2.equalsIgnoreCase(str)) {
                return str2;
            }
        }
        return null;
    }

    public static void finishRound(final Session session, final boolean z, final String str) {
        session.roundRunning = false;
        session.lastRoundEnd = SystemClock.uptimeMillis();
        final WebView webView = session.webView.get();
        if (webView == null || !session.isCurrent()) {
            return;
        }
        rz0.m8934(webView, STATUS_JS, new ValueCallback() { // from class: acr.browser.lightning.utils.b
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                PageTranslator.lambda$finishRound$9(PageTranslator.Session.this, str, webView, z, (String) obj);
            }
        });
    }

    public static String getDetectLanguageJS() {
        return DETECT_LANGUAGE_JS;
    }

    public static int getErrorMessage(String str) {
        if (str == null) {
            return 0;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1816886139:
                if (str.equals(ERROR_PAGE)) {
                    c = 0;
                    break;
                }
                break;
            case -1696021588:
                if (str.equals(ERROR_INCOMPLETE)) {
                    c = 1;
                    break;
                }
                break;
            case -456611902:
                if (str.equals(ERROR_UNAVAILABLE)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return R.string.translation_error_page;
            case 1:
                return R.string.translation_error_timeout;
            case 2:
                return R.string.translation_error_unavailable;
            default:
                return 0;
        }
    }

    public static String getLanguageName(String str) {
        if (str == null) {
            return null;
        }
        return LANGUAGES.get(str);
    }

    public static LinkedHashMap<String, String> getLanguages() {
        return LANGUAGES;
    }

    public static void getPageTranslationStatus(WebView webView, TranslationStatusCallback translationStatusCallback) {
        rz0.m8934(webView, STATUS_JS, new h91(translationStatusCallback, 1));
    }

    public static String getTargetLanguage(LightningView lightningView, ox0 ox0Var) {
        String translationTargetLanguage = lightningView.getTranslationTargetLanguage();
        return TextUtils.isEmpty(translationTargetLanguage) ? getTranslationLanguage(ox0Var) : translationTargetLanguage;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r0 == null) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getTranslationLanguage(ox0 ox0Var) {
        String resolveLanguageCode;
        if (!TextUtils.isEmpty(ox0Var.f10935)) {
            return ox0Var.f10935;
        }
        String str = ox0Var.f11010;
        if (!TextUtils.isEmpty(str)) {
            if (str.equalsIgnoreCase("default")) {
                str = Locale.getDefault().getLanguage();
            }
            String resolveLanguageCode2 = resolveLanguageCode(str);
            if (resolveLanguageCode2 == null) {
                if (str.contains("_")) {
                    String replace = str.replace("_", "-");
                    String resolveLanguageCode3 = resolveLanguageCode(replace);
                    if (resolveLanguageCode3 != null) {
                        return resolveLanguageCode3;
                    }
                    resolveLanguageCode2 = resolveLanguageCode(str.split("_")[0]);
                    if (resolveLanguageCode2 == null) {
                        resolveLanguageCode2 = resolveLanguageCode(replace.split("-")[0]);
                    }
                }
                if (str.contains("-") && (resolveLanguageCode = resolveLanguageCode(str.split("-")[0])) != null) {
                    return resolveLanguageCode;
                }
            }
            return resolveLanguageCode2;
        }
        return "en";
    }

    public static boolean isLanguageCodeSame(Context context, String str) {
        return d43.m4339(getTranslationLanguage(d43.m4567(context)), str);
    }

    public static boolean isSameLang(String str, String str2) {
        if (str.equalsIgnoreCase(str2)) {
            return true;
        }
        if (str2.contains("-")) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return str.toLowerCase(locale).startsWith(str2.toLowerCase(locale) + "-");
    }

    public static boolean isTranslateApiHost(String str) {
        return str != null && TRANSLATE_API_HOST.matcher(str).matches();
    }

    private static boolean isTranslateEnabled() {
        return d43.m4567(d43.f4112).f10928;
    }

    public static /* synthetic */ void lambda$applyBatch$8(Session session, String str) {
        if (!session.isCurrent() || session.reported || parseCount(str) <= 0) {
            return;
        }
        session.reported = true;
        report(session, true, null);
    }

    public static void lambda$finishRound$9(Session session, String str, WebView webView, boolean z, String str2) {
        if (session.isCurrent()) {
            boolean parseTranslated = parseTranslated(str2);
            if (str != null) {
                session.failed = true;
            }
            if (!isTranslateEnabled()) {
                end(session, webView);
                if (!z || session.reported) {
                    return;
                }
                session.reported = true;
                report(session, parseTranslated, null);
                return;
            }
            if (z) {
                if (!session.reported) {
                    session.reported = true;
                    LightningView lightningView = session.tab.get();
                    if (lightningView != null && str != null && !ERROR_PAGE.equals(str)) {
                        lightningView.setTranslationRequested(true);
                    }
                    if (!parseTranslated) {
                        if (lightningView != null) {
                            SESSIONS.remove(lightningView);
                        }
                        session.cancel();
                        rz0.m8940(webView, REVERT_JS, null);
                    }
                    if (str == null) {
                        str = parseTranslated ? null : ERROR_PAGE;
                    }
                    report(session, parseTranslated, str);
                    return;
                }
                if (str != null) {
                    LightningView lightningView2 = session.tab.get();
                    if (lightningView2 != null) {
                        lightningView2.setTranslationRequested(true);
                    }
                    report(session, parseTranslated, str);
                }
            }
            if (session.isBudgetSpent()) {
                rz0.m8940(webView, STOP_JS, null);
            } else if (session.updateRequested) {
                session.updateRequested = false;
                scheduleUpdate(session);
            }
        }
    }

    public static /* synthetic */ void lambda$getPageTranslationStatus$2(TranslationStatusCallback translationStatusCallback, String str) {
        JSONObject jSONObject;
        boolean z = false;
        String str2 = null;
        try {
            if (!TextUtils.isEmpty(str) && !"null".equalsIgnoreCase(str) && (z = (jSONObject = new JSONObject(str)).optBoolean("translated", false))) {
                str2 = normalizeLanguageTag(jSONObject.optString("language", null));
            }
        } catch (Throwable unused) {
        }
        translationStatusCallback.onStatus(z, str2);
    }

    public static /* synthetic */ void lambda$revertTranslation$0(LightningView lightningView, WebView webView, int i2, String str) {
        if (lightningView.getWebView() == webView && lightningView.getTranslationPageGeneration() == i2 && SESSIONS.get(lightningView) == null) {
            lightningView.getUIController().onTranslationStateChanged(lightningView, lightningView.getUrl(), false, null);
        }
    }

    public static /* synthetic */ void lambda$scheduleUpdate$10(Session session) {
        session.updateScheduled = false;
        if (!session.isCurrent() || session.roundRunning || session.isBudgetSpent()) {
            return;
        }
        startRound(session, false);
    }

    public static /* synthetic */ void lambda$startRound$3(String str, Session session, boolean z) {
        if (TextUtils.isEmpty(str)) {
            finishRound(session, z, ERROR_PAGE);
        } else {
            pageScript = str;
            collect(session, str, z);
        }
    }

    public static /* synthetic */ void lambda$startRound$4(Context context, Session session, boolean z) {
        p7.m8078().m8117(new c(rz0.m8955(context, SCRIPT_ASSET), session, z, 0));
    }

    public static /* synthetic */ void lambda$stop$1(LightningView lightningView, WebView webView, Session session, String str) {
        if (lightningView.getWebView() == webView && lightningView.getTranslationPageGeneration() == session.generation && SESSIONS.get(lightningView) == null) {
            report(session, parseTranslated(str), null);
        }
    }

    public static /* synthetic */ void lambda$translateBatch$6(Session session, boolean z, List list, int i2, long j) {
        translateBatch(session, z, list, i2 + 1, j);
    }

    public static String normalizeLanguageTag(String str) {
        String lowerCase = str == null ? "" : str.trim().replace('_', '-').toLowerCase(Locale.ROOT);
        if (lowerCase.isEmpty() || lowerCase.equals("null")) {
            return null;
        }
        String resolveLanguageCode = resolveLanguageCode(lowerCase);
        if (resolveLanguageCode == null) {
            String str2 = lowerCase.split("-")[0];
            if (str2.equals("zh")) {
                return (lowerCase.contains("-hant") || lowerCase.endsWith("-tw") || lowerCase.endsWith("-hk") || lowerCase.endsWith("-mo")) ? "zh-TW" : "zh-CN";
            }
            resolveLanguageCode = resolveLanguageCode(str2);
            if (resolveLanguageCode == null) {
                return lowerCase;
            }
        }
        return resolveLanguageCode;
    }

    public static void onContentChanged(LightningView lightningView) {
        Session session = SESSIONS.get(lightningView);
        if (session == null || !session.isCurrent() || session.isBudgetSpent()) {
            return;
        }
        if (!isTranslateEnabled()) {
            stop(lightningView);
        } else if (session.roundRunning) {
            session.updateRequested = true;
        } else {
            scheduleUpdate(session);
        }
    }

    private static int parseCount(String str) {
        if (str != null) {
            try {
                return (int) Double.parseDouble(str);
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    private static boolean parseTranslated(String str) {
        if (str == null) {
            return false;
        }
        try {
            return new JSONObject(str).optBoolean("translated", false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void post(Runnable runnable) {
        p7.m8078().m8117(runnable);
    }

    private static void report(Session session, boolean z, String str) {
        LightningView lightningView = session.tab.get();
        if (lightningView == null || lightningView.getWebView() == null) {
            return;
        }
        lightningView.getUIController().onTranslationStateChanged(lightningView, lightningView.getUrl(), z, str);
    }

    private static String resolveLanguageCode(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String findLanguageKey = findLanguageKey(str);
        if (findLanguageKey != null) {
            return findLanguageKey;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = "he";
        char c = 65535;
        switch (lowerCase.hashCode()) {
            case 3325:
                if (lowerCase.equals("he")) {
                    c = 0;
                    break;
                }
                break;
            case 3355:
                if (lowerCase.equals("id")) {
                    c = 1;
                    break;
                }
                break;
            case 3365:
                if (lowerCase.equals("in")) {
                    c = 2;
                    break;
                }
                break;
            case 3374:
                if (lowerCase.equals("iw")) {
                    c = 3;
                    break;
                }
                break;
            case 3391:
                if (lowerCase.equals("ji")) {
                    c = 4;
                    break;
                }
                break;
            case 3404:
                if (lowerCase.equals("jv")) {
                    c = 5;
                    break;
                }
                break;
            case 3508:
                if (lowerCase.equals("nb")) {
                    c = 6;
                    break;
                }
                break;
            case 3520:
                if (lowerCase.equals("nn")) {
                    c = 7;
                    break;
                }
                break;
            case 3856:
                if (lowerCase.equals("yi")) {
                    c = '\b';
                    break;
                }
                break;
            case 101385:
                if (lowerCase.equals("fil")) {
                    c = '\t';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                str2 = "iw";
                break;
            case 1:
                str2 = "in";
                break;
            case 2:
                str2 = "id";
                break;
            case 3:
                break;
            case 4:
                str2 = "yi";
                break;
            case 5:
                str2 = "jw";
                break;
            case 6:
            case 7:
                str2 = "no";
                break;
            case '\b':
                str2 = "ji";
                break;
            case '\t':
                str2 = "tl";
                break;
            default:
                return null;
        }
        return findLanguageKey(str2);
    }

    public static void revertTranslation(final LightningView lightningView) {
        final EWebView webView = lightningView.getWebView();
        cancel(lightningView);
        if (webView != null) {
            final int translationPageGeneration = lightningView.getTranslationPageGeneration();
            rz0.m8934(webView, REVERT_JS, new ValueCallback() { // from class: i.nt1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    PageTranslator.lambda$revertTranslation$0(LightningView.this, webView, translationPageGeneration, (String) obj);
                }
            });
        }
    }

    private static String sanitize(String str) {
        return str != null ? str.replaceAll("[^a-zA-Z0-9\\-]", "") : "";
    }

    private static void scheduleUpdate(Session session) {
        if (session.updateScheduled) {
            return;
        }
        session.updateScheduled = true;
        p7.m8078().m8118(new i(session, 2), Math.max(0L, (session.lastRoundEnd + 1000) - SystemClock.uptimeMillis()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0140, code lost:
    
        if (r3 != null) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0149, code lost:
    
        throw new java.io.IOException("translation failed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        throw r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static TranslateHtmlProtocol.Reply send(Session session, List<TranslateHtmlProtocol.Segment> list) {
        xm xmVar;
        w52 w52Var;
        IOException e;
        int mo8313;
        String requestBody = TranslateHtmlProtocol.requestBody(list, session.target);
        int i2 = 0;
        IOException iOException = null;
        while (true) {
            if (i2 < 2) {
                if (i2 > 0) {
                    SystemClock.sleep(1000L);
                }
                if (session.cancelled) {
                    break;
                }
                try {
                    z42 z42Var = new z42();
                    z42Var.f17139 = new URL("https://translate-pa.googleapis.com/v1/translateHtml");
                    z42Var.m10306("X-goog-api-key", "AIzaSyATBXajvzQLTDHEQbcpq0Ihe0vWDHmO520");
                    z42Var.m10306("CONNECT_TIMEOUT", CONNECT_TIMEOUT_MS);
                    z42Var.m10306("READ_TIMEOUT", READ_TIMEOUT_MS);
                    z42Var.m10309(i52.m6021(bk1.parse("application/json+protobuf"), requestBody));
                    xmVar = d43.m4589(session.useProxy).mo8060(z42Var.m10313());
                    try {
                        session.call.set(xmVar);
                    } catch (IOException e2) {
                        e = e2;
                        w52Var = null;
                    } catch (Throwable th) {
                        th = th;
                        w52Var = null;
                    }
                } catch (IOException e3) {
                    e = e3;
                    xmVar = null;
                    w52Var = null;
                } catch (Throwable th2) {
                    th = th2;
                    xmVar = null;
                    w52Var = null;
                }
                if (session.cancelled) {
                    AtomicReference<xm> atomicReference = session.call;
                    while (!atomicReference.compareAndSet(xmVar, null) && atomicReference.get() == xmVar) {
                    }
                    HashMap hashMap = d43.O;
                    return null;
                }
                w52Var = xmVar.execute();
                try {
                    try {
                        mo8313 = w52Var.mo8313();
                    } catch (Throwable th3) {
                        th = th3;
                        AtomicReference<xm> atomicReference2 = session.call;
                        while (!atomicReference2.compareAndSet(xmVar, null) && atomicReference2.get() == xmVar) {
                        }
                        d43.m4387(w52Var);
                        throw th;
                    }
                } catch (IOException e4) {
                    e = e4;
                    boolean z = session.cancelled;
                    AtomicReference<xm> atomicReference3 = session.call;
                    if (z) {
                        while (!atomicReference3.compareAndSet(xmVar, null) && atomicReference3.get() == xmVar) {
                        }
                        d43.m4387(w52Var);
                        return null;
                    }
                    while (!atomicReference3.compareAndSet(xmVar, null) && atomicReference3.get() == xmVar) {
                    }
                    d43.m4387(w52Var);
                    iOException = e;
                    i2++;
                }
                if (mo8313 == 200) {
                    TranslateHtmlProtocol.Reply parseReply = TranslateHtmlProtocol.parseReply(new String(w52Var.body().mo8332(), StandardCharsets.UTF_8), list.size());
                    AtomicReference<xm> atomicReference4 = session.call;
                    while (!atomicReference4.compareAndSet(xmVar, null) && atomicReference4.get() == xmVar) {
                    }
                    d43.m4387(w52Var);
                    return parseReply;
                }
                IOException iOException2 = new IOException("HTTP " + mo8313);
                if (mo8313 == 429 || mo8313 >= 500) {
                    AtomicReference<xm> atomicReference5 = session.call;
                    while (!atomicReference5.compareAndSet(xmVar, null) && atomicReference5.get() == xmVar) {
                    }
                    d43.m4387(w52Var);
                    iOException = iOException2;
                    i2++;
                } else {
                    AtomicReference<xm> atomicReference6 = session.call;
                    while (!atomicReference6.compareAndSet(xmVar, null) && atomicReference6.get() == xmVar) {
                    }
                    d43.m4387(w52Var);
                    iOException = iOException2;
                }
            } else {
                break;
            }
        }
    }

    public static int sendableBatches(List<List<TranslateHtmlProtocol.Segment>> list, long j) {
        int i2 = 0;
        long j2 = 0;
        while (i2 < list.size()) {
            j2 += TranslateHtmlProtocol.chars(list.get(i2));
            if (j2 > j) {
                break;
            }
            i2++;
        }
        return i2;
    }

    private static void startRound(Session session, boolean z) {
        session.roundRunning = true;
        String str = pageScript;
        if (str != null) {
            collect(session, str, z);
        } else {
            submit(session, z, new c(d43.f4112, session, z, 2));
        }
    }

    public static void stop(final LightningView lightningView) {
        final Session session = SESSIONS.get(lightningView);
        final EWebView webView = lightningView.getWebView();
        if (session == null || webView == null) {
            return;
        }
        end(session, webView);
        if (session.reported) {
            return;
        }
        session.reported = true;
        rz0.m8934(webView, STATUS_JS, new ValueCallback() { // from class: acr.browser.lightning.utils.d
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                PageTranslator.lambda$stop$1(LightningView.this, webView, session, (String) obj);
            }
        });
    }

    public static void submit(Session session, boolean z, Runnable runnable) {
        try {
            Worker.EXECUTOR.execute(runnable);
        } catch (RejectedExecutionException unused) {
            finishRound(session, z, ERROR_UNAVAILABLE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void translateBatch(final Session session, final boolean z, final List<List<TranslateHtmlProtocol.Segment>> list, final int i2, final long j) {
        String str;
        boolean z2 = true;
        boolean z3 = i2 > 0;
        try {
            str = null;
            if (i2 < list.size() && !session.cancelled && isTranslateEnabled() && session.spend(TranslateHtmlProtocol.chars(list.get(i2)))) {
                List<TranslateHtmlProtocol.Segment> list2 = list.get(i2);
                TranslateHtmlProtocol.Reply send = send(session, list2);
                if (send == null) {
                    return;
                }
                final String applyData = TranslateHtmlProtocol.applyData(list2, send);
                final String mainLanguage = (!z || z3) ? null : TranslateHtmlProtocol.mainLanguage(list2, send.languages);
                try {
                    post(new Runnable() { // from class: acr.browser.lightning.utils.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            PageTranslator.applyBatch(PageTranslator.Session.this, applyData, mainLanguage);
                        }
                    });
                    if (i2 + 1 < list.size() || j > 0) {
                        ThreadPoolExecutor threadPoolExecutor = Worker.EXECUTOR;
                        try {
                            Runnable runnable = new Runnable() { // from class: acr.browser.lightning.utils.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    PageTranslator.lambda$translateBatch$6(PageTranslator.Session.this, z, list, i2, j);
                                }
                            };
                            session = session;
                            z = z;
                            threadPoolExecutor.execute(runnable);
                            return;
                        } catch (IOException | RuntimeException unused) {
                            session = session;
                            z = z;
                            str = z2 ? ERROR_INCOMPLETE : ERROR_UNAVAILABLE;
                            if (session.cancelled) {
                            }
                        }
                    }
                } catch (IOException | RuntimeException unused2) {
                }
            } else if (i2 == list.size() && j > 0 && !session.cancelled && isTranslateEnabled()) {
                session.spend(j);
            }
        } catch (IOException | RuntimeException unused3) {
            z2 = z3;
        }
        if (session.cancelled) {
            post(new c(session, str, z));
        }
    }

    public static void translatePage(LightningView lightningView, String str) {
        EWebView webView = lightningView.getWebView();
        String sanitize = sanitize(str);
        if (webView == null || sanitize.isEmpty()) {
            return;
        }
        Map<LightningView, Session> map = SESSIONS;
        Session session = map.get(lightningView);
        if (session != null && session.isCurrent() && session.target.equals(sanitize) && !session.failed) {
            if (session.reported) {
                report(session, true, null);
            }
        } else {
            cancel(lightningView);
            int i2 = lastToken + 1;
            lastToken = i2;
            Session session2 = new Session(lightningView, webView, i2, sanitize, d43.m4567(webView.getContext()).f11258);
            map.put(lightningView, session2);
            startRound(session2, true);
        }
    }
}
