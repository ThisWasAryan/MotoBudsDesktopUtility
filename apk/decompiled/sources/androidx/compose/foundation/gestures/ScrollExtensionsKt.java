package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ScrollExtensionsKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ScrollableState scrollableState, float f, AnimationSpec animationSpec, ContinuationImpl continuationImpl) {
        ScrollExtensionsKt$animateScrollBy$1 scrollExtensionsKt$animateScrollBy$1;
        Ref.FloatRef floatRef;
        if (continuationImpl instanceof ScrollExtensionsKt$animateScrollBy$1) {
            scrollExtensionsKt$animateScrollBy$1 = (ScrollExtensionsKt$animateScrollBy$1) continuationImpl;
            int i = scrollExtensionsKt$animateScrollBy$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$animateScrollBy$1.k = i - Integer.MIN_VALUE;
            } else {
                scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuationImpl);
            }
        } else {
            scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuationImpl);
        }
        Object obj = scrollExtensionsKt$animateScrollBy$1.j;
        Object obj2 = CoroutineSingletons.f;
        int i2 = scrollExtensionsKt$animateScrollBy$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            Function2 scrollExtensionsKt$animateScrollBy$2 = new ScrollExtensionsKt$animateScrollBy$2(f, animationSpec, floatRef2, null);
            scrollExtensionsKt$animateScrollBy$1.i = floatRef2;
            scrollExtensionsKt$animateScrollBy$1.k = 1;
            if (scrollableState.d(MutatePriority.f, scrollExtensionsKt$animateScrollBy$2, scrollExtensionsKt$animateScrollBy$1) == obj2) {
                return obj2;
            }
            floatRef = floatRef2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            floatRef = scrollExtensionsKt$animateScrollBy$1.i;
            ResultKt.b(obj);
        }
        return new Float(floatRef.f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(ScrollableState scrollableState, float f, ContinuationImpl continuationImpl) {
        ScrollExtensionsKt$scrollBy$1 scrollExtensionsKt$scrollBy$1;
        Ref.FloatRef floatRef;
        if (continuationImpl instanceof ScrollExtensionsKt$scrollBy$1) {
            scrollExtensionsKt$scrollBy$1 = (ScrollExtensionsKt$scrollBy$1) continuationImpl;
            int i = scrollExtensionsKt$scrollBy$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$scrollBy$1.k = i - Integer.MIN_VALUE;
            } else {
                scrollExtensionsKt$scrollBy$1 = new ScrollExtensionsKt$scrollBy$1(continuationImpl);
            }
        } else {
            scrollExtensionsKt$scrollBy$1 = new ScrollExtensionsKt$scrollBy$1(continuationImpl);
        }
        Object obj = scrollExtensionsKt$scrollBy$1.j;
        Object obj2 = CoroutineSingletons.f;
        int i2 = scrollExtensionsKt$scrollBy$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            Function2 scrollExtensionsKt$scrollBy$2 = new ScrollExtensionsKt$scrollBy$2(floatRef2, f, null);
            scrollExtensionsKt$scrollBy$1.i = floatRef2;
            scrollExtensionsKt$scrollBy$1.k = 1;
            if (scrollableState.d(MutatePriority.f, scrollExtensionsKt$scrollBy$2, scrollExtensionsKt$scrollBy$1) == obj2) {
                return obj2;
            }
            floatRef = floatRef2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            floatRef = scrollExtensionsKt$scrollBy$1.i;
            ResultKt.b(obj);
        }
        return new Float(floatRef.f);
    }
}
