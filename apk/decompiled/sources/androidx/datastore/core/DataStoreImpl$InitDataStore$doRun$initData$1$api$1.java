package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1", "Landroidx/datastore/core/InitializerApi;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DataStoreImpl$InitDataStore$doRun$initData$1$api$1 implements InitializerApi<Object> {
    public final /* synthetic */ Mutex a;
    public final /* synthetic */ Ref.BooleanRef b;
    public final /* synthetic */ Ref.ObjectRef c;
    public final /* synthetic */ DataStoreImpl d;

    public DataStoreImpl$InitDataStore$doRun$initData$1$api$1(Mutex mutex, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, DataStoreImpl dataStoreImpl) {
        this.a = mutex;
        this.b = booleanRef;
        this.c = objectRef;
        this.d = dataStoreImpl;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:35:0x00a8, B:37:0x00b0), top: B:52:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.InitializerApi
    public final Object a(Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1;
        Mutex mutex;
        Ref.BooleanRef booleanRef;
        Ref.ObjectRef objectRef;
        DataStoreImpl dataStoreImpl;
        Mutex mutex2;
        Mutex mutex3;
        Ref.ObjectRef objectRef2;
        Object obj;
        if (continuationImpl instanceof DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) {
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 = (DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) continuationImpl;
            int i = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.p = i - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 = new DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1(this, continuationImpl);
            }
        } else {
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 = new DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1(this, continuationImpl);
        }
        Object obj2 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.p;
        try {
            if (i2 == 0) {
                ResultKt.b(obj2);
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.i = function2;
                mutex = this.a;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.j = mutex;
                booleanRef = this.b;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.k = booleanRef;
                objectRef = this.c;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.l = objectRef;
                dataStoreImpl = this.d;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.m = dataStoreImpl;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.p = 1;
                if (mutex.a(dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.k;
                    objectRef2 = (Ref.ObjectRef) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.j;
                    mutex2 = (Mutex) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.i;
                    try {
                        ResultKt.b(obj2);
                        objectRef2.f = obj;
                        Object obj3 = objectRef2.f;
                        mutex2.d(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.d(null);
                        throw th;
                    }
                }
                dataStoreImpl = (DataStoreImpl) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.k;
                objectRef2 = (Ref.ObjectRef) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.j;
                mutex3 = (Mutex) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.i;
                try {
                    ResultKt.b(obj2);
                    if (!Intrinsics.a(obj2, objectRef2.f)) {
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.i = mutex3;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.j = objectRef2;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.k = obj2;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.p = 3;
                        if (dataStoreImpl.j(obj2, false, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) != coroutineSingletons) {
                            obj = obj2;
                            mutex2 = mutex3;
                            objectRef2.f = obj;
                        }
                        return coroutineSingletons;
                    }
                    mutex2 = mutex3;
                    Object obj4 = objectRef2.f;
                    mutex2.d(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2 = mutex3;
                    mutex2.d(null);
                    throw th;
                }
            }
            dataStoreImpl = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.m;
            Ref.ObjectRef objectRef3 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.l;
            booleanRef = (Ref.BooleanRef) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.k;
            Mutex mutex4 = (Mutex) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.j;
            Function2 function3 = (Function2) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.i;
            ResultKt.b(obj2);
            objectRef = objectRef3;
            function2 = function3;
            mutex = mutex4;
            if (booleanRef.f) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = objectRef.f;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.i = mutex;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.j = objectRef;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.k = dataStoreImpl;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.l = null;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.m = null;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.p = 2;
            Object objInvoke = function2.invoke(obj5, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1);
            if (objInvoke != coroutineSingletons) {
                mutex3 = mutex;
                obj2 = objInvoke;
                objectRef2 = objectRef;
                if (!Intrinsics.a(obj2, objectRef2.f)) {
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.i = mutex3;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.j = objectRef2;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.k = obj2;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.p = 3;
                    if (dataStoreImpl.j(obj2, false, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) != coroutineSingletons) {
                        obj = obj2;
                        mutex2 = mutex3;
                        objectRef2.f = obj;
                    }
                } else {
                    mutex2 = mutex3;
                }
                Object obj6 = objectRef2.f;
                mutex2.d(null);
                return obj6;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }
}
