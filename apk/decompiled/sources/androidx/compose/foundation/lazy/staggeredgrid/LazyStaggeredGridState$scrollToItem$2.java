package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.unit.IntOffset;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2", f = "LazyStaggeredGridState.kt", l = {}, m = "invokeSuspend")
final class LazyStaggeredGridState$scrollToItem$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ LazyStaggeredGridState k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStaggeredGridState$scrollToItem$2(LazyStaggeredGridState lazyStaggeredGridState, int i, Continuation continuation) {
        super(2, continuation);
        this.k = lazyStaggeredGridState;
        this.l = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LazyStaggeredGridState$scrollToItem$2 lazyStaggeredGridState$scrollToItem$2 = new LazyStaggeredGridState$scrollToItem$2(this.k, this.l, continuation);
        lazyStaggeredGridState$scrollToItem$2.j = obj;
        return lazyStaggeredGridState$scrollToItem$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LazyStaggeredGridState$scrollToItem$2 lazyStaggeredGridState$scrollToItem$2 = (LazyStaggeredGridState$scrollToItem$2) create((ScrollScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        lazyStaggeredGridState$scrollToItem$2.invokeSuspend(unit);
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0022  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo;
        long j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        ScrollScope scrollScope = (ScrollScope) this.j;
        LazyStaggeredGridState lazyStaggeredGridState = this.k;
        LazyStaggeredGridLayoutInfo lazyStaggeredGridLayoutInfo = (LazyStaggeredGridLayoutInfo) lazyStaggeredGridState.b.getF();
        LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResult = LazyStaggeredGridMeasureResultKt.a;
        boolean zIsEmpty = lazyStaggeredGridLayoutInfo.getH().isEmpty();
        final int i = this.l;
        if (zIsEmpty) {
            lazyStaggeredGridItemInfo = null;
        } else {
            int a = ((LazyStaggeredGridItemInfo) CollectionsKt.w(lazyStaggeredGridLayoutInfo.getH())).getA();
            if (i > ((LazyStaggeredGridItemInfo) CollectionsKt.E(lazyStaggeredGridLayoutInfo.getH())).getA() || a > i) {
                lazyStaggeredGridItemInfo = null;
            } else {
                List h = lazyStaggeredGridLayoutInfo.getH();
                lazyStaggeredGridItemInfo = (LazyStaggeredGridItemInfo) CollectionsKt.B(CollectionsKt.l(h, h.size(), new Function1<LazyStaggeredGridItemInfo, Integer>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt$findVisibleItem$index$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        return Integer.valueOf(((LazyStaggeredGridItemInfo) obj2).getA() - i);
                    }
                }), lazyStaggeredGridLayoutInfo.getH());
            }
        }
        if (lazyStaggeredGridItemInfo != null) {
            boolean z = lazyStaggeredGridState.m;
            long r = lazyStaggeredGridItemInfo.getR();
            if (z) {
                int i2 = IntOffset.c;
                j = r & 4294967295L;
            } else {
                int i3 = IntOffset.c;
                j = r >> 32;
            }
            scrollScope.a((int) j);
        } else {
            LazyStaggeredGridScrollPosition lazyStaggeredGridScrollPosition = lazyStaggeredGridState.a;
            Function2 function2 = lazyStaggeredGridScrollPosition.a;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = lazyStaggeredGridScrollPosition.b;
            int[] iArr = (int[]) ((LazyStaggeredGridState$scrollPosition$1) function2).invoke(Integer.valueOf(i), Integer.valueOf(((int[]) parcelableSnapshotMutableState.getF()).length));
            int length = iArr.length;
            int[] iArr2 = new int[length];
            for (int i4 = 0; i4 < length; i4++) {
                iArr2[i4] = 0;
            }
            parcelableSnapshotMutableState.setValue(iArr);
            lazyStaggeredGridScrollPosition.c.m(LazyStaggeredGridScrollPosition.b(iArr));
            lazyStaggeredGridScrollPosition.d.setValue(iArr2);
            lazyStaggeredGridScrollPosition.e.m(LazyStaggeredGridScrollPosition.c(iArr, iArr2));
            lazyStaggeredGridScrollPosition.h.c(i);
            lazyStaggeredGridScrollPosition.g = null;
            Remeasurement remeasurement = lazyStaggeredGridState.f;
            if (remeasurement != null) {
                remeasurement.i();
            }
        }
        return Unit.a;
    }
}
