package org.jsoup.parser;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class Token$TokenType {
    public static final Token$TokenType Character;
    public static final Token$TokenType Comment;
    public static final Token$TokenType Doctype;
    public static final Token$TokenType EOF;
    public static final Token$TokenType EndTag;
    public static final Token$TokenType StartTag;
    public static final Token$TokenType XmlDecl;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final /* synthetic */ Token$TokenType[] f18628;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, org.jsoup.parser.Token$TokenType] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, org.jsoup.parser.Token$TokenType] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, org.jsoup.parser.Token$TokenType] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, org.jsoup.parser.Token$TokenType] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, org.jsoup.parser.Token$TokenType] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, org.jsoup.parser.Token$TokenType] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, org.jsoup.parser.Token$TokenType] */
    static {
        ?? r0 = new Enum("Doctype", 0);
        Doctype = r0;
        ?? r1 = new Enum("StartTag", 1);
        StartTag = r1;
        ?? r2 = new Enum("EndTag", 2);
        EndTag = r2;
        ?? r3 = new Enum("Comment", 3);
        Comment = r3;
        ?? r4 = new Enum("Character", 4);
        Character = r4;
        ?? r5 = new Enum("XmlDecl", 5);
        XmlDecl = r5;
        ?? r6 = new Enum("EOF", 6);
        EOF = r6;
        f18628 = new Token$TokenType[]{r0, r1, r2, r3, r4, r5, r6};
    }

    public static Token$TokenType valueOf(String str) {
        return (Token$TokenType) Enum.valueOf(Token$TokenType.class, str);
    }

    public static Token$TokenType[] values() {
        return (Token$TokenType[]) f18628.clone();
    }
}
