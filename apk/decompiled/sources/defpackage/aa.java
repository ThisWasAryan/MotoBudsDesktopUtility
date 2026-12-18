package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import android.view.View;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactory;
import androidx.navigation.NavController;
import androidx.navigation.NavControllerViewModel;
import androidx.navigation.NavControllerViewModelKt;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import app.cash.sqldelight.db.SqlCursor;
import com.lenovo.quantum.sdk.apibridge.dataV1.DataContainer;
import com.lenovo.quantum.sdk.apibridge.dataV1.OutputData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.data.GestureOffSettings;
import com.motorola.motobuds.moto.ai.PreferencesData;
import com.motorola.motobuds.moto.ai.PreferencesResponse;
import com.motorola.motobuds.moto.ai.QiraOobeManager;
import com.motorola.otalib.OTALibrary;
import io.ktor.client.engine.okhttp.OkHttpEngine;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aa implements Function1 {
    public final /* synthetic */ int f;

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        String text;
        Object failure;
        int i = this.f;
        Unit unit = Unit.a;
        switch (i) {
            case 0:
                GestureOffSettings gestureOffSettings = (GestureOffSettings) obj;
                String str = MotoBudsPreferencesManager.d;
                gestureOffSettings.getClass();
                return gestureOffSettings.toString();
            case 1:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 2:
                NavDestination navDestination = (NavDestination) obj;
                navDestination.getClass();
                NavGraph navGraph = navDestination.h;
                if (navGraph == null || navGraph.l.c != navDestination.g.e) {
                    return null;
                }
                return navGraph;
            case 3:
                NavDestination navDestination2 = (NavDestination) obj;
                navDestination2.getClass();
                NavGraph navGraph2 = navDestination2.h;
                if (navGraph2 == null || navGraph2.l.c != navDestination2.g.e) {
                    return null;
                }
                return navGraph2;
            case 4:
                NavDestination navDestination3 = (NavDestination) obj;
                navDestination3.getClass();
                return Integer.valueOf(navDestination3.g.e);
            case 5:
                InitializerViewModelFactory initializerViewModelFactory = NavControllerViewModelKt.a;
                ((CreationExtras) obj).getClass();
                return new NavControllerViewModel();
            case 6:
                Context context2 = (Context) obj;
                context2.getClass();
                ContextWrapper contextWrapper = context2 instanceof ContextWrapper ? (ContextWrapper) context2 : null;
                if (contextWrapper != null) {
                    return contextWrapper.getBaseContext();
                }
                return null;
            case 7:
                Context context3 = (Context) obj;
                context3.getClass();
                if (context3 instanceof Activity) {
                    return (Activity) context3;
                }
                return null;
            case 8:
                NavDestination navDestination4 = (NavDestination) obj;
                navDestination4.getClass();
                return navDestination4.h;
            case 9:
                NavDestination navDestination5 = (NavDestination) obj;
                navDestination5.getClass();
                if (!(navDestination5 instanceof NavGraph)) {
                    return null;
                }
                NavGraph navGraph3 = (NavGraph) navDestination5;
                return navGraph3.l(navGraph3.l.c);
            case 10:
                View view = (View) obj;
                view.getClass();
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 11:
                View view2 = (View) obj;
                view2.getClass();
                Object tag = view2.getTag(R.id.nav_controller_view_tag);
                if (tag instanceof WeakReference) {
                    return (NavController) ((WeakReference) tag).get();
                }
                if (tag instanceof NavController) {
                    return (NavController) tag;
                }
                return null;
            case 12:
                Function1 function1 = (Function1) obj;
                function1.getClass();
                function1.i("StatusEntity");
                return unit;
            case 13:
                Function1 function2 = (Function1) obj;
                function2.getClass();
                function2.i("VersionEntity");
                return unit;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                Function1 function3 = (Function1) obj;
                function3.getClass();
                function3.i("VersionEntity");
                return unit;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                Function1 function4 = (Function1) obj;
                function4.getClass();
                function4.i("StatusEntity");
                return unit;
            case 16:
                Function1 function5 = (Function1) obj;
                function5.getClass();
                function5.i("VersionEntity");
                return unit;
            case 17:
                Function1 function6 = (Function1) obj;
                function6.getClass();
                function6.i("VersionEntity");
                return unit;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                Function1 function7 = (Function1) obj;
                function7.getClass();
                function7.i("StatusEntity");
                return unit;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                SqlCursor sqlCursor = (SqlCursor) obj;
                sqlCursor.getClass();
                String string = sqlCursor.getString(0);
                string.getClass();
                return string;
            case 20:
                JsonBuilder jsonBuilder = (JsonBuilder) obj;
                Set set = OTALibrary.h;
                jsonBuilder.getClass();
                jsonBuilder.b = true;
                jsonBuilder.d = true;
                jsonBuilder.a = true;
                return unit;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                OkHttpClient.Builder builder = (OkHttpClient.Builder) obj;
                builder.getClass();
                builder.i = false;
                builder.j = false;
                builder.f = true;
                return unit;
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                Lazy lazy = OkHttpEngine.o;
                ((OkHttpClient) obj).getClass();
                return unit;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                return StringsKt.F(2, UStringsKt.a(((Byte) obj).byteValue()));
            case 24:
                return StringsKt.F(2, UStringsKt.a(((Byte) obj).byteValue()));
            case 25:
                int iByteValue = ((Byte) obj).byteValue() & 255;
                return iByteValue > 57 ? String.valueOf(iByteValue - 48) : String.valueOf((char) iByteValue);
            case 26:
                int iByteValue2 = ((Byte) obj).byteValue() & 255;
                CharsKt.b(16);
                String string2 = Integer.toString(iByteValue2, 16);
                string2.getClass();
                return StringsKt.F(2, string2);
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                int iByteValue3 = ((Byte) obj).byteValue() & 255;
                CharsKt.b(16);
                String string3 = Integer.toString(iByteValue3, 16);
                string3.getClass();
                return StringsKt.F(2, string3);
            case 28:
                JsonBuilder jsonBuilder2 = (JsonBuilder) obj;
                String str2 = QiraOobeManager.d;
                jsonBuilder2.getClass();
                jsonBuilder2.b = true;
                jsonBuilder2.c = true;
                return unit;
            default:
                OutputData outputData = (OutputData) obj;
                String str3 = QiraOobeManager.d;
                outputData.getClass();
                String str4 = QiraOobeManager.d;
                if (!"complete".equalsIgnoreCase(outputData.getStatus())) {
                    Log.w(str4, "QiraOobeManager: Output status is not complete ('" + outputData.getStatus() + "')");
                    return null;
                }
                DataContainer data = outputData.getData();
                if (data != null && (text = data.getText()) != null) {
                    if (StringsKt.B(text)) {
                        text = null;
                    }
                    if (text != null) {
                        try {
                            Json json = QiraOobeManager.e;
                            json.getClass();
                            PreferencesData preferencesData = ((PreferencesResponse) json.a(PreferencesResponse.INSTANCE.serializer(), text)).b;
                            failure = preferencesData != null ? preferencesData.a : null;
                            break;
                        } catch (Throwable th) {
                            failure = new Result.Failure(th);
                        }
                        Throwable thA = Result.a(failure);
                        if (thA != null) {
                            try {
                                Log.w(str4, "QiraOobeManager: Kotlinx deserialization fallback triggered: " + thA.getMessage());
                                JSONObject jSONObjectOptJSONObject = new JSONObject(text).optJSONObject("prefs");
                                failure = (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("oobeCompleted")) ? Boolean.valueOf(jSONObjectOptJSONObject.getBoolean("oobeCompleted")) : null;
                            } catch (Throwable th2) {
                                failure = new Result.Failure(th2);
                            }
                            break;
                        }
                        Throwable thA2 = Result.a(failure);
                        if (thA2 != null) {
                            Log.e(str4, "QiraOobeManager: JSON decoding failed for response: ".concat(text), thA2);
                        }
                        return (Boolean) (failure instanceof Result.Failure ? null : failure);
                    }
                }
                Log.w(str4, "QiraOobeManager: Output data text is null or blank");
                return null;
        }
    }

    public /* synthetic */ aa(int i) {
        this.f = i;
    }
}
