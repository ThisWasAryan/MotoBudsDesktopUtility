package com.motorola.buds.core.metrics;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.prefs.MetricsPreferences;
import com.motorola.budslib.kmp.BudsLogger;
import defpackage.g8;
import defpackage.j;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/metrics/MetricsManager;", "", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetricsManager {
    public static final Object p = new Object();
    public static MetricsManager q;
    public final BudsCore a;
    public final MetricsPreferences b;
    public final MetricsPlatformProxy c;
    public final ContextScope d;
    public final Json e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final long k;
    public final MutexImpl l;
    public final Object m;
    public final LinkedHashMap n;
    public final MutexImpl o;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u00060\u0001j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/motorola/buds/core/metrics/MetricsManager$Companion;", "", "", "METRICS_VERSION", "Ljava/lang/String;", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "lock", "Ljava/lang/Object;", "Lcom/motorola/buds/core/metrics/MetricsManager;", "instance", "Lcom/motorola/buds/core/metrics/MetricsManager;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    public MetricsManager(BudsCore budsCore, MetricsPreferences metricsPreferences, MetricsPlatformProxy metricsPlatformProxy) {
        this.a = budsCore;
        this.b = metricsPreferences;
        this.c = metricsPlatformProxy;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        CompletableJob completableJobB = SupervisorKt.b();
        defaultScheduler.getClass();
        this.d = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultScheduler, completableJobB));
        this.e = JsonKt.a(new g8(19));
        this.f = "motoBuds";
        this.g = "BUDS_DAILY_STATS";
        this.h = "BUDS_FIRMWARE_DATA";
        this.i = "BUDS_GEMINI_ASSISTANT";
        this.j = "BUDS_SIRI_STATS";
        this.k = 86400000L;
        this.l = new MutexImpl();
        this.m = new Object();
        this.n = new LinkedHashMap();
        this.o = new MutexImpl();
        new MutexImpl();
    }

    public static final String a(MetricsManager metricsManager, String str, int i, String str2) {
        MetricsPlatformProxy metricsPlatformProxy = metricsManager.c;
        String language = Locale.getDefault().getLanguage();
        if (language == null) {
            language = "en";
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.c(jsonObjectBuilder, "locale", language);
        JsonElementBuildersKt.c(jsonObjectBuilder, "commercial_name", str2);
        JsonElementBuildersKt.c(jsonObjectBuilder, "buds_color_id", str);
        JsonElementBuildersKt.c(jsonObjectBuilder, "buds_channel_id", String.valueOf(i));
        JsonObject jsonObjectA = jsonObjectBuilder.a();
        Json json = metricsManager.e;
        json.getClass();
        return json.b(JsonObject.INSTANCE.serializer(), jsonObjectA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(MetricsManager metricsManager, ContinuationImpl continuationImpl) {
        MetricsManager$loadActivationRegistry$1 metricsManager$loadActivationRegistry$1;
        metricsManager.getClass();
        if (continuationImpl instanceof MetricsManager$loadActivationRegistry$1) {
            metricsManager$loadActivationRegistry$1 = (MetricsManager$loadActivationRegistry$1) continuationImpl;
            int i = metricsManager$loadActivationRegistry$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                metricsManager$loadActivationRegistry$1.k = i - Integer.MIN_VALUE;
            } else {
                metricsManager$loadActivationRegistry$1 = new MetricsManager$loadActivationRegistry$1(metricsManager, continuationImpl);
            }
        } else {
            metricsManager$loadActivationRegistry$1 = new MetricsManager$loadActivationRegistry$1(metricsManager, continuationImpl);
        }
        Object objO = metricsManager$loadActivationRegistry$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = metricsManager$loadActivationRegistry$1.k;
        try {
            if (i2 == 0) {
                ResultKt.b(objO);
                MetricsPreferences metricsPreferences = metricsManager.b;
                metricsManager$loadActivationRegistry$1.k = 1;
                objO = FlowKt.o(metricsPreferences.d, metricsManager$loadActivationRegistry$1);
                if (objO == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(objO);
            }
            Json json = metricsManager.e;
            json.getClass();
            return (Map) json.a(new LinkedHashMapSerializer(StringSerializer.a, BooleanSerializer.a), (String) objO);
        } catch (Exception unused) {
            return new LinkedHashMap();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(MetricsManager metricsManager, ContinuationImpl continuationImpl) {
        MetricsManager$loadOptinRegistry$1 metricsManager$loadOptinRegistry$1;
        metricsManager.getClass();
        if (continuationImpl instanceof MetricsManager$loadOptinRegistry$1) {
            metricsManager$loadOptinRegistry$1 = (MetricsManager$loadOptinRegistry$1) continuationImpl;
            int i = metricsManager$loadOptinRegistry$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                metricsManager$loadOptinRegistry$1.k = i - Integer.MIN_VALUE;
            } else {
                metricsManager$loadOptinRegistry$1 = new MetricsManager$loadOptinRegistry$1(metricsManager, continuationImpl);
            }
        } else {
            metricsManager$loadOptinRegistry$1 = new MetricsManager$loadOptinRegistry$1(metricsManager, continuationImpl);
        }
        Object objO = metricsManager$loadOptinRegistry$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = metricsManager$loadOptinRegistry$1.k;
        try {
            if (i2 == 0) {
                ResultKt.b(objO);
                MetricsPreferences metricsPreferences = metricsManager.b;
                metricsManager$loadOptinRegistry$1.k = 1;
                objO = FlowKt.o(metricsPreferences.e, metricsManager$loadOptinRegistry$1);
                if (objO == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(objO);
            }
            Json json = metricsManager.e;
            json.getClass();
            StringSerializer stringSerializer = StringSerializer.a;
            return (Map) json.a(new LinkedHashMapSerializer(stringSerializer, stringSerializer), (String) objO);
        } catch (Exception unused) {
            return new LinkedHashMap();
        }
    }

    public final void e(String str, int i, String str2, String str3, String str4) {
        str2.getClass();
        str3.getClass();
        if (StringsKt.B(str) || StringsKt.B(str2)) {
            Log.e("MetricsManager", "activateDevice: Invalid parameters (serialNumber or modelId is blank). Skipping.", null);
        } else {
            BuildersKt.c(this.d, null, null, new MetricsManager$activateDevice$1(this, str, str2, str3, i, str4, null), 3);
        }
    }

    public final void f(Object obj) {
        BuildersKt.c(this.d, null, null, new MetricsManager$checkAndFlush$1(this, obj, null), 3);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final BudsCore getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final MetricsPreferences getB() {
        return this.b;
    }

    public final void i(Attributes attributes, String str) {
        str.getClass();
        attributes.getClass();
        BuildersKt.c(this.d, null, null, new MetricsRecorderKt$recordIncrement$1(this, str, attributes, null), 3);
    }

    public final void j(String str, String str2, boolean z) {
        if (!StringsKt.S("Android", "Android", true)) {
            BudsLogger.a("MetricsManager", "recordGeminiAction skipped: Gemini metrics are Android-only.");
        } else {
            BuildersKt.c(this.d, null, null, new MetricsManager$recordGeminiAction$1(this, str, str2, z, null), 3);
        }
    }

    public final void k(String str, String str2, String str3, String str4, int i, String str5) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        if (StringsKt.B(str) || StringsKt.B(str2)) {
            Log.e("MetricsManager", "setDeviceOptin: Invalid parameters (serialNumber or modelId is blank). Skipping.", null);
        } else {
            BuildersKt.c(this.d, null, null, new MetricsManager$setDeviceOptin$1(this, str, str2, str4, i, str5, str3, null), 3);
        }
    }

    public final void l(String str, Attributes attributes, int i) {
        str.getClass();
        attributes.getClass();
        BuildersKt.c(this.d, null, null, new MetricsRecorderKt$recordStateChange$1(this, str, attributes, i, null), 3);
    }

    public final void m(String str, Attributes attributes, String str2) {
        str.getClass();
        attributes.getClass();
        BuildersKt.c(this.d, null, null, new MetricsRecorderKt$recordStateChange$2(this, str, attributes, str2, null), 3);
    }

    public final void n(boolean z) {
        BuildersKt.c(this.d, null, null, new MetricsManager$updateUserConsent$1(this, z, null), 3);
    }
}
