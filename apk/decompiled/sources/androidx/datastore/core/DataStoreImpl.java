package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/datastore/core/DataStoreImpl;", "T", "Landroidx/datastore/core/DataStore;", "Companion", "InitDataStore", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DataStoreImpl<T> implements DataStore<T> {
    public final FileStorage a;
    public final CorruptionHandler b;
    public final CoroutineScope c;
    public int f;
    public Job g;
    public final InitDataStore i;
    public final SimpleActor l;
    public final Flow d = FlowKt.r(new DataStoreImpl$data$1(this, null));
    public final MutexImpl e = new MutexImpl();
    public final DataStoreInMemoryCache h = new DataStoreInMemoryCache();
    public final Lazy j = LazyKt.b(new Function0<StorageConnection<Object>>() { // from class: androidx.datastore.core.DataStoreImpl$storageConnectionDelegate$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws IOException {
            FileStorage fileStorage = this.g.a;
            File canonicalFile = ((File) fileStorage.b.invoke()).getCanonicalFile();
            synchronized (FileStorage.d) {
                String absolutePath = canonicalFile.getAbsolutePath();
                LinkedHashSet linkedHashSet = FileStorage.c;
                if (linkedHashSet.contains(absolutePath)) {
                    throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                }
                absolutePath.getClass();
                linkedHashSet.add(absolutePath);
            }
            return new FileStorageConnection(canonicalFile, (InterProcessCoordinator) fileStorage.a.i(canonicalFile), new FileStorage$createConnection$2(canonicalFile));
        }
    });
    public final Lazy k = LazyKt.b(new Function0<InterProcessCoordinator>() { // from class: androidx.datastore.core.DataStoreImpl$coordinator$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ((StorageConnection) this.g.j.getValue()).getB();
        }
    });

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/datastore/core/DataStoreImpl$Companion;", "", "", "BUG_MESSAGE", "Ljava/lang/String;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/datastore/core/DataStoreImpl$InitDataStore;", "Landroidx/datastore/core/RunOnce;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public final class InitDataStore extends RunOnce {
        public List c;

        public InitDataStore(List list) {
            this.c = CollectionsKt.k0(list);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
        
            if (r7 == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
        
            if (r7 == r1) goto L27;
         */
        @Override // androidx.datastore.core.RunOnce
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws androidx.datastore.core.CorruptionException {
            /*
                r6 = this;
                boolean r0 = r7 instanceof androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1
                if (r0 == 0) goto L13
                r0 = r7
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1 r0 = (androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1) r0
                int r1 = r0.l
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.l = r1
                goto L18
            L13:
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1 r0 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1
                r0.<init>(r6, r7)
            L18:
                java.lang.Object r7 = r0.j
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                int r2 = r0.l
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L3d
                if (r2 == r5) goto L35
                if (r2 != r4) goto L2f
                java.lang.Object r6 = r0.i
                androidx.datastore.core.DataStoreImpl$InitDataStore r6 = (androidx.datastore.core.DataStoreImpl.InitDataStore) r6
                kotlin.ResultKt.b(r7)
                goto L61
            L2f:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j.m(r6)
                return r3
            L35:
                java.lang.Object r6 = r0.i
                androidx.datastore.core.DataStoreImpl$InitDataStore r6 = (androidx.datastore.core.DataStoreImpl.InitDataStore) r6
                kotlin.ResultKt.b(r7)
                goto L70
            L3d:
                kotlin.ResultKt.b(r7)
                java.util.List r7 = r6.c
                androidx.datastore.core.DataStoreImpl r2 = androidx.datastore.core.DataStoreImpl.this
                if (r7 == 0) goto L64
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L4d
                goto L64
            L4d:
                androidx.datastore.core.InterProcessCoordinator r7 = r2.g()
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1 r5 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1
                r5.<init>(r2, r6, r3)
                r0.i = r6
                r0.l = r4
                java.lang.Object r7 = r7.c(r5, r0)
                if (r7 != r1) goto L61
                goto L6f
            L61:
                androidx.datastore.core.Data r7 = (androidx.datastore.core.Data) r7
                goto L72
            L64:
                r0.i = r6
                r0.l = r5
                r7 = 0
                java.lang.Object r7 = androidx.datastore.core.DataStoreImpl.f(r2, r7, r0)
                if (r7 != r1) goto L70
            L6f:
                return r1
            L70:
                androidx.datastore.core.Data r7 = (androidx.datastore.core.Data) r7
            L72:
                androidx.datastore.core.DataStoreImpl r6 = androidx.datastore.core.DataStoreImpl.this
                androidx.datastore.core.DataStoreInMemoryCache r6 = r6.h
                r6.b(r7)
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.InitDataStore.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
        }
    }

    public DataStoreImpl(FileStorage fileStorage, List list, CorruptionHandler corruptionHandler, CoroutineScope coroutineScope) {
        this.a = fileStorage;
        this.b = corruptionHandler;
        this.c = coroutineScope;
        this.i = new InitDataStore(list);
        this.l = new SimpleActor(coroutineScope, new DataStoreImpl$writeActor$1(this), new DataStoreImpl$writeActor$3(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(DataStoreImpl dataStoreImpl, ContinuationImpl continuationImpl) {
        DataStoreImpl$decrementCollector$1 dataStoreImpl$decrementCollector$1;
        MutexImpl mutexImpl;
        if (continuationImpl instanceof DataStoreImpl$decrementCollector$1) {
            dataStoreImpl$decrementCollector$1 = (DataStoreImpl$decrementCollector$1) continuationImpl;
            int i = dataStoreImpl$decrementCollector$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$decrementCollector$1.m = i - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$decrementCollector$1 = new DataStoreImpl$decrementCollector$1(dataStoreImpl, continuationImpl);
            }
        } else {
            dataStoreImpl$decrementCollector$1 = new DataStoreImpl$decrementCollector$1(dataStoreImpl, continuationImpl);
        }
        Object obj = dataStoreImpl$decrementCollector$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = dataStoreImpl$decrementCollector$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            mutexImpl = dataStoreImpl.e;
            dataStoreImpl$decrementCollector$1.i = dataStoreImpl;
            dataStoreImpl$decrementCollector$1.j = mutexImpl;
            dataStoreImpl$decrementCollector$1.m = 1;
            if (mutexImpl.a(dataStoreImpl$decrementCollector$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            MutexImpl mutexImpl2 = dataStoreImpl$decrementCollector$1.j;
            DataStoreImpl dataStoreImpl2 = dataStoreImpl$decrementCollector$1.i;
            ResultKt.b(obj);
            mutexImpl = mutexImpl2;
            dataStoreImpl = dataStoreImpl2;
        }
        try {
            int i3 = dataStoreImpl.f - 1;
            dataStoreImpl.f = i3;
            if (i3 == 0) {
                Job job = dataStoreImpl.g;
                if (job != null) {
                    ((JobSupport) job).i(null);
                }
                dataStoreImpl.g = null;
            }
            return Unit.a;
        } finally {
            mutexImpl.d(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b5, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.DataStoreImpl] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13, types: [kotlinx.coroutines.CompletableDeferred] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7, types: [androidx.datastore.core.DataStoreImpl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(androidx.datastore.core.DataStoreImpl r9, androidx.datastore.core.Message.Update r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.c(androidx.datastore.core.DataStoreImpl, androidx.datastore.core.Message$Update, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(DataStoreImpl dataStoreImpl, ContinuationImpl continuationImpl) {
        DataStoreImpl$incrementCollector$1 dataStoreImpl$incrementCollector$1;
        MutexImpl mutexImpl;
        if (continuationImpl instanceof DataStoreImpl$incrementCollector$1) {
            dataStoreImpl$incrementCollector$1 = (DataStoreImpl$incrementCollector$1) continuationImpl;
            int i = dataStoreImpl$incrementCollector$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$incrementCollector$1.m = i - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$incrementCollector$1 = new DataStoreImpl$incrementCollector$1(dataStoreImpl, continuationImpl);
            }
        } else {
            dataStoreImpl$incrementCollector$1 = new DataStoreImpl$incrementCollector$1(dataStoreImpl, continuationImpl);
        }
        Object obj = dataStoreImpl$incrementCollector$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = dataStoreImpl$incrementCollector$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            mutexImpl = dataStoreImpl.e;
            dataStoreImpl$incrementCollector$1.i = dataStoreImpl;
            dataStoreImpl$incrementCollector$1.j = mutexImpl;
            dataStoreImpl$incrementCollector$1.m = 1;
            if (mutexImpl.a(dataStoreImpl$incrementCollector$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            MutexImpl mutexImpl2 = dataStoreImpl$incrementCollector$1.j;
            DataStoreImpl dataStoreImpl2 = dataStoreImpl$incrementCollector$1.i;
            ResultKt.b(obj);
            mutexImpl = mutexImpl2;
            dataStoreImpl = dataStoreImpl2;
        }
        try {
            int i3 = dataStoreImpl.f + 1;
            dataStoreImpl.f = i3;
            if (i3 == 1) {
                dataStoreImpl.g = BuildersKt.c(dataStoreImpl.c, null, null, new DataStoreImpl$incrementCollector$2$1(dataStoreImpl, null), 3);
            }
            return Unit.a;
        } finally {
            mutexImpl.d(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(DataStoreImpl dataStoreImpl, boolean z, Continuation continuation) {
        DataStoreImpl$readDataAndUpdateCache$1 dataStoreImpl$readDataAndUpdateCache$1;
        DataStoreImpl dataStoreImpl2;
        State state;
        DataStoreImpl dataStoreImpl3;
        Pair pair;
        State state2;
        if (continuation instanceof DataStoreImpl$readDataAndUpdateCache$1) {
            dataStoreImpl$readDataAndUpdateCache$1 = (DataStoreImpl$readDataAndUpdateCache$1) continuation;
            int i = dataStoreImpl$readDataAndUpdateCache$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$readDataAndUpdateCache$1.n = i - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$readDataAndUpdateCache$1 = new DataStoreImpl$readDataAndUpdateCache$1(dataStoreImpl, continuation);
            }
        } else {
            dataStoreImpl$readDataAndUpdateCache$1 = new DataStoreImpl$readDataAndUpdateCache$1(dataStoreImpl, continuation);
        }
        Object objA = dataStoreImpl$readDataAndUpdateCache$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = dataStoreImpl$readDataAndUpdateCache$1.n;
        if (i2 == 0) {
            ResultKt.b(objA);
            State stateA = dataStoreImpl.h.a();
            if (stateA instanceof UnInitialized) {
                j.m("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                return null;
            }
            InterProcessCoordinator interProcessCoordinatorG = dataStoreImpl.g();
            dataStoreImpl$readDataAndUpdateCache$1.i = dataStoreImpl;
            dataStoreImpl$readDataAndUpdateCache$1.j = stateA;
            dataStoreImpl$readDataAndUpdateCache$1.k = z;
            dataStoreImpl$readDataAndUpdateCache$1.n = 1;
            Object objB = interProcessCoordinatorG.b(dataStoreImpl$readDataAndUpdateCache$1);
            if (objB != coroutineSingletons) {
                dataStoreImpl2 = dataStoreImpl;
                state = stateA;
                objA = objB;
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                dataStoreImpl3 = dataStoreImpl$readDataAndUpdateCache$1.i;
                ResultKt.b(objA);
                pair = (Pair) objA;
                state2 = (State) pair.f;
                if (((Boolean) pair.g).booleanValue()) {
                    dataStoreImpl3.h.b(state2);
                }
                return state2;
            }
            if (i2 != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dataStoreImpl3 = dataStoreImpl$readDataAndUpdateCache$1.i;
            ResultKt.b(objA);
            pair = (Pair) objA;
            state2 = (State) pair.f;
            if (((Boolean) pair.g).booleanValue()) {
                dataStoreImpl3.h.b(state2);
            }
            return state2;
        }
        z = dataStoreImpl$readDataAndUpdateCache$1.k;
        state = dataStoreImpl$readDataAndUpdateCache$1.j;
        dataStoreImpl2 = dataStoreImpl$readDataAndUpdateCache$1.i;
        ResultKt.b(objA);
        int iIntValue = ((Number) objA).intValue();
        boolean z2 = state instanceof Data;
        int i3 = z2 ? state.a : -1;
        if (z2 && iIntValue == i3) {
            return state;
        }
        if (z) {
            InterProcessCoordinator interProcessCoordinatorG2 = dataStoreImpl2.g();
            DataStoreImpl$readDataAndUpdateCache$3 dataStoreImpl$readDataAndUpdateCache$3 = new DataStoreImpl$readDataAndUpdateCache$3(dataStoreImpl2, null);
            dataStoreImpl$readDataAndUpdateCache$1.i = dataStoreImpl2;
            dataStoreImpl$readDataAndUpdateCache$1.j = null;
            dataStoreImpl$readDataAndUpdateCache$1.n = 2;
            objA = interProcessCoordinatorG2.c(dataStoreImpl$readDataAndUpdateCache$3, dataStoreImpl$readDataAndUpdateCache$1);
            if (objA != coroutineSingletons) {
                dataStoreImpl3 = dataStoreImpl2;
                pair = (Pair) objA;
                state2 = (State) pair.f;
                if (((Boolean) pair.g).booleanValue()) {
                    dataStoreImpl3.h.b(state2);
                }
                return state2;
            }
        } else {
            InterProcessCoordinator interProcessCoordinatorG3 = dataStoreImpl2.g();
            DataStoreImpl$readDataAndUpdateCache$4 dataStoreImpl$readDataAndUpdateCache$4 = new DataStoreImpl$readDataAndUpdateCache$4(dataStoreImpl2, i3, null);
            dataStoreImpl$readDataAndUpdateCache$1.i = dataStoreImpl2;
            dataStoreImpl$readDataAndUpdateCache$1.j = null;
            dataStoreImpl$readDataAndUpdateCache$1.n = 3;
            objA = interProcessCoordinatorG3.a(dataStoreImpl$readDataAndUpdateCache$4, dataStoreImpl$readDataAndUpdateCache$1);
            if (objA != coroutineSingletons) {
                dataStoreImpl3 = dataStoreImpl2;
                pair = (Pair) objA;
                state2 = (State) pair.f;
                if (((Boolean) pair.g).booleanValue()) {
                    dataStoreImpl3.h.b(state2);
                }
                return state2;
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009d A[Catch: CorruptionException -> 0x005d, TryCatch #0 {CorruptionException -> 0x005d, blocks: (B:19:0x0058, B:54:0x00fc, B:24:0x0066, B:51:0x00de, B:32:0x0083, B:40:0x009d, B:42:0x00a3, B:36:0x008c, B:48:0x00cb), top: B:78:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139 A[Catch: all -> 0x0165, TryCatch #2 {all -> 0x0165, blocks: (B:61:0x0127, B:63:0x0139, B:64:0x0141), top: B:81:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0141 A[Catch: all -> 0x0165, TRY_LEAVE, TryCatch #2 {all -> 0x0165, blocks: (B:61:0x0127, B:63:0x0139, B:64:0x0141), top: B:81:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX WARN: Code duplicated, block: B:70:0x0159  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(DataStoreImpl dataStoreImpl, boolean z, ContinuationImpl continuationImpl) throws CorruptionException {
        DataStoreImpl$readDataOrHandleCorruption$1 dataStoreImpl$readDataOrHandleCorruption$1;
        Ref.ObjectRef objectRef;
        CorruptionException corruptionException;
        DataStoreImpl dataStoreImpl2;
        boolean z2;
        Ref.ObjectRef objectRef2;
        Ref.IntRef intRef;
        CorruptionException corruptionException2;
        DataStoreImpl$readDataOrHandleCorruption$3 dataStoreImpl$readDataOrHandleCorruption$3;
        Object objC;
        Ref.IntRef intRef2;
        Ref.ObjectRef objectRef3;
        int iHashCode;
        Object objB;
        DataStoreImpl dataStoreImpl3;
        int i;
        Object obj;
        if (continuationImpl instanceof DataStoreImpl$readDataOrHandleCorruption$1) {
            dataStoreImpl$readDataOrHandleCorruption$1 = (DataStoreImpl$readDataOrHandleCorruption$1) continuationImpl;
            int i2 = dataStoreImpl$readDataOrHandleCorruption$1.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$readDataOrHandleCorruption$1.q = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$readDataOrHandleCorruption$1 = new DataStoreImpl$readDataOrHandleCorruption$1(dataStoreImpl, continuationImpl);
            }
        } else {
            dataStoreImpl$readDataOrHandleCorruption$1 = new DataStoreImpl$readDataOrHandleCorruption$1(dataStoreImpl, continuationImpl);
        }
        Object objB2 = dataStoreImpl$readDataOrHandleCorruption$1.o;
        Object data = CoroutineSingletons.f;
        try {
            switch (dataStoreImpl$readDataOrHandleCorruption$1.q) {
                case 0:
                    ResultKt.b(objB2);
                    if (z) {
                        dataStoreImpl$readDataOrHandleCorruption$1.i = dataStoreImpl;
                        dataStoreImpl$readDataOrHandleCorruption$1.m = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.q = 1;
                        objB2 = dataStoreImpl.i(dataStoreImpl$readDataOrHandleCorruption$1);
                        if (objB2 != data) {
                            if (objB2 != null) {
                                iHashCode = objB2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            InterProcessCoordinator interProcessCoordinatorG = dataStoreImpl.g();
                            dataStoreImpl$readDataOrHandleCorruption$1.i = dataStoreImpl;
                            dataStoreImpl$readDataOrHandleCorruption$1.j = objB2;
                            dataStoreImpl$readDataOrHandleCorruption$1.m = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.n = iHashCode;
                            dataStoreImpl$readDataOrHandleCorruption$1.q = 2;
                            objB = interProcessCoordinatorG.b(dataStoreImpl$readDataOrHandleCorruption$1);
                            if (objB != data) {
                                dataStoreImpl3 = dataStoreImpl;
                                i = iHashCode;
                                obj = objB2;
                                objB2 = objB;
                                return new Data(i, ((Number) objB2).intValue(), obj);
                            }
                        }
                    } else {
                        InterProcessCoordinator interProcessCoordinatorG2 = dataStoreImpl.g();
                        dataStoreImpl$readDataOrHandleCorruption$1.i = dataStoreImpl;
                        dataStoreImpl$readDataOrHandleCorruption$1.m = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.q = 3;
                        objB2 = interProcessCoordinatorG2.b(dataStoreImpl$readDataOrHandleCorruption$1);
                        if (objB2 != data) {
                            int iIntValue = ((Number) objB2).intValue();
                            InterProcessCoordinator interProcessCoordinatorG3 = dataStoreImpl.g();
                            DataStoreImpl$readDataOrHandleCorruption$2 dataStoreImpl$readDataOrHandleCorruption$2 = new DataStoreImpl$readDataOrHandleCorruption$2(dataStoreImpl, iIntValue, null);
                            dataStoreImpl$readDataOrHandleCorruption$1.i = dataStoreImpl;
                            dataStoreImpl$readDataOrHandleCorruption$1.m = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.q = 4;
                            objB2 = interProcessCoordinatorG3.a(dataStoreImpl$readDataOrHandleCorruption$2, dataStoreImpl$readDataOrHandleCorruption$1);
                            if (objB2 == data) {
                            }
                            return (Data) objB2;
                        }
                    }
                    return data;
                case 1:
                    z = dataStoreImpl$readDataOrHandleCorruption$1.m;
                    dataStoreImpl = (DataStoreImpl) dataStoreImpl$readDataOrHandleCorruption$1.i;
                    ResultKt.b(objB2);
                    if (objB2 != null) {
                        iHashCode = objB2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterProcessCoordinator interProcessCoordinatorG4 = dataStoreImpl.g();
                    dataStoreImpl$readDataOrHandleCorruption$1.i = dataStoreImpl;
                    dataStoreImpl$readDataOrHandleCorruption$1.j = objB2;
                    dataStoreImpl$readDataOrHandleCorruption$1.m = z;
                    dataStoreImpl$readDataOrHandleCorruption$1.n = iHashCode;
                    dataStoreImpl$readDataOrHandleCorruption$1.q = 2;
                    objB = interProcessCoordinatorG4.b(dataStoreImpl$readDataOrHandleCorruption$1);
                    if (objB != data) {
                        dataStoreImpl3 = dataStoreImpl;
                        i = iHashCode;
                        obj = objB2;
                        objB2 = objB;
                        return new Data(i, ((Number) objB2).intValue(), obj);
                    }
                    return data;
                case 2:
                    i = dataStoreImpl$readDataOrHandleCorruption$1.n;
                    z = dataStoreImpl$readDataOrHandleCorruption$1.m;
                    obj = dataStoreImpl$readDataOrHandleCorruption$1.j;
                    dataStoreImpl3 = (DataStoreImpl) dataStoreImpl$readDataOrHandleCorruption$1.i;
                    try {
                        ResultKt.b(objB2);
                        return new Data(i, ((Number) objB2).intValue(), obj);
                    } catch (CorruptionException e) {
                        e = e;
                        dataStoreImpl = dataStoreImpl3;
                        objectRef = new Ref.ObjectRef();
                        CorruptionHandler corruptionHandler = dataStoreImpl.b;
                        dataStoreImpl$readDataOrHandleCorruption$1.i = dataStoreImpl;
                        dataStoreImpl$readDataOrHandleCorruption$1.j = e;
                        dataStoreImpl$readDataOrHandleCorruption$1.k = objectRef;
                        dataStoreImpl$readDataOrHandleCorruption$1.l = objectRef;
                        dataStoreImpl$readDataOrHandleCorruption$1.m = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.q = 5;
                        Object objA = corruptionHandler.a(e);
                        if (objA != data) {
                            corruptionException = e;
                            objB2 = objA;
                            dataStoreImpl2 = dataStoreImpl;
                            z2 = z;
                            objectRef2 = objectRef;
                            objectRef2.f = objB2;
                            intRef = new Ref.IntRef();
                            try {
                                dataStoreImpl$readDataOrHandleCorruption$3 = new DataStoreImpl$readDataOrHandleCorruption$3(objectRef, dataStoreImpl2, intRef, null);
                                dataStoreImpl$readDataOrHandleCorruption$1.i = corruptionException;
                                dataStoreImpl$readDataOrHandleCorruption$1.j = objectRef;
                                dataStoreImpl$readDataOrHandleCorruption$1.k = intRef;
                                dataStoreImpl$readDataOrHandleCorruption$1.l = null;
                                dataStoreImpl$readDataOrHandleCorruption$1.q = 6;
                                if (z2) {
                                    dataStoreImpl2.getClass();
                                    objC = dataStoreImpl$readDataOrHandleCorruption$3.i(dataStoreImpl$readDataOrHandleCorruption$1);
                                } else {
                                    objC = dataStoreImpl2.g().c(new DataStoreImpl$doWithWriteFileLock$3(null, dataStoreImpl$readDataOrHandleCorruption$3), dataStoreImpl$readDataOrHandleCorruption$1);
                                }
                                if (objC != data) {
                                    intRef2 = intRef;
                                    objectRef3 = objectRef;
                                    Object obj2 = objectRef3.f;
                                    data = new Data(obj2 != null ? obj2.hashCode() : 0, intRef2.f, obj2);
                                }
                            } catch (Throwable th) {
                                th = th;
                                corruptionException2 = corruptionException;
                                ExceptionsKt.a(corruptionException2, th);
                                throw corruptionException2;
                            }
                        }
                        return data;
                    }
                case 3:
                    z = dataStoreImpl$readDataOrHandleCorruption$1.m;
                    dataStoreImpl = (DataStoreImpl) dataStoreImpl$readDataOrHandleCorruption$1.i;
                    ResultKt.b(objB2);
                    int iIntValue2 = ((Number) objB2).intValue();
                    InterProcessCoordinator interProcessCoordinatorG5 = dataStoreImpl.g();
                    DataStoreImpl$readDataOrHandleCorruption$2 dataStoreImpl$readDataOrHandleCorruption$4 = new DataStoreImpl$readDataOrHandleCorruption$2(dataStoreImpl, iIntValue2, null);
                    dataStoreImpl$readDataOrHandleCorruption$1.i = dataStoreImpl;
                    dataStoreImpl$readDataOrHandleCorruption$1.m = z;
                    dataStoreImpl$readDataOrHandleCorruption$1.q = 4;
                    objB2 = interProcessCoordinatorG5.a(dataStoreImpl$readDataOrHandleCorruption$4, dataStoreImpl$readDataOrHandleCorruption$1);
                    if (objB2 == data) {
                        return data;
                    }
                    return (Data) objB2;
                case 4:
                    boolean z3 = dataStoreImpl$readDataOrHandleCorruption$1.m;
                    ResultKt.b(objB2);
                    return (Data) objB2;
                case 5:
                    z2 = dataStoreImpl$readDataOrHandleCorruption$1.m;
                    objectRef2 = dataStoreImpl$readDataOrHandleCorruption$1.l;
                    objectRef = (Ref.ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.k;
                    corruptionException = (CorruptionException) dataStoreImpl$readDataOrHandleCorruption$1.j;
                    dataStoreImpl2 = (DataStoreImpl) dataStoreImpl$readDataOrHandleCorruption$1.i;
                    ResultKt.b(objB2);
                    objectRef2.f = objB2;
                    intRef = new Ref.IntRef();
                    dataStoreImpl$readDataOrHandleCorruption$3 = new DataStoreImpl$readDataOrHandleCorruption$3(objectRef, dataStoreImpl2, intRef, null);
                    dataStoreImpl$readDataOrHandleCorruption$1.i = corruptionException;
                    dataStoreImpl$readDataOrHandleCorruption$1.j = objectRef;
                    dataStoreImpl$readDataOrHandleCorruption$1.k = intRef;
                    dataStoreImpl$readDataOrHandleCorruption$1.l = null;
                    dataStoreImpl$readDataOrHandleCorruption$1.q = 6;
                    if (z2) {
                        dataStoreImpl2.getClass();
                        objC = dataStoreImpl$readDataOrHandleCorruption$3.i(dataStoreImpl$readDataOrHandleCorruption$1);
                    } else {
                        objC = dataStoreImpl2.g().c(new DataStoreImpl$doWithWriteFileLock$3(null, dataStoreImpl$readDataOrHandleCorruption$3), dataStoreImpl$readDataOrHandleCorruption$1);
                    }
                    if (objC != data) {
                        intRef2 = intRef;
                        objectRef3 = objectRef;
                        Object obj3 = objectRef3.f;
                        data = new Data(obj3 != null ? obj3.hashCode() : 0, intRef2.f, obj3);
                    }
                    return data;
                case 6:
                    intRef2 = (Ref.IntRef) dataStoreImpl$readDataOrHandleCorruption$1.k;
                    objectRef3 = (Ref.ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.j;
                    corruptionException2 = (CorruptionException) dataStoreImpl$readDataOrHandleCorruption$1.i;
                    try {
                        ResultKt.b(objB2);
                        Object obj4 = objectRef3.f;
                        data = new Data(obj4 != null ? obj4.hashCode() : 0, intRef2.f, obj4);
                        return data;
                    } catch (Throwable th2) {
                        th = th2;
                        ExceptionsKt.a(corruptionException2, th);
                        throw corruptionException2;
                    }
                default:
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CorruptionException e2) {
            e = e2;
        }
    }

    @Override // androidx.datastore.core.DataStore
    public final Object a(Function2 function2, Continuation continuation) {
        UpdatingDataContextElement updatingDataContextElement = (UpdatingDataContextElement) continuation.getJ().F(UpdatingDataContextElement.Companion.Key.f);
        if (updatingDataContextElement != null) {
            updatingDataContextElement.b(this);
        }
        return BuildersKt.f(new UpdatingDataContextElement(updatingDataContextElement, this), new DataStoreImpl$updateData$2(this, function2, null), continuation);
    }

    public final InterProcessCoordinator g() {
        return (InterProcessCoordinator) this.k.getValue();
    }

    @Override // androidx.datastore.core.DataStore
    /* JADX INFO: renamed from: getData, reason: from getter */
    public final Flow getD() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r2.b(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 r0 = (androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 r0 = new androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            int r6 = r0.j
            androidx.datastore.core.DataStoreImpl r0 = r0.i
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L64
        L2e:
            r7 = move-exception
            goto L6c
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            r6 = 0
            return r6
        L37:
            androidx.datastore.core.DataStoreImpl r6 = r0.i
            kotlin.ResultKt.b(r7)
            goto L4f
        L3d:
            kotlin.ResultKt.b(r7)
            androidx.datastore.core.InterProcessCoordinator r7 = r6.g()
            r0.i = r6
            r0.m = r4
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L4f
            goto L63
        L4f:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            androidx.datastore.core.DataStoreImpl$InitDataStore r2 = r6.i     // Catch: java.lang.Throwable -> L67
            r0.i = r6     // Catch: java.lang.Throwable -> L67
            r0.j = r7     // Catch: java.lang.Throwable -> L67
            r0.m = r3     // Catch: java.lang.Throwable -> L67
            java.lang.Object r6 = r2.b(r0)     // Catch: java.lang.Throwable -> L67
            if (r6 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L67:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L6c:
            androidx.datastore.core.DataStoreInMemoryCache r0 = r0.h
            androidx.datastore.core.ReadException r1 = new androidx.datastore.core.ReadException
            r1.<init>(r7, r6)
            r0.b(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.h(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object i(ContinuationImpl continuationImpl) {
        return ((StorageConnection) this.j.getValue()).a(new StorageConnectionKt$readData$2(3, null), continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Object obj, boolean z, ContinuationImpl continuationImpl) {
        DataStoreImpl$writeData$1 dataStoreImpl$writeData$1;
        Ref.IntRef intRef;
        if (continuationImpl instanceof DataStoreImpl$writeData$1) {
            dataStoreImpl$writeData$1 = (DataStoreImpl$writeData$1) continuationImpl;
            int i = dataStoreImpl$writeData$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$writeData$1.l = i - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$writeData$1 = new DataStoreImpl$writeData$1(this, continuationImpl);
            }
        } else {
            dataStoreImpl$writeData$1 = new DataStoreImpl$writeData$1(this, continuationImpl);
        }
        Object obj2 = dataStoreImpl$writeData$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = dataStoreImpl$writeData$1.l;
        if (i2 == 0) {
            ResultKt.b(obj2);
            Ref.IntRef intRef2 = new Ref.IntRef();
            StorageConnection storageConnection = (StorageConnection) this.j.getValue();
            DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(intRef2, this, obj, z, null);
            dataStoreImpl$writeData$1.i = intRef2;
            dataStoreImpl$writeData$1.l = 1;
            if (storageConnection.b(dataStoreImpl$writeData$2, dataStoreImpl$writeData$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            intRef = intRef2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            intRef = dataStoreImpl$writeData$1.i;
            ResultKt.b(obj2);
        }
        return new Integer(intRef.f);
    }
}
