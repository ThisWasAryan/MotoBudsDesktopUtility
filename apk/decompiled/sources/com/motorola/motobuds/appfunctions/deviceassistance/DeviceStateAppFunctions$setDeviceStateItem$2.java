package com.motorola.motobuds.appfunctions.deviceassistance;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams;
import com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemResponse;
import com.motorola.motobuds.R;
import com.motorola.motobuds.appfunctions.AncConfig;
import com.motorola.motobuds.appfunctions.TwsBudsInterface;
import defpackage.j;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/android/appfunctions/schema/devicestate/v1/SetDeviceStateItemResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions$setDeviceStateItem$2", f = "DeviceStateAppFunctions.kt", l = {}, m = "invokeSuspend", v = 2)
final class DeviceStateAppFunctions$setDeviceStateItem$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SetDeviceStateItemResponse>, Object> {
    public final /* synthetic */ SetDeviceStateItemParams j;
    public final /* synthetic */ DeviceStateAppFunctions k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceStateAppFunctions$setDeviceStateItem$2(SetDeviceStateItemParams setDeviceStateItemParams, DeviceStateAppFunctions deviceStateAppFunctions, Continuation continuation) {
        super(2, continuation);
        this.j = setDeviceStateItemParams;
        this.k = deviceStateAppFunctions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceStateAppFunctions$setDeviceStateItem$2(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceStateAppFunctions$setDeviceStateItem$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:104:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:109:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:112:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:113:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:115:0x0304  */
    /* JADX WARN: Code duplicated, block: B:116:0x0307  */
    /* JADX WARN: Code duplicated, block: B:118:0x030d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0315  */
    /* JADX WARN: Code duplicated, block: B:122:0x033b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0341  */
    /* JADX WARN: Code duplicated, block: B:125:0x0362  */
    /* JADX WARN: Code duplicated, block: B:126:0x037c  */
    /* JADX WARN: Code duplicated, block: B:45:0x013f  */
    /* JADX WARN: Code duplicated, block: B:49:0x017a  */
    /* JADX WARN: Code duplicated, block: B:54:0x019f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0201  */
    /* JADX WARN: Code duplicated, block: B:82:0x0224  */
    /* JADX WARN: Code duplicated, block: B:83:0x0227  */
    /* JADX WARN: Code duplicated, block: B:98:0x0277 A[PHI: r20
  0x0277: PHI (r20v10 java.lang.Object) = 
  (r20v3 java.lang.Object)
  (r20v4 java.lang.Object)
  (r20v5 java.lang.Object)
  (r20v7 java.lang.Object)
  (r20v8 java.lang.Object)
  (r20v11 java.lang.Object)
 binds: [B:97:0x0275, B:94:0x026c, B:91:0x0263, B:88:0x025a, B:56:0x01b1, B:21:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x0293 A[PHI: r20
  0x0293: PHI (r20v6 java.lang.Object) = (r20v3 java.lang.Object), (r20v4 java.lang.Object), (r20v5 java.lang.Object), (r20v7 java.lang.Object) binds: [B:97:0x0275, B:94:0x026c, B:91:0x0263, B:88:0x025a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x0315, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x0341, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x0362, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        SetDeviceStateItemResponse setDeviceStateItemResponse;
        String str;
        String string;
        boolean z;
        int i;
        int iH;
        int i2;
        Integer numB;
        Pair pair;
        Pair pair2;
        int iIntValue;
        int iIntValue2;
        AncConfig ancConfigA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        SetDeviceStateItemParams setDeviceStateItemParams = this.j;
        String str2 = setDeviceStateItemParams.a;
        String str3 = setDeviceStateItemParams.c;
        Log.d("DeviceStateAppFunctions", "setDeviceStateItem: key=" + str2 + ", value=" + str3);
        DeviceStateAppFunctions deviceStateAppFunctions = this.k;
        Context context = deviceStateAppFunctions.a;
        TwsBudsInterface twsBudsInterface = deviceStateAppFunctions.b;
        Integer num = (Integer) DeviceStateAppFunctions.c.get(str2);
        String string2 = context.getString(num != null ? num.intValue() : R.string.err_not_connected_fallback);
        string2.getClass();
        Integer num2 = (Integer) DeviceStateAppFunctions.d.get(str2);
        String string3 = context.getString(num2 != null ? num2.intValue() : R.string.err_unavailable_fallback);
        string3.getClass();
        String strG = twsBudsInterface.g();
        if (strG == null || twsBudsInterface.c(strG) != 2) {
            obj2 = "motobuds.anc_mode";
            Log.e("DeviceStateAppFunctions", "setDeviceStateItem: Moto Buds not connected for key ".concat(str2));
            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, string2, false);
        } else {
            if (twsBudsInterface.d(strG, str2)) {
                switch (str2.hashCode()) {
                    case -1919030316:
                        obj2 = "motobuds.anc_mode";
                        if (!str2.equals("motobuds.dual_connection_enabled")) {
                            Log.e("DeviceStateAppFunctions", "setDeviceStateItem: unknown key = ".concat(str2));
                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_invalid_setting_key, str2), false);
                        } else {
                            String lowerCase = str3.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            string = StringsKt.f0(lowerCase).toString();
                            if (Intrinsics.a(string, "true") || Intrinsics.a(string, "false")) {
                                z = Boolean.parseBoolean(string);
                                switch (str2) {
                                    case "motobuds.dual_connection_enabled":
                                        i = 13;
                                        break;
                                    case "motobuds.volume_boost_enabled":
                                        i = 21;
                                        break;
                                    case "motobuds.in_ear_detection_enabled":
                                        i = 5;
                                        break;
                                    case "motobuds.crystal_talk_enabled":
                                        i = 22;
                                        break;
                                    default:
                                        if (str2.equals("motobuds.dual_connection_enabled")) {
                                            i = 13;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                }
                                if (twsBudsInterface.i(i, strG) != z) {
                                    iH = twsBudsInterface.h(strG, i, z ? 1 : 0);
                                    if (iH != 0) {
                                        Log.e("DeviceStateAppFunctions", "setDeviceStateItem: failed to set config state with status code: " + iH);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, string3, false);
                                    } else {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: successfully set " + str2 + " to " + z);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                } else {
                                    Log.i("DeviceStateAppFunctions", "setDeviceStateItem: Toggle " + str2 + " is already set to " + z + " (No-Op)");
                                    setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                }
                            } else {
                                Log.e("DeviceStateAppFunctions", "setDeviceStateItem: invalid boolean value for toggle key " + str2 + ": " + str3);
                                setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_invalid_toggle_value, str2, str3), false);
                            }
                        }
                        break;
                    case -1806107761:
                        obj2 = "motobuds.anc_mode";
                        if (!str2.equals("motobuds.volume_boost_enabled")) {
                            Log.e("DeviceStateAppFunctions", "setDeviceStateItem: unknown key = ".concat(str2));
                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_invalid_setting_key, str2), false);
                        } else {
                            String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                            lowerCase2.getClass();
                            string = StringsKt.f0(lowerCase2).toString();
                            if (Intrinsics.a(string, "true")) {
                                z = Boolean.parseBoolean(string);
                                switch (str2) {
                                    case -1919030316:
                                        if (str2.equals("motobuds.dual_connection_enabled")) {
                                            i = 13;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1806107761:
                                        if (str2.equals("motobuds.volume_boost_enabled")) {
                                            i = 21;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1692247789:
                                        if (str2.equals("motobuds.in_ear_detection_enabled")) {
                                            i = 5;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1270874522:
                                        if (str2.equals("motobuds.crystal_talk_enabled")) {
                                            i = 22;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    default:
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                }
                                if (twsBudsInterface.i(i, strG) != z) {
                                    iH = twsBudsInterface.h(strG, i, z ? 1 : 0);
                                    if (iH != 0) {
                                        Log.e("DeviceStateAppFunctions", "setDeviceStateItem: failed to set config state with status code: " + iH);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, string3, false);
                                    } else {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: successfully set " + str2 + " to " + z);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                } else {
                                    Log.i("DeviceStateAppFunctions", "setDeviceStateItem: Toggle " + str2 + " is already set to " + z + " (No-Op)");
                                    setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                }
                            } else {
                                z = Boolean.parseBoolean(string);
                                switch (str2) {
                                    case -1919030316:
                                        if (str2.equals("motobuds.dual_connection_enabled")) {
                                            i = 13;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1806107761:
                                        if (str2.equals("motobuds.volume_boost_enabled")) {
                                            i = 21;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1692247789:
                                        if (str2.equals("motobuds.in_ear_detection_enabled")) {
                                            i = 5;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1270874522:
                                        if (str2.equals("motobuds.crystal_talk_enabled")) {
                                            i = 22;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    default:
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                }
                                if (twsBudsInterface.i(i, strG) != z) {
                                    iH = twsBudsInterface.h(strG, i, z ? 1 : 0);
                                    if (iH != 0) {
                                        Log.e("DeviceStateAppFunctions", "setDeviceStateItem: failed to set config state with status code: " + iH);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, string3, false);
                                    } else {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: successfully set " + str2 + " to " + z);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                } else {
                                    Log.i("DeviceStateAppFunctions", "setDeviceStateItem: Toggle " + str2 + " is already set to " + z + " (No-Op)");
                                    setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                }
                            }
                        }
                        break;
                    case -1692247789:
                        obj2 = "motobuds.anc_mode";
                        if (!str2.equals("motobuds.in_ear_detection_enabled")) {
                            Log.e("DeviceStateAppFunctions", "setDeviceStateItem: unknown key = ".concat(str2));
                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_invalid_setting_key, str2), false);
                        } else {
                            String lowerCase3 = str3.toLowerCase(Locale.ROOT);
                            lowerCase3.getClass();
                            string = StringsKt.f0(lowerCase3).toString();
                            if (Intrinsics.a(string, "true")) {
                                z = Boolean.parseBoolean(string);
                                switch (str2) {
                                    case -1919030316:
                                        if (str2.equals("motobuds.dual_connection_enabled")) {
                                            i = 13;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1806107761:
                                        if (str2.equals("motobuds.volume_boost_enabled")) {
                                            i = 21;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1692247789:
                                        if (str2.equals("motobuds.in_ear_detection_enabled")) {
                                            i = 5;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1270874522:
                                        if (str2.equals("motobuds.crystal_talk_enabled")) {
                                            i = 22;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    default:
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                }
                                if (twsBudsInterface.i(i, strG) != z) {
                                    iH = twsBudsInterface.h(strG, i, z ? 1 : 0);
                                    if (iH != 0) {
                                        Log.e("DeviceStateAppFunctions", "setDeviceStateItem: failed to set config state with status code: " + iH);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, string3, false);
                                    } else {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: successfully set " + str2 + " to " + z);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                } else {
                                    Log.i("DeviceStateAppFunctions", "setDeviceStateItem: Toggle " + str2 + " is already set to " + z + " (No-Op)");
                                    setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                }
                            } else {
                                z = Boolean.parseBoolean(string);
                                switch (str2) {
                                    case -1919030316:
                                        if (str2.equals("motobuds.dual_connection_enabled")) {
                                            i = 13;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1806107761:
                                        if (str2.equals("motobuds.volume_boost_enabled")) {
                                            i = 21;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1692247789:
                                        if (str2.equals("motobuds.in_ear_detection_enabled")) {
                                            i = 5;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1270874522:
                                        if (str2.equals("motobuds.crystal_talk_enabled")) {
                                            i = 22;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    default:
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                }
                                if (twsBudsInterface.i(i, strG) != z) {
                                    iH = twsBudsInterface.h(strG, i, z ? 1 : 0);
                                    if (iH != 0) {
                                        Log.e("DeviceStateAppFunctions", "setDeviceStateItem: failed to set config state with status code: " + iH);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, string3, false);
                                    } else {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: successfully set " + str2 + " to " + z);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                } else {
                                    Log.i("DeviceStateAppFunctions", "setDeviceStateItem: Toggle " + str2 + " is already set to " + z + " (No-Op)");
                                    setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                }
                            }
                        }
                        break;
                    case -1270874522:
                        obj2 = "motobuds.anc_mode";
                        if (!str2.equals("motobuds.crystal_talk_enabled")) {
                            Log.e("DeviceStateAppFunctions", "setDeviceStateItem: unknown key = ".concat(str2));
                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_invalid_setting_key, str2), false);
                        } else {
                            String lowerCase4 = str3.toLowerCase(Locale.ROOT);
                            lowerCase4.getClass();
                            string = StringsKt.f0(lowerCase4).toString();
                            if (Intrinsics.a(string, "true")) {
                                z = Boolean.parseBoolean(string);
                                switch (str2) {
                                    case -1919030316:
                                        if (str2.equals("motobuds.dual_connection_enabled")) {
                                            i = 13;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1806107761:
                                        if (str2.equals("motobuds.volume_boost_enabled")) {
                                            i = 21;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1692247789:
                                        if (str2.equals("motobuds.in_ear_detection_enabled")) {
                                            i = 5;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1270874522:
                                        if (str2.equals("motobuds.crystal_talk_enabled")) {
                                            i = 22;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    default:
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                }
                                if (twsBudsInterface.i(i, strG) != z) {
                                    iH = twsBudsInterface.h(strG, i, z ? 1 : 0);
                                    if (iH != 0) {
                                        Log.e("DeviceStateAppFunctions", "setDeviceStateItem: failed to set config state with status code: " + iH);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, string3, false);
                                    } else {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: successfully set " + str2 + " to " + z);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                } else {
                                    Log.i("DeviceStateAppFunctions", "setDeviceStateItem: Toggle " + str2 + " is already set to " + z + " (No-Op)");
                                    setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                }
                            } else {
                                z = Boolean.parseBoolean(string);
                                switch (str2) {
                                    case -1919030316:
                                        if (str2.equals("motobuds.dual_connection_enabled")) {
                                            i = 13;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1806107761:
                                        if (str2.equals("motobuds.volume_boost_enabled")) {
                                            i = 21;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1692247789:
                                        if (str2.equals("motobuds.in_ear_detection_enabled")) {
                                            i = 5;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    case -1270874522:
                                        if (str2.equals("motobuds.crystal_talk_enabled")) {
                                            i = 22;
                                            break;
                                        }
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                    default:
                                        j.m("Unexpected toggle key: ".concat(str2));
                                        return null;
                                }
                                if (twsBudsInterface.i(i, strG) != z) {
                                    iH = twsBudsInterface.h(strG, i, z ? 1 : 0);
                                    if (iH != 0) {
                                        Log.e("DeviceStateAppFunctions", "setDeviceStateItem: failed to set config state with status code: " + iH);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, string3, false);
                                    } else {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: successfully set " + str2 + " to " + z);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                } else {
                                    Log.i("DeviceStateAppFunctions", "setDeviceStateItem: Toggle " + str2 + " is already set to " + z + " (No-Op)");
                                    setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                }
                            }
                        }
                        break;
                    case -628752413:
                        obj2 = "motobuds.anc_mode";
                        if (str2.equals("motobuds.eq_preset")) {
                            String lowerCase5 = str3.toLowerCase(Locale.ROOT);
                            lowerCase5.getClass();
                            switch (StringsKt.f0(lowerCase5).toString()) {
                                case "brilliant_treble":
                                    i2 = 1;
                                    numB = twsBudsInterface.b(strG);
                                    if (numB == null && numB.intValue() == i2) {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: EQ preset " + str3 + " is already active (No-Op)");
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    } else {
                                        twsBudsInterface.f(i2, strG);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                    break;
                                case "bass_boost":
                                    i2 = 2;
                                    numB = twsBudsInterface.b(strG);
                                    if (numB == null) {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: EQ preset " + str3 + " is already active (No-Op)");
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    } else {
                                        twsBudsInterface.f(i2, strG);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                    break;
                                case "off":
                                    i2 = 0;
                                    numB = twsBudsInterface.b(strG);
                                    if (numB == null) {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: EQ preset " + str3 + " is already active (No-Op)");
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    } else {
                                        twsBudsInterface.f(i2, strG);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                    break;
                                case "flat":
                                    i2 = 4;
                                    numB = twsBudsInterface.b(strG);
                                    if (numB == null) {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: EQ preset " + str3 + " is already active (No-Op)");
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    } else {
                                        twsBudsInterface.f(i2, strG);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                    break;
                                case "vocal_boost":
                                    i2 = 3;
                                    numB = twsBudsInterface.b(strG);
                                    if (numB == null) {
                                        Log.i("DeviceStateAppFunctions", "setDeviceStateItem: EQ preset " + str3 + " is already active (No-Op)");
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    } else {
                                        twsBudsInterface.f(i2, strG);
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                    }
                                    break;
                                default:
                                    Log.e("DeviceStateAppFunctions", "setDeviceStateItem: unsupported EQ preset value: ".concat(str3));
                                    setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_unsupported_eq_preset, str3), false);
                                    break;
                            }
                        } else {
                            Log.e("DeviceStateAppFunctions", "setDeviceStateItem: unknown key = ".concat(str2));
                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_invalid_setting_key, str2), false);
                            break;
                        }
                        break;
                    case -272686533:
                        if (str2.equals("motobuds.anc_mode")) {
                            if (twsBudsInterface.k(strG)) {
                                obj2 = "motobuds.anc_mode";
                                String lowerCase6 = str3.toLowerCase(Locale.ROOT);
                                lowerCase6.getClass();
                                switch (StringsKt.f0(lowerCase6).toString()) {
                                    case "transparency":
                                        pair = new Pair(2, 0);
                                        iIntValue = ((Number) pair.f).intValue();
                                        iIntValue2 = ((Number) pair.g).intValue();
                                        ancConfigA = twsBudsInterface.a(strG);
                                        if (ancConfigA != null && ancConfigA.a == iIntValue && ancConfigA.b == iIntValue2) {
                                            Log.i("DeviceStateAppFunctions", "setDeviceStateItem: ANC mode " + str3 + " is already active (No-Op)");
                                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                        } else {
                                            twsBudsInterface.e(strG, iIntValue, iIntValue2);
                                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                        }
                                        break;
                                    case "noise_cancellation":
                                        pair2 = new Pair(1, 3);
                                        pair = pair2;
                                        iIntValue = ((Number) pair.f).intValue();
                                        iIntValue2 = ((Number) pair.g).intValue();
                                        ancConfigA = twsBudsInterface.a(strG);
                                        if (ancConfigA != null) {
                                            twsBudsInterface.e(strG, iIntValue, iIntValue2);
                                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                        } else {
                                            twsBudsInterface.e(strG, iIntValue, iIntValue2);
                                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                        }
                                        break;
                                    case "adaptive":
                                        pair2 = new Pair(1, 1);
                                        pair = pair2;
                                        iIntValue = ((Number) pair.f).intValue();
                                        iIntValue2 = ((Number) pair.g).intValue();
                                        ancConfigA = twsBudsInterface.a(strG);
                                        if (ancConfigA != null) {
                                            twsBudsInterface.e(strG, iIntValue, iIntValue2);
                                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                        } else {
                                            twsBudsInterface.e(strG, iIntValue, iIntValue2);
                                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                        }
                                        break;
                                    case "off":
                                        pair = new Pair(0, 0);
                                        iIntValue = ((Number) pair.f).intValue();
                                        iIntValue2 = ((Number) pair.g).intValue();
                                        ancConfigA = twsBudsInterface.a(strG);
                                        if (ancConfigA != null) {
                                            twsBudsInterface.e(strG, iIntValue, iIntValue2);
                                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                        } else {
                                            twsBudsInterface.e(strG, iIntValue, iIntValue2);
                                            setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, null, true);
                                        }
                                        break;
                                    default:
                                        Log.e("DeviceStateAppFunctions", "setDeviceStateItem: unsupported ANC mode value: ".concat(str3));
                                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_unsupported_anc_mode, str3), false);
                                        break;
                                }
                            } else {
                                Log.e("DeviceStateAppFunctions", "setDeviceStateItem: buds are not in ear for ANC configuration");
                                setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.noise_cancellation_error), false);
                                break;
                            }
                        }
                    default:
                        obj2 = "motobuds.anc_mode";
                        Log.e("DeviceStateAppFunctions", "setDeviceStateItem: unknown key = ".concat(str2));
                        setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_invalid_setting_key, str2), false);
                        break;
                }
            } else {
                Log.e("DeviceStateAppFunctions", "setDeviceStateItem: feature " + str2 + " is not supported on this model");
                setDeviceStateItemResponse = new SetDeviceStateItemResponse(str3, context.getString(R.string.err_unsupported_feature), false);
            }
            obj2 = "motobuds.anc_mode";
        }
        String strG2 = twsBudsInterface.g();
        if (strG2 != null) {
            switch (str2.hashCode()) {
                case -1919030316:
                    str = !str2.equals("motobuds.dual_connection_enabled") ? "unknown" : "dual_cn";
                    break;
                case -1806107761:
                    str = !str2.equals("motobuds.volume_boost_enabled") ? "unknown" : "vol_boost";
                    break;
                case -1692247789:
                    str = !str2.equals("motobuds.in_ear_detection_enabled") ? "unknown" : "in_ear";
                    break;
                case -1270874522:
                    str = !str2.equals("motobuds.crystal_talk_enabled") ? "unknown" : "crtk";
                    break;
                case -628752413:
                    str = !str2.equals("motobuds.eq_preset") ? "unknown" : "eq_preset";
                    break;
                case -272686533:
                    str = !str2.equals(obj2) ? "unknown" : "noise_ctrl";
                    break;
                default:
                    str = "unknown";
                    break;
            }
            if (!str.equals("unknown")) {
                twsBudsInterface.j(strG2, str, setDeviceStateItemResponse.a);
            }
        }
        return setDeviceStateItemResponse;
    }
}
