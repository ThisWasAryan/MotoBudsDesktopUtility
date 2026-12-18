package com.motorola.otalib.cdsservice.webdataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/cdsservice/webdataobjects/WebResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/cdsservice/webdataobjects/WebResponse;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class WebResponse$$serializer implements GeneratedSerializer<WebResponse> {
    public static final WebResponse$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        WebResponse$$serializer webResponse$$serializer = new WebResponse$$serializer();
        a = webResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.cdsservice.webdataobjects.WebResponse", webResponse$$serializer, 3);
        pluginGeneratedSerialDescriptor.l("statusCode", true);
        pluginGeneratedSerialDescriptor.l("payload", true);
        pluginGeneratedSerialDescriptor.l("headers", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{IntSerializer.a, BuiltinSerializersKt.a(JsonObjectSerializer.a), BuiltinSerializersKt.a((KSerializer) WebResponse.$childSerializers[2].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = WebResponse.$childSerializers;
        boolean z = true;
        int i = 0;
        int iM = 0;
        JsonObject jsonObject = null;
        Map map = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                iM = compositeDecoderC.m(serialDescriptor, 0);
                i |= 1;
            } else if (iV == 1) {
                jsonObject = (JsonObject) compositeDecoderC.t(serialDescriptor, 1, JsonObjectSerializer.a, jsonObject);
                i |= 2;
            } else {
                if (iV != 2) {
                    j.e(iV);
                    return null;
                }
                map = (Map) compositeDecoderC.t(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), map);
                i |= 4;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new WebResponse(i, iM, jsonObject, map, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        WebResponse webResponse = (WebResponse) obj;
        webResponse.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        WebResponse.b(webResponse, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
