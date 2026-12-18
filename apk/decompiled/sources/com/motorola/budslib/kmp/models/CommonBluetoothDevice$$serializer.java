package com.motorola.budslib.kmp.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/budslib/kmp/models/CommonBluetoothDevice.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/budslib/kmp/models/CommonBluetoothDevice;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class CommonBluetoothDevice$$serializer implements GeneratedSerializer<CommonBluetoothDevice> {
    public static final CommonBluetoothDevice$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CommonBluetoothDevice$$serializer commonBluetoothDevice$$serializer = new CommonBluetoothDevice$$serializer();
        a = commonBluetoothDevice$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.budslib.kmp.models.CommonBluetoothDevice", commonBluetoothDevice$$serializer, 7);
        pluginGeneratedSerialDescriptor.l("identifier", false);
        pluginGeneratedSerialDescriptor.l("name", false);
        pluginGeneratedSerialDescriptor.l("rssi", false);
        pluginGeneratedSerialDescriptor.l("uuids", true);
        pluginGeneratedSerialDescriptor.l("modelId", true);
        pluginGeneratedSerialDescriptor.l("colorId", true);
        pluginGeneratedSerialDescriptor.l("macAddress", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = CommonBluetoothDevice.h;
        StringSerializer stringSerializer = StringSerializer.a;
        IntSerializer intSerializer = IntSerializer.a;
        return new KSerializer[]{stringSerializer, BuiltinSerializersKt.a(stringSerializer), intSerializer, lazyArr[3].getValue(), BuiltinSerializersKt.a(stringSerializer), intSerializer, BuiltinSerializersKt.a(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = CommonBluetoothDevice.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iM = 0;
        int iM2 = 0;
        String strR = null;
        String str = null;
        List list = null;
        String str2 = null;
        String str3 = null;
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
                    str = (String) compositeDecoderC.t(serialDescriptor, 1, StringSerializer.a, str);
                    i |= 2;
                    break;
                case 2:
                    iM = compositeDecoderC.m(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    list = (List) compositeDecoderC.n(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 4, StringSerializer.a, str2);
                    i |= 16;
                    break;
                case 5:
                    iM2 = compositeDecoderC.m(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 6, StringSerializer.a, str3);
                    i |= 64;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new CommonBluetoothDevice(i, strR, str, iM, list, str2, iM2, str3);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        CommonBluetoothDevice commonBluetoothDevice = (CommonBluetoothDevice) obj;
        commonBluetoothDevice.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        Lazy[] lazyArr = CommonBluetoothDevice.h;
        String str = commonBluetoothDevice.a;
        String str2 = commonBluetoothDevice.g;
        int i = commonBluetoothDevice.f;
        String str3 = commonBluetoothDevice.e;
        List list = commonBluetoothDevice.d;
        compositeEncoderC.t(serialDescriptor, 0, str);
        StringSerializer stringSerializer = StringSerializer.a;
        compositeEncoderC.l(serialDescriptor, 1, stringSerializer, commonBluetoothDevice.b);
        compositeEncoderC.n(2, commonBluetoothDevice.c, serialDescriptor);
        if (compositeEncoderC.E(serialDescriptor) || !Intrinsics.a(list, EmptyList.f)) {
            compositeEncoderC.y(serialDescriptor, 3, (SerializationStrategy) lazyArr[3].getValue(), list);
        }
        if (compositeEncoderC.E(serialDescriptor) || str3 != null) {
            compositeEncoderC.l(serialDescriptor, 4, stringSerializer, str3);
        }
        if (compositeEncoderC.E(serialDescriptor) || i != -1) {
            compositeEncoderC.n(5, i, serialDescriptor);
        }
        if (compositeEncoderC.E(serialDescriptor) || str2 != null) {
            compositeEncoderC.l(serialDescriptor, 6, stringSerializer, str2);
        }
        compositeEncoderC.b(serialDescriptor);
    }
}
