package com.moto.smartconnect.iot.provider;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class IotProviderConstant {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class IotColumn {
        public static final String[] a = {"address", "model_Id", "color", "ui_style", "template", "image", "title", "subTitle", "status", "battery_icon", "battery_level", "intent_type", "intent_action", "intent_package", "intent_class", "extra_type", "extra_key", "extra_value", "text1", "text2", "text3", "text4", "text5", "text6", "text7", "text8", "text9", "text10", "text11", "text12", "text13", "text14", "text15", "text16", "text17", "text18", "text19", "text20"};
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Status {
        public static final /* synthetic */ Status[] f = {new Status("UNKNOWN", 0), new Status("AVAILABLE", 1), new Status("UNAVAILABLE", 2), new Status("SYNCING", 3), new Status("DISCONNECTED", 4), new Status("CONNECTING", 5), new Status("CONNECTED", 6)};

        /* JADX INFO: Fake field, exist only in values array */
        Status EF5;

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) f.clone();
        }
    }
}
