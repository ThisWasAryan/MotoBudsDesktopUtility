package com.motorola.motobuds.ui.fragment;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.data.BTDeviceState;
import com.motorola.motobuds.databinding.FragmentDevicesListBinding;
import defpackage.h5;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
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
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1", f = "DevicesListFragment.kt", l = {494, 497, 507}, m = "invokeSuspend", v = 2)
final class DevicesListFragment$prefetchDeviceList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ DevicesListFragment k;

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1$1", f = "DevicesListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ DevicesListFragment j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DevicesListFragment devicesListFragment, Continuation continuation) {
            super(2, continuation);
            this.j = devicesListFragment;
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
            DevicesListFragment devicesListFragment = this.j;
            ViewDataBinding viewDataBinding = devicesListFragment.l0;
            viewDataBinding.getClass();
            RecyclerView recyclerView = ((FragmentDevicesListBinding) viewDataBinding).z;
            recyclerView.getClass();
            recyclerView.setAdapter(devicesListFragment.v0());
            devicesListFragment.z0.postDelayed(new h5(devicesListFragment, 1), 1000L);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1$2", f = "DevicesListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ DevicesListFragment j;
        public final /* synthetic */ List k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DevicesListFragment devicesListFragment, List list, Continuation continuation) {
            super(2, continuation);
            this.j = devicesListFragment;
            this.k = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.j, this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws IOException {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            DevicesListFragment devicesListFragment = this.j;
            HashSet hashSet = devicesListFragment.t0;
            hashSet.clear();
            HashSet hashSet2 = devicesListFragment.u0;
            hashSet2.clear();
            for (ScanBudsEntity scanBudsEntity : this.k) {
                BluetoothUtils bluetoothUtils = devicesListFragment.x0;
                if (bluetoothUtils == null) {
                    Intrinsics.f("mBluetoothUtils");
                    throw null;
                }
                BluetoothDevice bluetoothDeviceB = bluetoothUtils.b(scanBudsEntity.getPublicAddress());
                try {
                    BTDeviceDetails bTDeviceDetails = new BTDeviceDetails(bluetoothDeviceB, scanBudsEntity.getDeviceName(), scanBudsEntity.getPublicAddress(), scanBudsEntity.getModelId(), scanBudsEntity.getColourCode(), null, 32, null);
                    if (devicesListFragment.x0 == null) {
                        Intrinsics.f("mBluetoothUtils");
                        throw null;
                    }
                    if (BluetoothUtils.h(bluetoothDeviceB)) {
                        bTDeviceDetails.k = BTDeviceState.f;
                        hashSet.add(bTDeviceDetails);
                    } else {
                        bTDeviceDetails.k = BTDeviceState.g;
                        hashSet2.add(bTDeviceDetails);
                    }
                } catch (Exception unused) {
                }
            }
            devicesListFragment.s0 = hashSet.size();
            devicesListFragment.v0().w(hashSet, hashSet2);
            boolean zD = devicesListFragment.D();
            Unit unit = Unit.a;
            if (!zD || devicesListFragment.O == null) {
                Log.w("DevicesListFragment", "Fragment is not attached, skipping UI update");
                return unit;
            }
            ViewDataBinding viewDataBinding = devicesListFragment.l0;
            viewDataBinding.getClass();
            RecyclerView recyclerView = ((FragmentDevicesListBinding) viewDataBinding).z;
            recyclerView.getClass();
            recyclerView.setAdapter(devicesListFragment.v0());
            devicesListFragment.z0.postDelayed(new h5(devicesListFragment, 2), 1000L);
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicesListFragment$prefetchDeviceList$1(DevicesListFragment devicesListFragment, Continuation continuation) {
        super(2, continuation);
        this.k = devicesListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DevicesListFragment$prefetchDeviceList$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DevicesListFragment$prefetchDeviceList$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        if (kotlinx.coroutines.BuildersKt.f(r10, r1, r9) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        if (kotlinx.coroutines.BuildersKt.f(r1, r3, r9) == r0) goto L22;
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
            r2 = 3
            r3 = 2
            r4 = 1
            com.motorola.motobuds.ui.fragment.DevicesListFragment r5 = r9.k
            r6 = 0
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            goto L19
        L13:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r9)
            return r6
        L19:
            kotlin.ResultKt.b(r10)
            goto L76
        L1d:
            kotlin.ResultKt.b(r10)
            goto L33
        L21:
            kotlin.ResultKt.b(r10)
            java.lang.String r10 = com.motorola.motobuds.ui.fragment.DevicesListFragment.E0
            com.motorola.motobuds.viewmodel.HomeActivityViewModel r10 = r5.x0()
            r9.j = r4
            java.io.Serializable r10 = r10.o(r9)
            if (r10 != r0) goto L33
            goto L75
        L33:
            java.util.List r10 = (java.util.List) r10
            java.lang.String r1 = com.motorola.motobuds.ui.fragment.DevicesListFragment.E0
            int r4 = r10.size()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "prefetchDeviceList: count: "
            r7.<init>(r8)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            android.util.Log.d(r1, r4)
            boolean r1 = r10.isEmpty()
            if (r1 == 0) goto L64
            kotlinx.coroutines.scheduling.DefaultScheduler r10 = kotlinx.coroutines.Dispatchers.a
            kotlinx.coroutines.MainCoroutineDispatcher r10 = kotlinx.coroutines.internal.MainDispatcherLoader.a
            com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1$1 r1 = new com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1$1
            r1.<init>(r5, r6)
            r9.j = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.f(r10, r1, r9)
            if (r9 != r0) goto L76
            goto L75
        L64:
            kotlinx.coroutines.scheduling.DefaultScheduler r1 = kotlinx.coroutines.Dispatchers.a
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.internal.MainDispatcherLoader.a
            com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1$2 r3 = new com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1$2
            r3.<init>(r5, r10, r6)
            r9.j = r2
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.f(r1, r3, r9)
            if (r9 != r0) goto L76
        L75:
            return r0
        L76:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.ui.fragment.DevicesListFragment$prefetchDeviceList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
