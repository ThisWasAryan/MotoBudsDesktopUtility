package com.motorola.motobuds.ui.fragment;

import android.widget.ScrollView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$triggerScrollToBottomOnFold$2", f = "AddNewDeviceFragment.kt", l = {460, 464}, m = "invokeSuspend", v = 2)
final class AddNewDeviceFragment$triggerScrollToBottomOnFold$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ AddNewDeviceFragment k;
    public final /* synthetic */ ScrollView l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddNewDeviceFragment$triggerScrollToBottomOnFold$2(AddNewDeviceFragment addNewDeviceFragment, ScrollView scrollView, Continuation continuation) {
        super(2, continuation);
        this.k = addNewDeviceFragment;
        this.l = scrollView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AddNewDeviceFragment$triggerScrollToBottomOnFold$2(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddNewDeviceFragment$triggerScrollToBottomOnFold$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (kotlinx.coroutines.DelayKt.b(200, r9) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r9.j
            r2 = 130(0x82, float:1.82E-43)
            android.widget.ScrollView r3 = r9.l
            r4 = 2
            r5 = 1
            com.motorola.motobuds.ui.fragment.AddNewDeviceFragment r6 = r9.k
            if (r1 == 0) goto L21
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L16
            kotlin.ResultKt.b(r10)
            goto L47
        L16:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r9)
            r9 = 0
            return r9
        L1d:
            kotlin.ResultKt.b(r10)
            goto L2f
        L21:
            kotlin.ResultKt.b(r10)
            r9.j = r5
            r7 = 150(0x96, double:7.4E-322)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.b(r7, r9)
            if (r10 != r0) goto L2f
            goto L46
        L2f:
            boolean r10 = r6.D()
            if (r10 == 0) goto L3c
            androidx.databinding.ViewDataBinding r10 = r6.l0
            if (r10 == 0) goto L3c
            r3.fullScroll(r2)
        L3c:
            r9.j = r4
            r4 = 200(0xc8, double:9.9E-322)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.b(r4, r9)
            if (r9 != r0) goto L47
        L46:
            return r0
        L47:
            boolean r9 = r6.D()
            if (r9 == 0) goto L54
            androidx.databinding.ViewDataBinding r9 = r6.l0
            if (r9 == 0) goto L54
            r3.fullScroll(r2)
        L54:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$triggerScrollToBottomOnFold$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
