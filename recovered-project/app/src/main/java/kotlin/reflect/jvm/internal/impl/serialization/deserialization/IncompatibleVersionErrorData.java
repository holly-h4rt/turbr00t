package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import i.y21;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class IncompatibleVersionErrorData<T> {
    private final T actualVersion;
    private final T compilerVersion;
    private final T expectedVersion;
    private final String filePath;
    private final T languageVersion;

    public IncompatibleVersionErrorData(T t, T t2, T t3, T t4, String str) {
        str.getClass();
        this.actualVersion = t;
        this.compilerVersion = t2;
        this.languageVersion = t3;
        this.expectedVersion = t4;
        this.filePath = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IncompatibleVersionErrorData) {
            IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData) obj;
            if (y21.m9980(this.actualVersion, incompatibleVersionErrorData.actualVersion) && y21.m9980(this.compilerVersion, incompatibleVersionErrorData.compilerVersion) && y21.m9980(this.languageVersion, incompatibleVersionErrorData.languageVersion) && y21.m9980(this.expectedVersion, incompatibleVersionErrorData.expectedVersion) && y21.m9980(this.filePath, incompatibleVersionErrorData.filePath)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        T t = this.actualVersion;
        int hashCode = (t == null ? 0 : t.hashCode()) * 31;
        T t2 = this.compilerVersion;
        int hashCode2 = (hashCode + (t2 == null ? 0 : t2.hashCode())) * 31;
        T t3 = this.languageVersion;
        int hashCode3 = (hashCode2 + (t3 == null ? 0 : t3.hashCode())) * 31;
        T t4 = this.expectedVersion;
        return this.filePath.hashCode() + ((hashCode3 + (t4 != null ? t4.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IncompatibleVersionErrorData(actualVersion=");
        sb.append(this.actualVersion);
        sb.append(", compilerVersion=");
        sb.append(this.compilerVersion);
        sb.append(", languageVersion=");
        sb.append(this.languageVersion);
        sb.append(", expectedVersion=");
        sb.append(this.expectedVersion);
        sb.append(", filePath=");
        return zw1.m10446(sb, this.filePath, ')');
    }
}
