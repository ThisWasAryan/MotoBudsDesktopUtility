package com.motorola.otalib.downloadservice.dataobjects;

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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/downloadservice/dataobjects/DownloadRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/downloadservice/dataobjects/DownloadRequest;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class DownloadRequest$$serializer implements GeneratedSerializer<DownloadRequest> {
    public static final DownloadRequest$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        DownloadRequest$$serializer downloadRequest$$serializer = new DownloadRequest$$serializer();
        a = downloadRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.downloadservice.dataobjects.DownloadRequest", downloadRequest$$serializer, 14);
        pluginGeneratedSerialDescriptor.l("contentResource", false);
        pluginGeneratedSerialDescriptor.l("wifiOnly", false);
        pluginGeneratedSerialDescriptor.l("timeout", false);
        pluginGeneratedSerialDescriptor.l("size", false);
        pluginGeneratedSerialDescriptor.l("fileName", false);
        pluginGeneratedSerialDescriptor.l("hostName", false);
        pluginGeneratedSerialDescriptor.l("port", false);
        pluginGeneratedSerialDescriptor.l("disallowedNetworks", false);
        pluginGeneratedSerialDescriptor.l("backOffValues", false);
        pluginGeneratedSerialDescriptor.l("maxRetryCount", false);
        pluginGeneratedSerialDescriptor.l("upgradeSourceType", false);
        pluginGeneratedSerialDescriptor.l("allowOnRoaming", false);
        pluginGeneratedSerialDescriptor.l("maxDLSpeed", false);
        pluginGeneratedSerialDescriptor.l("startingOffset", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        KSerializer kSerializerA = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA2 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA3 = BuiltinSerializersKt.a(stringSerializer);
        BooleanSerializer booleanSerializer = BooleanSerializer.a;
        IntSerializer intSerializer = IntSerializer.a;
        LongSerializer longSerializer = LongSerializer.a;
        return new KSerializer[]{stringSerializer, booleanSerializer, intSerializer, longSerializer, stringSerializer, kSerializerA, intSerializer, kSerializerA2, kSerializerA3, intSerializer, stringSerializer, booleanSerializer, FloatSerializer.a, longSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Object obj = null;
        String str = null;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        long jI = 0;
        long jI2 = 0;
        float fD = 0.0f;
        int i = 0;
        boolean zQ = false;
        int iM = 0;
        int iM2 = 0;
        int iM3 = 0;
        boolean zQ2 = false;
        boolean z = true;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strR = compositeDecoderC.r(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    zQ = compositeDecoderC.q(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    iM = compositeDecoderC.m(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    jI = compositeDecoderC.i(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strR2 = compositeDecoderC.r(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str2);
                    i |= 32;
                    break;
                case 6:
                    iM2 = compositeDecoderC.m(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 7, StringSerializer.a, str3);
                    i |= 128;
                    break;
                case 8:
                    str = (String) compositeDecoderC.t(serialDescriptor, 8, StringSerializer.a, str);
                    i |= 256;
                    break;
                case 9:
                    iM3 = compositeDecoderC.m(serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    strR3 = compositeDecoderC.r(serialDescriptor, 10);
                    i |= 1024;
                    break;
                case 11:
                    zQ2 = compositeDecoderC.q(serialDescriptor, 11);
                    i |= 2048;
                    break;
                case 12:
                    fD = compositeDecoderC.D(serialDescriptor, 12);
                    i |= 4096;
                    break;
                case 13:
                    jI2 = compositeDecoderC.i(serialDescriptor, 13);
                    i |= 8192;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new DownloadRequest(i, strR, zQ, iM, jI, strR2, str2, iM2, str3, str, iM3, strR3, zQ2, fD, jI2, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        downloadRequest.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        DownloadRequest.a(downloadRequest, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
