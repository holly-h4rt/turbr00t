package i;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.google.firebase.encoders.proto.ProtobufEncoder;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class n51 implements ObjectEncoder {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f10012;

    public /* synthetic */ n51(int i2) {
        this.f10012 = i2;
    }

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        if (this.f10012 != 0) {
            ProtobufEncoder.Builder.m3164(obj, objectEncoderContext2);
        } else {
            JsonDataEncoderBuilder.m3160(obj, objectEncoderContext2);
        }
    }
}
