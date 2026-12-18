package com.motorola.dfulib.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/dfulib/sdk/DeviceProtocol;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DeviceProtocol {
    public static final DeviceProtocol f;
    public static final DeviceProtocol g;
    public static final /* synthetic */ DeviceProtocol[] h;
    public static final /* synthetic */ EnumEntries i;

    /* JADX INFO: Fake field, exist only in values array */
    DeviceProtocol EF0;

    static {
        DeviceProtocol deviceProtocol = new DeviceProtocol("PROTOCOL_UNKNOWN", 0);
        DeviceProtocol deviceProtocol2 = new DeviceProtocol("PROTOCOL_BLE", 1);
        f = deviceProtocol2;
        DeviceProtocol deviceProtocol3 = new DeviceProtocol("PROTOCOL_SPP", 2);
        g = deviceProtocol3;
        DeviceProtocol[] deviceProtocolArr = {deviceProtocol, deviceProtocol2, deviceProtocol3, new DeviceProtocol("PROTOCOL_BLE_SPP", 3)};
        h = deviceProtocolArr;
        i = EnumEntriesKt.a(deviceProtocolArr);
    }

    public static DeviceProtocol valueOf(String str) {
        return (DeviceProtocol) Enum.valueOf(DeviceProtocol.class, str);
    }

    public static DeviceProtocol[] values() {
        return (DeviceProtocol[]) h.clone();
    }
}
