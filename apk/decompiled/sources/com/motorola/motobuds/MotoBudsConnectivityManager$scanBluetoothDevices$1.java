package com.motorola.motobuds;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.content.ContextCompat;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.budslib.kmp.sdk.constant.ProfileId;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.Utils;
import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.MotoBudsConnectivityManager$scanBluetoothDevices$1", f = "MotoBudsConnectivityManager.kt", l = {329}, m = "invokeSuspend", v = 2)
final class MotoBudsConnectivityManager$scanBluetoothDevices$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MotoBudsConnectivityManager k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsConnectivityManager$scanBluetoothDevices$1(MotoBudsConnectivityManager motoBudsConnectivityManager, Continuation continuation) {
        super(2, continuation);
        this.k = motoBudsConnectivityManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudsConnectivityManager$scanBluetoothDevices$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MotoBudsConnectivityManager$scanBluetoothDevices$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:50:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:64:0x015b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x015c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF;
        int i;
        int i2;
        String strValueOf;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = this.j;
        Unit unit = Unit.a;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        this.j = 1;
        String str = MotoBudsConnectivityManager.z;
        Log.d(str, "checkUUIDS: ");
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.k;
        if (ContextCompat.a(motoBudsConnectivityManager.a, "android.permission.BLUETOOTH_CONNECT") == 0) {
            Set set = Utils.a;
            BluetoothAdapter adapter = motoBudsConnectivityManager.g().getAdapter();
            adapter.getClass();
            Set<BluetoothDevice> bondedDevices = adapter.getBondedDevices();
            if (bondedDevices == null) {
                bondedDevices = EmptySet.f;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<BluetoothDevice> it = bondedDevices.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                BluetoothDevice next = it.next();
                ScanBudsEntity scanBudsEntityF = motoBudsConnectivityManager.i().f(next);
                if (!Intrinsics.a(scanBudsEntityF.getModelId(), AssetManagerUtil.MODEL.e.b)) {
                    ParcelUuid[] uuids = next.getUuids();
                    if (uuids == null) {
                        uuids = new ParcelUuid[0];
                    }
                    int length = uuids.length;
                    while (true) {
                        if (i >= length) {
                            i2 = 16;
                            strValueOf = "NA";
                            break;
                        }
                        i2 = 16;
                        if (Intrinsics.a(uuids[i].toString(), "fc9d9fe0-4899-11ee-be56-0242ac120002")) {
                            ProfileId profileId = ProfileId.PROFILE_ID_BLE;
                            strValueOf = String.valueOf(16);
                            break;
                        }
                        i++;
                    }
                    if (Intrinsics.a(strValueOf, "NA")) {
                        ProfileId profileId2 = ProfileId.PROFILE_ID_BLE;
                        strValueOf = String.valueOf(i2);
                    }
                    StringBuilder sbT = l.t("modelId : ", scanBudsEntityF.getModelId(), " colorId = ", scanBudsEntityF.getColourCode(), " capability = ");
                    sbT.append(strValueOf);
                    Log.d(str, sbT.toString());
                    String address = next.getAddress();
                    address.getClass();
                    String modelId = scanBudsEntityF.getModelId();
                    String colourCode = scanBudsEntityF.getColourCode();
                    String address2 = next.getAddress();
                    address2.getClass();
                    ScanBudsEntity scanBudsEntity = new ScanBudsEntity(address, "", modelId, colourCode, strValueOf, address2);
                    String name = next.getName();
                    if (name != null && name.length() != 0) {
                        String alias = next.getAlias();
                        if (alias == null) {
                            alias = next.getName();
                            if (alias != null || StringsKt.B(alias)) {
                                alias = null;
                            }
                            if (alias == null) {
                                alias = "";
                            }
                        } else {
                            if (StringsKt.B(alias)) {
                                alias = null;
                            }
                            if (alias == null) {
                                alias = next.getName();
                                if (alias != null) {
                                    alias = null;
                                } else {
                                    alias = null;
                                }
                                if (alias == null) {
                                    alias = "";
                                }
                            }
                        }
                        scanBudsEntity.setDeviceName(alias);
                    }
                    arrayList.add(new Pair(next, scanBudsEntity));
                }
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                BuildersKt.c(motoBudsConnectivityManager.j, null, null, new MotoBudsConnectivityManager$updateScannedDatabase$1(motoBudsConnectivityManager, (ScanBudsEntity) ((Pair) obj2).g, null), 3);
            }
            motoBudsConnectivityManager.s();
            DefaultScheduler defaultScheduler = Dispatchers.a;
            objF = BuildersKt.f(MainDispatcherLoader.a, new MotoBudsConnectivityManager$checkUUIDS$5(arrayList, motoBudsConnectivityManager, null), this);
            if (objF != CoroutineSingletons.f) {
            }
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            return unit;
        }
        Log.d(str, "checkUUIDS: connect permission denied");
        objF = unit;
        if (objF == coroutineSingletons) {
            return coroutineSingletons;
        }
        return unit;
    }
}
