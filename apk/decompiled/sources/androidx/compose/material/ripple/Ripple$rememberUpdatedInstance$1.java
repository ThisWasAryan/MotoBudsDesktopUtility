package androidx.compose.material.ripple;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.MutableState;
import defpackage.j;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1", f = "Ripple.kt", l = {136}, m = "invokeSuspend")
final class Ripple$rememberUpdatedInstance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ InteractionSource l;
    public final /* synthetic */ RippleIndicationInstance m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ripple$rememberUpdatedInstance$1(InteractionSource interactionSource, RippleIndicationInstance rippleIndicationInstance, Continuation continuation) {
        super(2, continuation);
        this.l = interactionSource;
        this.m = rippleIndicationInstance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Ripple$rememberUpdatedInstance$1 ripple$rememberUpdatedInstance$1 = new Ripple$rememberUpdatedInstance$1(this.l, this.m, continuation);
        ripple$rememberUpdatedInstance$1.k = obj;
        return ripple$rememberUpdatedInstance$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Ripple$rememberUpdatedInstance$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.k;
            Flow flowC = this.l.c();
            final RippleIndicationInstance rippleIndicationInstance = this.m;
            FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    float f;
                    Interaction interaction = (Interaction) obj2;
                    boolean z = interaction instanceof PressInteraction.Press;
                    CoroutineScope coroutineScope2 = coroutineScope;
                    RippleIndicationInstance rippleIndicationInstance2 = rippleIndicationInstance;
                    if (z) {
                        rippleIndicationInstance2.e((PressInteraction.Press) interaction, coroutineScope2);
                    } else if (interaction instanceof PressInteraction.Release) {
                        rippleIndicationInstance2.g(((PressInteraction.Release) interaction).a);
                    } else if (interaction instanceof PressInteraction.Cancel) {
                        rippleIndicationInstance2.g(((PressInteraction.Cancel) interaction).a);
                    } else {
                        StateLayer stateLayer = rippleIndicationInstance2.f;
                        MutableState mutableState = stateLayer.b;
                        ArrayList arrayList = stateLayer.d;
                        boolean z2 = interaction instanceof HoverInteraction.Enter;
                        if (z2) {
                            arrayList.add(interaction);
                        } else if (interaction instanceof HoverInteraction.Exit) {
                            arrayList.remove(((HoverInteraction.Exit) interaction).a);
                        } else if (interaction instanceof FocusInteraction.Focus) {
                            arrayList.add(interaction);
                        } else if (interaction instanceof FocusInteraction.Unfocus) {
                            arrayList.remove(((FocusInteraction.Unfocus) interaction).a);
                        } else if (interaction instanceof DragInteraction.Start) {
                            arrayList.add(interaction);
                        } else if (interaction instanceof DragInteraction.Stop) {
                            arrayList.remove(((DragInteraction.Stop) interaction).a);
                        } else if (interaction instanceof DragInteraction.Cancel) {
                            arrayList.remove(((DragInteraction.Cancel) interaction).a);
                        }
                        Interaction interaction2 = (Interaction) CollectionsKt.F(arrayList);
                        if (!Intrinsics.a(stateLayer.e, interaction2)) {
                            if (interaction2 != null) {
                                if (z2) {
                                    f = ((RippleAlpha) mutableState.getF()).c;
                                } else if (interaction instanceof FocusInteraction.Focus) {
                                    f = ((RippleAlpha) mutableState.getF()).b;
                                } else {
                                    f = interaction instanceof DragInteraction.Start ? ((RippleAlpha) mutableState.getF()).a : 0.0f;
                                }
                                TweenSpec tweenSpec = RippleKt.a;
                                if (!(interaction2 instanceof HoverInteraction.Enter) && ((interaction2 instanceof FocusInteraction.Focus) || (interaction2 instanceof DragInteraction.Start))) {
                                    tweenSpec = new TweenSpec(45, EasingKt.c, 2);
                                }
                                BuildersKt.c(coroutineScope2, null, null, new StateLayer$handleInteraction$1(stateLayer, f, tweenSpec, null), 3);
                            } else {
                                Interaction interaction3 = stateLayer.e;
                                TweenSpec tweenSpec2 = RippleKt.a;
                                if (!(interaction3 instanceof HoverInteraction.Enter) && !(interaction3 instanceof FocusInteraction.Focus) && (interaction3 instanceof DragInteraction.Start)) {
                                    tweenSpec2 = new TweenSpec(150, EasingKt.c, 2);
                                }
                                BuildersKt.c(coroutineScope2, null, null, new StateLayer$handleInteraction$2(stateLayer, tweenSpec2, null), 3);
                            }
                            stateLayer.e = interaction2;
                        }
                    }
                    return Unit.a;
                }
            };
            this.j = 1;
            if (flowC.b(flowCollector, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return Unit.a;
    }
}
