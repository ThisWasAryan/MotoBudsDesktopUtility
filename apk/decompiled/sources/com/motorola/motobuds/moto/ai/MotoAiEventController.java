package com.motorola.motobuds.moto.ai;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.android.provider.MotorolaSettings;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.QuantumUtils;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.widget.WidgetUtil;
import com.motorola.uxcore.sdk.model.AllDeviceEvents;
import defpackage.e3;
import defpackage.g8;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAiEventController;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoAiEventController {
    public static final String l;
    public final BudsFeatureManager a;
    public MotoBudsPreferencesManager b;
    public DeviceClientImpl c;
    public boolean d;
    public MotoAiSdkManager e;
    public Boolean f;
    public long g;
    public final MutexImpl h;
    public final ContextScope i;
    public final MotoAiEventController$motoAiTriggerReceiver$1 j;
    public final MotoAiEventController$motoAiPromptStateListener$1 k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAiEventController$Companion;", "", "", "ACTION_TRIGGER_MOTO_AI", "Ljava/lang/String;", "PERMISSION_TRIGGER_MOTO_AI", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        l = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [com.motorola.motobuds.moto.ai.MotoAiEventController$motoAiTriggerReceiver$1] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.motorola.motobuds.moto.ai.MotoAiEventController$motoAiPromptStateListener$1] */
    public MotoAiEventController(BudsFeatureManager budsFeatureManager) {
        budsFeatureManager.getClass();
        this.a = budsFeatureManager;
        this.h = new MutexImpl();
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        this.i = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA));
        this.j = new BroadcastReceiver() { // from class: com.motorola.motobuds.moto.ai.MotoAiEventController$motoAiTriggerReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if (context != null) {
                    QuantumUtils.QuantumDeviceInfo quantumDeviceInfoC = QuantumUtils.c(context);
                    boolean z = quantumDeviceInfoC.a;
                    MotoAiEventController motoAiEventController = this.a;
                    if (z) {
                        MotoAiEventController.b(motoAiEventController, context, AllDeviceEvents.GESTURE_TRIGGER.getEvent(), quantumDeviceInfoC);
                        return;
                    }
                    MotoBudsPreferencesManager motoBudsPreferencesManager = motoAiEventController.b;
                    if (motoBudsPreferencesManager == null) {
                        Intrinsics.f("mMotoBudsPreferencesManager");
                        throw null;
                    }
                    motoBudsPreferencesManager.f().getBoolean("is_moto_ai_registered_on_device", false);
                    MotoBudsPreferencesManager motoBudsPreferencesManager2 = motoAiEventController.b;
                    if (motoBudsPreferencesManager2 == null) {
                        Intrinsics.f("mMotoBudsPreferencesManager");
                        throw null;
                    }
                    if (motoBudsPreferencesManager2.l()) {
                        MotoAiEventController.a(motoAiEventController, AllDeviceEvents.GESTURE_TRIGGER.getEvent());
                    }
                }
            }
        };
        this.k = new MotoAiPromptStateCallback() { // from class: com.motorola.motobuds.moto.ai.MotoAiEventController$motoAiPromptStateListener$1
            @Override // com.motorola.motobuds.moto.ai.MotoAiPromptStateCallback
            public final void a(boolean z) {
                boolean z2 = Logger.a;
                Log.i(Logger.Companion.a(), "In Moto Ai Prompt Status : " + z);
                MotoAiEventController motoAiEventController = this.a;
                if (!z) {
                    motoAiEventController.d = true;
                    return;
                }
                motoAiEventController.d = false;
                MotoAiSdkManager motoAiSdkManager = motoAiEventController.e;
                if (motoAiSdkManager != null) {
                    motoAiSdkManager.c();
                } else {
                    Intrinsics.f("motoAiSdkManager");
                    throw null;
                }
            }
        };
    }

    public static final void a(MotoAiEventController motoAiEventController, String str) {
        boolean z = Logger.a;
        Log.i(Logger.Companion.a(), "In handleBudsEvent() : event : " + str);
        MotoAiSdkManager motoAiSdkManager = motoAiEventController.e;
        if (motoAiSdkManager == null) {
            Intrinsics.f("motoAiSdkManager");
            throw null;
        }
        MotoAiEventController$motoAiPromptStateListener$1 motoAiEventController$motoAiPromptStateListener$1 = motoAiEventController.k;
        motoAiEventController$motoAiPromptStateListener$1.getClass();
        if (motoAiSdkManager.e == null) {
            motoAiSdkManager.e = motoAiEventController$motoAiPromptStateListener$1;
        }
        MotoAiSdkManager motoAiSdkManager2 = motoAiEventController.e;
        if (motoAiSdkManager2 != null) {
            motoAiSdkManager2.b(str, new g8(25));
        } else {
            Intrinsics.f("motoAiSdkManager");
            throw null;
        }
    }

    public static final void b(MotoAiEventController motoAiEventController, Context context, String str, QuantumUtils.QuantumDeviceInfo quantumDeviceInfo) {
        String string;
        Resources resources;
        List list = quantumDeviceInfo.c;
        if (list == null || list.isEmpty()) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f = quantumDeviceInfo.b;
        ActivityInfo activityInfo = ((ResolveInfo) list.get(0)).activityInfo;
        String str2 = activityInfo != null ? activityInfo.packageName : null;
        Bundle bundle = activityInfo != null ? activityInfo.metaData : null;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("quantum.acceptedExtras")) : null;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.f = "source";
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.f = "launch_with_action";
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        String str3 = "quantum_prompt_state";
        objectRef4.f = "quantum_prompt_state";
        String str4 = l;
        if (numValueOf == null || numValueOf.intValue() == 0) {
            Log.i(str4, "handleQuantumEvent: xmlResId is null or 0 (xmlResId=" + numValueOf + ")");
        } else {
            try {
                Context contextCreatePackageContext = context.createPackageContext(activityInfo.packageName, 3);
                XmlResourceParser xml = (contextCreatePackageContext == null || (resources = contextCreatePackageContext.getResources()) == null) ? null : resources.getXml(numValueOf.intValue());
                if (xml != null) {
                    LinkedHashMap linkedHashMapD = d(xml);
                    String str5 = (String) linkedHashMapD.get("iot_intent_action");
                    if (str5 != null) {
                        objectRef.f = str5;
                    }
                    String str6 = (String) linkedHashMapD.get("source");
                    if (str6 != null) {
                        objectRef2.f = str6;
                    }
                    String str7 = (String) linkedHashMapD.get("launch_with_action");
                    if (str7 != null) {
                        objectRef3.f = str7;
                    }
                    String str8 = (String) linkedHashMapD.get("quantum_prompt_state");
                    if (str8 == null) {
                        str8 = "quantum_prompt_state";
                    }
                    try {
                        String str9 = (String) linkedHashMapD.get("quantum_prompt_state");
                        if (str9 != null) {
                            objectRef4.f = str9;
                        }
                    } catch (Exception unused) {
                    }
                    str3 = str8;
                }
            } catch (Exception unused2) {
            }
        }
        Intent intent = new Intent((String) objectRef.f);
        intent.setPackage(str2);
        intent.putExtra((String) objectRef2.f, "BUDS");
        try {
            string = MotorolaSettings.Global.getString(context.getContentResolver(), (String) objectRef4.f);
        } catch (Exception unused3) {
            string = null;
        }
        if (Intrinsics.a(str, AllDeviceEvents.PAUSE_TRIGGER.getEvent())) {
            if ((string == null || !string.equals("open_buds")) && (string == null || !string.equals("open"))) {
                return;
            } else {
                intent.putExtra(str3, "close");
            }
        } else if (Intrinsics.a(str, AllDeviceEvents.GESTURE_TRIGGER.getEvent())) {
            if (Intrinsics.a(string, "open")) {
                Intent intent2 = new Intent((String) objectRef.f);
                intent2.setPackage(str2);
                intent2.putExtra((String) objectRef2.f, "BUDS");
                intent2.putExtra(str3, "close");
                intent2.addFlags(268435456);
                try {
                    context.startActivity(intent2);
                } catch (Exception unused4) {
                }
                BuildersKt.c(motoAiEventController.i, null, null, new MotoAiEventController$handleQuantumEvent$6(context, objectRef4, objectRef, str2, objectRef2, objectRef3, null), 3);
                return;
            }
            if (Intrinsics.a(string, "open_buds")) {
                intent.putExtra(str3, "close");
            } else {
                intent.putExtra((String) objectRef3.f, "listen_mode");
            }
        }
        intent.addFlags(805306368);
        try {
            context.startActivity(intent);
        } catch (Exception e) {
            Log.e(str4, "handleQuantumEvent: Failed to startActivity: " + e.getMessage(), e);
        }
    }

    public static LinkedHashMap d(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int eventType = xmlResourceParser.getEventType();
        String attributeValue = null;
        while (eventType != 1) {
            if (eventType != 2) {
                if (eventType != 3) {
                    if (eventType == 4 && attributeValue != null) {
                        String text = xmlResourceParser.getText();
                        text.getClass();
                        linkedHashMap.put(attributeValue, StringsKt.f0(text).toString());
                    }
                } else if (Intrinsics.a(xmlResourceParser.getName(), "string")) {
                    attributeValue = null;
                }
            } else if (Intrinsics.a(xmlResourceParser.getName(), "string")) {
                attributeValue = xmlResourceParser.getAttributeValue(null, "name");
            }
            eventType = xmlResourceParser.next();
        }
        Log.d(l, "Accepted extras = " + linkedHashMap);
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public final void c(BluetoothDevice bluetoothDevice, BudsConfig budsConfig, Context context, String str) {
        boolean z;
        QuantumUtils.QuantumDeviceInfo quantumDeviceInfoC = QuantumUtils.c(context);
        boolean z2 = quantumDeviceInfoC.a;
        if (z2) {
            z = false;
        } else {
            MotoBudsPreferencesManager motoBudsPreferencesManager = this.b;
            if (motoBudsPreferencesManager == null) {
                Intrinsics.f("mMotoBudsPreferencesManager");
                throw null;
            }
            if (motoBudsPreferencesManager.l()) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean zF = this.a.f(str, BudsFeature.AI, null);
        DeviceClientImpl deviceClientImpl = this.c;
        if (deviceClientImpl == null) {
            Intrinsics.f("mDeviceClientImpl");
            throw null;
        }
        boolean z3 = deviceClientImpl.x(bluetoothDevice.getAddress()) == 15;
        boolean z4 = Logger.a;
        Log.i(Logger.Companion.a(), "Checking In-Ear Status: isMotoAiSupported=" + z);
        if (z3 && zF) {
            if (z2 || z) {
                Log.i(Logger.Companion.a(), "Processing device: " + bluetoothDevice.getAddress() + ", BudsConfig Type: " + (budsConfig != null ? Integer.valueOf(budsConfig.getE()) : null));
                if ((budsConfig == null || budsConfig.getE() != 6) && (budsConfig == null || budsConfig.getE() != 5)) {
                    return;
                }
                DeviceClientImpl deviceClientImpl2 = this.c;
                if (deviceClientImpl2 == null) {
                    Intrinsics.f("mDeviceClientImpl");
                    throw null;
                }
                String address = bluetoothDevice.getAddress();
                address.getClass();
                InEarStatusConfig inEarStatusConfigW = deviceClientImpl2.w(address);
                if (inEarStatusConfigW == null) {
                    return;
                }
                boolean z5 = inEarStatusConfigW.b == 1;
                boolean z6 = inEarStatusConfigW.c == 1;
                boolean z7 = z5 && z6;
                MotoBudsPreferencesManager motoBudsPreferencesManager2 = this.b;
                if (motoBudsPreferencesManager2 == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                boolean z8 = motoBudsPreferencesManager2.f().getBoolean("is_moto_ai_registered_on_device", false);
                ((WidgetUtil.BudData) WidgetUtil.c.g).m(z7);
                String strA = Logger.Companion.a();
                Boolean bool = this.f;
                StringBuilder sb = new StringBuilder("Buds Status: bothInEar=");
                sb.append(z7);
                sb.append(", leftBudInEar=");
                sb.append(z5);
                sb.append(", rightBudInEar=");
                e3.C(sb, z6, ", isMotoAiRegistered=", z8, ", lastBudsInEarState=");
                sb.append(bool);
                Log.i(strA, sb.toString());
                BuildersKt.c(this.i, null, null, new MotoAiEventController$onBudsConfigChanged$1$1(this, z7, z2, context, quantumDeviceInfoC, z, null), 3);
            }
        }
    }

    public final void e(Context context) {
        if (Build.VERSION.SDK_INT >= 35) {
            Set set = Utils.a;
            if (Utils.i(context, "com.motorola.iotservice", "com.motorola.iotservice.supports_moto_gestures", "Iot Service App")) {
                boolean z = Logger.a;
                Log.i(Logger.Companion.a(), "Registering for Moto Ai Trigger Receiver ");
                context.registerReceiver(this.j, new IntentFilter("com.motorola.buds.ACTION_TRIGGER_MOTO_AI"), "com.motorola.motobuds.permission.CONNECTION_STATE", null, 2);
            }
        }
    }
}
