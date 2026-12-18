package com.motorola.budslib.kmp.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.l;
import defpackage.t3;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/motorola/budslib/kmp/models/CommonBluetoothDevice;", "", "Companion", "$serializer", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class CommonBluetoothDevice {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] h = {null, null, null, LazyKt.a(LazyThreadSafetyMode.f, new t3(10)), null, null, null};
    public final String a;
    public final String b;
    public final int c;
    public final List d;
    public final String e;
    public final int f;
    public final String g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/budslib/kmp/models/CommonBluetoothDevice$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/budslib/kmp/models/CommonBluetoothDevice;", "serializer", "()Lkotlinx/serialization/KSerializer;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<CommonBluetoothDevice> serializer() {
            return CommonBluetoothDevice$$serializer.a;
        }
    }

    public /* synthetic */ CommonBluetoothDevice(int i, String str, String str2, int i2, List list, String str3, int i3, String str4) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.a(i, 7, CommonBluetoothDevice$$serializer.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        if ((i & 8) == 0) {
            this.d = EmptyList.f;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = -1;
        } else {
            this.f = i3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonBluetoothDevice)) {
            return false;
        }
        CommonBluetoothDevice commonBluetoothDevice = (CommonBluetoothDevice) obj;
        return Intrinsics.a(this.a, commonBluetoothDevice.a) && Intrinsics.a(this.b, commonBluetoothDevice.b) && this.c == commonBluetoothDevice.c && Intrinsics.a(this.d, commonBluetoothDevice.d) && Intrinsics.a(this.e, commonBluetoothDevice.e) && this.f == commonBluetoothDevice.f && Intrinsics.a(this.g, commonBluetoothDevice.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iF = l.f(this.d, l.a(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.e;
        int iA = l.a(this.f, (iF + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.g;
        return iA + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = l.t("CommonBluetoothDevice(identifier=", this.a, ", name=", this.b, ", rssi=");
        sbT.append(this.c);
        sbT.append(", uuids=");
        sbT.append(this.d);
        sbT.append(", modelId=");
        e3.B(sbT, this.e, ", colorId=", this.f, ", macAddress=");
        return l.p(sbT, this.g, ")");
    }

    public CommonBluetoothDevice(String str, String str2, int i, List list, String str3, String str4) {
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = list;
        this.e = str3;
        this.f = -1;
        this.g = str4;
    }

    public /* synthetic */ CommonBluetoothDevice(String str, String str2, int i, List list, String str3, int i2) {
        this(str, str2, i, (i2 & 8) != 0 ? EmptyList.f : list, (String) null, (i2 & 64) != 0 ? null : str3);
    }
}
