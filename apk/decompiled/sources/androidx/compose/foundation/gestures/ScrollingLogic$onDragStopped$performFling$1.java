package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.unit.Velocity;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", "velocity"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", f = "Scrollable.kt", l = {804, 807, 810}, m = "invokeSuspend")
final class ScrollingLogic$onDragStopped$performFling$1 extends SuspendLambda implements Function2<Velocity, Continuation<? super Velocity>, Object> {
    public long j;
    public int k;
    public /* synthetic */ long l;
    public final /* synthetic */ ScrollingLogic m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$onDragStopped$performFling$1(ScrollingLogic scrollingLogic, Continuation continuation) {
        super(2, continuation);
        this.m = scrollingLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this.m, continuation);
        scrollingLogic$onDragStopped$performFling$1.l = ((Velocity) obj).a;
        return scrollingLogic$onDragStopped$performFling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScrollingLogic$onDragStopped$performFling$1) create(new Velocity(((Velocity) obj).a), (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        ScrollingLogic scrollingLogic = this.m;
        if (i == 0) {
            ResultKt.b(obj);
            j = this.l;
            NestedScrollDispatcher nestedScrollDispatcher = scrollingLogic.f;
            this.l = j;
            this.k = 1;
            obj = nestedScrollDispatcher.b(j, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            j = this.l;
            ResultKt.b(obj);
        } else {
            if (i == 2) {
                j2 = this.j;
                j = this.l;
                ResultKt.b(obj);
                j3 = ((Velocity) obj).a;
                NestedScrollDispatcher nestedScrollDispatcher2 = scrollingLogic.f;
                long jD = Velocity.d(j2, j3);
                this.l = j;
                this.j = j3;
                this.k = 3;
                obj = nestedScrollDispatcher2.a(jD, j3, this);
                if (obj != coroutineSingletons) {
                    j4 = j;
                    j5 = j3;
                }
                return coroutineSingletons;
            }
            if (i != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j5 = this.j;
            j4 = this.l;
            ResultKt.b(obj);
        }
        return new Velocity(Velocity.d(j4, Velocity.d(j5, ((Velocity) obj).a)));
        long jD2 = Velocity.d(j, ((Velocity) obj).a);
        this.l = j;
        this.j = jD2;
        this.k = 2;
        obj = scrollingLogic.b(jD2, this);
        if (obj != coroutineSingletons) {
            j2 = jD2;
            j3 = ((Velocity) obj).a;
            NestedScrollDispatcher nestedScrollDispatcher3 = scrollingLogic.f;
            long jD3 = Velocity.d(j2, j3);
            this.l = j;
            this.j = j3;
            this.k = 3;
            obj = nestedScrollDispatcher3.a(jD3, j3, this);
            if (obj != coroutineSingletons) {
                j4 = j;
                j5 = j3;
                return new Velocity(Velocity.d(j4, Velocity.d(j5, ((Velocity) obj).a)));
            }
        }
        return coroutineSingletons;
    }
}
