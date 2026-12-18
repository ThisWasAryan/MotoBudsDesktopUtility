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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/cdsservice/webdataobjects/WebRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequest;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class WebRequest$$serializer implements GeneratedSerializer<WebRequest> {
    public static final WebRequest$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        WebRequest$$serializer webRequest$$serializer = new WebRequest$$serializer();
        a = webRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.cdsservice.webdataobjects.WebRequest", webRequest$$serializer, 7);
        pluginGeneratedSerialDescriptor.l("mUrl", true);
        pluginGeneratedSerialDescriptor.l("mRetries", true);
        pluginGeneratedSerialDescriptor.l("mHttpMethod", true);
        pluginGeneratedSerialDescriptor.l("mQueryParams", true);
        pluginGeneratedSerialDescriptor.l("mPayload", true);
        pluginGeneratedSerialDescriptor.l("mProxyHost", true);
        pluginGeneratedSerialDescriptor.l("mProxyPort", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = WebRequest.$childSerializers;
        StringSerializer stringSerializer = StringSerializer.a;
        KSerializer kSerializerA = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA2 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA3 = BuiltinSerializersKt.a((KSerializer) lazyArr[3].getValue());
        KSerializer kSerializerA4 = BuiltinSerializersKt.a(WebRequestPayload$$serializer.a);
        KSerializer kSerializerA5 = BuiltinSerializersKt.a(stringSerializer);
        IntSerializer intSerializer = IntSerializer.a;
        return new KSerializer[]{kSerializerA, intSerializer, kSerializerA2, kSerializerA3, kSerializerA4, kSerializerA5, intSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = WebRequest.$childSerializers;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iM = 0;
        int iM2 = 0;
        String str = null;
        String str2 = null;
        Map map = null;
        WebRequestPayload webRequestPayload = null;
        String str3 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) compositeDecoderC.t(serialDescriptor, 0, StringSerializer.a, str);
                    i |= 1;
                    break;
                case 1:
                    iM = compositeDecoderC.m(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 2, StringSerializer.a, str2);
                    i |= 4;
                    break;
                case 3:
                    map = (Map) compositeDecoderC.t(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), map);
                    i |= 8;
                    break;
                case 4:
                    webRequestPayload = (WebRequestPayload) compositeDecoderC.t(serialDescriptor, 4, WebRequestPayload$$serializer.a, webRequestPayload);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str3);
                    i |= 32;
                    break;
                case 6:
                    iM2 = compositeDecoderC.m(serialDescriptor, 6);
                    i |= 64;
                    continue;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new WebRequest(i, str, iM, str2, map, webRequestPayload, str3, iM2, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        WebRequest webRequest = (WebRequest) obj;
        webRequest.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        WebRequest.b(webRequest, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
