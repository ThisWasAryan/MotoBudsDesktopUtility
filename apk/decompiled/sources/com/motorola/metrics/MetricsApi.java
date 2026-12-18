package com.motorola.metrics;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.implementation.MetricsApiImpl;
import com.motorola.metrics.models.ActivationConfig;
import com.motorola.metrics.models.InstantMetricEntry;
import com.motorola.metrics.models.MetricConfig;
import com.motorola.metrics.models.OptinConfig;
import com.motorola.metrics.models.Token;
import defpackage.y5;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 #2\u00020\u0001:\u0001#J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H&J\u001e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u001cJ \u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u001fH&J \u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"H&¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/MetricsApi;", "", "insertMetric", "", "context", "Landroid/content/Context;", "tag", "", "event", "Lorg/json/JSONObject;", "deviceTs", "", "timeZone", "metricsVersion", "uploadMetricsInstantly", "metricsEntityArray", "", "Lcom/motorola/metrics/models/InstantMetricEntry;", "initialise", "Lcom/motorola/metrics/InitResult;", "config", "Lcom/motorola/metrics/models/MetricConfig;", "token", "Lcom/motorola/metrics/models/Token;", "changeUserConsent", "consentStatus", "", "getUserConsent", "(Landroid/content/Context;)Ljava/lang/Boolean;", "makeOptinRequest", "uniqueIOTKey", "Lcom/motorola/metrics/models/OptinConfig;", "activationAPI", "activationConfig", "Lcom/motorola/metrics/models/ActivationConfig;", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface MetricsApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/motorola/metrics/MetricsApi$Companion;", "", "Lcom/motorola/metrics/MetricsApi;", "c", "Lcom/motorola/metrics/MetricsApi;", "getInstance", "()Lcom/motorola/metrics/MetricsApi;", "instance", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
        public static final MetricsApiImpl b;
        public static final MetricsApiImpl c;

        static {
            MetricsApiImpl metricsApiImpl = b;
            if (metricsApiImpl == null) {
                metricsApiImpl = new MetricsApiImpl();
                DefaultScheduler defaultScheduler = Dispatchers.a;
                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
                JobImpl jobImplA = JobKt.a();
                defaultIoScheduler.getClass();
                metricsApiImpl.b = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA));
                b = metricsApiImpl;
            }
            c = metricsApiImpl;
        }

        @NotNull
        public final MetricsApi getInstance() {
            return c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    static /* synthetic */ InitResult initialise$default(MetricsApi metricsApi, Context context, MetricConfig metricConfig, Token token, int i, Object obj) {
        if (obj != null) {
            y5.s("Super calls with default arguments not supported in this target, function: initialise");
            return null;
        }
        if ((i & 4) != 0) {
            token = null;
        }
        return metricsApi.initialise(context, metricConfig, token);
    }

    void activationAPI(@NotNull Context context, @NotNull String uniqueIOTKey, @NotNull ActivationConfig activationConfig);

    void changeUserConsent(@NotNull Context context, boolean consentStatus);

    @Nullable
    Boolean getUserConsent(@NotNull Context context);

    @NotNull
    InitResult initialise(@NotNull Context context, @NotNull MetricConfig config, @Nullable Token token);

    void insertMetric(@NotNull Context context, @NotNull String tag, @NotNull JSONObject event, long deviceTs, long timeZone, @NotNull String metricsVersion);

    void makeOptinRequest(@NotNull Context context, @NotNull String uniqueIOTKey, @NotNull OptinConfig config);

    void uploadMetricsInstantly(@NotNull Context context, @NotNull List<InstantMetricEntry> metricsEntityArray);
}
