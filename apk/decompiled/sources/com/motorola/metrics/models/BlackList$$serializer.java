package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.List;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/motorola/metrics/models/BlackList.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/metrics/models/BlackList;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class BlackList$$serializer implements GeneratedSerializer<BlackList> {

    @NotNull
    public static final BlackList$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        BlackList$$serializer blackList$$serializer = new BlackList$$serializer();
        INSTANCE = blackList$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.metrics.models.BlackList", blackList$$serializer, 2);
        pluginGeneratedSerialDescriptor.l("isProjectBlacklisted", true);
        pluginGeneratedSerialDescriptor.l("blacklistedVersions", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private BlackList$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.a(BooleanSerializer.a), BuiltinSerializersKt.a((KSerializer) BlackList.$childSerializers[1].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = BlackList.$childSerializers;
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        List list = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                bool = (Boolean) compositeDecoderC.t(serialDescriptor, 0, BooleanSerializer.a, bool);
                i |= 1;
            } else {
                if (iV != 1) {
                    j.e(iV);
                    return null;
                }
                list = (List) compositeDecoderC.t(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), list);
                i |= 2;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new BlackList(i, bool, list);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        BlackList blackList = (BlackList) obj;
        blackList.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        BlackList.d(blackList, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
