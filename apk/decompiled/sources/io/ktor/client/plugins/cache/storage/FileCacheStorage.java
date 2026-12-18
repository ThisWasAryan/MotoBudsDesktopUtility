package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.http.Url;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.utils.io.ByteChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.HexExtensionsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.JobKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/storage/FileCacheStorage;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class FileCacheStorage implements CacheStorage {
    public static final String e(FileCacheStorage fileCacheStorage, Url url) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(StringsKt.s(url.l));
        bArrDigest.getClass();
        return HexExtensionsKt.d(bArrDigest);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(io.ktor.client.plugins.cache.storage.FileCacheStorage r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$1 r0 = (io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$1 r0 = new io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.k
            r3 = 0
            if (r2 == 0) goto L41
            r4 = 1
            r5 = 2
            if (r2 == r4) goto L31
            if (r2 == r5) goto L2d
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r3
        L2d:
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L40
            goto L3d
        L31:
            kotlin.ResultKt.b(r7)
            r0.k = r5     // Catch: java.lang.Throwable -> L40
            java.lang.Object r7 = r6.j(r0)     // Catch: java.lang.Throwable -> L40
            if (r7 != r1) goto L3d
            return r1
        L3d:
            java.util.Set r7 = (java.util.Set) r7     // Catch: java.lang.Throwable -> L40
            throw r3
        L40:
            throw r3
        L41:
            kotlin.ResultKt.b(r7)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.f(io.ktor.client.plugins.cache.storage.FileCacheStorage, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ab A[PHI: r12 r13
  0x00ab: PHI (r12v8 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
  (r12v6 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r12v10 io.ktor.client.plugins.cache.storage.CachedResponseData)
 binds: [B:40:0x0138, B:24:0x00a4] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r13v8 io.ktor.utils.io.ByteChannel) = (r13v6 io.ktor.utils.io.ByteChannel), (r13v10 io.ktor.utils.io.ByteChannel) binds: [B:40:0x0138, B:24:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:39:0x011c A[PHI: r12 r13
  0x011c: PHI (r12v6 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
  (r12v4 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r12v7 io.ktor.client.plugins.cache.storage.CachedResponseData)
 binds: [B:37:0x0118, B:26:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r13v6 io.ktor.utils.io.ByteChannel) = (r13v4 io.ktor.utils.io.ByteChannel), (r13v7 io.ktor.utils.io.ByteChannel) binds: [B:37:0x0118, B:26:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x0153  */
    /* JADX WARN: Code duplicated, block: B:48:0x0172 A[LOOP:1: B:46:0x016c->B:48:0x0172, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x01a2 A[PHI: r1 r11 r13
  0x01a2: PHI (r1v15 io.ktor.utils.io.ByteChannel) = (r1v10 io.ktor.utils.io.ByteChannel), (r1v14 io.ktor.utils.io.ByteChannel), (r1v16 io.ktor.utils.io.ByteChannel) binds: [B:53:0x019e, B:60:0x01fa, B:21:0x007d] A[DONT_GENERATE, DONT_INLINE]
  0x01a2: PHI (r11v23 java.util.Iterator) = (r11v20 java.util.Iterator), (r11v22 java.util.Iterator), (r11v27 java.util.Iterator) binds: [B:53:0x019e, B:60:0x01fa, B:21:0x007d] A[DONT_GENERATE, DONT_INLINE]
  0x01a2: PHI (r13v16 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
  (r13v11 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r13v15 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r13v18 io.ktor.client.plugins.cache.storage.CachedResponseData)
 binds: [B:53:0x019e, B:60:0x01fa, B:21:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x01da A[PHI: r1 r11 r12 r13
  0x01da: PHI (r1v14 io.ktor.utils.io.ByteChannel) = (r1v13 io.ktor.utils.io.ByteChannel), (r1v15 io.ktor.utils.io.ByteChannel) binds: [B:22:0x0089, B:57:0x01d6] A[DONT_GENERATE, DONT_INLINE]
  0x01da: PHI (r11v22 java.util.Iterator) = (r11v21 java.util.Iterator), (r11v23 java.util.Iterator) binds: [B:22:0x0089, B:57:0x01d6] A[DONT_GENERATE, DONT_INLINE]
  0x01da: PHI (r12v14 java.lang.String) = (r12v13 java.lang.String), (r12v22 java.lang.String) binds: [B:22:0x0089, B:57:0x01d6] A[DONT_GENERATE, DONT_INLINE]
  0x01da: PHI (r13v15 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
  (r13v14 io.ktor.client.plugins.cache.storage.CachedResponseData)
  (r13v16 io.ktor.client.plugins.cache.storage.CachedResponseData)
 binds: [B:22:0x0089, B:57:0x01d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01fa -> B:54:0x01a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x02c7 -> B:15:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object g(io.ktor.client.plugins.cache.storage.FileCacheStorage r11, io.ktor.utils.io.ByteChannel r12, io.ktor.client.plugins.cache.storage.CachedResponseData r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.g(io.ktor.client.plugins.cache.storage.FileCacheStorage, io.ktor.utils.io.ByteChannel, io.ktor.client.plugins.cache.storage.CachedResponseData, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006a A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:31:0x0066, B:33:0x006a, B:34:0x0071, B:36:0x0079), top: B:42:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0079 A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:31:0x0066, B:33:0x006a, B:34:0x0071, B:36:0x0079), top: B:42:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object h(FileCacheStorage fileCacheStorage, String str, ArrayList arrayList, ContinuationImpl continuationImpl) throws Throwable {
        FileCacheStorage$writeCacheUnsafe$1 fileCacheStorage$writeCacheUnsafe$1;
        Throwable th;
        ByteChannel byteChannel;
        Exception exc;
        ByteChannel byteChannel2;
        Logger logger;
        fileCacheStorage.getClass();
        if (continuationImpl instanceof FileCacheStorage$writeCacheUnsafe$1) {
            fileCacheStorage$writeCacheUnsafe$1 = (FileCacheStorage$writeCacheUnsafe$1) continuationImpl;
            int i = fileCacheStorage$writeCacheUnsafe$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                fileCacheStorage$writeCacheUnsafe$1.l = i - Integer.MIN_VALUE;
            } else {
                fileCacheStorage$writeCacheUnsafe$1 = new FileCacheStorage$writeCacheUnsafe$1(fileCacheStorage, continuationImpl);
            }
        } else {
            fileCacheStorage$writeCacheUnsafe$1 = new FileCacheStorage$writeCacheUnsafe$1(fileCacheStorage, continuationImpl);
        }
        FileCacheStorage$writeCacheUnsafe$1 fileCacheStorage$writeCacheUnsafe$2 = fileCacheStorage$writeCacheUnsafe$1;
        Object obj = fileCacheStorage$writeCacheUnsafe$2.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = fileCacheStorage$writeCacheUnsafe$2.l;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                ByteChannel byteChannel3 = new ByteChannel(false);
                try {
                    FileCacheStorage$writeCacheUnsafe$2 fileCacheStorage$writeCacheUnsafe$3 = new FileCacheStorage$writeCacheUnsafe$2(fileCacheStorage, str, byteChannel3, arrayList, null);
                    fileCacheStorage$writeCacheUnsafe$2.i = byteChannel3;
                    fileCacheStorage$writeCacheUnsafe$2.l = 1;
                    if (CoroutineScopeKt.c(fileCacheStorage$writeCacheUnsafe$3, fileCacheStorage$writeCacheUnsafe$2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    byteChannel2 = byteChannel3;
                } catch (Exception e) {
                    exc = e;
                    byteChannel2 = byteChannel3;
                    if (exc instanceof CancellationException) {
                        JobKt.f(fileCacheStorage$writeCacheUnsafe$2.getJ());
                    }
                    logger = HttpCacheKt.a;
                    if (LoggerJvmKt.a(logger)) {
                        logger.j("Exception during saving a cache to a file: ".concat(ExceptionsKt.b(exc)));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteChannel = byteChannel3;
                    byteChannel.a();
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byteChannel2 = fileCacheStorage$writeCacheUnsafe$2.i;
                try {
                    ResultKt.b(obj);
                } catch (Exception e2) {
                    exc = e2;
                    if (exc instanceof CancellationException) {
                        JobKt.f(fileCacheStorage$writeCacheUnsafe$2.getJ());
                    }
                    logger = HttpCacheKt.a;
                    if (LoggerJvmKt.a(logger)) {
                        logger.j("Exception during saving a cache to a file: ".concat(ExceptionsKt.b(exc)));
                    }
                }
            }
            byteChannel2.a();
            return Unit.a;
        } catch (Throwable th3) {
            th = th3;
            byteChannel = fileCacheStorage;
        }
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object a(Url url, Map map, Continuation continuation) throws Throwable {
        Object objF = BuildersKt.f(null, new FileCacheStorage$remove$2(this, url, map, null), continuation);
        return objF == CoroutineSingletons.f ? objF : Unit.a;
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object b(Url url, Map map, Continuation continuation) {
        return BuildersKt.f(null, new FileCacheStorage$find$2(this, url, map, null), continuation);
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object c(Url url, ContinuationImpl continuationImpl) {
        return BuildersKt.f(null, new FileCacheStorage$findAll$2(this, url, null), continuationImpl);
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object d(Url url, CachedResponseData cachedResponseData, ContinuationImpl continuationImpl) throws Throwable {
        Object objF = BuildersKt.f(null, new FileCacheStorage$store$2(this, url, cachedResponseData, null), continuationImpl);
        return objF == CoroutineSingletons.f ? objF : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x031a  */
    /* JADX WARN: Code duplicated, block: B:85:0x033a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0367  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x04bb -> B:115:0x04d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0367 -> B:90:0x036b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(io.ktor.utils.io.ByteReadChannel r26, kotlin.coroutines.jvm.internal.ContinuationImpl r27) {
        /*
            Method dump skipped, instruction units count: 1444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.i(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00aa A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:40:0x00aa, B:46:0x00d7, B:26:0x0060, B:38:0x009b), top: B:64:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00c7 -> B:44:0x00cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.j(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
