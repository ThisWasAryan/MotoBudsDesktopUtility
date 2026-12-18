package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.LinkedList;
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
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel$updateFirmwareState$1", f = "FirmwareUpdateViewModel.kt", l = {257, 258}, m = "invokeSuspend", v = 2)
final class FirmwareUpdateViewModel$updateFirmwareState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareUpdateViewModel k;

    /* JADX INFO: renamed from: com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel$updateFirmwareState$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel$updateFirmwareState$1$1", f = "FirmwareUpdateViewModel.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FirmwareUpdateViewModel j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FirmwareUpdateViewModel firmwareUpdateViewModel, Continuation continuation) {
            super(2, continuation);
            this.j = firmwareUpdateViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.j, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            FirmwareUpdateViewModel firmwareUpdateViewModel = this.j;
            LinkedList linkedList = firmwareUpdateViewModel.n;
            if (!linkedList.isEmpty()) {
                if (firmwareUpdateViewModel.r || !(linkedList.peek() == FirmwareUpdateViewModel.FirmwareState.g || linkedList.peek() == FirmwareUpdateViewModel.FirmwareState.h)) {
                    firmwareUpdateViewModel.o.k(linkedList.remove());
                } else {
                    linkedList.remove();
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareUpdateViewModel$updateFirmwareState$1(FirmwareUpdateViewModel firmwareUpdateViewModel, Continuation continuation) {
        super(2, continuation);
        this.k = firmwareUpdateViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareUpdateViewModel$updateFirmwareState$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareUpdateViewModel$updateFirmwareState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003f -> B:11:0x001d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r8.j
            r2 = 0
            com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel r3 = r8.k
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1a
            if (r1 == r5) goto L16
            if (r1 != r4) goto L10
            goto L1a
        L10:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r2
        L16:
            kotlin.ResultKt.b(r9)
            goto L30
        L1a:
            kotlin.ResultKt.b(r9)
        L1d:
            java.util.LinkedList r9 = r3.n
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L42
            r8.j = r5
            r6 = 100
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.b(r6, r8)
            if (r9 != r0) goto L30
            goto L41
        L30:
            kotlinx.coroutines.scheduling.DefaultScheduler r9 = kotlinx.coroutines.Dispatchers.a
            kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.internal.MainDispatcherLoader.a
            com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel$updateFirmwareState$1$1 r1 = new com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel$updateFirmwareState$1$1
            r1.<init>(r3, r2)
            r8.j = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.f(r9, r1, r8)
            if (r9 != r0) goto L1d
        L41:
            return r0
        L42:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel$updateFirmwareState$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
