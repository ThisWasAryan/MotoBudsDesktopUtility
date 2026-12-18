package com.motorola.otalib.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.c;
import defpackage.z;
import java.io.File;
import java.io.Serializable;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.platform.AndroidParallelRangeDownloader$download$2", f = "AndroidParallelRangeDownloader.kt", l = {240, 243, 244}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class AndroidParallelRangeDownloader$download$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object j;
    public Serializable k;
    public Object l;
    public CopyOnWriteArrayList m;
    public AtomicInteger n;
    public Job o;
    public int p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ long s;
    public final /* synthetic */ File t;
    public final /* synthetic */ z u;
    public final /* synthetic */ String v;
    public final /* synthetic */ Map w;
    public final /* synthetic */ OkHttpClient x;
    public final /* synthetic */ CopyOnWriteArrayList y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidParallelRangeDownloader$download$2(long j, File file, z zVar, String str, Map map, OkHttpClient okHttpClient, CopyOnWriteArrayList copyOnWriteArrayList, Continuation continuation) {
        super(2, continuation);
        this.s = j;
        this.t = file;
        this.u = zVar;
        this.v = str;
        this.w = map;
        this.x = okHttpClient;
        this.y = copyOnWriteArrayList;
    }

    public static final Job j(AtomicInteger atomicInteger, CoroutineScope coroutineScope, CopyOnWriteArrayList copyOnWriteArrayList, ConcurrentLinkedQueue concurrentLinkedQueue, String str, Map map, OkHttpClient okHttpClient, CopyOnWriteArrayList copyOnWriteArrayList2, AtomicInteger atomicInteger2, int i, AtomicInteger atomicInteger3, FileChannel fileChannel, AtomicLong atomicLong, long j, AtomicLong atomicLong2, AtomicLong atomicLong3, z zVar) {
        atomicInteger.incrementAndGet();
        DefaultScheduler defaultScheduler = Dispatchers.a;
        Job jobC = BuildersKt.c(coroutineScope, DefaultIoScheduler.h, null, new AndroidParallelRangeDownloader$download$2$launchWorker$job$1(concurrentLinkedQueue, str, map, okHttpClient, copyOnWriteArrayList2, atomicInteger2, i, atomicInteger3, fileChannel, atomicLong, j, atomicLong2, atomicLong3, zVar, null), 2);
        ((JobSupport) jobC).L0(new c(3, atomicInteger));
        copyOnWriteArrayList.add(jobC);
        return jobC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AndroidParallelRangeDownloader$download$2 androidParallelRangeDownloader$download$2 = new AndroidParallelRangeDownloader$download$2(this.s, this.t, this.u, this.v, this.w, this.x, this.y, continuation);
        androidParallelRangeDownloader$download$2.r = obj;
        return androidParallelRangeDownloader$download$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidParallelRangeDownloader$download$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x01b2 A[Catch: all -> 0x0159, TryCatch #6 {all -> 0x0159, blocks: (B:54:0x01ac, B:56:0x01b2, B:58:0x01b8, B:61:0x01bf, B:62:0x01e6, B:63:0x01e7, B:67:0x0208, B:34:0x0108, B:42:0x0140, B:47:0x0161, B:53:0x01a4), top: B:121:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01b8 A[Catch: all -> 0x0159, TryCatch #6 {all -> 0x0159, blocks: (B:54:0x01ac, B:56:0x01b2, B:58:0x01b8, B:61:0x01bf, B:62:0x01e6, B:63:0x01e7, B:67:0x0208, B:34:0x0108, B:42:0x0140, B:47:0x0161, B:53:0x01a4), top: B:121:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0204  */
    /* JADX WARN: Code duplicated, block: B:66:0x0205 A[PHI: r2 r3 r4 r5 r7 r8 r10 r11 r14 r15 r31
  0x0205: PHI (r2v21 int) = (r2v16 int), (r2v26 int) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r3v11 java.util.concurrent.atomic.AtomicInteger) = (r3v9 java.util.concurrent.atomic.AtomicInteger), (r3v18 java.util.concurrent.atomic.AtomicInteger) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r4v7 kotlinx.coroutines.CoroutineScope) = (r4v5 kotlinx.coroutines.CoroutineScope), (r4v10 kotlinx.coroutines.CoroutineScope) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r5v14 java.util.concurrent.CopyOnWriteArrayList) = (r5v27 java.util.concurrent.CopyOnWriteArrayList), (r5v18 java.util.concurrent.CopyOnWriteArrayList) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r7v12 kotlin.coroutines.intrinsics.CoroutineSingletons) = (r7v11 kotlin.coroutines.intrinsics.CoroutineSingletons), (r7v16 kotlin.coroutines.intrinsics.CoroutineSingletons) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r8v10 z) = (r8v9 z), (r8v13 z) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r10v16 kotlinx.coroutines.Job) = (r10v14 kotlinx.coroutines.Job), (r10v19 kotlinx.coroutines.Job) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r11v8 java.util.concurrent.atomic.AtomicInteger) = (r11v7 java.util.concurrent.atomic.AtomicInteger), (r11v11 java.util.concurrent.atomic.AtomicInteger) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r14v7 java.nio.channels.FileChannel) = (r14v6 java.nio.channels.FileChannel), (r14v10 java.nio.channels.FileChannel) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r15v4 java.util.concurrent.ConcurrentLinkedQueue) = (r15v3 java.util.concurrent.ConcurrentLinkedQueue), (r15v6 java.util.concurrent.ConcurrentLinkedQueue) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0205: PHI (r31v3 long) = (r31v2 long), (r31v6 long) binds: [B:64:0x0202, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0208 A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #6 {all -> 0x0159, blocks: (B:54:0x01ac, B:56:0x01b2, B:58:0x01b8, B:61:0x01bf, B:62:0x01e6, B:63:0x01e7, B:67:0x0208, B:34:0x0108, B:42:0x0140, B:47:0x0161, B:53:0x01a4), top: B:121:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0224  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.io.Serializable, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0202 -> B:66:0x0205). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.otalib.platform.AndroidParallelRangeDownloader$download$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
