package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.files.Dimensions;
import com.dropbox.core.v2.files.GpsCoordinates;
import com.dropbox.core.v2.files.PhotoMetadata;
import com.dropbox.core.v2.files.VideoMetadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MediaMetadata {
    protected final Dimensions dimensions;
    protected final GpsCoordinates location;
    protected final Date timeTaken;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected Dimensions dimensions = null;
        protected GpsCoordinates location = null;
        protected Date timeTaken = null;

        public MediaMetadata build() {
            return new MediaMetadata(this.dimensions, this.location, this.timeTaken);
        }

        public Builder withDimensions(Dimensions dimensions) {
            this.dimensions = dimensions;
            return this;
        }

        public Builder withLocation(GpsCoordinates gpsCoordinates) {
            this.location = gpsCoordinates;
            return this;
        }

        public Builder withTimeTaken(Date date) {
            this.timeTaken = LangUtil.truncateMillis(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MediaMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("".equals(r1) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public MediaMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            MediaMetadata deserialize;
            MediaMetadata mediaMetadata = null;
            Dimensions dimensions = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                GpsCoordinates gpsCoordinates = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("dimensions".equals(mo4081)) {
                        dimensions = (Dimensions) StoneSerializers.nullableStruct(Dimensions.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("location".equals(mo4081)) {
                        gpsCoordinates = (GpsCoordinates) StoneSerializers.nullableStruct(GpsCoordinates.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("time_taken".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                mediaMetadata = new MediaMetadata(dimensions, gpsCoordinates, date);
            } else {
                if ("".equals(str)) {
                    deserialize = INSTANCE.deserialize(f61Var, true);
                } else if ("photo".equals(str)) {
                    deserialize = PhotoMetadata.Serializer.INSTANCE.deserialize(f61Var, true);
                } else {
                    if (!"video".equals(str)) {
                        hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                        return mediaMetadata;
                    }
                    deserialize = VideoMetadata.Serializer.INSTANCE.deserialize(f61Var, true);
                }
                mediaMetadata = deserialize;
            }
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(mediaMetadata, mediaMetadata.toStringMultiline());
            return mediaMetadata;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MediaMetadata mediaMetadata, w51 w51Var, boolean z) {
            if (mediaMetadata instanceof PhotoMetadata) {
                PhotoMetadata.Serializer.INSTANCE.serialize((PhotoMetadata) mediaMetadata, w51Var, z);
                return;
            }
            if (mediaMetadata instanceof VideoMetadata) {
                VideoMetadata.Serializer.INSTANCE.serialize((VideoMetadata) mediaMetadata, w51Var, z);
                return;
            }
            if (!z) {
                w51Var.mo5816();
            }
            if (mediaMetadata.dimensions != null) {
                w51Var.mo5803("dimensions");
                StoneSerializers.nullableStruct(Dimensions.Serializer.INSTANCE).serialize((StructSerializer) mediaMetadata.dimensions, w51Var);
            }
            if (mediaMetadata.location != null) {
                w51Var.mo5803("location");
                StoneSerializers.nullableStruct(GpsCoordinates.Serializer.INSTANCE).serialize((StructSerializer) mediaMetadata.location, w51Var);
            }
            if (mediaMetadata.timeTaken != null) {
                vs1.m9740("time_taken", w51Var).serialize((StoneSerializer) mediaMetadata.timeTaken, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MediaMetadata() {
        this(null, null, null);
    }

    public MediaMetadata(Dimensions dimensions, GpsCoordinates gpsCoordinates, Date date) {
        this.dimensions = dimensions;
        this.location = gpsCoordinates;
        this.timeTaken = LangUtil.truncateMillis(date);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        MediaMetadata mediaMetadata;
        Dimensions dimensions;
        Dimensions dimensions2;
        GpsCoordinates gpsCoordinates;
        GpsCoordinates gpsCoordinates2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((dimensions = this.dimensions) == (dimensions2 = (mediaMetadata = (MediaMetadata) obj).dimensions) || (dimensions != null && dimensions.equals(dimensions2))) && ((gpsCoordinates = this.location) == (gpsCoordinates2 = mediaMetadata.location) || (gpsCoordinates != null && gpsCoordinates.equals(gpsCoordinates2))))) {
            Date date = this.timeTaken;
            Date date2 = mediaMetadata.timeTaken;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public Dimensions getDimensions() {
        return this.dimensions;
    }

    public GpsCoordinates getLocation() {
        return this.location;
    }

    public Date getTimeTaken() {
        return this.timeTaken;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.dimensions, this.location, this.timeTaken});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
