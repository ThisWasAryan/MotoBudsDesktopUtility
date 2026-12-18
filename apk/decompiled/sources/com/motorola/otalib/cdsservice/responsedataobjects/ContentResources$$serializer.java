package com.motorola.otalib.cdsservice.responsedataobjects;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/cdsservice/responsedataobjects/ContentResources.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/cdsservice/responsedataobjects/ContentResources;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class ContentResources$$serializer implements GeneratedSerializer<ContentResources> {
    public static final ContentResources$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        ContentResources$$serializer contentResources$$serializer = new ContentResources$$serializer();
        a = contentResources$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.cdsservice.responsedataobjects.ContentResources", contentResources$$serializer, 8);
        pluginGeneratedSerialDescriptor.l("mProceed", true);
        pluginGeneratedSerialDescriptor.l("mWifiUrl", true);
        pluginGeneratedSerialDescriptor.l("mWifiHeaders", true);
        pluginGeneratedSerialDescriptor.l("mCellularUrl", true);
        pluginGeneratedSerialDescriptor.l("mCellularHeaders", true);
        pluginGeneratedSerialDescriptor.l("mAdminApnUrl", true);
        pluginGeneratedSerialDescriptor.l("mAdminApnHeaders", true);
        pluginGeneratedSerialDescriptor.l("mTrackingId", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = ContentResources.$childSerializers;
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{BooleanSerializer.a, BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a((KSerializer) lazyArr[2].getValue()), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a((KSerializer) lazyArr[6].getValue()), BuiltinSerializersKt.a(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = ContentResources.$childSerializers;
        Object obj = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        Map map = null;
        String str3 = null;
        Map map2 = null;
        String str4 = null;
        Map map3 = null;
        int i = 0;
        boolean zQ = false;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    zQ = compositeDecoderC.q(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 1, StringSerializer.a, str2);
                    i |= 2;
                    break;
                case 2:
                    map = (Map) compositeDecoderC.t(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), map);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 3, StringSerializer.a, str3);
                    i |= 8;
                    break;
                case 4:
                    map2 = (Map) compositeDecoderC.t(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), map2);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str4);
                    i |= 32;
                    break;
                case 6:
                    map3 = (Map) compositeDecoderC.t(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), map3);
                    i |= 64;
                    break;
                case 7:
                    str = (String) compositeDecoderC.t(serialDescriptor, 7, StringSerializer.a, str);
                    i |= 128;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new ContentResources(i, zQ, str2, map, str3, map2, str4, map3, str, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        ContentResources contentResources = (ContentResources) obj;
        contentResources.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        ContentResources.f(contentResources, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
