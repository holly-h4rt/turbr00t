package com.dropbox.core.json;

import i.h61;
import i.z51;
import java.io.File;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class JsonReadException extends Exception {
    public static final long serialVersionUID = 0;
    public final String error;
    public final z51 location;
    private PathPart path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PathPart {
        public final String description;
        public final PathPart next;

        public PathPart(String str, PathPart pathPart) {
            this.description = str;
            this.next = pathPart;
        }
    }

    public JsonReadException(String str, z51 z51Var) {
        this.error = str;
        this.location = z51Var;
        this.path = null;
    }

    public JsonReadException(String str, z51 z51Var, Throwable th) {
        super(th);
        this.error = str;
        this.location = z51Var;
        this.path = null;
    }

    public static JsonReadException fromJackson(h61 h61Var) {
        String message = h61Var.getMessage();
        int lastIndexOf = message.lastIndexOf(" at [Source");
        if (lastIndexOf >= 0) {
            message = message.substring(0, lastIndexOf);
        }
        return new JsonReadException(message, h61Var.f6490);
    }

    public static void toStringLocation(StringBuilder sb, z51 z51Var) {
        Object obj = z51Var.f17154.f15920;
        if (obj instanceof File) {
            sb.append(((File) obj).getPath());
            sb.append(": ");
        }
        sb.append(z51Var.f17159);
        sb.append(".");
        sb.append(z51Var.f17158);
    }

    public JsonReadException addArrayContext(int i2) {
        this.path = new PathPart(Integer.toString(i2), this.path);
        return this;
    }

    public JsonReadException addFieldContext(String str) {
        this.path = new PathPart("\"" + str + '\"', this.path);
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        toStringLocation(sb, this.location);
        sb.append(": ");
        PathPart pathPart = this.path;
        if (pathPart != null) {
            sb.append(pathPart.description);
            while (true) {
                pathPart = pathPart.next;
                if (pathPart == null) {
                    break;
                }
                sb.append(".");
                sb.append(pathPart.description);
            }
            sb.append(": ");
        }
        sb.append(this.error);
        return sb.toString();
    }
}
