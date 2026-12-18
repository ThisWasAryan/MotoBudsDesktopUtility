package com.motorola.uxcore.sdk.model;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/motorola/uxcore/sdk/model/Capability;", "", "(Ljava/lang/String;I)V", "DISPLAY", "CAMERA", "MIC", "SPEAKER", "GPS", "BLUETOOTH", "WIFI", "NFC", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public enum Capability {
    DISPLAY,
    CAMERA,
    MIC,
    SPEAKER,
    GPS,
    BLUETOOTH,
    WIFI,
    NFC;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(values());

    @NotNull
    public static EnumEntries<Capability> getEntries() {
        return $ENTRIES;
    }
}
