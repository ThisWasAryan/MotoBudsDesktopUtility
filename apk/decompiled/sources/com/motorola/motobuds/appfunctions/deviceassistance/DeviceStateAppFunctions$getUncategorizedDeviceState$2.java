package com.motorola.motobuds.appfunctions.deviceassistance;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateResponse;
import com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates;
import com.motorola.motobuds.R;
import com.motorola.motobuds.appfunctions.AncConfig;
import com.motorola.motobuds.appfunctions.TwsBudsInterface;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/android/appfunctions/schema/devicestate/v1/DeviceStateResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions$getUncategorizedDeviceState$2", f = "DeviceStateAppFunctions.kt", l = {}, m = "invokeSuspend", v = 2)
final class DeviceStateAppFunctions$getUncategorizedDeviceState$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeviceStateResponse>, Object> {
    public final /* synthetic */ DeviceStateAppFunctions j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceStateAppFunctions$getUncategorizedDeviceState$2(DeviceStateAppFunctions deviceStateAppFunctions, Continuation continuation) {
        super(2, continuation);
        this.j = deviceStateAppFunctions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceStateAppFunctions$getUncategorizedDeviceState$2(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceStateAppFunctions$getUncategorizedDeviceState$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        Log.d("DeviceStateAppFunctions", "getUncategorizedDeviceState: checking current buds settings state");
        DeviceStateAppFunctions deviceStateAppFunctions = this.j;
        Context context = deviceStateAppFunctions.a;
        TwsBudsInterface twsBudsInterface = deviceStateAppFunctions.b;
        String strG = twsBudsInterface.g();
        if (strG == null || twsBudsInterface.c(strG) != 2) {
            Log.w("DeviceStateAppFunctions", "getUncategorizedDeviceState: Moto Buds not connected");
            return new DeviceStateResponse(DeviceStateAppFunctions.a(deviceStateAppFunctions), EmptyList.f, "No connected Moto Buds found.");
        }
        ArrayList arrayList = new ArrayList();
        if (twsBudsInterface.d(strG, "motobuds.in_ear_detection_enabled")) {
            int i = twsBudsInterface.i(5, strG);
            String string = context.getString(R.string.in_ear_detection_name);
            string.getClass();
            arrayList.add(deviceStateAppFunctions.b("motobuds.in_ear_detection_enabled", string, String.valueOf(i == 1)));
        }
        if (twsBudsInterface.d(strG, "motobuds.dual_connection_enabled")) {
            int i2 = twsBudsInterface.i(13, strG);
            String string2 = context.getString(R.string.dual_connection_name);
            string2.getClass();
            arrayList.add(deviceStateAppFunctions.b("motobuds.dual_connection_enabled", string2, String.valueOf(i2 == 1)));
        }
        if (twsBudsInterface.d(strG, "motobuds.crystal_talk_enabled")) {
            int i3 = twsBudsInterface.i(22, strG);
            String string3 = context.getString(R.string.crystal_talk_name);
            string3.getClass();
            arrayList.add(deviceStateAppFunctions.b("motobuds.crystal_talk_enabled", string3, String.valueOf(i3 == 1)));
        }
        if (twsBudsInterface.d(strG, "motobuds.volume_boost_enabled")) {
            int i4 = twsBudsInterface.i(21, strG);
            String string4 = context.getString(R.string.volume_boost_name);
            string4.getClass();
            arrayList.add(deviceStateAppFunctions.b("motobuds.volume_boost_enabled", string4, String.valueOf(i4 == 1)));
        }
        String str2 = "off";
        if (twsBudsInterface.d(strG, "motobuds.anc_mode")) {
            AncConfig ancConfigA = twsBudsInterface.a(strG);
            if (ancConfigA == null) {
                str = null;
            } else {
                int i5 = ancConfigA.a;
                int i6 = ancConfigA.b;
                if (i5 == 0) {
                    str = "off";
                } else if (i5 == 1 && i6 == 1) {
                    str = "adaptive";
                } else if (i5 == 1) {
                    str = "noise_cancellation";
                } else if (i5 == 2) {
                    str = "transparency";
                } else {
                    str = null;
                }
            }
            if (str != null) {
                String string5 = context.getString(R.string.active_noise_cancellation_display_name);
                string5.getClass();
                arrayList.add(deviceStateAppFunctions.b("motobuds.anc_mode", string5, str));
            }
        }
        if (twsBudsInterface.d(strG, "motobuds.eq_preset")) {
            Integer numB = twsBudsInterface.b(strG);
            if (numB == null || numB.intValue() != 0) {
                if (numB != null && numB.intValue() == 1) {
                    str2 = "brilliant_treble";
                } else if (numB != null && numB.intValue() == 2) {
                    str2 = "bass_boost";
                } else if (numB != null && numB.intValue() == 3) {
                    str2 = "vocal_boost";
                } else {
                    str2 = (numB != null && numB.intValue() == 4) ? "flat" : null;
                }
            }
            if (str2 != null) {
                String string6 = context.getString(R.string.equalizer_preset_display_name);
                string6.getClass();
                arrayList.add(deviceStateAppFunctions.b("motobuds.eq_preset", string6, str2));
            }
        }
        String string7 = context.getString(R.string.tracker_screen_description);
        string7.getClass();
        return new DeviceStateResponse(DeviceStateAppFunctions.a(deviceStateAppFunctions), CollectionsKt.G(new PerScreenDeviceStates(string7, "intent:#Intent;action=android.intent.action.MAIN;category=android.intent.category.LAUNCHER;package=com.motorola.motobuds;component=com.motorola.motobuds/.LandingActivity;end", arrayList)), null);
    }
}
