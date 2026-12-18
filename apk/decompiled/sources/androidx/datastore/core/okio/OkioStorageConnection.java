package androidx.datastore.core.okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.core.InterProcessCoordinator;
import androidx.datastore.core.StorageConnection;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/datastore/core/okio/OkioStorageConnection;", "T", "Landroidx/datastore/core/StorageConnection;", "datastore-core-okio"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OkioStorageConnection<T> implements StorageConnection<T> {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.StorageConnection
    public final Object a(Function3 function3, ContinuationImpl continuationImpl) {
        OkioStorageConnection$readScope$1 okioStorageConnection$readScope$1;
        if (continuationImpl instanceof OkioStorageConnection$readScope$1) {
            okioStorageConnection$readScope$1 = (OkioStorageConnection$readScope$1) continuationImpl;
            int i = okioStorageConnection$readScope$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                okioStorageConnection$readScope$1.k = i - Integer.MIN_VALUE;
            } else {
                okioStorageConnection$readScope$1 = new OkioStorageConnection$readScope$1(this, continuationImpl);
            }
        } else {
            okioStorageConnection$readScope$1 = new OkioStorageConnection$readScope$1(this, continuationImpl);
        }
        Object obj = okioStorageConnection$readScope$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = okioStorageConnection$readScope$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            ResultKt.b(obj);
            throw null;
        } catch (Throwable th) {
            try {
                throw null;
            } catch (Throwable th2) {
                ExceptionsKt.a(th, th2);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        throw null;
     */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.jvm.functions.Function2 r4, kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r3 = this;
            boolean r4 = r5 instanceof androidx.datastore.core.okio.OkioStorageConnection$writeScope$1
            if (r4 == 0) goto L13
            r4 = r5
            androidx.datastore.core.okio.OkioStorageConnection$writeScope$1 r4 = (androidx.datastore.core.okio.OkioStorageConnection$writeScope$1) r4
            int r0 = r4.k
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.k = r0
            goto L18
        L13:
            androidx.datastore.core.okio.OkioStorageConnection$writeScope$1 r4 = new androidx.datastore.core.okio.OkioStorageConnection$writeScope$1
            r4.<init>(r3, r5)
        L18:
            java.lang.Object r3 = r4.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r4 = r4.k
            r5 = 0
            if (r4 == 0) goto L42
            r0 = 1
            if (r4 == r0) goto L3d
            r0 = 2
            if (r4 != r0) goto L35
            kotlin.ResultKt.b(r3)     // Catch: java.lang.Throwable -> L2d
            throw r5     // Catch: java.lang.Throwable -> L2b
        L2b:
            r3 = move-exception
            throw r3     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L41
        L2d:
            r3 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L2f
        L2f:
            r4 = move-exception
            kotlin.ExceptionsKt.a(r3, r4)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L41
            throw r3     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L41
        L34:
            throw r5     // Catch: java.lang.Throwable -> L41
        L35:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L3d:
            kotlin.ResultKt.b(r3)
            throw r5     // Catch: java.lang.Throwable -> L41
        L41:
            throw r5
        L42:
            kotlin.ResultKt.b(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.okio.OkioStorageConnection.b(kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // androidx.datastore.core.Closeable
    public final void close() {
        throw null;
    }

    @Override // androidx.datastore.core.StorageConnection
    public final InterProcessCoordinator d() {
        throw null;
    }
}
