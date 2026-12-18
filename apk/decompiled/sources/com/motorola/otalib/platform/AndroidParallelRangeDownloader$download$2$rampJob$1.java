package com.motorola.otalib.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.z;
import java.nio.channels.FileChannel;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.platform.AndroidParallelRangeDownloader$download$2$rampJob$1", f = "AndroidParallelRangeDownloader.kt", l = {205}, m = "invokeSuspend", v = 1)
final class AndroidParallelRangeDownloader$download$2$rampJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long A;
    public final /* synthetic */ AtomicLong B;
    public final /* synthetic */ AtomicLong C;
    public final /* synthetic */ z D;
    public long j;
    public double k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ AtomicLong n;
    public final /* synthetic */ AtomicInteger o;
    public final /* synthetic */ int p;
    public final /* synthetic */ AtomicInteger q;
    public final /* synthetic */ AtomicInteger r;
    public final /* synthetic */ ConcurrentLinkedQueue s;
    public final /* synthetic */ CoroutineScope t;
    public final /* synthetic */ CopyOnWriteArrayList u;
    public final /* synthetic */ String v;
    public final /* synthetic */ Map w;
    public final /* synthetic */ OkHttpClient x;
    public final /* synthetic */ CopyOnWriteArrayList y;
    public final /* synthetic */ FileChannel z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidParallelRangeDownloader$download$2$rampJob$1(AtomicLong atomicLong, AtomicInteger atomicInteger, int i, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, ConcurrentLinkedQueue concurrentLinkedQueue, CoroutineScope coroutineScope, CopyOnWriteArrayList copyOnWriteArrayList, String str, Map map, OkHttpClient okHttpClient, CopyOnWriteArrayList copyOnWriteArrayList2, FileChannel fileChannel, long j, AtomicLong atomicLong2, AtomicLong atomicLong3, z zVar, Continuation continuation) {
        super(2, continuation);
        this.n = atomicLong;
        this.o = atomicInteger;
        this.p = i;
        this.q = atomicInteger2;
        this.r = atomicInteger3;
        this.s = concurrentLinkedQueue;
        this.t = coroutineScope;
        this.u = copyOnWriteArrayList;
        this.v = str;
        this.w = map;
        this.x = okHttpClient;
        this.y = copyOnWriteArrayList2;
        this.z = fileChannel;
        this.A = j;
        this.B = atomicLong2;
        this.C = atomicLong3;
        this.D = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AndroidParallelRangeDownloader$download$2$rampJob$1 androidParallelRangeDownloader$download$2$rampJob$1 = new AndroidParallelRangeDownloader$download$2$rampJob$1(this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, continuation);
        androidParallelRangeDownloader$download$2$rampJob$1.m = obj;
        return androidParallelRangeDownloader$download$2$rampJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidParallelRangeDownloader$download$2$rampJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x009e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2 A[LOOP:0: B:38:0x00b0->B:39:0x00b2, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004e -> B:16:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.otalib.platform.AndroidParallelRangeDownloader$download$2$rampJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
