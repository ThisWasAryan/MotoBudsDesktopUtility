package com.motorola.motobuds.common;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.companion.CompanionDeviceManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.icu.text.MeasureFormat;
import android.icu.text.NumberFormat;
import android.icu.util.Measure;
import android.icu.util.TimeUnit;
import android.icu.util.ULocale;
import android.net.MacAddress;
import android.os.Build;
import android.os.Bundle;
import android.text.format.DateUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.TextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.IntentCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.NavController;
import androidx.navigation.NavDirections;
import androidx.window.embedding.EmbeddingBackend;
import coil3.Extras;
import coil3.Image;
import coil3.Image_androidKt;
import coil3.SingletonImageLoader;
import coil3.request.Disposable;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.svg.SvgDecoder;
import coil3.target.Target;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.motorola.buds.core.utils.MotoAiUtilKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.reflect.SystemProperties;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import defpackage.e3;
import defpackage.l;
import defpackage.r;
import defpackage.tc;
import defpackage.u4;
import defpackage.xb;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/Utils;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Utils {
    public static final Set a = ArraysKt.Z(new String[]{"4", "5", "6"});
    public static final Set b = ArraysKt.Z(new String[]{"zh-cn", "zh-tw"});
    public static final String c;
    public static final String d;
    public static final List e;

    static {
        boolean z = Logger.a;
        c = Logger.Companion.a();
        d = "2.001.01.28";
        e = CollectionsKt.H("ar", "ar-EG", "ar-SA", "ar-AE", "fa", "fa-IR", "he", "ur", "ur-PK", "ps", "ps-AF", "ckb", "ckb-IQ", "sd", "sd-PK", "yi");
    }

    public static void A(TextView textView) {
        textView.getClass();
        textView.setTextSize(2, 12.0f);
        textView.animate().translationY(-15.0f).scaleX(0.9f).scaleY(0.9f).setDuration(150L).start();
    }

    public static String B(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            return "";
        }
        if (StringsKt.n(str, ':')) {
            str2 = ":";
        } else {
            str2 = StringsKt.n(str, '-') ? "-" : null;
        }
        if (str2 != null) {
            List listN = StringsKt.N(str, new String[]{str2}, 6);
            if (listN.size() == 6) {
                Object obj = listN.get(4);
                Object obj2 = listN.get(5);
                StringBuilder sbT = l.t("XX", str2, "XX", str2, "XX");
                sbT.append(str2);
                sbT.append("XX");
                sbT.append(str2);
                sbT.append(obj);
                sbT.append(str2);
                sbT.append(obj2);
                return sbT.toString();
            }
        }
        if (str.length() <= 4) {
            return "****";
        }
        int length = str.length();
        return "...".concat(str.substring(length - (4 > length ? length : 4)));
    }

    public static void C(TextView textView) {
        textView.getClass();
        textView.setTextSize(2, 16.0f);
        textView.animate().translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
    }

    public static void D(NavController navController, NavDirections navDirections) {
        navController.getClass();
        try {
            navController.d(navDirections);
        } catch (IllegalArgumentException unused) {
            Log.e(c, "Can not navigate to destination");
        }
    }

    public static final void E(TextView textView, Integer num) {
        textView.getClass();
        textView.setText(f(num));
    }

    public static String F(byte[] bArr) {
        bArr.getClass();
        return ArraysKt.J(bArr, "", new xb(18), 30);
    }

    public static final void G(final BaseActivity baseActivity, final View view, final String str, String str2) {
        view.getClass();
        str.getClass();
        str2.getClass();
        Log.d(c, "selectedDevice: " + str + ", isDynamicBgSupported " + l(baseActivity) + ", " + baseActivity.getClass().getName());
        boolean z = (baseActivity.getResources().getConfiguration().uiMode & 48) == 32;
        final Drawable drawableB = ResourcesCompat.b(baseActivity.getResources(), R.drawable.buds_detail_bg, null);
        Object tag = view.getTag(R.id.tag_dynamic_bg_disposable);
        Disposable disposable = tag instanceof Disposable ? (Disposable) tag : null;
        if (disposable != null) {
            disposable.b();
        }
        if (str.length() <= 0) {
            view.setBackground(drawableB);
            return;
        }
        AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
        String strJ = AssetManagerUtil.j(baseActivity, str, str2, z);
        ImageRequest.Builder builder = new ImageRequest.Builder(baseActivity);
        builder.c = strJ;
        builder.f = new SvgDecoder.Factory();
        Extras.Key key = ImageRequests_androidKt.a;
        builder.g = new u4(28);
        builder.h = new u4(27);
        builder.i = new u4(26);
        builder.d = new Target() { // from class: com.motorola.motobuds.common.Utils$updateDynamicBackground$$inlined$target$1
            @Override // coil3.target.Target
            public final void a(Image image) {
                Log.d(Utils.c, "selectedDevice: onError");
            }

            @Override // coil3.target.Target
            public final void b(Image image) {
                e3.z("selectedDevice:  onStart", str, Utils.c);
            }

            @Override // coil3.target.Target
            public final void e(Image image) {
                String str3 = Utils.c;
                String str4 = str;
                e3.z("selectedDevice:  onSuccess", str4, str3);
                Resources resources = baseActivity.getResources();
                resources.getClass();
                Drawable drawableA = Image_androidKt.a(image, resources);
                View view2 = view;
                Drawable background = view2.getBackground();
                if (background instanceof TransitionDrawable) {
                    TransitionDrawable transitionDrawable = (TransitionDrawable) background;
                    background = transitionDrawable.getNumberOfLayers() > 1 ? transitionDrawable.getDrawable(1) : transitionDrawable.getDrawable(0);
                } else if (background == null) {
                    background = drawableB;
                }
                if (background == null || background == drawableA) {
                    view2.setBackground(drawableA);
                    Log.d(str3, "selectedDevice:  onSuccess" + str4);
                } else {
                    TransitionDrawable transitionDrawable2 = new TransitionDrawable(new Drawable[]{background, drawableA});
                    transitionDrawable2.setCrossFadeEnabled(true);
                    view2.setBackground(transitionDrawable2);
                    transitionDrawable2.startTransition(250);
                    Log.d(str3, "selectedDevice:  onSuccess" + str4 + " 250");
                }
                view2.postInvalidate();
            }
        };
        view.setTag(R.id.tag_dynamic_bg_disposable, SingletonImageLoader.a(baseActivity).a(builder.a()));
    }

    public static void H(BaseActivity baseActivity, View view, int i, int i2) {
        view.getClass();
        float fApplyDimension = TypedValue.applyDimension(1, 16.0f, baseActivity.getResources().getDisplayMetrics());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(fApplyDimension);
        gradientDrawable.setStroke(b(baseActivity, 1.0f), i);
        gradientDrawable.setColor(i2);
        view.setBackground(gradientDrawable);
    }

    public static final void a(BottomSheetDialog bottomSheetDialog, boolean z) {
        int dimensionPixelSize;
        int i;
        bottomSheetDialog.getClass();
        bottomSheetDialog.g().e(3);
        bottomSheetDialog.g().O = true;
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorE = BottomSheetBehavior.E(viewFindViewById);
            bottomSheetBehaviorE.e(3);
            bottomSheetBehaviorE.O = true;
            if (z) {
                Context context = viewFindViewById.getContext();
                context.getClass();
                if (DisplayUtil.b(context)) {
                    int dimensionPixelSize2 = viewFindViewById.getResources().getDimensionPixelSize(R.dimen.supported_buds_max_height_horizon);
                    bottomSheetBehaviorE.q = dimensionPixelSize2;
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    if (layoutParams != null && ((i = layoutParams.height) > dimensionPixelSize2 || i == -1)) {
                        layoutParams.height = dimensionPixelSize2;
                        viewFindViewById.setLayoutParams(layoutParams);
                    }
                }
            }
            viewFindViewById.post(new r(24, bottomSheetBehaviorE));
        }
        Window window = bottomSheetDialog.getWindow();
        if (window == null || (dimensionPixelSize = bottomSheetDialog.getContext().getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin)) <= 0) {
            return;
        }
        window.setLayout(bottomSheetDialog.getContext().getResources().getDisplayMetrics().widthPixels - (dimensionPixelSize * 2), -2);
    }

    public static int b(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static String c(Integer num, TimeUnit timeUnit) {
        MeasureFormat.FormatWidth formatWidth = MeasureFormat.FormatWidth.NARROW;
        Locale locale = Locale.getDefault();
        locale.getClass();
        formatWidth.getClass();
        String str = MeasureFormat.getInstance(locale, formatWidth).format(new Measure(num, timeUnit));
        str.getClass();
        return str;
    }

    public static final String d(long j) {
        return l.j("\u200e", DateUtils.formatElapsedTime(j));
    }

    public static BluetoothDevice e(Intent intent, String str) {
        intent.getClass();
        BluetoothDevice bluetoothDevice = (BluetoothDevice) IntentCompat.a(intent, str, BluetoothDevice.class);
        String str2 = c;
        if (bluetoothDevice != null) {
            e3.z("Bluetooth device found: ", bluetoothDevice.getAddress(), str2);
            return bluetoothDevice;
        }
        Log.e(str2, "Bluetooth device not found in Intent");
        return null;
    }

    public static String f(Integer num) {
        ULocale uLocale = ULocale.getDefault();
        uLocale.getClass();
        NumberFormat percentInstance = NumberFormat.getPercentInstance(uLocale);
        percentInstance.getClass();
        String str = percentInstance.format(num != null ? Double.valueOf(((double) num.intValue()) / 100.0d) : 0);
        str.getClass();
        return str;
    }

    public static long g(Context context, String str) {
        context.getClass();
        try {
            return context.getPackageManager().getPackageInfo(str, 0).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException unused) {
            return 0L;
        }
    }

    public static boolean h(Context context, String str) {
        context.getClass();
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(str, 0).applicationInfo;
            return applicationInfo != null && applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean i(Context context, String str, String str2, String str3) {
        Object failure;
        String str4 = c;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            applicationInfo.getClass();
            Bundle bundle = applicationInfo.metaData;
            boolean z = bundle != null ? bundle.getBoolean(str2, false) : false;
            Log.i(str4, str3 + " support: " + z);
            failure = Boolean.valueOf(z);
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            Log.e(str4, "Error checking " + str3 + " support: " + thA.getMessage());
            failure = Boolean.FALSE;
        }
        return ((Boolean) failure).booleanValue();
    }

    public static boolean j() {
        String languageTag = Locale.getDefault().toLanguageTag();
        List list = e;
        if (list.contains(languageTag)) {
            return true;
        }
        languageTag.getClass();
        return list.contains(StringsKt.X(languageTag, '-'));
    }

    public static boolean k(Context context, String str) {
        List<String> associations;
        context.getClass();
        str.getClass();
        Object systemService = context.getSystemService("companiondevice");
        systemService.getClass();
        CompanionDeviceManager companionDeviceManager = (CompanionDeviceManager) systemService;
        if (Build.VERSION.SDK_INT >= 33) {
            List myAssociations = companionDeviceManager.getMyAssociations();
            myAssociations.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = myAssociations.iterator();
            while (it.hasNext()) {
                MacAddress deviceMacAddress = tc.a(it.next()).getDeviceMacAddress();
                if (deviceMacAddress != null) {
                    String string = deviceMacAddress.toString();
                    string.getClass();
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String upperCase = string.toUpperCase(locale);
                    upperCase.getClass();
                    arrayList.add(upperCase);
                }
            }
            associations = CollectionsKt.k0(arrayList);
        } else {
            associations = companionDeviceManager.getAssociations();
            associations.getClass();
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "Check for address: " + str + " , All associated: " + associations);
        return associations.contains(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x0076  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d A[RETURN] */
    public static final boolean l(Context context) {
        Boolean boolA;
        WindowStateManager.WindowState windowState;
        Boolean boolValueOf;
        boolean zBooleanValue;
        boolean z;
        boolean zBooleanValue2;
        context.getClass();
        if (v(context)) {
            if (context.getResources().getConfiguration().orientation != 2) {
                MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
                if (ParkerPostureRepository.b().c) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            MutableStateFlow mutableStateFlow2 = ParkerPostureRepository.a;
            Boolean boolA2 = ParkerPostureRepository.a();
            if (boolA2 != null) {
                zBooleanValue2 = boolA2.booleanValue();
            } else {
                zBooleanValue2 = !z && context.getResources().getConfiguration().screenHeightDp <= 600;
            }
            if (!z || zBooleanValue2) {
                if (z(context)) {
                    MutableStateFlow mutableStateFlow3 = ParkerPostureRepository.a;
                    boolA = ParkerPostureRepository.a();
                    if (boolA != null) {
                        zBooleanValue = !boolA.booleanValue();
                    } else {
                        windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
                        if (windowState != null) {
                            boolValueOf = Boolean.valueOf(windowState.o);
                        } else {
                            boolValueOf = null;
                        }
                        if (boolValueOf != null) {
                            zBooleanValue = boolValueOf.booleanValue();
                        } else if (context.getResources().getConfiguration().smallestScreenWidthDp >= 550) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    }
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    return false;
                }
            }
        } else {
            if (z(context)) {
                zBooleanValue = false;
            } else {
                MutableStateFlow mutableStateFlow4 = ParkerPostureRepository.a;
                boolA = ParkerPostureRepository.a();
                if (boolA != null) {
                    zBooleanValue = !boolA.booleanValue();
                } else {
                    windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
                    if (windowState != null) {
                        boolValueOf = Boolean.valueOf(windowState.o);
                    } else {
                        boolValueOf = null;
                    }
                    if (boolValueOf != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    } else if (context.getResources().getConfiguration().smallestScreenWidthDp >= 550) {
                        zBooleanValue = true;
                    } else {
                        zBooleanValue = false;
                    }
                }
            }
            if (zBooleanValue) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    public static boolean m(Context context) {
        boolean z;
        boolean z2;
        context.getClass();
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle");
        String str = Build.FINGERPRINT;
        str.getClass();
        if (StringsKt.S(str, "generic", false)) {
            z = true;
        } else {
            String str2 = Build.MODEL;
            str2.getClass();
            if (StringsKt.m(str2, "google_sdk", false)) {
                z = true;
            } else {
                String str3 = Build.HARDWARE;
                str3.getClass();
                if (StringsKt.m(str3, "goldfish", false)) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        String str4 = SystemProperties.a;
        String strA = SystemProperties.Companion.a("ro.product.device", "");
        boolean z3 = StringsKt.S(strA, "makalu", true) || StringsKt.S(strA, "blanc", true);
        try {
            WindowStateManager.WindowState windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
            z2 = windowState != null && windowState.i;
        } catch (Throwable unused) {
        }
        return zHasSystemFeature || z || z3 || z2;
    }

    public static boolean n(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        configuration.getClass();
        return ((configuration.fontScale > 1.0f ? 1 : (configuration.fontScale == 1.0f ? 0 : -1)) > 0) && (configuration.densityDpi > DisplayMetrics.DENSITY_DEVICE_STABLE || configuration.smallestScreenWidthDp < 380 || configuration.screenHeightDp < 380);
    }

    public static boolean o(Context context) {
        context.getClass();
        return (!m(context) || DisplayUtil.a(context) || v(context)) ? false : true;
    }

    public static boolean p(Context context) {
        long longVersionCode;
        boolean zW = w();
        String str = c;
        if (!zW) {
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("com.motorola.aitranslation.billing");
            Log.d(str, "isLiveTranslationAvailableOnPhone: " + zHasSystemFeature + " ");
            return zHasSystemFeature;
        }
        boolean z = false;
        try {
            longVersionCode = context.getPackageManager().getPackageInfo("com.motorola.aitranslation", 0).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException unused) {
            longVersionCode = 0;
        }
        if (context.getPackageManager().hasSystemFeature("com.motorola.aitranslation") && longVersionCode >= 300000125) {
            z = true;
        }
        Log.d(str, "isLiveTranslationAvailableOnPhone: aiTranslationVersionCode: " + longVersionCode + " res = " + z);
        return z;
    }

    public static boolean q(FragmentActivity fragmentActivity) {
        try {
            ApplicationInfo applicationInfo = fragmentActivity.getPackageManager().getPackageInfo("com.lenovo.leos.appstore", 0).applicationInfo;
            return applicationInfo != null && applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w(c, "Moto App center not installed : " + e2.getMessage());
            return false;
        }
    }

    public static boolean r(Context context) {
        boolean zB = MotoAiUtilKt.b(context);
        Log.i(c, "isMotoDevice: " + zB);
        return zB;
    }

    public static boolean s(Context context) {
        return context.getPackageManager().checkPermission("android.permission.BLUETOOTH_CONNECT", "com.motorola.iotservice") == 0;
    }

    public static boolean t() {
        String str = Build.MANUFACTURER;
        str.getClass();
        String lowerCase = StringsKt.f0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase.equals("motorola");
    }

    public static boolean u() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean v(Context context) {
        context.getClass();
        String str = SystemProperties.a;
        String strA = SystemProperties.Companion.a("ro.product.device", "");
        if (!StringsKt.m(strA, "parker", true) && !StringsKt.m(strA, "makalu", true)) {
            String str2 = Build.DEVICE;
            str2.getClass();
            if (!StringsKt.m(str2, "parker", true) && !StringsKt.m(str2, "makalu", true)) {
                String str3 = Build.PRODUCT;
                str3.getClass();
                if (!StringsKt.m(str3, "parker", true) && !StringsKt.m(str3, "makalu", true)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean w() {
        e3.A("isPrcFlavor: row, ", c, StringsKt.m("row", "Prc", false));
        String lowerCase = "row".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return StringsKt.m(lowerCase, "prc", false);
    }

    public static boolean x(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static boolean y(Activity activity) {
        activity.getClass();
        EmbeddingBackend.a.getClass();
        if (!EmbeddingBackend.Companion.a(activity).b(activity)) {
            return false;
        }
        int iWidth = activity.getWindowManager().getCurrentWindowMetrics().getBounds().width();
        int iWidth2 = activity.getWindowManager().getMaximumWindowMetrics().getBounds().width();
        return iWidth2 > 0 && ((float) iWidth) < ((float) iWidth2) * 0.85f;
    }

    public static boolean z(Context context) {
        context.getClass();
        if (m(context)) {
            try {
                Object systemService = context.getSystemService("window");
                WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
                if (windowManager != null) {
                    WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                    maximumWindowMetrics.getClass();
                    Rect bounds = maximumWindowMetrics.getBounds();
                    bounds.getClass();
                    float f = context.getResources().getDisplayMetrics().density;
                    if (Math.min(bounds.width() / f, bounds.height() / f) >= 550.0f) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
            return context.getResources().getConfiguration().smallestScreenWidthDp >= 600;
        }
        return false;
    }
}
