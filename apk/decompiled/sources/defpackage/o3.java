package defpackage;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.TextKeyListener;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.internal.NavControllerImpl;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import com.motorola.otalib.main.checkUpdate.builders.CheckRequestBuilder;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestData;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o3 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ o3(Ref.ObjectRef objectRef, BudsDetailedInfoActivity budsDetailedInfoActivity, String str, Ref.ObjectRef objectRef2) {
        this.f = 0;
        this.h = objectRef;
        this.j = budsDetailedInfoActivity;
        this.g = str;
        this.i = objectRef2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        EditText editText;
        Object failure;
        int i = this.f;
        Unit unit = Unit.a;
        Object obj2 = this.g;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        switch (i) {
            case 0:
                Ref.ObjectRef objectRef = (Ref.ObjectRef) obj5;
                final BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) obj3;
                String str = (String) obj2;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) obj4;
                View view = (View) obj;
                String str2 = BudsDetailedInfoActivity.t0;
                view.getClass();
                WeakReference weakReference = (WeakReference) objectRef.f;
                if (weakReference != null && (editText = (EditText) weakReference.get()) != null) {
                    try {
                        TextWatcher textWatcher = (TextWatcher) objectRef2.f;
                        if (textWatcher != null) {
                            editText.removeTextChangedListener(textWatcher);
                        }
                        objectRef2.f = null;
                        TextKeyListener.clear(editText.getText());
                        editText.setKeyListener(null);
                        break;
                    } catch (Exception unused) {
                    }
                }
                objectRef.f = null;
                EditText editText2 = (EditText) view.findViewById(R.id.edittext);
                editText2.setSaveEnabled(false);
                objectRef.f = new WeakReference(editText2);
                String str3 = (String) budsDetailedInfoActivity.O().C.d();
                if (str3 != null) {
                    Object obj6 = StringsKt.B(str3) ? null : str3;
                    if (obj6 != null) {
                        str = obj6;
                    }
                }
                editText2.setText(str);
                int length = str.length();
                int length2 = editText2.getText().length();
                if (length > length2) {
                    length = length2;
                }
                editText2.setSelection(length);
                TextWatcher textWatcher2 = new TextWatcher() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$showRenameDialog$1$2
                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        String str4 = BudsDetailedInfoActivity.t0;
                        BudsActivityViewModel budsActivityViewModelO = budsDetailedInfoActivity.O();
                        budsActivityViewModelO.C.k(String.valueOf(editable));
                    }

                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                    }
                };
                objectRef2.f = textWatcher2;
                editText2.addTextChangedListener(textWatcher2);
                Button button = (Button) view.findViewById(R.id.btn_cancel);
                Button button2 = (Button) view.findViewById(R.id.btn_rename);
                button.setOnClickListener(new l3(budsDetailedInfoActivity, 11));
                button2.setOnClickListener(new r3(budsDetailedInfoActivity, editText2));
                editText2.requestFocus();
                return unit;
            case 1:
                CheckRequestObj checkRequestObj = (CheckRequestObj) obj5;
                String str4 = (String) obj2;
                String str5 = (String) obj4;
                String str6 = (String) obj3;
                JsonObjectBuilder jsonObjectBuilder = (JsonObjectBuilder) obj;
                Json json = CheckRequestBuilder.a;
                jsonObjectBuilder.getClass();
                JsonElementBuildersKt.c(jsonObjectBuilder, "clientIdentity", "motorola-ota-client-app");
                String colorId = checkRequestObj.getColorId();
                if (colorId.length() == 0) {
                    colorId = "0";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "brand", colorId);
                JsonElementBuildersKt.c(jsonObjectBuilder, "buildDevice", checkRequestObj.getInternalName());
                JsonElementBuildersKt.c(jsonObjectBuilder, "otaSourceSha1", checkRequestObj.getContextKey());
                JsonElementBuildersKt.c(jsonObjectBuilder, "buildId", str4);
                JsonElementBuildersKt.c(jsonObjectBuilder, "buildDisplayId", str4 + "_" + checkRequestObj.getProduct());
                JsonElementBuildersKt.c(jsonObjectBuilder, "network", str5);
                JsonElementBuildersKt.c(jsonObjectBuilder, "provisionedTime", checkRequestObj.getProvisionedTime());
                JsonElementBuildersKt.c(jsonObjectBuilder, "colorId", checkRequestObj.getColorId());
                JsonElementBuildersKt.c(jsonObjectBuilder, "apkPackageName", checkRequestObj.getApkPackageName());
                JsonElementBuildersKt.c(jsonObjectBuilder, "apkVersion", checkRequestObj.getApkVersion());
                String otaLibVersion = checkRequestObj.getOtaLibVersion();
                if (otaLibVersion.length() == 0) {
                    otaLibVersion = "1.03.035";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "OtaLibVersion", otaLibVersion);
                JsonElementBuildersKt.c(jsonObjectBuilder, "mobileModel", checkRequestObj.getMobileModel());
                if (!StringsKt.B(checkRequestObj.getMccmnc())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc", checkRequestObj.getMccmnc());
                }
                if (!StringsKt.B(checkRequestObj.getImei())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "imei", checkRequestObj.getImei());
                }
                if (!StringsKt.B(checkRequestObj.getMccmnc2())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc2", checkRequestObj.getMccmnc2());
                }
                if (!StringsKt.B(checkRequestObj.getImei2())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "imei2", checkRequestObj.getImei2());
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "clientState", str6);
                JsonElementBuildersKt.b(jsonObjectBuilder, "assetVersion", Long.valueOf(checkRequestObj.getAssetVersion()));
                return unit;
            case 2:
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                navBackStackEntry.getClass();
                ((Ref.BooleanRef) obj5).f = true;
                ((NavControllerImpl) obj4).a((NavDestination) obj3, (Bundle) obj2, navBackStackEntry, EmptyList.f);
                return unit;
            case 3:
                Boolean bool = Boolean.FALSE;
                SqlPreparedStatement sqlPreparedStatement = (SqlPreparedStatement) obj;
                sqlPreparedStatement.getClass();
                sqlPreparedStatement.a(0, (Long) obj5);
                sqlPreparedStatement.n(1, (String) obj2);
                sqlPreparedStatement.n(2, "Notified");
                sqlPreparedStatement.n(3, "CDS");
                sqlPreparedStatement.d(4, (byte[]) obj4);
                sqlPreparedStatement.n(5, "RS_TEMP_OK");
                sqlPreparedStatement.n(6, (String) obj3);
                sqlPreparedStatement.e(7, bool);
                sqlPreparedStatement.a(8, 0L);
                return unit;
            default:
                HttpRequestData httpRequestData = (HttpRequestData) obj3;
                try {
                    ((Ref.IntRef) obj5).f = ((BufferedSource) obj4).read((ByteBuffer) obj);
                    return unit;
                } catch (Throwable th) {
                    th = th;
                    try {
                        failure = JobKt.g((CoroutineContext) obj2).R();
                        break;
                    } catch (Throwable th2) {
                        failure = new Result.Failure(th2);
                    }
                    CancellationException cancellationException = (CancellationException) (failure instanceof Result.Failure ? null : failure);
                    if (cancellationException != null) {
                        th = cancellationException;
                    }
                    if (th instanceof SocketTimeoutException) {
                        throw HttpTimeoutKt.a(httpRequestData, (IOException) th);
                    }
                    throw th;
                }
        }
    }

    public /* synthetic */ o3(Object obj, String str, Serializable serializable, String str2, int i) {
        this.f = i;
        this.h = obj;
        this.g = str;
        this.i = serializable;
        this.j = str2;
    }

    public /* synthetic */ o3(Serializable serializable, Object obj, Object obj2, Object obj3, int i) {
        this.f = i;
        this.h = serializable;
        this.i = obj;
        this.j = obj2;
        this.g = obj3;
    }
}
