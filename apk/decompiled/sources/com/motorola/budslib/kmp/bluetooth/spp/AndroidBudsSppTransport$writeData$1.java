package com.motorola.budslib.kmp.bluetooth.spp;

import android.bluetooth.BluetoothSocket;
import androidx.compose.foundation.layout.WindowInsetsSides;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$writeData$1", f = "AndroidBudsSppTransport.kt", l = {175, 182, 256, 194, 199}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class AndroidBudsSppTransport$writeData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public int k;
    public int l;
    public BluetoothSocket m;
    public Mutex n;
    public byte[] o;
    public AndroidBudsSppTransport p;
    public String q;
    public int r;
    public final /* synthetic */ AndroidBudsSppTransport s;
    public final /* synthetic */ String t;
    public final /* synthetic */ byte[] u;

    /* JADX INFO: renamed from: com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$writeData$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$writeData$1$1", f = "AndroidBudsSppTransport.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AndroidBudsSppTransport j;
        public final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AndroidBudsSppTransport androidBudsSppTransport, String str, Continuation continuation) {
            super(2, continuation);
            this.j = androidBudsSppTransport;
            this.k = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.j, this.k, continuation);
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
            AndroidBudsSppTransport androidBudsSppTransport = this.j;
            BudsBluetoothTransport.Listener listener = androidBudsSppTransport.d;
            String str = this.k;
            if (listener != null) {
                listener.d(-1, str);
            }
            AndroidDfuTransport androidDfuTransport = androidBudsSppTransport.e;
            if (androidDfuTransport != null) {
                androidDfuTransport.d(-1, str);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidBudsSppTransport$writeData$1(AndroidBudsSppTransport androidBudsSppTransport, String str, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.s = androidBudsSppTransport;
        this.t = str;
        this.u = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AndroidBudsSppTransport$writeData$1(this.s, this.t, this.u, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidBudsSppTransport$writeData$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x014f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0159  */
    /* JADX WARN: Code duplicated, block: B:65:0x0180 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        if (kotlinx.coroutines.DelayKt.b(100, r17) == r2) goto L64;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x0159, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x008e -> B:35:0x0092). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport$writeData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
