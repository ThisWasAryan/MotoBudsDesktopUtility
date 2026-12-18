package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/datastore/core/Data;", "T"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
@SourceDebugExtension
final class DataStoreImpl$InitDataStore$doRun$initData$1 extends SuspendLambda implements Function1<Continuation<? super Data<Object>>, Object> {
    public Object j;
    public Serializable k;
    public Object l;
    public Object m;
    public Iterator n;
    public int o;
    public int p;
    public final /* synthetic */ DataStoreImpl q;
    public final /* synthetic */ DataStoreImpl.InitDataStore r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$InitDataStore$doRun$initData$1(DataStoreImpl dataStoreImpl, DataStoreImpl.InitDataStore initDataStore, Continuation continuation) {
        super(1, continuation);
        this.q = dataStoreImpl;
        this.r = initDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new DataStoreImpl$InitDataStore$doRun$initData$1(this.q, this.r, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        return ((DataStoreImpl$InitDataStore$doRun$initData$1) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x009d->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws CorruptionException {
        Mutex mutexImpl;
        Ref.BooleanRef booleanRef;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Mutex mutex;
        Iterator it;
        Mutex mutex2;
        Ref.BooleanRef booleanRef2;
        Ref.ObjectRef objectRef3;
        DataStoreImpl$InitDataStore$doRun$initData$1$api$1 dataStoreImpl$InitDataStore$doRun$initData$1$api$1;
        Ref.ObjectRef objectRef4;
        Ref.BooleanRef booleanRef3;
        Function2 function2;
        Object obj2;
        int iHashCode;
        Object objB;
        Object obj3;
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = this.p;
        DataStoreImpl.InitDataStore initDataStore = this.r;
        DataStoreImpl dataStoreImpl = this.q;
        if (i2 == 0) {
            ResultKt.b(obj);
            mutexImpl = new MutexImpl();
            booleanRef = new Ref.BooleanRef();
            objectRef = new Ref.ObjectRef();
            this.j = mutexImpl;
            this.k = booleanRef;
            this.l = objectRef;
            this.m = objectRef;
            this.p = 1;
            obj = DataStoreImpl.f(dataStoreImpl, true, this);
            if (obj != coroutineSingletons) {
                objectRef2 = objectRef;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            objectRef = (Ref.ObjectRef) this.m;
            objectRef2 = (Ref.ObjectRef) this.l;
            booleanRef = (Ref.BooleanRef) this.k;
            mutexImpl = (Mutex) this.j;
            ResultKt.b(obj);
        } else {
            if (i2 == 2) {
                it = this.n;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1 = (DataStoreImpl$InitDataStore$doRun$initData$1$api$1) this.m;
                objectRef3 = (Ref.ObjectRef) this.l;
                booleanRef2 = (Ref.BooleanRef) this.k;
                mutex2 = (Mutex) this.j;
                ResultKt.b(obj);
                while (it.hasNext()) {
                    function2 = (Function2) it.next();
                    this.j = mutex2;
                    this.k = booleanRef2;
                    this.l = objectRef3;
                    this.m = dataStoreImpl$InitDataStore$doRun$initData$1$api$1;
                    this.n = it;
                    this.p = 2;
                    if (function2.invoke(dataStoreImpl$InitDataStore$doRun$initData$1$api$1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                objectRef2 = objectRef3;
                booleanRef = booleanRef2;
                mutex = mutex2;
                initDataStore.c = null;
                this.j = booleanRef;
                this.k = objectRef2;
                this.l = mutex;
                this.m = null;
                this.n = null;
                this.p = 3;
                if (mutex.a(this) != coroutineSingletons) {
                    objectRef4 = objectRef2;
                    booleanRef3 = booleanRef;
                    booleanRef3.f = true;
                    mutex.d(null);
                    obj2 = objectRef4.f;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterProcessCoordinator interProcessCoordinatorG = dataStoreImpl.g();
                    this.j = obj2;
                    this.k = null;
                    this.l = null;
                    this.o = iHashCode;
                    this.p = 4;
                    objB = interProcessCoordinatorG.b(this);
                    if (objB != coroutineSingletons) {
                        obj = objB;
                        obj3 = obj2;
                        i = iHashCode;
                    }
                }
                return coroutineSingletons;
            }
            if (i2 == 3) {
                mutex = (Mutex) this.l;
                objectRef4 = (Ref.ObjectRef) this.k;
                booleanRef3 = (Ref.BooleanRef) this.j;
                ResultKt.b(obj);
                try {
                    booleanRef3.f = true;
                    mutex.d(null);
                    obj2 = objectRef4.f;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterProcessCoordinator interProcessCoordinatorG2 = dataStoreImpl.g();
                    this.j = obj2;
                    this.k = null;
                    this.l = null;
                    this.o = iHashCode;
                    this.p = 4;
                    objB = interProcessCoordinatorG2.b(this);
                    if (objB != coroutineSingletons) {
                        obj = objB;
                        obj3 = obj2;
                        i = iHashCode;
                    }
                    return coroutineSingletons;
                } catch (Throwable th) {
                    mutex.d(null);
                    throw th;
                }
            }
            if (i2 != 4) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.o;
            obj3 = this.j;
            ResultKt.b(obj);
        }
        return new Data(i, ((Number) obj).intValue(), obj3);
        objectRef.f = ((Data) obj).b;
        DataStoreImpl$InitDataStore$doRun$initData$1$api$1 dataStoreImpl$InitDataStore$doRun$initData$1$api$2 = new DataStoreImpl$InitDataStore$doRun$initData$1$api$1(mutexImpl, booleanRef, objectRef2, dataStoreImpl);
        List list = initDataStore.c;
        if (list != null) {
            it = list.iterator();
            mutex2 = mutexImpl;
            booleanRef2 = booleanRef;
            objectRef3 = objectRef2;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1 = dataStoreImpl$InitDataStore$doRun$initData$1$api$2;
            while (it.hasNext()) {
                function2 = (Function2) it.next();
                this.j = mutex2;
                this.k = booleanRef2;
                this.l = objectRef3;
                this.m = dataStoreImpl$InitDataStore$doRun$initData$1$api$1;
                this.n = it;
                this.p = 2;
                if (function2.invoke(dataStoreImpl$InitDataStore$doRun$initData$1$api$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            objectRef2 = objectRef3;
            booleanRef = booleanRef2;
            mutex = mutex2;
        } else {
            mutex = mutexImpl;
        }
        initDataStore.c = null;
        this.j = booleanRef;
        this.k = objectRef2;
        this.l = mutex;
        this.m = null;
        this.n = null;
        this.p = 3;
        if (mutex.a(this) != coroutineSingletons) {
            objectRef4 = objectRef2;
            booleanRef3 = booleanRef;
            booleanRef3.f = true;
            mutex.d(null);
            obj2 = objectRef4.f;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            InterProcessCoordinator interProcessCoordinatorG3 = dataStoreImpl.g();
            this.j = obj2;
            this.k = null;
            this.l = null;
            this.o = iHashCode;
            this.p = 4;
            objB = interProcessCoordinatorG3.b(this);
            if (objB != coroutineSingletons) {
                obj = objB;
                obj3 = obj2;
                i = iHashCode;
                return new Data(i, ((Number) obj).intValue(), obj3);
            }
        }
        return coroutineSingletons;
    }
}
