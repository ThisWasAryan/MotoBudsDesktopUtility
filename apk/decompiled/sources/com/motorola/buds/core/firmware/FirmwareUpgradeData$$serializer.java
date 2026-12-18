package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/buds/core/firmware/FirmwareUpgradeData.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/buds/core/firmware/FirmwareUpgradeData;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class FirmwareUpgradeData$$serializer implements GeneratedSerializer<FirmwareUpgradeData> {
    public static final FirmwareUpgradeData$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        FirmwareUpgradeData$$serializer firmwareUpgradeData$$serializer = new FirmwareUpgradeData$$serializer();
        a = firmwareUpgradeData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.buds.core.firmware.FirmwareUpgradeData", firmwareUpgradeData$$serializer, 8);
        pluginGeneratedSerialDescriptor.l("version", false);
        pluginGeneratedSerialDescriptor.l("size", false);
        pluginGeneratedSerialDescriptor.l("about", false);
        pluginGeneratedSerialDescriptor.l("sha256", false);
        pluginGeneratedSerialDescriptor.l("details", false);
        pluginGeneratedSerialDescriptor.l("isForceOTA", false);
        pluginGeneratedSerialDescriptor.l("about_data", true);
        pluginGeneratedSerialDescriptor.l("versionName", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = FirmwareUpgradeData.i;
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{stringSerializer, DoubleSerializer.a, BuiltinSerializersKt.a(stringSerializer), stringSerializer, stringSerializer, BooleanSerializer.a, BuiltinSerializersKt.a((KSerializer) lazyArr[6].getValue()), BuiltinSerializersKt.a(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        String str;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = FirmwareUpgradeData.i;
        double dY = 0.0d;
        String str2 = null;
        boolean z = true;
        int i = 0;
        String strR = null;
        String str3 = null;
        String strR2 = null;
        String strR3 = null;
        boolean zQ = false;
        Map map = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strR = compositeDecoderC.r(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    dY = compositeDecoderC.y(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 2, StringSerializer.a, str3);
                    i |= 4;
                    break;
                case 3:
                    strR2 = compositeDecoderC.r(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strR3 = compositeDecoderC.r(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    zQ = compositeDecoderC.q(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    map = (Map) compositeDecoderC.t(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), map);
                    i |= 64;
                    break;
                case 7:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 7, StringSerializer.a, str2);
                    i |= 128;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        if (63 != (i & 63)) {
            PluginExceptionsKt.a(i, 63, descriptor);
            throw null;
        }
        FirmwareUpgradeData firmwareUpgradeData = new FirmwareUpgradeData();
        firmwareUpgradeData.a = strR;
        firmwareUpgradeData.b = dY;
        firmwareUpgradeData.c = str3;
        firmwareUpgradeData.d = strR2;
        firmwareUpgradeData.e = strR3;
        firmwareUpgradeData.f = zQ;
        if ((i & 64) == 0) {
            str = null;
            firmwareUpgradeData.g = null;
        } else {
            str = null;
            firmwareUpgradeData.g = map;
        }
        if ((i & 128) == 0) {
            firmwareUpgradeData.h = str;
            return firmwareUpgradeData;
        }
        firmwareUpgradeData.h = str2;
        return firmwareUpgradeData;
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        FirmwareUpgradeData firmwareUpgradeData = (FirmwareUpgradeData) obj;
        firmwareUpgradeData.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        Lazy[] lazyArr = FirmwareUpgradeData.i;
        String str = firmwareUpgradeData.a;
        String str2 = firmwareUpgradeData.h;
        Map map = firmwareUpgradeData.g;
        compositeEncoderC.t(serialDescriptor, 0, str);
        compositeEncoderC.B(serialDescriptor, 1, firmwareUpgradeData.b);
        StringSerializer stringSerializer = StringSerializer.a;
        compositeEncoderC.l(serialDescriptor, 2, stringSerializer, firmwareUpgradeData.c);
        compositeEncoderC.t(serialDescriptor, 3, firmwareUpgradeData.d);
        compositeEncoderC.t(serialDescriptor, 4, firmwareUpgradeData.e);
        compositeEncoderC.s(serialDescriptor, 5, firmwareUpgradeData.f);
        if (compositeEncoderC.E(serialDescriptor) || map != null) {
            compositeEncoderC.l(serialDescriptor, 6, (SerializationStrategy) lazyArr[6].getValue(), map);
        }
        if (compositeEncoderC.E(serialDescriptor) || str2 != null) {
            compositeEncoderC.l(serialDescriptor, 7, stringSerializer, str2);
        }
        compositeEncoderC.b(serialDescriptor);
    }
}
