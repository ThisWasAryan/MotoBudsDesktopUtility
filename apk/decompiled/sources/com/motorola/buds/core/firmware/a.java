package com.motorola.buds.core.firmware;

import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int f;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f) {
            case 0:
                FeaturesDeviceVariation.Companion companion = FeaturesDeviceVariation.Companion;
                return new ArrayListSerializer(FeaturesFirmwareConfig$$serializer.a);
            case 1:
                FeaturesDevices.Companion companion2 = FeaturesDevices.Companion;
                return new ArrayListSerializer(FeaturesDeviceVariation$$serializer.a);
            case 2:
                FeaturesFirmwareConfig.Companion companion3 = FeaturesFirmwareConfig.Companion;
                return new ArrayListSerializer(IntSerializer.a);
            default:
                FeaturesFirmwareConfig.Companion companion4 = FeaturesFirmwareConfig.Companion;
                return new ArrayListSerializer(IntSerializer.a);
        }
    }
}
