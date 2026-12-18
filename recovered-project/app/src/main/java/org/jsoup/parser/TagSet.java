package org.jsoup.parser;

import acr.browser.lightning.view.BookmarksWriter;
import com.google.firebase.messaging.Constants;
import i.si1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.SharedConstants;
import org.jsoup.parser.Tag;
import org.jsoup.parser.TagSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TagSet {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final TagSet f18624;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final TagSet f18625;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashMap f18626;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public ArrayList f18627;

    static {
        String[] strArr = {"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", BookmarksWriter.TITLE, "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "dialog", "search", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "details", "menu", "plaintext", "template", "article", "main", "center", "dir", "applet", "marquee", "listing", "#root"};
        String[] strArr2 = {"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "rtc", "a", "img", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", Constants.ScionAnalytics.PARAM_LABEL, "audio", "video", "canvas", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", Constants.ScionAnalytics.PARAM_SOURCE, "track", "summary", "command", "device", "basefont", "bgsound", "menuitem", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "bdi", "s", "strike", "nobr", "ins", "del", "button", "picture", "slot", "rb"};
        String[] strArr3 = {BookmarksWriter.TITLE, "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style"};
        String[] strArr4 = {"meta", "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", Constants.ScionAnalytics.PARAM_SOURCE, "track"};
        String[] strArr5 = {"pre", "plaintext", BookmarksWriter.TITLE, "textarea", "script"};
        String[] strArr6 = {BookmarksWriter.TITLE, "textarea"};
        String[] strArr7 = SharedConstants.FormSubmitTags;
        TagSet tagSet = new TagSet();
        final int i2 = 5;
        tagSet.m11171(Parser.NamespaceHtml, strArr, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i3;
                Tag tag = (Tag) obj;
                switch (i2) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i3 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i3 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i3 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i3 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i3 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i3 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i3 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i3 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i3 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i3);
            }
        });
        final int i3 = 10;
        tagSet.m11171(Parser.NamespaceHtml, strArr2, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i3) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i4 = 11;
        tagSet.m11171(Parser.NamespaceHtml, strArr3, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i4) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i5 = 12;
        tagSet.m11171(Parser.NamespaceHtml, strArr4, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i5) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i6 = 13;
        tagSet.m11171(Parser.NamespaceHtml, strArr5, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i6) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i7 = 0;
        tagSet.m11171(Parser.NamespaceHtml, strArr6, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i7) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i8 = 1;
        tagSet.m11171(Parser.NamespaceHtml, new String[]{"iframe", "noembed", "noframes", "script", "style", "xmp"}, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i8) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i9 = 2;
        tagSet.m11171(Parser.NamespaceHtml, strArr7, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i9) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i10 = 3;
        tagSet.m11171(Parser.NamespaceHtml, new String[]{"button", "input", "select", "textarea", "option", "output", "progress", "meter", "img", "picture", "audio", "video", "canvas", "object", "embed", "iframe"}, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i10) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i11 = 4;
        tagSet.m11171(Parser.NamespaceMathml, new String[]{"math"}, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i11) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i12 = 6;
        tagSet.m11171(Parser.NamespaceMathml, new String[]{"mi", "mo", "msup", "mn", "mtext"}, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i12) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i13 = 7;
        tagSet.m11171(Parser.NamespaceSvg, new String[]{"svg", "femerge", "femergenode"}, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i13) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i14 = 8;
        tagSet.m11171(Parser.NamespaceSvg, new String[]{"text"}, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i14) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        final int i15 = 9;
        tagSet.m11171(Parser.NamespaceSvg, new String[]{"script"}, new Consumer() { // from class: i.sl2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i32;
                Tag tag = (Tag) obj;
                switch (i15) {
                    case 0:
                        TagSet tagSet2 = TagSet.f18624;
                        i32 = Tag.RcData;
                        break;
                    case 1:
                    case 9:
                        TagSet tagSet3 = TagSet.f18624;
                        i32 = Tag.Data;
                        break;
                    case 2:
                        TagSet tagSet4 = TagSet.f18624;
                        i32 = Tag.FormSubmittable;
                        break;
                    case 3:
                        TagSet tagSet5 = TagSet.f18624;
                        i32 = Tag.TextBoundary;
                        break;
                    case 4:
                    case 5:
                    case 7:
                        TagSet tagSet6 = TagSet.f18624;
                        i32 = Tag.Block;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        TagSet tagSet7 = TagSet.f18624;
                        i32 = 0;
                        break;
                    case 11:
                        TagSet tagSet8 = TagSet.f18624;
                        i32 = Tag.InlineContainer;
                        break;
                    case 12:
                        TagSet tagSet9 = TagSet.f18624;
                        i32 = Tag.Void;
                        break;
                    default:
                        TagSet tagSet10 = TagSet.f18624;
                        i32 = Tag.PreserveWhitespace;
                        break;
                }
                tag.set(i32);
            }
        });
        f18624 = tagSet;
    }

    public TagSet() {
        this(null, null);
    }

    public TagSet(TagSet tagSet) {
        this(tagSet.f18625, tagSet.f18627 == null ? null : new ArrayList(tagSet.f18627));
        if (tagSet.f18626.isEmpty()) {
            return;
        }
        for (Map.Entry entry : tagSet.f18626.entrySet()) {
            HashMap hashMap = new HashMap(((Map) entry.getValue()).size());
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                hashMap.put((String) entry2.getKey(), ((Tag) entry2.getValue()).clone());
            }
            this.f18626.put((String) entry.getKey(), hashMap);
        }
    }

    public TagSet(TagSet tagSet, ArrayList arrayList) {
        this.f18626 = new HashMap();
        this.f18625 = tagSet;
        this.f18627 = arrayList;
    }

    public static TagSet Html() {
        return new TagSet(f18624, null);
    }

    public TagSet add(Tag tag) {
        tag.set(Tag.Known);
        m11172(tag);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TagSet) {
            return Objects.equals(this.f18626, ((TagSet) obj).f18626);
        }
        return false;
    }

    public Tag get(String str, String str2) {
        Tag tag;
        Tag tag2;
        Validate.notNull(str);
        Validate.notNull(str2);
        Map map = (Map) this.f18626.get(str2);
        if (map != null && (tag2 = (Tag) map.get(str)) != null) {
            return tag2;
        }
        TagSet tagSet = this.f18625;
        if (tagSet == null || (tag = tagSet.get(str, str2)) == null) {
            return null;
        }
        Tag clone = tag.clone();
        m11172(clone);
        return clone;
    }

    public int hashCode() {
        return Objects.hashCode(this.f18626);
    }

    public TagSet onNewTag(Consumer<Tag> consumer) {
        Validate.notNull(consumer);
        ArrayList arrayList = this.f18627;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f18627 = arrayList;
        }
        arrayList.add(consumer);
        return this;
    }

    public Tag valueOf(String str, String str2) {
        return valueOf(str, str2, ParseSettings.preserveCase);
    }

    public Tag valueOf(String str, String str2, ParseSettings parseSettings) {
        return m11173(str, null, str2, parseSettings.preserveTagCase());
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m11171(String str, String[] strArr, Consumer consumer) {
        for (String str2 : strArr) {
            Tag tag = get(str2, str);
            if (tag == null) {
                tag = new Tag(str2, str2, str);
                tag.f18622 = 0;
                add(tag);
            }
            consumer.accept(tag);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m11172(Tag tag) {
        ArrayList arrayList = this.f18627;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(tag);
            }
        }
        tag.m11170();
        ((Map) this.f18626.computeIfAbsent(tag.f18620, new si1(20))).put(tag.f18621, tag);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Tag m11173(String str, String str2, String str3, boolean z) {
        Validate.notNull(str);
        Validate.notNull(str3);
        if (str2 == null) {
            str = str.trim();
        }
        Validate.notEmpty(str);
        Tag tag = get(str, str3);
        if (tag == null) {
            if (str2 == null) {
                ParseSettings parseSettings = ParseSettings.htmlDefault;
                str2 = Normalizer.normalize(str);
            }
            if (!z) {
                str = str2;
            }
            tag = get(str2, str3);
            if (tag == null) {
                tag = new Tag(str, str2, str3);
            } else if (z && !str.equals(str2)) {
                Tag clone = tag.clone();
                clone.f18621 = str;
                tag = clone;
            }
            m11172(tag);
        }
        return tag;
    }
}
