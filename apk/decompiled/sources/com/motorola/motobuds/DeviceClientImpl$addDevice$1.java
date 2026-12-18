package com.motorola.motobuds;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.constant.ProfileId;
import com.motorola.motobuds.clients.BudsConfigListenerClient;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.features.BudsFeaturesConfig;
import com.motorola.motobuds.features.DeviceVariation;
import defpackage.j;
import defpackage.z3;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.DeviceClientImpl$addDevice$1", f = "DeviceClientImpl.kt", l = {159}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class DeviceClientImpl$addDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ BluetoothDevice k;
    public final /* synthetic */ DeviceClientImpl l;
    public final /* synthetic */ Handler m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceClientImpl$addDevice$1(BluetoothDevice bluetoothDevice, DeviceClientImpl deviceClientImpl, Handler handler, Continuation continuation) {
        super(2, continuation);
        BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
        BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
        this.k = bluetoothDevice;
        this.l = deviceClientImpl;
        this.m = handler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
        BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
        return new DeviceClientImpl$addDevice$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceClientImpl$addDevice$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x013b A[PHI: r0
  0x013b: PHI (r0v43 com.motorola.budslib.kmp.sdk.constant.ProfileId) = (r0v41 com.motorola.budslib.kmp.sdk.constant.ProfileId), (r0v42 com.motorola.budslib.kmp.sdk.constant.ProfileId) binds: [B:43:0x0139, B:47:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x0246 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x003d, B:17:0x0081, B:19:0x0085, B:22:0x008e, B:24:0x0095, B:26:0x00cc, B:28:0x00dd, B:34:0x00e9, B:36:0x010a, B:39:0x0111, B:42:0x0135, B:45:0x013d, B:50:0x0144, B:51:0x0165, B:53:0x0184, B:55:0x018b, B:57:0x0195, B:59:0x019c, B:61:0x01c3, B:63:0x01c9, B:64:0x01d2, B:66:0x01f2, B:68:0x01fa, B:72:0x0205, B:73:0x0222, B:75:0x0228, B:77:0x0235, B:98:0x0290, B:104:0x02db, B:106:0x02e0, B:107:0x030d, B:80:0x0246, B:82:0x024c, B:85:0x025d, B:87:0x0263, B:90:0x0274, B:92:0x027a, B:108:0x0319, B:110:0x0324, B:119:0x034f, B:123:0x0377, B:125:0x037b, B:130:0x0383, B:133:0x03f4, B:136:0x0427, B:139:0x042f, B:144:0x043a, B:147:0x0473, B:113:0x0334, B:114:0x0338, B:116:0x033e, B:148:0x04a7, B:149:0x04ac, B:12:0x0051, B:14:0x0070, B:150:0x04ad, B:151:0x04b2), top: B:155:0x0039, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x024c A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x003d, B:17:0x0081, B:19:0x0085, B:22:0x008e, B:24:0x0095, B:26:0x00cc, B:28:0x00dd, B:34:0x00e9, B:36:0x010a, B:39:0x0111, B:42:0x0135, B:45:0x013d, B:50:0x0144, B:51:0x0165, B:53:0x0184, B:55:0x018b, B:57:0x0195, B:59:0x019c, B:61:0x01c3, B:63:0x01c9, B:64:0x01d2, B:66:0x01f2, B:68:0x01fa, B:72:0x0205, B:73:0x0222, B:75:0x0228, B:77:0x0235, B:98:0x0290, B:104:0x02db, B:106:0x02e0, B:107:0x030d, B:80:0x0246, B:82:0x024c, B:85:0x025d, B:87:0x0263, B:90:0x0274, B:92:0x027a, B:108:0x0319, B:110:0x0324, B:119:0x034f, B:123:0x0377, B:125:0x037b, B:130:0x0383, B:133:0x03f4, B:136:0x0427, B:139:0x042f, B:144:0x043a, B:147:0x0473, B:113:0x0334, B:114:0x0338, B:116:0x033e, B:148:0x04a7, B:149:0x04ac, B:12:0x0051, B:14:0x0070, B:150:0x04ad, B:151:0x04b2), top: B:155:0x0039, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x025c  */
    /* JADX WARN: Code duplicated, block: B:85:0x025d A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x003d, B:17:0x0081, B:19:0x0085, B:22:0x008e, B:24:0x0095, B:26:0x00cc, B:28:0x00dd, B:34:0x00e9, B:36:0x010a, B:39:0x0111, B:42:0x0135, B:45:0x013d, B:50:0x0144, B:51:0x0165, B:53:0x0184, B:55:0x018b, B:57:0x0195, B:59:0x019c, B:61:0x01c3, B:63:0x01c9, B:64:0x01d2, B:66:0x01f2, B:68:0x01fa, B:72:0x0205, B:73:0x0222, B:75:0x0228, B:77:0x0235, B:98:0x0290, B:104:0x02db, B:106:0x02e0, B:107:0x030d, B:80:0x0246, B:82:0x024c, B:85:0x025d, B:87:0x0263, B:90:0x0274, B:92:0x027a, B:108:0x0319, B:110:0x0324, B:119:0x034f, B:123:0x0377, B:125:0x037b, B:130:0x0383, B:133:0x03f4, B:136:0x0427, B:139:0x042f, B:144:0x043a, B:147:0x0473, B:113:0x0334, B:114:0x0338, B:116:0x033e, B:148:0x04a7, B:149:0x04ac, B:12:0x0051, B:14:0x0070, B:150:0x04ad, B:151:0x04b2), top: B:155:0x0039, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0263 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x003d, B:17:0x0081, B:19:0x0085, B:22:0x008e, B:24:0x0095, B:26:0x00cc, B:28:0x00dd, B:34:0x00e9, B:36:0x010a, B:39:0x0111, B:42:0x0135, B:45:0x013d, B:50:0x0144, B:51:0x0165, B:53:0x0184, B:55:0x018b, B:57:0x0195, B:59:0x019c, B:61:0x01c3, B:63:0x01c9, B:64:0x01d2, B:66:0x01f2, B:68:0x01fa, B:72:0x0205, B:73:0x0222, B:75:0x0228, B:77:0x0235, B:98:0x0290, B:104:0x02db, B:106:0x02e0, B:107:0x030d, B:80:0x0246, B:82:0x024c, B:85:0x025d, B:87:0x0263, B:90:0x0274, B:92:0x027a, B:108:0x0319, B:110:0x0324, B:119:0x034f, B:123:0x0377, B:125:0x037b, B:130:0x0383, B:133:0x03f4, B:136:0x0427, B:139:0x042f, B:144:0x043a, B:147:0x0473, B:113:0x0334, B:114:0x0338, B:116:0x033e, B:148:0x04a7, B:149:0x04ac, B:12:0x0051, B:14:0x0070, B:150:0x04ad, B:151:0x04b2), top: B:155:0x0039, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0273  */
    /* JADX WARN: Code duplicated, block: B:90:0x0274 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x003d, B:17:0x0081, B:19:0x0085, B:22:0x008e, B:24:0x0095, B:26:0x00cc, B:28:0x00dd, B:34:0x00e9, B:36:0x010a, B:39:0x0111, B:42:0x0135, B:45:0x013d, B:50:0x0144, B:51:0x0165, B:53:0x0184, B:55:0x018b, B:57:0x0195, B:59:0x019c, B:61:0x01c3, B:63:0x01c9, B:64:0x01d2, B:66:0x01f2, B:68:0x01fa, B:72:0x0205, B:73:0x0222, B:75:0x0228, B:77:0x0235, B:98:0x0290, B:104:0x02db, B:106:0x02e0, B:107:0x030d, B:80:0x0246, B:82:0x024c, B:85:0x025d, B:87:0x0263, B:90:0x0274, B:92:0x027a, B:108:0x0319, B:110:0x0324, B:119:0x034f, B:123:0x0377, B:125:0x037b, B:130:0x0383, B:133:0x03f4, B:136:0x0427, B:139:0x042f, B:144:0x043a, B:147:0x0473, B:113:0x0334, B:114:0x0338, B:116:0x033e, B:148:0x04a7, B:149:0x04ac, B:12:0x0051, B:14:0x0070, B:150:0x04ad, B:151:0x04b2), top: B:155:0x0039, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x027a A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x003d, B:17:0x0081, B:19:0x0085, B:22:0x008e, B:24:0x0095, B:26:0x00cc, B:28:0x00dd, B:34:0x00e9, B:36:0x010a, B:39:0x0111, B:42:0x0135, B:45:0x013d, B:50:0x0144, B:51:0x0165, B:53:0x0184, B:55:0x018b, B:57:0x0195, B:59:0x019c, B:61:0x01c3, B:63:0x01c9, B:64:0x01d2, B:66:0x01f2, B:68:0x01fa, B:72:0x0205, B:73:0x0222, B:75:0x0228, B:77:0x0235, B:98:0x0290, B:104:0x02db, B:106:0x02e0, B:107:0x030d, B:80:0x0246, B:82:0x024c, B:85:0x025d, B:87:0x0263, B:90:0x0274, B:92:0x027a, B:108:0x0319, B:110:0x0324, B:119:0x034f, B:123:0x0377, B:125:0x037b, B:130:0x0383, B:133:0x03f4, B:136:0x0427, B:139:0x042f, B:144:0x043a, B:147:0x0473, B:113:0x0334, B:114:0x0338, B:116:0x033e, B:148:0x04a7, B:149:0x04ac, B:12:0x0051, B:14:0x0070, B:150:0x04ad, B:151:0x04b2), top: B:155:0x0039, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x028c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objC;
        boolean z;
        List<String> uuids;
        Object next;
        String prcMarketName;
        String dolbyTuningName;
        String internalName;
        boolean z2;
        String lowerCase;
        boolean z3;
        String lowerCase2;
        String lowerCase3;
        String lowerCase4 = "";
        EmptyList emptyList = EmptyList.f;
        DeviceClientImpl deviceClientImpl = this.l;
        BluetoothDevice bluetoothDevice = this.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                boolean z4 = Logger.a;
                Log.d(Logger.Companion.a(), "[addDevice] Launching coroutine on Dispatchers.IO for " + bluetoothDevice.getAddress());
                BudsDatabaseManager budsDatabaseManager = deviceClientImpl.c;
                if (budsDatabaseManager == null) {
                    Intrinsics.f("mBudsDatabaseManager");
                    throw null;
                }
                String address = bluetoothDevice.getAddress();
                address.getClass();
                this.j = 1;
                objC = budsDatabaseManager.c(address, this);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
                objC = obj;
            }
            ScanBudsEntity scanBudsEntity = (ScanBudsEntity) objC;
            String modelId = scanBudsEntity != null ? scanBudsEntity.getModelId() : null;
            String capability = scanBudsEntity != null ? scanBudsEntity.getCapability() : null;
            boolean z5 = Logger.a;
            Log.d(Logger.Companion.a(), "[addDevice] Database lookup results for address " + bluetoothDevice.getAddress() + ": scannedBud=" + scanBudsEntity + ", modelId=" + modelId + ", dbCapability=" + capability);
            ProfileId profileId = ProfileId.PROFILE_ID_SPP;
            MotoBudsPreferencesManager motoBudsPreferencesManager = deviceClientImpl.d;
            if (motoBudsPreferencesManager == null) {
                Intrinsics.f("mMotoBudsPreferencesManager");
                throw null;
            }
            String address2 = bluetoothDevice.getAddress();
            address2.getClass();
            String string = motoBudsPreferencesManager.f().getString(address2, "");
            if (string != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    capability = string;
                }
            }
            Log.d(Logger.Companion.a(), "[addDevice] Prefs/DB profile capability for " + bluetoothDevice.getAddress() + ": capability=" + capability);
            if (capability != null && capability.length() != 0) {
                try {
                    int i2 = Integer.parseInt(capability);
                    Log.d(Logger.Companion.a(), "[addDevice] Parsing capability string: '" + capability + "' to integer value: " + i2);
                    if (i2 != 16) {
                        ProfileId profileId2 = ProfileId.PROFILE_ID_BLE_SPP;
                        if (i2 == 17) {
                            profileId = profileId2;
                        } else {
                            profileId2 = ProfileId.PROFILE_ID_BLE;
                            if (i2 == 1) {
                                profileId = profileId2;
                            }
                        }
                    }
                } catch (Exception e) {
                    boolean z6 = Logger.a;
                    Log.e(Logger.Companion.a(), "[addDevice] Error parsing capability: '" + capability + "' for device " + bluetoothDevice.getAddress(), e);
                }
            }
            boolean z7 = Logger.a;
            Log.d(Logger.Companion.a(), "[addDevice] Resolved profileId enum: " + profileId);
            DeviceVariation deviceVariationA = deviceClientImpl.t().a(bluetoothDevice);
            boolean zA = Intrinsics.a(deviceVariationA != null ? deviceVariationA.getTransportType() : null, "kmp_ble");
            Log.d(Logger.Companion.a(), "[addDevice] 1. Match via features config: matchedVariation=" + deviceVariationA + ", configKmp=" + zA + " (transportType=" + (deviceVariationA != null ? deviceVariationA.getTransportType() : null) + ")");
            boolean z8 = false;
            if (deviceVariationA == null) {
                String name = bluetoothDevice.getName();
                if (name != null) {
                    lowerCase4 = name.toLowerCase(Locale.ROOT);
                    lowerCase4.getClass();
                }
                Log.d(Logger.Companion.a(), "[addDevice] matchedVariation is null. Attempting dynamic name-based match for: '" + lowerCase4 + "'");
                if (lowerCase4.length() > 0) {
                    BudsFeaturesConfig budsFeaturesConfig = deviceClientImpl.t().b;
                    List<DeviceVariation> devices = budsFeaturesConfig != null ? budsFeaturesConfig.getDevices() : null;
                    if (devices == null) {
                        devices = emptyList;
                    }
                    Log.d(Logger.Companion.a(), "[addDevice] Total devices in featuresConfigManager list: " + devices.size());
                    Iterator it = devices.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        DeviceVariation deviceVariation = (DeviceVariation) next;
                        String rowMarketName = deviceVariation.getRowMarketName();
                        if (rowMarketName != null) {
                            String lowerCase5 = rowMarketName.toLowerCase(Locale.ROOT);
                            lowerCase5.getClass();
                            z3 = true;
                            if (!StringsKt.m(lowerCase4, lowerCase5, z8)) {
                                prcMarketName = deviceVariation.getPrcMarketName();
                                if (prcMarketName != null) {
                                    lowerCase3 = prcMarketName.toLowerCase(Locale.ROOT);
                                    lowerCase3.getClass();
                                    z3 = true;
                                    if (StringsKt.m(lowerCase4, lowerCase3, z8)) {
                                        dolbyTuningName = deviceVariation.getDolbyTuningName();
                                        if (dolbyTuningName != null) {
                                            lowerCase2 = dolbyTuningName.toLowerCase(Locale.ROOT);
                                            lowerCase2.getClass();
                                            z3 = true;
                                            if (StringsKt.m(lowerCase4, lowerCase2, z8)) {
                                                internalName = deviceVariation.getInternalName();
                                                if (internalName != null) {
                                                    lowerCase = internalName.toLowerCase(Locale.ROOT);
                                                    lowerCase.getClass();
                                                    z3 = true;
                                                    if (StringsKt.m(lowerCase4, lowerCase, z8)) {
                                                    }
                                                }
                                                z2 = z8;
                                            }
                                        } else {
                                            internalName = deviceVariation.getInternalName();
                                            if (internalName != null) {
                                                lowerCase = internalName.toLowerCase(Locale.ROOT);
                                                lowerCase.getClass();
                                                z3 = true;
                                                if (StringsKt.m(lowerCase4, lowerCase, z8)) {
                                                }
                                            }
                                            z2 = z8;
                                        }
                                    }
                                } else {
                                    dolbyTuningName = deviceVariation.getDolbyTuningName();
                                    if (dolbyTuningName != null) {
                                        lowerCase2 = dolbyTuningName.toLowerCase(Locale.ROOT);
                                        lowerCase2.getClass();
                                        z3 = true;
                                        if (StringsKt.m(lowerCase4, lowerCase2, z8)) {
                                            internalName = deviceVariation.getInternalName();
                                            if (internalName != null) {
                                                lowerCase = internalName.toLowerCase(Locale.ROOT);
                                                lowerCase.getClass();
                                                z3 = true;
                                                if (StringsKt.m(lowerCase4, lowerCase, z8)) {
                                                }
                                            }
                                            z2 = z8;
                                        }
                                    } else {
                                        internalName = deviceVariation.getInternalName();
                                        if (internalName != null) {
                                            lowerCase = internalName.toLowerCase(Locale.ROOT);
                                            lowerCase.getClass();
                                            z3 = true;
                                            if (StringsKt.m(lowerCase4, lowerCase, z8)) {
                                            }
                                        }
                                        z2 = z8;
                                    }
                                }
                            }
                            z2 = z3;
                        } else {
                            prcMarketName = deviceVariation.getPrcMarketName();
                            if (prcMarketName != null) {
                                lowerCase3 = prcMarketName.toLowerCase(Locale.ROOT);
                                lowerCase3.getClass();
                                z3 = true;
                                if (StringsKt.m(lowerCase4, lowerCase3, z8)) {
                                    dolbyTuningName = deviceVariation.getDolbyTuningName();
                                    if (dolbyTuningName != null) {
                                        lowerCase2 = dolbyTuningName.toLowerCase(Locale.ROOT);
                                        lowerCase2.getClass();
                                        z3 = true;
                                        if (StringsKt.m(lowerCase4, lowerCase2, z8)) {
                                            internalName = deviceVariation.getInternalName();
                                            if (internalName != null) {
                                                lowerCase = internalName.toLowerCase(Locale.ROOT);
                                                lowerCase.getClass();
                                                z3 = true;
                                                if (StringsKt.m(lowerCase4, lowerCase, z8)) {
                                                }
                                            }
                                            z2 = z8;
                                        }
                                    } else {
                                        internalName = deviceVariation.getInternalName();
                                        if (internalName != null) {
                                            lowerCase = internalName.toLowerCase(Locale.ROOT);
                                            lowerCase.getClass();
                                            z3 = true;
                                            if (StringsKt.m(lowerCase4, lowerCase, z8)) {
                                            }
                                        }
                                        z2 = z8;
                                    }
                                }
                                z2 = z3;
                            } else {
                                dolbyTuningName = deviceVariation.getDolbyTuningName();
                                if (dolbyTuningName != null) {
                                    lowerCase2 = dolbyTuningName.toLowerCase(Locale.ROOT);
                                    lowerCase2.getClass();
                                    z3 = true;
                                    if (StringsKt.m(lowerCase4, lowerCase2, z8)) {
                                        internalName = deviceVariation.getInternalName();
                                        if (internalName != null) {
                                            lowerCase = internalName.toLowerCase(Locale.ROOT);
                                            lowerCase.getClass();
                                            z3 = true;
                                            if (StringsKt.m(lowerCase4, lowerCase, z8)) {
                                            }
                                        }
                                        z2 = z8;
                                    }
                                    z2 = z3;
                                } else {
                                    internalName = deviceVariation.getInternalName();
                                    if (internalName != null) {
                                        lowerCase = internalName.toLowerCase(Locale.ROOT);
                                        lowerCase.getClass();
                                        z3 = true;
                                        if (StringsKt.m(lowerCase4, lowerCase, z8)) {
                                            z2 = z3;
                                        }
                                    }
                                    z2 = z8;
                                }
                            }
                        }
                        if (z2) {
                            boolean z9 = Logger.a;
                            Log.d(Logger.Companion.a(), "[addDevice] Match found in dynamic name: rowMarketName=" + deviceVariation.getRowMarketName() + ", prcMarketName=" + deviceVariation.getPrcMarketName() + ", internalName=" + deviceVariation.getInternalName());
                        }
                        if (z2) {
                            break;
                        }
                        it = it;
                        lowerCase4 = lowerCase4;
                        z8 = false;
                    }
                    deviceVariationA = (DeviceVariation) next;
                    if (deviceVariationA != null) {
                        zA = Intrinsics.a(deviceVariationA.getTransportType(), "kmp_ble");
                        boolean z10 = Logger.a;
                        Log.d(Logger.Companion.a(), "[addDevice] Dynamic match succeeded: transportType=" + deviceVariationA.getTransportType() + ", configKmp=" + zA);
                    } else {
                        boolean z11 = Logger.a;
                        Log.d(Logger.Companion.a(), "[addDevice] Dynamic name-based match found NO match.");
                    }
                } else {
                    Log.d(Logger.Companion.a(), "[addDevice] Device name is null/empty, skipping dynamic match.");
                }
            }
            if (modelId != null) {
                List listB = deviceClientImpl.t().b(modelId);
                if (!listB.isEmpty()) {
                    Iterator it2 = listB.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        if (Intrinsics.a(((DeviceVariation) it2.next()).getTransportType(), "kmp_ble")) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                boolean z12 = Logger.a;
                Log.d(Logger.Companion.a(), "[addDevice] Fallback database model-id check for '" + modelId + "': found kmp_ble=" + z);
            } else {
                z = false;
            }
            boolean z13 = zA || z || profileId == ProfileId.PROFILE_ID_BLE || profileId == ProfileId.PROFILE_ID_BLE_SPP;
            boolean z14 = Logger.a;
            Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] addDevice: Transport type calculation for " + bluetoothDevice.getAddress() + ": isBleTransport=" + z13 + " (configKmp=" + zA + ", dbKmp=" + z + ", profileId=" + profileId + ")");
            String strA = Logger.Companion.a();
            StringBuilder sb = new StringBuilder();
            sb.append("[addDevice] Route transport calculation summary: configKmp=");
            sb.append(zA);
            sb.append(", dbKmp=");
            sb.append(z);
            sb.append(", profileId=");
            sb.append(profileId);
            sb.append(" -> isBleTransport=");
            sb.append(z13);
            Log.d(strA, sb.toString());
            if (deviceVariationA == null) {
                if (modelId != null) {
                    deviceVariationA = (DeviceVariation) CollectionsKt.y(deviceClientImpl.t().b(modelId));
                    Log.d(Logger.Companion.a(), "[addDevice] Resolving finalVariation from modelId '" + modelId + "': " + deviceVariationA);
                } else {
                    deviceVariationA = null;
                }
            }
            String hexModelId = deviceVariationA != null ? deviceVariationA.getHexModelId() : null;
            List<String> list = (deviceVariationA == null || (uuids = deviceVariationA.getUuids()) == null) ? emptyList : uuids;
            String address3 = bluetoothDevice.getAddress();
            Log.d(Logger.Companion.a(), "[addDevice] Final parameters resolved: hexModelId=" + hexModelId + ", uuids=" + list + ", bleAddress=" + address3);
            address3.getClass();
            String name2 = bluetoothDevice.getName();
            if (name2 == null) {
                name2 = "Unknown";
            }
            CommonBluetoothDevice commonBluetoothDevice = new CommonBluetoothDevice(address3, name2, 0, list, hexModelId, bluetoothDevice.getAddress());
            Log.d(Logger.Companion.a(), "[addDevice] Created CommonBluetoothDevice wrapper: " + commonBluetoothDevice);
            Handler handler = this.m;
            DeviceClientImpl deviceClientImpl2 = this.l;
            BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
            BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
            handler.post(new z3(address3, deviceClientImpl2, commonBluetoothDevice));
        } catch (Throwable th) {
            boolean z15 = Logger.a;
            Log.e(Logger.Companion.a(), "[addDevice] EXCEPTION in CoroutineScope execution for device: " + bluetoothDevice.getAddress(), th);
        }
        return Unit.a;
    }
}
