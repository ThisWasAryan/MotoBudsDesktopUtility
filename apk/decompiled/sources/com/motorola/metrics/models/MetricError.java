package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/models/MetricError;", "", "AUTH_IN_PROGRESS", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MetricError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MetricError[] $VALUES;
    public static final MetricError AUTH_IN_PROGRESS;

    static {
        MetricError metricError = new MetricError("AUTH_IN_PROGRESS", 0);
        AUTH_IN_PROGRESS = metricError;
        MetricError[] metricErrorArr = {metricError};
        $VALUES = metricErrorArr;
        $ENTRIES = EnumEntriesKt.a(metricErrorArr);
    }

    public static MetricError valueOf(String str) {
        return (MetricError) Enum.valueOf(MetricError.class, str);
    }

    public static MetricError[] values() {
        return (MetricError[]) $VALUES.clone();
    }
}
