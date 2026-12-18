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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/motorola/uxcore/sdk/model/AllDeviceEvents;", "", "event", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "GESTURE_TRIGGER", "PAUSE_TRIGGER", "RESUME_TRIGGER", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public enum AllDeviceEvents {
    GESTURE_TRIGGER("GESTURE_TRIGGER"),
    PAUSE_TRIGGER("PAUSE_TRIGGER"),
    RESUME_TRIGGER("RESUME_TRIGGER");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(values());

    @NotNull
    private final String event;

    AllDeviceEvents(String str) {
        this.event = str;
    }

    @NotNull
    public static EnumEntries<AllDeviceEvents> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getEvent() {
        return this.event;
    }
}
