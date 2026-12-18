package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareDevice;", "", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class FirmwareDevice {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public final CommonBluetoothDevice a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final float g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareDevice$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/firmware/FirmwareDevice;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<FirmwareDevice> serializer() {
            return FirmwareDevice$$serializer.a;
        }
    }

    public /* synthetic */ FirmwareDevice(int i, CommonBluetoothDevice commonBluetoothDevice, String str, String str2, String str3, String str4, int i2, float f) {
        if (127 != (i & 127)) {
            PluginExceptionsKt.a(i, 127, FirmwareDevice$$serializer.a.getDescriptor());
            throw null;
        }
        this.a = commonBluetoothDevice;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i2;
        this.g = f;
    }

    public final String a() {
        CommonBluetoothDevice commonBluetoothDevice = this.a;
        String str = commonBluetoothDevice.g;
        return str == null ? commonBluetoothDevice.a : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FirmwareDevice)) {
            return false;
        }
        FirmwareDevice firmwareDevice = (FirmwareDevice) obj;
        return Intrinsics.a(this.a, firmwareDevice.a) && Intrinsics.a(this.b, firmwareDevice.b) && Intrinsics.a(this.c, firmwareDevice.c) && Intrinsics.a(this.d, firmwareDevice.d) && Intrinsics.a(this.e, firmwareDevice.e) && this.f == firmwareDevice.f && Float.compare(this.g, firmwareDevice.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + l.a(this.f, l.e(this.e, l.e(this.d, l.e(this.c, l.e(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FirmwareDevice(bluetoothDevice=");
        sb.append(this.a);
        sb.append(", modelId=");
        sb.append(this.b);
        sb.append(", modelName=");
        wa.o(sb, this.c, ", internalName=", this.d, ", colorId=");
        e3.B(sb, this.e, ", channelId=", this.f, ", currentFirmwareVersion=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    public FirmwareDevice(CommonBluetoothDevice commonBluetoothDevice, String str, String str2, String str3, String str4, int i, float f) {
        str3.getClass();
        str4.getClass();
        this.a = commonBluetoothDevice;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = f;
    }
}
