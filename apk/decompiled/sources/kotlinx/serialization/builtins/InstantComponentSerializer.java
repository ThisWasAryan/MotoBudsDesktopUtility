package kotlinx.serialization.builtins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.g8;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.ExperimentalTime;
import kotlin.time.Instant;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/serialization/builtins/InstantComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlin/time/Instant;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
@ExperimentalTime
public final class InstantComponentSerializer implements KSerializer<Instant> {
    public static final SerialDescriptorImpl a = SerialDescriptorsKt.b("kotlinx.serialization.InstantComponentSerializer", new SerialDescriptor[0], new g8(1));

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptorImpl);
        long jI = 0;
        boolean z = true;
        int iM = 0;
        while (true) {
            int iV = compositeDecoderC.v(serialDescriptorImpl);
            if (iV == -1) {
                if (z) {
                    throw new MissingFieldException("epochSeconds", serialDescriptorImpl.a);
                }
                Instant instant = Instant.h;
                Instant instantA = Instant.Companion.a(jI, iM);
                compositeDecoderC.b(serialDescriptorImpl);
                return instantA;
            }
            if (iV == 0) {
                jI = compositeDecoderC.i(serialDescriptorImpl, 0);
                z = false;
            } else {
                if (iV != 1) {
                    throw new SerializationException(wa.e(iV, "Unexpected index: "));
                }
                iM = compositeDecoderC.m(serialDescriptorImpl, 1);
            }
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return a;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        Instant instant = (Instant) obj;
        instant.getClass();
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptorImpl);
        compositeEncoderC.D(serialDescriptorImpl, 0, instant.f);
        int i = instant.g;
        if (i != 0 || compositeEncoderC.E(serialDescriptorImpl)) {
            compositeEncoderC.n(1, i, serialDescriptorImpl);
        }
        compositeEncoderC.b(serialDescriptorImpl);
    }
}
