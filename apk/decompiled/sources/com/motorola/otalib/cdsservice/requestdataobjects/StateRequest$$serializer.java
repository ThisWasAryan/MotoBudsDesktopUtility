package com.motorola.otalib.cdsservice.requestdataobjects;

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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/cdsservice/requestdataobjects/StateRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/cdsservice/requestdataobjects/StateRequest;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class StateRequest$$serializer implements GeneratedSerializer<StateRequest> {
    public static final StateRequest$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        StateRequest$$serializer stateRequest$$serializer = new StateRequest$$serializer();
        a = stateRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.cdsservice.requestdataobjects.StateRequest", stateRequest$$serializer, 14);
        pluginGeneratedSerialDescriptor.l("id", false);
        pluginGeneratedSerialDescriptor.l("deviceToken", false);
        pluginGeneratedSerialDescriptor.l("contentTimestamp", false);
        pluginGeneratedSerialDescriptor.l("deviceInfo", false);
        pluginGeneratedSerialDescriptor.l("extraInfo", false);
        pluginGeneratedSerialDescriptor.l("identityInfo", false);
        pluginGeneratedSerialDescriptor.l("reason", false);
        pluginGeneratedSerialDescriptor.l("info", false);
        pluginGeneratedSerialDescriptor.l("logs", false);
        pluginGeneratedSerialDescriptor.l("idType", false);
        pluginGeneratedSerialDescriptor.l("status", false);
        pluginGeneratedSerialDescriptor.l("reportingTags", false);
        pluginGeneratedSerialDescriptor.l("upgradeSource", false);
        pluginGeneratedSerialDescriptor.l("stats", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        KSerializer kSerializerA = BuiltinSerializersKt.a(stringSerializer);
        JsonObjectSerializer jsonObjectSerializer = JsonObjectSerializer.a;
        return new KSerializer[]{stringSerializer, kSerializerA, LongSerializer.a, BuiltinSerializersKt.a(jsonObjectSerializer), BuiltinSerializersKt.a(jsonObjectSerializer), BuiltinSerializersKt.a(jsonObjectSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), stringSerializer, stringSerializer, BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(jsonObjectSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        long jI = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        JsonObject jsonObject = null;
        String str4 = null;
        String str5 = null;
        int i = 0;
        String strR = null;
        String str6 = null;
        JsonObject jsonObject2 = null;
        JsonObject jsonObject3 = null;
        JsonObject jsonObject4 = null;
        boolean z = true;
        String strR2 = null;
        String strR3 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    strR = strR;
                    break;
                case 0:
                    jI = jI;
                    i |= 1;
                    strR = compositeDecoderC.r(serialDescriptor, 0);
                    jI = jI;
                    break;
                case 1:
                    str6 = (String) compositeDecoderC.t(serialDescriptor, 1, StringSerializer.a, str6);
                    i |= 2;
                    strR = strR;
                    jI = jI;
                    break;
                case 2:
                    jI = compositeDecoderC.i(serialDescriptor, 2);
                    i |= 4;
                    strR = strR;
                    break;
                case 3:
                    jsonObject2 = (JsonObject) compositeDecoderC.t(serialDescriptor, 3, JsonObjectSerializer.a, jsonObject2);
                    i |= 8;
                    strR = strR;
                    jI = jI;
                    break;
                case 4:
                    jsonObject3 = (JsonObject) compositeDecoderC.t(serialDescriptor, 4, JsonObjectSerializer.a, jsonObject3);
                    i |= 16;
                    strR = strR;
                    jI = jI;
                    break;
                case 5:
                    jsonObject4 = (JsonObject) compositeDecoderC.t(serialDescriptor, 5, JsonObjectSerializer.a, jsonObject4);
                    i |= 32;
                    strR = strR;
                    jI = jI;
                    break;
                case 6:
                    str4 = (String) compositeDecoderC.t(serialDescriptor, 6, StringSerializer.a, str4);
                    i |= 64;
                    strR = strR;
                    jI = jI;
                    break;
                case 7:
                    str5 = (String) compositeDecoderC.t(serialDescriptor, 7, StringSerializer.a, str5);
                    i |= 128;
                    strR = strR;
                    jI = jI;
                    break;
                case 8:
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 8, StringSerializer.a, str3);
                    i |= 256;
                    strR = strR;
                    jI = jI;
                    break;
                case 9:
                    strR2 = compositeDecoderC.r(serialDescriptor, 9);
                    i |= 512;
                    strR = strR;
                    break;
                case 10:
                    strR3 = compositeDecoderC.r(serialDescriptor, 10);
                    i |= 1024;
                    strR = strR;
                    break;
                case 11:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 11, StringSerializer.a, str2);
                    i |= 2048;
                    strR = strR;
                    jI = jI;
                    break;
                case 12:
                    str = (String) compositeDecoderC.t(serialDescriptor, 12, StringSerializer.a, str);
                    i |= 4096;
                    strR = strR;
                    jI = jI;
                    break;
                case 13:
                    jsonObject = (JsonObject) compositeDecoderC.t(serialDescriptor, 13, JsonObjectSerializer.a, jsonObject);
                    i |= 8192;
                    strR = strR;
                    jI = jI;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new StateRequest(i, strR, str6, jI, jsonObject2, jsonObject3, jsonObject4, str4, str5, str3, strR2, strR3, str2, str, jsonObject, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        StateRequest stateRequest = (StateRequest) obj;
        stateRequest.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        StateRequest.a(stateRequest, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
