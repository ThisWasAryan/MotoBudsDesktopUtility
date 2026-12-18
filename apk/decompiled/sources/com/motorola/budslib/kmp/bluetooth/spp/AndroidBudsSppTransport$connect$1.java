package com.motorola.budslib.kmp.bluetooth.spp;

import android.bluetooth.BluetoothSocket;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$connect$1", f = "AndroidBudsSppTransport.kt", l = {123, 131}, m = "invokeSuspend", v = 2)
final class AndroidBudsSppTransport$connect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ AndroidBudsSppTransport k;

    /* JADX INFO: renamed from: com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$connect$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$connect$1$1", f = "AndroidBudsSppTransport.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AndroidBudsSppTransport j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AndroidBudsSppTransport androidBudsSppTransport, Continuation continuation) {
            super(2, continuation);
            this.j = androidBudsSppTransport;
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
            BudsBluetoothTransport.State state = BudsBluetoothTransport.State.h;
            AndroidBudsSppTransport androidBudsSppTransport = this.j;
            androidBudsSppTransport.f = state;
            BudsBluetoothTransport.Listener listener = androidBudsSppTransport.d;
            if (listener != null) {
                listener.c(state, 0);
            }
            AndroidDfuTransport androidDfuTransport = androidBudsSppTransport.e;
            if (androidDfuTransport != null) {
                androidDfuTransport.c(state, 0);
            }
            BudsBluetoothTransport.Listener listener2 = androidBudsSppTransport.d;
            if (listener2 != null) {
                listener2.a();
            }
            AndroidDfuTransport androidDfuTransport2 = androidBudsSppTransport.e;
            if (androidDfuTransport2 != null) {
                androidDfuTransport2.a();
            }
            BluetoothSocket bluetoothSocket = androidBudsSppTransport.c;
            if (bluetoothSocket != null) {
                BudsLogger.a("AndroidBudsSppTransport", "[SPP-FLOW] startReading: starting read loop");
                androidBudsSppTransport.j = BuildersKt.c(androidBudsSppTransport.h, null, null, new AndroidBudsSppTransport$startReading$1(bluetoothSocket, androidBudsSppTransport, null), 3);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$connect$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$connect$1$2", f = "AndroidBudsSppTransport.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        public final /* synthetic */ AndroidBudsSppTransport j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AndroidBudsSppTransport androidBudsSppTransport, Continuation continuation) {
            super(2, continuation);
            this.j = androidBudsSppTransport;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.j, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            this.j.j(255);
            return new Integer(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidBudsSppTransport$connect$1(AndroidBudsSppTransport androidBudsSppTransport, Continuation continuation) {
        super(2, continuation);
        this.k = androidBudsSppTransport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AndroidBudsSppTransport$connect$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidBudsSppTransport$connect$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b8, code lost:
    
        if (kotlinx.coroutines.BuildersKt.f(r0, r4, r16) == r6) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e0, code lost:
    
        if (kotlinx.coroutines.BuildersKt.f(r0, r3, r16) == r6) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e2, code lost:
    
        return r6;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$connect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
