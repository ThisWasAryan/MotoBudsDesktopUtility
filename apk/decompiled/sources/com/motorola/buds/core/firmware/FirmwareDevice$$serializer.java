package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice$$serializer;
import defpackage.j;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/buds/core/firmware/FirmwareDevice.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/buds/core/firmware/FirmwareDevice;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class FirmwareDevice$$serializer implements GeneratedSerializer<FirmwareDevice> {
    public static final FirmwareDevice$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        FirmwareDevice$$serializer firmwareDevice$$serializer = new FirmwareDevice$$serializer();
        a = firmwareDevice$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.buds.core.firmware.FirmwareDevice", firmwareDevice$$serializer, 7);
        pluginGeneratedSerialDescriptor.l("bluetoothDevice", false);
        pluginGeneratedSerialDescriptor.l("modelId", false);
        pluginGeneratedSerialDescriptor.l("modelName", false);
        pluginGeneratedSerialDescriptor.l("internalName", false);
        pluginGeneratedSerialDescriptor.l("colorId", false);
        pluginGeneratedSerialDescriptor.l("channelId", false);
        pluginGeneratedSerialDescriptor.l("currentFirmwareVersion", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{CommonBluetoothDevice$$serializer.a, stringSerializer, stringSerializer, stringSerializer, stringSerializer, IntSerializer.a, FloatSerializer.a};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        int i = 0;
        int iM = 0;
        CommonBluetoothDevice commonBluetoothDevice = null;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        float fD = 0.0f;
        boolean z = true;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    break;
                case 0:
                    commonBluetoothDevice = (CommonBluetoothDevice) compositeDecoderC.n(serialDescriptor, 0, CommonBluetoothDevice$$serializer.a, commonBluetoothDevice);
                    i |= 1;
                    break;
                case 1:
                    strR = compositeDecoderC.r(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strR2 = compositeDecoderC.r(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strR3 = compositeDecoderC.r(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strR4 = compositeDecoderC.r(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    iM = compositeDecoderC.m(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    fD = compositeDecoderC.D(serialDescriptor, 6);
                    i |= 64;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new FirmwareDevice(i, commonBluetoothDevice, strR, strR2, strR3, strR4, iM, fD);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        FirmwareDevice firmwareDevice = (FirmwareDevice) obj;
        firmwareDevice.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        compositeEncoderC.y(serialDescriptor, 0, CommonBluetoothDevice$$serializer.a, firmwareDevice.a);
        compositeEncoderC.t(serialDescriptor, 1, firmwareDevice.b);
        compositeEncoderC.t(serialDescriptor, 2, firmwareDevice.c);
        compositeEncoderC.t(serialDescriptor, 3, firmwareDevice.d);
        compositeEncoderC.t(serialDescriptor, 4, firmwareDevice.e);
        compositeEncoderC.n(5, firmwareDevice.f, serialDescriptor);
        compositeEncoderC.m(serialDescriptor, 6, firmwareDevice.g);
        compositeEncoderC.b(serialDescriptor);
    }
}
