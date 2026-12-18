package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteChannel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", l = {153}, m = "writeCacheUnsafe", v = 1)
final class FileCacheStorage$writeCacheUnsafe$1 extends ContinuationImpl {
    public ByteChannel i;
    public /* synthetic */ Object j;
    public final /* synthetic */ FileCacheStorage k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$writeCacheUnsafe$1(FileCacheStorage fileCacheStorage, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = fileCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return FileCacheStorage.h(this.k, null, null, this);
    }
}
