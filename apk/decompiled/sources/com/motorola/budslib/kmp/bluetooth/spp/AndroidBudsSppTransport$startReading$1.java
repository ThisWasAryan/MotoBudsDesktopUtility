package com.motorola.budslib.kmp.bluetooth.spp;

import android.bluetooth.BluetoothSocket;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import java.io.InputStream;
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
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$startReading$1", f = "AndroidBudsSppTransport.kt", l = {225, 234, 240}, m = "invokeSuspend", v = 2)
final class AndroidBudsSppTransport$startReading$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public InputStream j;
    public byte[] k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ BluetoothSocket n;
    public final /* synthetic */ AndroidBudsSppTransport o;

    /* JADX INFO: renamed from: com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$startReading$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$startReading$1$1", f = "AndroidBudsSppTransport.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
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
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            this.j.j(8);
            return new Integer(0);
        }
    }

    /* JADX INFO: renamed from: com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$startReading$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$startReading$1$2", f = "AndroidBudsSppTransport.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AndroidBudsSppTransport j;
        public final /* synthetic */ byte[] k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AndroidBudsSppTransport androidBudsSppTransport, byte[] bArr, Continuation continuation) {
            super(2, continuation);
            this.j = androidBudsSppTransport;
            this.k = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.j, this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            AndroidBudsSppTransport androidBudsSppTransport = this.j;
            BudsBluetoothTransport.Listener listener = androidBudsSppTransport.d;
            byte[] bArr = this.k;
            if (listener != null) {
                listener.b(null, bArr);
            }
            AndroidDfuTransport androidDfuTransport = androidBudsSppTransport.e;
            if (androidDfuTransport != null) {
                androidDfuTransport.b(null, bArr);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$startReading$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$startReading$1$3", f = "AndroidBudsSppTransport.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        public final /* synthetic */ AndroidBudsSppTransport j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AndroidBudsSppTransport androidBudsSppTransport, Continuation continuation) {
            super(2, continuation);
            this.j = androidBudsSppTransport;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.j, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            this.j.j(8);
            return new Integer(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidBudsSppTransport$startReading$1(BluetoothSocket bluetoothSocket, AndroidBudsSppTransport androidBudsSppTransport, Continuation continuation) {
        super(2, continuation);
        this.n = bluetoothSocket;
        this.o = androidBudsSppTransport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AndroidBudsSppTransport$startReading$1 androidBudsSppTransport$startReading$1 = new AndroidBudsSppTransport$startReading$1(this.n, this.o, continuation);
        androidBudsSppTransport$startReading$1.m = obj;
        return androidBudsSppTransport$startReading$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidBudsSppTransport$startReading$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e0, code lost:
    
        if (kotlinx.coroutines.BuildersKt.f(r14, r0, r13) == r1) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$startReading$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
