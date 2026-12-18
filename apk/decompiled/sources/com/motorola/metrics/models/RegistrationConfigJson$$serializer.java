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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/motorola/metrics/models/RegistrationConfigJson.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/metrics/models/RegistrationConfigJson;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class RegistrationConfigJson$$serializer implements GeneratedSerializer<RegistrationConfigJson> {

    @NotNull
    public static final RegistrationConfigJson$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        RegistrationConfigJson$$serializer registrationConfigJson$$serializer = new RegistrationConfigJson$$serializer();
        INSTANCE = registrationConfigJson$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.metrics.models.RegistrationConfigJson", registrationConfigJson$$serializer, 14);
        pluginGeneratedSerialDescriptor.l("no_of_instant_metrics_per_day", true);
        pluginGeneratedSerialDescriptor.l("daily_metric_worker_repeat_interval", true);
        pluginGeneratedSerialDescriptor.l("registration_period", true);
        pluginGeneratedSerialDescriptor.l("config_version", true);
        pluginGeneratedSerialDescriptor.l("blacklist", true);
        pluginGeneratedSerialDescriptor.l("optin_request_limit", true);
        pluginGeneratedSerialDescriptor.l("optin_request_interval_days", true);
        pluginGeneratedSerialDescriptor.l("activation_request_limit", true);
        pluginGeneratedSerialDescriptor.l("activation_request_interval_days", true);
        pluginGeneratedSerialDescriptor.l("auth_request_limit", true);
        pluginGeneratedSerialDescriptor.l("auth_request_interval_days", true);
        pluginGeneratedSerialDescriptor.l("user_consent_request_limit", true);
        pluginGeneratedSerialDescriptor.l("user_consent_request_interval_days", true);
        pluginGeneratedSerialDescriptor.l("upload_batch_metrics", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private RegistrationConfigJson$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        LongSerializer longSerializer = LongSerializer.a;
        return new KSerializer[]{BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(BlackList$$serializer.INSTANCE), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(UploadBatchMetrics$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Long l;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Long l2 = null;
        Long l3 = null;
        Long l4 = null;
        Long l5 = null;
        Long l6 = null;
        int i = 0;
        UploadBatchMetrics uploadBatchMetrics = null;
        Long l7 = null;
        Long l8 = null;
        Long l9 = null;
        BlackList blackList = null;
        Long l10 = null;
        Long l11 = null;
        Long l12 = null;
        boolean z = true;
        Long l13 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    l = l13;
                    z = false;
                    l3 = l3;
                    l8 = l8;
                    l13 = l;
                    l2 = l2;
                    break;
                case 0:
                    l = (Long) compositeDecoderC.t(serialDescriptor, 0, LongSerializer.a, l13);
                    i |= 1;
                    l7 = l7;
                    l3 = l3;
                    l8 = l8;
                    l13 = l;
                    l2 = l2;
                    break;
                case 1:
                    l2 = l2;
                    l7 = (Long) compositeDecoderC.t(serialDescriptor, 1, LongSerializer.a, l7);
                    i |= 2;
                    l8 = l8;
                    l2 = l2;
                    break;
                case 2:
                    l2 = l2;
                    l8 = (Long) compositeDecoderC.t(serialDescriptor, 2, LongSerializer.a, l8);
                    i |= 4;
                    l7 = l7;
                    l2 = l2;
                    break;
                case 3:
                    l9 = (Long) compositeDecoderC.t(serialDescriptor, 3, LongSerializer.a, l9);
                    i |= 8;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 4:
                    blackList = (BlackList) compositeDecoderC.t(serialDescriptor, 4, BlackList$$serializer.INSTANCE, blackList);
                    i |= 16;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 5:
                    l10 = (Long) compositeDecoderC.t(serialDescriptor, 5, LongSerializer.a, l10);
                    i |= 32;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 6:
                    l11 = (Long) compositeDecoderC.t(serialDescriptor, 6, LongSerializer.a, l11);
                    i |= 64;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 7:
                    l12 = (Long) compositeDecoderC.t(serialDescriptor, 7, LongSerializer.a, l12);
                    i |= 128;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 8:
                    l6 = (Long) compositeDecoderC.t(serialDescriptor, 8, LongSerializer.a, l6);
                    i |= 256;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 9:
                    l4 = (Long) compositeDecoderC.t(serialDescriptor, 9, LongSerializer.a, l4);
                    i |= 512;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 10:
                    l3 = (Long) compositeDecoderC.t(serialDescriptor, 10, LongSerializer.a, l3);
                    i |= 1024;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 11:
                    l2 = (Long) compositeDecoderC.t(serialDescriptor, 11, LongSerializer.a, l2);
                    i |= 2048;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 12:
                    l5 = (Long) compositeDecoderC.t(serialDescriptor, 12, LongSerializer.a, l5);
                    i |= 4096;
                    l7 = l7;
                    l8 = l8;
                    break;
                case 13:
                    uploadBatchMetrics = (UploadBatchMetrics) compositeDecoderC.t(serialDescriptor, 13, UploadBatchMetrics$$serializer.INSTANCE, uploadBatchMetrics);
                    i |= 8192;
                    l7 = l7;
                    l8 = l8;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        Long l14 = l2;
        Long l15 = l13;
        compositeDecoderC.b(serialDescriptor);
        return new RegistrationConfigJson(i, l15, l7, l8, l9, blackList, l10, l11, l12, l6, l4, l3, l14, l5, uploadBatchMetrics);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        RegistrationConfigJson registrationConfigJson = (RegistrationConfigJson) obj;
        registrationConfigJson.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        RegistrationConfigJson.o(registrationConfigJson, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
