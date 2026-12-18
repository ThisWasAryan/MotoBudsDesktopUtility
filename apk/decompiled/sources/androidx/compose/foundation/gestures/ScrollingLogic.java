package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.unit.Velocity;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollingLogic;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ScrollingLogic {
    public ScrollableState a;
    public Orientation b;
    public OverscrollEffect c;
    public boolean d;
    public FlingBehavior e;
    public NestedScrollDispatcher f;
    public final ParcelableSnapshotMutableState g = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);

    public ScrollingLogic(ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, FlingBehavior flingBehavior, NestedScrollDispatcher nestedScrollDispatcher) {
        this.a = scrollableState;
        this.b = orientation;
        this.c = overscrollEffect;
        this.d = z;
        this.e = flingBehavior;
        this.f = nestedScrollDispatcher;
    }

    public final long a(final ScrollScope scrollScope, long j, final int i) {
        Function1<Offset, Offset> function1 = new Function1<Offset, Offset>() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$dispatchScroll$performScroll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                long j2 = ((Offset) obj).a;
                ScrollingLogic scrollingLogic = this.g;
                NestedScrollNode nestedScrollNodeD = scrollingLogic.f.d();
                long jA0 = nestedScrollNodeD != null ? nestedScrollNodeD.A0(j2, i) : Offset.b;
                long jF = Offset.f(j2, jA0);
                Orientation orientation = scrollingLogic.b;
                Orientation orientation2 = Orientation.g;
                long jA = Offset.a(jF, orientation == orientation2 ? 1 : 2);
                if (scrollingLogic.d) {
                    jA = Offset.h(-1.0f, jA);
                }
                long jD = scrollingLogic.d(scrollScope.a(scrollingLogic.b == orientation2 ? Offset.d(jA) : Offset.e(jA)));
                if (scrollingLogic.d) {
                    jD = Offset.h(-1.0f, jD);
                }
                long j3 = jD;
                long jF2 = Offset.f(jF, j3);
                NestedScrollNode nestedScrollNodeD2 = scrollingLogic.f.d();
                return new Offset(Offset.g(Offset.g(jA0, j3), nestedScrollNodeD2 != null ? nestedScrollNodeD2.X(j3, i, jF2) : Offset.b));
            }
        };
        OverscrollEffect overscrollEffect = this.c;
        if (i == 4) {
            return ((Offset) function1.i(new Offset(j))).a;
        }
        return (overscrollEffect == null || !(this.a.a() || this.a.c())) ? ((Offset) function1.i(new Offset(j))).a : overscrollEffect.b(j, i, function1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, ContinuationImpl continuationImpl) {
        ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$1;
        Ref.LongRef longRef;
        if (continuationImpl instanceof ScrollingLogic$doFlingAnimation$1) {
            scrollingLogic$doFlingAnimation$1 = (ScrollingLogic$doFlingAnimation$1) continuationImpl;
            int i = scrollingLogic$doFlingAnimation$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                scrollingLogic$doFlingAnimation$1.l = i - Integer.MIN_VALUE;
            } else {
                scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuationImpl);
            }
        } else {
            scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuationImpl);
        }
        Object obj = scrollingLogic$doFlingAnimation$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = scrollingLogic$doFlingAnimation$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.f = j;
            ScrollableState scrollableState = this.a;
            ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this, longRef2, j, null);
            scrollingLogic$doFlingAnimation$1.i = longRef2;
            scrollingLogic$doFlingAnimation$1.l = 1;
            if (scrollableState.d(MutatePriority.f, scrollingLogic$doFlingAnimation$2, scrollingLogic$doFlingAnimation$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            longRef = longRef2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            longRef = scrollingLogic$doFlingAnimation$1.i;
            ResultKt.b(obj);
        }
        return new Velocity(longRef.f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (r2.c(r8, r10, r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (r10.invoke(r2, r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r8, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L36
            if (r2 == r5) goto L2e
            if (r2 != r4) goto L28
            goto L2e
        L28:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r3
        L2e:
            java.lang.Object r7 = r0.i
            androidx.compose.foundation.gestures.ScrollingLogic r7 = (androidx.compose.foundation.gestures.ScrollingLogic) r7
            kotlin.ResultKt.b(r10)
            goto L84
        L36:
            kotlin.ResultKt.b(r10)
            androidx.compose.runtime.ParcelableSnapshotMutableState r10 = r7.g
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r10.setValue(r2)
            androidx.compose.foundation.gestures.Orientation r10 = r7.b
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.g
            r6 = 0
            if (r10 != r2) goto L4c
            long r8 = androidx.compose.ui.unit.Velocity.a(r6, r6, r5, r8)
            goto L50
        L4c:
            long r8 = androidx.compose.ui.unit.Velocity.a(r6, r6, r4, r8)
        L50:
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 r10 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1
            r10.<init>(r7, r3)
            androidx.compose.foundation.OverscrollEffect r2 = r7.c
            if (r2 == 0) goto L74
            androidx.compose.foundation.gestures.ScrollableState r3 = r7.a
            boolean r3 = r3.a()
            if (r3 != 0) goto L69
            androidx.compose.foundation.gestures.ScrollableState r3 = r7.a
            boolean r3 = r3.c()
            if (r3 == 0) goto L74
        L69:
            r0.i = r7
            r0.l = r5
            java.lang.Object r8 = r2.c(r8, r10, r0)
            if (r8 != r1) goto L84
            goto L83
        L74:
            androidx.compose.ui.unit.Velocity r2 = new androidx.compose.ui.unit.Velocity
            r2.<init>(r8)
            r0.i = r7
            r0.l = r4
            java.lang.Object r8 = r10.invoke(r2, r0)
            if (r8 != r1) goto L84
        L83:
            return r1
        L84:
            androidx.compose.runtime.ParcelableSnapshotMutableState r7 = r7.g
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.setValue(r8)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic.c(long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final long d(float f) {
        if (f != 0.0f) {
            return this.b == Orientation.g ? OffsetKt.a(f, 0.0f) : OffsetKt.a(0.0f, f);
        }
        int i = Offset.e;
        return Offset.b;
    }
}
