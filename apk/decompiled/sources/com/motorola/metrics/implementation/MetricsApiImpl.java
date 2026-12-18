package com.motorola.metrics.implementation;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.Constraints;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.CancelWorkRunnable;
import com.motorola.metrics.InitResult;
import com.motorola.metrics.MetricsApi;
import com.motorola.metrics.common.FileLogger;
import com.motorola.metrics.common.JsonCodec;
import com.motorola.metrics.common.Logger;
import com.motorola.metrics.common.MetricUploadUtils;
import com.motorola.metrics.common.PreferenceStore;
import com.motorola.metrics.common.Utils;
import com.motorola.metrics.dao.MetricsDao;
import com.motorola.metrics.data.ActivationDataSource;
import com.motorola.metrics.data.MetricsDataSource;
import com.motorola.metrics.data.MigrateDataSource;
import com.motorola.metrics.data.OptinDataSource;
import com.motorola.metrics.data.RegistrationDataSource;
import com.motorola.metrics.data.SettingsDataSource;
import com.motorola.metrics.entity.InstantMetricEntity;
import com.motorola.metrics.entity.MetricsEntity;
import com.motorola.metrics.livedata.LiveDataRepo;
import com.motorola.metrics.models.ActivationConfig;
import com.motorola.metrics.models.ActivationSentStatus;
import com.motorola.metrics.models.Environment;
import com.motorola.metrics.models.InstantMetricEntry;
import com.motorola.metrics.models.MetricConfig;
import com.motorola.metrics.models.MetricError;
import com.motorola.metrics.models.OptinConfig;
import com.motorola.metrics.models.OptinSentStatus;
import com.motorola.metrics.models.Token;
import com.motorola.metrics.repository.MetricsRepository;
import com.motorola.metrics.worker.ActivationWorker;
import com.motorola.metrics.worker.AuthWorker;
import com.motorola.metrics.worker.DailyMetricsUploadWorker;
import com.motorola.metrics.worker.OptinWorker;
import com.motorola.metrics.worker.RegisterWorker;
import com.motorola.metrics.worker.UserConsentWorker;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/implementation/MetricsApiImpl;", "Lcom/motorola/metrics/MetricsApi;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetricsApiImpl implements MetricsApi {
    public MetricsRepository a;
    public ContextScope b;

    /* JADX INFO: renamed from: com.motorola.metrics.implementation.MetricsApiImpl$insertMetric$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.metrics.implementation.MetricsApiImpl$insertMetric$1", f = "MetricsApiImpl.kt", l = {161}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ Context k;
        public final /* synthetic */ String l;
        public final /* synthetic */ JSONObject m;
        public final /* synthetic */ long n;
        public final /* synthetic */ long o;
        public final /* synthetic */ String p;
        public final /* synthetic */ MetricsApiImpl q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, String str, JSONObject jSONObject, long j, long j2, String str2, MetricsApiImpl metricsApiImpl, Continuation continuation) {
            super(2, continuation);
            this.k = context;
            this.l = str;
            this.m = jSONObject;
            this.n = j;
            this.o = j2;
            this.p = str2;
            this.q = metricsApiImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objInsertMetrics;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            Context context = this.k;
            if (i == 0) {
                ResultKt.b(obj);
                MetricsDao metricsDaoZ = MetricsRepository.h.a(context).z();
                Json.Default r7 = Json.d;
                String string = this.m.toString();
                string.getClass();
                JsonElement jsonElementC = r7.c(string);
                jsonElementC.getClass();
                MetricsEntity metricsEntity = new MetricsEntity(this.l, (JsonObject) jsonElementC, 0L, System.currentTimeMillis(), this.n, this.o, this.p, 4, null);
                this.j = 1;
                objInsertMetrics = metricsDaoZ.insertMetrics(metricsEntity, this);
                if (objInsertMetrics == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
                objInsertMetrics = obj;
            }
            String strValueOf = String.valueOf(((Number) objInsertMetrics).longValue());
            MetricsRepository metricsRepository = this.q.a;
            if (metricsRepository != null) {
                metricsRepository.t(context, "success", strValueOf, null);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.motorola.metrics.implementation.MetricsApiImpl$uploadMetricsInstantly$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.metrics.implementation.MetricsApiImpl$uploadMetricsInstantly$1", f = "MetricsApiImpl.kt", l = {211}, m = "invokeSuspend", v = 2)
    @SourceDebugExtension
    final class C01701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ Object k;
        public final /* synthetic */ ArrayList l;
        public final /* synthetic */ MetricsApiImpl m;
        public final /* synthetic */ Context n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01701(ArrayList arrayList, MetricsApiImpl metricsApiImpl, Context context, Continuation continuation) {
            super(2, continuation);
            this.l = arrayList;
            this.m = metricsApiImpl;
            this.n = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C01701 c01701 = new C01701(this.l, this.m, this.n, continuation);
            c01701.k = obj;
            return c01701;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C01701) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object failure;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = this.l;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    int i3 = i2 + 1;
                    InstantMetricEntry instantMetricEntry = (InstantMetricEntry) arrayList2.get(i2);
                    try {
                        String tag = instantMetricEntry.getTag();
                        JsonElement jsonElementC = Json.d.c(instantMetricEntry.getEvent());
                        jsonElementC.getClass();
                        failure = new InstantMetricEntity(tag, (JsonObject) jsonElementC, 0L, System.currentTimeMillis(), instantMetricEntry.getDeviceTs(), instantMetricEntry.getTimeZone(), instantMetricEntry.getMetricsVersion(), 4, null);
                    } catch (Throwable th) {
                        failure = new Result.Failure(th);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    InstantMetricEntity instantMetricEntity = (InstantMetricEntity) failure;
                    if (instantMetricEntity != null) {
                        arrayList.add(instantMetricEntity);
                    }
                    i2 = i3;
                }
                MetricsRepository metricsRepository = this.m.a;
                if (metricsRepository != null) {
                    this.k = null;
                    this.j = 1;
                    if (metricsRepository.y(this.n, arrayList, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    @Override // com.motorola.metrics.MetricsApi
    public final void activationAPI(Context context, String str, ActivationConfig activationConfig) {
        context.getClass();
        str.getClass();
        activationConfig.getClass();
        String str2 = "ActivationAPI is called with " + str + " and " + activationConfig;
        String strA = Logger.a();
        Log.d(strA, str2);
        ContextScope contextScope = FileLogger.a;
        wa.l(context, strA, " DEBUG: ", str2);
        if (this.a == null) {
            MetricsRepository metricsRepositoryG = Utils.g(context);
            this.a = metricsRepositoryG;
            String environment = activationConfig.getEnvironment();
            environment.getClass();
            Environment environmentK = MetricsRepository.k(environment);
            if (environmentK != null) {
                metricsRepositoryG.b.a.c("environment", environmentK.name());
            }
        }
        MetricsRepository metricsRepository = this.a;
        if (metricsRepository != null) {
            PreferenceStore preferenceStore = metricsRepository.e.a;
            preferenceStore.getClass();
            if (preferenceStore.a.getString(str, null) == null) {
                String strK = l.k("Doesn't contain activation entry for ", str, ", writing now");
                String strA2 = Logger.a();
                Log.i(strA2, strK);
                FileLogger.b(context, strA2 + " INFO: " + strK);
                MetricsRepository metricsRepository2 = this.a;
                if (metricsRepository2 != null) {
                    ActivationSentStatus activationSentStatus = new ActivationSentStatus(activationConfig, false);
                    PreferenceStore preferenceStore2 = metricsRepository2.e.a;
                    Json json = JsonCodec.a;
                    preferenceStore2.c(str, JsonCodec.b(ActivationSentStatus.INSTANCE.serializer(), activationSentStatus));
                }
                String str3 = "Activation work enqueue() with package: " + context.getPackageName();
                String strA3 = Logger.a();
                Log.d(strA3, str3);
                FileLogger.b(context, strA3 + " DEBUG: " + str3);
                Constraints.Builder builder = new Constraints.Builder();
                builder.b();
                Constraints constraintsA = builder.a();
                OneTimeWorkRequest.Builder builder2 = new OneTimeWorkRequest.Builder(ActivationWorker.class);
                builder2.c.constraints = constraintsA;
                OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) builder2.d(1L)).a();
                WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
                workManagerImplC.getClass();
                workManagerImplC.a("activation_worker", ExistingWorkPolicy.f, oneTimeWorkRequest);
                Utils.i(context, "activation_worker");
                return;
            }
        }
        String strA4 = Logger.a();
        Log.i(strA4, "Activation data already exists, not updating");
        FileLogger.b(context, strA4.concat(" INFO: Activation data already exists, not updating"));
        MetricsRepository metricsRepository3 = this.a;
        if (metricsRepository3 != null) {
            metricsRepository3.q(context, "failure", "DUPLICATE_DATA", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // com.motorola.metrics.MetricsApi
    public final void changeUserConsent(Context context, boolean z) {
        MetricsRepository metricsRepository;
        MetricsRepository metricsRepository2;
        context.getClass();
        if (this.a == null) {
            this.a = Utils.g(context);
        }
        MetricsRepository metricsRepository3 = this.a;
        if (metricsRepository3 != null) {
            PreferenceStore preferenceStore = metricsRepository3.b.a;
            preferenceStore.getClass();
            if (preferenceStore.a.contains("logging_enabled")) {
                metricsRepository = this.a;
                if (metricsRepository != null && z == metricsRepository.g()) {
                    String str = "changeUserConsent " + z + ", no change in value so not updating shared pref";
                    String strA = Logger.a();
                    Log.i(strA, str);
                    ContextScope contextScope = FileLogger.a;
                    wa.l(context, strA, " INFO: ", str);
                    metricsRepository2 = this.a;
                    if (metricsRepository2 != null) {
                        metricsRepository2.x(context, "failure", "DUPLICATE_DATA", null);
                        return;
                    }
                    return;
                }
            }
        } else {
            metricsRepository = this.a;
            if (metricsRepository != null) {
                String str2 = "changeUserConsent " + z + ", no change in value so not updating shared pref";
                String strA2 = Logger.a();
                Log.i(strA2, str2);
                ContextScope contextScope2 = FileLogger.a;
                wa.l(context, strA2, " INFO: ", str2);
                metricsRepository2 = this.a;
                if (metricsRepository2 != null) {
                    metricsRepository2.x(context, "failure", "DUPLICATE_DATA", null);
                    return;
                }
                return;
            }
        }
        String str3 = "changeUserConsent " + z + ", saving to shared pref. Package: " + context.getPackageName();
        String strA3 = Logger.a();
        Log.i(strA3, str3);
        ContextScope contextScope3 = FileLogger.a;
        wa.l(context, strA3, " INFO: ", str3);
        MetricsRepository metricsRepository4 = this.a;
        if (metricsRepository4 != null) {
            metricsRepository4.b.a.b("logging_enabled", z);
        }
        if (z) {
            String strA4 = Logger.a();
            Log.d(strA4, "User consent accepted, scheduling daily job");
            FileLogger.b(context, strA4.concat(" DEBUG: User consent accepted, scheduling daily job"));
            MetricsRepository metricsRepository5 = this.a;
            if (metricsRepository5 != null && !metricsRepository5.d()) {
                DailyMetricsUploadWorker.Companion.a(context);
            }
        } else {
            String strA5 = Logger.a();
            Log.d(strA5, "User consent disabled, cancelling daily and instant metric job and registration job");
            FileLogger.b(context, strA5.concat(" DEBUG: User consent disabled, cancelling daily and instant metric job and registration job"));
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
            workManagerImplC.getClass();
            CancelWorkRunnable.c(workManagerImplC, "periodic_metrics_upload_worker");
            WorkManagerImpl workManagerImplC2 = WorkManagerImpl.c(context);
            workManagerImplC2.getClass();
            CancelWorkRunnable.c(workManagerImplC2, "instant_metric_upload_worker");
        }
        MetricsRepository metricsRepository6 = this.a;
        if (metricsRepository6 != null) {
            metricsRepository6.b.a.b("consent_sent", false);
        }
        UserConsentWorker.Companion.a(context);
    }

    @Override // com.motorola.metrics.MetricsApi
    public final Boolean getUserConsent(Context context) {
        context.getClass();
        MetricsRepository metricsRepository = this.a;
        if (metricsRepository != null) {
            return Boolean.valueOf(metricsRepository.g());
        }
        return null;
    }

    @Override // com.motorola.metrics.MetricsApi
    public final InitResult initialise(Context context, MetricConfig metricConfig, Token token) {
        boolean z;
        MetricsRepository metricsRepository;
        MetricsRepository metricsRepository2;
        Environment environmentK;
        context.getClass();
        metricConfig.getClass();
        MigrateDataSource migrateDataSource = MigrateDataSource.b;
        if (migrateDataSource == null) {
            migrateDataSource = new MigrateDataSource(context);
            MigrateDataSource.b = migrateDataSource;
        }
        Lazy lazy = migrateDataSource.a;
        if (((SharedPreferences) lazy.getValue()).getBoolean("settings_pref_migrated", false)) {
            String strA = Logger.a();
            Log.i(strA, "Settings is already migrated");
            ContextScope contextScope = FileLogger.a;
            FileLogger.b(context, strA.concat(" INFO: Settings is already migrated"));
        } else {
            String strA2 = Logger.a();
            Log.i(strA2, "Migrating the settings datasource");
            ContextScope contextScope2 = FileLogger.a;
            FileLogger.b(context, strA2.concat(" INFO: Migrating the settings datasource"));
            SharedPreferences sharedPreferences = context.getSharedPreferences("settings_preference", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("mot_mc_settings_preference", 0);
            Map<String, ?> all = sharedPreferences.getAll();
            all.getClass();
            if (all.isEmpty()) {
                String strA3 = Logger.a();
                Log.i(strA3, "Old settings pref is not present, so no need to migrate");
                FileLogger.b(context, strA3.concat(" INFO: Old settings pref is not present, so no need to migrate"));
            } else {
                SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                Map<String, ?> all2 = sharedPreferences.getAll();
                all2.getClass();
                for (Map.Entry<String, ?> entry : all2.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    String str = "Migrating " + key + " : " + value;
                    if (Logger.a) {
                        String strA4 = Logger.a();
                        Log.i(strA4, str);
                        ContextScope contextScope3 = FileLogger.a;
                        wa.l(context, strA4, " SENSITIVE: ", str);
                    }
                    if (value instanceof Boolean) {
                        editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        editorEdit.putInt(key, ((Number) value).intValue());
                    } else if (value instanceof Float) {
                        editorEdit.putFloat(key, ((Number) value).floatValue());
                    } else if (value instanceof Long) {
                        editorEdit.putLong(key, ((Number) value).longValue());
                    } else if (value instanceof String) {
                        editorEdit.putString(key, (String) value);
                    } else if (value instanceof Set) {
                        editorEdit.putStringSet(key, (Set) value);
                    }
                }
                editorEdit.commit();
            }
            ((SharedPreferences) lazy.getValue()).edit().putBoolean("settings_pref_migrated", true).commit();
        }
        String str2 = "Initializing android id: " + Utils.b(context) + " with package name : " + context.getPackageName() + " sdkVersion : 01.00.00.41 config " + metricConfig;
        String strA5 = Logger.a();
        Log.d(strA5, str2);
        ContextScope contextScope4 = FileLogger.a;
        FileLogger.b(context, strA5 + " DEBUG: " + str2);
        StringBuilder sb = new StringBuilder("Last daily metric worker execution time ");
        sb.append(MetricUploadUtils.Companion.a(context).a().getLong("last_daily_worker_time", 0L));
        String string = sb.toString();
        String strA6 = Logger.a();
        Log.i(strA6, string);
        FileLogger.b(context, strA6 + " INFO: " + string);
        StringBuilder sb2 = new StringBuilder("Last daily metric network request time ");
        sb2.append(MetricUploadUtils.Companion.a(context).a().getLong("dm_last_request_time", 0L));
        String string2 = sb2.toString();
        String strA7 = Logger.a();
        Log.i(strA7, string2);
        FileLogger.b(context, strA7 + " INFO: " + string2);
        SettingsDataSource settingsDataSourceA = SettingsDataSource.b.a(context);
        PreferenceStore preferenceStore = settingsDataSourceA.a;
        MetricsDataSource metricsDataSourceA = MetricsDataSource.b.a(context);
        RegistrationDataSource registrationDataSource = RegistrationDataSource.c;
        if (registrationDataSource == null) {
            registrationDataSource = new RegistrationDataSource(context);
            RegistrationDataSource.c = registrationDataSource;
        }
        MetricsRepository metricsRepositoryB = MetricsRepository.Companion.b(metricsDataSourceA, settingsDataSourceA, registrationDataSource, OptinDataSource.b.a(context), ActivationDataSource.b.a(context), LiveDataRepo.INSTANCE.getInstance());
        this.a = metricsRepositoryB;
        PreferenceStore preferenceStore2 = metricsRepositoryB.a.a;
        Json json = JsonCodec.a;
        preferenceStore2.c("config", JsonCodec.b(MetricConfig.INSTANCE.serializer(), metricConfig));
        if (this.a == null || (environmentK = MetricsRepository.k(metricConfig.getEnvironment())) == null) {
            z = false;
        } else {
            z = !Intrinsics.a(metricConfig.getEnvironment(), settingsDataSourceA.a().name());
            preferenceStore.c("environment", environmentK.name());
        }
        MetricsRepository metricsRepository3 = this.a;
        if (metricsRepository3 != null) {
            String project = metricConfig.getProject();
            project.getClass();
            PreferenceStore preferenceStore3 = metricsRepository3.b.a;
            preferenceStore3.getClass();
            if (!Intrinsics.a(preferenceStore3.a.getString("project", null), project)) {
                metricsRepository3.c.a().edit().putString("last_registration_time", null).commit();
                preferenceStore3.c("project", project);
            }
        }
        String operatingSystem = metricConfig.getOperatingSystem();
        operatingSystem.getClass();
        preferenceStore.c("operating_system", operatingSystem);
        SharedPreferences sharedPreferences3 = preferenceStore.a;
        Utils.h(context);
        MetricsRepository metricsRepository4 = this.a;
        if (metricsRepository4 != null) {
            PreferenceStore preferenceStore4 = metricsRepository4.b.a;
            preferenceStore4.getClass();
            if (!preferenceStore4.a.getBoolean("consent_sent", true)) {
                String strA8 = Logger.a();
                Log.d(strA8, "User consent is not sent to server, trying now");
                FileLogger.b(context, strA8.concat(" DEBUG: User consent is not sent to server, trying now"));
                UserConsentWorker.Companion.a(context);
                Utils.i(context, "user_consent_worker");
            }
        }
        if (sharedPreferences3.getBoolean("first_init", true) && (metricsRepository = this.a) != null && metricsRepository.g() && (metricsRepository2 = this.a) != null && !metricsRepository2.d()) {
            DailyMetricsUploadWorker.Companion.a(context);
            preferenceStore.b("first_init", false);
        }
        Utils.i(context, "periodic_metrics_upload_worker");
        if (sharedPreferences3.getBoolean("first_register", true)) {
            String strA9 = Logger.a();
            Log.i(strA9, "Enqueueing registration worker");
            FileLogger.b(context, strA9.concat(" INFO: Enqueueing registration worker"));
            RegisterWorker.Companion.a(context);
            preferenceStore.b("first_register", false);
        }
        Utils.i(context, "registration_config_worker");
        String strA10 = Logger.a();
        Log.i(strA10, "Metrics API initialisation");
        FileLogger.b(context, strA10.concat(" INFO: Metrics API initialisation"));
        if (token != null) {
            String strA11 = Logger.a();
            Log.d(strA11, "Token is given by app");
            FileLogger.b(context, strA11.concat(" DEBUG: Token is given by app"));
            MetricsRepository metricsRepository5 = this.a;
            if (metricsRepository5 != null) {
                metricsRepository5.w(token, context);
            }
        } else {
            MetricsRepository metricsRepository6 = this.a;
            String strL = metricsRepository6 != null ? metricsRepository6.l(context) : null;
            if (strL == null || strL.length() == 0 || z) {
                String strA12 = Logger.a();
                Log.d(strA12, "Token is not given by app, auth is invalid or null");
                FileLogger.b(context, strA12.concat(" DEBUG: Token is not given by app, auth is invalid or null"));
                AuthWorker.Companion.a(context);
                return new InitResult.OnWait(MetricError.AUTH_IN_PROGRESS);
            }
            String strA13 = Logger.a();
            Log.d(strA13, "Token is valid");
            FileLogger.b(context, strA13.concat(" DEBUG: Token is valid"));
            Utils.i(context, "auth_worker");
        }
        Utils.i(context, "optin_worker");
        Utils.i(context, "activation_worker");
        Utils.i(context, "instant_metric_upload_worker");
        return InitResult.Success.INSTANCE;
    }

    @Override // com.motorola.metrics.MetricsApi
    public final void insertMetric(Context context, String str, JSONObject jSONObject, long j, long j2, String str2) {
        MetricsRepository metricsRepository;
        context.getClass();
        str.getClass();
        jSONObject.getClass();
        str2.getClass();
        String str3 = "insertMetrics tag : " + str + " event : " + jSONObject + " deviceTs : " + j + " timeZone : " + j2 + " metricsVersion : " + str2 + ".  Package: " + context.getPackageName();
        String strA = Logger.a();
        Log.d(strA, str3);
        ContextScope contextScope = FileLogger.a;
        FileLogger.b(context, strA + " DEBUG: " + str3);
        StringBuilder sb = new StringBuilder("is project blacklisted ");
        MetricsRepository metricsRepository2 = this.a;
        sb.append(metricsRepository2 != null ? Boolean.valueOf(metricsRepository2.d()) : null);
        sb.append(" is tag blacklisted ");
        MetricsRepository metricsRepository3 = this.a;
        sb.append(metricsRepository3 != null ? Boolean.valueOf(metricsRepository3.h(context, str, str2)) : null);
        String string = sb.toString();
        String strA2 = Logger.a();
        Log.d(strA2, string);
        FileLogger.b(context, strA2 + " DEBUG: " + string);
        MetricsRepository metricsRepository4 = this.a;
        if (metricsRepository4 == null || metricsRepository4.d() || (metricsRepository = this.a) == null || metricsRepository.h(context, str, str2)) {
            String strA3 = Logger.a();
            Log.d(strA3, "Collecting metrics is disabled");
            FileLogger.b(context, strA3.concat(" DEBUG: Collecting metrics is disabled"));
            MetricsRepository metricsRepository5 = this.a;
            if (metricsRepository5 != null) {
                metricsRepository5.t(context, "failure", "BLACKLISTED", null);
                return;
            }
            return;
        }
        MetricsRepository metricsRepository6 = this.a;
        if (metricsRepository6 == null || !metricsRepository6.g()) {
            MetricsRepository metricsRepository7 = this.a;
            if (metricsRepository7 != null) {
                metricsRepository7.t(context, "failure", "USER_CONSENT_DISABLED", null);
                return;
            }
            return;
        }
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        BuildersKt.c(CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA)), null, null, new AnonymousClass1(context, str, jSONObject, j, j2, str2, this, null), 3);
    }

    @Override // com.motorola.metrics.MetricsApi
    public final void makeOptinRequest(Context context, String str, OptinConfig optinConfig) {
        context.getClass();
        str.getClass();
        optinConfig.getClass();
        String str2 = "putOptinData called with data: " + str + ", " + optinConfig + " Package: " + context.getPackageName();
        String strA = Logger.a();
        Log.d(strA, str2);
        ContextScope contextScope = FileLogger.a;
        wa.l(context, strA, " DEBUG: ", str2);
        if (this.a == null) {
            MetricsRepository metricsRepositoryG = Utils.g(context);
            this.a = metricsRepositoryG;
            String environment = optinConfig.getEnvironment();
            environment.getClass();
            Environment environmentK = MetricsRepository.k(environment);
            if (environmentK != null) {
                metricsRepositoryG.b.a.c("environment", environmentK.name());
            }
        }
        if (!CollectionsKt.H("undecided", "optedin", "optedout").contains(optinConfig.getOptin())) {
            String str3 = optinConfig.getOptin() + " is not valid value for optin";
            String strA2 = Logger.a();
            Log.i(strA2, str3);
            FileLogger.b(context, strA2 + " INFO: " + str3);
            MetricsRepository metricsRepository = this.a;
            if (metricsRepository != null) {
                metricsRepository.v(context, "failure", "INVALID_OPTIN", null);
                return;
            }
            return;
        }
        MetricsRepository metricsRepository2 = this.a;
        if (metricsRepository2 != null) {
            PreferenceStore preferenceStore = metricsRepository2.d.a;
            preferenceStore.getClass();
            if (preferenceStore.a.getString(str, null) == null) {
                MetricsRepository metricsRepository3 = this.a;
                if (metricsRepository3 != null) {
                    OptinSentStatus optinSentStatus = new OptinSentStatus(optinConfig, false);
                    PreferenceStore preferenceStore2 = metricsRepository3.d.a;
                    Json json = JsonCodec.a;
                    preferenceStore2.c(str, JsonCodec.b(OptinSentStatus.INSTANCE.serializer(), optinSentStatus));
                }
                String str4 = "Optin work enqueue() with package: " + context.getPackageName();
                String strA3 = Logger.a();
                Log.d(strA3, str4);
                FileLogger.b(context, strA3 + " DEBUG: " + str4);
                Constraints.Builder builder = new Constraints.Builder();
                builder.b();
                Constraints constraintsA = builder.a();
                OneTimeWorkRequest.Builder builder2 = new OneTimeWorkRequest.Builder(OptinWorker.class);
                builder2.c.constraints = constraintsA;
                OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) builder2.d(1L)).a();
                WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
                workManagerImplC.getClass();
                workManagerImplC.a("optin_worker", ExistingWorkPolicy.f, oneTimeWorkRequest);
                Utils.i(context, "optin_worker");
                return;
            }
        }
        String strConcat = str.concat(" already exists, not making optin request");
        String strA4 = Logger.a();
        Log.i(strA4, strConcat);
        FileLogger.b(context, strA4 + " INFO: " + strConcat);
        MetricsRepository metricsRepository4 = this.a;
        if (metricsRepository4 != null) {
            metricsRepository4.v(context, "failure", "DUPLICATE_DATA", null);
        }
    }

    @Override // com.motorola.metrics.MetricsApi
    public final void uploadMetricsInstantly(Context context, List list) {
        context.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList();
        String str = "Uploading metrics instantly. Package: " + context.getPackageName();
        String strA = Logger.a();
        Log.d(strA, str);
        ContextScope contextScope = FileLogger.a;
        FileLogger.b(context, strA + " DEBUG: " + str);
        StringBuilder sb = new StringBuilder("is project blacklisted ");
        MetricsRepository metricsRepository = this.a;
        sb.append(metricsRepository != null ? Boolean.valueOf(metricsRepository.d()) : null);
        String string = sb.toString();
        String strA2 = Logger.a();
        Log.d(strA2, string);
        FileLogger.b(context, strA2 + " DEBUG: " + string);
        MetricsRepository metricsRepository2 = this.a;
        if (metricsRepository2 == null || metricsRepository2.d()) {
            String strA3 = Logger.a();
            Log.d(strA3, "Collecting metrics is disabled");
            FileLogger.b(context, strA3.concat(" DEBUG: Collecting metrics is disabled"));
            MetricsRepository metricsRepository3 = this.a;
            if (metricsRepository3 != null) {
                metricsRepository3.t(context, "failure", "BLACKLISTED", null);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InstantMetricEntry instantMetricEntry = (InstantMetricEntry) it.next();
            MetricsRepository metricsRepository4 = this.a;
            if (metricsRepository4 == null || metricsRepository4.h(context, instantMetricEntry.getTag(), instantMetricEntry.getMetricsVersion())) {
                String str2 = "Collecting metrics is disabled for " + instantMetricEntry.getMetricsVersion() + " and " + instantMetricEntry.getTag();
                String strA4 = Logger.a();
                Log.d(strA4, str2);
                ContextScope contextScope2 = FileLogger.a;
                wa.l(context, strA4, " DEBUG: ", str2);
                MetricsRepository metricsRepository5 = this.a;
                if (metricsRepository5 != null) {
                    metricsRepository5.t(context, "failure", "BLACKLISTED", null);
                }
            } else {
                arrayList.add(instantMetricEntry);
            }
        }
        BuildersKt.c(this.b, null, null, new C01701(arrayList, this, context, null), 3);
    }
}
