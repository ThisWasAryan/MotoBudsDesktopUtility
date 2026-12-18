package com.motorola.metrics.worker;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.motorola.metrics.common.FileLogger;
import com.motorola.metrics.common.JsonCodec;
import com.motorola.metrics.common.Logger;
import com.motorola.metrics.common.MetricUploadUtilsKt;
import com.motorola.metrics.common.PreferenceStore;
import com.motorola.metrics.common.Utils;
import com.motorola.metrics.dao.InstantMetricDao;
import com.motorola.metrics.database.MetricsDatabase;
import com.motorola.metrics.entity.InstantMetricEntity;
import com.motorola.metrics.models.Error;
import com.motorola.metrics.models.ErrorMessage;
import com.motorola.metrics.models.MetricConfig;
import com.motorola.metrics.models.MetricItem;
import com.motorola.metrics.models.MetricsPayload;
import com.motorola.metrics.models.ServerResponse;
import com.motorola.metrics.repository.MetricsRepository;
import defpackage.e3;
import defpackage.g8;
import defpackage.j;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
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
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/motorola/metrics/worker/InstantMetricsUploadWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class InstantMetricsUploadWorker extends CoroutineWorker {
    public final Context g;
    public MetricsRepository h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/worker/InstantMetricsUploadWorker$Companion;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstantMetricsUploadWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // androidx.work.CoroutineWorker
    public final Object b(Continuation continuation) {
        InstantMetricsUploadWorker$doWork$1 instantMetricsUploadWorker$doWork$1;
        if (continuation instanceof InstantMetricsUploadWorker$doWork$1) {
            instantMetricsUploadWorker$doWork$1 = (InstantMetricsUploadWorker$doWork$1) continuation;
            int i = instantMetricsUploadWorker$doWork$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                instantMetricsUploadWorker$doWork$1.k = i - Integer.MIN_VALUE;
            } else {
                instantMetricsUploadWorker$doWork$1 = new InstantMetricsUploadWorker$doWork$1(this, (ContinuationImpl) continuation);
            }
        } else {
            instantMetricsUploadWorker$doWork$1 = new InstantMetricsUploadWorker$doWork$1(this, (ContinuationImpl) continuation);
        }
        Object obj = instantMetricsUploadWorker$doWork$1.i;
        Object obj2 = CoroutineSingletons.f;
        int i2 = instantMetricsUploadWorker$doWork$1.k;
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
            String str = "Inside instant metric doWork with package: " + context.getPackageName();
            String strA = Logger.a();
            Log.d(strA, str);
            ContextScope contextScope = FileLogger.a;
            FileLogger.b(context, strA + " DEBUG: " + str);
            MetricsRepository metricsRepositoryG = Utils.g(context);
            this.h = metricsRepositoryG;
            String strL = metricsRepositoryG.l(context);
            if (strL != null && strL.length() != 0) {
                MetricsRepository metricsRepository = this.h;
                if (metricsRepository != null && metricsRepository.g()) {
                    String strA2 = Logger.a();
                    Log.d(strA2, "Trying instant metric upload now");
                    FileLogger.b(context, strA2.concat(" DEBUG: Trying instant metric upload now"));
                    instantMetricsUploadWorker$doWork$1.k = 1;
                    Object objC = c(strL, instantMetricsUploadWorker$doWork$1);
                    return objC == obj2 ? obj2 : objC;
                }
                String strA3 = Logger.a();
                Log.d(strA3, "User consent disabled, not uploading data");
                FileLogger.b(context, strA3.concat(" DEBUG: User consent disabled, not uploading data"));
                MetricsRepository metricsRepository2 = this.h;
                if (metricsRepository2 != null) {
                    metricsRepository2.u(context, "failure", "USER_CONSENT_DISABLED", null);
                }
                return ListenableWorker.Result.a();
            }
            String strA4 = Logger.a();
            Log.d(strA4, "Auth token is not available, retry instant metric upload later");
            FileLogger.b(context, strA4.concat(" DEBUG: Auth token is not available, retry instant metric upload later"));
            MetricsRepository metricsRepository3 = this.h;
            if (metricsRepository3 != null) {
                metricsRepository3.u(context, "failure", "AUTH_TOKEN_UNAVAILABLE", null);
            }
            return new ListenableWorker.Result.Retry();
        } catch (Exception e) {
            String str2 = "Exception in InstantMetricsUploadWorker, " + e.getMessage() + ", retrying";
            String strA5 = Logger.a();
            Log.e(strA5, str2);
            if (context != null) {
                ContextScope contextScope2 = FileLogger.a;
                wa.l(context, strA5, " ERROR: ", str2);
            }
            MetricsRepository metricsRepository4 = this.h;
            if (metricsRepository4 != null) {
                metricsRepository4.u(context, "failure", "EXCEPTION", e.toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:111:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:113:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:115:0x040f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0414  */
    /* JADX WARN: Code duplicated, block: B:118:0x041c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0460  */
    /* JADX WARN: Code duplicated, block: B:126:0x048f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0494  */
    /* JADX WARN: Code duplicated, block: B:130:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:132:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:154:0x0518  */
    /* JADX WARN: Code duplicated, block: B:159:0x0529  */
    /* JADX WARN: Code duplicated, block: B:162:0x053c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0544  */
    /* JADX WARN: Code duplicated, block: B:166:0x054a  */
    /* JADX WARN: Code duplicated, block: B:167:0x054c  */
    /* JADX WARN: Code duplicated, block: B:172:0x055d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0568  */
    /* JADX WARN: Code duplicated, block: B:179:0x0574  */
    /* JADX WARN: Code duplicated, block: B:181:0x0587  */
    /* JADX WARN: Code duplicated, block: B:199:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:200:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:208:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x0203  */
    /* JADX WARN: Code duplicated, block: B:66:0x0249  */
    /* JADX WARN: Code duplicated, block: B:69:0x024f  */
    /* JADX WARN: Code duplicated, block: B:73:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0319  */
    /* JADX WARN: Code duplicated, block: B:82:0x0320  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x0460 -> B:123:0x046b). Please report as a decompilation issue!!! */
    public final Object c(String str, ContinuationImpl continuationImpl) {
        InstantMetricsUploadWorker$uploadMetrics$1 instantMetricsUploadWorker$uploadMetrics$1;
        MetricConfig metricConfig;
        Object obj;
        String str2;
        List list;
        int i;
        int i2;
        MetricConfig metricConfigC;
        long j;
        Iterator a;
        int i3;
        InstantMetricsUploadWorker$uploadMetrics$1 instantMetricsUploadWorker$uploadMetrics$2;
        long j2;
        int i4;
        int i5;
        int i6;
        String str3;
        InstantMetricsUploadWorker instantMetricsUploadWorker;
        int i7;
        String strJ;
        Context context;
        String strA;
        int i8;
        String str4;
        ServerResponse serverResponse;
        List<InstantMetricEntity> list2;
        long j3;
        int i9;
        MetricConfig metricConfig2;
        Iterator it;
        int i10;
        long j4;
        InstantMetricsUploadWorker$uploadMetrics$1 instantMetricsUploadWorker$uploadMetrics$3;
        int i11;
        String str5;
        int i12;
        CoroutineSingletons coroutineSingletons;
        Error error;
        String str6;
        MetricsRepository metricsRepository;
        CoroutineSingletons coroutineSingletons2;
        int i13;
        int i14;
        String str7;
        String str8;
        int size;
        int i15;
        CoroutineSingletons coroutineSingletons3;
        long j5;
        long j6;
        int i16;
        Iterator it2;
        int i17;
        int i18;
        int i19;
        Iterator it3;
        List<InstantMetricEntity> list3;
        long j7;
        String str9;
        int i20;
        int i21;
        CoroutineSingletons coroutineSingletons4;
        List<InstantMetricEntity> list4;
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
        InstantMetricDao instantMetricDaoY;
        Iterator it4;
        List<InstantMetricEntity> list5;
        CoroutineSingletons coroutineSingletons5;
        Object objI;
        List<InstantMetricEntity> list6;
        String string3;
        Context context5;
        String strA5;
        MetricsRepository metricsRepository3;
        ArrayList arrayList;
        Iterator it5;
        String str14;
        Object failure;
        MetricItem metricItem;
        InstantMetricsUploadWorker instantMetricsUploadWorker2 = this;
        if (continuationImpl instanceof InstantMetricsUploadWorker$uploadMetrics$1) {
            instantMetricsUploadWorker$uploadMetrics$1 = (InstantMetricsUploadWorker$uploadMetrics$1) continuationImpl;
            int i22 = instantMetricsUploadWorker$uploadMetrics$1.x;
            if ((i22 & Integer.MIN_VALUE) != 0) {
                instantMetricsUploadWorker$uploadMetrics$1.x = i22 - Integer.MIN_VALUE;
            } else {
                instantMetricsUploadWorker$uploadMetrics$1 = new InstantMetricsUploadWorker$uploadMetrics$1(instantMetricsUploadWorker2, continuationImpl);
            }
        } else {
            instantMetricsUploadWorker$uploadMetrics$1 = new InstantMetricsUploadWorker$uploadMetrics$1(instantMetricsUploadWorker2, continuationImpl);
        }
        Object obj2 = instantMetricsUploadWorker$uploadMetrics$1.v;
        CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.f;
        int i23 = instantMetricsUploadWorker$uploadMetrics$1.x;
        String str15 = "ERROR";
        String str16 = "failure";
        String str17 = " DEBUG: ";
        if (i23 != 0) {
            if (i23 == 1) {
                obj = obj2;
                metricConfig = null;
                str2 = instantMetricsUploadWorker$uploadMetrics$1.i;
                ResultKt.b(obj);
            } else {
                if (i23 == 2) {
                    str15 = "ERROR";
                    int i24 = instantMetricsUploadWorker$uploadMetrics$1.s;
                    int i25 = instantMetricsUploadWorker$uploadMetrics$1.r;
                    int i26 = instantMetricsUploadWorker$uploadMetrics$1.q;
                    int i27 = instantMetricsUploadWorker$uploadMetrics$1.p;
                    long j8 = instantMetricsUploadWorker$uploadMetrics$1.u;
                    long j9 = instantMetricsUploadWorker$uploadMetrics$1.t;
                    i5 = instantMetricsUploadWorker$uploadMetrics$1.o;
                    List<InstantMetricEntity> list7 = instantMetricsUploadWorker$uploadMetrics$1.m;
                    Iterator it6 = instantMetricsUploadWorker$uploadMetrics$1.l;
                    MetricConfig metricConfig3 = instantMetricsUploadWorker$uploadMetrics$1.k;
                    List list8 = instantMetricsUploadWorker$uploadMetrics$1.j;
                    String str18 = instantMetricsUploadWorker$uploadMetrics$1.i;
                    ResultKt.b(obj2);
                    i20 = i25;
                    str9 = " DEBUG: ";
                    it4 = it6;
                    list = list8;
                    i6 = i27;
                    i21 = i24;
                    metricConfigC = metricConfig3;
                    str4 = "failure";
                    list5 = list7;
                    j2 = j9;
                    j = j8;
                    instantMetricsUploadWorker$uploadMetrics$2 = instantMetricsUploadWorker$uploadMetrics$1;
                    i4 = i26;
                    str10 = str18;
                    coroutineSingletons5 = coroutineSingletons6;
                    objI = obj2;
                    serverResponse2 = (ServerResponse) objI;
                    coroutineSingletons4 = coroutineSingletons5;
                    j7 = j2;
                    list4 = list5;
                    it3 = it4;
                    str2 = str10;
                    int i28 = i21;
                    int i29 = i5;
                    int i30 = i4;
                    int i31 = i20;
                    str11 = "Metric response " + serverResponse2;
                    context2 = instantMetricsUploadWorker2.g;
                    i19 = i31;
                    strA2 = Logger.a();
                    Log.i(strA2, str11);
                    i18 = i30;
                    if (context2 != null) {
                        ContextScope contextScope = FileLogger.a;
                        wa.l(context2, strA2, " INFO: ", str11);
                    }
                    if (serverResponse2 == null && serverResponse2.getSuccess()) {
                        String str19 = "Upload success, " + serverResponse2.getError();
                        Context context6 = instantMetricsUploadWorker2.g;
                        String strA6 = Logger.a();
                        Log.d(strA6, str19);
                        if (context6 != null) {
                            ContextScope contextScope2 = FileLogger.a;
                            str5 = str9;
                            wa.l(context6, strA6, str5, str19);
                        } else {
                            str5 = str9;
                        }
                        if (instantMetricsUploadWorker2.h != null) {
                            Context context7 = instantMetricsUploadWorker2.g;
                            instantMetricsUploadWorker$uploadMetrics$2.i = str2;
                            instantMetricsUploadWorker$uploadMetrics$2.j = list;
                            instantMetricsUploadWorker$uploadMetrics$2.k = metricConfigC;
                            instantMetricsUploadWorker$uploadMetrics$2.l = it3;
                            instantMetricsUploadWorker$uploadMetrics$2.m = list4;
                            instantMetricsUploadWorker$uploadMetrics$2.n = serverResponse2;
                            instantMetricsUploadWorker$uploadMetrics$2.o = i29;
                            long j10 = j7;
                            instantMetricsUploadWorker$uploadMetrics$2.t = j10;
                            instantMetricsUploadWorker$uploadMetrics$2.u = j;
                            instantMetricsUploadWorker$uploadMetrics$2.p = i6;
                            instantMetricsUploadWorker$uploadMetrics$2.q = i18;
                            instantMetricsUploadWorker$uploadMetrics$2.r = i19;
                            instantMetricsUploadWorker$uploadMetrics$2.s = i28;
                            serverResponse = serverResponse2;
                            instantMetricsUploadWorker$uploadMetrics$2.x = 3;
                            Unit unit = Unit.a;
                            if (list4 != null) {
                                String strA7 = Logger.a();
                                i17 = i28;
                                Log.d(strA7, "Data uploaded successfully, deleting data from instant DB");
                                if (context7 != null) {
                                    ContextScope contextScope3 = FileLogger.a;
                                    FileLogger.b(context7, strA7.concat(" DEBUG: Data uploaded successfully, deleting data from instant DB"));
                                }
                                MetricsDatabase metricsDatabase = MetricsRepository.j;
                                if (metricsDatabase == null || (instantMetricDaoY = metricsDatabase.y()) == null || (objDeleteRows = instantMetricDaoY.deleteRows(list4, instantMetricsUploadWorker$uploadMetrics$2)) != CoroutineSingletons.f) {
                                }
                                coroutineSingletons = coroutineSingletons4;
                                if (objDeleteRows == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                list3 = list4;
                                str2 = str2;
                                i10 = i29;
                                j3 = j10;
                                int i32 = i6;
                                it = it3;
                                instantMetricsUploadWorker$uploadMetrics$3 = instantMetricsUploadWorker$uploadMetrics$2;
                                j4 = j;
                                i9 = i32;
                                list2 = list3;
                                metricConfig2 = metricConfigC;
                                i11 = i19;
                                i8 = i18;
                                i12 = i17;
                            } else {
                                i17 = i28;
                            }
                            objDeleteRows = unit;
                            coroutineSingletons = coroutineSingletons4;
                            if (objDeleteRows == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            list3 = list4;
                            str2 = str2;
                            i10 = i29;
                            j3 = j10;
                            int i33 = i6;
                            it = it3;
                            instantMetricsUploadWorker$uploadMetrics$3 = instantMetricsUploadWorker$uploadMetrics$2;
                            j4 = j;
                            i9 = i33;
                            list2 = list3;
                            metricConfig2 = metricConfigC;
                            i11 = i19;
                            i8 = i18;
                            i12 = i17;
                        } else {
                            coroutineSingletons = coroutineSingletons4;
                            serverResponse = serverResponse2;
                            list2 = list4;
                            i9 = i6;
                            it = it3;
                            instantMetricsUploadWorker$uploadMetrics$3 = instantMetricsUploadWorker$uploadMetrics$2;
                            i10 = i29;
                            j3 = j7;
                            j4 = j;
                            i8 = i18;
                            i12 = i28;
                            metricConfig2 = metricConfigC;
                            i11 = i19;
                        }
                        error = serverResponse.getError();
                        str6 = str5;
                        metricsRepository = instantMetricsUploadWorker2.h;
                        if (error == null) {
                            coroutineSingletons2 = coroutineSingletons;
                            if (metricsRepository != null) {
                                i13 = i12;
                                i14 = i11;
                                metricsRepository.u(instantMetricsUploadWorker2.g, "success", null, null);
                            } else {
                                i13 = i12;
                                i14 = i11;
                            }
                        } else {
                            coroutineSingletons2 = coroutineSingletons;
                            i13 = i12;
                            i14 = i11;
                            if (metricsRepository != null) {
                                String string4 = serverResponse.getError().toString();
                                Context context8 = instantMetricsUploadWorker2.g;
                                str7 = str15;
                                str8 = str4;
                                metricsRepository.u(context8, str8, str7, string4);
                            }
                            size = list2.size() + i8;
                            instantMetricsUploadWorker$uploadMetrics$3.i = str2;
                            instantMetricsUploadWorker$uploadMetrics$3.j = list;
                            instantMetricsUploadWorker$uploadMetrics$3.k = metricConfig2;
                            instantMetricsUploadWorker$uploadMetrics$3.l = it;
                            instantMetricsUploadWorker$uploadMetrics$3.m = null;
                            instantMetricsUploadWorker$uploadMetrics$3.n = null;
                            instantMetricsUploadWorker$uploadMetrics$3.o = i10;
                            instantMetricsUploadWorker$uploadMetrics$3.t = j3;
                            instantMetricsUploadWorker$uploadMetrics$3.u = j4;
                            instantMetricsUploadWorker$uploadMetrics$3.p = i9;
                            instantMetricsUploadWorker$uploadMetrics$3.q = size;
                            i15 = i14;
                            instantMetricsUploadWorker$uploadMetrics$3.r = i15;
                            instantMetricsUploadWorker$uploadMetrics$3.s = i13;
                            instantMetricsUploadWorker$uploadMetrics$3.x = 4;
                            coroutineSingletons3 = coroutineSingletons2;
                            if (DelayKt.b(j4, instantMetricsUploadWorker$uploadMetrics$3) == coroutineSingletons3) {
                                return coroutineSingletons3;
                            }
                            i = i15;
                            i3 = i9;
                            j5 = j3;
                            j6 = j4;
                            i16 = i10;
                            it2 = it;
                            i4 = size;
                            instantMetricsUploadWorker$uploadMetrics$2 = instantMetricsUploadWorker$uploadMetrics$3;
                        }
                        str7 = str15;
                        str8 = str4;
                        size = list2.size() + i8;
                        instantMetricsUploadWorker$uploadMetrics$3.i = str2;
                        instantMetricsUploadWorker$uploadMetrics$3.j = list;
                        instantMetricsUploadWorker$uploadMetrics$3.k = metricConfig2;
                        instantMetricsUploadWorker$uploadMetrics$3.l = it;
                        instantMetricsUploadWorker$uploadMetrics$3.m = null;
                        instantMetricsUploadWorker$uploadMetrics$3.n = null;
                        instantMetricsUploadWorker$uploadMetrics$3.o = i10;
                        instantMetricsUploadWorker$uploadMetrics$3.t = j3;
                        instantMetricsUploadWorker$uploadMetrics$3.u = j4;
                        instantMetricsUploadWorker$uploadMetrics$3.p = i9;
                        instantMetricsUploadWorker$uploadMetrics$3.q = size;
                        i15 = i14;
                        instantMetricsUploadWorker$uploadMetrics$3.r = i15;
                        instantMetricsUploadWorker$uploadMetrics$3.s = i13;
                        instantMetricsUploadWorker$uploadMetrics$3.x = 4;
                        coroutineSingletons3 = coroutineSingletons2;
                        if (DelayKt.b(j4, instantMetricsUploadWorker$uploadMetrics$3) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        i = i15;
                        i3 = i9;
                        j5 = j3;
                        j6 = j4;
                        i16 = i10;
                        it2 = it;
                        i4 = size;
                        instantMetricsUploadWorker$uploadMetrics$2 = instantMetricsUploadWorker$uploadMetrics$3;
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
                        instantMetricsUploadWorker = this;
                        context3 = instantMetricsUploadWorker.g;
                        strA3 = Logger.a();
                        Log.i(strA3, string);
                        if (context3 != null) {
                            ContextScope contextScope4 = FileLogger.a;
                            wa.l(context3, strA3, " INFO: ", string);
                        }
                        if (serverResponse3 == null && (error5 = serverResponse3.getError()) != null && (message3 = error5.getMessage()) != null && (code = message3.getCode()) != null && code.intValue() == 401) {
                            Context context9 = instantMetricsUploadWorker.g;
                            String strA8 = Logger.a();
                            Log.d(strA8, "Unauthorized, remove token");
                            if (context9 != null) {
                                ContextScope contextScope5 = FileLogger.a;
                                FileLogger.b(context9, strA8.concat(" DEBUG: Unauthorized, remove token"));
                            }
                            MetricsRepository metricsRepository4 = instantMetricsUploadWorker.h;
                            if (metricsRepository4 != null) {
                                PreferenceStore preferenceStore = metricsRepository4.a.a;
                                preferenceStore.getClass();
                                preferenceStore.a.edit().remove("token").commit();
                            }
                            MetricsRepository metricsRepository5 = instantMetricsUploadWorker.h;
                            if (metricsRepository5 != null) {
                                metricsRepository5.u(instantMetricsUploadWorker.g, str13, "AUTH_TOKEN_UNAVAILABLE", null);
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
                        context4 = instantMetricsUploadWorker.g;
                        strA4 = Logger.a();
                        Log.d(strA4, string2);
                        if (context4 != null) {
                            ContextScope contextScope6 = FileLogger.a;
                            str3 = str9;
                            wa.l(context4, strA4, str3, string2);
                        } else {
                            str3 = str9;
                        }
                        metricsRepository2 = instantMetricsUploadWorker.h;
                        if (metricsRepository2 != null) {
                            if (serverResponse3 != null || (error3 = serverResponse3.getError()) == null || (message = error3.getMessage()) == null) {
                                description2 = null;
                            } else {
                                description2 = message.getDescription();
                            }
                            metricsRepository2.u(instantMetricsUploadWorker.g, str13, str12, description2);
                        }
                        i4 = i18;
                        i2 = 1;
                    }
                    i7 = i6;
                    if (i4 < list.size()) {
                        strJ = e3.j("Batch limit of ", i7, " reached with remaining items in DB. Retry later");
                        context = instantMetricsUploadWorker.g;
                        strA = Logger.a();
                        Log.d(strA, strJ);
                        if (context != null) {
                            ContextScope contextScope7 = FileLogger.a;
                            wa.l(context, strA, str3, strJ);
                        }
                        return new ListenableWorker.Result.Retry();
                    }
                    return i2 != 0 ? new ListenableWorker.Result.Retry() : ListenableWorker.Result.a();
                }
                if (i23 == 3) {
                    str15 = "ERROR";
                    int i34 = instantMetricsUploadWorker$uploadMetrics$1.s;
                    int i35 = instantMetricsUploadWorker$uploadMetrics$1.r;
                    int i36 = instantMetricsUploadWorker$uploadMetrics$1.q;
                    int i37 = instantMetricsUploadWorker$uploadMetrics$1.p;
                    long j11 = instantMetricsUploadWorker$uploadMetrics$1.u;
                    long j12 = instantMetricsUploadWorker$uploadMetrics$1.t;
                    i10 = instantMetricsUploadWorker$uploadMetrics$1.o;
                    ServerResponse serverResponse4 = instantMetricsUploadWorker$uploadMetrics$1.n;
                    List<InstantMetricEntity> list9 = instantMetricsUploadWorker$uploadMetrics$1.m;
                    Iterator it7 = instantMetricsUploadWorker$uploadMetrics$1.l;
                    MetricConfig metricConfig4 = instantMetricsUploadWorker$uploadMetrics$1.k;
                    List list10 = instantMetricsUploadWorker$uploadMetrics$1.j;
                    str2 = instantMetricsUploadWorker$uploadMetrics$1.i;
                    ResultKt.b(obj2);
                    i19 = i35;
                    list = list10;
                    str4 = "failure";
                    it3 = it7;
                    i17 = i34;
                    i18 = i36;
                    str5 = " DEBUG: ";
                    serverResponse = serverResponse4;
                    i6 = i37;
                    metricConfigC = metricConfig4;
                    instantMetricsUploadWorker$uploadMetrics$2 = instantMetricsUploadWorker$uploadMetrics$1;
                    coroutineSingletons = coroutineSingletons6;
                    list3 = list9;
                    j3 = j12;
                    j = j11;
                    int i38 = i6;
                    it = it3;
                    instantMetricsUploadWorker$uploadMetrics$3 = instantMetricsUploadWorker$uploadMetrics$2;
                    j4 = j;
                    i9 = i38;
                    list2 = list3;
                    metricConfig2 = metricConfigC;
                    i11 = i19;
                    i8 = i18;
                    i12 = i17;
                    error = serverResponse.getError();
                    str6 = str5;
                    metricsRepository = instantMetricsUploadWorker2.h;
                    if (error == null) {
                        coroutineSingletons2 = coroutineSingletons;
                        if (metricsRepository != null) {
                            i13 = i12;
                            i14 = i11;
                            metricsRepository.u(instantMetricsUploadWorker2.g, "success", null, null);
                        } else {
                            i13 = i12;
                            i14 = i11;
                        }
                    } else {
                        coroutineSingletons2 = coroutineSingletons;
                        i13 = i12;
                        i14 = i11;
                        if (metricsRepository != null) {
                            String string5 = serverResponse.getError().toString();
                            Context context10 = instantMetricsUploadWorker2.g;
                            str7 = str15;
                            str8 = str4;
                            metricsRepository.u(context10, str8, str7, string5);
                        }
                        size = list2.size() + i8;
                        instantMetricsUploadWorker$uploadMetrics$3.i = str2;
                        instantMetricsUploadWorker$uploadMetrics$3.j = list;
                        instantMetricsUploadWorker$uploadMetrics$3.k = metricConfig2;
                        instantMetricsUploadWorker$uploadMetrics$3.l = it;
                        instantMetricsUploadWorker$uploadMetrics$3.m = null;
                        instantMetricsUploadWorker$uploadMetrics$3.n = null;
                        instantMetricsUploadWorker$uploadMetrics$3.o = i10;
                        instantMetricsUploadWorker$uploadMetrics$3.t = j3;
                        instantMetricsUploadWorker$uploadMetrics$3.u = j4;
                        instantMetricsUploadWorker$uploadMetrics$3.p = i9;
                        instantMetricsUploadWorker$uploadMetrics$3.q = size;
                        i15 = i14;
                        instantMetricsUploadWorker$uploadMetrics$3.r = i15;
                        instantMetricsUploadWorker$uploadMetrics$3.s = i13;
                        instantMetricsUploadWorker$uploadMetrics$3.x = 4;
                        coroutineSingletons3 = coroutineSingletons2;
                        if (DelayKt.b(j4, instantMetricsUploadWorker$uploadMetrics$3) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        i = i15;
                        i3 = i9;
                        j5 = j3;
                        j6 = j4;
                        i16 = i10;
                        it2 = it;
                        i4 = size;
                        instantMetricsUploadWorker$uploadMetrics$2 = instantMetricsUploadWorker$uploadMetrics$3;
                    }
                    str7 = str15;
                    str8 = str4;
                    size = list2.size() + i8;
                    instantMetricsUploadWorker$uploadMetrics$3.i = str2;
                    instantMetricsUploadWorker$uploadMetrics$3.j = list;
                    instantMetricsUploadWorker$uploadMetrics$3.k = metricConfig2;
                    instantMetricsUploadWorker$uploadMetrics$3.l = it;
                    instantMetricsUploadWorker$uploadMetrics$3.m = null;
                    instantMetricsUploadWorker$uploadMetrics$3.n = null;
                    instantMetricsUploadWorker$uploadMetrics$3.o = i10;
                    instantMetricsUploadWorker$uploadMetrics$3.t = j3;
                    instantMetricsUploadWorker$uploadMetrics$3.u = j4;
                    instantMetricsUploadWorker$uploadMetrics$3.p = i9;
                    instantMetricsUploadWorker$uploadMetrics$3.q = size;
                    i15 = i14;
                    instantMetricsUploadWorker$uploadMetrics$3.r = i15;
                    instantMetricsUploadWorker$uploadMetrics$3.s = i13;
                    instantMetricsUploadWorker$uploadMetrics$3.x = 4;
                    coroutineSingletons3 = coroutineSingletons2;
                    if (DelayKt.b(j4, instantMetricsUploadWorker$uploadMetrics$3) == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                    i = i15;
                    i3 = i9;
                    j5 = j3;
                    j6 = j4;
                    i16 = i10;
                    it2 = it;
                    i4 = size;
                    instantMetricsUploadWorker$uploadMetrics$2 = instantMetricsUploadWorker$uploadMetrics$3;
                } else {
                    if (i23 != 4) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i39 = instantMetricsUploadWorker$uploadMetrics$1.r;
                    int i40 = instantMetricsUploadWorker$uploadMetrics$1.q;
                    int i41 = instantMetricsUploadWorker$uploadMetrics$1.p;
                    long j13 = instantMetricsUploadWorker$uploadMetrics$1.u;
                    long j14 = instantMetricsUploadWorker$uploadMetrics$1.t;
                    i16 = instantMetricsUploadWorker$uploadMetrics$1.o;
                    it2 = instantMetricsUploadWorker$uploadMetrics$1.l;
                    metricConfig2 = instantMetricsUploadWorker$uploadMetrics$1.k;
                    List list11 = instantMetricsUploadWorker$uploadMetrics$1.j;
                    str2 = instantMetricsUploadWorker$uploadMetrics$1.i;
                    ResultKt.b(obj2);
                    str7 = "ERROR";
                    j5 = j14;
                    i = i39;
                    str8 = "failure";
                    str6 = " DEBUG: ";
                    i3 = i41;
                    list = list11;
                    instantMetricsUploadWorker$uploadMetrics$2 = instantMetricsUploadWorker$uploadMetrics$1;
                    coroutineSingletons3 = coroutineSingletons6;
                    i4 = i40;
                    j6 = j13;
                }
            }
            str16 = str8;
            coroutineSingletons6 = coroutineSingletons3;
            a = it2;
            i5 = i16;
            str17 = str6;
            metricConfig = null;
            instantMetricsUploadWorker2 = this;
            long j15 = j5;
            str15 = str7;
            metricConfigC = metricConfig2;
            j = j6;
            j2 = j15;
            str10 = str2;
            if (a.hasNext()) {
                str4 = str16;
                int i42 = i + 1;
                coroutineSingletons4 = coroutineSingletons6;
                list6 = (List) a.next();
                i21 = i;
                StringBuilder sbP = e3.p("uploading batch ", i42, " with ");
                sbP.append(list6.size());
                sbP.append(" items");
                string3 = sbP.toString();
                context5 = instantMetricsUploadWorker2.g;
                i20 = i42;
                strA5 = Logger.a();
                Log.d(strA5, string3);
                if (context5 != null) {
                    ContextScope contextScope8 = FileLogger.a;
                    wa.l(context5, strA5, str17, string3);
                }
                metricsRepository3 = instantMetricsUploadWorker2.h;
                if (metricsRepository3 != null) {
                    Context context11 = instantMetricsUploadWorker2.g;
                    context11.getClass();
                    metricConfigC.getClass();
                    arrayList = new ArrayList();
                    for (InstantMetricEntity instantMetricEntity : list6) {
                        try {
                            String tag = instantMetricEntity.getTag();
                            Json json = JsonCodec.a;
                            str14 = str17;
                            try {
                                failure = new MetricItem(tag, JsonElementKt.f(JsonCodec.a.c(instantMetricEntity.getEvent().toString())), instantMetricEntity.getMetricTimestamp(), instantMetricEntity.getMetricTimezone(), instantMetricEntity.getMetricsVersion());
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
                    String strB = Utils.b(context11);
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
                    String strB2 = JsonCodec.b(kSerializerSerializer, new MetricsPayload(strB, arrayList, strD, string6, "Instant", project, appVersion, userType, platform, operatingSystem, Utils.e(context11)));
                    instantMetricsUploadWorker$uploadMetrics$2.i = str10;
                    instantMetricsUploadWorker$uploadMetrics$2.j = list;
                    instantMetricsUploadWorker$uploadMetrics$2.k = metricConfigC;
                    it5 = a;
                    instantMetricsUploadWorker$uploadMetrics$2.l = it5;
                    instantMetricsUploadWorker$uploadMetrics$2.m = list6;
                    instantMetricsUploadWorker$uploadMetrics$2.n = metricConfig;
                    instantMetricsUploadWorker$uploadMetrics$2.o = i5;
                    instantMetricsUploadWorker$uploadMetrics$2.t = j2;
                    instantMetricsUploadWorker$uploadMetrics$2.u = j;
                    i6 = i3;
                    instantMetricsUploadWorker$uploadMetrics$2.p = i6;
                    instantMetricsUploadWorker$uploadMetrics$2.q = i4;
                    instantMetricsUploadWorker$uploadMetrics$2.r = i20;
                    instantMetricsUploadWorker$uploadMetrics$2.s = i21;
                    instantMetricsUploadWorker$uploadMetrics$2.x = 2;
                    objI = metricsRepository3.i(str10, strB2, instantMetricsUploadWorker$uploadMetrics$2);
                    coroutineSingletons5 = coroutineSingletons4;
                    if (objI == coroutineSingletons5) {
                        return coroutineSingletons5;
                    }
                    it4 = it5;
                    list5 = list6;
                    serverResponse2 = (ServerResponse) objI;
                    coroutineSingletons4 = coroutineSingletons5;
                    j7 = j2;
                    list4 = list5;
                    it3 = it4;
                } else {
                    it3 = a;
                    str9 = str17;
                    i6 = i3;
                    j7 = j2;
                    serverResponse2 = null;
                    list4 = list6;
                }
                str2 = str10;
                int i210 = i21;
                int i211 = i5;
                int i310 = i4;
                int i311 = i20;
                str11 = "Metric response " + serverResponse2;
                context2 = instantMetricsUploadWorker2.g;
                i19 = i311;
                strA2 = Logger.a();
                Log.i(strA2, str11);
                i18 = i310;
                if (context2 != null) {
                    ContextScope contextScope9 = FileLogger.a;
                    wa.l(context2, strA2, " INFO: ", str11);
                }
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
                instantMetricsUploadWorker = this;
                context3 = instantMetricsUploadWorker.g;
                strA3 = Logger.a();
                Log.i(strA3, string);
                if (context3 != null) {
                    ContextScope contextScope10 = FileLogger.a;
                    wa.l(context3, strA3, " INFO: ", string);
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
                context4 = instantMetricsUploadWorker.g;
                strA4 = Logger.a();
                Log.d(strA4, string2);
                if (context4 != null) {
                    ContextScope contextScope11 = FileLogger.a;
                    str3 = str9;
                    wa.l(context4, strA4, str3, string2);
                } else {
                    str3 = str9;
                }
                metricsRepository2 = instantMetricsUploadWorker.h;
                if (metricsRepository2 != null) {
                    if (serverResponse3 != null) {
                        description2 = null;
                    } else {
                        description2 = null;
                    }
                    metricsRepository2.u(instantMetricsUploadWorker.g, str13, str12, description2);
                }
                i4 = i18;
                i2 = 1;
            } else {
                instantMetricsUploadWorker = instantMetricsUploadWorker2;
                str3 = str17;
                i6 = i3;
                i2 = i5;
            }
            i7 = i6;
            if (i4 < list.size()) {
                strJ = e3.j("Batch limit of ", i7, " reached with remaining items in DB. Retry later");
                context = instantMetricsUploadWorker.g;
                strA = Logger.a();
                Log.d(strA, strJ);
                if (context != null) {
                    ContextScope contextScope12 = FileLogger.a;
                    wa.l(context, strA, str3, strJ);
                }
                return new ListenableWorker.Result.Retry();
            }
            if (i2 != 0) {
            }
        }
        metricConfig = null;
        ResultKt.b(obj2);
        InstantMetricDao instantMetricDaoY2 = MetricsRepository.h.a(instantMetricsUploadWorker2.g).y();
        instantMetricsUploadWorker$uploadMetrics$1.i = str;
        instantMetricsUploadWorker$uploadMetrics$1.x = 1;
        Object allData = instantMetricDaoY2.getAllData(instantMetricsUploadWorker$uploadMetrics$1);
        if (allData == coroutineSingletons6) {
            return coroutineSingletons6;
        }
        obj = allData;
        str2 = str;
        list = (List) obj;
        i = 0;
        if (list == null || list.isEmpty()) {
            Context context12 = instantMetricsUploadWorker2.g;
            String strA9 = Logger.a();
            Log.d(strA9, "Instant job triggered but no items in db");
            if (context12 != null) {
                ContextScope contextScope13 = FileLogger.a;
                FileLogger.b(context12, strA9.concat(" DEBUG: Instant job triggered but no items in db"));
            }
            MetricsRepository metricsRepository6 = instantMetricsUploadWorker2.h;
            if (metricsRepository6 != null) {
                metricsRepository6.u(instantMetricsUploadWorker2.g, "failure", "NO_DATA", null);
            }
            i2 = 0;
        } else {
            MetricsRepository metricsRepository7 = instantMetricsUploadWorker2.h;
            metricConfigC = metricsRepository7 != null ? metricsRepository7.c(instantMetricsUploadWorker2.g) : metricConfig;
            if (metricConfigC != null) {
                MetricsRepository metricsRepository8 = instantMetricsUploadWorker2.h;
                long j16 = metricsRepository8 != null ? metricsRepository8.c.a().getLong("metric_batch_size", 819200L) : 819200L;
                MetricsRepository metricsRepository9 = instantMetricsUploadWorker2.h;
                j = metricsRepository9 != null ? metricsRepository9.c.a().getLong("metric_batch_wait_time", 500L) : 500L;
                MetricsRepository metricsRepository10 = instantMetricsUploadWorker2.h;
                int i43 = metricsRepository10 != null ? metricsRepository10.c.a().getInt("metric_batch_limit", 5) : 5;
                a = SequencesKt.k(MetricUploadUtilsKt.a(list, j16, new g8(9)), i43).getA();
                i3 = i43;
                instantMetricsUploadWorker$uploadMetrics$2 = instantMetricsUploadWorker$uploadMetrics$1;
                j2 = j16;
                i4 = 0;
                i5 = 0;
                str10 = str2;
                if (a.hasNext()) {
                    str4 = str16;
                    int i44 = i + 1;
                    coroutineSingletons4 = coroutineSingletons6;
                    list6 = (List) a.next();
                    i21 = i;
                    StringBuilder sbP2 = e3.p("uploading batch ", i44, " with ");
                    sbP2.append(list6.size());
                    sbP2.append(" items");
                    string3 = sbP2.toString();
                    context5 = instantMetricsUploadWorker2.g;
                    i20 = i44;
                    strA5 = Logger.a();
                    Log.d(strA5, string3);
                    if (context5 != null) {
                        ContextScope contextScope14 = FileLogger.a;
                        wa.l(context5, strA5, str17, string3);
                    }
                    metricsRepository3 = instantMetricsUploadWorker2.h;
                    if (metricsRepository3 != null) {
                        Context context13 = instantMetricsUploadWorker2.g;
                        context13.getClass();
                        metricConfigC.getClass();
                        arrayList = new ArrayList();
                        while (r27.hasNext()) {
                            String tag2 = instantMetricEntity.getTag();
                            Json json3 = JsonCodec.a;
                            str14 = str17;
                            failure = new MetricItem(tag2, JsonElementKt.f(JsonCodec.a.c(instantMetricEntity.getEvent().toString())), instantMetricEntity.getMetricTimestamp(), instantMetricEntity.getMetricTimezone(), instantMetricEntity.getMetricsVersion());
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
                        String strB3 = Utils.b(context13);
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
                        String strB4 = JsonCodec.b(kSerializerSerializer2, new MetricsPayload(strB3, arrayList, strD2, string7, "Instant", project2, appVersion2, userType2, platform2, operatingSystem2, Utils.e(context13)));
                        instantMetricsUploadWorker$uploadMetrics$2.i = str10;
                        instantMetricsUploadWorker$uploadMetrics$2.j = list;
                        instantMetricsUploadWorker$uploadMetrics$2.k = metricConfigC;
                        it5 = a;
                        instantMetricsUploadWorker$uploadMetrics$2.l = it5;
                        instantMetricsUploadWorker$uploadMetrics$2.m = list6;
                        instantMetricsUploadWorker$uploadMetrics$2.n = metricConfig;
                        instantMetricsUploadWorker$uploadMetrics$2.o = i5;
                        instantMetricsUploadWorker$uploadMetrics$2.t = j2;
                        instantMetricsUploadWorker$uploadMetrics$2.u = j;
                        i6 = i3;
                        instantMetricsUploadWorker$uploadMetrics$2.p = i6;
                        instantMetricsUploadWorker$uploadMetrics$2.q = i4;
                        instantMetricsUploadWorker$uploadMetrics$2.r = i20;
                        instantMetricsUploadWorker$uploadMetrics$2.s = i21;
                        instantMetricsUploadWorker$uploadMetrics$2.x = 2;
                        objI = metricsRepository3.i(str10, strB4, instantMetricsUploadWorker$uploadMetrics$2);
                        coroutineSingletons5 = coroutineSingletons4;
                        if (objI == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                        it4 = it5;
                        list5 = list6;
                        serverResponse2 = (ServerResponse) objI;
                        coroutineSingletons4 = coroutineSingletons5;
                        j7 = j2;
                        list4 = list5;
                        it3 = it4;
                    } else {
                        it3 = a;
                        str9 = str17;
                        i6 = i3;
                        j7 = j2;
                        serverResponse2 = null;
                        list4 = list6;
                    }
                    str2 = str10;
                    int i212 = i21;
                    int i213 = i5;
                    int i312 = i4;
                    int i313 = i20;
                    str11 = "Metric response " + serverResponse2;
                    context2 = instantMetricsUploadWorker2.g;
                    i19 = i313;
                    strA2 = Logger.a();
                    Log.i(strA2, str11);
                    i18 = i312;
                    if (context2 != null) {
                        ContextScope contextScope15 = FileLogger.a;
                        wa.l(context2, strA2, " INFO: ", str11);
                    }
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
                    instantMetricsUploadWorker = this;
                    context3 = instantMetricsUploadWorker.g;
                    strA3 = Logger.a();
                    Log.i(strA3, string);
                    if (context3 != null) {
                        ContextScope contextScope16 = FileLogger.a;
                        wa.l(context3, strA3, " INFO: ", string);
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
                    context4 = instantMetricsUploadWorker.g;
                    strA4 = Logger.a();
                    Log.d(strA4, string2);
                    if (context4 != null) {
                        ContextScope contextScope17 = FileLogger.a;
                        str3 = str9;
                        wa.l(context4, strA4, str3, string2);
                    } else {
                        str3 = str9;
                    }
                    metricsRepository2 = instantMetricsUploadWorker.h;
                    if (metricsRepository2 != null) {
                        if (serverResponse3 != null) {
                            description2 = null;
                        } else {
                            description2 = null;
                        }
                        metricsRepository2.u(instantMetricsUploadWorker.g, str13, str12, description2);
                    }
                    i4 = i18;
                    i2 = 1;
                } else {
                    instantMetricsUploadWorker = instantMetricsUploadWorker2;
                    str3 = str17;
                    i6 = i3;
                    i2 = i5;
                }
                i7 = i6;
                if (i4 < list.size()) {
                    strJ = e3.j("Batch limit of ", i7, " reached with remaining items in DB. Retry later");
                    context = instantMetricsUploadWorker.g;
                    strA = Logger.a();
                    Log.d(strA, strJ);
                    if (context != null) {
                        ContextScope contextScope18 = FileLogger.a;
                        wa.l(context, strA, str3, strJ);
                    }
                    return new ListenableWorker.Result.Retry();
                }
            } else {
                Context context14 = instantMetricsUploadWorker2.g;
                String strA10 = Logger.a();
                Log.d(strA10, "Config is empty, can't upload");
                if (context14 != null) {
                    ContextScope contextScope19 = FileLogger.a;
                    FileLogger.b(context14, strA10.concat(" DEBUG: Config is empty, can't upload"));
                }
                MetricsRepository metricsRepository11 = instantMetricsUploadWorker2.h;
                if (metricsRepository11 != null) {
                    metricsRepository11.u(instantMetricsUploadWorker2.g, "failure", "SDK_NOT_INITIALISED", null);
                }
                i2 = 1;
            }
        }
        if (i2 != 0) {
        }
    }
}
