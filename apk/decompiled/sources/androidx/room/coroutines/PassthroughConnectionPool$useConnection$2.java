package androidx.room.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.room.coroutines.PassthroughConnectionPool$useConnection$2", f = "PassthroughConnectionPool.kt", l = {59}, m = "invokeSuspend")
final class PassthroughConnectionPool$useConnection$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public int j;
    public final /* synthetic */ Function2 k;
    public final /* synthetic */ PassthroughConnection l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PassthroughConnectionPool$useConnection$2(Function2 function2, PassthroughConnection passthroughConnection, Continuation continuation) {
        super(2, continuation);
        this.k = function2;
        this.l = passthroughConnection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PassthroughConnectionPool$useConnection$2(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PassthroughConnectionPool$useConnection$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            this.j = 1;
            Object objInvoke = this.k.invoke(this.l, this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }
        if (i == 1) {
            ResultKt.b(obj);
            return obj;
        }
        j.m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
