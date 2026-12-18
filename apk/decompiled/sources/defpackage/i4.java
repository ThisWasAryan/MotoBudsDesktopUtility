package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.ComponentActivity$activityResultRegistry$1;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.internal.SavedStateHandleImpl;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryState;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.internal.NavControllerImpl;
import androidx.os.SavedStateRegistry;
import androidx.os.SavedStateWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArrayDeque;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i4 implements SavedStateRegistry.SavedStateProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public final Bundle a() {
        FragmentManager fragmentManagerY;
        Bundle bundleA;
        Pair[] pairArr;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                int i2 = ComponentActivity.y;
                Bundle bundle = new Bundle();
                ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$1 = ((ComponentActivity) obj).n;
                componentActivity$activityResultRegistry$1.getClass();
                LinkedHashMap linkedHashMap = componentActivity$activityResultRegistry$1.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(componentActivity$activityResultRegistry$1.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(componentActivity$activityResultRegistry$1.g));
                return bundle;
            case 1:
                Map mapB = ((SaveableStateRegistry) obj).b();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : mapB.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
            case 2:
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj;
                int i3 = FragmentActivity.E;
                do {
                    fragmentManagerY = appCompatActivity.y();
                    Lifecycle.State state = Lifecycle.State.f;
                } while (FragmentActivity.z(fragmentManagerY));
                appCompatActivity.A.f(Lifecycle.Event.ON_STOP);
                return new Bundle();
            case 3:
                return ((FragmentManager) obj).h0();
            case 4:
                NavHostController navHostController = (NavHostController) obj;
                NavControllerImpl navControllerImpl = navHostController.b;
                LinkedHashMap linkedHashMap2 = navControllerImpl.n;
                ArrayDeque arrayDeque = navControllerImpl.f;
                LinkedHashMap linkedHashMap3 = navControllerImpl.m;
                ArrayList arrayList = new ArrayList();
                Bundle bundleA2 = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                for (Map.Entry entry2 : MapsKt.m(navControllerImpl.t.a).entrySet()) {
                    String str2 = (String) entry2.getKey();
                    Bundle bundleH = ((Navigator) entry2.getValue()).h();
                    if (bundleH != null) {
                        arrayList.add(str2);
                        SavedStateWriter.b(bundleA2, str2, bundleH);
                    }
                }
                if (arrayList.isEmpty()) {
                    bundleA = null;
                } else {
                    bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    SavedStateWriter.c(bundleA2, "android-support-nav:controller:navigatorState:names", arrayList);
                    bundleA.putBundle("android-support-nav:controller:navigatorState", bundleA2);
                }
                if (!arrayDeque.isEmpty()) {
                    if (bundleA == null) {
                        bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<E> it = arrayDeque.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new NavBackStackEntryState((NavBackStackEntry) it.next()).b());
                    }
                    SavedStateWriter.a(bundleA, "android-support-nav:controller:backStack", arrayList2);
                }
                if (!linkedHashMap3.isEmpty()) {
                    if (bundleA == null) {
                        bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    }
                    int[] iArr = new int[linkedHashMap3.size()];
                    ArrayList arrayList3 = new ArrayList();
                    int i4 = 0;
                    for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                        int iIntValue = ((Number) entry3.getKey()).intValue();
                        String str3 = (String) entry3.getValue();
                        int i5 = i4 + 1;
                        iArr[i4] = iIntValue;
                        if (str3 == null) {
                            str3 = "";
                        }
                        arrayList3.add(str3);
                        i4 = i5;
                    }
                    bundleA.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    SavedStateWriter.c(bundleA, "android-support-nav:controller:backStackIds", arrayList3);
                }
                if (!linkedHashMap2.isEmpty()) {
                    if (bundleA == null) {
                        bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                        String str4 = (String) entry4.getKey();
                        ArrayDeque arrayDeque2 = (ArrayDeque) entry4.getValue();
                        arrayList4.add(str4);
                        ArrayList arrayList5 = new ArrayList();
                        Iterator<E> it2 = arrayDeque2.iterator();
                        while (it2.hasNext()) {
                            arrayList5.add(((NavBackStackEntryState) it2.next()).b());
                        }
                        SavedStateWriter.a(bundleA, "android-support-nav:controller:backStackStates:" + str4, arrayList5);
                    }
                    SavedStateWriter.c(bundleA, "android-support-nav:controller:backStackStates", arrayList4);
                }
                if (navHostController.e) {
                    if (bundleA == null) {
                        bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    }
                    bundleA.putBoolean("android-support-nav:controller:deepLinkHandled", navHostController.e);
                }
                if (bundleA != null) {
                    return bundleA;
                }
                Bundle bundle3 = Bundle.EMPTY;
                bundle3.getClass();
                return bundle3;
            case 5:
                int i6 = ((NavHostFragment) obj).j0;
                if (i6 != 0) {
                    return BundleKt.a(new Pair("android-support-nav:fragment:graphId", Integer.valueOf(i6)));
                }
                Bundle bundle4 = Bundle.EMPTY;
                bundle4.getClass();
                return bundle4;
            default:
                SavedStateHandleImpl savedStateHandleImpl = (SavedStateHandleImpl) obj;
                for (Map.Entry entry5 : MapsKt.m(savedStateHandleImpl.d).entrySet()) {
                    savedStateHandleImpl.a(((MutableStateFlow) entry5.getValue()).getValue(), (String) entry5.getKey());
                }
                for (Map.Entry entry6 : MapsKt.m(savedStateHandleImpl.b).entrySet()) {
                    savedStateHandleImpl.a(((SavedStateRegistry.SavedStateProvider) entry6.getValue()).a(), (String) entry6.getKey());
                }
                LinkedHashMap linkedHashMap4 = savedStateHandleImpl.a;
                if (linkedHashMap4.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList6 = new ArrayList(linkedHashMap4.size());
                    for (Map.Entry entry7 : linkedHashMap4.entrySet()) {
                        arrayList6.add(new Pair((String) entry7.getKey(), entry7.getValue()));
                    }
                    pairArr = (Pair[]) arrayList6.toArray(new Pair[0]);
                }
                return BundleKt.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
    }
}
