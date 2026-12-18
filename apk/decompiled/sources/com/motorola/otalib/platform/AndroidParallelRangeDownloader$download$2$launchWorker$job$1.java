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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.platform.AndroidParallelRangeDownloader$download$2$launchWorker$job$1", f = "AndroidParallelRangeDownloader.kt", l = {}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class AndroidParallelRangeDownloader$download$2$launchWorker$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ ConcurrentLinkedQueue k;
    public final /* synthetic */ String l;
    public final /* synthetic */ Map m;
    public final /* synthetic */ OkHttpClient n;
    public final /* synthetic */ CopyOnWriteArrayList o;
    public final /* synthetic */ AtomicInteger p;
    public final /* synthetic */ int q;
    public final /* synthetic */ AtomicInteger r;
    public final /* synthetic */ FileChannel s;
    public final /* synthetic */ AtomicLong t;
    public final /* synthetic */ long u;
    public final /* synthetic */ AtomicLong v;
    public final /* synthetic */ AtomicLong w;
    public final /* synthetic */ z x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidParallelRangeDownloader$download$2$launchWorker$job$1(ConcurrentLinkedQueue concurrentLinkedQueue, String str, Map map, OkHttpClient okHttpClient, CopyOnWriteArrayList copyOnWriteArrayList, AtomicInteger atomicInteger, int i, AtomicInteger atomicInteger2, FileChannel fileChannel, AtomicLong atomicLong, long j, AtomicLong atomicLong2, AtomicLong atomicLong3, z zVar, Continuation continuation) {
        super(2, continuation);
        this.k = concurrentLinkedQueue;
        this.l = str;
        this.m = map;
        this.n = okHttpClient;
        this.o = copyOnWriteArrayList;
        this.p = atomicInteger;
        this.q = i;
        this.r = atomicInteger2;
        this.s = fileChannel;
        this.t = atomicLong;
        this.u = j;
        this.v = atomicLong2;
        this.w = atomicLong3;
        this.x = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AndroidParallelRangeDownloader$download$2$launchWorker$job$1 androidParallelRangeDownloader$download$2$launchWorker$job$1 = new AndroidParallelRangeDownloader$download$2$launchWorker$job$1(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, continuation);
        androidParallelRangeDownloader$download$2$launchWorker$job$1.j = obj;
        return androidParallelRangeDownloader$download$2$launchWorker$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AndroidParallelRangeDownloader$download$2$launchWorker$job$1 androidParallelRangeDownloader$download$2$launchWorker$job$1 = (AndroidParallelRangeDownloader$download$2$launchWorker$job$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        androidParallelRangeDownloader$download$2$launchWorker$job$1.invokeSuspend(unit);
        return unit;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8381. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.otalib.platform.AndroidParallelRangeDownloader$download$2$launchWorker$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
