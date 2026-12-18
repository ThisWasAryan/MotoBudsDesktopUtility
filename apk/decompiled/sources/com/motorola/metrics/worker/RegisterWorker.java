package com.motorola.metrics.worker;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.CancelWorkRunnable;
import com.motorola.metrics.common.FileLogger;
import com.motorola.metrics.common.JsonCodec;
import com.motorola.metrics.common.Logger;
import com.motorola.metrics.common.MetricUploadUtils;
import com.motorola.metrics.common.PreferenceStore;
import com.motorola.metrics.common.Utils;
import com.motorola.metrics.data.RegistrationDataSource;
import com.motorola.metrics.models.BatchConfig;
import com.motorola.metrics.models.BlackList;
import com.motorola.metrics.models.BlackListedVersion;
import com.motorola.metrics.models.MetricConfig;
import com.motorola.metrics.models.RegisterConfig;
import com.motorola.metrics.models.RegisterResponse;
import com.motorola.metrics.models.RegistrationConfigJson;
import com.motorola.metrics.models.UploadBatchMetrics;
import com.motorola.metrics.network.RestApiClient;
import com.motorola.metrics.repository.MetricsRepository;
import defpackage.j;
import defpackage.wa;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/motorola/metrics/worker/RegisterWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RegisterWorker extends CoroutineWorker {
    public final Context g;
    public MetricsRepository h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/worker/RegisterWorker$Companion;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static void a(Context context) {
            context.getClass();
            MetricsRepository metricsRepositoryG = Utils.g(context);
            StringBuilder sb = new StringBuilder("Registration work, enqueue()  with repeatInterval ");
            RegistrationDataSource registrationDataSource = metricsRepositoryG.c;
            sb.append(registrationDataSource.a().getLong("registration_repeat_interval", 168L));
            sb.append(" hours with package: ");
            sb.append(context.getPackageName());
            String string = sb.toString();
            String strA = Logger.a();
            Log.d(strA, string);
            ContextScope contextScope = FileLogger.a;
            FileLogger.b(context, strA + " DEBUG: " + string);
            Constraints.Builder builder = new Constraints.Builder();
            builder.b();
            Constraints constraintsA = builder.a();
            PeriodicWorkRequest.Builder builder2 = (PeriodicWorkRequest.Builder) new PeriodicWorkRequest.Builder(RegisterWorker.class, registrationDataSource.a().getLong("registration_repeat_interval", 168L), TimeUnit.HOURS).e(0L, TimeUnit.MINUTES);
            builder2.c.constraints = constraintsA;
            PeriodicWorkRequest periodicWorkRequest = (PeriodicWorkRequest) ((PeriodicWorkRequest.Builder) builder2.d(1L)).a();
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
            workManagerImplC.getClass();
            workManagerImplC.b("registration_config_worker", ExistingPeriodicWorkPolicy.g, periodicWorkRequest);
            Utils.i(context, "registration_config_worker");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // androidx.work.CoroutineWorker
    public final Object b(Continuation continuation) {
        RegisterWorker$doWork$1 registerWorker$doWork$1;
        if (continuation instanceof RegisterWorker$doWork$1) {
            registerWorker$doWork$1 = (RegisterWorker$doWork$1) continuation;
            int i = registerWorker$doWork$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                registerWorker$doWork$1.k = i - Integer.MIN_VALUE;
            } else {
                registerWorker$doWork$1 = new RegisterWorker$doWork$1(this, (ContinuationImpl) continuation);
            }
        } else {
            registerWorker$doWork$1 = new RegisterWorker$doWork$1(this, (ContinuationImpl) continuation);
        }
        Object obj = registerWorker$doWork$1.i;
        Object obj2 = CoroutineSingletons.f;
        int i2 = registerWorker$doWork$1.k;
        Context context = this.g;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.b(obj);
                    return obj;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
            String str = "Inside register doWork with package: " + context.getPackageName();
            String strA = Logger.a();
            Log.d(strA, str);
            ContextScope contextScope = FileLogger.a;
            FileLogger.b(context, strA + " DEBUG: " + str);
            this.h = Utils.g(context);
            registerWorker$doWork$1.k = 1;
            Object objC = c(registerWorker$doWork$1);
            return objC == obj2 ? obj2 : objC;
        } catch (Exception e) {
            String str2 = "Exception in RegisterWorker, " + e + ", retrying";
            String strA2 = Logger.a();
            Log.e(strA2, str2);
            if (context != null) {
                ContextScope contextScope2 = FileLogger.a;
                wa.l(context, strA2, " ERROR: ", str2);
            }
            return new ListenableWorker.Result.Retry();
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0339  */
    /* JADX WARN: Code duplicated, block: B:125:0x035b  */
    /* JADX WARN: Code duplicated, block: B:128:0x036a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0113  */
    /* JADX WARN: Code duplicated, block: B:71:0x0229  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(ContinuationImpl continuationImpl) {
        RegisterWorker$registerRequest$1 registerWorker$registerRequest$1;
        RegisterResponse registerResponse;
        String str;
        String strA;
        String strA2;
        Long lC;
        long jLongValue;
        String strA3;
        MetricsRepository metricsRepository;
        MetricsRepository metricsRepository2;
        BatchConfig row;
        if (continuationImpl instanceof RegisterWorker$registerRequest$1) {
            registerWorker$registerRequest$1 = (RegisterWorker$registerRequest$1) continuationImpl;
            int i = registerWorker$registerRequest$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                registerWorker$registerRequest$1.k = i - Integer.MIN_VALUE;
            } else {
                registerWorker$registerRequest$1 = new RegisterWorker$registerRequest$1(this, continuationImpl);
            }
        } else {
            registerWorker$registerRequest$1 = new RegisterWorker$registerRequest$1(this, continuationImpl);
        }
        Object objD = registerWorker$registerRequest$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = registerWorker$registerRequest$1.k;
        Context context = this.g;
        if (i2 == 0) {
            ResultKt.b(objD);
            MetricsRepository metricsRepository3 = this.h;
            MetricConfig metricConfigC = metricsRepository3 != null ? metricsRepository3.c(context) : null;
            if (metricConfigC == null) {
                String strA4 = Logger.a();
                Log.d(strA4, "Config is empty, can't upload");
                if (context != null) {
                    ContextScope contextScope = FileLogger.a;
                    FileLogger.b(context, strA4.concat(" DEBUG: Config is empty, can't upload"));
                }
                return new ListenableWorker.Result.Retry();
            }
            String strA5 = Logger.a();
            Log.d(strA5, "sending request..");
            if (context != null) {
                ContextScope contextScope2 = FileLogger.a;
                FileLogger.b(context, strA5.concat(" DEBUG: sending request.."));
            }
            MetricsRepository metricsRepository4 = this.h;
            if (metricsRepository4 != null) {
                context.getClass();
                String strB = Utils.b(context);
                String appVersion = metricConfigC.getAppVersion();
                String userType = metricConfigC.getUserType();
                String environment = metricConfigC.getEnvironment();
                String operatingSystem = metricConfigC.getOperatingSystem();
                String project = metricConfigC.getProject();
                String platform = metricConfigC.getPlatform();
                String string = Utils.g(context).c.a().getString("last_registration_time", "0");
                RegisterConfig registerConfig = new RegisterConfig(strB, project, appVersion, environment, userType, platform, operatingSystem, string != null ? Long.valueOf(Long.parseLong(string)) : null, Utils.e(context), Utils.g(context).f() + System.currentTimeMillis());
                registerWorker$registerRequest$1.k = 1;
                String str2 = "registrationPayload " + registerConfig;
                if (Logger.a) {
                    String strA6 = Logger.a();
                    Log.i(strA6, str2);
                    ContextScope contextScope3 = FileLogger.a;
                    wa.l(context, strA6, " SENSITIVE: ", str2);
                }
                Json json = JsonCodec.a;
                String strB2 = JsonCodec.b(RegisterConfig.INSTANCE.serializer(), registerConfig);
                Lazy lazy = RestApiClient.b;
                objD = RestApiClient.Companion.a().d(metricsRepository4.e(), Utils.a(context, strB2), strB2, registerWorker$registerRequest$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                registerResponse = null;
            }
            str = "Registration response " + registerResponse;
            strA = Logger.a();
            Log.i(strA, str);
            if (context != null) {
                ContextScope contextScope4 = FileLogger.a;
                wa.l(context, strA, " INFO: ", str);
            }
            if (registerResponse != null || !registerResponse.getSuccess()) {
                strA2 = Logger.a();
                Log.d(strA2, "Registration request failed, Retrying...");
                if (context != null) {
                    ContextScope contextScope5 = FileLogger.a;
                    FileLogger.b(context, strA2.concat(" DEBUG: Registration request failed, Retrying..."));
                }
                if (registerResponse != null && (lC = registerResponse.getServerTs()) != null) {
                    jLongValue = lC.longValue();
                    strA3 = Logger.a();
                    Log.i(strA3, "Registration authentication is invalid, updating server timestamp diff");
                    if (context != null) {
                        ContextScope contextScope6 = FileLogger.a;
                        FileLogger.b(context, strA3.concat(" INFO: Registration authentication is invalid, updating server timestamp diff"));
                    }
                    metricsRepository = this.h;
                    if (metricsRepository != null) {
                        metricsRepository.o(jLongValue - System.currentTimeMillis());
                    }
                }
                return new ListenableWorker.Result.Retry();
            }
            String str3 = "Registration request success " + registerResponse;
            String strA7 = Logger.a();
            Log.d(strA7, str3);
            if (context != null) {
                ContextScope contextScope7 = FileLogger.a;
                wa.l(context, strA7, " DEBUG: ", str3);
            }
            RegistrationConfigJson registrationConfigJsonA = registerResponse.getConfig();
            Long lB = registerResponse.getLast_updated_time();
            if (registrationConfigJsonA != null && lB != null && (metricsRepository2 = this.h) != null) {
                RegistrationDataSource registrationDataSource = metricsRepository2.c;
                context.getClass();
                MetricUploadUtils metricUploadUtilsA = MetricUploadUtils.Companion.a(context);
                Long lH = registrationConfigJsonA.getNo_of_instant_metrics_per_day();
                metricUploadUtilsA.a().edit().putLong("max_instant_metrics_per_day", lH != null ? lH.longValue() : 5L).commit();
                BlackList blackListE = registrationConfigJsonA.getBlacklist();
                String str4 = "Metrics blacklist " + blackListE;
                String strA8 = Logger.a();
                Log.d(strA8, str4);
                ContextScope contextScope8 = FileLogger.a;
                wa.l(context, strA8, " DEBUG: ", str4);
                if (blackListE != null) {
                    if (blackListE.getIsProjectBlacklisted() != null) {
                        metricsRepository2.n(blackListE.getIsProjectBlacklisted().booleanValue());
                    } else {
                        metricsRepository2.n(false);
                    }
                    List blacklistedVersions = blackListE.getBlacklistedVersions();
                    metricsRepository2.m(blacklistedVersions != null ? (BlackListedVersion[]) blacklistedVersions.toArray(new BlackListedVersion[0]) : null);
                } else {
                    metricsRepository2.n(false);
                    metricsRepository2.m(null);
                }
                registrationDataSource.c("auth", registrationConfigJsonA.getAuth_request_limit());
                registrationDataSource.c("optin", registrationConfigJsonA.getOptin_request_limit());
                registrationDataSource.c("activation", registrationConfigJsonA.getActivation_request_limit());
                registrationDataSource.c("user_consent", registrationConfigJsonA.getUser_consent_request_limit());
                registrationDataSource.b("auth", registrationConfigJsonA.getAuth_request_interval_days());
                registrationDataSource.b("activation", registrationConfigJsonA.getActivation_request_interval_days());
                registrationDataSource.b("optin", registrationConfigJsonA.getOptin_request_interval_days());
                registrationDataSource.b("user_consent", registrationConfigJsonA.getUser_consent_request_interval_days());
                PreferenceStore preferenceStore = metricsRepository2.b.a;
                preferenceStore.getClass();
                if (Intrinsics.a(preferenceStore.a.getString("operating_system", null), "AndroidCN")) {
                    UploadBatchMetrics uploadBatchMetricsL = registrationConfigJsonA.getUpload_batch_metrics();
                    if (uploadBatchMetricsL != null) {
                        row = uploadBatchMetricsL.getPRC();
                    } else {
                        row = null;
                    }
                } else {
                    UploadBatchMetrics uploadBatchMetricsL2 = registrationConfigJsonA.getUpload_batch_metrics();
                    if (uploadBatchMetricsL2 != null) {
                        row = uploadBatchMetricsL2.getROW();
                    } else {
                        row = null;
                    }
                }
                Long size = row != null ? row.getSize() : null;
                registrationDataSource.a().edit().putLong("metric_batch_size", size != null ? size.longValue() : 819200L).commit();
                Long waitTime = row != null ? row.getWaitTime() : null;
                registrationDataSource.a().edit().putLong("metric_batch_wait_time", waitTime != null ? waitTime.longValue() : 500L).commit();
                Integer limit = row != null ? row.getLimit() : null;
                registrationDataSource.a().edit().putInt("metric_batch_limit", limit != null ? limit.intValue() : 5).commit();
                Long lK = registrationConfigJsonA.getRegistration_period();
                registrationDataSource.a().edit().putLong("registration_repeat_interval", lK != null ? lK.longValue() : 168L).commit();
                Long lG = registrationConfigJsonA.getDaily_metric_worker_repeat_interval();
                registrationDataSource.a().edit().putLong("metric_repeat_interval", lG != null ? lG.longValue() : 24L).commit();
                Companion.a(context);
                Long lF = registrationConfigJsonA.getConfig_version();
                registrationDataSource.a().edit().putLong("metrics_config_version", lF != null ? lF.longValue() : 0L).commit();
                registrationDataSource.a().edit().putString("last_registration_time", String.valueOf(lB.longValue())).commit();
                if (!metricsRepository2.g() || metricsRepository2.d()) {
                    WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
                    workManagerImplC.getClass();
                    CancelWorkRunnable.c(workManagerImplC, "periodic_metrics_upload_worker");
                } else {
                    DailyMetricsUploadWorker.Companion.a(context);
                }
            }
            return ListenableWorker.Result.a();
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(objD);
        registerResponse = (RegisterResponse) objD;
        str = "Registration response " + registerResponse;
        strA = Logger.a();
        Log.i(strA, str);
        if (context != null) {
            ContextScope contextScope9 = FileLogger.a;
            wa.l(context, strA, " INFO: ", str);
        }
        if (registerResponse != null) {
        }
        strA2 = Logger.a();
        Log.d(strA2, "Registration request failed, Retrying...");
        if (context != null) {
            ContextScope contextScope10 = FileLogger.a;
            FileLogger.b(context, strA2.concat(" DEBUG: Registration request failed, Retrying..."));
        }
        if (registerResponse != null) {
            jLongValue = lC.longValue();
            strA3 = Logger.a();
            Log.i(strA3, "Registration authentication is invalid, updating server timestamp diff");
            if (context != null) {
                ContextScope contextScope11 = FileLogger.a;
                FileLogger.b(context, strA3.concat(" INFO: Registration authentication is invalid, updating server timestamp diff"));
            }
            metricsRepository = this.h;
            if (metricsRepository != null) {
                metricsRepository.o(jLongValue - System.currentTimeMillis());
            }
        }
        return new ListenableWorker.Result.Retry();
    }
}
