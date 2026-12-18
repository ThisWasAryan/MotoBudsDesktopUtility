package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.BackEventCompat;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistry$register$3;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.os.SavedStateRegistry;
import androidx.os.SavedStateRegistryOwner;
import com.motorola.motobuds.R;
import defpackage.e3;
import defpackage.i4;
import defpackage.j;
import defpackage.l;
import defpackage.r;
import defpackage.v6;
import defpackage.yb;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentManager implements FragmentResultOwner {
    public ActivityResultRegistry$register$3 C;
    public ActivityResultRegistry$register$3 D;
    public ActivityResultRegistry$register$3 E;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public FragmentManagerViewModel O;
    public boolean b;
    public ArrayList e;
    public OnBackPressedDispatcher g;
    public final v6 q;
    public final v6 r;
    public final v6 s;
    public final v6 t;
    public FragmentHostCallback w;
    public FragmentContainer x;
    public Fragment y;
    public Fragment z;
    public final ArrayList a = new ArrayList();
    public final FragmentStore c = new FragmentStore();
    public ArrayList d = new ArrayList();
    public final FragmentLayoutInflaterFactory f = new FragmentLayoutInflaterFactory(this);
    public BackStackRecord h = null;
    public final OnBackPressedCallback i = new OnBackPressedCallback() { // from class: androidx.fragment.app.FragmentManager.1
        @Override // androidx.activity.OnBackPressedCallback
        public final void d() {
            boolean zP = FragmentManager.P(3);
            FragmentManager fragmentManager = FragmentManager.this;
            if (zP) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + fragmentManager);
            }
            BackStackRecord backStackRecord = fragmentManager.h;
            if (backStackRecord != null) {
                backStackRecord.s = false;
                r rVar = new r(11, fragmentManager);
                if (backStackRecord.q == null) {
                    backStackRecord.q = new ArrayList();
                }
                backStackRecord.q.add(rVar);
                fragmentManager.h.m(false);
                fragmentManager.C(true);
                fragmentManager.I();
            }
            fragmentManager.h = null;
        }

        @Override // androidx.activity.OnBackPressedCallback
        public final void e() {
            boolean zP = FragmentManager.P(3);
            FragmentManager fragmentManager = FragmentManager.this;
            if (zP) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + fragmentManager);
            }
            OnBackPressedCallback onBackPressedCallback = fragmentManager.i;
            ArrayList arrayList = fragmentManager.n;
            fragmentManager.C(true);
            if (fragmentManager.h == null) {
                if (onBackPressedCallback.a) {
                    if (FragmentManager.P(3)) {
                        Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                    }
                    fragmentManager.Z();
                    return;
                } else {
                    if (FragmentManager.P(3)) {
                        Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                    }
                    fragmentManager.g.c();
                    return;
                }
            }
            if (!arrayList.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(FragmentManager.J(fragmentManager.h));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    OnBackStackChangedListener onBackStackChangedListener = (OnBackStackChangedListener) obj;
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        onBackStackChangedListener.a((Fragment) it.next(), true);
                    }
                }
            }
            ArrayList arrayList2 = fragmentManager.h.a;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                Fragment fragment = ((FragmentTransaction.Op) obj2).b;
                if (fragment != null) {
                    fragment.s = false;
                }
            }
            for (SpecialEffectsController specialEffectsController : fragmentManager.g(new ArrayList(Collections.singletonList(fragmentManager.h)), 0, 1)) {
                ArrayList arrayList3 = specialEffectsController.c;
                if (FragmentManager.P(3)) {
                    Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                }
                specialEffectsController.j(arrayList3);
                specialEffectsController.c(arrayList3);
            }
            fragmentManager.h = null;
            fragmentManager.t0();
            if (FragmentManager.P(3)) {
                Log.d("FragmentManager", "Op is being set to null");
                Log.d("FragmentManager", "OnBackPressedCallback enabled=" + onBackPressedCallback.a + " for  FragmentManager " + fragmentManager);
            }
        }

        @Override // androidx.activity.OnBackPressedCallback
        public final void f(BackEventCompat backEventCompat) {
            boolean zP = FragmentManager.P(2);
            FragmentManager fragmentManager = FragmentManager.this;
            if (zP) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + fragmentManager);
            }
            if (fragmentManager.h != null) {
                int i = 0;
                for (SpecialEffectsController specialEffectsController : fragmentManager.g(new ArrayList(Collections.singletonList(fragmentManager.h)), 0, 1)) {
                    specialEffectsController.getClass();
                    backEventCompat.getClass();
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEventCompat.c);
                    }
                    ArrayList arrayList = specialEffectsController.c;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        CollectionsKt.i(arrayList2, ((SpecialEffectsController.Operation) obj).k);
                    }
                    List listK0 = CollectionsKt.k0(CollectionsKt.o0(arrayList2));
                    int size2 = listK0.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((SpecialEffectsController.Effect) listK0.get(i3)).d(backEventCompat, specialEffectsController.a);
                    }
                }
                ArrayList arrayList3 = fragmentManager.n;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj2 = arrayList3.get(i);
                    i++;
                    ((OnBackStackChangedListener) obj2).getClass();
                }
            }
        }

        @Override // androidx.activity.OnBackPressedCallback
        public final void g(BackEventCompat backEventCompat) {
            boolean zP = FragmentManager.P(3);
            FragmentManager fragmentManager = FragmentManager.this;
            if (zP) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + fragmentManager);
            }
            fragmentManager.z();
            fragmentManager.A(fragmentManager.new PrepareBackStackTransitionState(), false);
        }
    };
    public final AtomicInteger j = new AtomicInteger();
    public final Map k = Collections.synchronizedMap(new HashMap());
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());
    public final ArrayList n = new ArrayList();
    public final FragmentLifecycleCallbacksDispatcher o = new FragmentLifecycleCallbacksDispatcher(this);
    public final CopyOnWriteArrayList p = new CopyOnWriteArrayList();
    public final MenuProvider u = new MenuProvider() { // from class: androidx.fragment.app.FragmentManager.2
        @Override // androidx.core.view.MenuProvider
        public final boolean a(MenuItem menuItem) {
            return FragmentManager.this.r();
        }

        @Override // androidx.core.view.MenuProvider
        public final void b(Menu menu) {
            FragmentManager.this.s();
        }

        @Override // androidx.core.view.MenuProvider
        public final void c(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.m();
        }

        @Override // androidx.core.view.MenuProvider
        public final void d(Menu menu) {
            FragmentManager.this.v();
        }
    };
    public int v = -1;
    public final FragmentFactory A = new FragmentFactory() { // from class: androidx.fragment.app.FragmentManager.3
        @Override // androidx.fragment.app.FragmentFactory
        public final Fragment a(ClassLoader classLoader, String str) {
            try {
                return (Fragment) FragmentFactory.c(FragmentManager.this.w.g.getClassLoader(), str).getConstructor(null).newInstance(null);
            } catch (IllegalAccessException e) {
                throw new Fragment.InstantiationException(l.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
            } catch (InstantiationException e2) {
                throw new Fragment.InstantiationException(l.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
            } catch (NoSuchMethodException e3) {
                throw new Fragment.InstantiationException(l.k("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
            } catch (InvocationTargetException e4) {
                throw new Fragment.InstantiationException(l.k("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
            }
        }
    };
    public final AnonymousClass4 B = new AnonymousClass4();
    public ArrayDeque F = new ArrayDeque();
    public final Runnable P = new Runnable() { // from class: androidx.fragment.app.FragmentManager.5
        @Override // java.lang.Runnable
        public final void run() {
            FragmentManager.this.C(true);
        }
    };

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass4 implements SpecialEffectsControllerFactory {
        @Override // androidx.fragment.app.SpecialEffectsControllerFactory
        public final DefaultSpecialEffectsController a(ViewGroup viewGroup) {
            viewGroup.getClass();
            return new DefaultSpecialEffectsController(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass6 implements LifecycleEventObserver {
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START || event == Lifecycle.Event.ON_DESTROY) {
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface BackStackEntry {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ClearBackStackState implements OpGenerator {
        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class FragmentIntentSenderContract extends ActivityResultContract<IntentSenderRequest, ActivityResult> {
        @Override // androidx.activity.result.contract.ActivityResultContract
        public final Intent a(Context context, Object obj) {
            Bundle bundleExtra;
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = intentSenderRequest.g;
            if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    IntentSender intentSender = intentSenderRequest.f;
                    IntentSenderRequest.Builder builder = new IntentSenderRequest.Builder(intentSender);
                    int i = intentSenderRequest.i;
                    int i2 = intentSenderRequest.h;
                    builder.b = i;
                    builder.a = i2;
                    intentSenderRequest = new IntentSenderRequest(intentSender, null, i2, i);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public final Object c(Intent intent, int i) {
            return new ActivityResult(intent, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SuppressLint({"BanParcelableUsage"})
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new AnonymousClass1();
        public String f;
        public int g;

        /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$LaunchedFragmentInfo$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 implements Parcelable.Creator<LaunchedFragmentInfo> {
            @Override // android.os.Parcelable.Creator
            public final LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                LaunchedFragmentInfo launchedFragmentInfo = new LaunchedFragmentInfo();
                launchedFragmentInfo.f = parcel.readString();
                launchedFragmentInfo.g = parcel.readInt();
                return launchedFragmentInfo;
            }

            @Override // android.os.Parcelable.Creator
            public final LaunchedFragmentInfo[] newArray(int i) {
                return new LaunchedFragmentInfo[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f);
            parcel.writeInt(this.g);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LifecycleAwareResultListener implements FragmentResultListener {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface OpGenerator {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class PopBackStackState implements OpGenerator {
        public final String a;
        public final int b;
        public final int c;

        public PopBackStackState(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.z;
            if (fragment != null && this.b < 0 && this.a == null && fragment.r().a0(-1, 0)) {
                return false;
            }
            return FragmentManager.this.b0(arrayList, arrayList2, this.a, this.b, this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class PrepareBackStackTransitionState implements OpGenerator {
        public PrepareBackStackTransitionState() {
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
            FragmentManager fragmentManager = FragmentManager.this;
            ArrayList arrayList3 = fragmentManager.n;
            BackStackRecord backStackRecord = (BackStackRecord) e3.d(fragmentManager.d, 1);
            fragmentManager.h = backStackRecord;
            ArrayList arrayList4 = backStackRecord.a;
            int size = arrayList4.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList4.get(i2);
                i2++;
                Fragment fragment = ((FragmentTransaction.Op) obj).b;
                if (fragment != null) {
                    fragment.s = true;
                }
            }
            boolean zB0 = fragmentManager.b0(arrayList, arrayList2, null, -1, 0);
            if (!arrayList3.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = ((Boolean) arrayList2.get(arrayList.size() - 1)).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    linkedHashSet.addAll(FragmentManager.J((BackStackRecord) obj2));
                }
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    OnBackStackChangedListener onBackStackChangedListener = (OnBackStackChangedListener) obj3;
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        onBackStackChangedListener.b((Fragment) it.next(), zBooleanValue);
                    }
                }
            }
            return zB0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class RestoreBackStackState implements OpGenerator {
        public final String a;

        public RestoreBackStackState(String str) {
            this.a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
            FragmentManager fragmentManager = FragmentManager.this;
            BackStackState backStackState = (BackStackState) fragmentManager.k.remove(this.a);
            boolean z = false;
            if (backStackState == null) {
                return false;
            }
            HashMap map = new HashMap();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                BackStackRecord backStackRecord = (BackStackRecord) obj;
                if (backStackRecord.u) {
                    ArrayList arrayList3 = backStackRecord.a;
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        Fragment fragment = ((FragmentTransaction.Op) obj2).b;
                        if (fragment != null) {
                            map.put(fragment.k, fragment);
                        }
                    }
                }
            }
            ArrayList arrayList4 = backStackState.f;
            HashMap map2 = new HashMap(arrayList4.size());
            int size3 = arrayList4.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList4.get(i3);
                i3++;
                String str = (String) obj3;
                Fragment fragment2 = (Fragment) map.get(str);
                if (fragment2 != null) {
                    map2.put(fragment2.k, fragment2);
                } else {
                    Bundle bundleI = fragmentManager.c.i(str, null);
                    if (bundleI != null) {
                        ClassLoader classLoader = fragmentManager.w.g.getClassLoader();
                        Fragment fragmentA = ((FragmentState) bundleI.getParcelable("state")).a(fragmentManager.M(), classLoader);
                        fragmentA.g = bundleI;
                        if (bundleI.getBundle("savedInstanceState") == null) {
                            fragmentA.g.putBundle("savedInstanceState", new Bundle());
                        }
                        Bundle bundle = bundleI.getBundle("arguments");
                        if (bundle != null) {
                            bundle.setClassLoader(classLoader);
                        }
                        fragmentA.h0(bundle);
                        map2.put(fragmentA.k, fragmentA);
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = backStackState.g;
            int size4 = arrayList6.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList6.get(i4);
                i4++;
                BackStackRecordState backStackRecordState = (BackStackRecordState) obj4;
                ArrayList arrayList7 = backStackRecordState.g;
                BackStackRecord backStackRecord2 = new BackStackRecord(fragmentManager);
                backStackRecordState.a(backStackRecord2);
                for (int i5 = 0; i5 < arrayList7.size(); i5++) {
                    String str2 = (String) arrayList7.get(i5);
                    if (str2 != null) {
                        Fragment fragment3 = (Fragment) map2.get(str2);
                        if (fragment3 == null) {
                            yb.n("Restoring FragmentTransaction ", backStackRecordState.k, " failed due to missing saved state for Fragment (", str2, ")");
                            return false;
                        }
                        ((FragmentTransaction.Op) backStackRecord2.a.get(i5)).b = fragment3;
                    }
                }
                arrayList5.add(backStackRecord2);
            }
            int size5 = arrayList5.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj5 = arrayList5.get(i6);
                i6++;
                ((BackStackRecord) obj5).a(arrayList, arrayList2);
                z = true;
            }
            return z;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class SaveBackStackState implements OpGenerator {
        public final String a;

        public SaveBackStackState(String str) {
            this.a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean a(ArrayList arrayList, ArrayList arrayList2) throws Throwable {
            int i;
            FragmentManager fragmentManager = FragmentManager.this;
            byte b = -1;
            String str = this.a;
            int i2 = 1;
            int iF = fragmentManager.F(-1, str, true);
            int i3 = 0;
            if (iF < 0) {
                return false;
            }
            int i4 = iF;
            while (true) {
                Throwable th = null;
                if (i4 >= fragmentManager.d.size()) {
                    HashSet hashSet = new HashSet();
                    int i5 = iF;
                    while (i5 < fragmentManager.d.size()) {
                        BackStackRecord backStackRecord = (BackStackRecord) fragmentManager.d.get(i5);
                        HashSet hashSet2 = new HashSet();
                        HashSet hashSet3 = new HashSet();
                        ArrayList arrayList3 = backStackRecord.a;
                        byte b2 = b;
                        int size = arrayList3.size();
                        while (i3 < size) {
                            Object obj = arrayList3.get(i3);
                            i3++;
                            th = th;
                            FragmentTransaction.Op op = (FragmentTransaction.Op) obj;
                            Fragment fragment = op.b;
                            if (fragment != null) {
                                if (!op.c || (i = op.a) == i2 || i == 2 || i == 8) {
                                    hashSet.add(fragment);
                                    hashSet2.add(fragment);
                                }
                                int i6 = op.a;
                                if (i6 == 1 || i6 == 2) {
                                    hashSet3.add(fragment);
                                }
                                i2 = 1;
                            }
                        }
                        Throwable th2 = th;
                        hashSet2.removeAll(hashSet3);
                        if (!hashSet2.isEmpty()) {
                            StringBuilder sbS = l.s("saveBackStack(\"", str, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                            sbS.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                            sbS.append(" in ");
                            sbS.append(backStackRecord);
                            sbS.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                            fragmentManager.r0(new IllegalArgumentException(sbS.toString()));
                            throw th2;
                        }
                        i5++;
                        b = b2;
                        th = th2;
                        i2 = 1;
                        i3 = 0;
                    }
                    Throwable th3 = th;
                    ArrayDeque arrayDeque = new ArrayDeque(hashSet);
                    while (!arrayDeque.isEmpty()) {
                        Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
                        if (fragment2.I) {
                            StringBuilder sbS2 = l.s("saveBackStack(\"", str, "\") must not contain retained fragments. Found ");
                            sbS2.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                            sbS2.append("fragment ");
                            sbS2.append(fragment2);
                            fragmentManager.r0(new IllegalArgumentException(sbS2.toString()));
                            throw th3;
                        }
                        ArrayList arrayListE = fragment2.B.c.e();
                        int size2 = arrayListE.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj2 = arrayListE.get(i7);
                            i7++;
                            Fragment fragment3 = (Fragment) obj2;
                            if (fragment3 != null) {
                                arrayDeque.addLast(fragment3);
                            }
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(((Fragment) it.next()).k);
                    }
                    ArrayList arrayList5 = new ArrayList(fragmentManager.d.size() - iF);
                    for (int i8 = iF; i8 < fragmentManager.d.size(); i8++) {
                        arrayList5.add(th3);
                    }
                    BackStackState backStackState = new BackStackState(arrayList4, arrayList5);
                    boolean z = true;
                    int size3 = fragmentManager.d.size() - 1;
                    while (size3 >= iF) {
                        BackStackRecord backStackRecord2 = (BackStackRecord) fragmentManager.d.remove(size3);
                        BackStackRecord backStackRecord3 = new BackStackRecord(backStackRecord2);
                        ArrayList arrayList6 = backStackRecord3.a;
                        int size4 = arrayList6.size() - 1;
                        while (size4 >= 0) {
                            FragmentTransaction.Op op2 = (FragmentTransaction.Op) arrayList6.get(size4);
                            if (op2.c) {
                                if (op2.a == 8) {
                                    op2.c = false;
                                    arrayList6.remove(size4 - 1);
                                    size4--;
                                } else {
                                    int i9 = op2.b.E;
                                    op2.a = 2;
                                    op2.c = false;
                                    for (int i10 = size4 - 1; i10 >= 0; i10--) {
                                        FragmentTransaction.Op op3 = (FragmentTransaction.Op) arrayList6.get(i10);
                                        if (op3.c && op3.b.E == i9) {
                                            arrayList6.remove(i10);
                                            size4--;
                                        }
                                    }
                                }
                                size4--;
                            }
                            size4--;
                        }
                        arrayList5.set(size3 - iF, new BackStackRecordState(backStackRecord3));
                        backStackRecord2.u = true;
                        arrayList.add(backStackRecord2);
                        arrayList2.add(Boolean.TRUE);
                        size3--;
                        z = true;
                    }
                    boolean z2 = z;
                    fragmentManager.k.put(str, backStackState);
                    return z2;
                }
                BackStackRecord backStackRecord4 = (BackStackRecord) fragmentManager.d.get(i4);
                if (!backStackRecord4.p) {
                    fragmentManager.r0(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + backStackRecord4 + " that did not use setReorderingAllowed(true)."));
                    throw null;
                }
                i4++;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [v6] */
    /* JADX WARN: Type inference failed for: r0v17, types: [v6] */
    /* JADX WARN: Type inference failed for: r0v18, types: [v6] */
    /* JADX WARN: Type inference failed for: r0v19, types: [v6] */
    public FragmentManager() {
        final int i = 0;
        this.q = new Consumer(this) { // from class: v6
            public final /* synthetic */ FragmentManager g;

            {
                this.g = this;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                int i2 = i;
                FragmentManager fragmentManager = this.g;
                switch (i2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (fragmentManager.R()) {
                            fragmentManager.j(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (fragmentManager.R() && num.intValue() == 80) {
                            fragmentManager.o(false);
                            break;
                        }
                        break;
                    case 2:
                        MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                        if (fragmentManager.R()) {
                            fragmentManager.p(multiWindowModeChangedInfo.a, false);
                        }
                        break;
                    default:
                        PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                        if (fragmentManager.R()) {
                            boolean z = pictureInPictureModeChangedInfo.a;
                            fragmentManager.u(false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.r = new Consumer(this) { // from class: v6
            public final /* synthetic */ FragmentManager g;

            {
                this.g = this;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                int i3 = i2;
                FragmentManager fragmentManager = this.g;
                switch (i3) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (fragmentManager.R()) {
                            fragmentManager.j(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (fragmentManager.R() && num.intValue() == 80) {
                            fragmentManager.o(false);
                            break;
                        }
                        break;
                    case 2:
                        MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                        if (fragmentManager.R()) {
                            fragmentManager.p(multiWindowModeChangedInfo.a, false);
                        }
                        break;
                    default:
                        PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                        if (fragmentManager.R()) {
                            boolean z = pictureInPictureModeChangedInfo.a;
                            fragmentManager.u(false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.s = new Consumer(this) { // from class: v6
            public final /* synthetic */ FragmentManager g;

            {
                this.g = this;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                int i4 = i3;
                FragmentManager fragmentManager = this.g;
                switch (i4) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (fragmentManager.R()) {
                            fragmentManager.j(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (fragmentManager.R() && num.intValue() == 80) {
                            fragmentManager.o(false);
                            break;
                        }
                        break;
                    case 2:
                        MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                        if (fragmentManager.R()) {
                            fragmentManager.p(multiWindowModeChangedInfo.a, false);
                        }
                        break;
                    default:
                        PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                        if (fragmentManager.R()) {
                            boolean z = pictureInPictureModeChangedInfo.a;
                            fragmentManager.u(false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.t = new Consumer(this) { // from class: v6
            public final /* synthetic */ FragmentManager g;

            {
                this.g = this;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                int i5 = i4;
                FragmentManager fragmentManager = this.g;
                switch (i5) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (fragmentManager.R()) {
                            fragmentManager.j(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (fragmentManager.R() && num.intValue() == 80) {
                            fragmentManager.o(false);
                            break;
                        }
                        break;
                    case 2:
                        MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                        if (fragmentManager.R()) {
                            fragmentManager.p(multiWindowModeChangedInfo.a, false);
                        }
                        break;
                    default:
                        PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                        if (fragmentManager.R()) {
                            boolean z = pictureInPictureModeChangedInfo.a;
                            fragmentManager.u(false);
                        }
                        break;
                }
            }
        };
    }

    public static HashSet J(BackStackRecord backStackRecord) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < backStackRecord.a.size(); i++) {
            Fragment fragment = ((FragmentTransaction.Op) backStackRecord.a.get(i)).b;
            if (fragment != null && backStackRecord.g) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public static boolean P(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean Q(Fragment fragment) {
        if (fragment.K && fragment.L) {
            return true;
        }
        ArrayList arrayListE = fragment.B.c.e();
        int size = arrayListE.size();
        boolean zQ = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListE.get(i);
            i++;
            Fragment fragment2 = (Fragment) obj;
            if (fragment2 != null) {
                zQ = Q(fragment2);
            }
            if (zQ) {
                return true;
            }
        }
        return false;
    }

    public static boolean S(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        if (fragment.L) {
            return fragment.z == null || S(fragment.C);
        }
        return false;
    }

    public static boolean T(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.z;
        return fragment == fragmentManager.z && T(fragmentManager.y);
    }

    public static void p0(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.G) {
            fragment.G = false;
            fragment.T = !fragment.T;
        }
    }

    public final void A(OpGenerator opGenerator, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    j.m("FragmentManager has been destroyed");
                    return;
                } else {
                    j.m("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (U()) {
                j.m("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.w == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(opGenerator);
                    k0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void B(boolean z) {
        if (this.b) {
            j.m("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                j.m("FragmentManager has been destroyed");
                return;
            } else {
                j.m("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.h.getLooper()) {
            j.m("Must be called from main thread of fragment host");
            return;
        }
        if (!z && U()) {
            j.m("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }

    public final boolean C(boolean z) {
        boolean zA;
        ArrayList arrayList;
        B(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.L;
            ArrayList arrayList3 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            zA |= ((OpGenerator) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                            throw th;
                        }
                        arrayList.clear();
                        this.w.h.removeCallbacks(this.P);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.w.h.removeCallbacks(this.P);
                        throw th;
                    }
                }
            }
            if (!zA) {
                t0();
                x();
                this.c.b.values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.b = true;
            try {
                e0(this.L, this.M);
                e();
            } catch (Throwable th2) {
                e();
                throw th2;
            }
        }
    }

    public final void D(BackStackRecord backStackRecord, boolean z) {
        if (z && (this.w == null || this.J)) {
            return;
        }
        B(z);
        backStackRecord.a(this.L, this.M);
        this.b = true;
        try {
            e0(this.L, this.M);
            e();
            t0();
            x();
            this.c.b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            e();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0223 A[PHI: r15
  0x0223: PHI (r15v21 int) = (r15v20 int), (r15v23 int) binds: [B:103:0x0210, B:107:0x021a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    public final void E(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        Object objPrevious;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        FragmentStore fragmentStore = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((BackStackRecord) arrayList.get(i)).p;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(fragmentStore.f());
        Fragment fragment = this.z;
        int i5 = i;
        boolean z5 = false;
        while (i5 < i2) {
            BackStackRecord backStackRecord = (BackStackRecord) arrayList.get(i5);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i5)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (zBooleanValue) {
                z = z4;
                i3 = i5;
                z2 = z5;
                int i6 = 1;
                ArrayList arrayList6 = backStackRecord.a;
                int size = arrayList6.size() - 1;
                while (size >= 0) {
                    FragmentTransaction.Op op = (FragmentTransaction.Op) arrayList6.get(size);
                    int i7 = op.a;
                    if (i7 != i6) {
                        if (i7 != 3) {
                            switch (i7) {
                                case 6:
                                    arrayList5.add(op.b);
                                    break;
                                case 8:
                                    fragment = null;
                                    break;
                                case 9:
                                    fragment = op.b;
                                    break;
                                case 10:
                                    op.i = op.h;
                                    break;
                            }
                        } else {
                            arrayList5.add(op.b);
                        }
                        size--;
                        i6 = 1;
                    }
                    arrayList5.remove(op.b);
                    size--;
                    i6 = 1;
                }
            } else {
                ArrayList arrayList7 = backStackRecord.a;
                int i8 = 0;
                while (i8 < arrayList7.size()) {
                    FragmentTransaction.Op op2 = (FragmentTransaction.Op) arrayList7.get(i8);
                    boolean z6 = z4;
                    int i9 = op2.a;
                    int i10 = i5;
                    int i11 = 1;
                    if (i9 != 1) {
                        z3 = z5;
                        if (i9 != 2) {
                            if (i9 == 3 || i9 == 6) {
                                arrayList5.remove(op2.b);
                                Fragment fragment2 = op2.b;
                                if (fragment2 == fragment) {
                                    arrayList7.add(i8, new FragmentTransaction.Op(9, fragment2));
                                    i8++;
                                    fragment = null;
                                }
                            } else if (i9 == 7) {
                                i11 = 1;
                            } else if (i9 == 8) {
                                arrayList7.add(i8, new FragmentTransaction.Op(9, fragment, 0));
                                op2.c = true;
                                i8++;
                                fragment = op2.b;
                            }
                            i11 = 1;
                        } else {
                            Fragment fragment3 = op2.b;
                            int i12 = fragment3.E;
                            int size2 = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size2 >= 0) {
                                int i13 = size2;
                                Fragment fragment4 = (Fragment) arrayList5.get(size2);
                                if (fragment4.E != i12) {
                                    i12 = i12;
                                } else if (fragment4 == fragment3) {
                                    i12 = i12;
                                    z7 = true;
                                } else {
                                    if (fragment4 == fragment) {
                                        arrayList7.add(i8, new FragmentTransaction.Op(9, fragment4, 0));
                                        i8++;
                                        i4 = 0;
                                        fragment = null;
                                    } else {
                                        i4 = 0;
                                    }
                                    FragmentTransaction.Op op3 = new FragmentTransaction.Op(3, fragment4, i4);
                                    op3.d = op2.d;
                                    op3.f = op2.f;
                                    op3.e = op2.e;
                                    op3.g = op2.g;
                                    arrayList7.add(i8, op3);
                                    arrayList5.remove(fragment4);
                                    i8++;
                                    fragment = fragment;
                                }
                                size2 = i13 - 1;
                                i12 = i12;
                            }
                            i11 = 1;
                            if (z7) {
                                arrayList7.remove(i8);
                                i8--;
                            } else {
                                op2.a = 1;
                                op2.c = true;
                                arrayList5.add(fragment3);
                            }
                        }
                        i8 += i11;
                        z4 = z6;
                        i5 = i10;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(op2.b);
                    i8 += i11;
                    z4 = z6;
                    i5 = i10;
                    z5 = z3;
                }
                z = z4;
                i3 = i5;
                z2 = z5;
            }
            z5 = z2 || backStackRecord.g;
            i5 = i3 + 1;
            z4 = z;
        }
        boolean z8 = z4;
        boolean z9 = z5;
        this.N.clear();
        if (!z8 && this.v >= 1) {
            for (int i14 = i; i14 < i2; i14++) {
                ArrayList arrayList8 = ((BackStackRecord) arrayList.get(i14)).a;
                int size3 = arrayList8.size();
                int i15 = 0;
                while (i15 < size3) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    Fragment fragment5 = ((FragmentTransaction.Op) obj).b;
                    if (fragment5 != null && fragment5.z != null) {
                        fragmentStore.g(h(fragment5));
                    }
                }
            }
        }
        String str = "Unknown cmd: ";
        int i16 = i;
        while (i16 < i2) {
            BackStackRecord backStackRecord2 = (BackStackRecord) arrayList.get(i16);
            if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                backStackRecord2.l(-1);
                FragmentManager fragmentManager = backStackRecord2.r;
                ArrayList arrayList9 = backStackRecord2.a;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    FragmentTransaction.Op op4 = (FragmentTransaction.Op) arrayList9.get(size4);
                    Fragment fragment6 = op4.b;
                    if (fragment6 != null) {
                        fragment6.t = backStackRecord2.u;
                        if (fragment6.R != null) {
                            fragment6.m().a = true;
                        }
                        int i17 = backStackRecord2.f;
                        int i18 = 8194;
                        int i19 = 4097;
                        if (i17 != 4097) {
                            if (i17 != 8194) {
                                i18 = 4100;
                                if (i17 != 8197) {
                                    i19 = 4099;
                                    if (i17 != 4099) {
                                        i18 = i17 != 4100 ? 0 : 8197;
                                    } else {
                                        i18 = i19;
                                    }
                                }
                            } else {
                                i18 = i19;
                            }
                        }
                        if (fragment6.R != null || i18 != 0) {
                            fragment6.m();
                            fragment6.R.f = i18;
                        }
                        fragment6.m();
                        fragment6.R.getClass();
                    }
                    switch (op4.a) {
                        case 1:
                            fragment6.g0(op4.d, op4.e, op4.f, op4.g);
                            fragmentManager.l0(fragment6, true);
                            fragmentManager.d0(fragment6);
                            break;
                        case 2:
                        default:
                            yb.i(op4.a, str);
                            return;
                        case 3:
                            fragment6.g0(op4.d, op4.e, op4.f, op4.g);
                            fragmentManager.a(fragment6);
                            break;
                        case 4:
                            fragment6.g0(op4.d, op4.e, op4.f, op4.g);
                            fragmentManager.getClass();
                            p0(fragment6);
                            break;
                        case 5:
                            fragment6.g0(op4.d, op4.e, op4.f, op4.g);
                            fragmentManager.l0(fragment6, true);
                            fragmentManager.O(fragment6);
                            break;
                        case 6:
                            fragment6.g0(op4.d, op4.e, op4.f, op4.g);
                            fragmentManager.c(fragment6);
                            break;
                        case 7:
                            fragment6.g0(op4.d, op4.e, op4.f, op4.g);
                            fragmentManager.l0(fragment6, true);
                            fragmentManager.i(fragment6);
                            break;
                        case 8:
                            fragmentManager.n0(null);
                            break;
                        case 9:
                            fragmentManager.n0(fragment6);
                            break;
                        case 10:
                            fragmentManager.m0(fragment6, op4.h);
                            break;
                    }
                }
            } else {
                backStackRecord2.l(1);
                FragmentManager fragmentManager2 = backStackRecord2.r;
                ArrayList arrayList10 = backStackRecord2.a;
                int size5 = arrayList10.size();
                int i20 = 0;
                while (i20 < size5) {
                    FragmentTransaction.Op op5 = (FragmentTransaction.Op) arrayList10.get(i20);
                    Fragment fragment7 = op5.b;
                    if (fragment7 != null) {
                        fragment7.t = backStackRecord2.u;
                        if (fragment7.R != null) {
                            fragment7.m().a = false;
                        }
                        int i21 = backStackRecord2.f;
                        if (fragment7.R != null || i21 != 0) {
                            fragment7.m();
                            fragment7.R.f = i21;
                        }
                        fragment7.m();
                        fragment7.R.getClass();
                    }
                    switch (op5.a) {
                        case 1:
                            fragment7.g0(op5.d, op5.e, op5.f, op5.g);
                            fragmentManager2.l0(fragment7, false);
                            fragmentManager2.a(fragment7);
                            i20++;
                            str = str;
                            break;
                        case 2:
                        default:
                            yb.i(op5.a, str);
                            return;
                        case 3:
                            fragment7.g0(op5.d, op5.e, op5.f, op5.g);
                            fragmentManager2.d0(fragment7);
                            i20++;
                            str = str;
                            break;
                        case 4:
                            fragment7.g0(op5.d, op5.e, op5.f, op5.g);
                            fragmentManager2.O(fragment7);
                            i20++;
                            str = str;
                            break;
                        case 5:
                            fragment7.g0(op5.d, op5.e, op5.f, op5.g);
                            fragmentManager2.l0(fragment7, false);
                            p0(fragment7);
                            i20++;
                            str = str;
                            break;
                        case 6:
                            fragment7.g0(op5.d, op5.e, op5.f, op5.g);
                            fragmentManager2.i(fragment7);
                            i20++;
                            str = str;
                            break;
                        case 7:
                            fragment7.g0(op5.d, op5.e, op5.f, op5.g);
                            fragmentManager2.l0(fragment7, false);
                            fragmentManager2.c(fragment7);
                            i20++;
                            str = str;
                            break;
                        case 8:
                            fragmentManager2.n0(fragment7);
                            i20++;
                            str = str;
                            break;
                        case 9:
                            fragmentManager2.n0(null);
                            i20++;
                            str = str;
                            break;
                        case 10:
                            fragmentManager2.m0(fragment7, op5.i);
                            i20++;
                            str = str;
                            break;
                    }
                }
            }
            i16++;
            str = str;
        }
        boolean zBooleanValue2 = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
        if (z9 && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size6 = arrayList.size();
            int i22 = 0;
            while (i22 < size6) {
                Object obj2 = arrayList.get(i22);
                i22++;
                linkedHashSet.addAll(J((BackStackRecord) obj2));
            }
            if (this.h == null) {
                int size7 = arrayList3.size();
                int i23 = 0;
                while (i23 < size7) {
                    Object obj3 = arrayList3.get(i23);
                    i23++;
                    OnBackStackChangedListener onBackStackChangedListener = (OnBackStackChangedListener) obj3;
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        onBackStackChangedListener.b((Fragment) it.next(), zBooleanValue2);
                    }
                }
                int size8 = arrayList3.size();
                int i24 = 0;
                while (i24 < size8) {
                    Object obj4 = arrayList3.get(i24);
                    i24++;
                    OnBackStackChangedListener onBackStackChangedListener2 = (OnBackStackChangedListener) obj4;
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        onBackStackChangedListener2.a((Fragment) it2.next(), zBooleanValue2);
                    }
                }
            }
        }
        for (int i25 = i; i25 < i2; i25++) {
            BackStackRecord backStackRecord3 = (BackStackRecord) arrayList.get(i25);
            if (zBooleanValue2) {
                for (int size9 = backStackRecord3.a.size() - 1; size9 >= 0; size9--) {
                    Fragment fragment8 = ((FragmentTransaction.Op) backStackRecord3.a.get(size9)).b;
                    if (fragment8 != null) {
                        h(fragment8).k();
                    }
                }
            } else {
                ArrayList arrayList11 = backStackRecord3.a;
                int size10 = arrayList11.size();
                int i26 = 0;
                while (i26 < size10) {
                    Object obj5 = arrayList11.get(i26);
                    i26++;
                    Fragment fragment9 = ((FragmentTransaction.Op) obj5).b;
                    if (fragment9 != null) {
                        h(fragment9).k();
                    }
                }
            }
        }
        V(this.v, true);
        int i27 = i;
        for (SpecialEffectsController specialEffectsController : g(arrayList, i27, i2)) {
            specialEffectsController.d = zBooleanValue2;
            synchronized (specialEffectsController.b) {
                try {
                    specialEffectsController.k();
                    ArrayList arrayList12 = specialEffectsController.b;
                    ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) objPrevious;
                            View view = operation.c.O;
                            view.getClass();
                            SpecialEffectsController.Operation.State stateA = SpecialEffectsController.Operation.State.Companion.a(view);
                            SpecialEffectsController.Operation.State state = operation.a;
                            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.g;
                            if (state != state2 || stateA == state2) {
                            }
                        } else {
                            objPrevious = null;
                        }
                    }
                    specialEffectsController.e = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            specialEffectsController.e();
        }
        while (i27 < i2) {
            BackStackRecord backStackRecord4 = (BackStackRecord) arrayList.get(i27);
            if (((Boolean) arrayList2.get(i27)).booleanValue() && backStackRecord4.t >= 0) {
                backStackRecord4.t = -1;
            }
            if (backStackRecord4.q != null) {
                for (int i28 = 0; i28 < backStackRecord4.q.size(); i28++) {
                    ((Runnable) backStackRecord4.q.get(i28)).run();
                }
                backStackRecord4.q = null;
            }
            i27++;
        }
        if (z9) {
            for (int i29 = 0; i29 < arrayList3.size(); i29++) {
                ((OnBackStackChangedListener) arrayList3.get(i29)).onBackStackChanged();
            }
        }
    }

    public final int F(int i, String str, boolean z) {
        if (this.d.isEmpty()) {
            return -1;
        }
        if (str == null && i < 0) {
            if (z) {
                return 0;
            }
            return this.d.size() - 1;
        }
        int size = this.d.size() - 1;
        while (size >= 0) {
            BackStackRecord backStackRecord = (BackStackRecord) this.d.get(size);
            if ((str != null && str.equals(backStackRecord.i)) || (i >= 0 && i == backStackRecord.t)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            BackStackRecord backStackRecord2 = (BackStackRecord) this.d.get(size - 1);
            if ((str == null || !str.equals(backStackRecord2.i)) && (i < 0 || i != backStackRecord2.t)) {
                break;
            }
            size--;
        }
        return size;
    }

    public final Fragment G(int i) {
        FragmentStore fragmentStore = this.c;
        ArrayList arrayList = fragmentStore.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.D == i) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : fragmentStore.b.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.c;
                if (fragment2.D == i) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment H(String str) {
        FragmentStore fragmentStore = this.c;
        ArrayList arrayList = fragmentStore.a;
        if (str != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) arrayList.get(size);
                if (fragment != null && str.equals(fragment.F)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (FragmentStateManager fragmentStateManager : fragmentStore.b.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.c;
                if (str.equals(fragment2.F)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void I() {
        for (SpecialEffectsController specialEffectsController : f()) {
            if (specialEffectsController.e) {
                if (P(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                specialEffectsController.e = false;
                specialEffectsController.e();
            }
        }
    }

    public final Fragment K(String str, Bundle bundle) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentB = this.c.b(string);
        if (fragmentB != null) {
            return fragmentB;
        }
        r0(new IllegalStateException(l.l("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw null;
    }

    public final ViewGroup L(Fragment fragment) {
        ViewGroup viewGroup = fragment.N;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.E <= 0 || !this.x.i()) {
            return null;
        }
        View viewE = this.x.e(fragment.E);
        if (viewE instanceof ViewGroup) {
            return (ViewGroup) viewE;
        }
        return null;
    }

    public final FragmentFactory M() {
        Fragment fragment = this.y;
        return fragment != null ? fragment.z.M() : this.A;
    }

    public final SpecialEffectsControllerFactory N() {
        Fragment fragment = this.y;
        return fragment != null ? fragment.z.N() : this.B;
    }

    public final void O(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.G) {
            return;
        }
        fragment.G = true;
        fragment.T = true ^ fragment.T;
        o0(fragment);
    }

    public final boolean R() {
        Fragment fragment = this.y;
        if (fragment == null) {
            return true;
        }
        return fragment.D() && this.y.v().R();
    }

    public final boolean U() {
        return this.H || this.I;
    }

    public final void V(int i, boolean z) {
        FragmentHostCallback fragmentHostCallback;
        if (this.w == null && i != -1) {
            j.m("No activity");
            return;
        }
        if (z || i != this.v) {
            this.v = i;
            FragmentStore fragmentStore = this.c;
            HashMap map = fragmentStore.b;
            ArrayList arrayList = fragmentStore.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                FragmentStateManager fragmentStateManager = (FragmentStateManager) map.get(((Fragment) obj).k);
                if (fragmentStateManager != null) {
                    fragmentStateManager.k();
                }
            }
            for (FragmentStateManager fragmentStateManager2 : map.values()) {
                if (fragmentStateManager2 != null) {
                    fragmentStateManager2.k();
                    Fragment fragment = fragmentStateManager2.c;
                    if (fragment.r && !fragment.F()) {
                        if (fragment.t && !fragmentStore.c.containsKey(fragment.k)) {
                            fragmentStore.i(fragment.k, fragmentStateManager2.o());
                        }
                        fragmentStore.h(fragmentStateManager2);
                    }
                }
            }
            q0();
            if (this.G && (fragmentHostCallback = this.w) != null && this.v == 7) {
                fragmentHostCallback.w();
                this.G = false;
            }
        }
    }

    public final void W() {
        if (this.w == null) {
            return;
        }
        this.H = false;
        this.I = false;
        this.O.l = false;
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.B.W();
            }
        }
    }

    public final void X() {
        A(new PopBackStackState(null, -1, 0), false);
    }

    public final void Y(String str) {
        A(new PopBackStackState(str, -1, 1), false);
    }

    public final boolean Z() {
        return a0(-1, 0);
    }

    public final FragmentStateManager a(Fragment fragment) {
        String str = fragment.W;
        if (str != null) {
            FragmentStrictMode.c(fragment, str);
        }
        if (P(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        FragmentStateManager fragmentStateManagerH = h(fragment);
        fragment.z = this;
        FragmentStore fragmentStore = this.c;
        fragmentStore.g(fragmentStateManagerH);
        if (!fragment.H) {
            fragmentStore.a(fragment);
            fragment.r = false;
            if (fragment.O == null) {
                fragment.T = false;
            }
            if (Q(fragment)) {
                this.G = true;
            }
        }
        return fragmentStateManagerH;
    }

    public final boolean a0(int i, int i2) {
        C(false);
        B(true);
        Fragment fragment = this.z;
        if (fragment != null && i < 0 && fragment.r().Z()) {
            return true;
        }
        boolean zB0 = b0(this.L, this.M, null, i, i2);
        if (zB0) {
            this.b = true;
            try {
                e0(this.L, this.M);
                e();
            } catch (Throwable th) {
                e();
                throw th;
            }
        }
        t0();
        x();
        this.c.b.values().removeAll(Collections.singleton(null));
        return zB0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(FragmentHostCallback fragmentHostCallback, FragmentContainer fragmentContainer, final Fragment fragment) {
        if (this.w != null) {
            j.m("Already attached");
            return;
        }
        this.w = fragmentHostCallback;
        this.x = fragmentContainer;
        this.y = fragment;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (fragment != null) {
            copyOnWriteArrayList.add(new FragmentOnAttachListener() { // from class: androidx.fragment.app.FragmentManager.7
                @Override // androidx.fragment.app.FragmentOnAttachListener
                public final void d(FragmentManager fragmentManager, Fragment fragment2) {
                    fragment.getClass();
                }
            });
        } else if (fragmentHostCallback instanceof FragmentOnAttachListener) {
            copyOnWriteArrayList.add((FragmentOnAttachListener) fragmentHostCallback);
        }
        if (this.y != null) {
            t0();
        }
        if (fragmentHostCallback instanceof OnBackPressedDispatcherOwner) {
            OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) fragmentHostCallback;
            OnBackPressedDispatcher onBackPressedDispatcherB = onBackPressedDispatcherOwner.getH();
            this.g = onBackPressedDispatcherB;
            LifecycleOwner lifecycleOwner = onBackPressedDispatcherOwner;
            if (fragment != null) {
                lifecycleOwner = fragment;
            }
            onBackPressedDispatcherB.a(lifecycleOwner, this.i);
        }
        if (fragment != null) {
            FragmentManagerViewModel fragmentManagerViewModel = fragment.z.O;
            HashMap map = fragmentManagerViewModel.h;
            FragmentManagerViewModel fragmentManagerViewModel2 = (FragmentManagerViewModel) map.get(fragment.k);
            if (fragmentManagerViewModel2 == null) {
                fragmentManagerViewModel2 = new FragmentManagerViewModel(fragmentManagerViewModel.j);
                map.put(fragment.k, fragmentManagerViewModel2);
            }
            this.O = fragmentManagerViewModel2;
        } else if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            this.O = (FragmentManagerViewModel) new ViewModelProvider(((ViewModelStoreOwner) fragmentHostCallback).n(), FragmentManagerViewModel.m).a(Reflection.a(FragmentManagerViewModel.class));
        } else {
            this.O = new FragmentManagerViewModel(false);
        }
        this.O.l = U();
        this.c.d = this.O;
        Object obj = this.w;
        if ((obj instanceof SavedStateRegistryOwner) && fragment == null) {
            SavedStateRegistry savedStateRegistryP = ((SavedStateRegistryOwner) obj).p();
            savedStateRegistryP.c("android:support:fragments", new i4(3, this));
            Bundle bundleA = savedStateRegistryP.a("android:support:fragments");
            if (bundleA != null) {
                g0(bundleA);
            }
        }
        Object obj2 = this.w;
        if (obj2 instanceof ActivityResultRegistryOwner) {
            ActivityResultRegistry activityResultRegistryL = ((ActivityResultRegistryOwner) obj2).l();
            String strConcat = "FragmentManager:".concat(fragment != null ? l.p(new StringBuilder(), fragment.k, ":") : "");
            this.C = activityResultRegistryL.e(strConcat.concat("StartActivityForResult"), new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.8
                @Override // androidx.activity.result.ActivityResultCallback
                public final void c(Object obj3) {
                    ActivityResult activityResult = (ActivityResult) obj3;
                    FragmentManager fragmentManager = FragmentManager.this;
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) fragmentManager.F.pollLast();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No Activities were started for result for " + this);
                        return;
                    }
                    String str = launchedFragmentInfo.f;
                    int i = launchedFragmentInfo.g;
                    Fragment fragmentC = fragmentManager.c.c(str);
                    if (fragmentC != null) {
                        fragmentC.H(i, activityResult.f, activityResult.g);
                        return;
                    }
                    Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
                }
            });
            this.D = activityResultRegistryL.e(strConcat.concat("StartIntentSenderForResult"), new FragmentIntentSenderContract(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.9
                @Override // androidx.activity.result.ActivityResultCallback
                public final void c(Object obj3) {
                    ActivityResult activityResult = (ActivityResult) obj3;
                    FragmentManager fragmentManager = FragmentManager.this;
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) fragmentManager.F.pollFirst();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No IntentSenders were started for " + this);
                        return;
                    }
                    String str = launchedFragmentInfo.f;
                    int i = launchedFragmentInfo.g;
                    Fragment fragmentC = fragmentManager.c.c(str);
                    if (fragmentC != null) {
                        fragmentC.H(i, activityResult.f, activityResult.g);
                        return;
                    }
                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                }
            });
            this.E = activityResultRegistryL.e(strConcat.concat("RequestPermissions"), new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback<Map<String, Boolean>>() { // from class: androidx.fragment.app.FragmentManager.10
                @Override // androidx.activity.result.ActivityResultCallback
                public final void c(Object obj3) {
                    Map map2 = (Map) obj3;
                    ArrayList arrayList = new ArrayList(map2.values());
                    int[] iArr = new int[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                    }
                    FragmentManager fragmentManager = FragmentManager.this;
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) fragmentManager.F.pollFirst();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No permissions were requested for " + this);
                    } else {
                        String str = launchedFragmentInfo.f;
                        if (fragmentManager.c.c(str) == null) {
                            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                        }
                    }
                }
            });
        }
        Object obj3 = this.w;
        if (obj3 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj3).f(this.q);
        }
        Object obj4 = this.w;
        if (obj4 instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj4).r(this.r);
        }
        Object obj5 = this.w;
        if (obj5 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj5).m(this.s);
        }
        Object obj6 = this.w;
        if (obj6 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj6).k(this.t);
        }
        Object obj7 = this.w;
        if ((obj7 instanceof MenuHost) && fragment == null) {
            ((MenuHost) obj7).s(this.u);
        }
    }

    public final boolean b0(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        int iF = F(i, str, (i2 & 1) != 0);
        if (iF < 0) {
            return false;
        }
        for (int size = this.d.size() - 1; size >= iF; size--) {
            arrayList.add((BackStackRecord) this.d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void c(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.H) {
            fragment.H = false;
            if (fragment.q) {
                return;
            }
            this.c.a(fragment);
            if (P(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (Q(fragment)) {
                this.G = true;
            }
        }
    }

    public final void c0(FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.o;
        fragmentLifecycleCallbacksDispatcher.getClass();
        fragmentLifecycleCallbacksDispatcher.b.add(new FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder(fragmentLifecycleCallbacks));
    }

    public final FragmentTransaction d() {
        return new BackStackRecord(this);
    }

    public final void d0(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.y);
        }
        boolean zF = fragment.F();
        if (fragment.H && zF) {
            return;
        }
        FragmentStore fragmentStore = this.c;
        synchronized (fragmentStore.a) {
            fragmentStore.a.remove(fragment);
        }
        fragment.q = false;
        if (Q(fragment)) {
            this.G = true;
        }
        fragment.r = true;
        o0(fragment);
    }

    public final void e() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void e0(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            j.m("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((BackStackRecord) arrayList.get(i)).p) {
                if (i2 != i) {
                    E(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((BackStackRecord) arrayList.get(i2)).p) {
                        i2++;
                    }
                }
                E(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            E(arrayList, arrayList2, i2, size);
        }
    }

    public final HashSet f() {
        Object objA;
        HashSet hashSet = new HashSet();
        ArrayList arrayListD = this.c.d();
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            ViewGroup viewGroup = ((FragmentStateManager) obj).c.N;
            if (viewGroup != null) {
                SpecialEffectsControllerFactory specialEffectsControllerFactoryN = N();
                specialEffectsControllerFactoryN.getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof SpecialEffectsController) {
                    objA = (SpecialEffectsController) tag;
                } else {
                    objA = specialEffectsControllerFactoryN.a(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, objA);
                }
                hashSet.add(objA);
            }
        }
        return hashSet;
    }

    public final void f0(String str) {
        A(new RestoreBackStackState(str), false);
    }

    public final HashSet g(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((BackStackRecord) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                Fragment fragment = ((FragmentTransaction.Op) obj).b;
                if (fragment != null && (viewGroup = fragment.N) != null) {
                    hashSet.add(SpecialEffectsController.i(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void g0(Bundle bundle) {
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher;
        Bundle bundle2;
        FragmentStateManager fragmentStateManager;
        Bundle bundle3;
        Bundle bundle4;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle4 = bundle.getBundle(str)) != null) {
                bundle4.setClassLoader(this.w.g.getClassLoader());
                this.l.put(str.substring(7), bundle4);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle3 = bundle.getBundle(str2)) != null) {
                bundle3.setClassLoader(this.w.g.getClassLoader());
                map.put(str2.substring(9), bundle3);
            }
        }
        FragmentStore fragmentStore = this.c;
        HashMap map2 = fragmentStore.c;
        HashMap map3 = fragmentStore.b;
        map2.clear();
        map2.putAll(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        map3.clear();
        ArrayList arrayList = fragmentManagerState.f;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            fragmentLifecycleCallbacksDispatcher = this.o;
            int i2 = 2;
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            Bundle bundleI = fragmentStore.i((String) obj, null);
            if (bundleI != null) {
                Fragment fragment = (Fragment) this.O.g.get(((FragmentState) bundleI.getParcelable("state")).g);
                if (fragment != null) {
                    if (P(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    fragmentStateManager = new FragmentStateManager(fragmentLifecycleCallbacksDispatcher, fragmentStore, fragment, bundleI);
                    bundle2 = bundleI;
                } else {
                    i2 = 2;
                    bundle2 = bundleI;
                    fragmentStateManager = new FragmentStateManager(this.o, this.c, this.w.g.getClassLoader(), M(), bundleI);
                }
                Fragment fragment2 = fragmentStateManager.c;
                fragment2.g = bundle2;
                fragment2.z = this;
                if (P(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.k + "): " + fragment2);
                }
                fragmentStateManager.m(this.w.g.getClassLoader());
                fragmentStore.g(fragmentStateManager);
                fragmentStateManager.e = this.v;
            }
        }
        FragmentManagerViewModel fragmentManagerViewModel = this.O;
        fragmentManagerViewModel.getClass();
        ArrayList arrayList2 = new ArrayList(fragmentManagerViewModel.g.values());
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            Fragment fragment3 = (Fragment) obj2;
            if (map3.get(fragment3.k) == null) {
                if (P(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + fragmentManagerState.f);
                }
                this.O.s(fragment3);
                fragment3.z = this;
                FragmentStateManager fragmentStateManager2 = new FragmentStateManager(fragmentLifecycleCallbacksDispatcher, fragmentStore, fragment3);
                fragmentStateManager2.e = 1;
                fragmentStateManager2.k();
                fragment3.r = true;
                fragmentStateManager2.k();
            }
        }
        ArrayList arrayList3 = fragmentManagerState.g;
        fragmentStore.a.clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                String str3 = (String) obj3;
                Fragment fragmentB = fragmentStore.b(str3);
                if (fragmentB == null) {
                    j.m(l.k("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (P(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + fragmentB);
                }
                fragmentStore.a(fragmentB);
            }
        }
        if (fragmentManagerState.h != null) {
            this.d = new ArrayList(fragmentManagerState.h.length);
            int i5 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.h;
                if (i5 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecordState backStackRecordState = backStackRecordStateArr[i5];
                ArrayList arrayList4 = backStackRecordState.g;
                BackStackRecord backStackRecord = new BackStackRecord(this);
                backStackRecordState.a(backStackRecord);
                backStackRecord.t = backStackRecordState.l;
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    String str4 = (String) arrayList4.get(i6);
                    if (str4 != null) {
                        ((FragmentTransaction.Op) backStackRecord.a.get(i6)).b = fragmentStore.b(str4);
                    }
                }
                backStackRecord.l(1);
                if (P(2)) {
                    StringBuilder sbP = e3.p("restoreAllState: back stack #", i5, " (index ");
                    sbP.append(backStackRecord.t);
                    sbP.append("): ");
                    sbP.append(backStackRecord);
                    Log.v("FragmentManager", sbP.toString());
                    PrintWriter printWriter = new PrintWriter(new LogWriter());
                    backStackRecord.n("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(backStackRecord);
                i5++;
            }
        } else {
            this.d = new ArrayList();
        }
        this.j.set(fragmentManagerState.i);
        String str5 = fragmentManagerState.j;
        if (str5 != null) {
            Fragment fragmentB2 = fragmentStore.b(str5);
            this.z = fragmentB2;
            t(fragmentB2);
        }
        ArrayList arrayList5 = fragmentManagerState.k;
        if (arrayList5 != null) {
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                this.k.put((String) arrayList5.get(i7), (BackStackState) fragmentManagerState.l.get(i7));
            }
        }
        this.F = new ArrayDeque(fragmentManagerState.m);
    }

    public final FragmentStateManager h(Fragment fragment) {
        String str = fragment.k;
        FragmentStore fragmentStore = this.c;
        FragmentStateManager fragmentStateManager = (FragmentStateManager) fragmentStore.b.get(str);
        if (fragmentStateManager != null) {
            return fragmentStateManager;
        }
        FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.o, fragmentStore, fragment);
        fragmentStateManager2.m(this.w.g.getClassLoader());
        fragmentStateManager2.e = this.v;
        return fragmentStateManager2;
    }

    public final Bundle h0() {
        int i;
        ArrayList arrayList;
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        I();
        z();
        C(true);
        this.H = true;
        this.O.l = true;
        FragmentStore fragmentStore = this.c;
        fragmentStore.getClass();
        HashMap map = fragmentStore.b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (FragmentStateManager fragmentStateManager : map.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment = fragmentStateManager.c;
                fragmentStore.i(fragment.k, fragmentStateManager.o());
                arrayList2.add(fragment.k);
                if (P(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragment.g);
                }
            }
        }
        HashMap map2 = this.c.c;
        if (!map2.isEmpty()) {
            FragmentStore fragmentStore2 = this.c;
            synchronized (fragmentStore2.a) {
                try {
                    if (fragmentStore2.a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(fragmentStore2.a.size());
                        ArrayList arrayList3 = fragmentStore2.a;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            Fragment fragment2 = (Fragment) obj;
                            arrayList.add(fragment2.k);
                            if (P(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment2.k + "): " + fragment2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                backStackRecordStateArr = new BackStackRecordState[size2];
                for (i = 0; i < size2; i++) {
                    backStackRecordStateArr[i] = new BackStackRecordState((BackStackRecord) this.d.get(i));
                    if (P(2)) {
                        StringBuilder sbP = e3.p("saveAllState: adding back stack #", i, ": ");
                        sbP.append(this.d.get(i));
                        Log.v("FragmentManager", sbP.toString());
                    }
                }
            } else {
                backStackRecordStateArr = null;
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.j = null;
            ArrayList arrayList4 = new ArrayList();
            fragmentManagerState.k = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            fragmentManagerState.l = arrayList5;
            fragmentManagerState.f = arrayList2;
            fragmentManagerState.g = arrayList;
            fragmentManagerState.h = backStackRecordStateArr;
            fragmentManagerState.i = this.j.get();
            Fragment fragment3 = this.z;
            if (fragment3 != null) {
                fragmentManagerState.j = fragment3.k;
            }
            arrayList4.addAll(this.k.keySet());
            arrayList5.addAll(this.k.values());
            fragmentManagerState.m = new ArrayList(this.F);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.l.keySet()) {
                bundle.putBundle(l.j("result_", str), (Bundle) this.l.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(l.j("fragment_", str2), (Bundle) map2.get(str2));
            }
        } else if (P(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void i(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.H) {
            return;
        }
        fragment.H = true;
        if (fragment.q) {
            if (P(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            FragmentStore fragmentStore = this.c;
            synchronized (fragmentStore.a) {
                fragmentStore.a.remove(fragment);
            }
            fragment.q = false;
            if (Q(fragment)) {
                this.G = true;
            }
            o0(fragment);
        }
    }

    public final void i0(String str) {
        A(new SaveBackStackState(str), false);
    }

    public final void j(boolean z, Configuration configuration) {
        if (z && (this.w instanceof OnConfigurationChangedProvider)) {
            r0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.onConfigurationChanged(configuration);
                if (z) {
                    fragment.B.j(true, configuration);
                }
            }
        }
    }

    public final Fragment.SavedState j0(Fragment fragment) {
        FragmentStateManager fragmentStateManager = (FragmentStateManager) this.c.b.get(fragment.k);
        if (fragmentStateManager != null) {
            Fragment fragment2 = fragmentStateManager.c;
            fragment2.getClass();
            if (fragment2 == fragment) {
                if (fragment2.f > -1) {
                    return new Fragment.SavedState(fragmentStateManager.o());
                }
                return null;
            }
        }
        r0(new IllegalStateException(e3.k("Fragment ", fragment, " is not currently in the FragmentManager")));
        throw null;
    }

    public final boolean k() {
        if (this.v >= 1) {
            for (Fragment fragment : this.c.f()) {
                if (fragment != null) {
                    if (!fragment.G ? fragment.B.k() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void k0() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.w.h.removeCallbacks(this.P);
                    this.w.h.post(this.P);
                    t0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        this.H = false;
        this.I = false;
        this.O.l = false;
        w(1);
    }

    public final void l0(Fragment fragment, boolean z) {
        ViewGroup viewGroupL = L(fragment);
        if (viewGroupL == null || !(viewGroupL instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupL).setDrawDisappearingViewsLast(!z);
    }

    public final boolean m() {
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && S(fragment)) {
                if (fragment.G ? false : (fragment.K && fragment.L) | fragment.B.m()) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(fragment);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                Fragment fragment2 = (Fragment) this.e.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void m0(Fragment fragment, Lifecycle.State state) {
        if (fragment == this.c.b(fragment.k) && (fragment.A == null || fragment.z == this)) {
            fragment.X = state;
        } else {
            j.p("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void n() {
        boolean zIsChangingConfigurations = true;
        this.J = true;
        C(true);
        z();
        FragmentHostCallback fragmentHostCallback = this.w;
        boolean z = fragmentHostCallback instanceof ViewModelStoreOwner;
        FragmentStore fragmentStore = this.c;
        if (z) {
            zIsChangingConfigurations = fragmentStore.d.k;
        } else {
            AppCompatActivity appCompatActivity = fragmentHostCallback.g;
            if (appCompatActivity != null) {
                zIsChangingConfigurations = true ^ appCompatActivity.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.k.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((BackStackState) it.next()).f;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fragmentStore.d.q((String) obj, false);
                }
            }
        }
        w(-1);
        Object obj2 = this.w;
        if (obj2 instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj2).h(this.r);
        }
        Object obj3 = this.w;
        if (obj3 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj3).o(this.q);
        }
        Object obj4 = this.w;
        if (obj4 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj4).t(this.s);
        }
        Object obj5 = this.w;
        if (obj5 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj5).g(this.t);
        }
        Object obj6 = this.w;
        if ((obj6 instanceof MenuHost) && this.y == null) {
            ((MenuHost) obj6).c(this.u);
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            this.i.h();
            this.g = null;
        }
        ActivityResultRegistry$register$3 activityResultRegistry$register$3 = this.C;
        if (activityResultRegistry$register$3 != null) {
            activityResultRegistry$register$3.b();
            this.D.b();
            this.E.b();
        }
    }

    public final void n0(Fragment fragment) {
        if (fragment != null) {
            if (fragment != this.c.b(fragment.k) || (fragment.A != null && fragment.z != this)) {
                j.p("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        Fragment fragment2 = this.z;
        this.z = fragment;
        t(fragment2);
        t(this.z);
    }

    public final void o(boolean z) {
        if (z && (this.w instanceof OnTrimMemoryProvider)) {
            r0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.M = true;
                if (z) {
                    fragment.B.o(true);
                }
            }
        }
    }

    public final void o0(Fragment fragment) {
        ViewGroup viewGroupL = L(fragment);
        if (viewGroupL != null) {
            Fragment.AnimationInfo animationInfo = fragment.R;
            if ((animationInfo == null ? 0 : animationInfo.e) + (animationInfo == null ? 0 : animationInfo.d) + (animationInfo == null ? 0 : animationInfo.c) + (animationInfo == null ? 0 : animationInfo.b) > 0) {
                if (viewGroupL.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupL.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                Fragment fragment2 = (Fragment) viewGroupL.getTag(R.id.visible_removing_fragment_view_tag);
                Fragment.AnimationInfo animationInfo2 = fragment.R;
                boolean z = animationInfo2 != null ? animationInfo2.a : false;
                if (fragment2.R == null) {
                    return;
                }
                fragment2.m().a = z;
            }
        }
    }

    public final void p(boolean z, boolean z2) {
        if (z2 && (this.w instanceof OnMultiWindowModeChangedProvider)) {
            r0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.R(z);
                if (z2) {
                    fragment.B.p(z, true);
                }
            }
        }
    }

    public final void q() {
        ArrayList arrayListE = this.c.e();
        int size = arrayListE.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListE.get(i);
            i++;
            Fragment fragment = (Fragment) obj;
            if (fragment != null) {
                fragment.E();
                fragment.B.q();
            }
        }
    }

    public final void q0() {
        ArrayList arrayListD = this.c.d();
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            FragmentStateManager fragmentStateManager = (FragmentStateManager) obj;
            Fragment fragment = fragmentStateManager.c;
            if (fragment.P) {
                if (this.b) {
                    this.K = true;
                } else {
                    fragment.P = false;
                    fragmentStateManager.k();
                }
            }
        }
    }

    public final boolean r() {
        if (this.v >= 1) {
            for (Fragment fragment : this.c.f()) {
                if (fragment != null) {
                    if (!fragment.G ? fragment.B.r() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void r0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter());
        FragmentHostCallback fragmentHostCallback = this.w;
        if (fragmentHostCallback != null) {
            try {
                fragmentHostCallback.j(printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw runtimeException;
            }
        }
        try {
            y("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw runtimeException;
        }
    }

    public final void s() {
        if (this.v < 1) {
            return;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && !fragment.G) {
                fragment.B.s();
            }
        }
    }

    public final void s0(FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.o;
        fragmentLifecycleCallbacksDispatcher.getClass();
        fragmentLifecycleCallbacks.getClass();
        synchronized (fragmentLifecycleCallbacksDispatcher.b) {
            int size = fragmentLifecycleCallbacksDispatcher.b.size();
            for (int i = 0; i < size; i++) {
                if (((FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder) fragmentLifecycleCallbacksDispatcher.b.get(i)).a == fragmentLifecycleCallbacks) {
                    fragmentLifecycleCallbacksDispatcher.b.remove(i);
                    break;
                }
            }
        }
    }

    public final void t(Fragment fragment) {
        if (fragment != null) {
            if (fragment != this.c.b(fragment.k)) {
                return;
            }
            fragment.z.getClass();
            boolean zT = T(fragment);
            Boolean bool = fragment.p;
            if (bool == null || bool.booleanValue() != zT) {
                fragment.p = Boolean.valueOf(zT);
                FragmentManager fragmentManager = fragment.B;
                fragmentManager.t0();
                fragmentManager.t(fragmentManager.z);
            }
        }
    }

    public final void t0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.i.i(true);
                    if (P(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = this.d.size() + (this.h != null ? 1 : 0) > 0 && T(this.y);
                if (P(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                this.i.i(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.y;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            FragmentHostCallback fragmentHostCallback = this.w;
            if (fragmentHostCallback != null) {
                sb.append(fragmentHostCallback.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(boolean z) {
        if (z && (this.w instanceof OnPictureInPictureModeChangedProvider)) {
            r0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && z) {
                fragment.B.u(true);
            }
        }
    }

    public final boolean v() {
        if (this.v < 1) {
            return false;
        }
        boolean z = false;
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && S(fragment)) {
                if (fragment.G ? false : fragment.B.v() | (fragment.K && fragment.L)) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void w(int i) {
        try {
            this.b = true;
            for (FragmentStateManager fragmentStateManager : this.c.b.values()) {
                if (fragmentStateManager != null) {
                    fragmentStateManager.e = i;
                }
            }
            V(i, false);
            Iterator it = f().iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).h();
            }
            this.b = false;
            C(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void x() {
        if (this.K) {
            this.K = false;
            q0();
        }
    }

    public final void y(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        FragmentStore fragmentStore = this.c;
        ArrayList arrayList = fragmentStore.a;
        String str3 = str + "    ";
        HashMap map = fragmentStore.b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager fragmentStateManager : map.values()) {
                printWriter.print(str);
                if (fragmentStateManager != null) {
                    Fragment fragment = fragmentStateManager.c;
                    printWriter.println(fragment);
                    fragment.l(str3, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                Fragment fragment2 = (Fragment) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment3 = (Fragment) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                BackStackRecord backStackRecord = (BackStackRecord) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(backStackRecord.toString());
                backStackRecord.n(str2, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.j.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (OpGenerator) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void z() {
        Iterator it = f().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class FragmentLifecycleCallbacks {
        public void a(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void b(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void c(FragmentManager fragmentManager, Fragment fragment, View view) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface OnBackStackChangedListener {
        void onBackStackChanged();

        default void a(Fragment fragment, boolean z) {
        }

        default void b(Fragment fragment, boolean z) {
        }
    }
}
