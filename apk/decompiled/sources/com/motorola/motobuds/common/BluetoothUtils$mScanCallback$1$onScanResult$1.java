package com.motorola.motobuds.common;

import android.bluetooth.le.ScanResult;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.common.BluetoothUtils$mScanCallback$1$onScanResult$1", f = "BluetoothUtils.kt", l = {299, 305}, m = "invokeSuspend", v = 2)
final class BluetoothUtils$mScanCallback$1$onScanResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ BluetoothUtils k;
    public final /* synthetic */ Ref.ObjectRef l;
    public final /* synthetic */ ScanResult m;
    public final /* synthetic */ Ref.ObjectRef n;
    public final /* synthetic */ Ref.ObjectRef o;
    public final /* synthetic */ Ref.ObjectRef p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothUtils$mScanCallback$1$onScanResult$1(BluetoothUtils bluetoothUtils, Ref.ObjectRef objectRef, ScanResult scanResult, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Continuation continuation) {
        super(2, continuation);
        this.k = bluetoothUtils;
        this.l = objectRef;
        this.m = scanResult;
        this.n = objectRef2;
        this.o = objectRef3;
        this.p = objectRef4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BluetoothUtils$mScanCallback$1$onScanResult$1(this.k, this.l, this.m, this.n, this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothUtils$mScanCallback$1$onScanResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x009b, code lost:
    
        if (r2.f(r9, r16) == r1) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.j
            r3 = 0
            java.lang.String r4 = "mBudsDatabaseManager"
            kotlin.jvm.internal.Ref$ObjectRef r5 = r0.l
            r6 = 2
            r7 = 1
            com.motorola.motobuds.common.BluetoothUtils r8 = r0.k
            if (r2 == 0) goto L26
            if (r2 == r7) goto L20
            if (r2 != r6) goto L1a
            kotlin.ResultKt.b(r17)
            goto L9e
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r0)
            return r3
        L20:
            kotlin.ResultKt.b(r17)
            r2 = r17
            goto L3a
        L26:
            kotlin.ResultKt.b(r17)
            com.motorola.buds.core.database.BudsDatabaseManager r2 = r8.f
            if (r2 == 0) goto Lad
            java.lang.Object r9 = r5.f
            java.lang.String r9 = (java.lang.String) r9
            r0.j = r7
            java.lang.Object r2 = r2.c(r9, r0)
            if (r2 != r1) goto L3a
            goto L9d
        L3a:
            if (r2 != 0) goto Laa
            android.bluetooth.le.ScanResult r2 = r0.m
            android.bluetooth.BluetoothDevice r7 = r2.getDevice()
            java.lang.String r10 = r7.getAddress()
            android.bluetooth.le.ScanRecord r2 = r2.getScanRecord()
            if (r2 == 0) goto L55
            java.lang.String r2 = r2.getDeviceName()
            if (r2 != 0) goto L53
            goto L55
        L53:
            r11 = r2
            goto L58
        L55:
            java.lang.String r2 = ""
            goto L53
        L58:
            kotlin.jvm.internal.Ref$ObjectRef r2 = r0.n
            java.lang.Object r2 = r2.f
            r14 = r2
            java.lang.String r14 = (java.lang.String) r14
            com.motorola.buds.core.database.entities.ScanBudsEntity r9 = new com.motorola.buds.core.database.entities.ScanBudsEntity
            r10.getClass()
            kotlin.jvm.internal.Ref$ObjectRef r2 = r0.o
            java.lang.Object r2 = r2.f
            r12 = r2
            java.lang.String r12 = (java.lang.String) r12
            kotlin.jvm.internal.Ref$ObjectRef r2 = r0.p
            java.lang.Object r2 = r2.f
            r13 = r2
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r2 = r5.f
            r15 = r2
            java.lang.String r15 = (java.lang.String) r15
            r9.<init>(r10, r11, r12, r13, r14, r15)
            boolean r2 = com.motorola.motobuds.common.Logger.a
            java.lang.String r2 = com.motorola.motobuds.common.Logger.Companion.a()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "onScanResult: storing: "
            r5.<init>(r7)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r2, r5)
            com.motorola.buds.core.database.BudsDatabaseManager r2 = r8.f
            if (r2 == 0) goto La6
            r0.j = r6
            java.lang.Object r0 = r2.f(r9, r0)
            if (r0 != r1) goto L9e
        L9d:
            return r1
        L9e:
            androidx.lifecycle.MutableLiveData r0 = r8.g
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.i(r1)
            goto Laa
        La6:
            kotlin.jvm.internal.Intrinsics.f(r4)
            throw r3
        Laa:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        Lad:
            kotlin.jvm.internal.Intrinsics.f(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.common.BluetoothUtils$mScanCallback$1$onScanResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
