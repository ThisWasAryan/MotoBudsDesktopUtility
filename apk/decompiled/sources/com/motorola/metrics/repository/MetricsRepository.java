package com.motorola.metrics.repository;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.work.Constraints;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.impl.WorkManagerImpl;
import com.motorola.metrics.common.FileLogger;
import com.motorola.metrics.common.JsonCodec;
import com.motorola.metrics.common.Logger;
import com.motorola.metrics.common.MetricUploadUtils;
import com.motorola.metrics.common.PreferenceStore;
import com.motorola.metrics.common.Utils;
import com.motorola.metrics.dao.InstantMetricDao;
import com.motorola.metrics.dao.RequestInfoDao;
import com.motorola.metrics.data.ActivationDataSource;
import com.motorola.metrics.data.MetricsDataSource;
import com.motorola.metrics.data.OptinDataSource;
import com.motorola.metrics.data.RegistrationDataSource;
import com.motorola.metrics.data.SettingsDataSource;
import com.motorola.metrics.database.MetricsDatabase;
import com.motorola.metrics.entity.RequestInfoEntity;
import com.motorola.metrics.livedata.LiveDataRepo;
import com.motorola.metrics.models.ActivationConfig;
import com.motorola.metrics.models.ActivationPayload;
import com.motorola.metrics.models.AuthRequestV2;
import com.motorola.metrics.models.BlackListedVersion;
import com.motorola.metrics.models.Environment;
import com.motorola.metrics.models.MetricConfig;
import com.motorola.metrics.models.OptinConfig;
import com.motorola.metrics.models.OptinPayload;
import com.motorola.metrics.models.Token;
import com.motorola.metrics.models.TokenType;
import com.motorola.metrics.models.UserConsent;
import com.motorola.metrics.network.RestApiClient;
import com.motorola.metrics.worker.InstantMetricsUploadWorker;
import defpackage.j;
import defpackage.l;
import defpackage.v5;
import defpackage.wa;
import defpackage.y5;
import io.ktor.http.HttpMethod;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/repository/MetricsRepository;", "", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetricsRepository {
    public static MetricsRepository i;
    public static volatile MetricsDatabase j;
    public final MetricsDataSource a;
    public final SettingsDataSource b;
    public final RegistrationDataSource c;
    public final OptinDataSource d;
    public final ActivationDataSource e;
    public final LiveDataRepo f;
    public final Lazy g = LazyKt.b(new v5(29));
    public static final Companion h = new Companion();
    public static final MetricsRepository$Companion$MIGRATION_1_2$1 k = new MetricsRepository$Companion$MIGRATION_1_2$1(1, 2);
    public static final MetricsRepository$Companion$MIGRATION_2_3$1 l = new MetricsRepository$Companion$MIGRATION_2_3$1(2, 3);
    public static final MetricsRepository$Companion$MIGRATION_3_4$1 m = new MetricsRepository$Companion$MIGRATION_3_4$1(3, 4);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0003\u000b\u000e\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/motorola/metrics/repository/MetricsRepository$Companion;", "", "Lcom/motorola/metrics/repository/MetricsRepository;", "inst", "Lcom/motorola/metrics/repository/MetricsRepository;", "", "METRICS_DB", "Ljava/lang/String;", "Lcom/motorola/metrics/database/MetricsDatabase;", "metricsDatabase", "Lcom/motorola/metrics/database/MetricsDatabase;", "com/motorola/metrics/repository/MetricsRepository$Companion$MIGRATION_1_2$1", "MIGRATION_1_2", "Lcom/motorola/metrics/repository/MetricsRepository$Companion$MIGRATION_1_2$1;", "com/motorola/metrics/repository/MetricsRepository$Companion$MIGRATION_2_3$1", "MIGRATION_2_3", "Lcom/motorola/metrics/repository/MetricsRepository$Companion$MIGRATION_2_3$1;", "com/motorola/metrics/repository/MetricsRepository$Companion$MIGRATION_3_4$1", "MIGRATION_3_4", "Lcom/motorola/metrics/repository/MetricsRepository$Companion$MIGRATION_3_4$1;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static MetricsRepository b(MetricsDataSource metricsDataSource, SettingsDataSource settingsDataSource, RegistrationDataSource registrationDataSource, OptinDataSource optinDataSource, ActivationDataSource activationDataSource, LiveDataRepo liveDataRepo) {
            liveDataRepo.getClass();
            MetricsRepository metricsRepository = MetricsRepository.i;
            if (metricsRepository != null) {
                return metricsRepository;
            }
            MetricsRepository metricsRepository2 = new MetricsRepository(metricsDataSource, settingsDataSource, registrationDataSource, optinDataSource, activationDataSource, liveDataRepo);
            MetricsRepository.i = metricsRepository2;
            return metricsRepository2;
        }

        public final MetricsDatabase a(Context context) {
            MetricsDatabase metricsDatabase;
            context.getClass();
            MetricsDatabase metricsDatabase2 = MetricsRepository.j;
            if (metricsDatabase2 != null) {
                return metricsDatabase2;
            }
            synchronized (this) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                RoomDatabase.Builder builderA = Room.a(applicationContext, MetricsDatabase.class, "metrics_db");
                builderA.a(MetricsRepository.k, MetricsRepository.l, MetricsRepository.m);
                metricsDatabase = (MetricsDatabase) builderA.b();
                MetricsRepository.j = metricsDatabase;
            }
            return metricsDatabase;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TokenType.values().length];
            try {
                iArr[TokenType.LENOVO_ID_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TokenType.NO_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[Environment.values().length];
            try {
                iArr2[Environment.DEVELOPMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Environment.STAGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Environment.PRODUCTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    public MetricsRepository(MetricsDataSource metricsDataSource, SettingsDataSource settingsDataSource, RegistrationDataSource registrationDataSource, OptinDataSource optinDataSource, ActivationDataSource activationDataSource, LiveDataRepo liveDataRepo) {
        this.a = metricsDataSource;
        this.b = settingsDataSource;
        this.c = registrationDataSource;
        this.d = optinDataSource;
        this.e = activationDataSource;
        this.f = liveDataRepo;
    }

    public static Environment k(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode == -2056856391) {
            if (str.equals("PRODUCTION")) {
                return Environment.PRODUCTION;
            }
            return null;
        }
        if (iHashCode == -1179540453) {
            if (str.equals("STAGING")) {
                return Environment.STAGING;
            }
            return null;
        }
        if (iHashCode == 1928147227 && str.equals("DEVELOPMENT")) {
            return Environment.DEVELOPMENT;
        }
        return null;
    }

    public static /* synthetic */ void s(MetricsRepository metricsRepository, boolean z, String str, Context context, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        metricsRepository.r(context, str, null, z);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object a(Context context, ActivationConfig activationConfig, ContinuationImpl continuationImpl) {
        MetricsRepository$activationRequest$1 metricsRepository$activationRequest$1;
        MetricsRepository metricsRepository;
        String strB;
        Context context2 = context;
        if (continuationImpl instanceof MetricsRepository$activationRequest$1) {
            metricsRepository$activationRequest$1 = (MetricsRepository$activationRequest$1) continuationImpl;
            int i2 = metricsRepository$activationRequest$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                metricsRepository$activationRequest$1.m = i2 - Integer.MIN_VALUE;
                metricsRepository = this;
            } else {
                metricsRepository = this;
                metricsRepository$activationRequest$1 = new MetricsRepository$activationRequest$1(metricsRepository, continuationImpl);
            }
        } else {
            metricsRepository = this;
            metricsRepository$activationRequest$1 = new MetricsRepository$activationRequest$1(metricsRepository, continuationImpl);
        }
        MetricsRepository$activationRequest$1 metricsRepository$activationRequest$2 = metricsRepository$activationRequest$1;
        Object obj = metricsRepository$activationRequest$2.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = metricsRepository$activationRequest$2.m;
        if (i3 == 0) {
            ResultKt.b(obj);
            String project = activationConfig.getProject();
            String iOTSerialNumber = activationConfig.getIOTSerialNumber();
            String iOTModelID = activationConfig.getIOTModelID();
            long deviceTs = activationConfig.getDeviceTs();
            long timeZone = activationConfig.getTimeZone();
            String extras = activationConfig.getExtras();
            String platform = activationConfig.getPlatform();
            ActivationPayload activationPayload = new ActivationPayload(project, iOTSerialNumber, iOTModelID, deviceTs, timeZone, Utils.b(context2), activationConfig.getAppVersion(), activationConfig.getUserType(), platform, activationConfig.getOperatingSystem(), Utils.e(context2), extras, metricsRepository.f() + System.currentTimeMillis());
            String str = "ActivationPayload " + activationPayload;
            if (Logger.a) {
                String strA = Logger.a();
                Log.i(strA, str);
                ContextScope contextScope = FileLogger.a;
                wa.l(context2, strA, " SENSITIVE: ", str);
            }
            Json json = JsonCodec.a;
            strB = JsonCodec.b(ActivationPayload.INSTANCE.serializer(), activationPayload);
            RequestInfoDao requestInfoDaoA = h.a(context2).A();
            RequestInfoEntity requestInfoEntity = new RequestInfoEntity(System.currentTimeMillis(), "activation", 0L, 4, null);
            metricsRepository$activationRequest$2.i = context2;
            metricsRepository$activationRequest$2.j = strB;
            metricsRepository$activationRequest$2.m = 1;
            if (requestInfoDaoA.insertRequestInfo(requestInfoEntity, metricsRepository$activationRequest$2) != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str2 = metricsRepository$activationRequest$2.j;
        Context context3 = metricsRepository$activationRequest$2.i;
        ResultKt.b(obj);
        strB = str2;
        context2 = context3;
        Lazy lazy = RestApiClient.b;
        RestApiClient restApiClientA = RestApiClient.Companion.a();
        String strE = e();
        String strA2 = Utils.a(context2, strB);
        metricsRepository$activationRequest$2.i = null;
        metricsRepository$activationRequest$2.j = null;
        metricsRepository$activationRequest$2.m = 2;
        restApiClientA.getClass();
        Object objB = restApiClientA.b(HttpMethod.c, strE.concat("/metrics-server/metrics/activation"), strA2, RestApiClient.a(strB), metricsRepository$activationRequest$2);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object b(Context context, AuthRequestV2 authRequestV2, ContinuationImpl continuationImpl) {
        MetricsRepository$authAPIRequest$1 metricsRepository$authAPIRequest$1;
        MetricsRepository metricsRepository;
        String strB;
        Context context2 = context;
        if (continuationImpl instanceof MetricsRepository$authAPIRequest$1) {
            metricsRepository$authAPIRequest$1 = (MetricsRepository$authAPIRequest$1) continuationImpl;
            int i2 = metricsRepository$authAPIRequest$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                metricsRepository$authAPIRequest$1.m = i2 - Integer.MIN_VALUE;
                metricsRepository = this;
            } else {
                metricsRepository = this;
                metricsRepository$authAPIRequest$1 = new MetricsRepository$authAPIRequest$1(metricsRepository, continuationImpl);
            }
        } else {
            metricsRepository = this;
            metricsRepository$authAPIRequest$1 = new MetricsRepository$authAPIRequest$1(metricsRepository, continuationImpl);
        }
        Object obj = metricsRepository$authAPIRequest$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = metricsRepository$authAPIRequest$1.m;
        if (i3 == 0) {
            ResultKt.b(obj);
            String str = "authPayload " + authRequestV2;
            if (Logger.a) {
                String strA = Logger.a();
                Log.i(strA, str);
                if (context2 != null) {
                    ContextScope contextScope = FileLogger.a;
                    wa.l(context2, strA, " SENSITIVE: ", str);
                }
            }
            Json json = JsonCodec.a;
            strB = JsonCodec.b(AuthRequestV2.INSTANCE.serializer(), authRequestV2);
            RequestInfoDao requestInfoDaoA = h.a(context2).A();
            RequestInfoEntity requestInfoEntity = new RequestInfoEntity(System.currentTimeMillis(), "auth", 0L, 4, null);
            metricsRepository$authAPIRequest$1.i = context2;
            metricsRepository$authAPIRequest$1.j = strB;
            metricsRepository$authAPIRequest$1.m = 1;
            if (requestInfoDaoA.insertRequestInfo(requestInfoEntity, metricsRepository$authAPIRequest$1) != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str2 = metricsRepository$authAPIRequest$1.j;
        Context context3 = metricsRepository$authAPIRequest$1.i;
        ResultKt.b(obj);
        strB = str2;
        context2 = context3;
        Lazy lazy = RestApiClient.b;
        RestApiClient restApiClientA = RestApiClient.Companion.a();
        String strE = metricsRepository.e();
        String strA2 = Utils.a(context2, strB);
        metricsRepository$authAPIRequest$1.i = null;
        metricsRepository$authAPIRequest$1.j = null;
        metricsRepository$authAPIRequest$1.m = 2;
        Object objC = restApiClientA.c(strE, strA2, strB, metricsRepository$authAPIRequest$1);
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }

    public final MetricConfig c(Context context) {
        context.getClass();
        PreferenceStore preferenceStore = this.a.a;
        preferenceStore.getClass();
        String string = preferenceStore.a.getString("config", null);
        if (string == null) {
            return null;
        }
        try {
            Json json = JsonCodec.a;
            return (MetricConfig) JsonCodec.a(string, MetricConfig.INSTANCE.serializer());
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Error in getting config for ");
            sb.append(string);
            sb.append(". Exception: ");
            e.printStackTrace();
            sb.append(Unit.a);
            String string2 = sb.toString();
            String strA = Logger.a();
            Log.e(strA, string2);
            ContextScope contextScope = FileLogger.a;
            wa.l(context, strA, " ERROR: ", string2);
            return null;
        }
    }

    public final boolean d() {
        return this.c.a().getBoolean("is_project_blacklisted", false);
    }

    public final String e() {
        SettingsDataSource settingsDataSource = this.b;
        PreferenceStore preferenceStore = settingsDataSource.a;
        preferenceStore.getClass();
        if (Intrinsics.a(preferenceStore.a.getString("operating_system", null), "AndroidCN")) {
            int i2 = WhenMappings.b[settingsDataSource.a().ordinal()];
            if (i2 == 1) {
                return "https://".concat("mc-dev.svcmot.cn");
            }
            if (i2 == 2) {
                return "https://".concat("mc-stg.svcmot.cn");
            }
            if (i2 == 3) {
                return "https://".concat("mc-prod.svcmot.cn");
            }
            y5.d();
            return null;
        }
        int i3 = WhenMappings.b[settingsDataSource.a().ordinal()];
        if (i3 == 1) {
            return "https://".concat("metrics-collector.dev.sandclowd.com");
        }
        if (i3 == 2) {
            return "https://".concat("metrics-stag-api.sandclowd.com");
        }
        if (i3 == 3) {
            return "https://".concat("metrics-server.sandclowd.com");
        }
        y5.d();
        return null;
    }

    public final long f() {
        PreferenceStore preferenceStore = this.b.a;
        preferenceStore.getClass();
        return preferenceStore.a.getLong("token_ts_diff", 0L);
    }

    public final boolean g() {
        PreferenceStore preferenceStore = this.b.a;
        preferenceStore.getClass();
        return preferenceStore.a.getBoolean("logging_enabled", false);
    }

    public final boolean h(Context context, String str, String str2) {
        str.getClass();
        str2.getClass();
        RegistrationDataSource registrationDataSource = this.c;
        List list = registrationDataSource.b;
        if (list == null || list.isEmpty()) {
            try {
                String string = registrationDataSource.a().getString("blacklisted_versions", null);
                if (string != null && string.length() != 0 && !string.equals("null")) {
                    Json.Default r1 = Json.d;
                    r1.getClass();
                    registrationDataSource.b = (List) r1.a(new ArrayListSerializer(BlackListedVersion.INSTANCE.serializer()), string);
                }
            } catch (Exception e) {
                String str3 = "Exception in fetching the blacklist version " + e;
                String strA = Logger.a();
                Log.i(strA, str3);
                ContextScope contextScope = FileLogger.a;
                wa.l(context, strA, " INFO: ", str3);
            }
        }
        List<BlackListedVersion> list2 = registrationDataSource.b;
        if (list2 == null || list2.isEmpty()) {
            return false;
        }
        for (BlackListedVersion blackListedVersion : list2) {
            if (Intrinsics.a(blackListedVersion.getMetricsVersion(), str2)) {
                return blackListedVersion.getTags().contains(str);
            }
        }
        return false;
    }

    public final Object i(String str, String str2, ContinuationImpl continuationImpl) {
        String strConcat = "metricsPayload ".concat(str2);
        if (Logger.a) {
            Log.i(Logger.a(), strConcat);
        }
        Lazy lazy = RestApiClient.b;
        RestApiClient restApiClientA = RestApiClient.Companion.a();
        String strE = e();
        restApiClientA.getClass();
        return restApiClientA.b(HttpMethod.c, strE.concat("/metrics-server/metrics/v2"), str, RestApiClient.a(str2), continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object j(Context context, OptinConfig optinConfig, ContinuationImpl continuationImpl) {
        MetricsRepository$optinAPIRequest$1 metricsRepository$optinAPIRequest$1;
        MetricsRepository metricsRepository;
        String strB;
        Context context2 = context;
        if (continuationImpl instanceof MetricsRepository$optinAPIRequest$1) {
            metricsRepository$optinAPIRequest$1 = (MetricsRepository$optinAPIRequest$1) continuationImpl;
            int i2 = metricsRepository$optinAPIRequest$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                metricsRepository$optinAPIRequest$1.m = i2 - Integer.MIN_VALUE;
                metricsRepository = this;
            } else {
                metricsRepository = this;
                metricsRepository$optinAPIRequest$1 = new MetricsRepository$optinAPIRequest$1(metricsRepository, continuationImpl);
            }
        } else {
            metricsRepository = this;
            metricsRepository$optinAPIRequest$1 = new MetricsRepository$optinAPIRequest$1(metricsRepository, continuationImpl);
        }
        MetricsRepository$optinAPIRequest$1 metricsRepository$optinAPIRequest$2 = metricsRepository$optinAPIRequest$1;
        Object obj = metricsRepository$optinAPIRequest$2.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = metricsRepository$optinAPIRequest$2.m;
        if (i3 == 0) {
            ResultKt.b(obj);
            String strK = optinConfig.getProject();
            String strI = optinConfig.getOptin();
            String strC = optinConfig.getEmailAddress();
            String strG = optinConfig.getIOTSerialNumber();
            String strF = optinConfig.getIOTModelID();
            long jB = optinConfig.getDeviceTs();
            long jL = optinConfig.getTimeZone();
            String strE = optinConfig.getExtras();
            if (strE == null) {
                strE = "null";
            }
            String strJ = optinConfig.getPlatform();
            OptinPayload optinPayload = new OptinPayload(Utils.b(context2), strK, strI, strC, strG, strF, jB, jL, strE, optinConfig.getAppVersion(), optinConfig.getUserType(), strJ, optinConfig.getOperatingSystem(), Utils.e(context2), metricsRepository.f() + System.currentTimeMillis());
            String str = "optinPayload " + optinPayload;
            if (Logger.a) {
                String strA = Logger.a();
                Log.i(strA, str);
                ContextScope contextScope = FileLogger.a;
                wa.l(context2, strA, " SENSITIVE: ", str);
            }
            Json json = JsonCodec.a;
            strB = JsonCodec.b(OptinPayload.INSTANCE.serializer(), optinPayload);
            RequestInfoDao requestInfoDaoA = h.a(context2).A();
            RequestInfoEntity requestInfoEntity = new RequestInfoEntity(System.currentTimeMillis(), "optin", 0L, 4, null);
            metricsRepository$optinAPIRequest$2.i = context2;
            metricsRepository$optinAPIRequest$2.j = strB;
            metricsRepository$optinAPIRequest$2.m = 1;
            if (requestInfoDaoA.insertRequestInfo(requestInfoEntity, metricsRepository$optinAPIRequest$2) != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str2 = metricsRepository$optinAPIRequest$2.j;
        Context context3 = metricsRepository$optinAPIRequest$2.i;
        ResultKt.b(obj);
        strB = str2;
        context2 = context3;
        Lazy lazy = RestApiClient.b;
        RestApiClient restApiClientA = RestApiClient.Companion.a();
        String strE2 = e();
        String strA2 = Utils.a(context2, strB);
        metricsRepository$optinAPIRequest$2.i = null;
        metricsRepository$optinAPIRequest$2.j = null;
        metricsRepository$optinAPIRequest$2.m = 2;
        restApiClientA.getClass();
        Object objB = restApiClientA.b(HttpMethod.d, strE2.concat("/metrics-server/metrics/optin"), strA2, RestApiClient.a(strB), metricsRepository$optinAPIRequest$2);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    public final String l(Context context) {
        Object failure;
        Token token;
        PreferenceStore preferenceStore = this.a.a;
        preferenceStore.getClass();
        String string = preferenceStore.a.getString("token", null);
        if (string == null) {
            token = null;
        } else {
            try {
                Json json = JsonCodec.a;
                failure = (Token) JsonCodec.a(string, Token.INSTANCE.serializer());
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            token = (Token) failure;
        }
        TokenType tokenType = token != null ? token.getTokenType() : null;
        int i2 = tokenType == null ? -1 : WhenMappings.a[tokenType.ordinal()];
        if (i2 == 1) {
            ((LenovoIdRepo) this.g.getValue()).getClass();
            return LenovoIdRepo.a(context);
        }
        if (i2 != 2) {
            if (token != null) {
                return token.getAuthToken();
            }
            return null;
        }
        Long issuedDate = token.getIssuedDate();
        if (issuedDate != null) {
            if (System.currentTimeMillis() - issuedDate.longValue() > Long.parseLong("2419200000")) {
                return null;
            }
        }
        return token.getAuthToken();
    }

    public final void m(BlackListedVersion[] blackListedVersionArr) {
        SharedPreferences.Editor editorEdit = this.c.a().edit();
        Json.Default r0 = Json.d;
        r0.getClass();
        editorEdit.putString("blacklisted_versions", r0.b(BuiltinSerializersKt.a(new ReferenceArraySerializer(Reflection.a(BlackListedVersion.class), BlackListedVersion.INSTANCE.serializer())), blackListedVersionArr)).commit();
    }

    public final void n(boolean z) {
        this.c.a().edit().putBoolean("is_project_blacklisted", z).commit();
    }

    public final void o(long j2) {
        PreferenceStore preferenceStore = this.b.a;
        preferenceStore.getClass();
        preferenceStore.a.edit().putLong("token_ts_diff", j2).commit();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:79:0x019a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e3  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object p(String str, Context context, ContinuationImpl continuationImpl) {
        MetricsRepository$shallMakeRequest$1 metricsRepository$shallMakeRequest$1;
        long j2;
        long j3;
        long j4;
        Long l2;
        RequestInfoDao requestInfoDaoA;
        Object obj;
        String str2;
        String str3;
        String strA;
        String strA2;
        boolean z;
        String string;
        String strA3;
        Context context2 = context;
        if (continuationImpl instanceof MetricsRepository$shallMakeRequest$1) {
            metricsRepository$shallMakeRequest$1 = (MetricsRepository$shallMakeRequest$1) continuationImpl;
            int i2 = metricsRepository$shallMakeRequest$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                metricsRepository$shallMakeRequest$1.m = i2 - Integer.MIN_VALUE;
            } else {
                metricsRepository$shallMakeRequest$1 = new MetricsRepository$shallMakeRequest$1(this, continuationImpl);
            }
        } else {
            metricsRepository$shallMakeRequest$1 = new MetricsRepository$shallMakeRequest$1(this, continuationImpl);
        }
        Object obj2 = metricsRepository$shallMakeRequest$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = metricsRepository$shallMakeRequest$1.m;
        if (i3 == 0) {
            ResultKt.b(obj2);
            RegistrationDataSource registrationDataSource = this.c;
            str.getClass();
            long j5 = -1;
            switch (str) {
                case "user_consent":
                    j3 = registrationDataSource.a().getLong("user_consent_request_limit", -1L);
                    j2 = j3;
                    break;
                case "auth":
                    j3 = registrationDataSource.a().getLong("auth_request_limit", -1L);
                    j2 = j3;
                    break;
                case "optin":
                    j3 = registrationDataSource.a().getLong("optin_request_limit", -1L);
                    j2 = j3;
                    break;
                case "activation":
                    j3 = registrationDataSource.a().getLong("activation_request_limit", -1L);
                    j2 = j3;
                    break;
                default:
                    j2 = -1;
                    break;
            }
            RegistrationDataSource registrationDataSource2 = this.c;
            switch (str.hashCode()) {
                case -1817815130:
                    if (str.equals("user_consent")) {
                        j5 = registrationDataSource2.a().getLong("user_consent_request_interval", -1L);
                    }
                    break;
                case 3005864:
                    if (str.equals("auth")) {
                        j5 = registrationDataSource2.a().getLong("auth_request_interval", -1L);
                    }
                    break;
                case 105962264:
                    if (str.equals("optin")) {
                        j5 = registrationDataSource2.a().getLong("optin_request_interval", -1L);
                    }
                    break;
                case 2041217302:
                    if (str.equals("activation")) {
                        j5 = registrationDataSource2.a().getLong("activation_request_interval", -1L);
                    }
                    break;
            }
            String str4 = "Checking if request can be made for " + str + ", limit " + j2 + ", interval " + j5;
            String strA4 = Logger.a();
            Log.d(strA4, str4);
            if (context2 != null) {
                ContextScope contextScope = FileLogger.a;
                wa.l(context2, strA4, " DEBUG: ", str4);
            }
            if (j2 < 0 || j5 < 0) {
                String strA5 = Logger.a();
                Log.d(strA5, "Limit or interval is less than 0, returning true");
                if (context2 != null) {
                    ContextScope contextScope2 = FileLogger.a;
                    FileLogger.b(context2, strA5.concat(" DEBUG: Limit or interval is less than 0, returning true"));
                }
                return Boolean.TRUE;
            }
            if (j2 == 0 || j5 == 0) {
                return Boolean.FALSE;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(j5);
            String str5 = "requestType " + str + " and threshold " + jCurrentTimeMillis;
            String strA6 = Logger.a();
            Log.d(strA6, str5);
            if (context2 != null) {
                ContextScope contextScope3 = FileLogger.a;
                wa.l(context2, strA6, str2, str5);
            }
            MetricsDatabase metricsDatabase = j;
            if (metricsDatabase == null || (requestInfoDaoA = metricsDatabase.A()) == null) {
                j4 = j2;
                l2 = null;
            } else {
                metricsRepository$shallMakeRequest$1.i = context2;
                metricsRepository$shallMakeRequest$1.j = j2;
                metricsRepository$shallMakeRequest$1.m = 1;
                Object requestsOfType = requestInfoDaoA.getRequestsOfType(str, jCurrentTimeMillis, metricsRepository$shallMakeRequest$1);
                if (requestsOfType == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = requestsOfType;
                j4 = j2;
            }
            str3 = "Number of requests " + l2;
            strA = Logger.a();
            Log.d(strA, str3);
            if (context2 != null) {
                ContextScope contextScope4 = FileLogger.a;
                wa.l(context2, strA, str2, str3);
            }
            if (l2 != null) {
                strA2 = Logger.a();
                Log.d(strA2, "returning true");
                if (context2 != null) {
                    ContextScope contextScope5 = FileLogger.a;
                    FileLogger.b(context2, strA2.concat(" DEBUG: returning true"));
                }
                return Boolean.TRUE;
            }
            StringBuilder sb = new StringBuilder("Can make request ");
            if (l2.longValue() < j4) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            string = sb.toString();
            strA3 = Logger.a();
            Log.d(strA3, string);
            if (context2 != null) {
                ContextScope contextScope6 = FileLogger.a;
                wa.l(context2, strA3, str2, string);
            }
            return Boolean.valueOf(l2.longValue() < j4);
        }
        if (i3 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j4 = metricsRepository$shallMakeRequest$1.j;
        context2 = metricsRepository$shallMakeRequest$1.i;
        ResultKt.b(obj2);
        obj = obj2;
        str2 = " DEBUG: ";
        l2 = (Long) obj;
        str3 = "Number of requests " + l2;
        strA = Logger.a();
        Log.d(strA, str3);
        if (context2 != null) {
            ContextScope contextScope7 = FileLogger.a;
            wa.l(context2, strA, str2, str3);
        }
        if (l2 != null) {
            strA2 = Logger.a();
            Log.d(strA2, "returning true");
            if (context2 != null) {
                ContextScope contextScope8 = FileLogger.a;
                FileLogger.b(context2, strA2.concat(" DEBUG: returning true"));
            }
            return Boolean.TRUE;
        }
        StringBuilder sb2 = new StringBuilder("Can make request ");
        if (l2.longValue() < j4) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        string = sb2.toString();
        strA3 = Logger.a();
        Log.d(strA3, string);
        if (context2 != null) {
            ContextScope contextScope9 = FileLogger.a;
            wa.l(context2, strA3, str2, string);
        }
        return Boolean.valueOf(l2.longValue() < j4);
    }

    public final void q(Context context, String str, String str2, String str3) {
        context.getClass();
        StringBuilder sb = new StringBuilder("Update activation live data status: ");
        sb.append(str);
        sb.append(" reason: ");
        sb.append(str2);
        String strP = l.p(sb, " description: ", str3);
        String strA = Logger.a();
        Log.i(strA, strP);
        ContextScope contextScope = FileLogger.a;
        wa.l(context, strA, " INFO: ", strP);
        this.f.updateActivationLiveData(str, str2, str3);
    }

    public final void r(Context context, String str, String str2, boolean z) {
        context.getClass();
        StringBuilder sb = new StringBuilder("Update auth live data isAuthenticated: ");
        sb.append(z);
        sb.append(" reason: ");
        sb.append(str);
        String strP = l.p(sb, " description: ", str2);
        String strA = Logger.a();
        Log.i(strA, strP);
        ContextScope contextScope = FileLogger.a;
        wa.l(context, strA, " INFO: ", strP);
        this.f.updateAuthLiveData(z ? "success" : "failure", str, str2);
    }

    public final void t(Context context, String str, String str2, String str3) {
        context.getClass();
        StringBuilder sb = new StringBuilder("Update daily metric live data status: ");
        sb.append(str);
        sb.append(" reason: ");
        sb.append(str2);
        String strP = l.p(sb, " description: ", str3);
        String strA = Logger.a();
        Log.i(strA, strP);
        ContextScope contextScope = FileLogger.a;
        wa.l(context, strA, " INFO: ", strP);
        this.f.updateDailyMetricLiveData(str, str2, str3);
    }

    public final void u(Context context, String str, String str2, String str3) {
        context.getClass();
        StringBuilder sb = new StringBuilder("Update instant metric live data status: ");
        sb.append(str);
        sb.append(" reason: ");
        sb.append(str2);
        String strP = l.p(sb, " description: ", str3);
        String strA = Logger.a();
        Log.i(strA, strP);
        ContextScope contextScope = FileLogger.a;
        wa.l(context, strA, " INFO: ", strP);
        this.f.updateInstantMetricLiveData(str, str2, str3);
    }

    public final void v(Context context, String str, String str2, String str3) {
        context.getClass();
        StringBuilder sb = new StringBuilder("Update optin live data status: ");
        sb.append(str);
        sb.append(" reason: ");
        sb.append(str2);
        String strP = l.p(sb, " description: ", str3);
        String strA = Logger.a();
        Log.i(strA, strP);
        ContextScope contextScope = FileLogger.a;
        wa.l(context, strA, " INFO: ", strP);
        this.f.updateOptinLiveData(str, str2, str3);
    }

    public final void w(Token token, Context context) {
        String authToken;
        context.getClass();
        String strA = Logger.a();
        Log.d(strA, "Got the token, updating..");
        ContextScope contextScope = FileLogger.a;
        FileLogger.b(context, strA.concat(" DEBUG: Got the token, updating.."));
        int i2 = WhenMappings.a[token.getTokenType().ordinal()];
        if (i2 == 1 || i2 == 2) {
            authToken = "Bearer " + token.getAuthToken();
        } else {
            authToken = token.getAuthToken();
        }
        token.e(authToken);
        if (token.getTokenType() == TokenType.NO_TOKEN) {
            token.f(Long.valueOf(System.currentTimeMillis()));
        }
        PreferenceStore preferenceStore = this.a.a;
        Json json = JsonCodec.a;
        preferenceStore.c("token", JsonCodec.b(Token.INSTANCE.serializer(), token));
    }

    public final void x(Context context, String str, String str2, String str3) {
        context.getClass();
        StringBuilder sb = new StringBuilder("Update user consent live data status: ");
        sb.append(str);
        sb.append(" reason: ");
        sb.append(str2);
        String strP = l.p(sb, " description: ", str3);
        String strA = Logger.a();
        Log.i(strA, strP);
        ContextScope contextScope = FileLogger.a;
        wa.l(context, strA, " INFO: ", strP);
        this.f.updateUserConsentLiveData(str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object y(Context context, ArrayList arrayList, ContinuationImpl continuationImpl) {
        MetricsRepository$uploadMetricsInstantly$1 metricsRepository$uploadMetricsInstantly$1;
        Context context2;
        InstantMetricDao instantMetricDaoY;
        if (continuationImpl instanceof MetricsRepository$uploadMetricsInstantly$1) {
            metricsRepository$uploadMetricsInstantly$1 = (MetricsRepository$uploadMetricsInstantly$1) continuationImpl;
            int i2 = metricsRepository$uploadMetricsInstantly$1.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                metricsRepository$uploadMetricsInstantly$1.l = i2 - Integer.MIN_VALUE;
            } else {
                metricsRepository$uploadMetricsInstantly$1 = new MetricsRepository$uploadMetricsInstantly$1(this, continuationImpl);
            }
        } else {
            metricsRepository$uploadMetricsInstantly$1 = new MetricsRepository$uploadMetricsInstantly$1(this, continuationImpl);
        }
        Object objInsertDataEntities = metricsRepository$uploadMetricsInstantly$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = metricsRepository$uploadMetricsInstantly$1.l;
        if (i3 == 0) {
            ResultKt.b(objInsertDataEntities);
            if (!g()) {
                String strA = Logger.a();
                Log.i(strA, "User consent is disabled, can't upload instant metrics");
                if (context != null) {
                    ContextScope contextScope = FileLogger.a;
                    FileLogger.b(context, strA.concat(" INFO: User consent is disabled, can't upload instant metrics"));
                }
                u(context, "failure", "USER_CONSENT_DISABLED", null);
            } else if (arrayList.isEmpty()) {
                String strA2 = Logger.a();
                Log.i(strA2, "No metrics");
                if (context != null) {
                    ContextScope contextScope2 = FileLogger.a;
                    FileLogger.b(context, strA2.concat(" INFO: No metrics"));
                }
                u(context, "failure", "NO_DATA", null);
            } else {
                MetricUploadUtils metricUploadUtilsA = MetricUploadUtils.Companion.a(context);
                String str = metricUploadUtilsA.a;
                if (!Intrinsics.a(str, metricUploadUtilsA.a().getString("im_last_request_date", ""))) {
                    String strA3 = Logger.a();
                    Log.d(strA3, "Resetting data");
                    ContextScope contextScope3 = FileLogger.a;
                    FileLogger.b(context, strA3.concat(" DEBUG: Resetting data"));
                    metricUploadUtilsA.a().edit().putString("im_last_request_date", str).commit();
                    metricUploadUtilsA.a().edit().putInt("im_request_count", 0).commit();
                }
                StringBuilder sb = new StringBuilder("can make instant metric upload request ");
                sb.append(((long) metricUploadUtilsA.a().getInt("im_request_count", 0)) < metricUploadUtilsA.a().getLong("max_instant_metrics_per_day", 5L));
                String string = sb.toString();
                String strA4 = Logger.a();
                Log.d(strA4, string);
                ContextScope contextScope4 = FileLogger.a;
                FileLogger.b(context, strA4 + " DEBUG: " + string);
                if (metricUploadUtilsA.a().getInt("im_request_count", 0) < metricUploadUtilsA.a().getLong("max_instant_metrics_per_day", 5L)) {
                    MetricUploadUtils metricUploadUtilsA2 = MetricUploadUtils.Companion.a(context);
                    metricUploadUtilsA2.a().edit().putInt("im_request_count", metricUploadUtilsA2.a().getInt("im_request_count", 0) + 1).commit();
                    metricUploadUtilsA2.a().edit().putString("im_last_request_date", metricUploadUtilsA2.a).commit();
                    String str2 = "updated data " + metricUploadUtilsA2.a().getString("im_last_request_date", "") + ' ' + metricUploadUtilsA2.a().getInt("im_request_count", 0);
                    String strA5 = Logger.a();
                    Log.d(strA5, str2);
                    FileLogger.b(context, strA5 + " DEBUG: " + str2);
                    MetricUploadUtils.Companion.a(context).a().edit().putLong("im_last_request_time", System.currentTimeMillis()).commit();
                    MetricsDatabase metricsDatabase = j;
                    if (metricsDatabase == null || (instantMetricDaoY = metricsDatabase.y()) == null) {
                        context2 = context;
                    } else {
                        metricsRepository$uploadMetricsInstantly$1.i = context;
                        metricsRepository$uploadMetricsInstantly$1.l = 1;
                        objInsertDataEntities = instantMetricDaoY.insertDataEntities(arrayList, metricsRepository$uploadMetricsInstantly$1);
                        if (objInsertDataEntities == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        context2 = context;
                    }
                    context2.getClass();
                    String str3 = "User consent work enqueue() with package: " + context2.getPackageName();
                    String strA6 = Logger.a();
                    Log.d(strA6, str3);
                    ContextScope contextScope5 = FileLogger.a;
                    FileLogger.b(context2, strA6 + " DEBUG: " + str3);
                    Constraints.Builder builder = new Constraints.Builder();
                    builder.b();
                    Constraints constraintsA = builder.a();
                    OneTimeWorkRequest.Builder builder2 = new OneTimeWorkRequest.Builder(InstantMetricsUploadWorker.class);
                    builder2.c.constraints = constraintsA;
                    OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) builder2.d(1L)).a();
                    WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context2);
                    workManagerImplC.getClass();
                    workManagerImplC.a("instant_metric_upload_worker", ExistingWorkPolicy.f, oneTimeWorkRequest);
                    Utils.i(context2, "instant_metric_upload_worker");
                } else {
                    String strA7 = Logger.a();
                    Log.d(strA7, "Today's quota exceeded for instant metric upload");
                    FileLogger.b(context, strA7.concat(" DEBUG: Today's quota exceeded for instant metric upload"));
                    u(context, "failure", "QUOTA_EXCEEDED", null);
                }
            }
            return Unit.a;
        }
        if (i3 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        context2 = metricsRepository$uploadMetricsInstantly$1.i;
        ResultKt.b(objInsertDataEntities);
        context2.getClass();
        String str4 = "User consent work enqueue() with package: " + context2.getPackageName();
        String strA8 = Logger.a();
        Log.d(strA8, str4);
        ContextScope contextScope6 = FileLogger.a;
        FileLogger.b(context2, strA8 + " DEBUG: " + str4);
        Constraints.Builder builder3 = new Constraints.Builder();
        builder3.b();
        Constraints constraintsA2 = builder3.a();
        OneTimeWorkRequest.Builder builder4 = new OneTimeWorkRequest.Builder(InstantMetricsUploadWorker.class);
        builder4.c.constraints = constraintsA2;
        OneTimeWorkRequest oneTimeWorkRequest2 = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) builder4.d(1L)).a();
        WorkManagerImpl workManagerImplC2 = WorkManagerImpl.c(context2);
        workManagerImplC2.getClass();
        workManagerImplC2.a("instant_metric_upload_worker", ExistingWorkPolicy.f, oneTimeWorkRequest2);
        Utils.i(context2, "instant_metric_upload_worker");
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object z(Context context, MetricConfig metricConfig, ContinuationImpl continuationImpl) {
        MetricsRepository$userConsentAPIRequest$1 metricsRepository$userConsentAPIRequest$1;
        MetricsRepository metricsRepository;
        String strB;
        Context context2 = context;
        if (continuationImpl instanceof MetricsRepository$userConsentAPIRequest$1) {
            metricsRepository$userConsentAPIRequest$1 = (MetricsRepository$userConsentAPIRequest$1) continuationImpl;
            int i2 = metricsRepository$userConsentAPIRequest$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                metricsRepository$userConsentAPIRequest$1.m = i2 - Integer.MIN_VALUE;
                metricsRepository = this;
            } else {
                metricsRepository = this;
                metricsRepository$userConsentAPIRequest$1 = new MetricsRepository$userConsentAPIRequest$1(metricsRepository, continuationImpl);
            }
        } else {
            metricsRepository = this;
            metricsRepository$userConsentAPIRequest$1 = new MetricsRepository$userConsentAPIRequest$1(metricsRepository, continuationImpl);
        }
        MetricsRepository$userConsentAPIRequest$1 metricsRepository$userConsentAPIRequest$2 = metricsRepository$userConsentAPIRequest$1;
        Object obj = metricsRepository$userConsentAPIRequest$2.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = metricsRepository$userConsentAPIRequest$2.m;
        if (i3 == 0) {
            ResultKt.b(obj);
            String project = metricConfig.getProject();
            String platform = metricConfig.getPlatform();
            UserConsent userConsent = new UserConsent(metricsRepository.g(), Utils.b(context2), project, metricConfig.getAppVersion(), metricConfig.getUserType(), platform, metricConfig.getOperatingSystem(), Utils.e(context2), metricsRepository.f() + System.currentTimeMillis());
            String str = "userConsentPayload " + userConsent;
            if (Logger.a) {
                String strA = Logger.a();
                Log.i(strA, str);
                ContextScope contextScope = FileLogger.a;
                wa.l(context2, strA, " SENSITIVE: ", str);
            }
            Json json = JsonCodec.a;
            strB = JsonCodec.b(UserConsent.INSTANCE.serializer(), userConsent);
            RequestInfoDao requestInfoDaoA = h.a(context2).A();
            RequestInfoEntity requestInfoEntity = new RequestInfoEntity(System.currentTimeMillis(), "user_consent", 0L, 4, null);
            metricsRepository$userConsentAPIRequest$2.i = context2;
            metricsRepository$userConsentAPIRequest$2.j = strB;
            metricsRepository$userConsentAPIRequest$2.m = 1;
            if (requestInfoDaoA.insertRequestInfo(requestInfoEntity, metricsRepository$userConsentAPIRequest$2) != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str2 = metricsRepository$userConsentAPIRequest$2.j;
        Context context3 = metricsRepository$userConsentAPIRequest$2.i;
        ResultKt.b(obj);
        strB = str2;
        context2 = context3;
        Lazy lazy = RestApiClient.b;
        RestApiClient restApiClientA = RestApiClient.Companion.a();
        String strE = e();
        String strA2 = Utils.a(context2, strB);
        metricsRepository$userConsentAPIRequest$2.i = null;
        metricsRepository$userConsentAPIRequest$2.j = null;
        metricsRepository$userConsentAPIRequest$2.m = 2;
        restApiClientA.getClass();
        Object objB = restApiClientA.b(HttpMethod.d, strE.concat("/metrics-server/metrics/user"), strA2, RestApiClient.a(strB), metricsRepository$userConsentAPIRequest$2);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}
