package org.jsoup.nodes;

import i.jk;
import java.util.Objects;
import org.jsoup.internal.LineMap;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Range {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f18549;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LineMap f18550;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f18551;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final LineMap f18547 = new LineMap();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final int[] f18545 = new int[0];

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final Position f18546 = new Position(-1, -1, -1);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final Range f18548 = new Range();

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class AttributeRange {

        /* renamed from: ۦۖۡ, reason: contains not printable characters */
        public static final AttributeRange f18552 = new AttributeRange();

        /* renamed from: ۦۖ۠, reason: contains not printable characters */
        public final int f18553;

        /* renamed from: ۦۖۢ, reason: contains not printable characters */
        public final int f18554;

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public final int f18555;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final LineMap f18556;

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public final int f18557;

        public AttributeRange() {
            this.f18556 = Range.f18547;
            this.f18555 = -1;
            this.f18557 = -1;
            this.f18554 = -1;
            this.f18553 = -1;
        }

        public AttributeRange(LineMap lineMap, int i2, int i3, int i4, int i5) {
            this.f18556 = lineMap;
            if (i2 < 0 || i3 < 0 || i4 < 0 || i5 < 0) {
                jk.m6316("Attribute range positions must be non-negative");
                throw null;
            }
            this.f18555 = i2;
            this.f18557 = i3;
            this.f18554 = i4;
            this.f18553 = i5;
        }

        public AttributeRange(Range range, Range range2) {
            int i2;
            Objects.requireNonNull(range);
            Objects.requireNonNull(range2);
            if (range.isTracked() && range2.isTracked()) {
                this.f18556 = range.f18550;
                this.f18555 = range.f18549;
                this.f18557 = range.f18551;
                this.f18554 = range2.f18549;
                i2 = range2.f18551;
            } else {
                this.f18556 = Range.f18547;
                i2 = -1;
                this.f18555 = -1;
                this.f18557 = -1;
                this.f18554 = -1;
            }
            this.f18553 = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                AttributeRange attributeRange = (AttributeRange) obj;
                if (this.f18555 == attributeRange.f18555 && this.f18557 == attributeRange.f18557 && this.f18554 == attributeRange.f18554 && this.f18553 == attributeRange.f18553) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f18555 * 31) + this.f18557) * 31) + this.f18554) * 31) + this.f18553;
        }

        public boolean isTracked() {
            return this.f18555 != -1;
        }

        public Range nameRange() {
            if (!isTracked()) {
                return Range.f18548;
            }
            return new Range(this.f18556, this.f18555, this.f18557);
        }

        public String toString() {
            StringBuilder borrowBuilder = StringUtil.borrowBuilder();
            borrowBuilder.append(nameRange());
            borrowBuilder.append('=');
            borrowBuilder.append(valueRange());
            return StringUtil.releaseBuilder(borrowBuilder);
        }

        public Range valueRange() {
            if (!isTracked()) {
                return Range.f18548;
            }
            return new Range(this.f18556, this.f18554, this.f18553);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class Position {

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public final int f18558;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final int f18559;

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public final int f18560;

        public Position(int i2, int i3, int i4) {
            this.f18559 = i2;
            this.f18558 = i3;
            this.f18560 = i4;
        }

        public int columnNumber() {
            return this.f18560;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                Position position = (Position) obj;
                if (this.f18559 == position.f18559 && this.f18558 == position.f18558 && this.f18560 == position.f18560) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f18559), Integer.valueOf(this.f18558), Integer.valueOf(this.f18560));
        }

        public boolean isTracked() {
            return this.f18559 != -1;
        }

        public int lineNumber() {
            return this.f18558;
        }

        public int pos() {
            return this.f18559;
        }

        public String toString() {
            StringBuilder borrowBuilder = StringUtil.borrowBuilder();
            borrowBuilder.append(this.f18558);
            borrowBuilder.append(',');
            borrowBuilder.append(this.f18560);
            borrowBuilder.append(':');
            borrowBuilder.append(this.f18559);
            return StringUtil.releaseBuilder(borrowBuilder);
        }
    }

    public Range() {
        this.f18550 = f18547;
        this.f18549 = -1;
        this.f18551 = -1;
    }

    public Range(LineMap lineMap, int i2, int i3) {
        this.f18550 = lineMap;
        if (i2 < 0 || i3 < 0) {
            jk.m6316("Range positions must be non-negative");
            throw null;
        }
        this.f18549 = i2;
        this.f18551 = i3;
    }

    public Range(Position position, Position position2) {
        Objects.requireNonNull(position);
        Objects.requireNonNull(position2);
        int i2 = position2.f18559;
        int i3 = position.f18559;
        if (i3 < -1 || i2 < -1) {
            jk.m6316("Range positions must be non-negative, or -1 for untracked");
            throw null;
        }
        if (i3 == -1 || i2 == -1) {
            this.f18550 = f18547;
            this.f18549 = -1;
            this.f18551 = -1;
        } else {
            this.f18550 = new LineMap();
            this.f18549 = i3;
            this.f18551 = i2;
        }
    }

    public Position end() {
        int i2 = this.f18551;
        if (i2 == -1) {
            return f18546;
        }
        LineMap lineMap = this.f18550;
        return new Position(i2, lineMap.lineNumber(i2), lineMap.columnNumber(i2));
    }

    public int endPos() {
        return this.f18551;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Range range = (Range) obj;
            if (this.f18549 == range.f18549 && this.f18551 == range.f18551) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f18549 * 31) + this.f18551;
    }

    public boolean isImplicit() {
        return isTracked() && this.f18549 == this.f18551;
    }

    public boolean isTracked() {
        return this.f18549 != -1;
    }

    public Position start() {
        int i2 = this.f18549;
        if (i2 == -1) {
            return f18546;
        }
        LineMap lineMap = this.f18550;
        return new Position(i2, lineMap.lineNumber(i2), lineMap.columnNumber(i2));
    }

    public int startPos() {
        return this.f18549;
    }

    public String toString() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        borrowBuilder.append(start());
        borrowBuilder.append('-');
        borrowBuilder.append(end());
        return StringUtil.releaseBuilder(borrowBuilder);
    }
}
