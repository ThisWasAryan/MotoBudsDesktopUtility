package com.motorola.motobuds.appfunctions.deviceassistance;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItemMetadata;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateMetadataResponse;
import com.google.android.appfunctions.schema.devicestate.v1.PerScreenMetadata;
import com.motorola.motobuds.R;
import com.motorola.motobuds.appfunctions.TwsBudsInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/android/appfunctions/schema/devicestate/v1/DeviceStateMetadataResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions$getDeviceStateMetadata$2", f = "DeviceStateAppFunctions.kt", l = {}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class DeviceStateAppFunctions$getDeviceStateMetadata$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeviceStateMetadataResponse>, Object> {
    public final /* synthetic */ DeviceStateAppFunctions j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceStateAppFunctions$getDeviceStateMetadata$2(DeviceStateAppFunctions deviceStateAppFunctions, Continuation continuation) {
        super(2, continuation);
        this.j = deviceStateAppFunctions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceStateAppFunctions$getDeviceStateMetadata$2(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceStateAppFunctions$getDeviceStateMetadata$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        Log.d("DeviceStateAppFunctions", "getDeviceStateMetadata: returning metadata for Moto Buds settings");
        DeviceStateAppFunctions deviceStateAppFunctions = this.j;
        Context context = deviceStateAppFunctions.a;
        TwsBudsInterface twsBudsInterface = deviceStateAppFunctions.b;
        String strG = twsBudsInterface.g();
        boolean z = strG != null && twsBudsInterface.c(strG) == 2;
        String string = deviceStateAppFunctions.a.getString(R.string.in_ear_detection_name);
        string.getClass();
        String string2 = context.getString(R.string.in_ear_detection_hint);
        string2.getClass();
        String string3 = context.getString(R.string.in_ear_detection_purpose);
        string3.getClass();
        DeviceStateItemMetadata deviceStateItemMetadataD = deviceStateAppFunctions.d("motobuds.in_ear_detection_enabled", string, string2, string3, z, "REQUIRES_CONFIRMATION");
        String string4 = deviceStateAppFunctions.a.getString(R.string.dual_connection_name);
        string4.getClass();
        String string5 = context.getString(R.string.dual_connection_hint);
        string5.getClass();
        String string6 = context.getString(R.string.dual_connection_purpose);
        string6.getClass();
        DeviceStateItemMetadata deviceStateItemMetadataD2 = deviceStateAppFunctions.d("motobuds.dual_connection_enabled", string4, string5, string6, z, "MUST_PROVIDE_UNDO");
        String string7 = deviceStateAppFunctions.a.getString(R.string.crystal_talk_name);
        string7.getClass();
        String string8 = context.getString(R.string.crystal_talk_hint);
        string8.getClass();
        String string9 = context.getString(R.string.crystal_talk_purpose);
        string9.getClass();
        DeviceStateItemMetadata deviceStateItemMetadataD3 = deviceStateAppFunctions.d("motobuds.crystal_talk_enabled", string7, string8, string9, z, "MUST_PROVIDE_UNDO");
        String string10 = deviceStateAppFunctions.a.getString(R.string.volume_boost_name);
        string10.getClass();
        String string11 = context.getString(R.string.volume_boost_hint);
        string11.getClass();
        String string12 = context.getString(R.string.volume_boost_purpose);
        string12.getClass();
        DeviceStateItemMetadata deviceStateItemMetadataD4 = deviceStateAppFunctions.d("motobuds.volume_boost_enabled", string10, string11, string12, z, "MUST_PROVIDE_UNDO");
        String string13 = deviceStateAppFunctions.a.getString(R.string.noise_control_name);
        string13.getClass();
        String string14 = context.getString(R.string.noise_control_hint);
        string14.getClass();
        List listH = CollectionsKt.H("off", "noise_cancellation", "adaptive", "transparency");
        String string15 = context.getString(R.string.noise_control_purpose);
        string15.getClass();
        DeviceStateItemMetadata deviceStateItemMetadataC = DeviceStateAppFunctions.c(deviceStateAppFunctions, "motobuds.anc_mode", string13, string14, listH, string15, z);
        String string16 = deviceStateAppFunctions.a.getString(R.string.equalizer_name);
        string16.getClass();
        String string17 = context.getString(R.string.equalizer_hint);
        string17.getClass();
        List listH2 = CollectionsKt.H("off", "bass_boost", "vocal_boost", "brilliant_treble", "flat");
        String string18 = context.getString(R.string.equalizer_purpose);
        string18.getClass();
        List listH3 = CollectionsKt.H(deviceStateItemMetadataD, deviceStateItemMetadataD2, deviceStateItemMetadataD3, deviceStateItemMetadataD4, deviceStateItemMetadataC, DeviceStateAppFunctions.c(deviceStateAppFunctions, "motobuds.eq_preset", string16, string17, listH2, string18, z));
        if (strG != null && z) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listH3) {
                if (twsBudsInterface.d(strG, ((DeviceStateItemMetadata) obj2).a)) {
                    arrayList.add(obj2);
                }
            }
            listH3 = arrayList;
        }
        String string19 = context.getString(R.string.settings_screen_description);
        string19.getClass();
        List list = Collections.EMPTY_LIST;
        list.getClass();
        return new DeviceStateMetadataResponse(DeviceStateAppFunctions.a(deviceStateAppFunctions), null, null, CollectionsKt.G(new PerScreenMetadata(string19, "intent:#Intent;action=android.intent.action.MAIN;category=android.intent.category.LAUNCHER;package=com.motorola.motobuds;component=com.motorola.motobuds/.LandingActivity;end", list, listH3)), list);
    }
}
