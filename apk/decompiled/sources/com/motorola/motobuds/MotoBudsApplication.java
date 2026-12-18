package com.motorola.motobuds;

import android.content.ComponentName;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.Log;
import androidx.appfunctions.service.AppFunctionConfiguration;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.work.Configuration;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.impl.WorkManagerImpl;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.firmware.FirmwareUtilsKt;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.buds.core.metrics.MetricsPlatformProxy;
import com.motorola.buds.core.utils.PlatformContextHolder;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.metrics.MetricsApi;
import com.motorola.metrics.models.MetricConfig;
import com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions;
import com.motorola.motobuds.cloudcmf.DailyFeatureSyncWorker;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.metrics.MetricsUtils;
import com.motorola.motobuds.reflect.SystemProperties;
import com.motorola.motobuds.widget.BudsResizeWidgetProvider;
import dagger.hilt.android.HiltAndroidApp;
import defpackage.o;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/motobuds/MotoBudsApplication;", "Landroid/app/Application;", "Landroidx/work/Configuration$Provider;", "Landroidx/appfunctions/service/AppFunctionConfiguration$Provider;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@HiltAndroidApp
public final class MotoBudsApplication extends Hilt_MotoBudsApplication implements Configuration.Provider, AppFunctionConfiguration.Provider {
    public static final String m;
    public DeviceStateAppFunctions h;
    public HiltWorkerFactory i;
    public BudsFeatureManager j;
    public MotoBudsPreferencesManager k;
    public PackageInfo l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/MotoBudsApplication$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        m = Logger.Companion.a();
    }

    @Override // androidx.appfunctions.service.AppFunctionConfiguration.Provider
    public final AppFunctionConfiguration a() {
        AppFunctionConfiguration.Builder builder = new AppFunctionConfiguration.Builder();
        o oVar = new o(22, this);
        TypeIntrinsics.c(0, oVar);
        LinkedHashMap linkedHashMap = builder.a;
        linkedHashMap.put(DeviceStateAppFunctions.class, oVar);
        return new AppFunctionConfiguration(MapsKt.m(linkedHashMap));
    }

    @Override // androidx.work.Configuration.Provider
    public final Configuration b() {
        Configuration.Builder builder = new Configuration.Builder();
        HiltWorkerFactory hiltWorkerFactory = this.i;
        if (hiltWorkerFactory != null) {
            builder.a = hiltWorkerFactory;
            return new Configuration(builder);
        }
        Intrinsics.f("workerFactory");
        throw null;
    }

    @Override // com.motorola.motobuds.Hilt_MotoBudsApplication, android.app.Application
    public final void onCreate() {
        boolean zEquals;
        super.onCreate();
        try {
            String absolutePath = getCacheDir().getAbsolutePath();
            absolutePath.getClass();
            BudsCore.Companion.b(this, absolutePath);
        } catch (Exception e) {
            Log.e(m, "Failed to initialize BudsCore", e);
        }
        BudsFeatureManager budsFeatureManager = this.j;
        if (budsFeatureManager == null) {
            Intrinsics.f("budsFeatureManager");
            throw null;
        }
        budsFeatureManager.b.f();
        Set set = Utils.a;
        boolean zW = Utils.w();
        String str = Build.MANUFACTURER;
        str.getClass();
        String lowerCase = StringsKt.f0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (lowerCase.equals("motorola")) {
            String str2 = SystemProperties.a;
            zEquals = SystemProperties.Companion.a("ro.product.is_production", "").equals("true");
        } else {
            zEquals = true;
        }
        FirmwareUtilsKt.a = zW;
        FirmwareUtilsKt.b = zEquals;
        this.l = getPackageManager().getPackageInfo(getPackageName(), 0);
        boolean z = Logger.a;
        String strA = Logger.Companion.a();
        PackageInfo packageInfo = this.l;
        Log.i(strA, "App version " + (packageInfo != null ? packageInfo.versionName : null));
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.k;
        if (motoBudsPreferencesManager == null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        boolean zA = Intrinsics.a(motoBudsPreferencesManager.h(), "user_stats_granted");
        MetricsUtils.b(this, zA);
        Log.i(MetricsUtils.a, "init metrics delegate: " + zA);
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        metricsManagerA.getClass();
        boolean z2 = FirmwareUtilsKt.b;
        MetricsPlatformProxy metricsPlatformProxy = metricsManagerA.c;
        String strA2 = MetricsPlatformProxy.a();
        String str3 = metricsManagerA.f;
        String str4 = z2 ? "prod" : "df";
        String str5 = z2 ? "PRODUCTION" : "STAGING";
        String str6 = FirmwareUtilsKt.a ? "AndroidCN" : "Android";
        str3.getClass();
        metricsPlatformProxy.a = str3;
        metricsPlatformProxy.b = str6;
        MetricsApi.INSTANCE.getInstance().initialise(PlatformContextHolder.a(), new MetricConfig(str3, strA2, str4, str5, str6), null);
        BudsLogger.a("MetricsManager", "MetricsSDK successfully initialised (OS: " + (FirmwareUtilsKt.a ? "AndroidCN" : "Android") + ")");
        BudsCore.Companion.a().a().n(zA);
        ComponentName componentName = new ComponentName(this, (Class<?>) BudsResizeWidgetProvider.class);
        if (Utils.t()) {
            getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
        } else {
            getPackageManager().setComponentEnabledSetting(componentName, 2, 1);
        }
        if (getResources().getBoolean(R.bool.IS_FEATURE_NEW_MODEL_CLOUD_SUPPORT)) {
            Constraints.Builder builder = new Constraints.Builder();
            builder.b();
            Constraints constraintsA = builder.a();
            PeriodicWorkRequest.Builder builder2 = new PeriodicWorkRequest.Builder(DailyFeatureSyncWorker.class, 7L, TimeUnit.DAYS);
            builder2.c.constraints = constraintsA;
            PeriodicWorkRequest periodicWorkRequest = (PeriodicWorkRequest) builder2.a();
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(this);
            workManagerImplC.getClass();
            workManagerImplC.b("DailyFeatureSync", ExistingPeriodicWorkPolicy.f, periodicWorkRequest);
        }
    }
}
