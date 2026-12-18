package com.motorola.otalib.main.checkUpdate;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/main/checkUpdate/UpdateSessionInfo.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/main/checkUpdate/UpdateSessionInfo;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class UpdateSessionInfo$$serializer implements GeneratedSerializer<UpdateSessionInfo> {
    public static final UpdateSessionInfo$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        UpdateSessionInfo$$serializer updateSessionInfo$$serializer = new UpdateSessionInfo$$serializer();
        a = updateSessionInfo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.main.checkUpdate.UpdateSessionInfo", updateSessionInfo$$serializer, 12);
        pluginGeneratedSerialDescriptor.l("checkRequestObj", true);
        pluginGeneratedSerialDescriptor.l("reportingTag", true);
        pluginGeneratedSerialDescriptor.l("contentTimeSTamp", true);
        pluginGeneratedSerialDescriptor.l("trackingId", true);
        pluginGeneratedSerialDescriptor.l("serviceControlResponse", true);
        pluginGeneratedSerialDescriptor.l("lastHealthCheck", true);
        pluginGeneratedSerialDescriptor.l("statusCode", true);
        pluginGeneratedSerialDescriptor.l("statusMessage", true);
        pluginGeneratedSerialDescriptor.l("progressPercentage", true);
        pluginGeneratedSerialDescriptor.l("keepPackage", true);
        pluginGeneratedSerialDescriptor.l("userAllowedOverMeteredNetwork", true);
        pluginGeneratedSerialDescriptor.l("uploadFailureLogsEnabled", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerA = BuiltinSerializersKt.a(CheckRequestObj$$serializer.a);
        StringSerializer stringSerializer = StringSerializer.a;
        KSerializer kSerializerA2 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA3 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA4 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA5 = BuiltinSerializersKt.a(stringSerializer);
        LongSerializer longSerializer = LongSerializer.a;
        BooleanSerializer booleanSerializer = BooleanSerializer.a;
        return new KSerializer[]{kSerializerA, kSerializerA2, longSerializer, kSerializerA3, kSerializerA4, longSerializer, IntSerializer.a, kSerializerA5, DoubleSerializer.a, booleanSerializer, booleanSerializer, booleanSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        int i = 0;
        int iM = 0;
        boolean zQ = false;
        boolean zQ2 = false;
        boolean zQ3 = false;
        CheckRequestObj checkRequestObj = null;
        String str = null;
        String str2 = null;
        long jI = 0;
        long jI2 = 0;
        double dY = 0.0d;
        boolean z = true;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    break;
                case 0:
                    checkRequestObj = (CheckRequestObj) compositeDecoderC.t(serialDescriptor, 0, CheckRequestObj$$serializer.a, checkRequestObj);
                    i |= 1;
                    break;
                case 1:
                    str = (String) compositeDecoderC.t(serialDescriptor, 1, StringSerializer.a, str);
                    i |= 2;
                    break;
                case 2:
                    jI = compositeDecoderC.i(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 3, StringSerializer.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 4, StringSerializer.a, str3);
                    i |= 16;
                    break;
                case 5:
                    jI2 = compositeDecoderC.i(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    iM = compositeDecoderC.m(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    str4 = (String) compositeDecoderC.t(serialDescriptor, 7, StringSerializer.a, str4);
                    i |= 128;
                    break;
                case 8:
                    dY = compositeDecoderC.y(serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    zQ = compositeDecoderC.q(serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    zQ2 = compositeDecoderC.q(serialDescriptor, 10);
                    i |= 1024;
                    break;
                case 11:
                    zQ3 = compositeDecoderC.q(serialDescriptor, 11);
                    i |= 2048;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new UpdateSessionInfo(i, checkRequestObj, str, jI, str2, str3, jI2, iM, str4, dY, zQ, zQ2, zQ3, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        UpdateSessionInfo updateSessionInfo = (UpdateSessionInfo) obj;
        updateSessionInfo.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        UpdateSessionInfo.x(updateSessionInfo, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
