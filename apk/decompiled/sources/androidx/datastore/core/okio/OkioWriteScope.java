package androidx.datastore.core.okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.core.WriteScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/datastore/core/okio/OkioWriteScope;", "T", "Landroidx/datastore/core/okio/OkioReadScope;", "Landroidx/datastore/core/WriteScope;", "datastore-core-okio"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OkioWriteScope<T> extends OkioReadScope<T> implements WriteScope<T> {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.WriteScope
    public final Object c(Object obj, ContinuationImpl continuationImpl) {
        OkioWriteScope$writeData$1 okioWriteScope$writeData$1;
        if (continuationImpl instanceof OkioWriteScope$writeData$1) {
            okioWriteScope$writeData$1 = (OkioWriteScope$writeData$1) continuationImpl;
            int i = okioWriteScope$writeData$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                okioWriteScope$writeData$1.k = i - Integer.MIN_VALUE;
            } else {
                okioWriteScope$writeData$1 = new OkioWriteScope$writeData$1(this, continuationImpl);
            }
        } else {
            okioWriteScope$writeData$1 = new OkioWriteScope$writeData$1(this, continuationImpl);
        }
        Object obj2 = okioWriteScope$writeData$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = okioWriteScope$writeData$1.k;
        if (i2 == 0) {
            ResultKt.b(obj2);
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            ResultKt.b(obj2);
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
