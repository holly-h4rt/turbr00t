package org.jsoup.helper;

import i.t80;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.jsoup.internal.ControllableInputStream;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.SimpleStreamReader;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.XmlDeclaration;
import org.jsoup.parser.Parser;
import org.jsoup.parser.StreamParser;
import org.jsoup.select.Evaluator;
import org.jsoup.select.Selector;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class DataUtil {
    public static final Charset UTF_8;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Evaluator f18383;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String f18384;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Pattern f18385 = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final char[] f18386;

    static {
        Charset forName = Charset.forName("UTF-8");
        UTF_8 = forName;
        f18384 = forName.name();
        f18386 = new char[]{'-', '_', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        f18383 = Selector.evaluatorOf("meta[http-equiv=content-type], meta[charset]");
    }

    public static Document load(File file, String str, String str2) {
        return load(file.toPath(), str, str2);
    }

    public static Document load(File file, String str, String str2, Parser parser) {
        return load(file.toPath(), str, str2, parser);
    }

    public static Document load(InputStream inputStream, String str, String str2) {
        return m11023(ControllableInputStream.wrap(inputStream, 0), str, str2, Parser.htmlParser());
    }

    public static Document load(InputStream inputStream, String str, String str2, Parser parser) {
        return m11023(ControllableInputStream.wrap(inputStream, 0), str, str2, parser);
    }

    public static Document load(Path path, String str, String str2) {
        return load(path, str, str2, Parser.htmlParser());
    }

    public static Document load(Path path, String str, String str2, Parser parser) {
        return m11023(m11024(path), str, str2, parser);
    }

    public static ByteBuffer readToByteBuffer(InputStream inputStream, int i2) {
        return ControllableInputStream.readToByteBuffer(inputStream, i2);
    }

    public static StreamParser streamParser(Path path, Charset charset, String str, Parser parser) {
        StreamParser streamParser = new StreamParser(parser);
        try {
            t80 m11027 = m11027(m11024(path), charset != null ? charset.name() : null, str, parser, false);
            streamParser.parse(new SimpleStreamReader((ControllableInputStream) m11027.f13865, (Charset) m11027.f13863), str);
            return streamParser;
        } catch (IOException e) {
            streamParser.close();
            throw e;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static Document m11022(t80 t80Var, String str, Parser parser) {
        Document document = (Document) t80Var.f13864;
        if (document == null) {
            ControllableInputStream controllableInputStream = (ControllableInputStream) t80Var.f13865;
            Validate.notNull(controllableInputStream);
            Charset charset = (Charset) t80Var.f13863;
            SimpleStreamReader simpleStreamReader = new SimpleStreamReader(controllableInputStream, charset);
            try {
                try {
                    document = parser.parseInput(simpleStreamReader, str);
                    document.outputSettings().charset(charset);
                    if (!charset.canEncode()) {
                        document.charset(UTF_8);
                    }
                    simpleStreamReader.close();
                } catch (UncheckedIOException e) {
                    throw e.getCause();
                }
            } catch (Throwable th) {
                try {
                    simpleStreamReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return document;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static Document m11023(ControllableInputStream controllableInputStream, String str, String str2, Parser parser) {
        t80 t80Var;
        if (controllableInputStream == null) {
            return new Document(str2);
        }
        try {
            t80Var = m11027(controllableInputStream, str, str2, parser, true);
            try {
                Document m11022 = m11022(t80Var, str2, parser);
                ((ControllableInputStream) t80Var.f13865).close();
                return m11022;
            } catch (Throwable th) {
                th = th;
                if (t80Var != null) {
                    ((ControllableInputStream) t80Var.f13865).close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            t80Var = null;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static ControllableInputStream m11024(Path path) {
        SeekableByteChannel newByteChannel = Files.newByteChannel(path, new OpenOption[0]);
        InputStream newInputStream = Channels.newInputStream(newByteChannel);
        String lowerCase = Normalizer.lowerCase(path.getFileName().toString());
        if (lowerCase.endsWith(".gz") || lowerCase.endsWith(".z")) {
            try {
                boolean z = newInputStream.read() == 31 && newInputStream.read() == 139;
                newByteChannel.position(0L);
                if (z) {
                    newInputStream = new GZIPInputStream(newInputStream);
                }
            } catch (IOException e) {
                newInputStream.close();
                throw e;
            }
        }
        return ControllableInputStream.wrap(newInputStream, 0);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static String m11025(String str) {
        if (str != null && str.length() != 0) {
            String replaceAll = str.trim().replaceAll("[\"']", "");
            try {
                if (Charset.isSupported(replaceAll)) {
                    return replaceAll;
                }
                String upperCase = replaceAll.toUpperCase(Locale.ENGLISH);
                if (Charset.isSupported(upperCase)) {
                    return upperCase;
                }
            } catch (IllegalCharsetNameException unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m11026(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f18385.matcher(str);
        if (matcher.find()) {
            return m11025(matcher.group(1).trim().replace("charset=", ""));
        }
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static t80 m11027(ControllableInputStream controllableInputStream, String str, String str2, Parser parser, boolean z) {
        String str3;
        XmlDeclaration xmlDeclaration;
        byte[] bArr = new byte[4];
        controllableInputStream.mark(4);
        boolean z2 = false;
        controllableInputStream.read(bArr, 0, 4);
        controllableInputStream.reset();
        byte b = bArr[0];
        Document document = null;
        if ((b == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) || (b == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0)) {
            str3 = "UTF-32";
        } else if ((b == -2 && bArr[1] == -1) || (b == -1 && bArr[1] == -2)) {
            str3 = "UTF-16";
        } else if (b == -17 && bArr[1] == -69 && bArr[2] == -65) {
            controllableInputStream.read(bArr, 0, 3);
            str3 = "UTF-8";
        } else {
            str3 = null;
        }
        if (str3 != null) {
            str = str3;
        }
        String str4 = f18384;
        if (str == null) {
            int max = controllableInputStream.max();
            controllableInputStream.max(5120);
            controllableInputStream.resetFullyRead();
            controllableInputStream.mark(5120);
            controllableInputStream.allowClose(false);
            try {
                try {
                    SimpleStreamReader simpleStreamReader = new SimpleStreamReader(controllableInputStream, UTF_8);
                    try {
                        Document parseInput = parser.parseInput(simpleStreamReader, str2);
                        controllableInputStream.reset();
                        controllableInputStream.max(max);
                        simpleStreamReader.close();
                        controllableInputStream.allowClose(true);
                        Iterator<T> it = parseInput.select(f18383).iterator();
                        String str5 = null;
                        while (it.hasNext()) {
                            Element element = (Element) it.next();
                            if (element.hasAttr("http-equiv")) {
                                str5 = m11026(element.attr("content"));
                            }
                            if (str5 == null && element.hasAttr("charset")) {
                                str5 = element.attr("charset");
                            }
                            if (str5 != null) {
                                break;
                            }
                        }
                        if (str5 == null && parseInput.childNodeSize() > 0) {
                            Node childNode = parseInput.childNode(0);
                            if (childNode instanceof XmlDeclaration) {
                                xmlDeclaration = (XmlDeclaration) childNode;
                            } else {
                                if (childNode instanceof Comment) {
                                    Comment comment = (Comment) childNode;
                                    if (comment.isXmlDeclaration()) {
                                        xmlDeclaration = comment.asXmlDeclaration();
                                    }
                                }
                                xmlDeclaration = null;
                            }
                            if (xmlDeclaration != null && xmlDeclaration.name().equalsIgnoreCase("xml")) {
                                str5 = xmlDeclaration.attr("encoding");
                            }
                        }
                        String m11025 = m11025(str5);
                        if (m11025 != null && !m11025.equalsIgnoreCase(str4)) {
                            str = m11025.trim().replaceAll("[\"']", "");
                        } else if (z && controllableInputStream.baseReadFully()) {
                            controllableInputStream.close();
                            document = parseInput;
                        }
                    } catch (Throwable th) {
                        try {
                            simpleStreamReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (UncheckedIOException e) {
                    throw e.getCause();
                }
            } catch (Throwable th3) {
                controllableInputStream.allowClose(true);
                throw th3;
            }
        } else {
            Validate.notEmpty(str, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
        }
        if (str == null) {
            str = str4;
        }
        Charset forName = str.equals(str4) ? UTF_8 : Charset.forName(str);
        t80 t80Var = new t80(7, z2);
        t80Var.f13863 = forName;
        t80Var.f13865 = controllableInputStream;
        t80Var.f13864 = document;
        return t80Var;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m11028() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        Random random = new Random();
        for (int i2 = 0; i2 < 32; i2++) {
            char[] cArr = f18386;
            borrowBuilder.append(cArr[random.nextInt(cArr.length)]);
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }
}
