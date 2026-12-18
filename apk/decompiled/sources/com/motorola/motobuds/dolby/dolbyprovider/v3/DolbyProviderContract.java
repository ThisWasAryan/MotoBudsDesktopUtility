package com.motorola.motobuds.dolby.dolbyprovider.v3;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class DolbyProviderContract {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class DolbyProfileSettings {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class IntelligentEqualizerPresets {
            public static final /* synthetic */ IntelligentEqualizerPresets[] f = {new IntelligentEqualizerPresets("OFF", 0), new IntelligentEqualizerPresets("OPEN", 1), new IntelligentEqualizerPresets("RICH", 2), new IntelligentEqualizerPresets("FOCUSED", 3)};

            /* JADX INFO: Fake field, exist only in values array */
            IntelligentEqualizerPresets EF5;

            public static IntelligentEqualizerPresets valueOf(String str) {
                return (IntelligentEqualizerPresets) Enum.valueOf(IntelligentEqualizerPresets.class, str);
            }

            public static IntelligentEqualizerPresets[] values() {
                return (IntelligentEqualizerPresets[]) f.clone();
            }
        }

        static {
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile/eq_gain");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile/vl");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile/speaker_sv");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile/headphone_sv");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile/de");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile/ieq");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile/reset");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile/reset_eq_gain");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile/is_modified");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class DolbyState {
        public static final Uri a = Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/status");
        public static final Uri b = Uri.parse("content://com.dolby.daxservice.dolbyprovider/dolby_version");
        public static final Uri c;
        public static final String d;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public interface AudioProfiles {
        }

        static {
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/is_mono_speaker");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/active");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/default_profile");
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/profile");
            c = Uri.parse("content://com.dolby.daxservice.dolbyprovider/3/supported_profiles");
            d = "1";
        }
    }
}
