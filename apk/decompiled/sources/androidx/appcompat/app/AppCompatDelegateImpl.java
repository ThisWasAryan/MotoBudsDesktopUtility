package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.StandaloneActionMode;
import androidx.appcompat.view.SupportActionModeWrapper;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.FitWindowsViewGroup;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.ViewUtils;
import androidx.collection.IndexBasedArrayIterator;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.app.AppLocalesStorageHelper;
import androidx.core.app.NavUtils;
import androidx.core.content.ContextCompat;
import androidx.core.content.PermissionChecker;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.PopupWindowCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import defpackage.i;
import defpackage.j;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.Callback, LayoutInflater.Factory2 {
    public static final SimpleArrayMap n0 = new SimpleArrayMap(0);
    public static final int[] o0 = {R.attr.windowBackground};
    public static final boolean p0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView A;
    public PopupWindow B;
    public Runnable C;
    public boolean F;
    public ViewGroup G;
    public TextView H;
    public View I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public PanelFeatureState[] R;
    public PanelFeatureState S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public Configuration X;
    public final int Y;
    public int Z;
    public int a0;
    public boolean b0;
    public AutoTimeNightModeManager c0;
    public AutoBatteryNightModeManager d0;
    public boolean e0;
    public int f0;
    public boolean h0;
    public Rect i0;
    public Rect j0;
    public AppCompatViewInflater k0;
    public OnBackInvokedDispatcher l0;
    public OnBackInvokedCallback m0;
    public final Object o;
    public final Context p;
    public Window q;
    public AppCompatWindowCallback r;
    public final AppCompatCallback s;
    public ActionBar t;
    public SupportMenuInflater u;
    public CharSequence v;
    public DecorContentParent w;
    public ActionMenuPresenterCallback x;
    public PanelMenuPresenterCallback y;
    public ActionMode z;
    public ViewPropertyAnimatorCompat D = null;
    public final boolean E = true;
    public final Runnable g0 = new AnonymousClass2();

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements Thread.UncaughtExceptionHandler {
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f0 & 1) != 0) {
                appCompatDelegateImpl.K(0);
            }
            if ((appCompatDelegateImpl.f0 & 4096) != 0) {
                appCompatDelegateImpl.K(108);
            }
            appCompatDelegateImpl.e0 = false;
            appCompatDelegateImpl.f0 = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass4 implements FitWindowsViewGroup.OnFitSystemWindowsListener {
        @Override // androidx.appcompat.widget.FitWindowsViewGroup.OnFitSystemWindowsListener
        public final void a() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ActionBarDrawableToggleImpl implements ActionBarDrawerToggle.Delegate {
        public ActionBarDrawableToggleImpl() {
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        public final Context a() {
            return AppCompatDelegateImpl.this.N();
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        public final void b(Drawable drawable, int i) {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.Q();
            ActionBar actionBar = appCompatDelegateImpl.t;
            if (actionBar != null) {
                actionBar.u(drawable);
                actionBar.s(i);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface ActionBarMenuCallback {
        void a(int i);

        View onCreatePanelView(int i);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class ActionMenuPresenterCallback implements MenuPresenter.Callback {
        public ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final void c(MenuBuilder menuBuilder, boolean z) {
            AppCompatDelegateImpl.this.G(menuBuilder);
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final boolean d(MenuBuilder menuBuilder) {
            Window.Callback callback = AppCompatDelegateImpl.this.q.getCallback();
            if (callback == null) {
                return true;
            }
            callback.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ActionModeCallbackWrapperV9 implements ActionMode.Callback {
        public final SupportActionModeWrapper.CallbackWrapper a;

        public ActionModeCallbackWrapperV9(SupportActionModeWrapper.CallbackWrapper callbackWrapper) {
            this.a = callbackWrapper;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public final void a(ActionMode actionMode) {
            this.a.a(actionMode);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.B != null) {
                appCompatDelegateImpl.q.getDecorView().removeCallbacks(appCompatDelegateImpl.C);
            }
            if (appCompatDelegateImpl.A != null) {
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = appCompatDelegateImpl.D;
                if (viewPropertyAnimatorCompat != null) {
                    viewPropertyAnimatorCompat.b();
                }
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompatA = ViewCompat.a(appCompatDelegateImpl.A);
                viewPropertyAnimatorCompatA.a(0.0f);
                appCompatDelegateImpl.D = viewPropertyAnimatorCompatA;
                viewPropertyAnimatorCompatA.d(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.ActionModeCallbackWrapperV9.1
                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    public final void c() {
                        AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                        appCompatDelegateImpl2.A.setVisibility(8);
                        PopupWindow popupWindow = appCompatDelegateImpl2.B;
                        if (popupWindow != null) {
                            popupWindow.dismiss();
                        } else if (appCompatDelegateImpl2.A.getParent() instanceof View) {
                            ViewCompat.v((View) appCompatDelegateImpl2.A.getParent());
                        }
                        appCompatDelegateImpl2.A.g();
                        appCompatDelegateImpl2.D.d(null);
                        appCompatDelegateImpl2.D = null;
                        ViewCompat.v(appCompatDelegateImpl2.G);
                    }
                });
            }
            appCompatDelegateImpl.z = null;
            ViewCompat.v(appCompatDelegateImpl.G);
            appCompatDelegateImpl.Y();
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public final boolean b(ActionMode actionMode, Menu menu) {
            ViewCompat.v(AppCompatDelegateImpl.this.G);
            return this.a.b(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public final boolean c(ActionMode actionMode, MenuItem menuItem) {
            return this.a.c(actionMode, menuItem);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api21Impl {
        @DoNotInline
        public static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        @DoNotInline
        public static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api24Impl {
        @DoNotInline
        public static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        @DoNotInline
        public static LocaleListCompat b(Configuration configuration) {
            return LocaleListCompat.b(configuration.getLocales().toLanguageTags());
        }

        @DoNotInline
        public static void c(LocaleListCompat localeListCompat) {
            LocaleList.setDefault(LocaleList.forLanguageTags(localeListCompat.f()));
        }

        @DoNotInline
        public static void d(Configuration configuration, LocaleListCompat localeListCompat) {
            configuration.setLocales(LocaleList.forLanguageTags(localeListCompat.f()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api26Impl {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api33Impl {
        @DoNotInline
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.window.OnBackInvokedCallback, androidx.appcompat.app.c] */
        @DoNotInline
        public static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            ?? r0 = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.c
                public final void onBackInvoked() {
                    appCompatDelegateImpl.T();
                }
            };
            i.m(obj).registerOnBackInvokedCallback(1000000, r0);
            return r0;
        }

        @DoNotInline
        public static void c(Object obj, Object obj2) {
            i.m(obj).unregisterOnBackInvokedCallback(i.j(obj2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AutoBatteryNightModeManager extends AutoNightModeManager {
        public final PowerManager c;

        public AutoBatteryNightModeManager(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        public final int c() {
            return Api21Impl.a(this.c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        public final void d() {
            AppCompatDelegateImpl.this.C(true, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    @VisibleForTesting
    public abstract class AutoNightModeManager {
        public BroadcastReceiver a;

        public AutoNightModeManager() {
        }

        public final void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.p.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public final void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB.countActions() == 0) {
                return;
            }
            if (this.a == null) {
                this.a = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager.1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        AutoNightModeManager.this.d();
                    }
                };
            }
            AppCompatDelegateImpl.this.p.registerReceiver(this.a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AutoTimeNightModeManager extends AutoNightModeManager {
        public final TwilightManager c;

        public AutoTimeNightModeManager(TwilightManager twilightManager) {
            super();
            this.c = twilightManager;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        public final int c() {
            Location location;
            boolean z;
            long j;
            Location lastKnownLocation;
            TwilightManager twilightManager = this.c;
            TwilightManager.TwilightState twilightState = twilightManager.c;
            LocationManager locationManager = twilightManager.b;
            if (twilightState.b > System.currentTimeMillis()) {
                z = twilightState.a;
            } else {
                Context context = twilightManager.a;
                Location lastKnownLocation2 = null;
                if (PermissionChecker.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    try {
                        lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                    } catch (Exception e) {
                        Log.d("TwilightManager", "Failed to get last known location", e);
                    }
                    location = lastKnownLocation;
                } else {
                    location = null;
                }
                if (PermissionChecker.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    try {
                        if (locationManager.isProviderEnabled("gps")) {
                            lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                        }
                    } catch (Exception e2) {
                        Log.d("TwilightManager", "Failed to get last known location", e2);
                    }
                }
                if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                    location = lastKnownLocation2;
                }
                z = false;
                if (location != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (TwilightCalculator.d == null) {
                        TwilightCalculator.d = new TwilightCalculator();
                    }
                    TwilightCalculator twilightCalculator = TwilightCalculator.d;
                    twilightCalculator.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - 86400000);
                    twilightCalculator.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                    z = twilightCalculator.c == 1;
                    long j2 = twilightCalculator.b;
                    long j3 = twilightCalculator.a;
                    twilightCalculator.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis + 86400000);
                    long j4 = twilightCalculator.b;
                    if (j2 == -1 || j3 == -1) {
                        j = jCurrentTimeMillis + 43200000;
                    } else {
                        if (jCurrentTimeMillis > j3) {
                            j2 = j4;
                        } else if (jCurrentTimeMillis > j2) {
                            j2 = j3;
                        }
                        j = j2 + 60000;
                    }
                    twilightState.a = z;
                    twilightState.b = j;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i = Calendar.getInstance().get(11);
                    if (i < 6 || i >= 22) {
                        z = true;
                    }
                }
            }
            return z ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        public final void d() {
            AppCompatDelegateImpl.this.C(true, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(ContextThemeWrapper contextThemeWrapper) {
            super(contextThemeWrapper);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.J(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                    AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                    appCompatDelegateImpl.H(appCompatDelegateImpl.P(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i) {
            setBackgroundDrawable(AppCompatResources.a(getContext(), i));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class PanelMenuPresenterCallback implements MenuPresenter.Callback {
        public PanelMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final void c(MenuBuilder menuBuilder, boolean z) {
            PanelFeatureState panelFeatureState;
            MenuBuilder menuBuilderK = menuBuilder.k();
            int i = 0;
            boolean z2 = menuBuilderK != menuBuilder;
            if (z2) {
                menuBuilder = menuBuilderK;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            PanelFeatureState[] panelFeatureStateArr = appCompatDelegateImpl.R;
            int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
            while (true) {
                if (i < length) {
                    panelFeatureState = panelFeatureStateArr[i];
                    if (panelFeatureState != null && panelFeatureState.h == menuBuilder) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    panelFeatureState = null;
                    break;
                }
            }
            if (panelFeatureState != null) {
                if (!z2) {
                    appCompatDelegateImpl.H(panelFeatureState, z);
                } else {
                    appCompatDelegateImpl.F(panelFeatureState.a, panelFeatureState, menuBuilderK);
                    appCompatDelegateImpl.H(panelFeatureState, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final boolean d(MenuBuilder menuBuilder) {
            Window.Callback callback;
            if (menuBuilder != menuBuilder.k()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.L || (callback = appCompatDelegateImpl.q.getCallback()) == null || appCompatDelegateImpl.W) {
                return true;
            }
            callback.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    public AppCompatDelegateImpl(Context context, Window window, AppCompatCallback appCompatCallback, Object obj) {
        AppCompatActivity appCompatActivity = null;
        this.Y = -100;
        this.p = context;
        this.s = appCompatCallback;
        this.o = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AppCompatActivity)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    appCompatActivity = (AppCompatActivity) context;
                    break;
                }
            }
            if (appCompatActivity != null) {
                this.Y = appCompatActivity.A().h();
            }
        }
        if (this.Y == -100) {
            String name = this.o.getClass().getName();
            SimpleArrayMap simpleArrayMap = n0;
            Integer num = (Integer) simpleArrayMap.get(name);
            if (num != null) {
                this.Y = num.intValue();
                simpleArrayMap.remove(this.o.getClass().getName());
            }
        }
        if (window != null) {
            D(window);
        }
        AppCompatDrawableManager.d();
    }

    public static LocaleListCompat E(Context context) {
        LocaleListCompat localeListCompat;
        LocaleListCompat localeListCompatA;
        if (Build.VERSION.SDK_INT >= 33 || (localeListCompat = AppCompatDelegate.h) == null) {
            return null;
        }
        LocaleListCompat localeListCompatB = Api24Impl.b(context.getApplicationContext().getResources().getConfiguration());
        if (localeListCompat.d()) {
            localeListCompatA = LocaleListCompat.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < localeListCompatB.e() + localeListCompat.e()) {
                Locale localeC = i < localeListCompat.e() ? localeListCompat.c(i) : localeListCompatB.c(i - localeListCompat.e());
                if (localeC != null) {
                    linkedHashSet.add(localeC);
                }
                i++;
            }
            localeListCompatA = LocaleListCompat.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
        }
        return localeListCompatA.d() ? localeListCompatB : localeListCompatA;
    }

    public static Configuration I(Context context, int i, LocaleListCompat localeListCompat, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (localeListCompat != null) {
            Api24Impl.d(configuration2, localeListCompat);
        }
        return configuration2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void A(int i) {
        this.Z = i;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void B(CharSequence charSequence) {
        this.v = charSequence;
        DecorContentParent decorContentParent = this.w;
        if (decorContentParent != null) {
            decorContentParent.setWindowTitle(charSequence);
            return;
        }
        ActionBar actionBar = this.t;
        if (actionBar != null) {
            actionBar.x(charSequence);
            return;
        }
        TextView textView = this.H;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00d4  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C(boolean z, boolean z2) {
        int i;
        boolean z3;
        if (this.W) {
            return false;
        }
        int i2 = this.Y;
        if (i2 == -100) {
            i2 = AppCompatDelegate.g;
        }
        Context context = this.p;
        int iS = S(context, i2);
        LocaleListCompat localeListCompatE = Build.VERSION.SDK_INT < 33 ? E(context) : null;
        if (!z2 && localeListCompatE != null) {
            localeListCompatE = Api24Impl.b(context.getResources().getConfiguration());
        }
        Configuration configurationI = I(context, iS, localeListCompatE, null, false);
        boolean z4 = this.b0;
        boolean z5 = true;
        Object obj = this.o;
        if (z4 || !(obj instanceof Activity)) {
            this.b0 = true;
            i = this.a0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.a0 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.a0 = 0;
                }
                this.b0 = true;
                i = this.a0;
            }
        }
        Configuration configuration = this.X;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i3 = configuration.uiMode & 48;
        int i4 = configurationI.uiMode & 48;
        LocaleListCompat localeListCompatB = Api24Impl.b(configuration);
        LocaleListCompat localeListCompatB2 = localeListCompatE == null ? null : Api24Impl.b(configurationI);
        int i5 = i3 != i4 ? 512 : 0;
        if (localeListCompatB2 != null && !localeListCompatB.equals(localeListCompatB2)) {
            i5 |= 8196;
        }
        if (((~i) & i5) != 0 && z && this.U && ((p0 || this.V) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z3 = false;
            } else {
                if ((i5 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationI.getLayoutDirection());
                }
                activity.recreate();
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i5 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i5 & i) == i5;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i4;
            if (localeListCompatB2 != null) {
                Api24Impl.d(configuration2, localeListCompatB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i6 = this.Z;
            if (i6 != 0) {
                context.setTheme(i6);
                context.getTheme().applyStyle(this.Z, true);
            }
            if (z6 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof LifecycleOwner) {
                    if (((LifecycleOwner) activity2).getF().d.compareTo(Lifecycle.State.h) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.V && !this.W) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (localeListCompatB2 != null) {
            Api24Impl.c(Api24Impl.b(context.getResources().getConfiguration()));
        }
        if (i2 == 0) {
            O(context).e();
        } else {
            AutoTimeNightModeManager autoTimeNightModeManager = this.c0;
            if (autoTimeNightModeManager != null) {
                autoTimeNightModeManager.a();
            }
        }
        AutoBatteryNightModeManager autoBatteryNightModeManager = this.d0;
        if (i2 == 3) {
            if (autoBatteryNightModeManager == null) {
                this.d0 = new AutoBatteryNightModeManager(context);
            }
            this.d0.e();
        } else if (autoBatteryNightModeManager != null) {
            autoBatteryNightModeManager.a();
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    public final void D(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.q != null) {
            j.m("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof AppCompatWindowCallback) {
            j.m("AppCompat has already installed itself into the Window");
            return;
        }
        AppCompatWindowCallback appCompatWindowCallback = new AppCompatWindowCallback(callback);
        this.r = appCompatWindowCallback;
        window.setCallback(appCompatWindowCallback);
        Context context = this.p;
        TintTypedArray tintTypedArray = new TintTypedArray(context, context.obtainStyledAttributes((AttributeSet) null, o0));
        Drawable drawableC = tintTypedArray.c(0);
        if (drawableC != null) {
            window.setBackgroundDrawable(drawableC);
        }
        tintTypedArray.f();
        this.q = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.l0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.m0) != null) {
            Api33Impl.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.m0 = null;
        }
        Object obj = this.o;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.l0 = Api33Impl.a(activity);
            } else {
                this.l0 = null;
            }
        } else {
            this.l0 = null;
        }
        Y();
    }

    public final void F(int i, PanelFeatureState panelFeatureState, MenuBuilder menuBuilder) {
        if (menuBuilder == null) {
            if (panelFeatureState == null && i >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.R;
                if (i < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i];
                }
            }
            if (panelFeatureState != null) {
                menuBuilder = panelFeatureState.h;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.m) && !this.W) {
            AppCompatWindowCallback appCompatWindowCallback = this.r;
            Window.Callback callback = this.q.getCallback();
            appCompatWindowCallback.getClass();
            try {
                appCompatWindowCallback.j = true;
                callback.onPanelClosed(i, menuBuilder);
            } finally {
                appCompatWindowCallback.j = false;
            }
        }
    }

    public final void G(MenuBuilder menuBuilder) {
        if (this.Q) {
            return;
        }
        this.Q = true;
        this.w.i();
        Window.Callback callback = this.q.getCallback();
        if (callback != null && !this.W) {
            callback.onPanelClosed(108, menuBuilder);
        }
        this.Q = false;
    }

    public final void H(PanelFeatureState panelFeatureState, boolean z) {
        ViewGroup viewGroup;
        DecorContentParent decorContentParent;
        if (z && panelFeatureState.a == 0 && (decorContentParent = this.w) != null && decorContentParent.b()) {
            G(panelFeatureState.h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.p.getSystemService("window");
        if (windowManager != null && panelFeatureState.m && (viewGroup = panelFeatureState.e) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                F(panelFeatureState.a, panelFeatureState, null);
            }
        }
        panelFeatureState.k = false;
        panelFeatureState.l = false;
        panelFeatureState.m = false;
        panelFeatureState.f = null;
        panelFeatureState.n = true;
        if (this.S == panelFeatureState) {
            this.S = null;
        }
        if (panelFeatureState.a == 0) {
            Y();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8 A[RETURN] */
    public final boolean J(KeyEvent keyEvent) {
        int keyCode;
        PanelFeatureState panelFeatureStateP;
        DecorContentParent decorContentParent;
        Context context;
        boolean z;
        boolean zF;
        boolean zW;
        AudioManager audioManager;
        PanelFeatureState panelFeatureStateP2;
        Object obj = this.o;
        if (((obj instanceof KeyEventDispatcher.Component) || (obj instanceof AppCompatDialog)) && this.q.getDecorView() != null) {
            WeakHashMap weakHashMap = ViewCompat.a;
        }
        if (keyEvent.getKeyCode() == 82) {
            AppCompatWindowCallback appCompatWindowCallback = this.r;
            Window.Callback callback = this.q.getCallback();
            appCompatWindowCallback.getClass();
            try {
                appCompatWindowCallback.i = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                appCompatWindowCallback.i = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.T = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                panelFeatureStateP2 = P(0);
                                if (!panelFeatureStateP2.m) {
                                    W(panelFeatureStateP2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.z == null) {
                                panelFeatureStateP = P(0);
                                decorContentParent = this.w;
                                context = this.p;
                                if (decorContentParent != null || !decorContentParent.d() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                    z = panelFeatureStateP.m;
                                    if (!z || panelFeatureStateP.l) {
                                        H(panelFeatureStateP, true);
                                        zF = z;
                                    } else if (panelFeatureStateP.k) {
                                        if (panelFeatureStateP.o) {
                                            panelFeatureStateP.k = false;
                                            zW = W(panelFeatureStateP, keyEvent);
                                        } else {
                                            zW = true;
                                        }
                                        if (zW) {
                                            U(panelFeatureStateP, keyEvent);
                                            zF = true;
                                        } else {
                                            zF = false;
                                        }
                                    } else {
                                        zF = false;
                                    }
                                } else if (this.w.b()) {
                                    zF = this.w.f();
                                } else if (this.W || !W(panelFeatureStateP, keyEvent)) {
                                    zF = false;
                                } else {
                                    zF = this.w.g();
                                }
                                if (zF) {
                                    audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (T()) {
                        return false;
                    }
                }
            } catch (Throwable th) {
                appCompatWindowCallback.i = false;
                throw th;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.T = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        panelFeatureStateP2 = P(0);
                        if (!panelFeatureStateP2.m) {
                            W(panelFeatureStateP2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.z == null) {
                        panelFeatureStateP = P(0);
                        decorContentParent = this.w;
                        context = this.p;
                        if (decorContentParent != null) {
                            z = panelFeatureStateP.m;
                            if (z) {
                                H(panelFeatureStateP, true);
                                zF = z;
                            } else {
                                H(panelFeatureStateP, true);
                                zF = z;
                            }
                        } else {
                            z = panelFeatureStateP.m;
                            if (z) {
                                H(panelFeatureStateP, true);
                                zF = z;
                            } else {
                                H(panelFeatureStateP, true);
                                zF = z;
                            }
                        }
                        if (zF) {
                            audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                    }
                }
                return false;
            }
            if (T()) {
                return false;
            }
        }
        return true;
    }

    public final void K(int i) {
        PanelFeatureState panelFeatureStateP = P(i);
        if (panelFeatureStateP.h != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateP.h.t(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateP.p = bundle;
            }
            panelFeatureStateP.h.w();
            panelFeatureStateP.h.clear();
        }
        panelFeatureStateP.o = true;
        panelFeatureStateP.n = true;
        if ((i == 108 || i == 0) && this.w != null) {
            PanelFeatureState panelFeatureStateP2 = P(0);
            panelFeatureStateP2.k = false;
            W(panelFeatureStateP2, null);
        }
    }

    public final void L() {
        ViewGroup viewGroup;
        if (this.F) {
            return;
        }
        Context context = this.p;
        int[] iArr = androidx.appcompat.R.styleable.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            j.m("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            v(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            v(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            v(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            v(10);
        }
        this.O = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        M();
        this.q.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.P) {
            viewGroup = this.N ? (ViewGroup) layoutInflaterFrom.inflate(com.motorola.motobuds.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.motorola.motobuds.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.O) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.motorola.motobuds.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.M = false;
            this.L = false;
        } else if (this.L) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.motorola.motobuds.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ContextThemeWrapper(context, typedValue.resourceId) : context).inflate(com.motorola.motobuds.R.layout.abc_screen_toolbar, (ViewGroup) null);
            DecorContentParent decorContentParent = (DecorContentParent) viewGroup.findViewById(com.motorola.motobuds.R.id.decor_content_parent);
            this.w = decorContentParent;
            decorContentParent.setWindowCallback(this.q.getCallback());
            if (this.M) {
                this.w.h(109);
            }
            if (this.J) {
                this.w.h(2);
            }
            if (this.K) {
                this.w.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.L + ", windowActionBarOverlay: " + this.M + ", android:windowIsFloating: " + this.O + ", windowActionModeOverlay: " + this.N + ", windowNoTitle: " + this.P + " }");
        }
        ViewCompat.E(viewGroup, new OnApplyWindowInsetsListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
                boolean z;
                boolean z2;
                int iK = windowInsetsCompat.k();
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                Context context2 = appCompatDelegateImpl.p;
                int iK2 = windowInsetsCompat.k();
                ActionBarContextView actionBarContextView = appCompatDelegateImpl.A;
                if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    z = false;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) appCompatDelegateImpl.A.getLayoutParams();
                    boolean z3 = true;
                    if (appCompatDelegateImpl.A.isShown()) {
                        if (appCompatDelegateImpl.i0 == null) {
                            appCompatDelegateImpl.i0 = new Rect();
                            appCompatDelegateImpl.j0 = new Rect();
                        }
                        Rect rect = appCompatDelegateImpl.i0;
                        Rect rect2 = appCompatDelegateImpl.j0;
                        rect.set(windowInsetsCompat.i(), windowInsetsCompat.k(), windowInsetsCompat.j(), windowInsetsCompat.h());
                        ViewUtils.a(appCompatDelegateImpl.G, rect, rect2);
                        int i = rect.top;
                        int i2 = rect.left;
                        int i3 = rect.right;
                        WindowInsetsCompat windowInsetsCompatK = ViewCompat.k(appCompatDelegateImpl.G);
                        int i4 = windowInsetsCompatK == null ? 0 : windowInsetsCompatK.i();
                        int iJ = windowInsetsCompatK == null ? 0 : windowInsetsCompatK.j();
                        if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                            z2 = false;
                        } else {
                            marginLayoutParams.topMargin = i;
                            marginLayoutParams.leftMargin = i2;
                            marginLayoutParams.rightMargin = i3;
                            z2 = true;
                        }
                        if (i <= 0 || appCompatDelegateImpl.I != null) {
                            View view2 = appCompatDelegateImpl.I;
                            if (view2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                                int i5 = marginLayoutParams2.height;
                                int i6 = marginLayoutParams.topMargin;
                                if (i5 != i6 || marginLayoutParams2.leftMargin != i4 || marginLayoutParams2.rightMargin != iJ) {
                                    marginLayoutParams2.height = i6;
                                    marginLayoutParams2.leftMargin = i4;
                                    marginLayoutParams2.rightMargin = iJ;
                                    appCompatDelegateImpl.I.setLayoutParams(marginLayoutParams2);
                                }
                            }
                        } else {
                            View view3 = new View(context2);
                            appCompatDelegateImpl.I = view3;
                            view3.setVisibility(8);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                            layoutParams.leftMargin = i4;
                            layoutParams.rightMargin = iJ;
                            appCompatDelegateImpl.G.addView(appCompatDelegateImpl.I, -1, layoutParams);
                        }
                        View view4 = appCompatDelegateImpl.I;
                        z3 = view4 != null;
                        if (z3 && view4.getVisibility() != 0) {
                            View view5 = appCompatDelegateImpl.I;
                            view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? ContextCompat.c(context2, com.motorola.motobuds.R.color.abc_decor_view_status_guard_light) : ContextCompat.c(context2, com.motorola.motobuds.R.color.abc_decor_view_status_guard));
                        }
                        if (!appCompatDelegateImpl.N && z3) {
                            iK2 = 0;
                        }
                        z = z3;
                        z3 = z2;
                    } else if (marginLayoutParams.topMargin != 0) {
                        marginLayoutParams.topMargin = 0;
                        z = false;
                    } else {
                        z = false;
                        z3 = false;
                    }
                    if (z3) {
                        appCompatDelegateImpl.A.setLayoutParams(marginLayoutParams);
                    }
                }
                View view6 = appCompatDelegateImpl.I;
                if (view6 != null) {
                    view6.setVisibility(z ? 0 : 8);
                }
                return ViewCompat.r(view, iK != iK2 ? windowInsetsCompat.p(windowInsetsCompat.i(), iK2, windowInsetsCompat.j(), windowInsetsCompat.h()) : windowInsetsCompat);
            }
        });
        if (this.w == null) {
            this.H = (TextView) viewGroup.findViewById(com.motorola.motobuds.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.motorola.motobuds.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.q.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.q.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ContentFrameLayout.OnAttachListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.5
            @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
            public final void onDetachedFromWindow() {
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                DecorContentParent decorContentParent2 = appCompatDelegateImpl.w;
                if (decorContentParent2 != null) {
                    decorContentParent2.i();
                }
                if (appCompatDelegateImpl.B != null) {
                    appCompatDelegateImpl.q.getDecorView().removeCallbacks(appCompatDelegateImpl.C);
                    if (appCompatDelegateImpl.B.isShowing()) {
                        try {
                            appCompatDelegateImpl.B.dismiss();
                        } catch (IllegalArgumentException unused2) {
                        }
                    }
                    appCompatDelegateImpl.B = null;
                }
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = appCompatDelegateImpl.D;
                if (viewPropertyAnimatorCompat != null) {
                    viewPropertyAnimatorCompat.b();
                }
                MenuBuilder menuBuilder = appCompatDelegateImpl.P(0).h;
                if (menuBuilder != null) {
                    menuBuilder.c(true);
                }
            }
        });
        this.G = viewGroup;
        Object obj = this.o;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.v;
        if (!TextUtils.isEmpty(title)) {
            DecorContentParent decorContentParent2 = this.w;
            if (decorContentParent2 != null) {
                decorContentParent2.setWindowTitle(title);
            } else {
                ActionBar actionBar = this.t;
                if (actionBar != null) {
                    actionBar.x(title);
                } else {
                    TextView textView = this.H;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.G.findViewById(R.id.content);
        View decorView = this.q.getDecorView();
        contentFrameLayout2.l.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.F = true;
        PanelFeatureState panelFeatureStateP = P(0);
        if (this.W || panelFeatureStateP.h != null) {
            return;
        }
        R(108);
    }

    public final void M() {
        if (this.q == null) {
            Object obj = this.o;
            if (obj instanceof Activity) {
                D(((Activity) obj).getWindow());
            }
        }
        if (this.q != null) {
            return;
        }
        j.m("We have not been given a Window");
    }

    public final Context N() {
        Q();
        ActionBar actionBar = this.t;
        Context contextI = actionBar != null ? actionBar.i() : null;
        return contextI == null ? this.p : contextI;
    }

    public final AutoNightModeManager O(Context context) {
        if (this.c0 == null) {
            if (TwilightManager.d == null) {
                Context applicationContext = context.getApplicationContext();
                TwilightManager.d = new TwilightManager(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.c0 = new AutoTimeNightModeManager(TwilightManager.d);
        }
        return this.c0;
    }

    public final PanelFeatureState P(int i) {
        PanelFeatureState[] panelFeatureStateArr = this.R;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.R = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState();
        panelFeatureState2.a = i;
        panelFeatureState2.n = false;
        panelFeatureStateArr[i] = panelFeatureState2;
        return panelFeatureState2;
    }

    public final void Q() {
        L();
        if (this.L && this.t == null) {
            Object obj = this.o;
            if (obj instanceof Activity) {
                this.t = new WindowDecorActionBar((Activity) obj, this.M);
            } else if (obj instanceof Dialog) {
                this.t = new WindowDecorActionBar((Dialog) obj);
            }
            ActionBar actionBar = this.t;
            if (actionBar != null) {
                actionBar.p(this.h0);
            }
        }
    }

    public final void R(int i) {
        this.f0 = (1 << i) | this.f0;
        if (this.e0) {
            return;
        }
        View decorView = this.q.getDecorView();
        WeakHashMap weakHashMap = ViewCompat.a;
        decorView.postOnAnimation(this.g0);
        this.e0 = true;
    }

    public final int S(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            j.m("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.d0 == null) {
                            this.d0 = new AutoBatteryNightModeManager(context);
                        }
                        return this.d0.c();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return O(context).c();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean T() {
        boolean z = this.T;
        this.T = false;
        PanelFeatureState panelFeatureStateP = P(0);
        if (!panelFeatureStateP.m) {
            ActionMode actionMode = this.z;
            if (actionMode != null) {
                actionMode.c();
                return true;
            }
            Q();
            ActionBar actionBar = this.t;
            if (actionBar == null || !actionBar.f()) {
                return false;
            }
        } else if (!z) {
            H(panelFeatureStateP, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0192  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public final void U(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = panelFeatureState.m;
        int i2 = panelFeatureState.a;
        if (z || this.W) {
            return;
        }
        Context context = this.p;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.q.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, panelFeatureState.h)) {
            H(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && W(panelFeatureState, keyEvent)) {
            ViewGroup viewGroup = panelFeatureState.e;
            if (viewGroup != null && !panelFeatureState.n) {
                View view = panelFeatureState.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                }
                panelFeatureState.l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = panelFeatureState.c;
                layoutParams2.windowAnimations = panelFeatureState.d;
                windowManager.addView(panelFeatureState.e, layoutParams2);
                panelFeatureState.m = true;
                if (i2 == 0) {
                    Y();
                }
            }
            if (viewGroup == null) {
                Context contextN = N();
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = contextN.getResources().newTheme();
                themeNewTheme.setTo(contextN.getTheme());
                themeNewTheme.resolveAttribute(com.motorola.motobuds.R.attr.actionBarPopupTheme, typedValue, true);
                int i3 = typedValue.resourceId;
                if (i3 != 0) {
                    themeNewTheme.applyStyle(i3, true);
                }
                themeNewTheme.resolveAttribute(com.motorola.motobuds.R.attr.panelMenuListTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    themeNewTheme.applyStyle(i4, true);
                } else {
                    themeNewTheme.applyStyle(com.motorola.motobuds.R.style.Theme_AppCompat_CompactMenu, true);
                }
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(contextN, 0);
                contextThemeWrapper.getTheme().setTo(themeNewTheme);
                panelFeatureState.j = contextThemeWrapper;
                TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(androidx.appcompat.R.styleable.j);
                panelFeatureState.b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                panelFeatureState.d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                panelFeatureState.e = new ListMenuDecorView(panelFeatureState.j);
                panelFeatureState.c = 81;
            } else if (panelFeatureState.n && viewGroup.getChildCount() > 0) {
                panelFeatureState.e.removeAllViews();
            }
            View view2 = panelFeatureState.g;
            if (view2 == null) {
                if (panelFeatureState.h != null) {
                    if (this.y == null) {
                        this.y = new PanelMenuPresenterCallback();
                    }
                    PanelMenuPresenterCallback panelMenuPresenterCallback = this.y;
                    if (panelFeatureState.i == null) {
                        ListMenuPresenter listMenuPresenter = new ListMenuPresenter(panelFeatureState.j);
                        panelFeatureState.i = listMenuPresenter;
                        listMenuPresenter.j = panelMenuPresenterCallback;
                        MenuBuilder menuBuilder = panelFeatureState.h;
                        menuBuilder.b(listMenuPresenter, menuBuilder.a);
                    }
                    View view3 = (View) panelFeatureState.i.b(panelFeatureState.e);
                    panelFeatureState.f = view3;
                    if (view3 != null) {
                    }
                }
                panelFeatureState.n = true;
                return;
            }
            panelFeatureState.f = view2;
            if (panelFeatureState.f != null && (panelFeatureState.g != null || panelFeatureState.i.a().getCount() > 0)) {
                ViewGroup.LayoutParams layoutParams3 = panelFeatureState.f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                panelFeatureState.e.setBackgroundResource(panelFeatureState.b);
                ViewParent parent = panelFeatureState.f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(panelFeatureState.f);
                }
                panelFeatureState.e.addView(panelFeatureState.f, layoutParams3);
                if (!panelFeatureState.f.hasFocus()) {
                    panelFeatureState.f.requestFocus();
                }
            }
            panelFeatureState.n = true;
            return;
            i = -2;
            panelFeatureState.l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = panelFeatureState.c;
            layoutParams4.windowAnimations = panelFeatureState.d;
            windowManager.addView(panelFeatureState.e, layoutParams4);
            panelFeatureState.m = true;
            if (i2 == 0) {
                Y();
            }
        }
    }

    public final boolean V(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent) {
        MenuBuilder menuBuilder;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.k || W(panelFeatureState, keyEvent)) && (menuBuilder = panelFeatureState.h) != null) {
            return menuBuilder.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f  */
    public final boolean W(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        MenuBuilder menuBuilder;
        DecorContentParent decorContentParent;
        DecorContentParent decorContentParent2;
        Resources.Theme themeNewTheme;
        DecorContentParent decorContentParent3;
        DecorContentParent decorContentParent4;
        if (!this.W) {
            boolean z = panelFeatureState.k;
            int i = panelFeatureState.a;
            if (z) {
                return true;
            }
            PanelFeatureState panelFeatureState2 = this.S;
            if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
                H(panelFeatureState2, false);
            }
            Window.Callback callback = this.q.getCallback();
            if (callback != null) {
                panelFeatureState.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (decorContentParent4 = this.w) != null) {
                decorContentParent4.c();
            }
            if (panelFeatureState.g == null && (!z2 || !(this.t instanceof ToolbarActionBar))) {
                MenuBuilder menuBuilder2 = panelFeatureState.h;
                if (menuBuilder2 == null || panelFeatureState.o) {
                    if (menuBuilder2 == null) {
                        Context context = this.p;
                        if ((i == 0 || i == 108) && this.w != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.motorola.motobuds.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.motorola.motobuds.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.motorola.motobuds.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, 0);
                                contextThemeWrapper.getTheme().setTo(themeNewTheme);
                                context = contextThemeWrapper;
                            }
                        }
                        MenuBuilder menuBuilder3 = new MenuBuilder(context);
                        menuBuilder3.e = this;
                        MenuBuilder menuBuilder4 = panelFeatureState.h;
                        if (menuBuilder3 != menuBuilder4) {
                            if (menuBuilder4 != null) {
                                menuBuilder4.r(panelFeatureState.i);
                            }
                            panelFeatureState.h = menuBuilder3;
                            ListMenuPresenter listMenuPresenter = panelFeatureState.i;
                            if (listMenuPresenter != null) {
                                menuBuilder3.b(listMenuPresenter, menuBuilder3.a);
                            }
                        }
                        if (panelFeatureState.h != null) {
                            if (z2 && (decorContentParent2 = this.w) != null) {
                                if (this.x == null) {
                                    this.x = new ActionMenuPresenterCallback();
                                }
                                decorContentParent2.a(panelFeatureState.h, this.x);
                            }
                            panelFeatureState.h.w();
                            if (callback.onCreatePanelMenu(i, panelFeatureState.h)) {
                                panelFeatureState.o = false;
                            } else {
                                menuBuilder = panelFeatureState.h;
                                if (menuBuilder != null) {
                                    if (menuBuilder != null) {
                                        menuBuilder.r(panelFeatureState.i);
                                    }
                                    panelFeatureState.h = null;
                                }
                                if (z2 && (decorContentParent = this.w) != null) {
                                    decorContentParent.a(null, this.x);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            if (this.x == null) {
                                this.x = new ActionMenuPresenterCallback();
                            }
                            decorContentParent2.a(panelFeatureState.h, this.x);
                        }
                        panelFeatureState.h.w();
                        if (callback.onCreatePanelMenu(i, panelFeatureState.h)) {
                            menuBuilder = panelFeatureState.h;
                            if (menuBuilder != null) {
                                if (menuBuilder != null) {
                                    menuBuilder.r(panelFeatureState.i);
                                }
                                panelFeatureState.h = null;
                            }
                            if (z2) {
                                decorContentParent.a(null, this.x);
                            }
                        } else {
                            panelFeatureState.o = false;
                        }
                    }
                }
                panelFeatureState.h.w();
                Bundle bundle = panelFeatureState.p;
                if (bundle != null) {
                    panelFeatureState.h.s(bundle);
                    panelFeatureState.p = null;
                }
                if (!callback.onPreparePanel(0, panelFeatureState.g, panelFeatureState.h)) {
                    if (z2 && (decorContentParent3 = this.w) != null) {
                        decorContentParent3.a(null, this.x);
                    }
                    panelFeatureState.h.v();
                    return false;
                }
                panelFeatureState.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                panelFeatureState.h.v();
            }
            panelFeatureState.k = true;
            panelFeatureState.l = false;
            this.S = panelFeatureState;
            return true;
        }
        return false;
    }

    public final void X() {
        if (this.F) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void Y() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.l0 != null && (P(0).m || this.z != null)) {
                z = true;
            }
            if (z && this.m0 == null) {
                this.m0 = Api33Impl.b(this.l0, this);
            } else {
                if (z || (onBackInvokedCallback = this.m0) == null) {
                    return;
                }
                Api33Impl.c(this.l0, onBackInvokedCallback);
                this.m0 = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final boolean a(MenuBuilder menuBuilder, MenuItem menuItem) {
        PanelFeatureState panelFeatureState;
        Window.Callback callback = this.q.getCallback();
        if (callback != null && !this.W) {
            MenuBuilder menuBuilderK = menuBuilder.k();
            PanelFeatureState[] panelFeatureStateArr = this.R;
            int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
            for (int i = 0; i < length; i++) {
                panelFeatureState = panelFeatureStateArr[i];
                if (panelFeatureState != null && panelFeatureState.h == menuBuilderK) {
                    if (panelFeatureState != null) {
                        return callback.onMenuItemSelected(panelFeatureState.a, menuItem);
                    }
                }
            }
            panelFeatureState = null;
            if (panelFeatureState != null) {
                return callback.onMenuItemSelected(panelFeatureState.a, menuItem);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final void b(MenuBuilder menuBuilder) {
        DecorContentParent decorContentParent = this.w;
        if (decorContentParent == null || !decorContentParent.d() || (ViewConfiguration.get(this.p).hasPermanentMenuKey() && !this.w.e())) {
            PanelFeatureState panelFeatureStateP = P(0);
            panelFeatureStateP.n = true;
            H(panelFeatureStateP, false);
            U(panelFeatureStateP, null);
            return;
        }
        Window.Callback callback = this.q.getCallback();
        if (this.w.b()) {
            this.w.f();
            if (this.W) {
                return;
            }
            callback.onPanelClosed(108, P(0).h);
            return;
        }
        if (callback == null || this.W) {
            return;
        }
        if (this.e0 && (1 & this.f0) != 0) {
            View decorView = this.q.getDecorView();
            Runnable runnable = this.g0;
            decorView.removeCallbacks(runnable);
            ((AnonymousClass2) runnable).run();
        }
        PanelFeatureState panelFeatureStateP2 = P(0);
        MenuBuilder menuBuilder2 = panelFeatureStateP2.h;
        if (menuBuilder2 == null || panelFeatureStateP2.o || !callback.onPreparePanel(0, panelFeatureStateP2.g, menuBuilder2)) {
            return;
        }
        callback.onMenuOpened(108, panelFeatureStateP2.h);
        this.w.g();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void c(View view, ViewGroup.LayoutParams layoutParams) {
        L();
        ((ViewGroup) this.G.findViewById(R.id.content)).addView(view, layoutParams);
        this.r.a(this.q.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final Context d(final Context context) {
        this.U = true;
        int i = this.Y;
        if (i == -100) {
            i = AppCompatDelegate.g;
        }
        int iS = S(context, i);
        if (AppCompatDelegate.m(context) && AppCompatDelegate.m(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (AppCompatDelegate.n) {
                    try {
                        LocaleListCompat localeListCompat = AppCompatDelegate.h;
                        if (localeListCompat == null) {
                            if (AppCompatDelegate.i == null) {
                                AppCompatDelegate.i = LocaleListCompat.b(AppLocalesStorageHelper.b(context));
                            }
                            if (!AppCompatDelegate.i.d()) {
                                AppCompatDelegate.h = AppCompatDelegate.i;
                            }
                        } else if (!localeListCompat.equals(AppCompatDelegate.i)) {
                            LocaleListCompat localeListCompat2 = AppCompatDelegate.h;
                            AppCompatDelegate.i = localeListCompat2;
                            AppLocalesStorageHelper.a(context, localeListCompat2.f());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!AppCompatDelegate.k) {
                AppCompatDelegate.f.execute(new Runnable() { // from class: androidx.appcompat.app.a
                    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
                    @Override // java.lang.Runnable
                    public final void run() {
                        LocaleListCompat localeListCompatG;
                        Object systemService;
                        Context contextF;
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 33) {
                            AppCompatDelegate.SerialExecutor serialExecutor = AppCompatDelegate.f;
                            Context context2 = context;
                            ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                            if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                                if (i2 >= 33) {
                                    Iterator it = AppCompatDelegate.l.iterator();
                                    while (true) {
                                        IndexBasedArrayIterator indexBasedArrayIterator = (IndexBasedArrayIterator) it;
                                        if (!indexBasedArrayIterator.hasNext()) {
                                            systemService = null;
                                            break;
                                        }
                                        AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) indexBasedArrayIterator.next()).get();
                                        if (appCompatDelegate != null && (contextF = appCompatDelegate.f()) != null) {
                                            systemService = contextF.getSystemService("locale");
                                            break;
                                        }
                                    }
                                    if (systemService != null) {
                                        localeListCompatG = LocaleListCompat.g(AppCompatDelegate.Api33Impl.a(systemService));
                                    } else {
                                        localeListCompatG = LocaleListCompat.b;
                                    }
                                } else {
                                    localeListCompatG = AppCompatDelegate.h;
                                    if (localeListCompatG == null) {
                                        localeListCompatG = LocaleListCompat.b;
                                    }
                                }
                                if (localeListCompatG.d()) {
                                    String strB = AppLocalesStorageHelper.b(context2);
                                    Object systemService2 = context2.getSystemService("locale");
                                    if (systemService2 != null) {
                                        AppCompatDelegate.Api33Impl.b(systemService2, AppCompatDelegate.Api24Impl.a(strB));
                                    }
                                }
                                context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                            }
                        }
                        AppCompatDelegate.k = true;
                    }
                });
            }
        }
        LocaleListCompat localeListCompatE = E(context);
        Configuration configuration = null;
        if (context instanceof android.view.ContextThemeWrapper) {
            try {
                ((android.view.ContextThemeWrapper) context).applyOverrideConfiguration(I(context, iS, localeListCompatE, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).a(I(context, iS, localeListCompatE, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!p0) {
            return context;
        }
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (!configuration3.equals(configuration4)) {
            configuration = new Configuration();
            configuration.fontScale = 0.0f;
            if (configuration3.diff(configuration4) != 0) {
                float f = configuration3.fontScale;
                float f2 = configuration4.fontScale;
                if (f != f2) {
                    configuration.fontScale = f2;
                }
                int i2 = configuration3.mcc;
                int i3 = configuration4.mcc;
                if (i2 != i3) {
                    configuration.mcc = i3;
                }
                int i4 = configuration3.mnc;
                int i5 = configuration4.mnc;
                if (i4 != i5) {
                    configuration.mnc = i5;
                }
                Api24Impl.a(configuration3, configuration4, configuration);
                int i6 = configuration3.touchscreen;
                int i7 = configuration4.touchscreen;
                if (i6 != i7) {
                    configuration.touchscreen = i7;
                }
                int i8 = configuration3.keyboard;
                int i9 = configuration4.keyboard;
                if (i8 != i9) {
                    configuration.keyboard = i9;
                }
                int i10 = configuration3.keyboardHidden;
                int i11 = configuration4.keyboardHidden;
                if (i10 != i11) {
                    configuration.keyboardHidden = i11;
                }
                int i12 = configuration3.navigation;
                int i13 = configuration4.navigation;
                if (i12 != i13) {
                    configuration.navigation = i13;
                }
                int i14 = configuration3.navigationHidden;
                int i15 = configuration4.navigationHidden;
                if (i14 != i15) {
                    configuration.navigationHidden = i15;
                }
                int i16 = configuration3.orientation;
                int i17 = configuration4.orientation;
                if (i16 != i17) {
                    configuration.orientation = i17;
                }
                int i18 = configuration3.screenLayout & 15;
                int i19 = configuration4.screenLayout & 15;
                if (i18 != i19) {
                    configuration.screenLayout |= i19;
                }
                int i20 = configuration3.screenLayout & 192;
                int i21 = configuration4.screenLayout & 192;
                if (i20 != i21) {
                    configuration.screenLayout |= i21;
                }
                int i22 = configuration3.screenLayout & 48;
                int i23 = configuration4.screenLayout & 48;
                if (i22 != i23) {
                    configuration.screenLayout |= i23;
                }
                int i24 = configuration3.screenLayout & 768;
                int i25 = configuration4.screenLayout & 768;
                if (i24 != i25) {
                    configuration.screenLayout |= i25;
                }
                int i26 = configuration3.colorMode & 3;
                int i27 = configuration4.colorMode & 3;
                if (i26 != i27) {
                    configuration.colorMode |= i27;
                }
                int i28 = configuration3.colorMode & 12;
                int i29 = configuration4.colorMode & 12;
                if (i28 != i29) {
                    configuration.colorMode |= i29;
                }
                int i30 = configuration3.uiMode & 15;
                int i31 = configuration4.uiMode & 15;
                if (i30 != i31) {
                    configuration.uiMode |= i31;
                }
                int i32 = configuration3.uiMode & 48;
                int i33 = configuration4.uiMode & 48;
                if (i32 != i33) {
                    configuration.uiMode |= i33;
                }
                int i34 = configuration3.screenWidthDp;
                int i35 = configuration4.screenWidthDp;
                if (i34 != i35) {
                    configuration.screenWidthDp = i35;
                }
                int i36 = configuration3.screenHeightDp;
                int i37 = configuration4.screenHeightDp;
                if (i36 != i37) {
                    configuration.screenHeightDp = i37;
                }
                int i38 = configuration3.smallestScreenWidthDp;
                int i39 = configuration4.smallestScreenWidthDp;
                if (i38 != i39) {
                    configuration.smallestScreenWidthDp = i39;
                }
                int i40 = configuration3.densityDpi;
                int i41 = configuration4.densityDpi;
                if (i40 != i41) {
                    configuration.densityDpi = i41;
                }
            }
        }
        Configuration configurationI = I(context, iS, localeListCompatE, configuration, true);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, com.motorola.motobuds.R.style.Theme_AppCompat_Empty);
        contextThemeWrapper.a(configurationI);
        try {
            if (context.getTheme() != null) {
                ResourcesCompat.ThemeCompat.a(contextThemeWrapper.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return contextThemeWrapper;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final View e(int i) {
        L();
        return this.q.findViewById(i);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final Context f() {
        return this.p;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final ActionBarDrawerToggle.Delegate g() {
        return new ActionBarDrawableToggleImpl();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final int h() {
        return this.Y;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final MenuInflater i() {
        if (this.u == null) {
            Q();
            ActionBar actionBar = this.t;
            this.u = new SupportMenuInflater(actionBar != null ? actionBar.i() : this.p);
        }
        return this.u;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final ActionBar j() {
        Q();
        return this.t;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void k() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.p);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void l() {
        if (this.t != null) {
            Q();
            if (this.t.j()) {
                return;
            }
            R(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void n(Configuration configuration) {
        if (this.L && this.F) {
            Q();
            ActionBar actionBar = this.t;
            if (actionBar != null) {
                actionBar.k();
            }
        }
        AppCompatDrawableManager appCompatDrawableManagerA = AppCompatDrawableManager.a();
        Context context = this.p;
        synchronized (appCompatDrawableManagerA) {
            ResourceManagerInternal resourceManagerInternal = appCompatDrawableManagerA.a;
            synchronized (resourceManagerInternal) {
                LongSparseArray longSparseArray = (LongSparseArray) resourceManagerInternal.b.get(context);
                if (longSparseArray != null) {
                    longSparseArray.a();
                }
            }
        }
        this.X = new Configuration(this.p.getResources().getConfiguration());
        C(false, false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void o() {
        String strC;
        this.U = true;
        C(false, true);
        M();
        Object obj = this.o;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = NavUtils.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                ActionBar actionBar = this.t;
                if (actionBar == null) {
                    this.h0 = true;
                } else {
                    actionBar.p(true);
                }
            }
            synchronized (AppCompatDelegate.m) {
                AppCompatDelegate.u(this);
                AppCompatDelegate.l.add(new WeakReference(this));
            }
        }
        this.X = new Configuration(this.p.getResources().getConfiguration());
        this.V = true;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View appCompatRatingBar;
        View view2 = null;
        if (this.k0 == null) {
            int[] iArr = androidx.appcompat.R.styleable.j;
            Context context2 = this.p;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.k0 = new AppCompatViewInflater();
            } else {
                try {
                    this.k0 = (AppCompatViewInflater) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.k0 = new AppCompatViewInflater();
                }
            }
        }
        AppCompatViewInflater appCompatViewInflater = this.k0;
        int i = VectorEnabledTintResources.a;
        appCompatViewInflater.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.appcompat.R.styleable.z, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context contextThemeWrapper = (resourceId == 0 || ((context instanceof ContextThemeWrapper) && ((ContextThemeWrapper) context).a == resourceId)) ? context : new ContextThemeWrapper(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                appCompatRatingBar = new AppCompatRatingBar(contextThemeWrapper, attributeSet);
                break;
            case 1:
                appCompatRatingBar = new AppCompatCheckedTextView(contextThemeWrapper, attributeSet);
                break;
            case 2:
                appCompatRatingBar = new AppCompatMultiAutoCompleteTextView(contextThemeWrapper, attributeSet);
                break;
            case 3:
                appCompatRatingBar = appCompatViewInflater.e(contextThemeWrapper, attributeSet);
                break;
            case 4:
                appCompatRatingBar = new AppCompatImageButton(contextThemeWrapper, attributeSet);
                break;
            case 5:
                appCompatRatingBar = new AppCompatSeekBar(contextThemeWrapper, attributeSet, com.motorola.motobuds.R.attr.seekBarStyle);
                break;
            case 6:
                appCompatRatingBar = new AppCompatSpinner(contextThemeWrapper, attributeSet, com.motorola.motobuds.R.attr.spinnerStyle);
                break;
            case 7:
                appCompatRatingBar = appCompatViewInflater.d(contextThemeWrapper, attributeSet);
                break;
            case 8:
                appCompatRatingBar = new AppCompatToggleButton(contextThemeWrapper, attributeSet);
                break;
            case 9:
                appCompatRatingBar = new AppCompatImageView(contextThemeWrapper, attributeSet);
                break;
            case 10:
                appCompatRatingBar = appCompatViewInflater.a(contextThemeWrapper, attributeSet);
                break;
            case 11:
                appCompatRatingBar = appCompatViewInflater.c(contextThemeWrapper, attributeSet);
                break;
            case 12:
                appCompatRatingBar = new AppCompatEditText(contextThemeWrapper, attributeSet, com.motorola.motobuds.R.attr.editTextStyle);
                break;
            case 13:
                appCompatRatingBar = appCompatViewInflater.b(contextThemeWrapper, attributeSet);
                break;
            default:
                appCompatRatingBar = null;
                break;
        }
        if (appCompatRatingBar == null && context != contextThemeWrapper) {
            Object[] objArr = appCompatViewInflater.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = contextThemeWrapper;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = AppCompatViewInflater.d;
                        if (i2 < 3) {
                            View viewF = appCompatViewInflater.f(contextThemeWrapper, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = appCompatViewInflater.f(contextThemeWrapper, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            appCompatRatingBar = view2;
        }
        if (appCompatRatingBar != null) {
            Context context3 = appCompatRatingBar.getContext();
            if ((context3 instanceof ContextWrapper) && appCompatRatingBar.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, AppCompatViewInflater.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    appCompatRatingBar.setOnClickListener(new AppCompatViewInflater.DeclaredOnClickListener(appCompatRatingBar, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        return appCompatRatingBar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void p() {
        if (this.o instanceof Activity) {
            synchronized (AppCompatDelegate.m) {
                AppCompatDelegate.u(this);
            }
        }
        if (this.e0) {
            this.q.getDecorView().removeCallbacks(this.g0);
        }
        this.W = true;
        if (this.Y != -100) {
            Object obj = this.o;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                n0.put(this.o.getClass().getName(), Integer.valueOf(this.Y));
            } else {
                n0.remove(this.o.getClass().getName());
            }
        } else {
            n0.remove(this.o.getClass().getName());
        }
        ActionBar actionBar = this.t;
        if (actionBar != null) {
            actionBar.l();
        }
        AutoTimeNightModeManager autoTimeNightModeManager = this.c0;
        if (autoTimeNightModeManager != null) {
            autoTimeNightModeManager.a();
        }
        AutoBatteryNightModeManager autoBatteryNightModeManager = this.d0;
        if (autoBatteryNightModeManager != null) {
            autoBatteryNightModeManager.a();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void q() {
        L();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void r() {
        Q();
        ActionBar actionBar = this.t;
        if (actionBar != null) {
            actionBar.v(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void s() {
        C(true, false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void t() {
        Q();
        ActionBar actionBar = this.t;
        if (actionBar != null) {
            actionBar.v(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final boolean v(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.P && i == 108) {
            return false;
        }
        if (this.L && i == 1) {
            this.L = false;
        }
        if (i == 1) {
            X();
            this.P = true;
            return true;
        }
        if (i == 2) {
            X();
            this.J = true;
            return true;
        }
        if (i == 5) {
            X();
            this.K = true;
            return true;
        }
        if (i == 10) {
            X();
            this.N = true;
            return true;
        }
        if (i == 108) {
            X();
            this.L = true;
            return true;
        }
        if (i != 109) {
            return this.q.requestFeature(i);
        }
        X();
        this.M = true;
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void w(int i) {
        L();
        ViewGroup viewGroup = (ViewGroup) this.G.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.p).inflate(i, viewGroup);
        this.r.a(this.q.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void x(View view) {
        L();
        ViewGroup viewGroup = (ViewGroup) this.G.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.r.a(this.q.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void y(View view, ViewGroup.LayoutParams layoutParams) {
        L();
        ViewGroup viewGroup = (ViewGroup) this.G.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.r.a(this.q.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void z(Toolbar toolbar) {
        Object obj = this.o;
        if (obj instanceof Activity) {
            Q();
            ActionBar actionBar = this.t;
            if (actionBar instanceof WindowDecorActionBar) {
                j.m("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
                return;
            }
            this.u = null;
            if (actionBar != null) {
                actionBar.l();
            }
            this.t = null;
            if (toolbar != null) {
                ToolbarActionBar toolbarActionBar = new ToolbarActionBar(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : this.v, this.r);
                this.t = toolbarActionBar;
                this.r.g = toolbarActionBar.c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.r.g = null;
            }
            l();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class PanelFeatureState {
        public int a;
        public int b;
        public int c;
        public int d;
        public ViewGroup e;
        public View f;
        public View g;
        public MenuBuilder h;
        public ListMenuPresenter i;
        public ContextThemeWrapper j;
        public boolean k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o;
        public Bundle p;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @SuppressLint({"BanParcelableUsage"})
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
            public int f;
            public boolean g;
            public Bundle h;

            public static SavedState a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f = parcel.readInt();
                boolean z = parcel.readInt() == 1;
                savedState.g = z;
                if (z) {
                    savedState.h = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f);
                parcel.writeInt(this.g ? 1 : 0);
                if (this.g) {
                    parcel.writeBundle(this.h);
                }
            }

            /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            public class AnonymousClass1 implements Parcelable.ClassLoaderCreator<SavedState> {
                @Override // android.os.Parcelable.Creator
                public final Object createFromParcel(Parcel parcel) {
                    return SavedState.a(parcel, null);
                }

                @Override // android.os.Parcelable.Creator
                public final Object[] newArray(int i) {
                    return new SavedState[i];
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.a(parcel, classLoader);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AppCompatWindowCallback extends WindowCallbackWrapper {
        public ActionBarMenuCallback g;
        public boolean h;
        public boolean i;
        public boolean j;

        public AppCompatWindowCallback(Window.Callback callback) {
            super(callback);
        }

        public final void a(Window.Callback callback) {
            try {
                this.h = true;
                callback.onContentChanged();
            } finally {
                this.h = false;
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            boolean z = this.i;
            Window.Callback callback = this.f;
            if (z) {
                return callback.dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.J(keyEvent) || callback.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (!this.f.dispatchKeyShortcutEvent(keyEvent)) {
                int keyCode = keyEvent.getKeyCode();
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.Q();
                ActionBar actionBar = appCompatDelegateImpl.t;
                if (actionBar == null || !actionBar.m(keyCode, keyEvent)) {
                    PanelFeatureState panelFeatureState = appCompatDelegateImpl.S;
                    if (panelFeatureState == null || !appCompatDelegateImpl.V(panelFeatureState, keyEvent.getKeyCode(), keyEvent)) {
                        if (appCompatDelegateImpl.S == null) {
                            PanelFeatureState panelFeatureStateP = appCompatDelegateImpl.P(0);
                            appCompatDelegateImpl.W(panelFeatureStateP, keyEvent);
                            boolean zV = appCompatDelegateImpl.V(panelFeatureStateP, keyEvent.getKeyCode(), keyEvent);
                            panelFeatureStateP.k = false;
                            if (zV) {
                            }
                        }
                        return false;
                    }
                    PanelFeatureState panelFeatureState2 = appCompatDelegateImpl.S;
                    if (panelFeatureState2 != null) {
                        panelFeatureState2.l = true;
                        return true;
                    }
                }
            }
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final void onContentChanged() {
            if (this.h) {
                this.f.onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof MenuBuilder)) {
                return this.f.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final View onCreatePanelView(int i) {
            View viewOnCreatePanelView;
            ActionBarMenuCallback actionBarMenuCallback = this.g;
            return (actionBarMenuCallback == null || (viewOnCreatePanelView = actionBarMenuCallback.onCreatePanelView(i)) == null) ? this.f.onCreatePanelView(i) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            if (i == 108) {
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.Q();
                ActionBar actionBar = appCompatDelegateImpl.t;
                if (actionBar != null) {
                    actionBar.g(true);
                }
            }
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final void onPanelClosed(int i, Menu menu) {
            if (this.j) {
                this.f.onPanelClosed(i, menu);
                return;
            }
            super.onPanelClosed(i, menu);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (i == 108) {
                appCompatDelegateImpl.Q();
                ActionBar actionBar = appCompatDelegateImpl.t;
                if (actionBar != null) {
                    actionBar.g(false);
                    return;
                }
                return;
            }
            if (i == 0) {
                PanelFeatureState panelFeatureStateP = appCompatDelegateImpl.P(i);
                if (panelFeatureStateP.m) {
                    appCompatDelegateImpl.H(panelFeatureStateP, false);
                }
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean onPreparePanel(int i, View view, Menu menu) {
            MenuBuilder menuBuilder = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
            if (i == 0 && menuBuilder == null) {
                return false;
            }
            if (menuBuilder != null) {
                menuBuilder.x = true;
            }
            ActionBarMenuCallback actionBarMenuCallback = this.g;
            if (actionBarMenuCallback != null) {
                actionBarMenuCallback.a(i);
            }
            boolean zOnPreparePanel = this.f.onPreparePanel(i, view, menu);
            if (menuBuilder != null) {
                menuBuilder.x = false;
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
            MenuBuilder menuBuilder = AppCompatDelegateImpl.this.P(0).h;
            if (menuBuilder != null) {
                super.onProvideKeyboardShortcuts(list, menuBuilder, i);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int i) {
            ViewGroup viewGroup;
            final AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            Context context = appCompatDelegateImpl.p;
            if (!appCompatDelegateImpl.E || i != 0) {
                return super.onWindowStartingActionMode(callback, i);
            }
            SupportActionModeWrapper.CallbackWrapper callbackWrapper = new SupportActionModeWrapper.CallbackWrapper(context, callback);
            ActionMode actionMode = appCompatDelegateImpl.z;
            if (actionMode != null) {
                actionMode.c();
            }
            ActionModeCallbackWrapperV9 actionModeCallbackWrapperV9 = appCompatDelegateImpl.new ActionModeCallbackWrapperV9(callbackWrapper);
            appCompatDelegateImpl.Q();
            ActionBar actionBar = appCompatDelegateImpl.t;
            if (actionBar != null) {
                appCompatDelegateImpl.z = actionBar.y(actionModeCallbackWrapperV9);
            }
            if (appCompatDelegateImpl.z == null) {
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = appCompatDelegateImpl.D;
                if (viewPropertyAnimatorCompat != null) {
                    viewPropertyAnimatorCompat.b();
                }
                ActionMode actionMode2 = appCompatDelegateImpl.z;
                if (actionMode2 != null) {
                    actionMode2.c();
                }
                if (appCompatDelegateImpl.A == null) {
                    if (appCompatDelegateImpl.O) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.motorola.motobuds.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, 0);
                            contextThemeWrapper.getTheme().setTo(themeNewTheme);
                            context = contextThemeWrapper;
                        }
                        appCompatDelegateImpl.A = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.motorola.motobuds.R.attr.actionModePopupWindowStyle);
                        appCompatDelegateImpl.B = popupWindow;
                        PopupWindowCompat.b(popupWindow, 2);
                        appCompatDelegateImpl.B.setContentView(appCompatDelegateImpl.A);
                        appCompatDelegateImpl.B.setWidth(-1);
                        context.getTheme().resolveAttribute(com.motorola.motobuds.R.attr.actionBarSize, typedValue, true);
                        appCompatDelegateImpl.A.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        appCompatDelegateImpl.B.setHeight(-2);
                        appCompatDelegateImpl.C = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.6
                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup viewGroup2;
                                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                                appCompatDelegateImpl2.B.showAtLocation(appCompatDelegateImpl2.A, 55, 0, 0);
                                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = appCompatDelegateImpl2.D;
                                if (viewPropertyAnimatorCompat2 != null) {
                                    viewPropertyAnimatorCompat2.b();
                                }
                                if (!appCompatDelegateImpl2.F || (viewGroup2 = appCompatDelegateImpl2.G) == null || !viewGroup2.isLaidOut()) {
                                    appCompatDelegateImpl2.A.setAlpha(1.0f);
                                    appCompatDelegateImpl2.A.setVisibility(0);
                                    return;
                                }
                                appCompatDelegateImpl2.A.setAlpha(0.0f);
                                ViewPropertyAnimatorCompat viewPropertyAnimatorCompatA = ViewCompat.a(appCompatDelegateImpl2.A);
                                viewPropertyAnimatorCompatA.a(1.0f);
                                appCompatDelegateImpl2.D = viewPropertyAnimatorCompatA;
                                viewPropertyAnimatorCompatA.d(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.6.1
                                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                    public final void b() {
                                        AppCompatDelegateImpl.this.A.setVisibility(0);
                                    }

                                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                    public final void c() {
                                        AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                                        appCompatDelegateImpl3.A.setAlpha(1.0f);
                                        appCompatDelegateImpl3.D.d(null);
                                        appCompatDelegateImpl3.D = null;
                                    }
                                });
                            }
                        };
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) appCompatDelegateImpl.G.findViewById(com.motorola.motobuds.R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(appCompatDelegateImpl.N()));
                            appCompatDelegateImpl.A = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (appCompatDelegateImpl.A != null) {
                    ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = appCompatDelegateImpl.D;
                    if (viewPropertyAnimatorCompat2 != null) {
                        viewPropertyAnimatorCompat2.b();
                    }
                    appCompatDelegateImpl.A.g();
                    Context context2 = appCompatDelegateImpl.A.getContext();
                    ActionBarContextView actionBarContextView = appCompatDelegateImpl.A;
                    StandaloneActionMode standaloneActionMode = new StandaloneActionMode();
                    standaloneActionMode.h = context2;
                    standaloneActionMode.i = actionBarContextView;
                    standaloneActionMode.j = actionModeCallbackWrapperV9;
                    MenuBuilder menuBuilder = new MenuBuilder(actionBarContextView.getContext());
                    menuBuilder.l = 1;
                    standaloneActionMode.m = menuBuilder;
                    menuBuilder.e = standaloneActionMode;
                    if (actionModeCallbackWrapperV9.a.e(standaloneActionMode, menuBuilder)) {
                        standaloneActionMode.i();
                        appCompatDelegateImpl.A.e(standaloneActionMode);
                        appCompatDelegateImpl.z = standaloneActionMode;
                        boolean z = appCompatDelegateImpl.F && (viewGroup = appCompatDelegateImpl.G) != null && viewGroup.isLaidOut();
                        ActionBarContextView actionBarContextView2 = appCompatDelegateImpl.A;
                        if (z) {
                            actionBarContextView2.setAlpha(0.0f);
                            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatA = ViewCompat.a(appCompatDelegateImpl.A);
                            viewPropertyAnimatorCompatA.a(1.0f);
                            appCompatDelegateImpl.D = viewPropertyAnimatorCompatA;
                            viewPropertyAnimatorCompatA.d(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.7
                                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                public final void b() {
                                    AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                                    appCompatDelegateImpl2.A.setVisibility(0);
                                    if (appCompatDelegateImpl2.A.getParent() instanceof View) {
                                        ViewCompat.v((View) appCompatDelegateImpl2.A.getParent());
                                    }
                                }

                                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                public final void c() {
                                    AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                                    appCompatDelegateImpl2.A.setAlpha(1.0f);
                                    appCompatDelegateImpl2.D.d(null);
                                    appCompatDelegateImpl2.D = null;
                                }
                            });
                        } else {
                            actionBarContextView2.setAlpha(1.0f);
                            appCompatDelegateImpl.A.setVisibility(0);
                            if (appCompatDelegateImpl.A.getParent() instanceof View) {
                                ViewCompat.v((View) appCompatDelegateImpl.A.getParent());
                            }
                        }
                        if (appCompatDelegateImpl.B != null) {
                            appCompatDelegateImpl.q.getDecorView().post(appCompatDelegateImpl.C);
                        }
                    } else {
                        appCompatDelegateImpl.z = null;
                    }
                }
                appCompatDelegateImpl.Y();
                appCompatDelegateImpl.z = appCompatDelegateImpl.z;
            }
            appCompatDelegateImpl.Y();
            ActionMode actionMode3 = appCompatDelegateImpl.z;
            if (actionMode3 != null) {
                return callbackWrapper.d(actionMode3);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) {
            return null;
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
