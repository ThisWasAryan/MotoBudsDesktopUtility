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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/cdsservice/requestdataobjects/UrlRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/cdsservice/requestdataobjects/UrlRequest;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class UrlRequest$$serializer implements GeneratedSerializer<UrlRequest> {
    public static final UrlRequest$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        UrlRequest$$serializer urlRequest$$serializer = new UrlRequest$$serializer();
        a = urlRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.cdsservice.requestdataobjects.UrlRequest", urlRequest$$serializer, 8);
        pluginGeneratedSerialDescriptor.l("mServerUrl", true);
        pluginGeneratedSerialDescriptor.l("mBaseUrl", true);
        pluginGeneratedSerialDescriptor.l("mContext", true);
        pluginGeneratedSerialDescriptor.l("mContextKey", true);
        pluginGeneratedSerialDescriptor.l("mState", true);
        pluginGeneratedSerialDescriptor.l("mTrackingId", true);
        pluginGeneratedSerialDescriptor.l("mIsSecure", true);
        pluginGeneratedSerialDescriptor.l("mTestUrl", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Object obj = null;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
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
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 1, StringSerializer.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 2, StringSerializer.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) compositeDecoderC.t(serialDescriptor, 3, StringSerializer.a, str4);
                    i |= 8;
                    break;
                case 4:
                    str5 = (String) compositeDecoderC.t(serialDescriptor, 4, StringSerializer.a, str5);
                    i |= 16;
                    break;
                case 5:
                    str6 = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str6);
                    i |= 32;
                    break;
                case 6:
                    str7 = (String) compositeDecoderC.t(serialDescriptor, 6, StringSerializer.a, str7);
                    i |= 64;
                    break;
                case 7:
                    str8 = (String) compositeDecoderC.t(serialDescriptor, 7, StringSerializer.a, str8);
                    i |= 128;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new UrlRequest(i, str, str2, str3, str4, str5, str6, str7, str8, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        UrlRequest urlRequest = (UrlRequest) obj;
        urlRequest.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        UrlRequest.a(urlRequest, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
