package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/buds/core/metrics/SiriStatsData.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/buds/core/metrics/SiriStatsData;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class SiriStatsData$$serializer implements GeneratedSerializer<SiriStatsData> {
    public static final SiriStatsData$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        SiriStatsData$$serializer siriStatsData$$serializer = new SiriStatsData$$serializer();
        a = siriStatsData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.buds.core.metrics.SiriStatsData", siriStatsData$$serializer, 9);
        pluginGeneratedSerialDescriptor.l("trig", true);
        pluginGeneratedSerialDescriptor.l("init", true);
        pluginGeneratedSerialDescriptor.l("comp", true);
        pluginGeneratedSerialDescriptor.l("actv", true);
        pluginGeneratedSerialDescriptor.l("errc", true);
        pluginGeneratedSerialDescriptor.l("latc", true);
        pluginGeneratedSerialDescriptor.l("ddate", true);
        pluginGeneratedSerialDescriptor.l("actionCounts", true);
        pluginGeneratedSerialDescriptor.l("platformCounts", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = SiriStatsData.j;
        IntSerializer intSerializer = IntSerializer.a;
        return new KSerializer[]{intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, LongSerializer.a, StringSerializer.a, lazyArr[7].getValue(), lazyArr[8].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = SiriStatsData.j;
        Object obj = null;
        long jI = 0;
        Map map = null;
        Map map2 = null;
        String strR = null;
        int i = 0;
        int iM = 0;
        int iM2 = 0;
        int iM3 = 0;
        int iM4 = 0;
        int iM5 = 0;
        boolean z = true;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iM = compositeDecoderC.m(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    iM2 = compositeDecoderC.m(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    iM3 = compositeDecoderC.m(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    iM4 = compositeDecoderC.m(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    iM5 = compositeDecoderC.m(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    jI = compositeDecoderC.i(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    strR = compositeDecoderC.r(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    map = (Map) compositeDecoderC.n(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), map);
                    i |= 128;
                    break;
                case 8:
                    map2 = (Map) compositeDecoderC.n(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), map2);
                    i |= 256;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new SiriStatsData(i, iM, iM2, iM3, iM4, iM5, jI, strR, map, map2);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        SiriStatsData siriStatsData = (SiriStatsData) obj;
        siriStatsData.getClass();
        Map map = siriStatsData.i;
        Map map2 = siriStatsData.h;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        Lazy[] lazyArr = SiriStatsData.j;
        if (compositeEncoderC.E(serialDescriptor) || siriStatsData.a != 0) {
            compositeEncoderC.n(0, siriStatsData.a, serialDescriptor);
        }
        if (compositeEncoderC.E(serialDescriptor) || siriStatsData.b != 0) {
            compositeEncoderC.n(1, siriStatsData.b, serialDescriptor);
        }
        if (compositeEncoderC.E(serialDescriptor) || siriStatsData.c != 0) {
            compositeEncoderC.n(2, siriStatsData.c, serialDescriptor);
        }
        if (compositeEncoderC.E(serialDescriptor) || siriStatsData.d != 0) {
            compositeEncoderC.n(3, siriStatsData.d, serialDescriptor);
        }
        if (compositeEncoderC.E(serialDescriptor) || siriStatsData.e != 0) {
            compositeEncoderC.n(4, siriStatsData.e, serialDescriptor);
        }
        if (compositeEncoderC.E(serialDescriptor) || siriStatsData.f != 0) {
            compositeEncoderC.D(serialDescriptor, 5, siriStatsData.f);
        }
        if (compositeEncoderC.E(serialDescriptor) || !Intrinsics.a(siriStatsData.g, "")) {
            compositeEncoderC.t(serialDescriptor, 6, siriStatsData.g);
        }
        if (compositeEncoderC.E(serialDescriptor) || !Intrinsics.a(map2, new LinkedHashMap())) {
            compositeEncoderC.y(serialDescriptor, 7, (SerializationStrategy) lazyArr[7].getValue(), map2);
        }
        if (compositeEncoderC.E(serialDescriptor) || !Intrinsics.a(map, new LinkedHashMap())) {
            compositeEncoderC.y(serialDescriptor, 8, (SerializationStrategy) lazyArr[8].getValue(), map);
        }
        compositeEncoderC.b(serialDescriptor);
    }
}
