package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/buds/core/database/entities/BatteryDetails.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/buds/core/database/entities/BatteryDetails;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class BatteryDetails$$serializer implements GeneratedSerializer<BatteryDetails> {
    public static final BatteryDetails$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        BatteryDetails$$serializer batteryDetails$$serializer = new BatteryDetails$$serializer();
        a = batteryDetails$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.buds.core.database.entities.BatteryDetails", batteryDetails$$serializer, 6);
        pluginGeneratedSerialDescriptor.l("leftBudsBattery", true);
        pluginGeneratedSerialDescriptor.l("rightBudsBattery", true);
        pluginGeneratedSerialDescriptor.l("caseBattery", true);
        pluginGeneratedSerialDescriptor.l("leftCharging", true);
        pluginGeneratedSerialDescriptor.l("rightCharging", true);
        pluginGeneratedSerialDescriptor.l("caseCharging", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        IntSerializer intSerializer = IntSerializer.a;
        BooleanSerializer booleanSerializer = BooleanSerializer.a;
        return new KSerializer[]{intSerializer, intSerializer, intSerializer, booleanSerializer, booleanSerializer, booleanSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        int iM = 0;
        int iM2 = 0;
        int iM3 = 0;
        boolean zQ = false;
        boolean zQ2 = false;
        boolean zQ3 = false;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    break;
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
                    zQ = compositeDecoderC.q(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    zQ2 = compositeDecoderC.q(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    zQ3 = compositeDecoderC.q(serialDescriptor, 5);
                    i |= 32;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        BatteryDetails batteryDetails = new BatteryDetails();
        if ((i & 1) == 0) {
            batteryDetails.a = -1;
        } else {
            batteryDetails.a = iM;
        }
        if ((i & 2) == 0) {
            batteryDetails.b = -1;
        } else {
            batteryDetails.b = iM2;
        }
        if ((i & 4) == 0) {
            batteryDetails.c = -1;
        } else {
            batteryDetails.c = iM3;
        }
        if ((i & 8) == 0) {
            batteryDetails.d = false;
        } else {
            batteryDetails.d = zQ;
        }
        if ((i & 16) == 0) {
            batteryDetails.e = false;
        } else {
            batteryDetails.e = zQ2;
        }
        if ((i & 32) == 0) {
            batteryDetails.f = false;
            return batteryDetails;
        }
        batteryDetails.f = zQ3;
        return batteryDetails;
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        BatteryDetails batteryDetails = (BatteryDetails) obj;
        batteryDetails.getClass();
        boolean z = batteryDetails.f;
        boolean z2 = batteryDetails.e;
        boolean z3 = batteryDetails.d;
        int i = batteryDetails.c;
        int i2 = batteryDetails.b;
        int i3 = batteryDetails.a;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        if (compositeEncoderC.E(serialDescriptor) || i3 != -1) {
            compositeEncoderC.n(0, i3, serialDescriptor);
        }
        if (compositeEncoderC.E(serialDescriptor) || i2 != -1) {
            compositeEncoderC.n(1, i2, serialDescriptor);
        }
        if (compositeEncoderC.E(serialDescriptor) || i != -1) {
            compositeEncoderC.n(2, i, serialDescriptor);
        }
        if (compositeEncoderC.E(serialDescriptor) || z3) {
            compositeEncoderC.s(serialDescriptor, 3, z3);
        }
        if (compositeEncoderC.E(serialDescriptor) || z2) {
            compositeEncoderC.s(serialDescriptor, 4, z2);
        }
        if (compositeEncoderC.E(serialDescriptor) || z) {
            compositeEncoderC.s(serialDescriptor, 5, z);
        }
        compositeEncoderC.b(serialDescriptor);
    }
}
