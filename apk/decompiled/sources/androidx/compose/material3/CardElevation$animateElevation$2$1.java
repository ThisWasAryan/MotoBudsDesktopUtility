package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.material3.CardElevation$animateElevation$2$1", f = "Card.kt", l = {732, 741}, m = "invokeSuspend")
final class CardElevation$animateElevation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ Animatable k;
    public final /* synthetic */ float l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ CardElevation n;
    public final /* synthetic */ Interaction o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardElevation$animateElevation$2$1(Animatable animatable, float f, boolean z, CardElevation cardElevation, Interaction interaction, Continuation continuation) {
        super(2, continuation);
        this.k = animatable;
        this.l = f;
        this.m = z;
        this.n = cardElevation;
        this.o = interaction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CardElevation$animateElevation$2$1(this.k, this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CardElevation$animateElevation$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r9.e(r1, r8) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        if (androidx.compose.material3.ElevationKt.a(r9, r5, r2, r8.o, r8) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r8.j
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L19
            if (r1 == r4) goto L14
            if (r1 != r3) goto Le
            goto L14
        Le:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r2
        L14:
            kotlin.ResultKt.b(r9)
            goto L92
        L19:
            kotlin.ResultKt.b(r9)
            androidx.compose.animation.core.Animatable r9 = r8.k
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r9.e
            java.lang.Object r1 = r1.getF()
            androidx.compose.ui.unit.Dp r1 = (androidx.compose.ui.unit.Dp) r1
            float r1 = r1.f
            float r5 = r8.l
            boolean r1 = androidx.compose.ui.unit.Dp.a(r1, r5)
            if (r1 != 0) goto L92
            boolean r1 = r8.m
            if (r1 != 0) goto L42
            androidx.compose.ui.unit.Dp r1 = new androidx.compose.ui.unit.Dp
            r1.<init>(r5)
            r8.j = r4
            java.lang.Object r8 = r9.e(r1, r8)
            if (r8 != r0) goto L92
            goto L91
        L42:
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r9.e
            java.lang.Object r1 = r1.getF()
            androidx.compose.ui.unit.Dp r1 = (androidx.compose.ui.unit.Dp) r1
            float r1 = r1.f
            androidx.compose.material3.CardElevation r4 = r8.n
            float r6 = r4.b
            boolean r6 = androidx.compose.ui.unit.Dp.a(r1, r6)
            if (r6 == 0) goto L5e
            androidx.compose.foundation.interaction.PressInteraction$Press r2 = new androidx.compose.foundation.interaction.PressInteraction$Press
            long r6 = androidx.compose.ui.geometry.Offset.b
            r2.<init>(r6)
            goto L87
        L5e:
            float r6 = r4.d
            boolean r6 = androidx.compose.ui.unit.Dp.a(r1, r6)
            if (r6 == 0) goto L6c
            androidx.compose.foundation.interaction.HoverInteraction$Enter r2 = new androidx.compose.foundation.interaction.HoverInteraction$Enter
            r2.<init>()
            goto L87
        L6c:
            float r6 = r4.c
            boolean r6 = androidx.compose.ui.unit.Dp.a(r1, r6)
            if (r6 == 0) goto L7a
            androidx.compose.foundation.interaction.FocusInteraction$Focus r2 = new androidx.compose.foundation.interaction.FocusInteraction$Focus
            r2.<init>()
            goto L87
        L7a:
            float r4 = r4.e
            boolean r1 = androidx.compose.ui.unit.Dp.a(r1, r4)
            if (r1 == 0) goto L87
            androidx.compose.foundation.interaction.DragInteraction$Start r2 = new androidx.compose.foundation.interaction.DragInteraction$Start
            r2.<init>()
        L87:
            r8.j = r3
            androidx.compose.foundation.interaction.Interaction r1 = r8.o
            java.lang.Object r8 = androidx.compose.material3.ElevationKt.a(r9, r5, r2, r1, r8)
            if (r8 != r0) goto L92
        L91:
            return r0
        L92:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.CardElevation$animateElevation$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
