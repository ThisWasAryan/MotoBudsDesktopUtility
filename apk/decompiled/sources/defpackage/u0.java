package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.MutableState;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.viewpager2.widget.ViewPager2;
import coil3.fetch.Fetcher;
import com.motorola.motobuds.adapters.SliderAdapter;
import com.motorola.motobuds.audioshare.AudioShareBudBeacon;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.databinding.FragmentSoundBinding;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.fragment.SoundsFragment;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import io.ktor.http.Url;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.EnumDescriptor;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.JsonNames;
import kotlinx.serialization.json.internal.JsonExceptionsKt;
import kotlinx.serialization.json.internal.JsonNamesMapKt;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.platform.Android10Platform;
import okhttp3.internal.platform.Platform;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u0 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ u0(String str, SealedClassSerializer sealedClassSerializer) {
        this.f = 12;
        this.h = str;
        this.g = sealedClassSerializer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        View childAt;
        long jA;
        String[] strArrNames;
        int iY;
        Http2Stream[] http2StreamArr = null;
        int i = 0;
        switch (this.f) {
            case 0:
                return new File(((Context) this.g).getApplicationContext().getFilesDir(), "datastore/".concat(((String) this.h).concat(".preferences_pb")));
            case 1:
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = (BudsDetailedInfoViewModel) this.g;
                int iIntValue = ((Number) ((MutableState) this.h).getF()).intValue();
                if (iIntValue == 0 || iIntValue == 1) {
                    budsDetailedInfoViewModel.y();
                } else if (iIntValue == 2) {
                    budsDetailedInfoViewModel.K();
                }
                return Unit.a;
            case 2:
                ((Function1) this.g).i((AudioShareBudBeacon) this.h);
                return Unit.a;
            case 3:
                ViewPager2 viewPager2 = (ViewPager2) this.g;
                SliderAdapter sliderAdapter = (SliderAdapter) this.h;
                int i2 = AudioSharerFragment.x0;
                int width = viewPager2.getWidth();
                if (width > 0) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(width, 1073741824);
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                    int size = sliderAdapter.d.size();
                    int i3 = 0;
                    for (int i4 = 0; i4 < size; i4++) {
                        SliderAdapter.ViewHolder viewHolder = (SliderAdapter.ViewHolder) sliderAdapter.d(viewPager2, 0);
                        sliderAdapter.c(viewHolder, i4);
                        View view = viewHolder.a;
                        view.getClass();
                        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                        if (viewGroup == null || (childAt = viewGroup.getChildAt(0)) == null) {
                            childAt = view;
                        }
                        childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int iMax = Math.max(childAt.getMeasuredHeight(), view.getMeasuredHeight());
                        if (iMax > i3) {
                            i3 = iMax;
                        }
                    }
                    if (i3 > 0) {
                        int iMin = Math.min(i3, (int) (((double) viewPager2.getContext().getResources().getDisplayMetrics().heightPixels) * 0.65d));
                        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
                        if (layoutParams != null && layoutParams.height < iMin) {
                            layoutParams.height = iMin;
                            viewPager2.setLayoutParams(layoutParams);
                            viewPager2.requestLayout();
                        }
                    }
                }
                return Unit.a;
            case 4:
                AudioSharerFragment audioSharerFragment = (AudioSharerFragment) this.g;
                Function0 function0 = (Function0) this.h;
                int i5 = AudioSharerFragment.x0;
                audioSharerFragment.v0().r();
                audioSharerFragment.w0().x();
                function0.invoke();
                AdaptiveAlertDialog adaptiveAlertDialog = audioSharerFragment.v0;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                audioSharerFragment.v0 = null;
                return Unit.a;
            case 5:
                return CollectionsKt.G(new Pair((Fetcher.Factory) this.g, (ClassReference) this.h));
            case 6:
                EnumSerializer enumSerializer = (EnumSerializer) this.g;
                String str = (String) this.h;
                Enum[] enumArr = enumSerializer.a;
                EnumDescriptor enumDescriptor = new EnumDescriptor(str, enumArr.length);
                for (Enum r0 : enumArr) {
                    enumDescriptor.l(r0.name(), false);
                }
                return enumDescriptor;
            case 7:
                NavController.NavControllerNavigatorState navControllerNavigatorState = (NavController.NavControllerNavigatorState) this.g;
                Fragment fragment = (Fragment) this.h;
                for (NavBackStackEntry navBackStackEntry : (Iterable) navControllerNavigatorState.f.getValue()) {
                    if (FragmentNavigator.n()) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + navBackStackEntry + " due to fragment " + fragment + " viewmodel being cleared");
                    }
                    navControllerNavigatorState.b(navBackStackEntry);
                }
                return Unit.a;
            case 8:
                Http2Connection http2Connection = (Http2Connection) this.g;
                Http2Stream http2Stream = (Http2Stream) this.h;
                try {
                    http2Connection.f.c(http2Stream);
                    break;
                } catch (IOException e) {
                    Android10Platform android10Platform = Platform.a;
                    Android10Platform android10Platform2 = Platform.a;
                    String str2 = "Http2Connection.Listener failure for " + http2Connection.h;
                    android10Platform2.getClass();
                    Log.i("OkHttp", str2, e);
                    try {
                        http2Stream.e(ErrorCode.PROTOCOL_ERROR, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return Unit.a;
            case 9:
                Http2Connection.ReaderRunnable readerRunnable = (Http2Connection.ReaderRunnable) this.g;
                Settings settings = (Settings) this.h;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Http2Connection http2Connection2 = Http2Connection.this;
                synchronized (http2Connection2.B) {
                    synchronized (http2Connection2) {
                        try {
                            Settings settings2 = http2Connection2.w;
                            Settings settings3 = new Settings();
                            settings2.getClass();
                            int i6 = 0;
                            while (true) {
                                int i7 = 10;
                                if (i6 < 10) {
                                    if (((1 << i6) & settings2.a) != 0) {
                                        settings3.b(i6, settings2.b[i6]);
                                    }
                                    i6++;
                                } else {
                                    for (int i8 = 0; i8 < 10; i8++) {
                                        if (((1 << i8) & settings.a) != 0) {
                                            settings3.b(i8, settings.b[i8]);
                                        }
                                    }
                                    objectRef.f = settings3;
                                    jA = ((long) settings3.a()) - ((long) settings2.a());
                                    if (jA != 0 && !http2Connection2.g.isEmpty()) {
                                        http2StreamArr = (Http2Stream[]) http2Connection2.g.values().toArray(new Http2Stream[0]);
                                    }
                                    Settings settings4 = (Settings) objectRef.f;
                                    settings4.getClass();
                                    http2Connection2.w = settings4;
                                    TaskQueue.c(http2Connection2.o, http2Connection2.h + " onSettings", 0L, new u0(http2Connection2, i7, objectRef), 6);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        http2Connection2.B.a((Settings) objectRef.f);
                    } catch (IOException e2) {
                        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                        http2Connection2.a(errorCode, errorCode, e2);
                    }
                    break;
                }
                if (http2StreamArr != null) {
                    int length = http2StreamArr.length;
                    while (i < length) {
                        Http2Stream http2Stream2 = http2StreamArr[i];
                        synchronized (http2Stream2) {
                            http2Stream2.j += jA;
                            if (jA > 0) {
                                http2Stream2.notifyAll();
                            }
                            break;
                        }
                        i++;
                    }
                }
                return Unit.a;
            case 10:
                Http2Connection http2Connection3 = (Http2Connection) this.g;
                http2Connection3.f.a(http2Connection3, (Settings) ((Ref.ObjectRef) this.h).f);
                return Unit.a;
            case 11:
                SerialDescriptor serialDescriptor = (SerialDescriptor) this.g;
                Json json = (Json) this.h;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JsonConfiguration jsonConfiguration = json.a;
                JsonNamesMapKt.e(serialDescriptor, json);
                int c = serialDescriptor.getC();
                for (int i9 = 0; i9 < c; i9++) {
                    List listI = serialDescriptor.i(i9);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listI) {
                        if (obj instanceof JsonNames) {
                            arrayList.add(obj);
                        }
                    }
                    JsonNames jsonNames = (JsonNames) CollectionsKt.X(arrayList);
                    if (jsonNames != null && (strArrNames = jsonNames.names()) != null) {
                        for (String str3 : strArrNames) {
                            String str4 = Intrinsics.a(serialDescriptor.getB(), SerialKind.ENUM.a) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str3)) {
                                throw new JsonDecodingException(JsonExceptionsKt.c("The suggested name '" + str3 + "' for " + str4 + ' ' + serialDescriptor.g(i9) + " is already one of the names for " + str4 + ' ' + serialDescriptor.g(((Number) MapsKt.c(str3, linkedHashMap)).intValue()) + " in " + serialDescriptor, -1, null, null, null));
                            }
                            linkedHashMap.put(str3, Integer.valueOf(i9));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? EmptyMap.f : linkedHashMap;
            case 12:
                return SerialDescriptorsKt.d((String) this.h, PolymorphicKind.SEALED.a, new SerialDescriptor[0], new fc((SealedClassSerializer) this.g, i));
            case 13:
                SoundsFragment soundsFragment = (SoundsFragment) this.g;
                CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) this.h;
                String str5 = SoundsFragment.y0;
                ViewDataBinding viewDataBinding = soundsFragment.l0;
                viewDataBinding.getClass();
                ((FragmentSoundBinding) viewDataBinding).z(Boolean.FALSE);
                customSwitchPreference.toggle();
                soundsFragment.z0().W0 = true;
                soundsFragment.w0(true, false, false);
                MotoBudsPreferencesManager motoBudsPreferencesManager = soundsFragment.u0;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                motoBudsPreferencesManager.y("alert_dialog_mutex_low_latency");
                AdaptiveAlertDialog adaptiveAlertDialog2 = soundsFragment.k0;
                if (adaptiveAlertDialog2 != null) {
                    adaptiveAlertDialog2.b();
                }
                soundsFragment.k0 = null;
                return Unit.a;
            default:
                ArrayList arrayList2 = (ArrayList) this.g;
                Url url = (Url) this.h;
                String str6 = url.l;
                if (arrayList2.isEmpty() || (iY = StringsKt.y(str6, '/', url.o.f.length() + 3, 4)) == -1) {
                    return "";
                }
                int iE = StringsKt__StringsKt.e(str6, new char[]{'?', '#'}, iY, false);
                return iE == -1 ? str6.substring(iY) : str6.substring(iY, iE);
        }
    }

    public /* synthetic */ u0(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    public /* synthetic */ u0(NavBackStackEntry navBackStackEntry, NavController.NavControllerNavigatorState navControllerNavigatorState, FragmentNavigator fragmentNavigator, Fragment fragment) {
        this.f = 7;
        this.g = navControllerNavigatorState;
        this.h = fragment;
    }
}
