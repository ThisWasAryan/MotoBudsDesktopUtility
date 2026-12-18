package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Landroidx/datastore/core/State;", "T", "", "locked"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {306, 309}, m = "invokeSuspend")
final class DataStoreImpl$readDataAndUpdateCache$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Pair<? extends State<Object>, ? extends Boolean>>, Object> {
    public Throwable j;
    public int k;
    public /* synthetic */ boolean l;
    public final /* synthetic */ DataStoreImpl m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataAndUpdateCache$4(DataStoreImpl dataStoreImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.m = dataStoreImpl;
        this.n = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DataStoreImpl$readDataAndUpdateCache$4 dataStoreImpl$readDataAndUpdateCache$4 = new DataStoreImpl$readDataAndUpdateCache$4(this.m, this.n, continuation);
        dataStoreImpl$readDataAndUpdateCache$4.l = ((Boolean) obj).booleanValue();
        return dataStoreImpl$readDataAndUpdateCache$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((DataStoreImpl$readDataAndUpdateCache$4) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        Throwable th;
        boolean z;
        State readException;
        ?? r1;
        ?? r2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ?? r3 = this.k;
        DataStoreImpl dataStoreImpl = this.m;
        try {
            if (r3 == 0) {
                ResultKt.b(obj);
                boolean z2 = this.l;
                this.l = z2;
                this.k = 1;
                obj = DataStoreImpl.f(dataStoreImpl, z2, this);
                r3 = z2;
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (r3 != 1) {
                    if (r3 != 2) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = this.l;
                    th = this.j;
                    ResultKt.b(obj);
                    iIntValue = ((Number) obj).intValue();
                    r2 = z;
                    readException = new ReadException(th, iIntValue);
                    r1 = r2;
                    return new Pair(readException, Boolean.valueOf((boolean) r1));
                }
                boolean z3 = this.l;
                ResultKt.b(obj);
                r3 = z3;
            }
            readException = (State) obj;
            r1 = r3;
        } catch (Throwable th2) {
            if (r3 != 0) {
                InterProcessCoordinator interProcessCoordinatorG = dataStoreImpl.g();
                this.j = th2;
                this.l = r3;
                this.k = 2;
                Object objB = interProcessCoordinatorG.b(this);
                if (objB != coroutineSingletons) {
                    obj = objB;
                    th = th2;
                    z = r3 == true ? 1 : 0;
                }
                return coroutineSingletons;
            }
            iIntValue = this.n;
            th = th2;
            r2 = r3;
        }
        return new Pair(readException, Boolean.valueOf((boolean) r1));
    }
}
