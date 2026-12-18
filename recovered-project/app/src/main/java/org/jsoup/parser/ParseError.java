package org.jsoup.parser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ParseError {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f18600;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f18601;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f18602;

    public ParseError(CharacterReader characterReader, String str) {
        this.f18601 = characterReader.pos();
        this.f18600 = characterReader.lineNumber() + ":" + characterReader.columnNumber();
        this.f18602 = str;
    }

    public ParseError(CharacterReader characterReader, String str, Object... objArr) {
        this.f18601 = characterReader.pos();
        this.f18600 = characterReader.lineNumber() + ":" + characterReader.columnNumber();
        this.f18602 = String.format(str, objArr);
    }

    public String getCursorPos() {
        return this.f18600;
    }

    public String getErrorMessage() {
        return this.f18602;
    }

    public int getPosition() {
        return this.f18601;
    }

    public String toString() {
        return "<" + this.f18600 + ">: " + this.f18602;
    }
}
