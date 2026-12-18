package com.motorola.metrics.common;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.i8;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/common/MetricUploadUtils;", "", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetricUploadUtils {
    public static MetricUploadUtils c;
    public final String a;
    public final Lazy b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/metrics/common/MetricUploadUtils$Companion;", "", "Lcom/motorola/metrics/common/MetricUploadUtils;", "inst", "Lcom/motorola/metrics/common/MetricUploadUtils;", "", "DEFAULT_MAX_INSTANT_METRICS_PER_DAY", "J", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static MetricUploadUtils a(Context context) {
            context.getClass();
            MetricUploadUtils metricUploadUtils = MetricUploadUtils.c;
            if (metricUploadUtils != null) {
                return metricUploadUtils;
            }
            MetricUploadUtils metricUploadUtils2 = new MetricUploadUtils(context);
            MetricUploadUtils.c = metricUploadUtils2;
            return metricUploadUtils2;
        }
    }

    public MetricUploadUtils(Context context) {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).format(new Date());
        str.getClass();
        this.a = str;
        this.b = LazyKt.b(new i8(context, 1));
    }

    public final SharedPreferences a() {
        return (SharedPreferences) this.b.getValue();
    }
}
