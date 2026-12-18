package defpackage;

import android.bluetooth.BluetoothDevice;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.TextKeyListener;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.fragment.FragmentNavigator;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import com.motorola.otalib.main.checkUpdate.builders.CheckRequestBuilder;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.http.ContentType;
import io.ktor.http.content.OutgoingContent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n3 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ n3(int i, Object obj, Object obj2, Object obj3) {
        this.f = i;
        this.h = obj;
        this.g = obj2;
        this.i = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        EditText editText;
        String string;
        int i = this.f;
        boolean z = false;
        int i2 = 1;
        Unit unit = Unit.a;
        Object obj2 = this.i;
        Object obj3 = this.g;
        Object obj4 = this.h;
        switch (i) {
            case 0:
                BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) obj3;
                View view = (View) obj;
                String str = BudsDetailedInfoActivity.t0;
                view.getClass();
                TextView textView = (TextView) view.findViewById(R.id.remove_title);
                MaterialButton materialButton = (MaterialButton) view.findViewById(R.id.remove_button);
                MaterialButton materialButton2 = (MaterialButton) view.findViewById(R.id.cancel_button);
                textView.setText((String) obj4);
                materialButton.setOnClickListener(new p2(budsDetailedInfoActivity, i2, (BluetoothDevice) obj2));
                materialButton2.setOnClickListener(new l3(budsDetailedInfoActivity, 10));
                return unit;
            case 1:
                Ref.ObjectRef objectRef = (Ref.ObjectRef) obj4;
                final BudsDetailedInfoActivity budsDetailedInfoActivity2 = (BudsDetailedInfoActivity) obj3;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) obj2;
                View view2 = (View) obj;
                String str2 = BudsDetailedInfoActivity.t0;
                view2.getClass();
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
                final Button button = (Button) view2.findViewById(R.id.npsDialogBtn);
                ImageView imageView = (ImageView) view2.findViewById(R.id.iconCancel);
                final EditText editText2 = (EditText) view2.findViewById(R.id.editText);
                editText2.setSaveEnabled(false);
                objectRef.f = new WeakReference(editText2);
                final TextView textView2 = (TextView) view2.findViewById(R.id.fakeHint);
                final CardView cardView = (CardView) view2.findViewById(R.id.borderView);
                String str3 = (String) budsDetailedInfoActivity2.Q().n1.g;
                String str4 = (String) budsDetailedInfoActivity2.Q().p1.g;
                boolean z2 = (budsDetailedInfoActivity2.getResources().getConfiguration().uiMode & 48) == 32;
                final int iA = BudsAccentColorManager.a(str3, str4, z2);
                final int iF = ColorUtils.f(iA, 31);
                BudsDetailedInfoActivity.a0(iA, iF, button, editText2, cardView, budsDetailedInfoActivity2, z2);
                final boolean z3 = z2;
                editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: q3
                    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view3, boolean z4) {
                        String str5 = BudsDetailedInfoActivity.t0;
                        EditText editText3 = editText2;
                        TextView textView3 = textView2;
                        if (z4) {
                            Set set = Utils.a;
                            textView3.getClass();
                            Utils.A(textView3);
                        } else {
                            Editable text = editText3.getText();
                            text.getClass();
                            if (text.length() > 0) {
                                Set set2 = Utils.a;
                                textView3.getClass();
                                Utils.A(textView3);
                            } else {
                                Set set3 = Utils.a;
                                textView3.getClass();
                                Utils.C(textView3);
                            }
                        }
                        BudsDetailedInfoActivity.a0(iA, iF, button, editText3, cardView, budsDetailedInfoActivity2, z3);
                    }
                });
                String str5 = (String) budsDetailedInfoActivity2.O().C.d();
                if (str5 != null) {
                    editText2.requestFocus();
                    editText2.setText(str5);
                }
                BudsDetailedInfoActivity.a0(iA, iF, button, editText2, cardView, budsDetailedInfoActivity2, z3);
                TextWatcher textWatcher2 = new TextWatcher() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$showNpsDialog$1$4
                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        String string2;
                        String str6 = BudsDetailedInfoActivity.t0;
                        BudsDetailedInfoActivity budsDetailedInfoActivity3 = budsDetailedInfoActivity2;
                        BudsActivityViewModel budsActivityViewModelO = budsDetailedInfoActivity3.O();
                        if (editable == null || (string2 = editable.toString()) == null) {
                            string2 = "";
                        }
                        budsActivityViewModelO.C.k(string2);
                        BudsDetailedInfoActivity.a0(iA, iF, button, editText2, cardView, budsDetailedInfoActivity3, z3);
                    }

                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                        boolean z4 = Logger.a;
                        Log.d(Logger.Companion.a(), "beforeTextChanged");
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                        boolean z4 = Logger.a;
                        Log.d(Logger.Companion.a(), "onTextChanged");
                    }
                };
                objectRef2.f = textWatcher2;
                editText2.addTextChangedListener(textWatcher2);
                button.setOnClickListener(new r3(editText2, budsDetailedInfoActivity2));
                imageView.setOnClickListener(new l3(budsDetailedInfoActivity2, 9));
                return unit;
            case 2:
                CheckRequestObj checkRequestObj = (CheckRequestObj) obj3;
                JsonObjectBuilder jsonObjectBuilder = (JsonObjectBuilder) obj;
                Json json = CheckRequestBuilder.a;
                jsonObjectBuilder.getClass();
                JsonElementBuildersKt.c(jsonObjectBuilder, "manufacturer", (String) obj4);
                JsonElementBuildersKt.c(jsonObjectBuilder, "model", checkRequestObj.getModelId());
                JsonElementBuildersKt.c(jsonObjectBuilder, "product", checkRequestObj.getProduct());
                JsonElementBuildersKt.c(jsonObjectBuilder, "deviceClass", checkRequestObj.j());
                JsonElementBuildersKt.a(jsonObjectBuilder, "isPRC", Boolean.valueOf(checkRequestObj.getIsPRCDevice()));
                JsonElementBuildersKt.c(jsonObjectBuilder, "carrier", (String) obj2);
                String userLanguage = checkRequestObj.getUserLanguage();
                if (userLanguage.length() == 0) {
                    userLanguage = "en_IN";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "userLanguage", userLanguage);
                return unit;
            case 3:
                FragmentNavigator fragmentNavigator = (FragmentNavigator) obj4;
                Fragment fragment = (Fragment) obj3;
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj2;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
                ArrayList arrayList = fragmentNavigator.g;
                if (arrayList == null || !arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        if (Intrinsics.a(((Pair) obj5).f, fragment.F)) {
                            z = true;
                        }
                    }
                }
                if (lifecycleOwner != null && !z) {
                    LifecycleRegistry f = fragment.A().getF();
                    if (f.d.compareTo(Lifecycle.State.h) >= 0) {
                        f.a((LifecycleObserver) fragmentNavigator.i.i(navBackStackEntry));
                    }
                }
                return unit;
            default:
                OutgoingContent outgoingContent = (OutgoingContent) obj4;
                Function1 function1 = (Function1) obj3;
                Function1 function2 = (Function1) obj2;
                String str6 = (String) obj;
                org.slf4j.Logger logger = HttpCacheKt.a;
                str6.getClass();
                int iHashCode = str6.hashCode();
                if (iHashCode != -1844712829) {
                    if (iHashCode != 949037134) {
                        if (iHashCode == 1244061434 && str6.equals("Content-Length")) {
                            Long c = outgoingContent.getC();
                            if (c == null || (string = String.valueOf(c.longValue())) == null) {
                                return "";
                            }
                            return string;
                        }
                    } else if (str6.equals("Content-Type")) {
                        ContentType b = outgoingContent.getB();
                        if (b == null || (string = b.toString()) == null) {
                            return "";
                        }
                        return string;
                    }
                } else if (str6.equals("User-Agent")) {
                    String strC = outgoingContent.getE().c("User-Agent");
                    if (strC != null) {
                        return strC;
                    }
                    String str7 = (String) function1.i("User-Agent");
                    if (str7 != null) {
                        return str7;
                    }
                    Set set = UtilsKt.a;
                    return "ktor-client";
                }
                List listB = outgoingContent.getE().b(str6);
                if (listB == null) {
                    listB = (List) function2.i(str6);
                }
                List list = listB;
                return list != null ? CollectionsKt.D(list, ",", null, null, null, 62) : "";
        }
    }
}
