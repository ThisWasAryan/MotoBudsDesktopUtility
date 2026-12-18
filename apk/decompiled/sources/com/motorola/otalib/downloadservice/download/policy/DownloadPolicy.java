package com.motorola.otalib.downloadservice.download.policy;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/downloadservice/download/policy/DownloadPolicy;", "", "DownloadingChoices", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DownloadPolicy {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/downloadservice/download/policy/DownloadPolicy$DownloadingChoices;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class DownloadingChoices {
        public static final /* synthetic */ DownloadingChoices[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        DownloadingChoices EF5;

        static {
            DownloadingChoices[] downloadingChoicesArr = {new DownloadingChoices("WIFI_OK", 0), new DownloadingChoices("WAN_OK", 1), new DownloadingChoices("WIFI_ONLY", 2), new DownloadingChoices("ROAMING", 3), new DownloadingChoices("NO_WAN", 4), new DownloadingChoices("WAN_DISALLOWED", 5), new DownloadingChoices("PEAK_HOUR", 6)};
            f = downloadingChoicesArr;
            g = EnumEntriesKt.a(downloadingChoicesArr);
        }

        public static DownloadingChoices valueOf(String str) {
            return (DownloadingChoices) Enum.valueOf(DownloadingChoices.class, str);
        }

        public static DownloadingChoices[] values() {
            return (DownloadingChoices[]) f.clone();
        }
    }
}
