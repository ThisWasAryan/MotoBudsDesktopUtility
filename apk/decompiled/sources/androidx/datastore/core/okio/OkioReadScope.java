package androidx.datastore.core.okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.core.ReadScope;
import defpackage.j;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/datastore/core/okio/OkioReadScope;", "T", "Landroidx/datastore/core/ReadScope;", "datastore-core-okio"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class OkioReadScope<T> implements ReadScope<T> {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object f(OkioReadScope okioReadScope, ContinuationImpl continuationImpl) throws Throwable {
        OkioReadScope$readData$1 okioReadScope$readData$1;
        Object obj;
        if (continuationImpl instanceof OkioReadScope$readData$1) {
            okioReadScope$readData$1 = (OkioReadScope$readData$1) continuationImpl;
            int i = okioReadScope$readData$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                okioReadScope$readData$1.k = i - Integer.MIN_VALUE;
            } else {
                okioReadScope$readData$1 = new OkioReadScope$readData$1(okioReadScope, continuationImpl);
            }
        } else {
            okioReadScope$readData$1 = new OkioReadScope$readData$1(okioReadScope, continuationImpl);
        }
        Object obj2 = okioReadScope$readData$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = okioReadScope$readData$1.k;
        Throwable th = null;
        if (i2 == 0) {
            ResultKt.b(obj2);
            throw null;
        }
        if (i2 == 1) {
            try {
                ResultKt.b(obj2);
                obj = obj2;
                th = null;
            } catch (Throwable th2) {
                th = th2;
                obj = null;
            }
            try {
                if (th != null) {
                    throw th;
                }
                obj.getClass();
                return obj;
            } catch (FileNotFoundException unused) {
                throw null;
            }
        }
        if (i2 != 2) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        try {
            ResultKt.b(obj2);
        } catch (Throwable th3) {
            th = th3;
            obj2 = null;
        }
        if (th != null) {
            throw th;
        }
        obj2.getClass();
        return obj2;
    }

    @Override // androidx.datastore.core.Closeable
    public final void close() {
        throw null;
    }

    @Override // androidx.datastore.core.ReadScope
    public final Object e(Continuation continuation) {
        return f(this, (ContinuationImpl) continuation);
    }
}
