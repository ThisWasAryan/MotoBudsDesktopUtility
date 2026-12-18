package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0004²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0003\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/animation/EnterTransition;", "activeEnter", "Landroidx/compose/animation/ExitTransition;", "activeExit", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EnterExitTransitionKt {
    public static final TwoWayConverter a = VectorConvertersKt.a(EnterExitTransitionKt$TransformOriginVectorConverter$1.g, EnterExitTransitionKt$TransformOriginVectorConverter$2.g);
    public static final SpringSpec b = AnimationSpecKt.c(5, null);
    public static final SpringSpec c;
    public static final SpringSpec d;

    static {
        int i = IntOffset.c;
        Rect rect = VisibilityThresholdsKt.a;
        c = AnimationSpecKt.c(1, new IntOffset(IntOffsetKt.a(1, 1)));
        d = AnimationSpecKt.c(1, new IntSize(IntSizeKt.a(1, 1)));
    }

    public static EnterTransition a(TweenSpec tweenSpec, int i) {
        BiasAlignment biasAlignment;
        FiniteAnimationSpec finiteAnimationSpecC = tweenSpec;
        if ((i & 1) != 0) {
            Rect rect = VisibilityThresholdsKt.a;
            finiteAnimationSpecC = AnimationSpecKt.c(1, new IntSize(IntSizeKt.a(1, 1)));
        }
        int i2 = i & 2;
        BiasAlignment.Horizontal horizontal = Alignment.Companion.m;
        BiasAlignment.Horizontal horizontal2 = Alignment.Companion.k;
        BiasAlignment.Horizontal horizontal3 = i2 != 0 ? horizontal : horizontal2;
        if (Intrinsics.a(horizontal3, horizontal2)) {
            biasAlignment = Alignment.Companion.c;
        } else {
            biasAlignment = Intrinsics.a(horizontal3, horizontal) ? Alignment.Companion.e : Alignment.Companion.d;
        }
        return b(finiteAnimationSpecC, biasAlignment, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$2
            public final /* synthetic */ Function1 g = EnterExitTransitionKt$expandHorizontally$1.g;

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                long j = ((IntSize) obj).a;
                EnterExitTransitionKt$expandHorizontally$1.g.i(Integer.valueOf((int) (j >> 32)));
                Integer num = 0;
                return new IntSize(IntSizeKt.a(num.intValue(), (int) (j & 4294967295L)));
            }
        });
    }

    public static final EnterTransition b(FiniteAnimationSpec finiteAnimationSpec, BiasAlignment biasAlignment, Function1 function1) {
        return new EnterTransitionImpl(new TransitionData((Fade) null, (Slide) null, new ChangeSize(finiteAnimationSpec, biasAlignment, function1), (Scale) null, (LinkedHashMap) null, 59));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static EnterTransition c(TweenSpec tweenSpec, int i) {
        BiasAlignment biasAlignment;
        FiniteAnimationSpec finiteAnimationSpecC = tweenSpec;
        if ((i & 1) != 0) {
            Rect rect = VisibilityThresholdsKt.a;
            finiteAnimationSpecC = AnimationSpecKt.c(1, new IntSize(IntSizeKt.a(1, 1)));
        }
        Object obj = Alignment.Companion.h;
        BiasAlignment.Vertical vertical = Alignment.Companion.j;
        if (vertical.equals(obj)) {
            biasAlignment = Alignment.Companion.b;
        } else {
            biasAlignment = vertical.equals(vertical) ? Alignment.Companion.g : Alignment.Companion.d;
        }
        return b(finiteAnimationSpecC, biasAlignment, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$2
            public final /* synthetic */ Function1 g = EnterExitTransitionKt$expandVertically$1.g;

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                long j = ((IntSize) obj2).a;
                int i2 = (int) (j >> 32);
                EnterExitTransitionKt$expandVertically$1.g.i(Integer.valueOf((int) (j & 4294967295L)));
                Integer num = 0;
                return new IntSize(IntSizeKt.a(i2, num.intValue()));
            }
        });
    }

    public static EnterTransition d(TweenSpec tweenSpec, int i) {
        FiniteAnimationSpec finiteAnimationSpecC = tweenSpec;
        if ((i & 1) != 0) {
            finiteAnimationSpecC = AnimationSpecKt.c(5, null);
        }
        return new EnterTransitionImpl(new TransitionData(new Fade((i & 2) != 0 ? 0.0f : 0.6f, finiteAnimationSpecC), (Slide) null, (ChangeSize) null, (Scale) null, (LinkedHashMap) null, 62));
    }

    public static ExitTransition e(TweenSpec tweenSpec, int i) {
        FiniteAnimationSpec finiteAnimationSpecC = tweenSpec;
        if ((i & 1) != 0) {
            finiteAnimationSpecC = AnimationSpecKt.c(5, null);
        }
        return new ExitTransitionImpl(new TransitionData(new Fade(0.0f, finiteAnimationSpecC), (Slide) null, (ChangeSize) null, (Scale) null, (LinkedHashMap) null, 62));
    }

    public static EnterTransition f(TweenSpec tweenSpec) {
        return new EnterTransitionImpl(new TransitionData((Fade) null, (Slide) null, (ChangeSize) null, new Scale(0.92f, TransformOrigin.b, tweenSpec), (LinkedHashMap) null, 55));
    }

    public static ExitTransition g(TweenSpec tweenSpec, int i) {
        BiasAlignment biasAlignment;
        FiniteAnimationSpec finiteAnimationSpecC = tweenSpec;
        if ((i & 1) != 0) {
            Rect rect = VisibilityThresholdsKt.a;
            finiteAnimationSpecC = AnimationSpecKt.c(1, new IntSize(IntSizeKt.a(1, 1)));
        }
        int i2 = i & 2;
        BiasAlignment.Horizontal horizontal = Alignment.Companion.m;
        BiasAlignment.Horizontal horizontal2 = Alignment.Companion.k;
        BiasAlignment.Horizontal horizontal3 = i2 != 0 ? horizontal : horizontal2;
        if (Intrinsics.a(horizontal3, horizontal2)) {
            biasAlignment = Alignment.Companion.c;
        } else {
            biasAlignment = Intrinsics.a(horizontal3, horizontal) ? Alignment.Companion.e : Alignment.Companion.d;
        }
        return h(finiteAnimationSpecC, biasAlignment, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$2
            public final /* synthetic */ Function1 g = EnterExitTransitionKt$shrinkHorizontally$1.g;

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                long j = ((IntSize) obj).a;
                EnterExitTransitionKt$shrinkHorizontally$1.g.i(Integer.valueOf((int) (j >> 32)));
                Integer num = 0;
                return new IntSize(IntSizeKt.a(num.intValue(), (int) (j & 4294967295L)));
            }
        });
    }

    public static final ExitTransition h(FiniteAnimationSpec finiteAnimationSpec, BiasAlignment biasAlignment, Function1 function1) {
        return new ExitTransitionImpl(new TransitionData((Fade) null, (Slide) null, new ChangeSize(finiteAnimationSpec, biasAlignment, function1), (Scale) null, (LinkedHashMap) null, 59));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static ExitTransition i(TweenSpec tweenSpec, int i) {
        BiasAlignment biasAlignment;
        FiniteAnimationSpec finiteAnimationSpecC = tweenSpec;
        if ((i & 1) != 0) {
            Rect rect = VisibilityThresholdsKt.a;
            finiteAnimationSpecC = AnimationSpecKt.c(1, new IntSize(IntSizeKt.a(1, 1)));
        }
        Object obj = Alignment.Companion.h;
        BiasAlignment.Vertical vertical = Alignment.Companion.j;
        if (vertical.equals(obj)) {
            biasAlignment = Alignment.Companion.b;
        } else {
            biasAlignment = vertical.equals(vertical) ? Alignment.Companion.g : Alignment.Companion.d;
        }
        return h(finiteAnimationSpecC, biasAlignment, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$2
            public final /* synthetic */ Function1 g = EnterExitTransitionKt$shrinkVertically$1.g;

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                long j = ((IntSize) obj2).a;
                int i2 = (int) (j >> 32);
                EnterExitTransitionKt$shrinkVertically$1.g.i(Integer.valueOf((int) (j & 4294967295L)));
                Integer num = 0;
                return new IntSize(IntSizeKt.a(i2, num.intValue()));
            }
        });
    }

    public static final EnterTransition j(FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        return new EnterTransitionImpl(new TransitionData((Fade) null, new Slide(finiteAnimationSpec, new Function1<IntSize, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideInVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                return new IntOffset(IntOffsetKt.a(0, ((Number) function1.i(Integer.valueOf((int) (((IntSize) obj).a & 4294967295L)))).intValue()));
            }
        }), (ChangeSize) null, (Scale) null, (LinkedHashMap) null, 61));
    }

    public static ExitTransition k(final Function1 function1) {
        int i = IntOffset.c;
        Rect rect = VisibilityThresholdsKt.a;
        return new ExitTransitionImpl(new TransitionData((Fade) null, new Slide(AnimationSpecKt.c(1, new IntOffset(IntOffsetKt.a(1, 1))), new Function1<IntSize, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideOutVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                return new IntOffset(IntOffsetKt.a(0, ((Number) function1.i(Integer.valueOf((int) (((IntSize) obj).a & 4294967295L)))).intValue()));
            }
        }), (ChangeSize) null, (Scale) null, (LinkedHashMap) null, 61));
    }
}
