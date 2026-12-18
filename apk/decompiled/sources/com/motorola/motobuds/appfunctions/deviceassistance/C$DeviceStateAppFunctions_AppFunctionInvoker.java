package com.motorola.motobuds.appfunctions.deviceassistance;

import androidx.appfunctions.AppFunctionContext;
import androidx.appfunctions.AppFunctionFunctionNotFoundException;
import androidx.appfunctions.service.internal.AppFunctionInvoker;
import androidx.appfunctions.service.internal.ConfigurableAppFunctionFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams;
import defpackage.j;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: renamed from: com.motorola.motobuds.appfunctions.deviceassistance.$DeviceStateAppFunctions_AppFunctionInvoker, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/appfunctions/deviceassistance/$DeviceStateAppFunctions_AppFunctionInvoker", "Landroidx/appfunctions/service/internal/AppFunctionInvoker;", "appFunction_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class C$DeviceStateAppFunctions_AppFunctionInvoker implements AppFunctionInvoker {
    public final Set a = ArraysKt.Z(new String[]{"com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#getDeviceStateMetadata", "com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#getUncategorizedDeviceState", "com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#setDeviceStateItem"});

    /* JADX INFO: renamed from: com.motorola.motobuds.appfunctions.deviceassistance.$DeviceStateAppFunctions_AppFunctionInvoker$unsafeInvoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.appfunctions.deviceassistance.$DeviceStateAppFunctions_AppFunctionInvoker", f = "$DeviceStateAppFunctions_AppFunctionInvoker.kt", l = {32, DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER, 46}, m = "unsafeInvoke", v = 2)
    final class AnonymousClass1 extends ContinuationImpl {
        public /* synthetic */ Object i;
        public int k;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.i = obj;
            this.k |= Integer.MIN_VALUE;
            return C$DeviceStateAppFunctions_AppFunctionInvoker.this.unsafeInvoke(null, null, null, this);
        }
    }

    @Override // androidx.appfunctions.service.internal.AppFunctionInvoker
    /* JADX INFO: renamed from: getSupportedFunctionIds, reason: from getter */
    public final Set getA() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.appfunctions.service.internal.AppFunctionInvoker
    public final Object unsafeInvoke(AppFunctionContext appFunctionContext, String str, Map map, Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.k = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = anonymousClass1.k;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.b(obj);
                return obj;
            }
            if (i2 == 2) {
                ResultKt.b(obj);
                return obj;
            }
            if (i2 == 3) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        int iHashCode = str.hashCode();
        if (iHashCode == -1771277525) {
            if (str.equals("com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#getDeviceStateMetadata")) {
                DeviceStateAppFunctions deviceStateAppFunctions = (DeviceStateAppFunctions) new ConfigurableAppFunctionFactory(appFunctionContext.getContext()).a();
                Object obj2 = map.get("getDeviceStateMetadataParams");
                obj2.getClass();
                anonymousClass1.k = 1;
                DefaultScheduler defaultScheduler = Dispatchers.a;
                Object objF = BuildersKt.f(DefaultIoScheduler.h, new DeviceStateAppFunctions$getDeviceStateMetadata$2(deviceStateAppFunctions, null), anonymousClass1);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objF;
            }
            throw new AppFunctionFunctionNotFoundException("Unable to find ".concat(str));
        }
        if (iHashCode == -979735933) {
            if (str.equals("com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#setDeviceStateItem")) {
                DeviceStateAppFunctions deviceStateAppFunctions2 = (DeviceStateAppFunctions) new ConfigurableAppFunctionFactory(appFunctionContext.getContext()).a();
                Object obj3 = map.get("setDeviceStateItemParams");
                obj3.getClass();
                anonymousClass1.k = 3;
                DefaultScheduler defaultScheduler2 = Dispatchers.a;
                Object objF2 = BuildersKt.f(DefaultIoScheduler.h, new DeviceStateAppFunctions$setDeviceStateItem$2((SetDeviceStateItemParams) obj3, deviceStateAppFunctions2, null), anonymousClass1);
                if (objF2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objF2;
            }
            throw new AppFunctionFunctionNotFoundException("Unable to find ".concat(str));
        }
        if (iHashCode == 1228219240 && str.equals("com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions#getUncategorizedDeviceState")) {
            DeviceStateAppFunctions deviceStateAppFunctions3 = (DeviceStateAppFunctions) new ConfigurableAppFunctionFactory(appFunctionContext.getContext()).a();
            Object obj4 = map.get("getUncategorizedDeviceStateParams");
            obj4.getClass();
            anonymousClass1.k = 2;
            DefaultScheduler defaultScheduler3 = Dispatchers.a;
            Object objF3 = BuildersKt.f(DefaultIoScheduler.h, new DeviceStateAppFunctions$getUncategorizedDeviceState$2(deviceStateAppFunctions3, null), anonymousClass1);
            if (objF3 == coroutineSingletons) {
                return coroutineSingletons;
            }
            return objF3;
        }
        throw new AppFunctionFunctionNotFoundException("Unable to find ".concat(str));
    }
}
