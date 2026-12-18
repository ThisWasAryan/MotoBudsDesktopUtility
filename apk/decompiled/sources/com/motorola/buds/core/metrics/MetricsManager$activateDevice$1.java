package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.firmware.FirmwareUtilsKt;
import com.motorola.buds.core.utils.PlatformContextHolder;
import com.motorola.buds.core.utils.TimeUtilsKt;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.metrics.MetricsApi;
import com.motorola.metrics.models.ActivationConfig;
import defpackage.j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.metrics.MetricsManager$activateDevice$1", f = "MetricsManager.kt", l = {588, 148, 169}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class MetricsManager$activateDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Mutex j;
    public Object k;
    public String l;
    public MetricsManager m;
    public String n;
    public String o;
    public String p;
    public int q;
    public int r;
    public int s;
    public final /* synthetic */ MetricsManager t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;
    public final /* synthetic */ String w;
    public final /* synthetic */ int x;
    public final /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsManager$activateDevice$1(MetricsManager metricsManager, String str, String str2, String str3, int i, String str4, Continuation continuation) {
        super(2, continuation);
        this.t = metricsManager;
        this.u = str;
        this.v = str2;
        this.w = str3;
        this.x = i;
        this.y = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MetricsManager$activateDevice$1(this.t, this.u, this.v, this.w, this.x, this.y, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MetricsManager$activateDevice$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f2 A[Catch: all -> 0x010c, TryCatch #1 {all -> 0x010c, blocks: (B:51:0x0197, B:29:0x00e4, B:31:0x00f2, B:35:0x010f, B:44:0x012f, B:25:0x00ad), top: B:59:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:35:0x010f A[Catch: all -> 0x010c, TryCatch #1 {all -> 0x010c, blocks: (B:51:0x0197, B:29:0x00e4, B:31:0x00f2, B:35:0x010f, B:44:0x012f, B:25:0x00ad), top: B:59:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:37:0x011d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0122  */
    /* JADX WARN: Code duplicated, block: B:41:0x0127  */
    /* JADX WARN: Code duplicated, block: B:43:0x012c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0190  */
    /* JADX WARN: Code duplicated, block: B:47:0x0191  */
    /* JADX WARN: Code duplicated, block: B:50:0x0195  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00f2, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        MetricsManager metricsManager;
        Mutex mutex;
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        int i2;
        String str5;
        Object objC;
        String str6;
        String str7;
        MetricsManager metricsManager2;
        String str8;
        Object obj2;
        Map map;
        Object obj3;
        Boolean bool;
        boolean z;
        String str9;
        String str10;
        Object objA;
        String str11;
        MetricsManager metricsManager3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = this.s;
        Unit unit = Unit.a;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                metricsManager = this.t;
                mutex = metricsManager.l;
                this.j = mutex;
                String str12 = this.u;
                this.k = str12;
                str = this.v;
                this.l = str;
                this.m = metricsManager;
                str2 = this.w;
                this.n = str2;
                String str13 = this.y;
                this.o = str13;
                i = this.x;
                this.q = i;
                this.r = 0;
                this.s = 1;
                if (mutex.a(this) != coroutineSingletons) {
                    str3 = str13;
                    str4 = str12;
                    i2 = 0;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = this.r;
                    int i5 = this.q;
                    String str14 = this.p;
                    str8 = this.o;
                    str2 = this.n;
                    metricsManager2 = this.m;
                    String str15 = this.l;
                    String str16 = (String) this.k;
                    Mutex mutex2 = this.j;
                    try {
                        ResultKt.b(obj);
                        str7 = str16;
                        str5 = str14;
                        str6 = str15;
                        i2 = i4;
                        i = i5;
                        mutex = mutex2;
                        objC = obj;
                        map = (Map) objC;
                        obj3 = map.get(str5);
                        bool = Boolean.TRUE;
                        if (!Intrinsics.a(obj3, bool)) {
                            String strA = MetricsManager.a(metricsManager2, str2, i, str8);
                            MetricsPlatformProxy metricsPlatformProxy = metricsManager2.c;
                            String strA2 = MetricsPlatformProxy.a();
                            z = FirmwareUtilsKt.b;
                            if (z) {
                                str9 = "prod";
                            } else {
                                str9 = "df";
                            }
                            String str17 = str9;
                            if (z) {
                                str10 = "PRODUCTION";
                            } else {
                                str10 = "STAGING";
                            }
                            String str18 = str10;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long jA = TimeUtilsKt.a();
                            str5.getClass();
                            str7.getClass();
                            str6.getClass();
                            MetricsApi.INSTANCE.getInstance().activationAPI(PlatformContextHolder.a(), str5, new ActivationConfig(metricsPlatformProxy.a, str7, str6, jCurrentTimeMillis, jA, strA, strA2, str17, metricsPlatformProxy.b, str18));
                            map.put(str5, bool);
                            this.j = mutex;
                            this.k = metricsManager2;
                            this.l = str5;
                            this.m = null;
                            this.n = null;
                            this.o = null;
                            this.p = null;
                            this.q = i2;
                            this.r = 0;
                            this.s = 3;
                            Json json = metricsManager2.e;
                            json.getClass();
                            objA = metricsManager2.b.a(json.b(new LinkedHashMapSerializer(StringSerializer.a, BooleanSerializer.a), map), this);
                            if (objA == coroutineSingletons) {
                                objA = unit;
                            }
                            if (objA != coroutineSingletons) {
                                str11 = str5;
                                metricsManager3 = metricsManager2;
                            }
                            return coroutineSingletons;
                        }
                        metricsManager2.getClass();
                        BudsLogger.a("MetricsManager", "Device " + str5 + " already activated. Skipping.");
                        mutex.d(null);
                        return unit;
                    } catch (Throwable th) {
                        th = th;
                        mutex = mutex2;
                        obj2 = null;
                        mutex.d(obj2);
                        throw th;
                    }
                }
                if (i3 != 3) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str11 = this.l;
                metricsManager3 = (MetricsManager) this.k;
                mutex = this.j;
                try {
                    ResultKt.b(obj);
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = null;
                    mutex.d(obj2);
                    throw th;
                }
                metricsManager3.getClass();
                BudsLogger.a("MetricsManager", "Successfully called Activation API for device: " + str11);
                mutex.d(null);
                return unit;
            }
            int i6 = this.r;
            int i7 = this.q;
            str3 = this.o;
            String str19 = this.n;
            metricsManager = this.m;
            String str20 = this.l;
            str4 = (String) this.k;
            Mutex mutex3 = this.j;
            ResultKt.b(obj);
            i2 = i6;
            mutex = mutex3;
            i = i7;
            str2 = str19;
            str = str20;
            str5 = str4 + "_" + str;
            this.j = mutex;
            this.k = str4;
            this.l = str;
            this.m = metricsManager;
            this.n = str2;
            this.o = str3;
            this.p = str5;
            this.q = i;
            this.r = i2;
            this.s = 2;
            objC = MetricsManager.c(metricsManager, this);
            if (objC != coroutineSingletons) {
                str6 = str;
                str7 = str4;
                metricsManager2 = metricsManager;
                str8 = str3;
                map = (Map) objC;
                obj3 = map.get(str5);
                bool = Boolean.TRUE;
                if (!Intrinsics.a(obj3, bool)) {
                    metricsManager2.getClass();
                    BudsLogger.a("MetricsManager", "Device " + str5 + " already activated. Skipping.");
                } else {
                    String strA3 = MetricsManager.a(metricsManager2, str2, i, str8);
                    MetricsPlatformProxy metricsPlatformProxy2 = metricsManager2.c;
                    String strA4 = MetricsPlatformProxy.a();
                    z = FirmwareUtilsKt.b;
                    if (z) {
                        str9 = "prod";
                    } else {
                        str9 = "df";
                    }
                    String str110 = str9;
                    if (z) {
                        str10 = "PRODUCTION";
                    } else {
                        str10 = "STAGING";
                    }
                    String str111 = str10;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long jA2 = TimeUtilsKt.a();
                    str5.getClass();
                    str7.getClass();
                    str6.getClass();
                    MetricsApi.INSTANCE.getInstance().activationAPI(PlatformContextHolder.a(), str5, new ActivationConfig(metricsPlatformProxy2.a, str7, str6, jCurrentTimeMillis2, jA2, strA3, strA4, str110, metricsPlatformProxy2.b, str111));
                    map.put(str5, bool);
                    this.j = mutex;
                    this.k = metricsManager2;
                    this.l = str5;
                    this.m = null;
                    this.n = null;
                    this.o = null;
                    this.p = null;
                    this.q = i2;
                    this.r = 0;
                    this.s = 3;
                    Json json2 = metricsManager2.e;
                    json2.getClass();
                    objA = metricsManager2.b.a(json2.b(new LinkedHashMapSerializer(StringSerializer.a, BooleanSerializer.a), map), this);
                    if (objA == coroutineSingletons) {
                        objA = unit;
                    }
                    if (objA != coroutineSingletons) {
                        str11 = str5;
                        metricsManager3 = metricsManager2;
                        metricsManager3.getClass();
                        BudsLogger.a("MetricsManager", "Successfully called Activation API for device: " + str11);
                    }
                }
                mutex.d(null);
                return unit;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            th = th3;
            obj2 = null;
            mutex.d(obj2);
            throw th;
        }
    }
}
