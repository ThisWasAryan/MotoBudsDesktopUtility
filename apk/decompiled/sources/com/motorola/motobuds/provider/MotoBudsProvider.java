package com.motorola.motobuds.provider;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelUuid;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.features.ActionDetails;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.BudsFeaturesConfig;
import com.motorola.motobuds.features.CommandMetadata;
import com.motorola.motobuds.features.CustomAtCommand;
import com.motorola.motobuds.features.DeviceVariation;
import com.motorola.motobuds.features.FeaturesConfigManager;
import com.motorola.motobuds.ui.activity.HomeActivity;
import dagger.hilt.android.EntryPointAccessors;
import defpackage.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/provider/MotoBudsProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoBudsProvider extends ContentProvider {
    public static final UriMatcher j;
    public BudsFeatureManager f;
    public BluetoothUtils g;
    public DeviceClientImpl h;
    public final Lazy i = LazyKt.b(new o(25, this));

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u0014\u0010\u001e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0004R\u0014\u0010 \u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0004R\u0014\u0010\"\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0004R\u0014\u0010#\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0004R\u0014\u0010$\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0004R\u0014\u0010%\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0004R\u0014\u0010&\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0004R\u0014\u0010'\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0004R\u0014\u0010(\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0004R\u0014\u0010)\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u0004R\u0014\u0010*\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0004R\u0014\u0010+\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0004R\u0014\u0010,\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0004R\u0014\u0010-\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0004R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/motorola/motobuds/provider/MotoBudsProvider$Companion;", "", "", "TAG", "Ljava/lang/String;", "AUTHORITY", "PATH_COMMAND_ACTIONS", "PATH_SUPPORTED_FEATURE_DEVICES", "PATH_MODEL_IDS", "", "COMMAND_ACTIONS", "I", "SUPPORTED_FEATURE_DEVICES", "MODEL_IDS", "COMMAND_ACTIONS_PARAM", "COMMAND_ACTIONS_PARAM_MODEL_ID", "COMMAND_ACTIONS_PARAM_UUID", "SUPPORTED_FEATURE_DEVICES_PARAM", "LIVE_TRANSLATION_FEATURE_ID", "EXTRA_ERROR_CODE", "ERROR_CODE_PERMISSION_DENIED", "ERROR_CODE_MISSING_PARAMETER", "ERROR_CODE_INVALID_PARAMETER", "ERROR_CODE_NO_DATA", "ERROR_CODE_NO_BONDED_DEVICES", "COLUMN_AT_COMMAND_ARGUMENT", "COLUMN_ACTION_TYPE", "COLUMN_TARGET_PACKAGE", "COLUMN_TARGET_ACTION", "COLUMN_TARGET_CLASS", "COLUMN_EXTRAS_JSON", "COLUMN_ASSOCIATED_FEATURE", "COLUMN_SYSTEM_FEATURE_FLAG", "COLUMN_PHONE_MODEL", "COLUMN_MIN_SDK", "COLUMN_REQUIRED_METADATA_KEY", "COLUMN_DEVICE_NAME", "COLUMN_IS_CONNECTED", "COLUMN_ENABLED", "COLUMN_LAUNCH_INTENT_ACTIVITY", "COLUMN_LAUNCH_INTENT_ACTION", "COLUMN_LAUNCH_EXTRA_KEY", "COLUMN_DEVICE_ADDRESS", "COLUMN_MODEL_ID", "COLUMN_DEVICE_VARIATION", "COLUMN_UUID", "Landroid/content/UriMatcher;", "uriMatcher", "Landroid/content/UriMatcher;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        j = uriMatcher;
        uriMatcher.addURI("com.motorola.motobuds.provider", "command_actions", 1);
        uriMatcher.addURI("com.motorola.motobuds.provider", "supported_feature_devices", 2);
        uriMatcher.addURI("com.motorola.motobuds.provider", "model_ids", 3);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        Log.d("MotoBudsProvider", "delete with uri: " + uri);
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        Log.d("MotoBudsProvider", "getType with uri: " + uri);
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        Log.d("MotoBudsProvider", "insert with uri: " + uri);
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context applicationContext;
        Log.i("MotoBudsProvider", "onCreate");
        Context context = getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return false;
        }
        MotoBudsProviderEntryPoint motoBudsProviderEntryPoint = (MotoBudsProviderEntryPoint) EntryPointAccessors.a(applicationContext, MotoBudsProviderEntryPoint.class);
        this.f = motoBudsProviderEntryPoint.h();
        this.g = motoBudsProviderEntryPoint.m();
        this.h = motoBudsProviderEntryPoint.i();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:144:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:147:0x02dd A[PHI: r5
  0x02dd: PHI (r5v25 java.lang.String) = (r5v23 java.lang.String), (r5v26 java.lang.String) binds: [B:154:0x02ef, B:145:0x02da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:148:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:150:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:155:0x02f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:200:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:245:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:247:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:250:0x04fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:252:0x04ff A[PHI: r14
  0x04ff: PHI (r14v3 java.lang.String) = (r14v2 java.lang.String), (r14v2 java.lang.String), (r14v11 java.lang.String) binds: [B:244:0x04e3, B:250:0x04fb, B:251:0x04fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:255:0x0506  */
    /* JADX WARN: Code duplicated, block: B:268:0x0534  */
    /* JADX WARN: Code duplicated, block: B:271:0x0550  */
    /* JADX WARN: Code duplicated, block: B:272:0x0557  */
    /* JADX WARN: Code duplicated, block: B:274:0x055b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0562  */
    /* JADX WARN: Code duplicated, block: B:277:0x0566  */
    /* JADX WARN: Code duplicated, block: B:278:0x056d  */
    /* JADX WARN: Code duplicated, block: B:313:0x0502 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x0502 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r15v19, types: [java.util.ArrayList] */
    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        boolean z;
        String str3;
        String phoneModel;
        Integer minSdk;
        String requiredMetadataKey;
        Integer associatedFeature;
        Map<Integer, String> features;
        Context context;
        Integer associatedFeature2;
        DeviceVariation deviceVariationG;
        List<DeviceVariation> devices;
        Object next;
        boolean z2;
        EmptyList emptyList;
        ?? arrayList;
        Iterator<BluetoothDevice> it;
        boolean z3;
        String rowMarketName;
        String alias;
        String str4;
        BluetoothAdapter adapter;
        EmptyList emptyList2 = EmptyList.f;
        uri.getClass();
        Log.i("MotoBudsProvider", "Query received with uri: " + uri);
        int iMatch = j.match(uri);
        int i = 103;
        if (iMatch == 1) {
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"at_command_argument", "action_type", "target_package", "target_action", "target_class", "extras_json", "associated_feature", "system_feature_flag", "phone_model", "min_sdk", "required_metadata_key"});
            String queryParameter = uri.getQueryParameter("device_variation");
            String queryParameter2 = uri.getQueryParameter("model_id");
            uri.getQueryParameter("uuid");
            if (queryParameter == null && queryParameter2 == null) {
                Log.e("MotoBudsProvider", "Query failed: 'device_variation' or 'model_id' parameter is missing from URI.");
                Bundle bundle = new Bundle();
                bundle.putInt("error_code", 302);
                matrixCursor.setExtras(bundle);
                return matrixCursor;
            }
            ArrayList arrayList2 = new ArrayList();
            if (queryParameter != null) {
                BudsFeatureManager budsFeatureManager = this.f;
                if (budsFeatureManager == null) {
                    Intrinsics.f("budsFeatureManager");
                    throw null;
                }
                FeaturesConfigManager featuresConfigManager = budsFeatureManager.b;
                featuresConfigManager.getClass();
                if (featuresConfigManager.b == null) {
                    featuresConfigManager.f();
                }
                BudsFeaturesConfig budsFeaturesConfig = featuresConfigManager.b;
                if (budsFeaturesConfig == null || (devices = budsFeaturesConfig.getDevices()) == null) {
                    deviceVariationG = null;
                } else {
                    Iterator it2 = devices.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.a(((DeviceVariation) next).getInternalName(), queryParameter));
                    DeviceVariation deviceVariation = (DeviceVariation) next;
                    if (deviceVariation != null) {
                        deviceVariationG = featuresConfigManager.g(deviceVariation);
                    } else {
                        deviceVariationG = null;
                    }
                }
                if (deviceVariationG != null) {
                    arrayList2.add(deviceVariationG);
                }
            } else if (queryParameter2 != null) {
                BudsFeatureManager budsFeatureManager2 = this.f;
                if (budsFeatureManager2 == null) {
                    Intrinsics.f("budsFeatureManager");
                    throw null;
                }
                List listB = budsFeatureManager2.b.b(queryParameter2);
                if (!listB.isEmpty()) {
                    arrayList2.addAll(listB);
                }
            }
            if (arrayList2.isEmpty()) {
                Log.e("MotoBudsProvider", "Query failed: No variation found for variation: " + queryParameter + " or model_id: " + queryParameter2);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("error_code", 303);
                matrixCursor.setExtras(bundle2);
                return matrixCursor;
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                List<CustomAtCommand> customAtCommands = ((DeviceVariation) obj).getCustomAtCommands();
                if (customAtCommands == null) {
                    customAtCommands = emptyList2;
                }
                CollectionsKt.i(arrayList3, customAtCommands);
            }
            if (arrayList3.isEmpty()) {
                Log.e("MotoBudsProvider", "Query failed: No custom commands found for variation: " + queryParameter + " or model_id: " + queryParameter2);
                Bundle bundle3 = new Bundle();
                bundle3.putInt("error_code", 304);
                matrixCursor.setExtras(bundle3);
                return matrixCursor;
            }
            Set set = Utils.a;
            boolean zW = Utils.w();
            for (CustomAtCommand customAtCommand : CollectionsKt.k0(CollectionsKt.n0(arrayList3))) {
                ActionDetails actionDetails = customAtCommand.getActionDetails();
                CommandMetadata commandMetadata = customAtCommand.getCommandMetadata();
                if (actionDetails != null) {
                    String systemFeatureFlag = commandMetadata != null ? commandMetadata.getSystemFeatureFlag() : null;
                    if (commandMetadata != null && (associatedFeature2 = commandMetadata.getAssociatedFeature()) != null) {
                        z = associatedFeature2.intValue() == 103;
                        if (!z) {
                            String str5 = systemFeatureFlag;
                            if (commandMetadata != null || (associatedFeature = commandMetadata.getAssociatedFeature()) == null) {
                                str3 = null;
                            } else {
                                int iIntValue = associatedFeature.intValue();
                                BudsFeatureManager budsFeatureManager3 = this.f;
                                if (budsFeatureManager3 == null) {
                                    Intrinsics.f("budsFeatureManager");
                                    throw null;
                                }
                                BudsFeaturesConfig budsFeaturesConfig2 = budsFeatureManager3.b.b;
                                str3 = (budsFeaturesConfig2 == null || (features = budsFeaturesConfig2.getFeatures()) == null) ? null : features.get(Integer.valueOf(iIntValue));
                            }
                            String atCommandArgument = customAtCommand.getAtCommandArgument();
                            String actionType = actionDetails.getActionType();
                            String targetPackage = actionDetails.getTargetPackage();
                            String targetAction = actionDetails.getTargetAction();
                            String targetClass = actionDetails.getTargetClass();
                            String extrasJson = actionDetails.getExtrasJson();
                            if (commandMetadata != null) {
                                phoneModel = commandMetadata.getPhoneModel();
                            } else {
                                phoneModel = null;
                            }
                            if (commandMetadata != null) {
                                minSdk = commandMetadata.getMinSdk();
                            } else {
                                minSdk = null;
                            }
                            if (commandMetadata != null) {
                                requiredMetadataKey = commandMetadata.getRequiredMetadataKey();
                            } else {
                                requiredMetadataKey = null;
                            }
                            matrixCursor.addRow(new Object[]{atCommandArgument, actionType, targetPackage, targetAction, targetClass, extrasJson, str3, str5, phoneModel, minSdk, requiredMetadataKey});
                        } else if (getContext() != null) {
                            Set set2 = Utils.a;
                            context = getContext();
                            context.getClass();
                            if (Utils.p(context)) {
                                if (zW) {
                                    systemFeatureFlag = "com.motorola.aitranslation";
                                }
                                String str6 = systemFeatureFlag;
                                if (commandMetadata != null) {
                                    str3 = null;
                                } else {
                                    str3 = null;
                                }
                                String atCommandArgument2 = customAtCommand.getAtCommandArgument();
                                String actionType2 = actionDetails.getActionType();
                                String targetPackage2 = actionDetails.getTargetPackage();
                                String targetAction2 = actionDetails.getTargetAction();
                                String targetClass2 = actionDetails.getTargetClass();
                                String extrasJson2 = actionDetails.getExtrasJson();
                                if (commandMetadata != null) {
                                    phoneModel = commandMetadata.getPhoneModel();
                                } else {
                                    phoneModel = null;
                                }
                                if (commandMetadata != null) {
                                    minSdk = commandMetadata.getMinSdk();
                                } else {
                                    minSdk = null;
                                }
                                if (commandMetadata != null) {
                                    requiredMetadataKey = commandMetadata.getRequiredMetadataKey();
                                } else {
                                    requiredMetadataKey = null;
                                }
                                matrixCursor.addRow(new Object[]{atCommandArgument2, actionType2, targetPackage2, targetAction2, targetClass2, extrasJson2, str3, str6, phoneModel, minSdk, requiredMetadataKey});
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                    if (!z) {
                        String str7 = systemFeatureFlag;
                        if (commandMetadata != null) {
                            str3 = null;
                        } else {
                            str3 = null;
                        }
                        String atCommandArgument3 = customAtCommand.getAtCommandArgument();
                        String actionType3 = actionDetails.getActionType();
                        String targetPackage3 = actionDetails.getTargetPackage();
                        String targetAction3 = actionDetails.getTargetAction();
                        String targetClass3 = actionDetails.getTargetClass();
                        String extrasJson3 = actionDetails.getExtrasJson();
                        if (commandMetadata != null) {
                            phoneModel = commandMetadata.getPhoneModel();
                        } else {
                            phoneModel = null;
                        }
                        if (commandMetadata != null) {
                            minSdk = commandMetadata.getMinSdk();
                        } else {
                            minSdk = null;
                        }
                        if (commandMetadata != null) {
                            requiredMetadataKey = commandMetadata.getRequiredMetadataKey();
                        } else {
                            requiredMetadataKey = null;
                        }
                        matrixCursor.addRow(new Object[]{atCommandArgument3, actionType3, targetPackage3, targetAction3, targetClass3, extrasJson3, str3, str7, phoneModel, minSdk, requiredMetadataKey});
                    } else if (getContext() != null) {
                        Set set3 = Utils.a;
                        context = getContext();
                        context.getClass();
                        if (Utils.p(context)) {
                            if (zW) {
                                systemFeatureFlag = "com.motorola.aitranslation";
                            }
                            String str8 = systemFeatureFlag;
                            if (commandMetadata != null) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            String atCommandArgument4 = customAtCommand.getAtCommandArgument();
                            String actionType4 = actionDetails.getActionType();
                            String targetPackage4 = actionDetails.getTargetPackage();
                            String targetAction4 = actionDetails.getTargetAction();
                            String targetClass4 = actionDetails.getTargetClass();
                            String extrasJson4 = actionDetails.getExtrasJson();
                            if (commandMetadata != null) {
                                phoneModel = commandMetadata.getPhoneModel();
                            } else {
                                phoneModel = null;
                            }
                            if (commandMetadata != null) {
                                minSdk = commandMetadata.getMinSdk();
                            } else {
                                minSdk = null;
                            }
                            if (commandMetadata != null) {
                                requiredMetadataKey = commandMetadata.getRequiredMetadataKey();
                            } else {
                                requiredMetadataKey = null;
                            }
                            matrixCursor.addRow(new Object[]{atCommandArgument4, actionType4, targetPackage4, targetAction4, targetClass4, extrasJson4, str3, str8, phoneModel, minSdk, requiredMetadataKey});
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
            Log.i("MotoBudsProvider", "Query successful. Returning cursor with " + matrixCursor.getCount() + " custom command(s) for variation: " + queryParameter + " or model_id: " + queryParameter2);
            return matrixCursor;
        }
        int i3 = 2;
        if (iMatch != 2) {
            if (iMatch != 3) {
                Log.w("MotoBudsProvider", "Query failed: Unknown URI: " + uri);
                return null;
            }
            BudsFeatureManager budsFeatureManager4 = this.f;
            if (budsFeatureManager4 == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            ArrayList arrayListC = budsFeatureManager4.c();
            if (arrayListC == null || arrayListC.isEmpty()) {
                Log.i("MotoBudsProvider", "No devices found.");
                return new MatrixCursor(new String[]{"model_id", "device_variation", "uuid"});
            }
            MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"model_id", "device_variation", "uuid"});
            int size2 = arrayListC.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayListC.get(i4);
                i4++;
                DeviceVariation deviceVariation2 = (DeviceVariation) obj2;
                Iterator it3 = deviceVariation2.getUuids().iterator();
                while (it3.hasNext()) {
                    matrixCursor2.addRow(new String[]{deviceVariation2.getModelId(), deviceVariation2.getInternalName(), (String) it3.next()});
                }
            }
            Log.i("MotoBudsProvider", "Query successful. Returning cursor with " + matrixCursor2.getCount() + " model ID/UUID pairs.");
            return matrixCursor2;
        }
        MatrixCursor matrixCursor3 = new MatrixCursor(new String[]{"device_name", "is_connected", "enabled", "launchIntentActivity", "launchIntentAction", "launch_extra_key", "device_address"});
        Context context2 = getContext();
        if (context2 == null) {
            return null;
        }
        if (ContextCompat.a(context2, "android.permission.BLUETOOTH_CONNECT") != 0) {
            Log.e("MotoBudsProvider", "Query failed: BLUETOOTH_CONNECT permission not granted");
            Bundle bundle4 = new Bundle();
            bundle4.putInt("error_code", 301);
            matrixCursor3.setExtras(bundle4);
            return matrixCursor3;
        }
        String queryParameter3 = uri.getQueryParameter("feature_id");
        if (queryParameter3 == null || queryParameter3.length() == 0) {
            Log.e("MotoBudsProvider", "Query failed: 'feature_id' parameter is missing from URI.");
            Bundle bundle5 = new Bundle();
            bundle5.putInt("error_code", 302);
            matrixCursor3.setExtras(bundle5);
            return matrixCursor3;
        }
        Integer numD0 = StringsKt.d0(queryParameter3);
        if (numD0 == null) {
            Log.e("MotoBudsProvider", "Query failed: 'feature_id' is not a valid integer.");
            Bundle bundle6 = new Bundle();
            bundle6.putInt("error_code", 303);
            matrixCursor3.setExtras(bundle6);
            return matrixCursor3;
        }
        BluetoothManager bluetoothManager = (BluetoothManager) this.i.getValue();
        Set<BluetoothDevice> bondedDevices = (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) ? null : adapter.getBondedDevices();
        Set<BluetoothDevice> set4 = bondedDevices;
        if (set4 == null || set4.isEmpty()) {
            Log.i("MotoBudsProvider", "No bonded devices found.");
            Bundle bundle7 = new Bundle();
            bundle7.putInt("error_code", 305);
            matrixCursor3.setExtras(bundle7);
            return matrixCursor3;
        }
        Iterator<BluetoothDevice> it4 = bondedDevices.iterator();
        while (it4.hasNext()) {
            BluetoothDevice next2 = it4.next();
            BluetoothUtils bluetoothUtils = this.g;
            if (bluetoothUtils == null) {
                Intrinsics.f("bluetoothUtils");
                throw null;
            }
            next2.getClass();
            if (bluetoothUtils.j(next2)) {
                BudsFeatureManager budsFeatureManager5 = this.f;
                if (budsFeatureManager5 == null) {
                    Intrinsics.f("budsFeatureManager");
                    throw null;
                }
                if (ContextCompat.a(budsFeatureManager5.a, "android.permission.BLUETOOTH_CONNECT") != 0 ? false : budsFeatureManager5.b.e(next2, numD0.intValue())) {
                    if (this.g == null) {
                        Intrinsics.f("bluetoothUtils");
                        throw null;
                    }
                    boolean zH = BluetoothUtils.h(next2);
                    if (numD0.intValue() == i && zH) {
                        DeviceClientImpl deviceClientImpl = this.h;
                        if (deviceClientImpl == null) {
                            Intrinsics.f("twsBudsManagerClient");
                            throw null;
                        }
                        String address = next2.getAddress();
                        address.getClass();
                        if (deviceClientImpl.n(address) != i3) {
                            z2 = false;
                        } else {
                            DeviceClientImpl deviceClientImpl2 = this.h;
                            if (deviceClientImpl2 == null) {
                                Intrinsics.f("twsBudsManagerClient");
                                throw null;
                            }
                            String address2 = next2.getAddress();
                            address2.getClass();
                            PrimaryEarbud primaryEarbudY = deviceClientImpl2.y(address2);
                            Integer numValueOf = primaryEarbudY != null ? Integer.valueOf(primaryEarbudY.a) : null;
                            if (numValueOf == null) {
                                z2 = false;
                            } else {
                                DeviceClientImpl deviceClientImpl3 = this.h;
                                if (deviceClientImpl3 == null) {
                                    Intrinsics.f("twsBudsManagerClient");
                                    throw null;
                                }
                                String address3 = next2.getAddress();
                                address3.getClass();
                                ToggleConfigs toggleConfigsA = deviceClientImpl3.A(address3);
                                if ((numValueOf.intValue() == 0 ? Integer.valueOf(toggleConfigsA.b[6]) : Integer.valueOf(toggleConfigsA.c[6])).intValue() != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    BudsFeatureManager budsFeatureManager6 = this.f;
                    if (budsFeatureManager6 == null) {
                        Intrinsics.f("budsFeatureManager");
                        throw null;
                    }
                    FeaturesConfigManager featuresConfigManager2 = budsFeatureManager6.b;
                    featuresConfigManager2.getClass();
                    ArrayList arrayListD = featuresConfigManager2.d(next2);
                    if (arrayListD == null) {
                        emptyList = emptyList2;
                        it = it4;
                        z3 = true;
                    } else {
                        ParcelUuid[] uuids = next2.getUuids();
                        if (uuids != null) {
                            arrayList = new ArrayList(uuids.length);
                            emptyList = emptyList2;
                            for (ParcelUuid parcelUuid : uuids) {
                                arrayList.add(parcelUuid.toString());
                            }
                        } else {
                            emptyList = emptyList2;
                            arrayList = emptyList;
                        }
                        int size3 = arrayListD.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size3) {
                                it = it4;
                                z3 = true;
                                if (!arrayListD.isEmpty()) {
                                    rowMarketName = ((DeviceVariation) CollectionsKt.w(arrayListD)).getRowMarketName();
                                    break;
                                }
                            } else {
                                Object obj3 = arrayListD.get(i5);
                                int i6 = i5 + 1;
                                DeviceVariation deviceVariation3 = (DeviceVariation) obj3;
                                List<String> uuids2 = deviceVariation3.getUuids();
                                if (uuids2 == null || !uuids2.isEmpty()) {
                                    for (String str9 : uuids2) {
                                        int i7 = size3;
                                        if (!arrayList.isEmpty()) {
                                            Iterator it5 = arrayList.iterator();
                                            while (it5.hasNext()) {
                                                int i8 = i6;
                                                it = it4;
                                                z3 = true;
                                                if (StringsKt.w((String) it5.next(), str9, true)) {
                                                    rowMarketName = deviceVariation3.getRowMarketName();
                                                    break;
                                                }
                                                it4 = it;
                                                i6 = i8;
                                            }
                                        }
                                        size3 = i7;
                                        it4 = it4;
                                        i6 = i6;
                                    }
                                }
                                size3 = size3;
                                it4 = it4;
                                i5 = i6;
                            }
                        }
                        alias = next2.getAlias();
                        if (alias == null) {
                            alias = next2.getName();
                            if (alias != null || StringsKt.B(alias)) {
                                alias = null;
                            }
                            if (alias == null) {
                                if (rowMarketName == null) {
                                    rowMarketName = "Unknown";
                                }
                                str4 = rowMarketName;
                            } else {
                                str4 = alias;
                            }
                        } else {
                            if (StringsKt.B(alias)) {
                                alias = null;
                            }
                            if (alias == null) {
                                alias = next2.getName();
                                if (alias != null) {
                                    alias = null;
                                } else {
                                    alias = null;
                                }
                                if (alias == null) {
                                    if (rowMarketName == null) {
                                        rowMarketName = "Unknown";
                                    }
                                    str4 = rowMarketName;
                                } else {
                                    str4 = alias;
                                }
                            } else {
                                str4 = alias;
                            }
                        }
                        matrixCursor3.addRow(new String[]{str4, String.valueOf(zH), String.valueOf(z2), HomeActivity.class.getName(), "action_launch_from_feature_source", "macAddress", next2.getAddress()});
                        emptyList2 = emptyList;
                        it4 = it;
                        i = 103;
                        i3 = 2;
                    }
                    rowMarketName = null;
                    alias = next2.getAlias();
                    if (alias == null) {
                        alias = next2.getName();
                        if (alias != null) {
                            alias = null;
                        } else {
                            alias = null;
                        }
                        if (alias == null) {
                            if (rowMarketName == null) {
                                rowMarketName = "Unknown";
                            }
                            str4 = rowMarketName;
                        } else {
                            str4 = alias;
                        }
                    } else {
                        if (StringsKt.B(alias)) {
                            alias = null;
                        }
                        if (alias == null) {
                            alias = next2.getName();
                            if (alias != null) {
                                alias = null;
                            } else {
                                alias = null;
                            }
                            if (alias == null) {
                                if (rowMarketName == null) {
                                    rowMarketName = "Unknown";
                                }
                                str4 = rowMarketName;
                            } else {
                                str4 = alias;
                            }
                        } else {
                            str4 = alias;
                        }
                    }
                    matrixCursor3.addRow(new String[]{str4, String.valueOf(zH), String.valueOf(z2), HomeActivity.class.getName(), "action_launch_from_feature_source", "macAddress", next2.getAddress()});
                    emptyList2 = emptyList;
                    it4 = it;
                    i = 103;
                    i3 = 2;
                }
            }
        }
        Log.i("MotoBudsProvider", "Query successful. Returning cursor with " + matrixCursor3.getCount() + " device(s) supporting feature id: " + numD0);
        return matrixCursor3;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        Log.d("MotoBudsProvider", "update with uri: " + uri);
        return 0;
    }
}
