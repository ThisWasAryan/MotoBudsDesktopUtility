package com.motorola.buds.core.metrics;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.firmware.FirmwareUtilsKt;
import com.motorola.buds.core.utils.PlatformContextHolder;
import com.motorola.buds.core.utils.TimeUtilsKt;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.metrics.MetricsApi;
import com.motorola.metrics.models.OptinConfig;
import defpackage.j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.metrics.MetricsManager$setDeviceOptin$1", f = "MetricsManager.kt", l = {588, 197, 220}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class MetricsManager$setDeviceOptin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String A;
    public final /* synthetic */ String B;
    public Mutex j;
    public String k;
    public Object l;
    public String m;
    public MetricsManager n;
    public String o;
    public String p;
    public String q;
    public String r;
    public int s;
    public int t;
    public int u;
    public final /* synthetic */ MetricsManager v;
    public final /* synthetic */ String w;
    public final /* synthetic */ String x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsManager$setDeviceOptin$1(MetricsManager metricsManager, String str, String str2, String str3, int i, String str4, String str5, Continuation continuation) {
        super(2, continuation);
        this.v = metricsManager;
        this.w = str;
        this.x = str2;
        this.y = str3;
        this.z = i;
        this.A = str4;
        this.B = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MetricsManager$setDeviceOptin$1(this.v, this.w, this.x, this.y, this.z, this.A, this.B, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MetricsManager$setDeviceOptin$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0147 A[Catch: all -> 0x0169, TryCatch #2 {all -> 0x0169, blocks: (B:35:0x013b, B:37:0x0147, B:41:0x016d, B:50:0x018d, B:31:0x00f9), top: B:69:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x016d A[Catch: all -> 0x0169, TryCatch #2 {all -> 0x0169, blocks: (B:35:0x013b, B:37:0x0147, B:41:0x016d, B:50:0x018d, B:31:0x00f9), top: B:69:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x017b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0180  */
    /* JADX WARN: Code duplicated, block: B:47:0x0185  */
    /* JADX WARN: Code duplicated, block: B:49:0x018a  */
    /* JADX WARN: Code duplicated, block: B:53:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x0200  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0147, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        MetricsManager metricsManager;
        String str2;
        int i;
        String str3;
        String str4;
        Mutex mutex;
        String str5;
        int i2;
        String str6;
        Mutex mutex2;
        String str7;
        Object objD;
        String str8;
        String str9;
        MetricsManager metricsManager2;
        String str10;
        String str11;
        String str12;
        Map map;
        boolean z;
        String str13;
        String str14;
        String str15;
        Object objC;
        String str16;
        MetricsManager metricsManager3;
        Object obj2;
        String str17 = "Successfully called Optin Request API for device: ";
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = this.u;
        Unit unit = Unit.a;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                str = "optedin";
                if (!CollectionsKt.H("undecided", "optedin", "optedout").contains("optedin")) {
                    Log.e("MetricsManager", "Invalid optin status: optedin", null);
                    return unit;
                }
                metricsManager = this.v;
                MutexImpl mutexImpl = metricsManager.l;
                this.j = mutexImpl;
                String str18 = this.w;
                this.k = str18;
                String str19 = this.x;
                this.l = str19;
                this.m = "optedin";
                this.n = metricsManager;
                String str20 = this.y;
                this.o = str20;
                str2 = this.A;
                this.p = str2;
                String str21 = this.B;
                this.q = str21;
                i = this.z;
                this.s = i;
                this.t = 0;
                this.u = 1;
                if (mutexImpl.a(this) != coroutineSingletons) {
                    str3 = str19;
                    str4 = str21;
                    mutex = mutexImpl;
                    str5 = str20;
                    i2 = 0;
                    str6 = str18;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str7 = this.m;
                    metricsManager3 = (MetricsManager) this.l;
                    str16 = this.k;
                    mutex2 = this.j;
                    try {
                        ResultKt.b(obj);
                        str17 = "Successfully called Optin Request API for device: ";
                        unit = unit;
                        try {
                            metricsManager3.getClass();
                            BudsLogger.a("MetricsManager", str17 + str7 + " with status: " + str16);
                            mutex = mutex2;
                            mutex.d(null);
                            return unit;
                        } catch (Throwable th) {
                            th = th;
                            obj2 = null;
                            mutex2.d(obj2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj2 = null;
                        mutex2.d(obj2);
                        throw th;
                    }
                }
                int i4 = this.t;
                int i5 = this.s;
                String str22 = this.r;
                String str23 = this.q;
                str10 = this.p;
                str11 = this.o;
                metricsManager2 = this.n;
                str = this.m;
                String str24 = (String) this.l;
                str6 = this.k;
                Mutex mutex3 = this.j;
                try {
                    ResultKt.b(obj);
                    str9 = str24;
                    str8 = str23;
                    unit = unit;
                    objD = obj;
                    mutex = mutex3;
                    i = i5;
                    str7 = str22;
                    i2 = i4;
                    str12 = str6;
                    map = (Map) objD;
                    if (!Intrinsics.a(map.get(str7), str)) {
                        String strA = MetricsManager.a(metricsManager2, str11, i, str10);
                        MetricsPlatformProxy metricsPlatformProxy = metricsManager2.c;
                        String strA2 = MetricsPlatformProxy.a();
                        z = FirmwareUtilsKt.b;
                        if (z) {
                            str13 = "prod";
                        } else {
                            str13 = "df";
                        }
                        String str25 = str13;
                        if (z) {
                            str14 = "PRODUCTION";
                        } else {
                            str14 = "STAGING";
                        }
                        String str26 = str14;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jA = TimeUtilsKt.a();
                        str7.getClass();
                        str12.getClass();
                        str9.getClass();
                        str.getClass();
                        str8.getClass();
                        str15 = str;
                        MetricsApi.INSTANCE.getInstance().makeOptinRequest(PlatformContextHolder.a(), str7, new OptinConfig(metricsPlatformProxy.a, strA2, str25, str26, str15, str8, str12, str9, jCurrentTimeMillis, jA, strA, metricsPlatformProxy.b));
                        map.put(str7, str15);
                        this.j = mutex;
                        this.k = str15;
                        this.l = metricsManager2;
                        this.m = str7;
                        this.n = null;
                        this.o = null;
                        this.p = null;
                        this.q = null;
                        this.r = null;
                        this.s = i2;
                        this.t = 0;
                        this.u = 3;
                        Json json = metricsManager2.e;
                        json.getClass();
                        StringSerializer stringSerializer = StringSerializer.a;
                        objC = metricsManager2.b.c(json.b(new LinkedHashMapSerializer(stringSerializer, stringSerializer), map), this);
                        if (objC != coroutineSingletons) {
                            objC = unit;
                        }
                        if (objC != coroutineSingletons) {
                            mutex2 = mutex;
                            str16 = str15;
                            metricsManager3 = metricsManager2;
                            metricsManager3.getClass();
                            BudsLogger.a("MetricsManager", str17 + str7 + " with status: " + str16);
                            mutex = mutex2;
                        }
                        return coroutineSingletons;
                    }
                    metricsManager2.getClass();
                    BudsLogger.a("MetricsManager", "Optin status " + str + " already recorded for " + str7 + ". Skipping.");
                    mutex.d(null);
                    return unit;
                } catch (Throwable th3) {
                    th = th3;
                    mutex2 = mutex3;
                    obj2 = null;
                    mutex2.d(obj2);
                    throw th;
                }
            }
            int i6 = this.t;
            int i7 = this.s;
            String str27 = this.q;
            String str28 = this.p;
            String str29 = this.o;
            metricsManager = this.n;
            String str30 = this.m;
            str3 = (String) this.l;
            String str31 = this.k;
            Mutex mutex4 = this.j;
            ResultKt.b(obj);
            mutex = mutex4;
            i2 = i6;
            str5 = str29;
            str6 = str31;
            str4 = str27;
            str = str30;
            str2 = str28;
            i = i7;
            str7 = str6 + "_" + str3 + "_" + str;
            this.j = mutex;
            this.k = str6;
            this.l = str3;
            this.m = str;
            this.n = metricsManager;
            this.o = str5;
            this.p = str2;
            this.q = str4;
            this.r = str7;
            this.s = i;
            this.t = i2;
            this.u = 2;
            objD = MetricsManager.d(metricsManager, this);
            if (objD != coroutineSingletons) {
                str8 = str4;
                str9 = str3;
                metricsManager2 = metricsManager;
                str10 = str2;
                str11 = str5;
                str12 = str6;
                map = (Map) objD;
                if (!Intrinsics.a(map.get(str7), str)) {
                    metricsManager2.getClass();
                    BudsLogger.a("MetricsManager", "Optin status " + str + " already recorded for " + str7 + ". Skipping.");
                } else {
                    String strA3 = MetricsManager.a(metricsManager2, str11, i, str10);
                    MetricsPlatformProxy metricsPlatformProxy2 = metricsManager2.c;
                    String strA4 = MetricsPlatformProxy.a();
                    z = FirmwareUtilsKt.b;
                    if (z) {
                        str13 = "prod";
                    } else {
                        str13 = "df";
                    }
                    String str210 = str13;
                    if (z) {
                        str14 = "PRODUCTION";
                    } else {
                        str14 = "STAGING";
                    }
                    String str211 = str14;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long jA2 = TimeUtilsKt.a();
                    str7.getClass();
                    str12.getClass();
                    str9.getClass();
                    str.getClass();
                    str8.getClass();
                    str15 = str;
                    MetricsApi.INSTANCE.getInstance().makeOptinRequest(PlatformContextHolder.a(), str7, new OptinConfig(metricsPlatformProxy2.a, strA4, str210, str211, str15, str8, str12, str9, jCurrentTimeMillis2, jA2, strA3, metricsPlatformProxy2.b));
                    map.put(str7, str15);
                    this.j = mutex;
                    this.k = str15;
                    this.l = metricsManager2;
                    this.m = str7;
                    this.n = null;
                    this.o = null;
                    this.p = null;
                    this.q = null;
                    this.r = null;
                    this.s = i2;
                    this.t = 0;
                    this.u = 3;
                    Json json2 = metricsManager2.e;
                    json2.getClass();
                    StringSerializer stringSerializer2 = StringSerializer.a;
                    objC = metricsManager2.b.c(json2.b(new LinkedHashMapSerializer(stringSerializer2, stringSerializer2), map), this);
                    if (objC != coroutineSingletons) {
                        objC = unit;
                    }
                    if (objC != coroutineSingletons) {
                        mutex2 = mutex;
                        str16 = str15;
                        metricsManager3 = metricsManager2;
                        metricsManager3.getClass();
                        BudsLogger.a("MetricsManager", str17 + str7 + " with status: " + str16);
                        mutex = mutex2;
                    }
                }
                mutex.d(null);
                return unit;
            }
            return coroutineSingletons;
        } catch (Throwable th4) {
            th = th4;
            mutex2 = mutex;
            obj2 = null;
            mutex2.d(obj2);
            throw th;
        }
    }
}
