package com.motorola.motobuds.moto.ai;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.QuantumUtils;
import com.motorola.uxcore.sdk.model.AllDeviceEvents;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.moto.ai.MotoAiEventController$onBudsConfigChanged$1$1", f = "MotoAiEventController.kt", l = {374}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class MotoAiEventController$onBudsConfigChanged$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public MutexImpl j;
    public MotoAiEventController k;
    public boolean l;
    public int m;
    public final /* synthetic */ MotoAiEventController n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Context q;
    public final /* synthetic */ QuantumUtils.QuantumDeviceInfo r;
    public final /* synthetic */ boolean s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoAiEventController$onBudsConfigChanged$1$1(MotoAiEventController motoAiEventController, boolean z, boolean z2, Context context, QuantumUtils.QuantumDeviceInfo quantumDeviceInfo, boolean z3, Continuation continuation) {
        super(2, continuation);
        this.n = motoAiEventController;
        this.o = z;
        this.p = z2;
        this.q = context;
        this.r = quantumDeviceInfo;
        this.s = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoAiEventController$onBudsConfigChanged$1$1(this.n, this.o, this.p, this.q, this.r, this.s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MotoAiEventController$onBudsConfigChanged$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutexImpl mutexImpl;
        boolean z;
        MotoAiEventController motoAiEventController;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.m;
        boolean z2 = this.o;
        boolean z3 = true;
        MotoAiEventController motoAiEventController2 = this.n;
        if (i == 0) {
            ResultKt.b(obj);
            mutexImpl = motoAiEventController2.h;
            this.j = mutexImpl;
            this.k = motoAiEventController2;
            this.l = z2;
            this.m = 1;
            if (mutexImpl.a(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            z = z2;
            motoAiEventController = motoAiEventController2;
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.l;
            motoAiEventController = this.k;
            mutexImpl = this.j;
            ResultKt.b(obj);
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!Boolean.valueOf(z).equals(motoAiEventController.f) || jCurrentTimeMillis - motoAiEventController.g >= 5000) {
                motoAiEventController.f = Boolean.valueOf(z);
                motoAiEventController.g = jCurrentTimeMillis;
            } else {
                boolean z4 = Logger.a;
                Log.i(Logger.Companion.a(), "Ignored buds in-ear state: " + z + " (Received within 5s)");
                z3 = false;
            }
            mutexImpl.d(null);
            Unit unit = Unit.a;
            if (z3) {
                boolean z5 = Logger.a;
                Log.i(Logger.Companion.a(), "Triggering MotoAI event for In-Ear status change :  isMotoAiSessionActive : " + motoAiEventController2.d);
                String event = (!z2 ? AllDeviceEvents.PAUSE_TRIGGER : AllDeviceEvents.RESUME_TRIGGER).getEvent();
                if (this.p && !z2) {
                    MotoAiEventController.b(motoAiEventController2, this.q, event, this.r);
                    return unit;
                }
                if (this.s && motoAiEventController2.d) {
                    MotoAiEventController.a(motoAiEventController2, event);
                }
            }
            return unit;
        } catch (Throwable th) {
            mutexImpl.d(null);
            throw th;
        }
    }
}
