package io.ktor.util.date;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"io/ktor/util/date/GMTDate.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lio/ktor/util/date/GMTDate;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class GMTDate$$serializer implements GeneratedSerializer<GMTDate> {
    public static final GMTDate$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        GMTDate$$serializer gMTDate$$serializer = new GMTDate$$serializer();
        a = gMTDate$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.ktor.util.date.GMTDate", gMTDate$$serializer, 9);
        pluginGeneratedSerialDescriptor.l("seconds", false);
        pluginGeneratedSerialDescriptor.l("minutes", false);
        pluginGeneratedSerialDescriptor.l("hours", false);
        pluginGeneratedSerialDescriptor.l("dayOfWeek", false);
        pluginGeneratedSerialDescriptor.l("dayOfMonth", false);
        pluginGeneratedSerialDescriptor.l("dayOfYear", false);
        pluginGeneratedSerialDescriptor.l("month", false);
        pluginGeneratedSerialDescriptor.l("year", false);
        pluginGeneratedSerialDescriptor.l("timestamp", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = GMTDate.o;
        IntSerializer intSerializer = IntSerializer.a;
        return new KSerializer[]{intSerializer, intSerializer, intSerializer, lazyArr[3].getValue(), intSerializer, intSerializer, lazyArr[6].getValue(), intSerializer, LongSerializer.a};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = GMTDate.o;
        Object obj = null;
        int i = 0;
        int iM = 0;
        int iM2 = 0;
        int iM3 = 0;
        int iM4 = 0;
        int iM5 = 0;
        int iM6 = 0;
        WeekDay weekDay = null;
        long jI = 0;
        boolean z = true;
        Month month = null;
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
                    weekDay = (WeekDay) compositeDecoderC.n(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), weekDay);
                    i |= 8;
                    break;
                case 4:
                    iM4 = compositeDecoderC.m(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    iM5 = compositeDecoderC.m(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    month = (Month) compositeDecoderC.n(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), month);
                    i |= 64;
                    break;
                case 7:
                    iM6 = compositeDecoderC.m(serialDescriptor, 7);
                    i |= 128;
                    continue;
                case 8:
                    jI = compositeDecoderC.i(serialDescriptor, 8);
                    i |= 256;
                    continue;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new GMTDate(i, iM, iM2, iM3, weekDay, iM4, iM5, month, iM6, jI);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        GMTDate gMTDate = (GMTDate) obj;
        gMTDate.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        Lazy[] lazyArr = GMTDate.o;
        compositeEncoderC.n(0, gMTDate.f, serialDescriptor);
        compositeEncoderC.n(1, gMTDate.g, serialDescriptor);
        compositeEncoderC.n(2, gMTDate.h, serialDescriptor);
        compositeEncoderC.y(serialDescriptor, 3, (SerializationStrategy) lazyArr[3].getValue(), gMTDate.i);
        compositeEncoderC.n(4, gMTDate.j, serialDescriptor);
        compositeEncoderC.n(5, gMTDate.k, serialDescriptor);
        compositeEncoderC.y(serialDescriptor, 6, (SerializationStrategy) lazyArr[6].getValue(), gMTDate.l);
        compositeEncoderC.n(7, gMTDate.m, serialDescriptor);
        compositeEncoderC.D(serialDescriptor, 8, gMTDate.n);
        compositeEncoderC.b(serialDescriptor);
    }
}
