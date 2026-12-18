package com.motorola.otalib.platform;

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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/platform/DownloadProgress.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/platform/DownloadProgress;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class DownloadProgress$$serializer implements GeneratedSerializer<DownloadProgress> {
    public static final DownloadProgress$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        DownloadProgress$$serializer downloadProgress$$serializer = new DownloadProgress$$serializer();
        a = downloadProgress$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.platform.DownloadProgress", downloadProgress$$serializer, 5);
        pluginGeneratedSerialDescriptor.l("bytesDownloaded", false);
        pluginGeneratedSerialDescriptor.l("totalBytes", false);
        pluginGeneratedSerialDescriptor.l("percentage", true);
        pluginGeneratedSerialDescriptor.l("failed", true);
        pluginGeneratedSerialDescriptor.l("errorMessage", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerA = BuiltinSerializersKt.a(StringSerializer.a);
        LongSerializer longSerializer = LongSerializer.a;
        return new KSerializer[]{longSerializer, longSerializer, IntSerializer.a, BooleanSerializer.a, kSerializerA};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        int i = 0;
        int iM = 0;
        boolean zQ = false;
        long jI = 0;
        long jI2 = 0;
        String str = null;
        boolean z = true;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                jI = compositeDecoderC.i(serialDescriptor, 0);
                i |= 1;
            } else if (iV == 1) {
                jI2 = compositeDecoderC.i(serialDescriptor, 1);
                i |= 2;
            } else if (iV == 2) {
                iM = compositeDecoderC.m(serialDescriptor, 2);
                i |= 4;
            } else if (iV == 3) {
                zQ = compositeDecoderC.q(serialDescriptor, 3);
                i |= 8;
            } else {
                if (iV != 4) {
                    j.e(iV);
                    return null;
                }
                str = (String) compositeDecoderC.t(serialDescriptor, 4, StringSerializer.a, str);
                i |= 16;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new DownloadProgress(i, jI, jI2, iM, zQ, str, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        DownloadProgress downloadProgress = (DownloadProgress) obj;
        downloadProgress.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        DownloadProgress.f(downloadProgress, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
