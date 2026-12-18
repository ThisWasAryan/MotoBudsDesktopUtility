package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b$\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\"\u0010\u001e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\"\u0010!\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\b¨\u0006&"}, d2 = {"Lcom/motorola/buds/core/database/entities/EqualizerCustomSettings;", "", "", "band1", "F", "getBand1", "()F", "setBand1", "(F)V", "band2", "getBand2", "setBand2", "band3", "getBand3", "setBand3", "band4", "getBand4", "setBand4", "band5", "getBand5", "setBand5", "band6", "getBand6", "setBand6", "band7", "getBand7", "setBand7", "band8", "getBand8", "setBand8", "band9", "getBand9", "setBand9", "band10", "getBand10", "setBand10", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class EqualizerCustomSettings {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private float band1;
    private float band10;
    private float band2;
    private float band3;
    private float band4;
    private float band5;
    private float band6;
    private float band7;
    private float band8;
    private float band9;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/database/entities/EqualizerCustomSettings$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/database/entities/EqualizerCustomSettings;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<EqualizerCustomSettings> serializer() {
            return EqualizerCustomSettings$$serializer.a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EqualizerCustomSettings(List list) {
        list.getClass();
        Float f = (Float) CollectionsKt.B(0, list);
        float fFloatValue = f != null ? f.floatValue() : 0.0f;
        Float f2 = (Float) CollectionsKt.B(1, list);
        float fFloatValue2 = f2 != null ? f2.floatValue() : 0.0f;
        Float f3 = (Float) CollectionsKt.B(2, list);
        float fFloatValue3 = f3 != null ? f3.floatValue() : 0.0f;
        Float f4 = (Float) CollectionsKt.B(3, list);
        float fFloatValue4 = f4 != null ? f4.floatValue() : 0.0f;
        Float f5 = (Float) CollectionsKt.B(4, list);
        float fFloatValue5 = f5 != null ? f5.floatValue() : 0.0f;
        Float f6 = (Float) CollectionsKt.B(5, list);
        float fFloatValue6 = f6 != null ? f6.floatValue() : 0.0f;
        Float f7 = (Float) CollectionsKt.B(6, list);
        float fFloatValue7 = f7 != null ? f7.floatValue() : 0.0f;
        Float f8 = (Float) CollectionsKt.B(7, list);
        float fFloatValue8 = f8 != null ? f8.floatValue() : 0.0f;
        Float f9 = (Float) CollectionsKt.B(8, list);
        float fFloatValue9 = f9 != null ? f9.floatValue() : 0.0f;
        Float f10 = (Float) CollectionsKt.B(9, list);
        this(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, fFloatValue9, f10 != null ? f10.floatValue() : 0.0f);
    }

    public static final /* synthetic */ void b(EqualizerCustomSettings equalizerCustomSettings, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || Float.compare(equalizerCustomSettings.band1, 0.0f) != 0) {
            compositeEncoder.m(serialDescriptor, 0, equalizerCustomSettings.band1);
        }
        if (compositeEncoder.E(serialDescriptor) || Float.compare(equalizerCustomSettings.band2, 0.0f) != 0) {
            compositeEncoder.m(serialDescriptor, 1, equalizerCustomSettings.band2);
        }
        if (compositeEncoder.E(serialDescriptor) || Float.compare(equalizerCustomSettings.band3, 0.0f) != 0) {
            compositeEncoder.m(serialDescriptor, 2, equalizerCustomSettings.band3);
        }
        if (compositeEncoder.E(serialDescriptor) || Float.compare(equalizerCustomSettings.band4, 0.0f) != 0) {
            compositeEncoder.m(serialDescriptor, 3, equalizerCustomSettings.band4);
        }
        if (compositeEncoder.E(serialDescriptor) || Float.compare(equalizerCustomSettings.band5, 0.0f) != 0) {
            compositeEncoder.m(serialDescriptor, 4, equalizerCustomSettings.band5);
        }
        if (compositeEncoder.E(serialDescriptor) || Float.compare(equalizerCustomSettings.band6, 0.0f) != 0) {
            compositeEncoder.m(serialDescriptor, 5, equalizerCustomSettings.band6);
        }
        if (compositeEncoder.E(serialDescriptor) || Float.compare(equalizerCustomSettings.band7, 0.0f) != 0) {
            compositeEncoder.m(serialDescriptor, 6, equalizerCustomSettings.band7);
        }
        if (compositeEncoder.E(serialDescriptor) || Float.compare(equalizerCustomSettings.band8, 0.0f) != 0) {
            compositeEncoder.m(serialDescriptor, 7, equalizerCustomSettings.band8);
        }
        if (compositeEncoder.E(serialDescriptor) || Float.compare(equalizerCustomSettings.band9, 0.0f) != 0) {
            compositeEncoder.m(serialDescriptor, 8, equalizerCustomSettings.band9);
        }
        if (!compositeEncoder.E(serialDescriptor) && Float.compare(equalizerCustomSettings.band10, 0.0f) == 0) {
            return;
        }
        compositeEncoder.m(serialDescriptor, 9, equalizerCustomSettings.band10);
    }

    public final Float[] a() {
        return new Float[]{Float.valueOf(this.band1), Float.valueOf(this.band2), Float.valueOf(this.band3), Float.valueOf(this.band4), Float.valueOf(this.band5), Float.valueOf(this.band6), Float.valueOf(this.band7), Float.valueOf(this.band8), Float.valueOf(this.band9), Float.valueOf(this.band10)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EqualizerCustomSettings)) {
            return false;
        }
        EqualizerCustomSettings equalizerCustomSettings = (EqualizerCustomSettings) obj;
        return Float.compare(this.band1, equalizerCustomSettings.band1) == 0 && Float.compare(this.band2, equalizerCustomSettings.band2) == 0 && Float.compare(this.band3, equalizerCustomSettings.band3) == 0 && Float.compare(this.band4, equalizerCustomSettings.band4) == 0 && Float.compare(this.band5, equalizerCustomSettings.band5) == 0 && Float.compare(this.band6, equalizerCustomSettings.band6) == 0 && Float.compare(this.band7, equalizerCustomSettings.band7) == 0 && Float.compare(this.band8, equalizerCustomSettings.band8) == 0 && Float.compare(this.band9, equalizerCustomSettings.band9) == 0 && Float.compare(this.band10, equalizerCustomSettings.band10) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.band10) + e3.b(this.band9, e3.b(this.band8, e3.b(this.band7, e3.b(this.band6, e3.b(this.band5, e3.b(this.band4, e3.b(this.band3, e3.b(this.band2, Float.hashCode(this.band1) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "EqualizerCustomSettings(band1=" + this.band1 + ", band2=" + this.band2 + ", band3=" + this.band3 + ", band4=" + this.band4 + ", band5=" + this.band5 + ", band6=" + this.band6 + ", band7=" + this.band7 + ", band8=" + this.band8 + ", band9=" + this.band9 + ", band10=" + this.band10 + ")";
    }

    public /* synthetic */ EqualizerCustomSettings(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        if ((i & 1) == 0) {
            this.band1 = 0.0f;
        } else {
            this.band1 = f;
        }
        if ((i & 2) == 0) {
            this.band2 = 0.0f;
        } else {
            this.band2 = f2;
        }
        if ((i & 4) == 0) {
            this.band3 = 0.0f;
        } else {
            this.band3 = f3;
        }
        if ((i & 8) == 0) {
            this.band4 = 0.0f;
        } else {
            this.band4 = f4;
        }
        if ((i & 16) == 0) {
            this.band5 = 0.0f;
        } else {
            this.band5 = f5;
        }
        if ((i & 32) == 0) {
            this.band6 = 0.0f;
        } else {
            this.band6 = f6;
        }
        if ((i & 64) == 0) {
            this.band7 = 0.0f;
        } else {
            this.band7 = f7;
        }
        if ((i & 128) == 0) {
            this.band8 = 0.0f;
        } else {
            this.band8 = f8;
        }
        if ((i & 256) == 0) {
            this.band9 = 0.0f;
        } else {
            this.band9 = f9;
        }
        if ((i & 512) == 0) {
            this.band10 = 0.0f;
        } else {
            this.band10 = f10;
        }
    }

    public EqualizerCustomSettings(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        this.band1 = f;
        this.band2 = f2;
        this.band3 = f3;
        this.band4 = f4;
        this.band5 = f5;
        this.band6 = f6;
        this.band7 = f7;
        this.band8 = f8;
        this.band9 = f9;
        this.band10 = f10;
    }
}
