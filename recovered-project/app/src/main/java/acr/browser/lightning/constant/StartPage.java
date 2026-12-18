package acr.browser.lightning.constant;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.LightningView;
import android.app.Application;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.core.BannerInfo;
import com.turbr00t.idm.R;
import i.cz;
import i.d43;
import i.mz;
import i.om2;
import i.rz0;
import i.ud;
import i.xg0;
import i.zw1;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class StartPage extends xg0 {
    private static final String ADD_TILE_END = "</span></span></button>";
    private static final String ADD_TILE_START = "<button type=\"button\" id=\"addTileButton\" class=\"tile add-tile\" data-tile-type=\"add\"><svg xmlns=\"http://www.w3.org/2000/svg\" fill=\"none\" viewBox=\"0 0 24 24\" stroke=\"currentColor\"><path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M12 5v14M5 12h14\"/></svg><span class=\"tile-title\"><span class=\"tile-title-text\">";
    private static final String BODY_SEARCH = "\" alt=\"\"></div><div class=\"search-panel\"><div id=\"searchContainer\" class=\"search-container rounded-full border-gray-100\"><span class=\"search-leading\" aria-hidden=\"true\"><svg xmlns=\"http://www.w3.org/2000/svg\" fill=\"none\" viewBox=\"0 0 24 24\" stroke=\"currentColor\"><path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M21 21l-4.35-4.35m0 0A7.5 7.5 0 1 0 6.5 14.5a7.5 7.5 0 0 0 10.15 2.15z\"/></svg></span><button type=\"button\" id=\"pastedImageChip\" class=\"pasted-image-chip\" aria-label=\"";
    private static final String BODY_SEARCH_2 = "\" hidden><span class=\"pasted-image-glyph\" aria-hidden=\"true\"><svg xmlns=\"http://www.w3.org/2000/svg\" fill=\"none\" viewBox=\"0 0 24 24\" stroke=\"currentColor\"><path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M4 8a3 3 0 0 1 3-3h10a3 3 0 0 1 3 3v8a3 3 0 0 1-3 3H7a3 3 0 0 1-3-3V8zM8 15l2.6-2.6a1.4 1.4 0 0 1 2 0L16 16M14.5 10.5h.01\"/></svg></span><span class=\"pasted-image-clear\" aria-hidden=\"true\"></span></button><input type=\"search\" inputmode=\"search\" enterkeyhint=\"search\" autocomplete=\"off\" id=\"searchInput\" placeholder=\"";
    private static final String BODY_START = "<main class=\"search-wrapper has-tiles\">";
    private static final String CONTENT_END = "</section></main><script>";
    private static final String EDITOR_CANCEL_TO_SAVE = "</button><button type=\"submit\" class=\"primary\">";
    private static final String EDITOR_CROP_TO_ERROR = "</span><input id=\"circleTileIconCheckbox\" type=\"checkbox\" checked></label></div><p id=\"tileEditorError\" class=\"tile-editor-error\"></p><div class=\"tile-editor-actions\"><button type=\"button\" id=\"deleteTileButton\" class=\"danger\" hidden>";
    private static final String EDITOR_DELETE_TO_CANCEL = "</button><button type=\"button\" id=\"cancelTileButton\">";
    private static final String EDITOR_END = "</button></div></form></div>";
    private static final String EDITOR_ICON_TO_SELECT = "</span><div class=\"tile-editor-icon-line\"><div id=\"tileIconPreview\" class=\"tile-editor-icon-preview\"><img id=\"tileIconPreviewImage\" alt=\"\" hidden><span id=\"tileIconPreviewInitial\">?</span></div><div class=\"tile-editor-icon-buttons\"><button type=\"button\" id=\"selectTileIconButton\">";
    private static final String EDITOR_RESET_TO_CROP = "</button></div></div><label class=\"setting-row tile-editor-circle-option\"><span>";
    private static final String EDITOR_SELECT_TO_RESET = "</button><button type=\"button\" id=\"resetTileIconButton\" class=\"quiet\">";
    private static final String EDITOR_START = "<div id=\"tileEditor\" class=\"tile-editor\" hidden><form id=\"tileEditorForm\" class=\"tile-editor-card\"><label>";
    private static final String EDITOR_TITLE_TO_URL = "<input id=\"tileTitleInput\" type=\"text\" autocomplete=\"off\"></label><label>";
    private static final String EDITOR_URL_TO_ICON = "<input id=\"tileUrlInput\" type=\"text\" inputmode=\"url\" autocapitalize=\"none\" spellcheck=\"false\" autocomplete=\"off\"></label><div class=\"tile-editor-icon-row\"><span class=\"tile-editor-icon-label\">";
    private static final String END = "</script></body></html>";
    private static final String ENGINE_START = "<div class=\"engine-lockup\"><img class=\"engine-logo\" src=\"";
    public static final String FILENAME = "homepage.html";
    private static final String NEWS_SECTION = "<section id=\"newsFeedShell\" class=\"news-feed-shell\"><div id=\"newsFeed\" class=\"news-feed\"></div></section>";
    private static final String PART_2 = "</title><script>";
    private static final String PART_3_1 = "</script><style>";
    private static final String SEARCH_CONTROLS = "\" class=\"search-input\"><button type=\"button\" id=\"clearButton\" class=\"search-clear\" aria-label=\"";
    private static final String SEARCH_CONTROLS_2 = "\"><input id=\"imageUploadInput\" class=\"image-upload-input\" type=\"file\" accept=\"image/*\"><svg xmlns=\"http://www.w3.org/2000/svg\" fill=\"none\" viewBox=\"0 0 24 24\" stroke=\"currentColor\"><path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M4 8a3 3 0 0 1 3-3h1.2l1.2-1.6h5.2L15.8 5H17a3 3 0 0 1 3 3v8a3 3 0 0 1-3 3H7a3 3 0 0 1-3-3V8zM9 12a3 3 0 1 0 6 0 3 3 0 0 0-6 0z\"/></svg></label><label for=\"imageUploadInput\" id=\"searchButton\" class=\"search-button\" role=\"button\" tabindex=\"0\" aria-label=\"";
    private static final String SEARCH_CONTROLS_3 = "\"><svg xmlns=\"http://www.w3.org/2000/svg\" fill=\"none\" viewBox=\"0 0 24 24\" stroke=\"currentColor\"><path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M5 12h14M13 6l6 6-6 6\"/></svg></label></div><div id=\"imageUploadProgress\" class=\"image-upload-progress\" hidden aria-live=\"polite\"><div class=\"image-upload-progress-track\"><span id=\"imageUploadProgressBar\" class=\"image-upload-progress-bar\"></span></div><span id=\"imageUploadProgressText\" class=\"image-upload-progress-text\"></span></div><div id=\"startPageToast\" class=\"start-page-toast\" hidden aria-live=\"polite\"></div><div id=\"suggestions\" class=\"suggestions\"></div></div>";
    private static final String SEARCH_CONTROLS_CLEAR_TO_VOICE = "\"><svg xmlns=\"http://www.w3.org/2000/svg\" fill=\"none\" viewBox=\"0 0 24 24\" stroke=\"currentColor\"><path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2.4\" d=\"M5 5l14 14M19 5L5 19\"/></svg></button><button type=\"button\" id=\"voiceButton\" class=\"search-voice\" aria-label=\"";
    private static final String SEARCH_IMAGE_CONTROLS = "\"><svg xmlns=\"http://www.w3.org/2000/svg\" fill=\"none\" viewBox=\"0 0 24 24\" stroke=\"currentColor\"><path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M12 4a3 3 0 0 0-3 3v4a3 3 0 0 0 6 0V7a3 3 0 0 0-3-3zM5 10v1a7 7 0 0 0 14 0v-1M12 18v3M8 21h8\"/></svg></button><label id=\"imageButton\" class=\"search-image\" role=\"button\" tabindex=\"0\" aria-label=\"";
    private static final String SEARCH_STAGE_START = "<section class=\"search-stage\">";
    private static final String SETTINGS_BUTTON_END = "\"><svg xmlns=\"http://www.w3.org/2000/svg\" fill=\"currentColor\" viewBox=\"0 0 24 24\" aria-hidden=\"true\"><path d=\"M19.43 12.98c.04-.32.07-.65.07-.98s-.02-.66-.07-.98l2.11-1.65c.19-.15.24-.42.12-.64l-2-3.46c-.12-.22-.37-.31-.6-.22l-2.49 1c-.52-.4-1.08-.73-1.69-.98L14.5 2.42C14.47 2.18 14.25 2 14 2h-4c-.25 0-.46.18-.5.42L9.12 5.07c-.61.25-1.17.59-1.69.98l-2.49-1c-.23-.08-.48 0-.6.22l-2 3.46c-.13.22-.07.49.12.64l2.11 1.65c-.04.32-.08.65-.08.98s.03.66.08.98l-2.11 1.65c-.19.15-.24.42-.12.64l2 3.46c.12.22.37.31.6.22l2.49-1c.52.4 1.08.73 1.69.98l.38 2.65c.04.24.25.42.5.42h4c.25 0 .47-.18.5-.42l.38-2.65c.61-.25 1.17-.58 1.69-.98l2.49 1c.23.08.48 0 .6-.22l2-3.46c.12-.22.07-.49-.12-.64l-2.11-1.65zM12 15.5A3.5 3.5 0 1 1 12 8a3.5 3.5 0 0 1 0 7.5z\"/></svg></button>";
    private static final String SETTINGS_BUTTON_START = "<button type=\"button\" id=\"settingsButton\" class=\"start-settings\" aria-label=\"";
    private static final String SETTINGS_PANEL = "<div id=\"settingsBackdrop\" class=\"settings-backdrop\" hidden><div id=\"settingsPopover\" class=\"settings-modal\" role=\"dialog\" aria-modal=\"true\"></div></div>";
    private static final String START = "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, interactive-widget=resizes-content\"><title>";
    private static final String STYLE = "*,::after,::before,::backdrop,::file-selector-button{box-sizing:border-box;margin:0;padding:0;border:0 solid}html{height:100%;line-height:1.5;overflow-x:hidden}body.start-page{position:relative;--start-top-space:64px;min-height:100%;min-height:100vh;margin:0;padding:0;overflow-x:hidden;background:#fff;background:var(--page-bg,#fff);color:var(--text,#1c1b1b);font-family:system-ui,-apple-system,BlinkMacSystemFont,\"Segoe UI\",sans-serif;line-height:inherit;-webkit-text-size-adjust:100%;-webkit-tap-highlight-color:transparent}html.start-page-scroll-locked,body.start-page.settings-scroll-locked,body.start-page.search-focused{overflow:hidden}body.start-page.search-focused{height:100%;height:100vh}button,input,optgroup,select,textarea{font:inherit;letter-spacing:inherit;color:inherit;background-color:transparent;opacity:1}button,[type=button],[type=reset],[type=submit]{-webkit-appearance:button;appearance:button}img,svg{display:block;vertical-align:middle}img{max-width:100%;height:auto}.search-wrapper{position:relative;width:100%;min-height:100%;min-height:100vh;margin:0 auto;padding:var(--start-top-space) 22px 34px;display:flex;justify-content:flex-start}.start-page.search-focused .search-wrapper{height:100%;height:100vh;min-height:0}.search-stage{position:relative;width:min(100%,640px);margin:0 auto;display:flex;flex:0 0 auto;flex-direction:column;align-items:center}.engine-lockup{height:76px;margin:0 0 20px;display:flex;flex:0 0 auto;align-items:center;justify-content:center}.engine-logo{display:block;max-width:min(190px,62vw);max-height:58px;object-fit:contain;filter:saturate(.9)}.search-panel{position:relative;width:100%;z-index:4;flex:0 0 auto;min-height:54px;border-radius:28px}.search-panel.has-suggestions{z-index:24;overflow:visible}.search-container{display:flex;align-items:center;gap:0;width:100%;height:54px;padding:5px 6px 5px 12px;background:var(--surface);border:1px solid var(--border);border-radius:999px;box-shadow:0 18px 42px rgba(0,0,0,.075),0 2px 8px rgba(0,0,0,.04);transition:border-color .16s ease,box-shadow .16s ease,background .16s ease}.search-container:focus-within{border-color:rgba(var(--accent-rgb),.58);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.12),0 18px 46px rgba(0,0,0,.09)}.search-panel.has-suggestions .search-container,.search-container.rounded-t-3xl{border-color:rgba(var(--accent-rgb),.42);border-bottom-color:var(--border);border-radius:28px 28px 0 0;background:var(--surface);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.08),0 18px 42px rgba(0,0,0,.075)}.search-container.border-gray-300{border-color:rgba(var(--accent-rgb),.58)}.search-leading{width:34px;height:34px;flex:0 0 34px;color:var(--icon);opacity:.82;margin:0;display:grid;place-items:center}.search-leading svg{display:block;width:20px;height:20px}.pasted-image-chip[hidden]{display:none}.pasted-image-chip{position:relative;width:34px;height:34px;flex:0 0 34px;margin:0 7px 0 0;padding:0;border:0;border-radius:12px;background:var(--surface-high);box-shadow:inset 0 0 0 1px var(--border);overflow:hidden;display:grid;place-items:center;-webkit-tap-highlight-color:transparent}.pasted-image-glyph{width:100%;height:100%;display:grid;place-items:center;color:var(--icon);background:linear-gradient(135deg,rgba(var(--accent-rgb),.13),transparent)}.pasted-image-glyph svg{width:21px;height:21px;display:block}.pasted-image-clear{position:absolute;right:2px;top:2px;width:16px;height:16px;border-radius:999px;background:rgba(24,24,24,.72);box-shadow:0 1px 4px rgba(0,0,0,.18)}.pasted-image-clear:before,.pasted-image-clear:after{content:\"\";position:absolute;left:4px;top:7px;width:8px;height:1.6px;border-radius:999px;background:#fff}.pasted-image-clear:before{transform:rotate(45deg)}.pasted-image-clear:after{transform:rotate(-45deg)}#searchInput{height:100%;min-width:0;flex:1;border:0;outline:0;background:transparent;color:var(--text);font-size:16px;font-weight:500;line-height:normal;padding:0 4px}#searchInput::placeholder{color:var(--muted);font-weight:440}.search-container.has-image #searchInput::placeholder{color:transparent}#searchInput::-webkit-search-cancel-button{-webkit-appearance:none;appearance:none;display:none}.search-button,.search-clear,.search-voice,.search-image{width:42px;height:42px;flex:0 0 42px;border:0;border-radius:999px;display:grid;place-items:center;background:transparent;color:var(--icon);-webkit-tap-highlight-color:transparent;transition:background .14s ease,transform .14s ease,color .14s ease}.search-image{position:relative;overflow:hidden;cursor:pointer}.image-upload-input{position:absolute;inset:0;width:100%;height:100%;margin:0;padding:0;border:0;opacity:0;z-index:2;cursor:pointer}.image-upload-input:disabled{display:none}.search-clear{display:none}.search-container.has-text .search-clear{display:grid}.search-button{margin-left:11px;background:var(--accent);color:var(--on-accent);box-shadow:0 8px 18px rgba(var(--accent-rgb),.18)}.search-button:active,.search-clear:active,.search-voice:active,.search-image:active{transform:scale(.96);background:var(--hover-bg)}.search-button:active{background:var(--accent)}.search-button svg,.search-clear svg,.search-voice svg,.search-image svg{width:20px;height:20px}.search-clear path{stroke-width:2.35}.image-upload-progress[hidden]{display:none}.image-upload-progress{width:calc(100% - 18px);margin:9px auto 0;display:flex;align-items:center;gap:10px;color:var(--muted);font-size:12px;font-weight:650;line-height:1;letter-spacing:0}.image-upload-progress-track{position:relative;height:4px;min-width:0;flex:1;border-radius:999px;background:rgba(var(--accent-rgb),.13);overflow:hidden}.image-upload-progress-bar{position:absolute;inset:0 auto 0 0;width:0;border-radius:999px;background:var(--accent);transition:width .16s ease}.image-upload-progress:not(.is-determinate) .image-upload-progress-bar{width:42%;animation:image-upload-slide 1s ease-in-out infinite}.image-upload-progress-text{max-width:46%;overflow:hidden;text-overflow:ellipsis;white-space:nowrap}@keyframes image-upload-slide{0%{transform:translateX(-130%)}100%{transform:translateX(260%)}}.start-page-toast[hidden]{display:none}.start-page-toast{position:absolute;left:12px;right:12px;top:calc(100% + 8px);z-index:12;min-height:36px;padding:9px 12px;border-radius:14px;background:#b3261e;color:#fff;box-shadow:0 12px 32px rgba(0,0,0,.18);font-size:12.5px;font-weight:650;line-height:1.3;text-align:left;overflow:hidden;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;pointer-events:none}.suggestions{position:absolute;left:0;right:0;top:54px;width:100%;max-height:var(--suggestions-max-height,216px);display:none;margin:0;z-index:1;background:var(--surface);border:1px solid rgba(var(--accent-rgb),.42);border-top:0;border-radius:0 0 28px 28px;overflow-y:auto;overscroll-behavior:contain;-webkit-overflow-scrolling:touch;box-shadow:0 20px 42px rgba(0,0,0,.10)}.search-panel.has-suggestions .suggestions{display:block}.suggestions .suggestion-item{min-height:42px;display:flex;align-items:center;gap:10px;padding:8px 18px;cursor:pointer;color:var(--text);font-size:14px;font-weight:500;line-height:1.25;text-align:left;overflow-wrap:anywhere;border:0}.suggestions .suggestion-item:not(:last-child){border-bottom:1px solid var(--border)}.suggestion-icon{position:relative;width:17px;height:17px;flex:0 0 17px;color:var(--icon);opacity:.78}.suggestion-icon:before{content:\"\";position:absolute;left:2px;top:2px;width:10px;height:10px;border:1.6px solid currentColor;border-radius:50%}.suggestion-icon:after{content:\"\";position:absolute;left:11px;top:12px;width:7px;height:1.6px;border-radius:999px;background:currentColor;transform:rotate(45deg);transform-origin:left center}.suggestion-text{min-width:0;flex:1}.suggestions strong{color:var(--text);font-weight:720}.suggestions .suggestion-item:hover,.suggestions .suggestion-item:focus{background:var(--hover-bg);outline:0}.tile-grid-shell{width:100%;margin-top:22px;flex:0 0 auto}.tile-grid{width:100%;display:grid;grid-template-columns:repeat(4,minmax(0,1fr));grid-auto-rows:auto;gap:12px;align-items:stretch}.tile{appearance:none;-webkit-appearance:none;position:relative;min-height:96px;height:auto;align-self:stretch;padding:10px 7px;border:1px solid rgba(127,118,103,.15);border-radius:14px;background:var(--surface-high);box-shadow:0 8px 20px rgba(0,0,0,.04);display:flex;flex-direction:column;align-items:center;justify-content:center;gap:7px;text-align:center;cursor:pointer;user-select:none;-webkit-user-select:none;touch-action:manipulation;-webkit-tap-highlight-color:transparent;overflow:hidden;color:var(--text)}.tile:active{transform:translateY(1px) scale(.99);background:var(--hover-bg)}.tile-icon{width:38px;height:38px;margin:0;display:grid;place-items:center;flex:0 0 auto}.tile img{max-width:30px;max-height:30px;object-fit:contain;opacity:.94;filter:saturate(.96)}.tile img.custom-tile-image{display:block;width:38px;height:38px;max-width:none;max-height:none;margin:0;padding:0;object-fit:cover;object-position:center;align-self:center;justify-self:center}.tile span.tile-title{width:100%;min-height:1.18em;color:var(--text);font-size:11.8px;font-weight:630;line-height:1.18;display:flex;align-items:flex-start;justify-content:center;text-align:center}.tile-title-text{display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;width:100%;max-height:2.36em;overflow:hidden;text-overflow:ellipsis}.custom-initial{width:100%;height:100%;border-radius:999px;background:var(--tile-icon-bg);display:grid;place-items:center;font-size:16px;font-weight:760;color:var(--tile-icon-fg);text-transform:uppercase}.add-tile{border-style:dashed;border-color:rgba(127,118,103,.34);background:var(--surface-high);color:var(--muted);font-size:11.8px;font-weight:650}.add-tile>svg{width:38px;height:38px;padding:8px;color:var(--accent);opacity:.86;flex:0 0 auto;box-sizing:border-box}.tile-editing .custom-tile{outline:2px solid rgba(var(--accent-rgb),.22);outline-offset:-2px}.tile-editing .custom-tile:before{content:\"\";position:absolute;inset:0;background:rgba(var(--accent-rgb),.035);pointer-events:none}.custom-tile.active-tile{box-shadow:0 0 0 2px rgba(var(--accent-rgb),.34),0 10px 24px rgba(0,0,0,.075)}.tile-delete,.tile-edit{position:absolute;top:6px;width:28px;height:28px;border:0;border-radius:999px;background:rgba(var(--accent-rgb),.13);color:var(--accent);display:none;place-items:center;z-index:2}.tile-delete{right:6px}.tile-edit{left:6px}.tile-delete svg,.tile-edit svg{width:16px;height:16px}.tile-editing .custom-tile .tile-delete,.tile-editing .custom-tile .tile-edit{display:grid}.tile-editor[hidden]{display:none}.tile-editor{position:fixed;inset:0;z-index:40;display:grid;place-items:center;padding:22px;background:rgba(0,0,0,.28);backdrop-filter:blur(12px);-webkit-backdrop-filter:blur(12px)}.tile-editor-card{width:min(100%,390px);border-radius:20px;background:var(--surface);border:1px solid var(--border);box-shadow:0 24px 70px rgba(0,0,0,.22);padding:18px}.tile-editor-card label{display:block;margin:0 0 12px;color:var(--muted);font-size:12px;font-weight:680;line-height:1.2}.tile-editor-card input[type=text]{display:block;width:100%;height:44px;margin-top:6px;padding:0 13px;border-radius:12px;border:1px solid var(--border);outline:0;background:var(--surface-high);color:var(--text);font-size:14px}.tile-editor-card input[type=text]:focus{border-color:rgba(var(--accent-rgb),.58);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.10)}.tile-editor-icon-row{display:flex;flex-direction:column;gap:8px;margin:2px 0 14px}.tile-editor-card label.tile-editor-circle-option{min-height:32px;margin:0;padding:0;display:flex;align-items:center;justify-content:space-between;gap:14px;color:var(--text);font-size:13px;font-weight:650}.tile-editor-icon-line{display:flex;align-items:center;gap:12px;min-height:44px}.tile-editor-icon-preview{width:44px;height:44px;flex:0 0 44px;display:grid;place-items:center;color:var(--accent)}.tile-editor-icon-preview img{display:block;width:44px;height:44px;margin:0;padding:0;object-fit:cover;object-position:center;align-self:center;justify-self:center}.tile-editor-icon-preview img[hidden],.tile-editor-icon-preview span[hidden]{display:none}.tile-editor-icon-preview span{width:38px;height:38px;border-radius:999px;background:var(--tile-icon-bg);display:grid;place-items:center;color:var(--tile-icon-fg);font-size:16px;font-weight:760;text-transform:uppercase}.tile-editor-icon-label{color:var(--muted);font-size:12px;font-weight:680;line-height:1.1;white-space:nowrap}.tile-editor-icon-buttons{display:flex;align-items:center;gap:8px;flex-wrap:wrap}.tile-editor-icon-buttons button{min-height:34px;padding:0 11px;border:0;border-radius:11px;background:var(--surface-high);color:var(--text);font-size:12.5px;font-weight:680}.tile-editor-icon-buttons button:active{background:var(--hover-bg)}.tile-editor-icon-buttons .quiet{background:transparent;color:var(--muted)}.tile-editor-error{min-height:18px;margin:2px 0 10px;color:#ba1a1a;font-size:12px;font-weight:560}.tile-editor-actions{display:flex;gap:8px;justify-content:flex-end}.tile-editor-actions button{min-height:38px;padding:0 13px;border:0;border-radius:12px;background:var(--surface-high);color:var(--text);font-size:13px;font-weight:680}.tile-editor-actions .primary{background:var(--accent);color:var(--on-accent)}.tile-editor-actions .danger{color:#ba1a1a;background:transparent}.tile-editor-actions .danger[hidden]{display:none}.start-settings{position:absolute;top:12px;right:16px;z-index:30;width:42px;height:42px;border:0;border-radius:0;background:transparent;color:var(--icon);display:grid;place-items:center;box-shadow:none;opacity:.82;-webkit-tap-highlight-color:transparent}.start-settings:active{opacity:1;transform:scale(.96)}.start-settings svg{width:22px;height:22px}.settings-backdrop[hidden]{display:none}.settings-backdrop{position:fixed;inset:0;z-index:35;display:grid;place-items:center;padding:14px;overflow:hidden;background:rgba(4,7,12,.36);backdrop-filter:blur(10px);-webkit-backdrop-filter:blur(10px);overscroll-behavior:contain}.settings-modal{width:min(380px,calc(100vw - 28px));max-height:min(calc(100vh - 72px),650px);overflow:auto;overscroll-behavior:contain;padding:16px 16px 18px;border:1px solid var(--border);border-radius:18px;background:var(--surface);box-shadow:0 24px 74px rgba(0,0,0,.20);text-align:left}.settings-header{display:flex;align-items:center;justify-content:space-between;gap:12px;margin-bottom:9px}.settings-title{margin:0;color:var(--text);font-size:14px;font-weight:760}.settings-close{width:34px;height:34px;border:0;border-radius:999px;background:transparent;color:var(--icon);display:grid;place-items:center}.settings-close svg{width:18px;height:18px}.settings-close:active,.settings-close:hover{background:var(--hover-bg)}.setting-row{min-height:38px;padding:2px 0;display:flex;align-items:center;justify-content:space-between;gap:14px;color:var(--text);font-size:13px;font-weight:650}.setting-row+.setting-row{border-top:1px solid var(--border)}.setting-row input{width:18px;height:18px;accent-color:var(--accent)}.provider-row,.locale-row{display:block;margin-top:13px}.provider-row label,.locale-label{display:block;margin:0 0 8px;color:var(--muted);font-size:12px;font-weight:680}.provider-options{display:grid;grid-template-columns:1fr 1fr;gap:8px}.provider-options button{min-height:38px;border:1px solid var(--border);border-radius:999px;background:var(--surface-high);color:var(--text);font-size:12px;font-weight:700}.provider-options button.active{background:rgba(var(--accent-rgb),.12);border-color:rgba(var(--accent-rgb),.34);color:var(--accent)}.setting-choice{width:100%;min-height:40px;padding:0 10px 0 12px;border:1px solid var(--border);border-radius:12px;background:var(--surface-high);color:var(--text);font-size:12.5px;font-weight:640;outline:0;display:flex;align-items:center;justify-content:space-between;gap:10px;text-align:left}.setting-choice-text{min-width:0;overflow:hidden;text-overflow:ellipsis;white-space:nowrap}.setting-choice svg{width:18px;height:18px;flex:0 0 18px;color:var(--icon)}.setting-choice:focus,.setting-choice:active{border-color:rgba(var(--accent-rgb),.48);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.10)}.option-picker-backdrop[hidden]{display:none}.option-picker-backdrop{position:fixed;inset:0;z-index:50;display:grid;place-items:center;padding:14px;overflow:hidden;background:rgba(4,7,12,.40);backdrop-filter:blur(10px);-webkit-backdrop-filter:blur(10px);overscroll-behavior:contain}.option-picker-modal{width:min(380px,calc(100vw - 28px));max-height:min(calc(100vh - 72px),650px);display:flex;flex-direction:column;overflow:hidden;overscroll-behavior:contain;border:1px solid var(--border);border-radius:18px;background:var(--surface);box-shadow:0 24px 74px rgba(0,0,0,.22);text-align:left}.option-picker-header{display:flex;align-items:center;justify-content:space-between;gap:12px;padding:14px 14px 8px}.option-picker-title{margin:0;color:var(--text);font-size:14px;font-weight:760}.option-picker-close{width:34px;height:34px;border:0;border-radius:999px;background:transparent;color:var(--icon);display:grid;place-items:center}.option-picker-close svg{width:18px;height:18px}.option-picker-close:active,.option-picker-close:hover{background:var(--hover-bg)}.option-picker-search[hidden]{display:none}.option-picker-search{display:block;width:calc(100% - 28px);height:44px;min-height:44px;margin:0 14px 10px;padding:0 14px;border:1px solid var(--border);border-radius:14px;background:var(--surface-high);color:var(--text);font-size:15px;line-height:44px;outline:0;-webkit-appearance:none;appearance:none}.option-picker-search:focus{border-color:rgba(var(--accent-rgb),.48);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.10)}.option-picker-list{overflow:auto;padding:2px 8px 10px}.option-picker-item{width:100%;min-height:38px;padding:0 12px;border:0;border-radius:10px;background:transparent;color:var(--text);display:flex;align-items:center;justify-content:space-between;gap:10px;text-align:left;font-size:13px;font-weight:620}.option-picker-item>span:first-child{min-width:0;overflow:hidden;text-overflow:ellipsis;white-space:nowrap}.option-picker-item.active{background:rgba(var(--accent-rgb),.11);color:var(--accent)}.option-picker-item:active,.option-picker-item:hover{background:var(--hover-bg)}.option-picker-item.active:active,.option-picker-item.active:hover{background:rgba(var(--accent-rgb),.15)}.option-picker-check{width:18px;height:18px;flex:0 0 18px}.option-picker-check svg{width:18px;height:18px}.option-picker-empty{padding:18px 10px;color:var(--muted);font-size:13px;text-align:center}.start-page.hide-voice #voiceButton,.start-page.hide-image #imageButton,.start-page.hide-tiles .custom-tile,.start-page.hide-tiles .add-tile,.start-page:not(.show-news) .news-feed-shell{display:none}.news-feed-shell{position:relative;width:100%;max-width:100%;margin-top:18px;overflow:hidden}.news-feed{width:100%;max-width:100%;display:flex;flex-direction:column;gap:0;border:1px solid var(--border);border-radius:18px;background:var(--surface);box-shadow:0 8px 24px rgba(0,0,0,.035);overflow:hidden}.news-status{padding:16px 12px;color:var(--muted);font-size:13px;font-weight:560;text-align:center}.news-status button{min-height:34px;margin-top:10px;padding:0 13px;border:1px solid var(--border);border-radius:999px;background:var(--surface-high);color:var(--text);font-size:12px;font-weight:700}.news-status button:active,.news-status button:hover{background:var(--hover-bg)}.news-loading-card{min-height:142px;padding:22px 16px;display:flex;flex-direction:column;align-items:center;justify-content:center;gap:12px;color:var(--muted);font-size:13px;font-weight:650;text-align:center}.news-loading-spinner{width:34px;height:34px;border-radius:999px;border:3px solid rgba(var(--accent-rgb),.16);border-top-color:var(--accent);animation:news-spin .8s linear infinite}@keyframes news-spin{to{transform:rotate(360deg)}}.news-card{position:relative;min-width:0;width:100%;max-width:100%;padding:20px 20px 14px;border:0;border-top:1px solid var(--border);border-radius:0;background:var(--surface);box-shadow:none;text-align:left;display:flex;flex-direction:column;gap:0;overflow:hidden}.news-card:first-child{border-top:0}.news-card-body{min-width:0;max-width:100%;overflow:hidden}.news-card-title{margin:0;color:var(--text);font-size:21px;font-weight:520;letter-spacing:0;line-height:1.18;display:-webkit-box;-webkit-line-clamp:4;-webkit-box-orient:vertical;overflow:hidden}.news-card-meta{min-width:0;margin:0;color:var(--muted);font-size:13px;font-weight:520;line-height:1.25;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.news-card-summary{margin:8px 0 0;color:var(--muted);font-size:13px;line-height:1.35;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;overflow:hidden}.news-card-summary ol,.news-card-summary ul{margin:0;padding:0;list-style:none}.news-card-summary li{margin:0;overflow:hidden;text-overflow:ellipsis}.news-card-summary a{color:inherit;text-decoration:none;font-weight:650}.news-card-summary strong,.news-card-summary b{font-weight:650;color:var(--text)}.news-card-thumb{width:100%;height:auto;aspect-ratio:16/9;margin:0 0 16px;border-radius:16px;object-fit:cover;background:var(--surface-high);display:block}.news-card.small-image{display:grid;grid-template-columns:minmax(0,1fr) 112px;grid-template-areas:\"body thumb\" \"footer footer\";column-gap:14px;align-items:start}.news-card.small-image .news-card-thumb{grid-area:thumb;width:112px;height:84px;aspect-ratio:auto;margin:0;border-radius:12px}.news-card.small-image .news-card-body{grid-area:body}.news-card.small-image .news-card-footer{grid-area:footer}.news-card.small-image .news-card-title{font-size:18px;-webkit-line-clamp:4}.news-card.small-image .news-card-summary{display:none}.news-card-footer{display:flex;align-items:center;gap:12px;min-height:24px;margin-top:12px}.news-card-actions{margin-left:auto;margin-right:-16px;height:24px;overflow:visible;display:flex;align-items:center;gap:0;flex:0 0 auto}.news-share-button,.news-menu-button{width:40px;height:40px;border:0;border-radius:999px;background:transparent;color:var(--icon);display:grid;place-items:center;-webkit-tap-highlight-color:transparent}.news-share-button:active,.news-menu-button:active{background:var(--hover-bg);transform:scale(.96)}.news-share-button svg,.news-menu-button svg{width:24px;height:24px}.news-sentinel{width:100%;height:1px;min-height:1px}.news-sentinel-loading{height:auto;min-height:68px;display:flex;align-items:center;justify-content:center;padding:16px;color:var(--muted)}.news-sentinel-loading .news-loading-spinner{width:24px;height:24px;border-width:2.5px}.settings-modal,.option-picker-modal{--border:rgba(127,118,103,.15)}.provider-options button.active{border-color:rgba(var(--accent-rgb),.22)}.setting-row input{-webkit-appearance:none;appearance:none;position:relative;flex:0 0 18px;margin:0;padding:0;border:1px solid transparent;border-radius:5px;background:var(--surface-high);display:grid;place-items:center}.setting-row input:before{content:\"\";position:absolute;inset:-1px;border:1px solid var(--on-accent);border-radius:5px;filter:brightness(0) invert(.5);pointer-events:none}.setting-row input:checked{background:var(--accent);border-color:var(--accent)}.setting-row input:checked:before{border-color:transparent}.setting-row input:checked:after{content:\"\";width:5px;height:9px;margin-top:-2px;border:solid var(--on-accent);border-width:0 2px 2px 0;transform:rotate(45deg);filter:brightness(0) invert(1)}.setting-row input:focus-visible{outline:0}.setting-row input:focus-visible:before{box-shadow:0 0 0 2px var(--on-accent)}@media(min-height:700px){body.start-page{--start-top-space:13vh}}@media(max-width:520px){body.start-page{--start-top-space:58px}.search-wrapper{padding:var(--start-top-space) 18px 28px}.engine-lockup{height:70px;margin-bottom:18px}.search-container{height:54px;padding-left:10px}.search-leading{width:32px;height:32px;flex-basis:32px}.tile-grid{gap:10px}.tile{min-height:92px;padding:9px 6px;border-radius:14px}.tile-icon{width:36px;height:36px}.tile img{max-width:28px;max-height:28px}.tile img.custom-tile-image{width:36px;height:36px}.tile span.tile-title{font-size:11.2px}.add-tile>svg{width:36px;height:36px;padding:7px}.news-card{padding:18px 18px 13px}.news-card-title{font-size:20px}.news-card-thumb{border-radius:15px}.news-card.small-image{grid-template-columns:minmax(0,1fr) 106px;column-gap:12px}.news-card.small-image .news-card-thumb{width:106px;height:80px;border-radius:12px}.news-card.small-image .news-card-title{font-size:17px}}@media(max-width:380px){body.start-page{--start-top-space:54px}.search-wrapper{padding:var(--start-top-space) 14px 26px}.tile-grid{gap:8px}.tile{min-height:88px}.tile-icon{width:34px;height:34px}.tile img.custom-tile-image{width:34px;height:34px}.tile span.tile-title{font-size:10.8px}.add-tile>svg{width:34px;height:34px;padding:6px}.search-container{height:52px;padding-left:8px}.search-leading{width:30px;height:30px;flex-basis:30px}.pasted-image-chip{width:32px;height:32px;flex-basis:32px;margin-right:4px}.search-button,.search-clear,.search-voice,.search-image{width:40px;height:40px;flex-basis:40px}.search-button{margin-left:10px}.news-card{padding:16px 16px 12px}.news-card-title{font-size:18px}.news-card.small-image{grid-template-columns:minmax(0,1fr) 92px;column-gap:10px}.news-card.small-image .news-card-thumb{width:92px;height:69px;border-radius:11px}.news-card.small-image .news-card-title{font-size:16px}.news-card-footer{gap:8px}}@media(max-height:520px){.start-page.search-focused .search-wrapper{padding-bottom:16px}.start-page.search-focused .engine-lockup{height:48px;margin-bottom:10px}.start-page.search-focused .engine-logo{max-width:min(150px,54vw);max-height:42px}.start-page.search-focused .tile-grid-shell{margin-top:12px}.start-page.search-focused .tile-grid{gap:8px}.start-page.search-focused .tile{min-height:74px;padding:7px 5px;gap:5px}.start-page.search-focused .tile-icon{width:30px;height:30px}.start-page.search-focused .tile img{max-width:24px;max-height:24px}.start-page.search-focused .tile img.custom-tile-image{width:30px;height:30px;max-width:none;max-height:none;margin:0;padding:0;object-fit:cover;object-position:center}.start-page.search-focused .tile span.tile-title{font-size:10.4px}.start-page.search-focused .suggestions{max-height:var(--suggestions-max-height,142px)}}@media(max-height:430px){.start-page.search-focused .engine-lockup{height:40px;margin-bottom:8px}.start-page.search-focused .engine-logo{max-height:34px}.start-page.search-focused .tile{min-height:66px}.start-page.search-focused .tile-icon{width:26px;height:26px}.start-page.search-focused .tile img.custom-tile-image{width:26px;height:26px}.start-page.search-focused .tile span.tile-title{font-size:10px}.start-page.search-focused .suggestions{max-height:var(--suggestions-max-height,104px)}}</style></head><body class=\"start-page\">";
    private static final String TILE_CONTAINER_END = "</div></section>";
    private static final String TILE_CONTAINER_START = "<section class=\"tile-grid-shell\"><div id=\"tileGrid\" class=\"tile-grid\">";
    private static final String TILE_END = "</span></span></div>";
    private static final String TILE_START_PART_1 = "<div class=\"tile banner-tile\" data-tile-type=\"banner\" data-label=\"";
    private static final String TILE_START_PART_2 = "\"><div class=\"tile-icon\"><img src=\"";
    private static final String TILE_START_PART_3 = "\" alt=\"\"></div><span class=\"tile-title\"><span class=\"tile-title-text\">";
    private final String mAddShortcut;
    private final Application mApp;
    private final String mClearLabel;
    private final String mCropToCircle;
    private final String mIconLabel;
    private final String mImageSearch;
    private final boolean mIncognito;
    private Context mLabelsContext;
    private final boolean mReload;
    private final String mResetIcon;
    private final String mSearchLabel;
    private final String mSelectIcon;
    private final String mShortcutTitle;
    private final String mShortcutUrl;
    private final String mStartPageSettings;
    private String mStartpageUrl;
    private final WeakReference<LightningView> mTabReference;
    private final String mTitle;
    private final String mVoiceSearch;
    private final String searchHint;

    public StartPage(LightningView lightningView, Application application, boolean z) {
        BrowserApp.getAppComponent().inject(this);
        this.mTitle = lightningView.getAppActivity().getString(R.string.home);
        this.searchHint = lightningView.getAppActivity().getString(R.string.homepage_query_hint);
        this.mAddShortcut = lightningView.getAppActivity().getString(R.string.start_page_add_shortcut);
        this.mShortcutTitle = lightningView.getAppActivity().getString(R.string.start_page_shortcut_title);
        this.mShortcutUrl = lightningView.getAppActivity().getString(R.string.start_page_shortcut_url);
        this.mIconLabel = lightningView.getAppActivity().getString(R.string.icon);
        this.mSelectIcon = lightningView.getAppActivity().getString(R.string.select_icon);
        this.mResetIcon = lightningView.getAppActivity().getString(R.string.reset);
        this.mCropToCircle = lightningView.getAppActivity().getString(R.string.start_page_crop_to_circle);
        this.mVoiceSearch = lightningView.getAppActivity().getString(R.string.start_page_voice_search);
        this.mImageSearch = lightningView.getAppActivity().getString(R.string.search_by_image);
        this.mClearLabel = lightningView.getAppActivity().getString(R.string.clear);
        this.mSearchLabel = lightningView.getAppActivity().getString(R.string.search_hint);
        this.mStartPageSettings = lightningView.getAppActivity().getString(R.string.start_page_settings);
        this.mApp = application;
        this.mReload = z;
        this.mIncognito = lightningView.isIncognito();
        this.mTabReference = new WeakReference<>(lightningView);
    }

    private static void appendBannerTitleHtml(StringBuilder sb, String str) {
        if (str != null) {
            sb.append(str);
        }
    }

    private static void appendEscaped(StringBuilder sb, String str) {
        String str2;
        if (str != null) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i2);
                if (charAt == '\"') {
                    str2 = "&quot;";
                } else if (charAt == '<') {
                    str2 = "&lt;";
                } else if (charAt == '>') {
                    str2 = "&gt;";
                } else if (charAt == '&') {
                    str2 = "&amp;";
                } else if (charAt != '\'') {
                    sb.append(charAt);
                } else {
                    str2 = "&#39;";
                }
                sb.append(str2);
            }
        }
    }

    private String getHomepage() {
        ArrayList<BannerInfo> arrayList;
        FileWriter fileWriter;
        IOException e;
        String sb;
        this.mLabelsContext = IDMContextWrapper.wrapWithAppLanguage(this.mApp);
        try {
            rz0.m9037();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (BannerInfo bannerInfo : rz0.f13237.values()) {
                if (bannerInfo.isTileAd() && bannerInfo.shouldShowBasedOnTime()) {
                    String m4429 = d43.m4429(bannerInfo.getActionText());
                    List list = (List) linkedHashMap.get(m4429);
                    if (list == null) {
                        list = new ArrayList();
                        linkedHashMap.put(m4429, list);
                    }
                    list.add(bannerInfo);
                }
            }
            arrayList = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Collections.sort((List) entry.getValue(), Comparator.comparingLong(new ud(3)).thenComparingLong(new ud(4)));
                for (BannerInfo bannerInfo2 : (List) entry.getValue()) {
                    if (arrayList.size() < 3) {
                        arrayList.add(bannerInfo2);
                        if (TextUtils.isEmpty((CharSequence) entry.getKey())) {
                        }
                    }
                }
            }
        } catch (Throwable unused) {
            arrayList = new ArrayList(0);
        }
        File createStartPageFile = StartPageHelper.createStartPageFile(this.mApp, this.mIncognito);
        StringPair searchEngine = getSearchEngine();
        StartPageTheme from = StartPageTheme.from(this.mApp);
        StringBuilder m10436 = zw1.m10436(START);
        m10436.append(this.mTitle);
        m10436.append("</title><script></script><style>");
        m10436.append(from.cssVariables());
        m10436.append("*,::after,::before,::backdrop,::file-selector-button{box-sizing:border-box;margin:0;padding:0;border:0 solid}html{height:100%;line-height:1.5;overflow-x:hidden}body.start-page{position:relative;--start-top-space:64px;min-height:100%;min-height:100vh;margin:0;padding:0;overflow-x:hidden;background:#fff;background:var(--page-bg,#fff);color:var(--text,#1c1b1b);font-family:system-ui,-apple-system,BlinkMacSystemFont,\"Segoe UI\",sans-serif;line-height:inherit;-webkit-text-size-adjust:100%;-webkit-tap-highlight-color:transparent}html.start-page-scroll-locked,body.start-page.settings-scroll-locked,body.start-page.search-focused{overflow:hidden}body.start-page.search-focused{height:100%;height:100vh}button,input,optgroup,select,textarea{font:inherit;letter-spacing:inherit;color:inherit;background-color:transparent;opacity:1}button,[type=button],[type=reset],[type=submit]{-webkit-appearance:button;appearance:button}img,svg{display:block;vertical-align:middle}img{max-width:100%;height:auto}.search-wrapper{position:relative;width:100%;min-height:100%;min-height:100vh;margin:0 auto;padding:var(--start-top-space) 22px 34px;display:flex;justify-content:flex-start}.start-page.search-focused .search-wrapper{height:100%;height:100vh;min-height:0}.search-stage{position:relative;width:min(100%,640px);margin:0 auto;display:flex;flex:0 0 auto;flex-direction:column;align-items:center}.engine-lockup{height:76px;margin:0 0 20px;display:flex;flex:0 0 auto;align-items:center;justify-content:center}.engine-logo{display:block;max-width:min(190px,62vw);max-height:58px;object-fit:contain;filter:saturate(.9)}.search-panel{position:relative;width:100%;z-index:4;flex:0 0 auto;min-height:54px;border-radius:28px}.search-panel.has-suggestions{z-index:24;overflow:visible}.search-container{display:flex;align-items:center;gap:0;width:100%;height:54px;padding:5px 6px 5px 12px;background:var(--surface);border:1px solid var(--border);border-radius:999px;box-shadow:0 18px 42px rgba(0,0,0,.075),0 2px 8px rgba(0,0,0,.04);transition:border-color .16s ease,box-shadow .16s ease,background .16s ease}.search-container:focus-within{border-color:rgba(var(--accent-rgb),.58);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.12),0 18px 46px rgba(0,0,0,.09)}.search-panel.has-suggestions .search-container,.search-container.rounded-t-3xl{border-color:rgba(var(--accent-rgb),.42);border-bottom-color:var(--border);border-radius:28px 28px 0 0;background:var(--surface);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.08),0 18px 42px rgba(0,0,0,.075)}.search-container.border-gray-300{border-color:rgba(var(--accent-rgb),.58)}.search-leading{width:34px;height:34px;flex:0 0 34px;color:var(--icon);opacity:.82;margin:0;display:grid;place-items:center}.search-leading svg{display:block;width:20px;height:20px}.pasted-image-chip[hidden]{display:none}.pasted-image-chip{position:relative;width:34px;height:34px;flex:0 0 34px;margin:0 7px 0 0;padding:0;border:0;border-radius:12px;background:var(--surface-high);box-shadow:inset 0 0 0 1px var(--border);overflow:hidden;display:grid;place-items:center;-webkit-tap-highlight-color:transparent}.pasted-image-glyph{width:100%;height:100%;display:grid;place-items:center;color:var(--icon);background:linear-gradient(135deg,rgba(var(--accent-rgb),.13),transparent)}.pasted-image-glyph svg{width:21px;height:21px;display:block}.pasted-image-clear{position:absolute;right:2px;top:2px;width:16px;height:16px;border-radius:999px;background:rgba(24,24,24,.72);box-shadow:0 1px 4px rgba(0,0,0,.18)}.pasted-image-clear:before,.pasted-image-clear:after{content:\"\";position:absolute;left:4px;top:7px;width:8px;height:1.6px;border-radius:999px;background:#fff}.pasted-image-clear:before{transform:rotate(45deg)}.pasted-image-clear:after{transform:rotate(-45deg)}#searchInput{height:100%;min-width:0;flex:1;border:0;outline:0;background:transparent;color:var(--text);font-size:16px;font-weight:500;line-height:normal;padding:0 4px}#searchInput::placeholder{color:var(--muted);font-weight:440}.search-container.has-image #searchInput::placeholder{color:transparent}#searchInput::-webkit-search-cancel-button{-webkit-appearance:none;appearance:none;display:none}.search-button,.search-clear,.search-voice,.search-image{width:42px;height:42px;flex:0 0 42px;border:0;border-radius:999px;display:grid;place-items:center;background:transparent;color:var(--icon);-webkit-tap-highlight-color:transparent;transition:background .14s ease,transform .14s ease,color .14s ease}.search-image{position:relative;overflow:hidden;cursor:pointer}.image-upload-input{position:absolute;inset:0;width:100%;height:100%;margin:0;padding:0;border:0;opacity:0;z-index:2;cursor:pointer}.image-upload-input:disabled{display:none}.search-clear{display:none}.search-container.has-text .search-clear{display:grid}.search-button{margin-left:11px;background:var(--accent);color:var(--on-accent);box-shadow:0 8px 18px rgba(var(--accent-rgb),.18)}.search-button:active,.search-clear:active,.search-voice:active,.search-image:active{transform:scale(.96);background:var(--hover-bg)}.search-button:active{background:var(--accent)}.search-button svg,.search-clear svg,.search-voice svg,.search-image svg{width:20px;height:20px}.search-clear path{stroke-width:2.35}.image-upload-progress[hidden]{display:none}.image-upload-progress{width:calc(100% - 18px);margin:9px auto 0;display:flex;align-items:center;gap:10px;color:var(--muted);font-size:12px;font-weight:650;line-height:1;letter-spacing:0}.image-upload-progress-track{position:relative;height:4px;min-width:0;flex:1;border-radius:999px;background:rgba(var(--accent-rgb),.13);overflow:hidden}.image-upload-progress-bar{position:absolute;inset:0 auto 0 0;width:0;border-radius:999px;background:var(--accent);transition:width .16s ease}.image-upload-progress:not(.is-determinate) .image-upload-progress-bar{width:42%;animation:image-upload-slide 1s ease-in-out infinite}.image-upload-progress-text{max-width:46%;overflow:hidden;text-overflow:ellipsis;white-space:nowrap}@keyframes image-upload-slide{0%{transform:translateX(-130%)}100%{transform:translateX(260%)}}.start-page-toast[hidden]{display:none}.start-page-toast{position:absolute;left:12px;right:12px;top:calc(100% + 8px);z-index:12;min-height:36px;padding:9px 12px;border-radius:14px;background:#b3261e;color:#fff;box-shadow:0 12px 32px rgba(0,0,0,.18);font-size:12.5px;font-weight:650;line-height:1.3;text-align:left;overflow:hidden;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;pointer-events:none}.suggestions{position:absolute;left:0;right:0;top:54px;width:100%;max-height:var(--suggestions-max-height,216px);display:none;margin:0;z-index:1;background:var(--surface);border:1px solid rgba(var(--accent-rgb),.42);border-top:0;border-radius:0 0 28px 28px;overflow-y:auto;overscroll-behavior:contain;-webkit-overflow-scrolling:touch;box-shadow:0 20px 42px rgba(0,0,0,.10)}.search-panel.has-suggestions .suggestions{display:block}.suggestions .suggestion-item{min-height:42px;display:flex;align-items:center;gap:10px;padding:8px 18px;cursor:pointer;color:var(--text);font-size:14px;font-weight:500;line-height:1.25;text-align:left;overflow-wrap:anywhere;border:0}.suggestions .suggestion-item:not(:last-child){border-bottom:1px solid var(--border)}.suggestion-icon{position:relative;width:17px;height:17px;flex:0 0 17px;color:var(--icon);opacity:.78}.suggestion-icon:before{content:\"\";position:absolute;left:2px;top:2px;width:10px;height:10px;border:1.6px solid currentColor;border-radius:50%}.suggestion-icon:after{content:\"\";position:absolute;left:11px;top:12px;width:7px;height:1.6px;border-radius:999px;background:currentColor;transform:rotate(45deg);transform-origin:left center}.suggestion-text{min-width:0;flex:1}.suggestions strong{color:var(--text);font-weight:720}.suggestions .suggestion-item:hover,.suggestions .suggestion-item:focus{background:var(--hover-bg);outline:0}.tile-grid-shell{width:100%;margin-top:22px;flex:0 0 auto}.tile-grid{width:100%;display:grid;grid-template-columns:repeat(4,minmax(0,1fr));grid-auto-rows:auto;gap:12px;align-items:stretch}.tile{appearance:none;-webkit-appearance:none;position:relative;min-height:96px;height:auto;align-self:stretch;padding:10px 7px;border:1px solid rgba(127,118,103,.15);border-radius:14px;background:var(--surface-high);box-shadow:0 8px 20px rgba(0,0,0,.04);display:flex;flex-direction:column;align-items:center;justify-content:center;gap:7px;text-align:center;cursor:pointer;user-select:none;-webkit-user-select:none;touch-action:manipulation;-webkit-tap-highlight-color:transparent;overflow:hidden;color:var(--text)}.tile:active{transform:translateY(1px) scale(.99);background:var(--hover-bg)}.tile-icon{width:38px;height:38px;margin:0;display:grid;place-items:center;flex:0 0 auto}.tile img{max-width:30px;max-height:30px;object-fit:contain;opacity:.94;filter:saturate(.96)}.tile img.custom-tile-image{display:block;width:38px;height:38px;max-width:none;max-height:none;margin:0;padding:0;object-fit:cover;object-position:center;align-self:center;justify-self:center}.tile span.tile-title{width:100%;min-height:1.18em;color:var(--text);font-size:11.8px;font-weight:630;line-height:1.18;display:flex;align-items:flex-start;justify-content:center;text-align:center}.tile-title-text{display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;width:100%;max-height:2.36em;overflow:hidden;text-overflow:ellipsis}.custom-initial{width:100%;height:100%;border-radius:999px;background:var(--tile-icon-bg);display:grid;place-items:center;font-size:16px;font-weight:760;color:var(--tile-icon-fg);text-transform:uppercase}.add-tile{border-style:dashed;border-color:rgba(127,118,103,.34);background:var(--surface-high);color:var(--muted);font-size:11.8px;font-weight:650}.add-tile>svg{width:38px;height:38px;padding:8px;color:var(--accent);opacity:.86;flex:0 0 auto;box-sizing:border-box}.tile-editing .custom-tile{outline:2px solid rgba(var(--accent-rgb),.22);outline-offset:-2px}.tile-editing .custom-tile:before{content:\"\";position:absolute;inset:0;background:rgba(var(--accent-rgb),.035);pointer-events:none}.custom-tile.active-tile{box-shadow:0 0 0 2px rgba(var(--accent-rgb),.34),0 10px 24px rgba(0,0,0,.075)}.tile-delete,.tile-edit{position:absolute;top:6px;width:28px;height:28px;border:0;border-radius:999px;background:rgba(var(--accent-rgb),.13);color:var(--accent);display:none;place-items:center;z-index:2}.tile-delete{right:6px}.tile-edit{left:6px}.tile-delete svg,.tile-edit svg{width:16px;height:16px}.tile-editing .custom-tile .tile-delete,.tile-editing .custom-tile .tile-edit{display:grid}.tile-editor[hidden]{display:none}.tile-editor{position:fixed;inset:0;z-index:40;display:grid;place-items:center;padding:22px;background:rgba(0,0,0,.28);backdrop-filter:blur(12px);-webkit-backdrop-filter:blur(12px)}.tile-editor-card{width:min(100%,390px);border-radius:20px;background:var(--surface);border:1px solid var(--border);box-shadow:0 24px 70px rgba(0,0,0,.22);padding:18px}.tile-editor-card label{display:block;margin:0 0 12px;color:var(--muted);font-size:12px;font-weight:680;line-height:1.2}.tile-editor-card input[type=text]{display:block;width:100%;height:44px;margin-top:6px;padding:0 13px;border-radius:12px;border:1px solid var(--border);outline:0;background:var(--surface-high);color:var(--text);font-size:14px}.tile-editor-card input[type=text]:focus{border-color:rgba(var(--accent-rgb),.58);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.10)}.tile-editor-icon-row{display:flex;flex-direction:column;gap:8px;margin:2px 0 14px}.tile-editor-card label.tile-editor-circle-option{min-height:32px;margin:0;padding:0;display:flex;align-items:center;justify-content:space-between;gap:14px;color:var(--text);font-size:13px;font-weight:650}.tile-editor-icon-line{display:flex;align-items:center;gap:12px;min-height:44px}.tile-editor-icon-preview{width:44px;height:44px;flex:0 0 44px;display:grid;place-items:center;color:var(--accent)}.tile-editor-icon-preview img{display:block;width:44px;height:44px;margin:0;padding:0;object-fit:cover;object-position:center;align-self:center;justify-self:center}.tile-editor-icon-preview img[hidden],.tile-editor-icon-preview span[hidden]{display:none}.tile-editor-icon-preview span{width:38px;height:38px;border-radius:999px;background:var(--tile-icon-bg);display:grid;place-items:center;color:var(--tile-icon-fg);font-size:16px;font-weight:760;text-transform:uppercase}.tile-editor-icon-label{color:var(--muted);font-size:12px;font-weight:680;line-height:1.1;white-space:nowrap}.tile-editor-icon-buttons{display:flex;align-items:center;gap:8px;flex-wrap:wrap}.tile-editor-icon-buttons button{min-height:34px;padding:0 11px;border:0;border-radius:11px;background:var(--surface-high);color:var(--text);font-size:12.5px;font-weight:680}.tile-editor-icon-buttons button:active{background:var(--hover-bg)}.tile-editor-icon-buttons .quiet{background:transparent;color:var(--muted)}.tile-editor-error{min-height:18px;margin:2px 0 10px;color:#ba1a1a;font-size:12px;font-weight:560}.tile-editor-actions{display:flex;gap:8px;justify-content:flex-end}.tile-editor-actions button{min-height:38px;padding:0 13px;border:0;border-radius:12px;background:var(--surface-high);color:var(--text);font-size:13px;font-weight:680}.tile-editor-actions .primary{background:var(--accent);color:var(--on-accent)}.tile-editor-actions .danger{color:#ba1a1a;background:transparent}.tile-editor-actions .danger[hidden]{display:none}.start-settings{position:absolute;top:12px;right:16px;z-index:30;width:42px;height:42px;border:0;border-radius:0;background:transparent;color:var(--icon);display:grid;place-items:center;box-shadow:none;opacity:.82;-webkit-tap-highlight-color:transparent}.start-settings:active{opacity:1;transform:scale(.96)}.start-settings svg{width:22px;height:22px}.settings-backdrop[hidden]{display:none}.settings-backdrop{position:fixed;inset:0;z-index:35;display:grid;place-items:center;padding:14px;overflow:hidden;background:rgba(4,7,12,.36);backdrop-filter:blur(10px);-webkit-backdrop-filter:blur(10px);overscroll-behavior:contain}.settings-modal{width:min(380px,calc(100vw - 28px));max-height:min(calc(100vh - 72px),650px);overflow:auto;overscroll-behavior:contain;padding:16px 16px 18px;border:1px solid var(--border);border-radius:18px;background:var(--surface);box-shadow:0 24px 74px rgba(0,0,0,.20);text-align:left}.settings-header{display:flex;align-items:center;justify-content:space-between;gap:12px;margin-bottom:9px}.settings-title{margin:0;color:var(--text);font-size:14px;font-weight:760}.settings-close{width:34px;height:34px;border:0;border-radius:999px;background:transparent;color:var(--icon);display:grid;place-items:center}.settings-close svg{width:18px;height:18px}.settings-close:active,.settings-close:hover{background:var(--hover-bg)}.setting-row{min-height:38px;padding:2px 0;display:flex;align-items:center;justify-content:space-between;gap:14px;color:var(--text);font-size:13px;font-weight:650}.setting-row+.setting-row{border-top:1px solid var(--border)}.setting-row input{width:18px;height:18px;accent-color:var(--accent)}.provider-row,.locale-row{display:block;margin-top:13px}.provider-row label,.locale-label{display:block;margin:0 0 8px;color:var(--muted);font-size:12px;font-weight:680}.provider-options{display:grid;grid-template-columns:1fr 1fr;gap:8px}.provider-options button{min-height:38px;border:1px solid var(--border);border-radius:999px;background:var(--surface-high);color:var(--text);font-size:12px;font-weight:700}.provider-options button.active{background:rgba(var(--accent-rgb),.12);border-color:rgba(var(--accent-rgb),.34);color:var(--accent)}.setting-choice{width:100%;min-height:40px;padding:0 10px 0 12px;border:1px solid var(--border);border-radius:12px;background:var(--surface-high);color:var(--text);font-size:12.5px;font-weight:640;outline:0;display:flex;align-items:center;justify-content:space-between;gap:10px;text-align:left}.setting-choice-text{min-width:0;overflow:hidden;text-overflow:ellipsis;white-space:nowrap}.setting-choice svg{width:18px;height:18px;flex:0 0 18px;color:var(--icon)}.setting-choice:focus,.setting-choice:active{border-color:rgba(var(--accent-rgb),.48);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.10)}.option-picker-backdrop[hidden]{display:none}.option-picker-backdrop{position:fixed;inset:0;z-index:50;display:grid;place-items:center;padding:14px;overflow:hidden;background:rgba(4,7,12,.40);backdrop-filter:blur(10px);-webkit-backdrop-filter:blur(10px);overscroll-behavior:contain}.option-picker-modal{width:min(380px,calc(100vw - 28px));max-height:min(calc(100vh - 72px),650px);display:flex;flex-direction:column;overflow:hidden;overscroll-behavior:contain;border:1px solid var(--border);border-radius:18px;background:var(--surface);box-shadow:0 24px 74px rgba(0,0,0,.22);text-align:left}.option-picker-header{display:flex;align-items:center;justify-content:space-between;gap:12px;padding:14px 14px 8px}.option-picker-title{margin:0;color:var(--text);font-size:14px;font-weight:760}.option-picker-close{width:34px;height:34px;border:0;border-radius:999px;background:transparent;color:var(--icon);display:grid;place-items:center}.option-picker-close svg{width:18px;height:18px}.option-picker-close:active,.option-picker-close:hover{background:var(--hover-bg)}.option-picker-search[hidden]{display:none}.option-picker-search{display:block;width:calc(100% - 28px);height:44px;min-height:44px;margin:0 14px 10px;padding:0 14px;border:1px solid var(--border);border-radius:14px;background:var(--surface-high);color:var(--text);font-size:15px;line-height:44px;outline:0;-webkit-appearance:none;appearance:none}.option-picker-search:focus{border-color:rgba(var(--accent-rgb),.48);box-shadow:0 0 0 2px rgba(var(--accent-rgb),.10)}.option-picker-list{overflow:auto;padding:2px 8px 10px}.option-picker-item{width:100%;min-height:38px;padding:0 12px;border:0;border-radius:10px;background:transparent;color:var(--text);display:flex;align-items:center;justify-content:space-between;gap:10px;text-align:left;font-size:13px;font-weight:620}.option-picker-item>span:first-child{min-width:0;overflow:hidden;text-overflow:ellipsis;white-space:nowrap}.option-picker-item.active{background:rgba(var(--accent-rgb),.11);color:var(--accent)}.option-picker-item:active,.option-picker-item:hover{background:var(--hover-bg)}.option-picker-item.active:active,.option-picker-item.active:hover{background:rgba(var(--accent-rgb),.15)}.option-picker-check{width:18px;height:18px;flex:0 0 18px}.option-picker-check svg{width:18px;height:18px}.option-picker-empty{padding:18px 10px;color:var(--muted);font-size:13px;text-align:center}.start-page.hide-voice #voiceButton,.start-page.hide-image #imageButton,.start-page.hide-tiles .custom-tile,.start-page.hide-tiles .add-tile,.start-page:not(.show-news) .news-feed-shell{display:none}.news-feed-shell{position:relative;width:100%;max-width:100%;margin-top:18px;overflow:hidden}.news-feed{width:100%;max-width:100%;display:flex;flex-direction:column;gap:0;border:1px solid var(--border);border-radius:18px;background:var(--surface);box-shadow:0 8px 24px rgba(0,0,0,.035);overflow:hidden}.news-status{padding:16px 12px;color:var(--muted);font-size:13px;font-weight:560;text-align:center}.news-status button{min-height:34px;margin-top:10px;padding:0 13px;border:1px solid var(--border);border-radius:999px;background:var(--surface-high);color:var(--text);font-size:12px;font-weight:700}.news-status button:active,.news-status button:hover{background:var(--hover-bg)}.news-loading-card{min-height:142px;padding:22px 16px;display:flex;flex-direction:column;align-items:center;justify-content:center;gap:12px;color:var(--muted);font-size:13px;font-weight:650;text-align:center}.news-loading-spinner{width:34px;height:34px;border-radius:999px;border:3px solid rgba(var(--accent-rgb),.16);border-top-color:var(--accent);animation:news-spin .8s linear infinite}@keyframes news-spin{to{transform:rotate(360deg)}}.news-card{position:relative;min-width:0;width:100%;max-width:100%;padding:20px 20px 14px;border:0;border-top:1px solid var(--border);border-radius:0;background:var(--surface);box-shadow:none;text-align:left;display:flex;flex-direction:column;gap:0;overflow:hidden}.news-card:first-child{border-top:0}.news-card-body{min-width:0;max-width:100%;overflow:hidden}.news-card-title{margin:0;color:var(--text);font-size:21px;font-weight:520;letter-spacing:0;line-height:1.18;display:-webkit-box;-webkit-line-clamp:4;-webkit-box-orient:vertical;overflow:hidden}.news-card-meta{min-width:0;margin:0;color:var(--muted);font-size:13px;font-weight:520;line-height:1.25;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.news-card-summary{margin:8px 0 0;color:var(--muted);font-size:13px;line-height:1.35;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;overflow:hidden}.news-card-summary ol,.news-card-summary ul{margin:0;padding:0;list-style:none}.news-card-summary li{margin:0;overflow:hidden;text-overflow:ellipsis}.news-card-summary a{color:inherit;text-decoration:none;font-weight:650}.news-card-summary strong,.news-card-summary b{font-weight:650;color:var(--text)}.news-card-thumb{width:100%;height:auto;aspect-ratio:16/9;margin:0 0 16px;border-radius:16px;object-fit:cover;background:var(--surface-high);display:block}.news-card.small-image{display:grid;grid-template-columns:minmax(0,1fr) 112px;grid-template-areas:\"body thumb\" \"footer footer\";column-gap:14px;align-items:start}.news-card.small-image .news-card-thumb{grid-area:thumb;width:112px;height:84px;aspect-ratio:auto;margin:0;border-radius:12px}.news-card.small-image .news-card-body{grid-area:body}.news-card.small-image .news-card-footer{grid-area:footer}.news-card.small-image .news-card-title{font-size:18px;-webkit-line-clamp:4}.news-card.small-image .news-card-summary{display:none}.news-card-footer{display:flex;align-items:center;gap:12px;min-height:24px;margin-top:12px}.news-card-actions{margin-left:auto;margin-right:-16px;height:24px;overflow:visible;display:flex;align-items:center;gap:0;flex:0 0 auto}.news-share-button,.news-menu-button{width:40px;height:40px;border:0;border-radius:999px;background:transparent;color:var(--icon);display:grid;place-items:center;-webkit-tap-highlight-color:transparent}.news-share-button:active,.news-menu-button:active{background:var(--hover-bg);transform:scale(.96)}.news-share-button svg,.news-menu-button svg{width:24px;height:24px}.news-sentinel{width:100%;height:1px;min-height:1px}.news-sentinel-loading{height:auto;min-height:68px;display:flex;align-items:center;justify-content:center;padding:16px;color:var(--muted)}.news-sentinel-loading .news-loading-spinner{width:24px;height:24px;border-width:2.5px}.settings-modal,.option-picker-modal{--border:rgba(127,118,103,.15)}.provider-options button.active{border-color:rgba(var(--accent-rgb),.22)}.setting-row input{-webkit-appearance:none;appearance:none;position:relative;flex:0 0 18px;margin:0;padding:0;border:1px solid transparent;border-radius:5px;background:var(--surface-high);display:grid;place-items:center}.setting-row input:before{content:\"\";position:absolute;inset:-1px;border:1px solid var(--on-accent);border-radius:5px;filter:brightness(0) invert(.5);pointer-events:none}.setting-row input:checked{background:var(--accent);border-color:var(--accent)}.setting-row input:checked:before{border-color:transparent}.setting-row input:checked:after{content:\"\";width:5px;height:9px;margin-top:-2px;border:solid var(--on-accent);border-width:0 2px 2px 0;transform:rotate(45deg);filter:brightness(0) invert(1)}.setting-row input:focus-visible{outline:0}.setting-row input:focus-visible:before{box-shadow:0 0 0 2px var(--on-accent)}@media(min-height:700px){body.start-page{--start-top-space:13vh}}@media(max-width:520px){body.start-page{--start-top-space:58px}.search-wrapper{padding:var(--start-top-space) 18px 28px}.engine-lockup{height:70px;margin-bottom:18px}.search-container{height:54px;padding-left:10px}.search-leading{width:32px;height:32px;flex-basis:32px}.tile-grid{gap:10px}.tile{min-height:92px;padding:9px 6px;border-radius:14px}.tile-icon{width:36px;height:36px}.tile img{max-width:28px;max-height:28px}.tile img.custom-tile-image{width:36px;height:36px}.tile span.tile-title{font-size:11.2px}.add-tile>svg{width:36px;height:36px;padding:7px}.news-card{padding:18px 18px 13px}.news-card-title{font-size:20px}.news-card-thumb{border-radius:15px}.news-card.small-image{grid-template-columns:minmax(0,1fr) 106px;column-gap:12px}.news-card.small-image .news-card-thumb{width:106px;height:80px;border-radius:12px}.news-card.small-image .news-card-title{font-size:17px}}@media(max-width:380px){body.start-page{--start-top-space:54px}.search-wrapper{padding:var(--start-top-space) 14px 26px}.tile-grid{gap:8px}.tile{min-height:88px}.tile-icon{width:34px;height:34px}.tile img.custom-tile-image{width:34px;height:34px}.tile span.tile-title{font-size:10.8px}.add-tile>svg{width:34px;height:34px;padding:6px}.search-container{height:52px;padding-left:8px}.search-leading{width:30px;height:30px;flex-basis:30px}.pasted-image-chip{width:32px;height:32px;flex-basis:32px;margin-right:4px}.search-button,.search-clear,.search-voice,.search-image{width:40px;height:40px;flex-basis:40px}.search-button{margin-left:10px}.news-card{padding:16px 16px 12px}.news-card-title{font-size:18px}.news-card.small-image{grid-template-columns:minmax(0,1fr) 92px;column-gap:10px}.news-card.small-image .news-card-thumb{width:92px;height:69px;border-radius:11px}.news-card.small-image .news-card-title{font-size:16px}.news-card-footer{gap:8px}}@media(max-height:520px){.start-page.search-focused .search-wrapper{padding-bottom:16px}.start-page.search-focused .engine-lockup{height:48px;margin-bottom:10px}.start-page.search-focused .engine-logo{max-width:min(150px,54vw);max-height:42px}.start-page.search-focused .tile-grid-shell{margin-top:12px}.start-page.search-focused .tile-grid{gap:8px}.start-page.search-focused .tile{min-height:74px;padding:7px 5px;gap:5px}.start-page.search-focused .tile-icon{width:30px;height:30px}.start-page.search-focused .tile img{max-width:24px;max-height:24px}.start-page.search-focused .tile img.custom-tile-image{width:30px;height:30px;max-width:none;max-height:none;margin:0;padding:0;object-fit:cover;object-position:center}.start-page.search-focused .tile span.tile-title{font-size:10.4px}.start-page.search-focused .suggestions{max-height:var(--suggestions-max-height,142px)}}@media(max-height:430px){.start-page.search-focused .engine-lockup{height:40px;margin-bottom:8px}.start-page.search-focused .engine-logo{max-height:34px}.start-page.search-focused .tile{min-height:66px}.start-page.search-focused .tile-icon{width:26px;height:26px}.start-page.search-focused .tile img.custom-tile-image{width:26px;height:26px}.start-page.search-focused .tile span.tile-title{font-size:10px}.start-page.search-focused .suggestions{max-height:var(--suggestions-max-height,104px)}}</style></head><body class=\"start-page\"><div id=\"settingsBackdrop\" class=\"settings-backdrop\" hidden><div id=\"settingsPopover\" class=\"settings-modal\" role=\"dialog\" aria-modal=\"true\"></div></div><button type=\"button\" id=\"settingsButton\" class=\"start-settings\" aria-label=\"");
        appendEscaped(m10436, this.mStartPageSettings);
        zw1.m10434(m10436, SETTINGS_BUTTON_END, BODY_START, SEARCH_STAGE_START, ENGINE_START);
        m10436.append(searchEngine.getKey());
        m10436.append(BODY_SEARCH);
        appendEscaped(m10436, this.mClearLabel);
        m10436.append(BODY_SEARCH_2);
        appendEscaped(m10436, this.searchHint);
        m10436.append(SEARCH_CONTROLS);
        appendEscaped(m10436, this.mClearLabel);
        m10436.append(SEARCH_CONTROLS_CLEAR_TO_VOICE);
        appendEscaped(m10436, this.mVoiceSearch);
        m10436.append(SEARCH_IMAGE_CONTROLS);
        appendEscaped(m10436, this.mImageSearch);
        m10436.append(SEARCH_CONTROLS_2);
        appendEscaped(m10436, this.mSearchLabel);
        m10436.append(SEARCH_CONTROLS_3);
        m10436.append(TILE_CONTAINER_START);
        for (BannerInfo bannerInfo3 : arrayList) {
            m10436.append(TILE_START_PART_1);
            appendEscaped(m10436, String.valueOf(bannerInfo3.getId()));
            m10436.append(TILE_START_PART_2);
            appendEscaped(m10436, bannerInfo3.getIconDataUrl());
            m10436.append(TILE_START_PART_3);
            appendBannerTitleHtml(m10436, bannerInfo3.getTitle());
            m10436.append(TILE_END);
        }
        m10436.append(ADD_TILE_START);
        appendEscaped(m10436, this.mAddShortcut);
        zw1.m10434(m10436, ADD_TILE_END, TILE_CONTAINER_END, NEWS_SECTION, EDITOR_START);
        appendEscaped(m10436, this.mShortcutTitle);
        m10436.append(EDITOR_TITLE_TO_URL);
        appendEscaped(m10436, this.mShortcutUrl);
        m10436.append(EDITOR_URL_TO_ICON);
        appendEscaped(m10436, this.mIconLabel);
        m10436.append(EDITOR_ICON_TO_SELECT);
        appendEscaped(m10436, this.mSelectIcon);
        m10436.append(EDITOR_SELECT_TO_RESET);
        appendEscaped(m10436, this.mResetIcon);
        m10436.append(EDITOR_RESET_TO_CROP);
        appendEscaped(m10436, this.mCropToCircle);
        m10436.append(EDITOR_CROP_TO_ERROR);
        appendEscaped(m10436, mDeleteLabel());
        m10436.append(EDITOR_DELETE_TO_CANCEL);
        appendEscaped(m10436, mCancelLabel());
        m10436.append(EDITOR_CANCEL_TO_SAVE);
        appendEscaped(m10436, mSaveLabel());
        m10436.append(EDITOR_END);
        om2 om2Var = (om2) mz.m7342(this.mApp).f9939;
        om2Var.getClass();
        try {
            if (!d43.m4747(arrayList)) {
                SQLiteDatabase writableDatabase = ((cz) om2Var.f10826).getWritableDatabase();
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(String.valueOf(((BannerInfo) it.next()).getId()));
                    while (it.hasNext()) {
                        sb2.append((CharSequence) ",");
                        sb2.append(String.valueOf(((BannerInfo) it.next()).getId()));
                    }
                    sb = sb2.toString();
                } else {
                    sb = "";
                }
                writableDatabase.execSQL(TextUtils.concat("update banner_details set shown_counter = shown_counter + 1 where id in(", sb, ")").toString());
            }
        } catch (Throwable unused2) {
        }
        for (BannerInfo bannerInfo4 : arrayList) {
            bannerInfo4.setShownCounter(bannerInfo4.getShownCounter() + 1);
        }
        m10436.append(CONTENT_END);
        m10436.append(rz0.m8955(this.mApp, "homepage.js").replace("{CUSTOM_TILES_JSON}", StartPageShortcutStore.getTilesJsonForScript(this.mApp)).replace("{START_PAGE_SETTINGS_JSON}", StartPageSettingsStore.getSettingsJsonForScript(this.mApp)).replace("{START_PAGE_LOCALE_OPTIONS_JSON}", StartPageSettingsStore.getNewsLocaleOptionsJsonForScript(this.mLabelsContext)).replace("{REVERSE_IMAGE_UPLOAD_JSON}", StartPageHelper.getReverseImageUploadJsonForScript(this.mApp, this.mIncognito)).replace("{START_PAGE_LABELS_JSON}", getLabelsJsonForScript()).replace("{ADD_SHORTCUT_LABEL}", JSONObject.quote(this.mAddShortcut)).replace("{INVALID_URL_LABEL}", JSONObject.quote(this.mLabelsContext.getString(R.string.err_invalid_url))).replace("{SEARCH_ENGINE_URL_JSON}", JSONObject.quote(searchEngine.getVal())));
        m10436.append(END);
        FileWriter fileWriter2 = null;
        try {
            fileWriter = new FileWriter(createStartPageFile, false);
            try {
                try {
                    fileWriter.write(m10436.toString());
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    Utils.close(fileWriter);
                    return "file://" + createStartPageFile;
                }
            } catch (Throwable th) {
                FileWriter fileWriter3 = fileWriter;
                th = th;
                fileWriter2 = fileWriter3;
                Utils.close(fileWriter2);
                throw th;
            }
        } catch (IOException e3) {
            fileWriter = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            Utils.close(fileWriter2);
            throw th;
        }
        Utils.close(fileWriter);
        return "file://" + createStartPageFile;
    }

    private String getLabelsJsonForScript() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("add", this.mAddShortcut);
            jSONObject.put("invalidUrl", this.mLabelsContext.getString(R.string.err_invalid_url));
            jSONObject.put("duplicateUrl", this.mLabelsContext.getString(R.string.url_exists));
            jSONObject.put("settings", this.mStartPageSettings);
            jSONObject.put("close", this.mLabelsContext.getString(R.string.close));
            jSONObject.put("delete", this.mLabelsContext.getString(R.string.action_delete));
            jSONObject.put("edit", this.mLabelsContext.getString(R.string.action_edit));
            jSONObject.put("moreOptions", this.mLabelsContext.getString(R.string.start_page_more_options));
            jSONObject.put("imageSearch", this.mImageSearch);
            jSONObject.put("voiceSearch", this.mVoiceSearch);
            jSONObject.put("shortcutTiles", this.mLabelsContext.getString(R.string.start_page_shortcut_tiles));
            jSONObject.put("newsFeed", this.mLabelsContext.getString(R.string.start_page_news_feed));
            jSONObject.put("newsProvider", this.mLabelsContext.getString(R.string.start_page_news_provider));
            jSONObject.put("googleNews", this.mLabelsContext.getString(R.string.start_page_news_provider_google));
            jSONObject.put("bingNews", this.mLabelsContext.getString(R.string.start_page_news_provider_bing));
            jSONObject.put("newsLanguage", this.mLabelsContext.getString(R.string.start_page_news_language));
            jSONObject.put("newsCountry", this.mLabelsContext.getString(R.string.start_page_news_country));
            jSONObject.put("newsLanguageDefault", this.mLabelsContext.getString(R.string.start_page_news_language_default));
            jSONObject.put("newsCountryDefault", this.mLabelsContext.getString(R.string.start_page_news_country_default));
            jSONObject.put("newsCacheTime", this.mLabelsContext.getString(R.string.start_page_news_cache_time));
            jSONObject.put("searchHint", this.mLabelsContext.getString(R.string.search_hint));
            jSONObject.put("newsLoading", this.mLabelsContext.getString(R.string.start_page_news_loading));
            jSONObject.put("newsEmpty", this.mLabelsContext.getString(R.string.start_page_news_empty));
            jSONObject.put("newsError", this.mLabelsContext.getString(R.string.start_page_news_error));
            jSONObject.put("imageUploading", this.mLabelsContext.getString(R.string.start_page_image_uploading));
            jSONObject.put("newsRefresh", this.mLabelsContext.getString(R.string.refresh));
            jSONObject.put("newsShare", this.mLabelsContext.getString(R.string.action_share));
            jSONObject.put("newsPreview", this.mLabelsContext.getString(R.string.start_page_news_preview));
            jSONObject.put("newsOpen", this.mLabelsContext.getString(R.string.start_page_news_open));
            jSONObject.put("newsOpenIncognito", this.mLabelsContext.getString(R.string.start_page_news_open_incognito));
            jSONObject.put("newsHideThis", this.mLabelsContext.getString(R.string.start_page_news_hide_this));
            jSONObject.put("newsNotInterested", this.mLabelsContext.getString(R.string.start_page_news_not_interested));
            jSONObject.put("newsDontShowSource", this.mLabelsContext.getString(R.string.start_page_news_dont_show_source));
        } catch (Exception unused) {
        }
        return jSONObject.toString().replace("<", "\\u003C").replace(">", "\\u003E").replace("&", "\\u0026");
    }

    private StringPair getSearchEngine() {
        String m7913;
        String str;
        String str2;
        int m7910 = d43.m4567(this.mApp).m7910(this.mIncognito);
        if (m7910 != 0) {
            str = "file:///android_asset/startpage.png";
            switch (m7910) {
                case 3:
                    str = "file:///android_asset/bing.png";
                    m7913 = "https://www.bing.com/search?q=";
                    break;
                case 4:
                    str = "file:///android_asset/yahoo.png";
                    m7913 = "https://search.yahoo.com/search?ei=UTF-8&p=";
                    break;
                case 5:
                    m7913 = "https://startpage.com/do/search?language=english&query=";
                    break;
                case 6:
                    m7913 = "https://startpage.com/do/m/mobilesearch?language=english&query=";
                    break;
                case 7:
                    str2 = "https://duckduckgo.com/?t=ddg_android&q=";
                    m7913 = str2;
                    str = "file:///android_asset/duckduckgo.png";
                    break;
                case 8:
                    str2 = "https://duckduckgo.com/lite/?t=ddg_android&q=";
                    m7913 = str2;
                    str = "file:///android_asset/duckduckgo.png";
                    break;
                case 9:
                    str = "file:///android_asset/baidu.png";
                    m7913 = "https://www.baidu.com/s?wd=";
                    break;
                case 10:
                    str = "file:///android_asset/yandex_ru.png";
                    m7913 = "https://yandex.ru/yandsearch?lr=21411&text=";
                    break;
                case 11:
                    str = "file:///android_asset/yahoo_jp.png";
                    m7913 = "https://search.yahoo.co.jp/search?ei=UTF-8&p=";
                    break;
                case 12:
                    str = "file:///android_asset/aol.png";
                    m7913 = "https://search.aol.com/aol/search?q=";
                    break;
                case 13:
                    str = "file:///android_asset/brave.png";
                    m7913 = "https://search.brave.com/search?source=web&q=";
                    break;
                case 14:
                    str = "file:///android_asset/yandex.png";
                    m7913 = "https://yandex.com/search/?text=";
                    break;
                default:
                    str = "file:///android_asset/google.png";
                    m7913 = "https://www.google.com/search?client=ddg_android&ie=UTF-8&oe=UTF-8&q=";
                    break;
            }
        } else {
            m7913 = d43.m4567(this.mApp).m7913(this.mIncognito);
            str = "file:///android_asset/lightning.png";
        }
        return new StringPair(str, m7913);
    }

    private String mCancelLabel() {
        return this.mLabelsContext.getString(R.string.action_cancel);
    }

    private String mDeleteLabel() {
        return this.mLabelsContext.getString(R.string.action_delete);
    }

    private String mSaveLabel() {
        return this.mLabelsContext.getString(R.string.action_save);
    }

    @Override // i.xg0
    public Void doInBackground() {
        this.mStartpageUrl = getHomepage();
        return null;
    }

    @Override // i.xg0
    public void onPostExecute(Void r2) {
        LightningView lightningView = this.mTabReference.get();
        if (lightningView != null) {
            if (this.mReload) {
                lightningView.reload();
            } else {
                lightningView.loadUrl(this.mStartpageUrl);
            }
        }
    }
}
