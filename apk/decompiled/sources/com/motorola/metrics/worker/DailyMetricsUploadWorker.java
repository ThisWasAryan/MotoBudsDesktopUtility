package com.motorola.metrics.worker;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;
import com.motorola.metrics.common.FileLogger;
import com.motorola.metrics.common.JsonCodec;
import com.motorola.metrics.common.Logger;
import com.motorola.metrics.common.MetricUploadUtils;
import com.motorola.metrics.common.MetricUploadUtilsKt;
import com.motorola.metrics.common.PreferenceStore;
import com.motorola.metrics.common.Utils;
import com.motorola.metrics.dao.MetricsDao;
import com.motorola.metrics.data.RegistrationDataSource;
import com.motorola.metrics.database.MetricsDatabase;
import com.motorola.metrics.entity.MetricsEntity;
import com.motorola.metrics.models.Error;
import com.motorola.metrics.models.ErrorMessage;
import com.motorola.metrics.models.MetricConfig;
import com.motorola.metrics.models.MetricItem;
import com.motorola.metrics.models.MetricsPayload;
import com.motorola.metrics.models.ServerResponse;
import com.motorola.metrics.repository.MetricsRepository;
import defpackage.e3;
import defpackage.j;
import defpackage.u4;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/motorola/metrics/worker/DailyMetricsUploadWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DailyMetricsUploadWorker extends CoroutineWorker {
    public final Context g;
    public MetricsRepository h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/worker/DailyMetricsUploadWorker$Companion;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static void a(Context context) {
            context.getClass();
            RegistrationDataSource registrationDataSource = Utils.g(context).c;
            long j = registrationDataSource.a().getLong("metric_repeat_interval", 24L);
            String str = "Metric work enqueue() with repeatInterval " + registrationDataSource.a().getLong("metric_repeat_interval", 24L) + " hours with package: " + context.getPackageName();
            String strA = Logger.a();
            Log.d(strA, str);
            ContextScope contextScope = FileLogger.a;
            FileLogger.b(context, strA + " DEBUG: " + str);
            Constraints.Builder builder = new Constraints.Builder();
            builder.b();
            Constraints constraintsA = builder.a();
            TimeUnit timeUnit = TimeUnit.HOURS;
            PeriodicWorkRequest.Builder builder2 = (PeriodicWorkRequest.Builder) new PeriodicWorkRequest.Builder(DailyMetricsUploadWorker.class, j, timeUnit).e(j, timeUnit);
            builder2.c.constraints = constraintsA;
            PeriodicWorkRequest periodicWorkRequest = (PeriodicWorkRequest) ((PeriodicWorkRequest.Builder) builder2.d(1L)).a();
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
            workManagerImplC.getClass();
            workManagerImplC.b("periodic_metrics_upload_worker", ExistingPeriodicWorkPolicy.g, periodicWorkRequest);
            Utils.i(context, "periodic_metrics_upload_worker");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyMetricsUploadWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // androidx.work.CoroutineWorker
    public final Object b(Continuation continuation) {
        DailyMetricsUploadWorker$doWork$1 dailyMetricsUploadWorker$doWork$1;
        if (continuation instanceof DailyMetricsUploadWorker$doWork$1) {
            dailyMetricsUploadWorker$doWork$1 = (DailyMetricsUploadWorker$doWork$1) continuation;
            int i = dailyMetricsUploadWorker$doWork$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                dailyMetricsUploadWorker$doWork$1.k = i - Integer.MIN_VALUE;
            } else {
                dailyMetricsUploadWorker$doWork$1 = new DailyMetricsUploadWorker$doWork$1(this, (ContinuationImpl) continuation);
            }
        } else {
            dailyMetricsUploadWorker$doWork$1 = new DailyMetricsUploadWorker$doWork$1(this, (ContinuationImpl) continuation);
        }
        Object obj = dailyMetricsUploadWorker$doWork$1.i;
        Object obj2 = CoroutineSingletons.f;
        int i2 = dailyMetricsUploadWorker$doWork$1.k;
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
            String str = "Inside metric doWork with package: " + context.getPackageName();
            String strA = Logger.a();
            Log.d(strA, str);
            ContextScope contextScope = FileLogger.a;
            FileLogger.b(context, strA + " DEBUG: " + str);
            this.h = Utils.g(context);
            Context context2 = this.a;
            context2.getClass();
            MetricUploadUtils.Companion.a(context2).a().edit().putLong("last_daily_worker_time", System.currentTimeMillis()).commit();
            MetricsRepository metricsRepository = this.h;
            String strL = metricsRepository != null ? metricsRepository.l(context) : null;
            if (strL != null && strL.length() != 0) {
                MetricsRepository metricsRepository2 = this.h;
                if (metricsRepository2 != null && metricsRepository2.g()) {
                    String strA2 = Logger.a();
                    Log.d(strA2, "Trying daily metric upload now");
                    FileLogger.b(context, strA2.concat(" DEBUG: Trying daily metric upload now"));
                    dailyMetricsUploadWorker$doWork$1.k = 1;
                    Object objC = c(strL, dailyMetricsUploadWorker$doWork$1);
                    return objC == obj2 ? obj2 : objC;
                }
                String strA3 = Logger.a();
                Log.d(strA3, "User consent disabled, not uploading data");
                FileLogger.b(context, strA3.concat(" DEBUG: User consent disabled, not uploading data"));
                MetricsRepository metricsRepository3 = this.h;
                if (metricsRepository3 != null) {
                    metricsRepository3.t(context, "failure", "USER_CONSENT_DISABLED", null);
                }
                return ListenableWorker.Result.a();
            }
            String strA4 = Logger.a();
            Log.d(strA4, "Auth token is not available, retry metric upload later");
            FileLogger.b(context, strA4.concat(" DEBUG: Auth token is not available, retry metric upload later"));
            MetricsRepository metricsRepository4 = this.h;
            if (metricsRepository4 != null) {
                metricsRepository4.t(context, "failure", "AUTH_TOKEN_UNAVAILABLE", null);
            }
            return new ListenableWorker.Result.Retry();
        } catch (Exception e) {
            String str2 = "Exception in DailyMetricsUploadWorker, " + e.getMessage() + ", retrying";
            String strA5 = Logger.a();
            Log.e(strA5, str2);
            if (context != null) {
                ContextScope contextScope2 = FileLogger.a;
                wa.l(context, strA5, " ERROR: ", str2);
            }
            MetricsRepository metricsRepository5 = this.h;
            if (metricsRepository5 != null) {
                metricsRepository5.t(context, "failure", "EXCEPTION", e.toString());
            }
            return new ListenableWorker.Result.Retry();
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:114:0x0426  */
    /* JADX WARN: Code duplicated, block: B:116:0x042a  */
    /* JADX WARN: Code duplicated, block: B:118:0x043b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0440  */
    /* JADX WARN: Code duplicated, block: B:121:0x0448  */
    /* JADX WARN: Code duplicated, block: B:125:0x048c  */
    /* JADX WARN: Code duplicated, block: B:129:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:130:0x04be  */
    /* JADX WARN: Code duplicated, block: B:133:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:135:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:157:0x0544  */
    /* JADX WARN: Code duplicated, block: B:162:0x0555  */
    /* JADX WARN: Code duplicated, block: B:165:0x0568  */
    /* JADX WARN: Code duplicated, block: B:166:0x0570  */
    /* JADX WARN: Code duplicated, block: B:169:0x0576  */
    /* JADX WARN: Code duplicated, block: B:170:0x0578  */
    /* JADX WARN: Code duplicated, block: B:175:0x0589  */
    /* JADX WARN: Code duplicated, block: B:179:0x0594  */
    /* JADX WARN: Code duplicated, block: B:182:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:184:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:187:0x05be  */
    /* JADX WARN: Code duplicated, block: B:201:0x060d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0613  */
    /* JADX WARN: Code duplicated, block: B:210:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x01df  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x0201  */
    /* JADX WARN: Code duplicated, block: B:67:0x0247  */
    /* JADX WARN: Code duplicated, block: B:70:0x024d  */
    /* JADX WARN: Code duplicated, block: B:74:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0313  */
    /* JADX WARN: Code duplicated, block: B:82:0x031d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0356  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x048c -> B:15:0x0067). Please report as a decompilation issue!!! */
    public final Object c(String str, ContinuationImpl continuationImpl) {
        DailyMetricsUploadWorker$uploadMetricsDaily$1 dailyMetricsUploadWorker$uploadMetricsDaily$1;
        MetricConfig metricConfig;
        Object obj;
        String str2;
        List list;
        int i;
        MetricConfig metricConfigC;
        long j;
        Iterator a;
        int i2;
        DailyMetricsUploadWorker$uploadMetricsDaily$1 dailyMetricsUploadWorker$uploadMetricsDaily$2;
        long j2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str3;
        DailyMetricsUploadWorker dailyMetricsUploadWorker;
        int i7;
        String strJ;
        Context context;
        String strA;
        List<MetricsEntity> list2;
        int i8;
        String str4;
        ServerResponse serverResponse;
        long j3;
        int i9;
        MetricConfig metricConfig2;
        long j4;
        Iterator it;
        int i10;
        String str5;
        int i11;
        CoroutineSingletons coroutineSingletons;
        Error error;
        String str6;
        MetricsRepository metricsRepository;
        CoroutineSingletons coroutineSingletons2;
        int i12;
        int i13;
        String str7;
        String str8;
        int size;
        int i14;
        CoroutineSingletons coroutineSingletons3;
        long j5;
        long j6;
        int i15;
        int i16;
        int i17;
        List<MetricsEntity> list3;
        long j7;
        String str9;
        int i18;
        int i19;
        List<MetricsEntity> list4;
        ServerResponse serverResponse2;
        String str10;
        String str11;
        Context context2;
        String strA2;
        ServerResponse serverResponse3;
        String str12;
        String str13;
        Error error2;
        String string;
        Context context3;
        String strA3;
        String description;
        String string2;
        Context context4;
        String strA4;
        MetricsRepository metricsRepository2;
        String description2;
        Error error3;
        ErrorMessage message;
        Error error4;
        ErrorMessage message2;
        Error error5;
        ErrorMessage message3;
        Integer code;
        Object objDeleteRows;
        MetricsDao metricsDaoZ;
        Iterator it2;
        List<MetricsEntity> list5;
        CoroutineSingletons coroutineSingletons4;
        Object objI;
        List<MetricsEntity> list6;
        String string3;
        Context context5;
        String strA5;
        MetricsRepository metricsRepository3;
        ArrayList arrayList;
        Iterator it3;
        String str14;
        Object failure;
        MetricItem metricItem;
        DailyMetricsUploadWorker dailyMetricsUploadWorker2 = this;
        if (continuationImpl instanceof DailyMetricsUploadWorker$uploadMetricsDaily$1) {
            dailyMetricsUploadWorker$uploadMetricsDaily$1 = (DailyMetricsUploadWorker$uploadMetricsDaily$1) continuationImpl;
            int i20 = dailyMetricsUploadWorker$uploadMetricsDaily$1.x;
            if ((i20 & Integer.MIN_VALUE) != 0) {
                dailyMetricsUploadWorker$uploadMetricsDaily$1.x = i20 - Integer.MIN_VALUE;
            } else {
                dailyMetricsUploadWorker$uploadMetricsDaily$1 = new DailyMetricsUploadWorker$uploadMetricsDaily$1(dailyMetricsUploadWorker2, continuationImpl);
            }
        } else {
            dailyMetricsUploadWorker$uploadMetricsDaily$1 = new DailyMetricsUploadWorker$uploadMetricsDaily$1(dailyMetricsUploadWorker2, continuationImpl);
        }
        Object obj2 = dailyMetricsUploadWorker$uploadMetricsDaily$1.v;
        CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.f;
        int i21 = dailyMetricsUploadWorker$uploadMetricsDaily$1.x;
        String str15 = "ERROR";
        String str16 = "failure";
        String str17 = " DEBUG: ";
        if (i21 != 0) {
            if (i21 == 1) {
                obj = obj2;
                metricConfig = null;
                str2 = dailyMetricsUploadWorker$uploadMetricsDaily$1.i;
                ResultKt.b(obj);
            } else {
                if (i21 == 2) {
                    str15 = "ERROR";
                    int i22 = dailyMetricsUploadWorker$uploadMetricsDaily$1.s;
                    int i23 = dailyMetricsUploadWorker$uploadMetricsDaily$1.r;
                    int i24 = dailyMetricsUploadWorker$uploadMetricsDaily$1.q;
                    int i25 = dailyMetricsUploadWorker$uploadMetricsDaily$1.p;
                    long j8 = dailyMetricsUploadWorker$uploadMetricsDaily$1.u;
                    long j9 = dailyMetricsUploadWorker$uploadMetricsDaily$1.t;
                    i4 = dailyMetricsUploadWorker$uploadMetricsDaily$1.o;
                    List<MetricsEntity> list7 = dailyMetricsUploadWorker$uploadMetricsDaily$1.m;
                    Iterator it4 = dailyMetricsUploadWorker$uploadMetricsDaily$1.l;
                    MetricConfig metricConfig3 = dailyMetricsUploadWorker$uploadMetricsDaily$1.k;
                    List list8 = dailyMetricsUploadWorker$uploadMetricsDaily$1.j;
                    String str18 = dailyMetricsUploadWorker$uploadMetricsDaily$1.i;
                    ResultKt.b(obj2);
                    i18 = i23;
                    str9 = " DEBUG: ";
                    it2 = it4;
                    list = list8;
                    i6 = i25;
                    i19 = i22;
                    metricConfigC = metricConfig3;
                    str4 = "failure";
                    list5 = list7;
                    j2 = j9;
                    j = j8;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2 = dailyMetricsUploadWorker$uploadMetricsDaily$1;
                    i3 = i24;
                    str10 = str18;
                    coroutineSingletons4 = coroutineSingletons5;
                    objI = obj2;
                    serverResponse2 = (ServerResponse) objI;
                    coroutineSingletons = coroutineSingletons4;
                    j7 = j2;
                    list4 = list5;
                    it = it2;
                    str2 = str10;
                    int i26 = i19;
                    int i27 = i4;
                    i8 = i3;
                    int i28 = i18;
                    str11 = "Metric response " + serverResponse2;
                    context2 = dailyMetricsUploadWorker2.g;
                    i16 = i28;
                    strA2 = Logger.a();
                    Log.i(strA2, str11);
                    if (context2 != null) {
                        ContextScope contextScope = FileLogger.a;
                        wa.l(context2, strA2, " INFO: ", str11);
                    }
                    Context context6 = dailyMetricsUploadWorker2.g;
                    context6.getClass();
                    MetricUploadUtils metricUploadUtilsA = MetricUploadUtils.Companion.a(context6);
                    metricUploadUtilsA.a().edit().putString("dm_last_request_date", metricUploadUtilsA.a).commit();
                    MetricUploadUtils.Companion.a(context6).a().edit().putLong("dm_last_request_time", System.currentTimeMillis()).commit();
                    if (serverResponse2 == null && serverResponse2.getSuccess()) {
                        String str19 = "Upload success, " + serverResponse2.getError();
                        Context context7 = dailyMetricsUploadWorker2.g;
                        String strA6 = Logger.a();
                        Log.d(strA6, str19);
                        if (context7 != null) {
                            ContextScope contextScope2 = FileLogger.a;
                            str5 = str9;
                            wa.l(context7, strA6, str5, str19);
                        } else {
                            str5 = str9;
                        }
                        if (dailyMetricsUploadWorker2.h != null) {
                            Context context8 = dailyMetricsUploadWorker2.g;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.i = str2;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.j = list;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.k = metricConfigC;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.l = it;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.m = list4;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.n = serverResponse2;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.o = i27;
                            long j10 = j7;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.t = j10;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.u = j;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.p = i6;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.q = i8;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.r = i16;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.s = i26;
                            serverResponse = serverResponse2;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.x = 3;
                            Unit unit = Unit.a;
                            if (list4 != null) {
                                String strA7 = Logger.a();
                                i15 = i26;
                                Log.d(strA7, "Data uploaded successfully, deleting data from daily DB");
                                if (context8 != null) {
                                    ContextScope contextScope3 = FileLogger.a;
                                    FileLogger.b(context8, strA7.concat(" DEBUG: Data uploaded successfully, deleting data from daily DB"));
                                }
                                MetricsDatabase metricsDatabase = MetricsRepository.j;
                                if (metricsDatabase == null || (metricsDaoZ = metricsDatabase.z()) == null || (objDeleteRows = metricsDaoZ.deleteRows(list4, dailyMetricsUploadWorker$uploadMetricsDaily$2)) != CoroutineSingletons.f) {
                                }
                                if (objDeleteRows == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                list3 = list4;
                                str2 = str2;
                                i17 = i27;
                                j3 = j10;
                                i9 = i17;
                                list2 = list3;
                                j4 = j;
                                metricConfig2 = metricConfigC;
                                i10 = i16;
                                i11 = i15;
                            } else {
                                i15 = i26;
                            }
                            objDeleteRows = unit;
                            if (objDeleteRows == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            list3 = list4;
                            str2 = str2;
                            i17 = i27;
                            j3 = j10;
                            i9 = i17;
                            list2 = list3;
                            j4 = j;
                            metricConfig2 = metricConfigC;
                            i10 = i16;
                            i11 = i15;
                        } else {
                            coroutineSingletons = coroutineSingletons;
                            serverResponse = serverResponse2;
                            list2 = list4;
                            long j11 = j;
                            i9 = i27;
                            j3 = j7;
                            i11 = i26;
                            metricConfig2 = metricConfigC;
                            i10 = i16;
                            j4 = j11;
                        }
                        error = serverResponse.getError();
                        str6 = str5;
                        metricsRepository = dailyMetricsUploadWorker2.h;
                        if (error == null) {
                            coroutineSingletons2 = coroutineSingletons;
                            if (metricsRepository != null) {
                                i12 = i11;
                                i13 = i10;
                                metricsRepository.t(dailyMetricsUploadWorker2.g, "success", null, null);
                            } else {
                                i12 = i11;
                                i13 = i10;
                            }
                        } else {
                            coroutineSingletons2 = coroutineSingletons;
                            i12 = i11;
                            i13 = i10;
                            if (metricsRepository != null) {
                                String string4 = serverResponse.getError().toString();
                                Context context9 = dailyMetricsUploadWorker2.g;
                                str7 = str15;
                                str8 = str4;
                                metricsRepository.t(context9, str8, str7, string4);
                            }
                            size = list2.size() + i8;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.i = str2;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.j = list;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.k = metricConfig2;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.l = it;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.m = null;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.n = null;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.o = i9;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.t = j3;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.u = j4;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.p = i6;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.q = size;
                            i14 = i13;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.r = i14;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.s = i12;
                            dailyMetricsUploadWorker$uploadMetricsDaily$2.x = 4;
                            coroutineSingletons3 = coroutineSingletons2;
                            if (DelayKt.b(j4, dailyMetricsUploadWorker$uploadMetricsDaily$2) == coroutineSingletons3) {
                                return coroutineSingletons3;
                            }
                            i = i14;
                            j5 = j3;
                            j6 = j4;
                            i3 = size;
                            i4 = i9;
                        }
                        str7 = str15;
                        str8 = str4;
                        size = list2.size() + i8;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.i = str2;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.j = list;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.k = metricConfig2;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.l = it;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.m = null;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.n = null;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.o = i9;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.t = j3;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.u = j4;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.p = i6;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.q = size;
                        i14 = i13;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.r = i14;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.s = i12;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.x = 4;
                        coroutineSingletons3 = coroutineSingletons2;
                        if (DelayKt.b(j4, dailyMetricsUploadWorker$uploadMetricsDaily$2) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        i = i14;
                        j5 = j3;
                        j6 = j4;
                        i3 = size;
                        i4 = i9;
                    } else {
                        serverResponse3 = serverResponse2;
                        str12 = str15;
                        str13 = str4;
                        StringBuilder sb = new StringBuilder("something went wrong ");
                        if (serverResponse3 != null) {
                            error2 = serverResponse3.getError();
                        } else {
                            error2 = null;
                        }
                        sb.append(error2);
                        string = sb.toString();
                        dailyMetricsUploadWorker = this;
                        context3 = dailyMetricsUploadWorker.g;
                        strA3 = Logger.a();
                        Log.e(strA3, string);
                        if (context3 != null) {
                            ContextScope contextScope4 = FileLogger.a;
                            wa.l(context3, strA3, " ERROR: ", string);
                        }
                        if (serverResponse3 == null && (error5 = serverResponse3.getError()) != null && (message3 = error5.getMessage()) != null && (code = message3.getCode()) != null && code.intValue() == 401) {
                            Context context10 = dailyMetricsUploadWorker.g;
                            String strA8 = Logger.a();
                            Log.d(strA8, "Unauthorized, remove token");
                            if (context10 != null) {
                                ContextScope contextScope5 = FileLogger.a;
                                FileLogger.b(context10, strA8.concat(" DEBUG: Unauthorized, remove token"));
                            }
                            MetricsRepository metricsRepository4 = dailyMetricsUploadWorker.h;
                            if (metricsRepository4 != null) {
                                PreferenceStore preferenceStore = metricsRepository4.a.a;
                                preferenceStore.getClass();
                                preferenceStore.a.edit().remove("token").commit();
                            }
                            MetricsRepository metricsRepository5 = dailyMetricsUploadWorker.h;
                            if (metricsRepository5 != null) {
                                metricsRepository5.t(dailyMetricsUploadWorker.g, str13, "AUTH_TOKEN_UNAVAILABLE", null);
                            }
                            return new ListenableWorker.Result.Retry();
                        }
                        StringBuilder sb2 = new StringBuilder("Error in upload metrics ");
                        if (serverResponse3 != null || (error4 = serverResponse3.getError()) == null || (message2 = error4.getMessage()) == null) {
                            description = null;
                        } else {
                            description = message2.getDescription();
                        }
                        sb2.append(description);
                        string2 = sb2.toString();
                        context4 = dailyMetricsUploadWorker.g;
                        strA4 = Logger.a();
                        Log.d(strA4, string2);
                        if (context4 != null) {
                            ContextScope contextScope6 = FileLogger.a;
                            str3 = str9;
                            wa.l(context4, strA4, str3, string2);
                        } else {
                            str3 = str9;
                        }
                        metricsRepository2 = dailyMetricsUploadWorker.h;
                        if (metricsRepository2 != null) {
                            if (serverResponse3 != null || (error3 = serverResponse3.getError()) == null || (message = error3.getMessage()) == null) {
                                description2 = null;
                            } else {
                                description2 = message.getDescription();
                            }
                            metricsRepository2.t(dailyMetricsUploadWorker.g, str13, str12, description2);
                        }
                        i3 = i8;
                        i5 = 1;
                    }
                    i7 = i6;
                    if (i3 < list.size()) {
                        i = i5;
                        return i != 0 ? new ListenableWorker.Result.Retry() : ListenableWorker.Result.a();
                    }
                    strJ = e3.j("Batch limit of ", i7, " reached with remaining items in DB. Retry later");
                    context = dailyMetricsUploadWorker.g;
                    strA = Logger.a();
                    Log.d(strA, strJ);
                    if (context != null) {
                        ContextScope contextScope7 = FileLogger.a;
                        wa.l(context, strA, str3, strJ);
                    }
                    return new ListenableWorker.Result.Retry();
                }
                if (i21 == 3) {
                    str15 = "ERROR";
                    int i29 = dailyMetricsUploadWorker$uploadMetricsDaily$1.s;
                    int i30 = dailyMetricsUploadWorker$uploadMetricsDaily$1.r;
                    int i31 = dailyMetricsUploadWorker$uploadMetricsDaily$1.q;
                    int i32 = dailyMetricsUploadWorker$uploadMetricsDaily$1.p;
                    long j12 = dailyMetricsUploadWorker$uploadMetricsDaily$1.u;
                    long j13 = dailyMetricsUploadWorker$uploadMetricsDaily$1.t;
                    i17 = dailyMetricsUploadWorker$uploadMetricsDaily$1.o;
                    ServerResponse serverResponse4 = dailyMetricsUploadWorker$uploadMetricsDaily$1.n;
                    List<MetricsEntity> list9 = dailyMetricsUploadWorker$uploadMetricsDaily$1.m;
                    Iterator it5 = dailyMetricsUploadWorker$uploadMetricsDaily$1.l;
                    MetricConfig metricConfig4 = dailyMetricsUploadWorker$uploadMetricsDaily$1.k;
                    List list10 = dailyMetricsUploadWorker$uploadMetricsDaily$1.j;
                    str2 = dailyMetricsUploadWorker$uploadMetricsDaily$1.i;
                    ResultKt.b(obj2);
                    i16 = i30;
                    list = list10;
                    str4 = "failure";
                    it = it5;
                    i15 = i29;
                    i8 = i31;
                    str5 = " DEBUG: ";
                    serverResponse = serverResponse4;
                    i6 = i32;
                    metricConfigC = metricConfig4;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2 = dailyMetricsUploadWorker$uploadMetricsDaily$1;
                    coroutineSingletons = coroutineSingletons5;
                    list3 = list9;
                    j3 = j13;
                    j = j12;
                    i9 = i17;
                    list2 = list3;
                    j4 = j;
                    metricConfig2 = metricConfigC;
                    i10 = i16;
                    i11 = i15;
                    error = serverResponse.getError();
                    str6 = str5;
                    metricsRepository = dailyMetricsUploadWorker2.h;
                    if (error == null) {
                        coroutineSingletons2 = coroutineSingletons;
                        if (metricsRepository != null) {
                            i12 = i11;
                            i13 = i10;
                            metricsRepository.t(dailyMetricsUploadWorker2.g, "success", null, null);
                        } else {
                            i12 = i11;
                            i13 = i10;
                        }
                    } else {
                        coroutineSingletons2 = coroutineSingletons;
                        i12 = i11;
                        i13 = i10;
                        if (metricsRepository != null) {
                            String string5 = serverResponse.getError().toString();
                            Context context11 = dailyMetricsUploadWorker2.g;
                            str7 = str15;
                            str8 = str4;
                            metricsRepository.t(context11, str8, str7, string5);
                        }
                        size = list2.size() + i8;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.i = str2;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.j = list;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.k = metricConfig2;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.l = it;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.m = null;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.n = null;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.o = i9;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.t = j3;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.u = j4;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.p = i6;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.q = size;
                        i14 = i13;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.r = i14;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.s = i12;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.x = 4;
                        coroutineSingletons3 = coroutineSingletons2;
                        if (DelayKt.b(j4, dailyMetricsUploadWorker$uploadMetricsDaily$2) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        i = i14;
                        j5 = j3;
                        j6 = j4;
                        i3 = size;
                        i4 = i9;
                    }
                    str7 = str15;
                    str8 = str4;
                    size = list2.size() + i8;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.i = str2;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.j = list;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.k = metricConfig2;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.l = it;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.m = null;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.n = null;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.o = i9;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.t = j3;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.u = j4;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.p = i6;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.q = size;
                    i14 = i13;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.r = i14;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.s = i12;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.x = 4;
                    coroutineSingletons3 = coroutineSingletons2;
                    if (DelayKt.b(j4, dailyMetricsUploadWorker$uploadMetricsDaily$2) == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                    i = i14;
                    j5 = j3;
                    j6 = j4;
                    i3 = size;
                    i4 = i9;
                } else {
                    if (i21 != 4) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i33 = dailyMetricsUploadWorker$uploadMetricsDaily$1.r;
                    int i34 = dailyMetricsUploadWorker$uploadMetricsDaily$1.q;
                    int i35 = dailyMetricsUploadWorker$uploadMetricsDaily$1.p;
                    long j14 = dailyMetricsUploadWorker$uploadMetricsDaily$1.u;
                    long j15 = dailyMetricsUploadWorker$uploadMetricsDaily$1.t;
                    int i36 = dailyMetricsUploadWorker$uploadMetricsDaily$1.o;
                    Iterator it6 = dailyMetricsUploadWorker$uploadMetricsDaily$1.l;
                    metricConfig2 = dailyMetricsUploadWorker$uploadMetricsDaily$1.k;
                    List list11 = dailyMetricsUploadWorker$uploadMetricsDaily$1.j;
                    str2 = dailyMetricsUploadWorker$uploadMetricsDaily$1.i;
                    ResultKt.b(obj2);
                    j5 = j15;
                    str8 = "failure";
                    it = it6;
                    str6 = " DEBUG: ";
                    i6 = i35;
                    str7 = "ERROR";
                    dailyMetricsUploadWorker$uploadMetricsDaily$2 = dailyMetricsUploadWorker$uploadMetricsDaily$1;
                    coroutineSingletons3 = coroutineSingletons5;
                    i = i33;
                    list = list11;
                    j6 = j14;
                    i3 = i34;
                    i4 = i36;
                }
            }
            coroutineSingletons5 = coroutineSingletons3;
            str15 = str7;
            a = it;
            metricConfigC = metricConfig2;
            j = j6;
            j2 = j5;
            metricConfig = null;
            str16 = str8;
            i2 = i6;
            str17 = str6;
            dailyMetricsUploadWorker2 = this;
            str10 = str2;
            if (a.hasNext()) {
                str4 = str16;
                int i37 = i + 1;
                coroutineSingletons = coroutineSingletons5;
                list6 = (List) a.next();
                i19 = i;
                StringBuilder sbP = e3.p("uploading batch ", i37, " with ");
                sbP.append(list6.size());
                sbP.append(" items");
                string3 = sbP.toString();
                context5 = dailyMetricsUploadWorker2.g;
                i18 = i37;
                strA5 = Logger.a();
                Log.d(strA5, string3);
                if (context5 != null) {
                    ContextScope contextScope8 = FileLogger.a;
                    wa.l(context5, strA5, str17, string3);
                }
                metricsRepository3 = dailyMetricsUploadWorker2.h;
                if (metricsRepository3 != null) {
                    Context context12 = dailyMetricsUploadWorker2.g;
                    context12.getClass();
                    metricConfigC.getClass();
                    arrayList = new ArrayList();
                    for (MetricsEntity metricsEntity : list6) {
                        try {
                            String tag = metricsEntity.getTag();
                            Json json = JsonCodec.a;
                            str14 = str17;
                            try {
                                failure = new MetricItem(tag, JsonElementKt.f(JsonCodec.a.c(metricsEntity.getEvent().toString())), metricsEntity.getMetricTimestamp(), metricsEntity.getMetricTimezone(), metricsEntity.getMetricsVersion());
                            } catch (Throwable th) {
                                th = th;
                                failure = new Result.Failure(th);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            str14 = str17;
                        }
                        if (failure instanceof Result.Failure) {
                            failure = metricConfig;
                        }
                        metricItem = (MetricItem) failure;
                        if (metricItem != null) {
                            arrayList.add(metricItem);
                        }
                        str17 = str14;
                    }
                    str9 = str17;
                    Json json2 = JsonCodec.a;
                    KSerializer<MetricsPayload> kSerializerSerializer = MetricsPayload.INSTANCE.serializer();
                    String strB = Utils.b(context12);
                    String strD = Utils.d();
                    String string6 = UUID.randomUUID().toString();
                    string6.getClass();
                    String project = metricConfigC.getProject();
                    String appVersion = metricConfigC.getAppVersion();
                    String userType = metricConfigC.getUserType();
                    String platform = metricConfigC.getPlatform();
                    String operatingSystem = metricConfigC.getOperatingSystem();
                    Utils.c();
                    String str20 = Build.VERSION.RELEASE;
                    String strB2 = JsonCodec.b(kSerializerSerializer, new MetricsPayload(strB, arrayList, strD, string6, "Daily", project, appVersion, userType, platform, operatingSystem, Utils.e(context12)));
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.i = str10;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.j = list;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.k = metricConfigC;
                    it3 = a;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.l = it3;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.m = list6;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.n = metricConfig;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.o = i4;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.t = j2;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.u = j;
                    i6 = i2;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.p = i6;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.q = i3;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.r = i18;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.s = i19;
                    dailyMetricsUploadWorker$uploadMetricsDaily$2.x = 2;
                    objI = metricsRepository3.i(str10, strB2, dailyMetricsUploadWorker$uploadMetricsDaily$2);
                    coroutineSingletons4 = coroutineSingletons;
                    if (objI == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                    it2 = it3;
                    list5 = list6;
                    serverResponse2 = (ServerResponse) objI;
                    coroutineSingletons = coroutineSingletons4;
                    j7 = j2;
                    list4 = list5;
                    it = it2;
                } else {
                    it = a;
                    str9 = str17;
                    i6 = i2;
                    j7 = j2;
                    serverResponse2 = null;
                    list4 = list6;
                }
                str2 = str10;
                int i210 = i19;
                int i211 = i4;
                i8 = i3;
                int i212 = i18;
                str11 = "Metric response " + serverResponse2;
                context2 = dailyMetricsUploadWorker2.g;
                i16 = i212;
                strA2 = Logger.a();
                Log.i(strA2, str11);
                if (context2 != null) {
                    ContextScope contextScope9 = FileLogger.a;
                    wa.l(context2, strA2, " INFO: ", str11);
                }
                Context context13 = dailyMetricsUploadWorker2.g;
                context13.getClass();
                MetricUploadUtils metricUploadUtilsA2 = MetricUploadUtils.Companion.a(context13);
                metricUploadUtilsA2.a().edit().putString("dm_last_request_date", metricUploadUtilsA2.a).commit();
                MetricUploadUtils.Companion.a(context13).a().edit().putLong("dm_last_request_time", System.currentTimeMillis()).commit();
                if (serverResponse2 == null) {
                }
                serverResponse3 = serverResponse2;
                str12 = str15;
                str13 = str4;
                StringBuilder sb3 = new StringBuilder("something went wrong ");
                if (serverResponse3 != null) {
                    error2 = serverResponse3.getError();
                } else {
                    error2 = null;
                }
                sb3.append(error2);
                string = sb3.toString();
                dailyMetricsUploadWorker = this;
                context3 = dailyMetricsUploadWorker.g;
                strA3 = Logger.a();
                Log.e(strA3, string);
                if (context3 != null) {
                    ContextScope contextScope10 = FileLogger.a;
                    wa.l(context3, strA3, " ERROR: ", string);
                }
                if (serverResponse3 == null) {
                }
                StringBuilder sb4 = new StringBuilder("Error in upload metrics ");
                if (serverResponse3 != null) {
                    description = null;
                } else {
                    description = null;
                }
                sb4.append(description);
                string2 = sb4.toString();
                context4 = dailyMetricsUploadWorker.g;
                strA4 = Logger.a();
                Log.d(strA4, string2);
                if (context4 != null) {
                    ContextScope contextScope11 = FileLogger.a;
                    str3 = str9;
                    wa.l(context4, strA4, str3, string2);
                } else {
                    str3 = str9;
                }
                metricsRepository2 = dailyMetricsUploadWorker.h;
                if (metricsRepository2 != null) {
                    if (serverResponse3 != null) {
                        description2 = null;
                    } else {
                        description2 = null;
                    }
                    metricsRepository2.t(dailyMetricsUploadWorker.g, str13, str12, description2);
                }
                i3 = i8;
                i5 = 1;
            } else {
                dailyMetricsUploadWorker = dailyMetricsUploadWorker2;
                str3 = str17;
                i6 = i2;
                i5 = i4;
            }
            i7 = i6;
            if (i3 < list.size()) {
                i = i5;
                if (i != 0) {
                }
            }
            strJ = e3.j("Batch limit of ", i7, " reached with remaining items in DB. Retry later");
            context = dailyMetricsUploadWorker.g;
            strA = Logger.a();
            Log.d(strA, strJ);
            if (context != null) {
                ContextScope contextScope12 = FileLogger.a;
                wa.l(context, strA, str3, strJ);
            }
            return new ListenableWorker.Result.Retry();
        }
        metricConfig = null;
        ResultKt.b(obj2);
        MetricsDao metricsDaoZ2 = MetricsRepository.h.a(dailyMetricsUploadWorker2.g).z();
        dailyMetricsUploadWorker$uploadMetricsDaily$1.i = str;
        dailyMetricsUploadWorker$uploadMetricsDaily$1.x = 1;
        Object allData = metricsDaoZ2.getAllData(dailyMetricsUploadWorker$uploadMetricsDaily$1);
        if (allData == coroutineSingletons5) {
            return coroutineSingletons5;
        }
        obj = allData;
        str2 = str;
        list = (List) obj;
        i = 0;
        if (list == null || list.isEmpty()) {
            Context context14 = dailyMetricsUploadWorker2.g;
            String strA9 = Logger.a();
            Log.d(strA9, "Daily job triggered but no items in db");
            if (context14 != null) {
                ContextScope contextScope13 = FileLogger.a;
                FileLogger.b(context14, strA9.concat(" DEBUG: Daily job triggered but no items in db"));
            }
            MetricsRepository metricsRepository6 = dailyMetricsUploadWorker2.h;
            if (metricsRepository6 != null) {
                metricsRepository6.t(dailyMetricsUploadWorker2.g, "failure", "NO_DATA", null);
            }
        } else {
            MetricsRepository metricsRepository7 = dailyMetricsUploadWorker2.h;
            metricConfigC = metricsRepository7 != null ? metricsRepository7.c(dailyMetricsUploadWorker2.g) : metricConfig;
            if (metricConfigC != null) {
                MetricsRepository metricsRepository8 = dailyMetricsUploadWorker2.h;
                long j16 = metricsRepository8 != null ? metricsRepository8.c.a().getLong("metric_batch_size", 819200L) : 819200L;
                MetricsRepository metricsRepository9 = dailyMetricsUploadWorker2.h;
                j = metricsRepository9 != null ? metricsRepository9.c.a().getLong("metric_batch_wait_time", 500L) : 500L;
                MetricsRepository metricsRepository10 = dailyMetricsUploadWorker2.h;
                int i38 = metricsRepository10 != null ? metricsRepository10.c.a().getInt("metric_batch_limit", 5) : 5;
                a = SequencesKt.k(MetricUploadUtilsKt.a(list, j16, new u4(4)), i38).getA();
                i2 = i38;
                dailyMetricsUploadWorker$uploadMetricsDaily$2 = dailyMetricsUploadWorker$uploadMetricsDaily$1;
                j2 = j16;
                i3 = 0;
                i4 = 0;
                str10 = str2;
                if (a.hasNext()) {
                    str4 = str16;
                    int i39 = i + 1;
                    coroutineSingletons = coroutineSingletons5;
                    list6 = (List) a.next();
                    i19 = i;
                    StringBuilder sbP2 = e3.p("uploading batch ", i39, " with ");
                    sbP2.append(list6.size());
                    sbP2.append(" items");
                    string3 = sbP2.toString();
                    context5 = dailyMetricsUploadWorker2.g;
                    i18 = i39;
                    strA5 = Logger.a();
                    Log.d(strA5, string3);
                    if (context5 != null) {
                        ContextScope contextScope14 = FileLogger.a;
                        wa.l(context5, strA5, str17, string3);
                    }
                    metricsRepository3 = dailyMetricsUploadWorker2.h;
                    if (metricsRepository3 != null) {
                        Context context15 = dailyMetricsUploadWorker2.g;
                        context15.getClass();
                        metricConfigC.getClass();
                        arrayList = new ArrayList();
                        while (r26.hasNext()) {
                            String tag2 = metricsEntity.getTag();
                            Json json3 = JsonCodec.a;
                            str14 = str17;
                            failure = new MetricItem(tag2, JsonElementKt.f(JsonCodec.a.c(metricsEntity.getEvent().toString())), metricsEntity.getMetricTimestamp(), metricsEntity.getMetricTimezone(), metricsEntity.getMetricsVersion());
                            if (failure instanceof Result.Failure) {
                                failure = metricConfig;
                            }
                            metricItem = (MetricItem) failure;
                            if (metricItem != null) {
                                arrayList.add(metricItem);
                            }
                            str17 = str14;
                        }
                        str9 = str17;
                        Json json4 = JsonCodec.a;
                        KSerializer<MetricsPayload> kSerializerSerializer2 = MetricsPayload.INSTANCE.serializer();
                        String strB3 = Utils.b(context15);
                        String strD2 = Utils.d();
                        String string7 = UUID.randomUUID().toString();
                        string7.getClass();
                        String project2 = metricConfigC.getProject();
                        String appVersion2 = metricConfigC.getAppVersion();
                        String userType2 = metricConfigC.getUserType();
                        String platform2 = metricConfigC.getPlatform();
                        String operatingSystem2 = metricConfigC.getOperatingSystem();
                        Utils.c();
                        String str21 = Build.VERSION.RELEASE;
                        String strB4 = JsonCodec.b(kSerializerSerializer2, new MetricsPayload(strB3, arrayList, strD2, string7, "Daily", project2, appVersion2, userType2, platform2, operatingSystem2, Utils.e(context15)));
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.i = str10;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.j = list;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.k = metricConfigC;
                        it3 = a;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.l = it3;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.m = list6;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.n = metricConfig;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.o = i4;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.t = j2;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.u = j;
                        i6 = i2;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.p = i6;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.q = i3;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.r = i18;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.s = i19;
                        dailyMetricsUploadWorker$uploadMetricsDaily$2.x = 2;
                        objI = metricsRepository3.i(str10, strB4, dailyMetricsUploadWorker$uploadMetricsDaily$2);
                        coroutineSingletons4 = coroutineSingletons;
                        if (objI == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        it2 = it3;
                        list5 = list6;
                        serverResponse2 = (ServerResponse) objI;
                        coroutineSingletons = coroutineSingletons4;
                        j7 = j2;
                        list4 = list5;
                        it = it2;
                    } else {
                        it = a;
                        str9 = str17;
                        i6 = i2;
                        j7 = j2;
                        serverResponse2 = null;
                        list4 = list6;
                    }
                    str2 = str10;
                    int i213 = i19;
                    int i214 = i4;
                    i8 = i3;
                    int i215 = i18;
                    str11 = "Metric response " + serverResponse2;
                    context2 = dailyMetricsUploadWorker2.g;
                    i16 = i215;
                    strA2 = Logger.a();
                    Log.i(strA2, str11);
                    if (context2 != null) {
                        ContextScope contextScope15 = FileLogger.a;
                        wa.l(context2, strA2, " INFO: ", str11);
                    }
                    Context context16 = dailyMetricsUploadWorker2.g;
                    context16.getClass();
                    MetricUploadUtils metricUploadUtilsA3 = MetricUploadUtils.Companion.a(context16);
                    metricUploadUtilsA3.a().edit().putString("dm_last_request_date", metricUploadUtilsA3.a).commit();
                    MetricUploadUtils.Companion.a(context16).a().edit().putLong("dm_last_request_time", System.currentTimeMillis()).commit();
                    if (serverResponse2 == null) {
                    }
                    serverResponse3 = serverResponse2;
                    str12 = str15;
                    str13 = str4;
                    StringBuilder sb5 = new StringBuilder("something went wrong ");
                    if (serverResponse3 != null) {
                        error2 = serverResponse3.getError();
                    } else {
                        error2 = null;
                    }
                    sb5.append(error2);
                    string = sb5.toString();
                    dailyMetricsUploadWorker = this;
                    context3 = dailyMetricsUploadWorker.g;
                    strA3 = Logger.a();
                    Log.e(strA3, string);
                    if (context3 != null) {
                        ContextScope contextScope16 = FileLogger.a;
                        wa.l(context3, strA3, " ERROR: ", string);
                    }
                    if (serverResponse3 == null) {
                    }
                    StringBuilder sb6 = new StringBuilder("Error in upload metrics ");
                    if (serverResponse3 != null) {
                        description = null;
                    } else {
                        description = null;
                    }
                    sb6.append(description);
                    string2 = sb6.toString();
                    context4 = dailyMetricsUploadWorker.g;
                    strA4 = Logger.a();
                    Log.d(strA4, string2);
                    if (context4 != null) {
                        ContextScope contextScope17 = FileLogger.a;
                        str3 = str9;
                        wa.l(context4, strA4, str3, string2);
                    } else {
                        str3 = str9;
                    }
                    metricsRepository2 = dailyMetricsUploadWorker.h;
                    if (metricsRepository2 != null) {
                        if (serverResponse3 != null) {
                            description2 = null;
                        } else {
                            description2 = null;
                        }
                        metricsRepository2.t(dailyMetricsUploadWorker.g, str13, str12, description2);
                    }
                    i3 = i8;
                    i5 = 1;
                } else {
                    dailyMetricsUploadWorker = dailyMetricsUploadWorker2;
                    str3 = str17;
                    i6 = i2;
                    i5 = i4;
                }
                i7 = i6;
                if (i3 < list.size()) {
                    strJ = e3.j("Batch limit of ", i7, " reached with remaining items in DB. Retry later");
                    context = dailyMetricsUploadWorker.g;
                    strA = Logger.a();
                    Log.d(strA, strJ);
                    if (context != null) {
                        ContextScope contextScope18 = FileLogger.a;
                        wa.l(context, strA, str3, strJ);
                    }
                    return new ListenableWorker.Result.Retry();
                }
                i = i5;
            } else {
                Context context17 = dailyMetricsUploadWorker2.g;
                String strA10 = Logger.a();
                Log.d(strA10, "Config is empty, can't upload");
                if (context17 != null) {
                    ContextScope contextScope19 = FileLogger.a;
                    FileLogger.b(context17, strA10.concat(" DEBUG: Config is empty, can't upload"));
                }
                MetricsRepository metricsRepository11 = dailyMetricsUploadWorker2.h;
                if (metricsRepository11 != null) {
                    metricsRepository11.t(dailyMetricsUploadWorker2.g, "failure", "SDK_NOT_INITIALISED", null);
                }
            }
        }
        if (i != 0) {
        }
    }
}
