package com.motorola.motobuds.ui.fragment;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.moto.ai.OobeStatus;
import com.motorola.motobuds.moto.ai.QiraOobeManager;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.QiraOobeFragment$checkAndRefreshOobeStatus$1", f = "QiraOobeFragment.kt", l = {250}, m = "invokeSuspend", v = 2)
final class QiraOobeFragment$checkAndRefreshOobeStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ QiraOobeFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiraOobeFragment$checkAndRefreshOobeStatus$1(QiraOobeFragment qiraOobeFragment, Continuation continuation) {
        super(2, continuation);
        this.k = qiraOobeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QiraOobeFragment$checkAndRefreshOobeStatus$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QiraOobeFragment$checkAndRefreshOobeStatus$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        QiraOobeFragment qiraOobeFragment = this.k;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = qiraOobeFragment.t0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            QiraOobeManager qiraOobeManager = qiraOobeFragment.r0;
            if (qiraOobeManager == null) {
                Intrinsics.f("qiraOobeManager");
                throw null;
            }
            this.j = 1;
            obj = qiraOobeManager.b(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        OobeStatus oobeStatus = (OobeStatus) obj;
        if (Intrinsics.a(oobeStatus, OobeStatus.Complete.a)) {
            qiraOobeFragment.u0 = false;
            parcelableSnapshotMutableState.setValue(QiraOobeFragment.QiraOobeStep.g);
        } else {
            if (!Intrinsics.a(oobeStatus, OobeStatus.Incomplete.a) && !Intrinsics.a(oobeStatus, OobeStatus.Unavailable.a)) {
                y5.d();
                return null;
            }
            if (qiraOobeFragment.u0) {
                qiraOobeFragment.u0 = false;
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "QiraOobeFragment: Setup dropped/cancelled, closing OOBE screen");
                qiraOobeFragment.w0();
            } else if (parcelableSnapshotMutableState.getF() == QiraOobeFragment.QiraOobeStep.g && !qiraOobeFragment.x0().f().getBoolean("qira_oobe_setup_completed", false)) {
                parcelableSnapshotMutableState.setValue(QiraOobeFragment.QiraOobeStep.f);
            }
        }
        return Unit.a;
    }
}
