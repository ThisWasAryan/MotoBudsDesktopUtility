package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", f = "LazyAnimateScroll.kt", l = {182, 280}, m = "invokeSuspend")
@SourceDebugExtension
final class LazyAnimateScrollKt$animateScrollToItem$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    public Ref.BooleanRef j;
    public Ref.ObjectRef k;
    public Ref.IntRef l;
    public float m;
    public float n;
    public float o;
    public int p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ int s;
    public final /* synthetic */ Density t;
    public final /* synthetic */ LazyLayoutAnimateScrollScope u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyAnimateScrollKt$animateScrollToItem$2(int i, Density density, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, Continuation continuation) {
        super(2, continuation);
        this.s = i;
        this.t = density;
        this.u = lazyLayoutAnimateScrollScope;
    }

    public static final boolean j(boolean z, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i) {
        if (z) {
            if (lazyLayoutAnimateScrollScope.d() > i) {
                return true;
            }
            return lazyLayoutAnimateScrollScope.d() == i && lazyLayoutAnimateScrollScope.c() > 0;
        }
        if (lazyLayoutAnimateScrollScope.d() < i) {
            return true;
        }
        return lazyLayoutAnimateScrollScope.d() == i && lazyLayoutAnimateScrollScope.c() < 0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LazyAnimateScrollKt$animateScrollToItem$2 lazyAnimateScrollKt$animateScrollToItem$2 = new LazyAnimateScrollKt$animateScrollToItem$2(this.s, this.t, this.u, continuation);
        lazyAnimateScrollKt$animateScrollToItem$2.r = obj;
        return lazyAnimateScrollKt$animateScrollToItem$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyAnimateScrollKt$animateScrollToItem$2) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e A[Catch: ItemFoundInScroll -> 0x00bd, TryCatch #3 {ItemFoundInScroll -> 0x00bd, blocks: (B:57:0x0147, B:25:0x009a, B:27:0x009e, B:29:0x00a4, B:31:0x00b0, B:40:0x00c7, B:44:0x00f0, B:49:0x0109, B:53:0x0137), top: B:83:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0 A[Catch: ItemFoundInScroll -> 0x00bd, TryCatch #3 {ItemFoundInScroll -> 0x00bd, blocks: (B:57:0x0147, B:25:0x009a, B:27:0x009e, B:29:0x00a4, B:31:0x00b0, B:40:0x00c7, B:44:0x00f0, B:49:0x0109, B:53:0x0137), top: B:83:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:55:0x013d  */
    /* JADX WARN: Code duplicated, block: B:56:0x013f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x013f -> B:83:0x0147). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
