package com.motorola.metrics.models;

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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/motorola/metrics/models/AuthRequestV2.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/metrics/models/AuthRequestV2;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class AuthRequestV2$$serializer implements GeneratedSerializer<AuthRequestV2> {

    @NotNull
    public static final AuthRequestV2$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        AuthRequestV2$$serializer authRequestV2$$serializer = new AuthRequestV2$$serializer();
        INSTANCE = authRequestV2$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.metrics.models.AuthRequestV2", authRequestV2$$serializer, 13);
        pluginGeneratedSerialDescriptor.l("deviceId", false);
        pluginGeneratedSerialDescriptor.l("project", false);
        pluginGeneratedSerialDescriptor.l("appVersion", false);
        pluginGeneratedSerialDescriptor.l("userType", false);
        pluginGeneratedSerialDescriptor.l("platform", true);
        pluginGeneratedSerialDescriptor.l("operatingSystem", true);
        pluginGeneratedSerialDescriptor.l("osVersion", true);
        pluginGeneratedSerialDescriptor.l("deviceModel", true);
        pluginGeneratedSerialDescriptor.l("deviceOem", true);
        pluginGeneratedSerialDescriptor.l("sdkVersion", true);
        pluginGeneratedSerialDescriptor.l("deviceSku", true);
        pluginGeneratedSerialDescriptor.l("motoDeviceId", true);
        pluginGeneratedSerialDescriptor.l("tokenTs", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AuthRequestV2$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), LongSerializer.a};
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
        String strR4 = null;
        String strR5 = null;
        String strR6 = null;
        String strR7 = null;
        String strR8 = null;
        String strR9 = null;
        String strR10 = null;
        long jI = 0;
        int i = 0;
        boolean z = true;
        String str2 = null;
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
                    strR2 = compositeDecoderC.r(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strR3 = compositeDecoderC.r(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strR4 = compositeDecoderC.r(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strR5 = compositeDecoderC.r(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    strR6 = compositeDecoderC.r(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    strR7 = compositeDecoderC.r(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    strR8 = compositeDecoderC.r(serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    strR9 = compositeDecoderC.r(serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    strR10 = compositeDecoderC.r(serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 10, StringSerializer.a, str2);
                    i |= 1024;
                    break;
                case 11:
                    str = (String) compositeDecoderC.t(serialDescriptor, 11, StringSerializer.a, str);
                    i |= 2048;
                    break;
                case 12:
                    jI = compositeDecoderC.i(serialDescriptor, 12);
                    i |= 4096;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new AuthRequestV2(i, strR, strR2, strR3, strR4, strR5, strR6, strR7, strR8, strR9, strR10, str2, str, jI);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        AuthRequestV2 authRequestV2 = (AuthRequestV2) obj;
        authRequestV2.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        AuthRequestV2.a(authRequestV2, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
