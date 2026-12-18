package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.appcompat.widget.PopupMenu;
import androidx.compose.foundation.text2.SecureTextFieldController;
import androidx.compose.foundation.text2.input.CodepointTransformation;
import androidx.compose.runtime.snapshots.ObserverHandle;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.common.base.Function;
import com.google.common.graph.EndpointPair;
import com.google.common.graph.Network;
import com.google.common.graph.ValueGraph;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.MessagingAnalytics;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.databinding.FragmentSupportedBudsBinding;
import com.motorola.motobuds.ui.activity.AboutAppActivity;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.activity.TutorialActivity;
import com.motorola.motobuds.ui.fragment.DashboardFragment;
import com.motorola.motobuds.ui.fragment.DevicesListFragment;
import com.motorola.motobuds.ui.fragment.EqualizerFragment;
import com.motorola.motobuds.ui.fragment.GestureControlsFragment;
import com.motorola.motobuds.ui.fragment.PairDevicePageFragment;
import com.motorola.motobuds.ui.fragment.SendBugFragment;
import com.motorola.motobuds.ui.fragment.SupportedBudsFragment;
import com.motorola.motobuds.ui.fragment.TutorialContainerFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function, AccessibilityViewCommand, OnApplyWindowInsetsListener, ActivityResultCallback, PopupMenu.OnMenuItemClickListener, OnSuccessListener, TabLayoutMediator.TabConfigurationStrategy, CodepointTransformation, ObserverHandle, SynchronizationGuard.CriticalSection, OnCompleteListener, SupportSQLiteOpenHelper.Factory {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ f(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean a(View view) {
        BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) this.g;
        int i = BottomSheetDragHandleView.m;
        if (!bottomSheetDragHandleView.k) {
            return false;
        }
        BottomSheetBehavior bottomSheetBehavior = bottomSheetDragHandleView.i;
        boolean z = bottomSheetBehavior.g;
        int i2 = bottomSheetBehavior.Q;
        int i3 = 6;
        int i4 = 3;
        if (i2 == 4) {
            if (z) {
                i3 = i4;
            }
        } else if (i2 != 3) {
            if (!bottomSheetDragHandleView.l) {
                i4 = 4;
            }
            i3 = i4;
        } else if (z) {
            i3 = 4;
        }
        bottomSheetBehavior.e(i3);
        return true;
    }

    @Override // com.google.common.base.Function
    public Object apply(Object obj) {
        int i = this.f;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                return ((Network) obj2).i(obj);
            default:
                EndpointPair endpointPair = (EndpointPair) obj;
                Object objE = ((ValueGraph) obj2).e(endpointPair.f, endpointPair.g);
                Objects.requireNonNull(objE);
                return objE;
        }
    }

    @Override // androidx.compose.runtime.snapshots.ObserverHandle
    public void b() {
        Function2 function2 = (Function2) this.g;
        synchronized (SnapshotKt.c) {
            List list = SnapshotKt.h;
            list.getClass();
            ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
            boolean z = false;
            for (Object obj : list) {
                boolean z2 = true;
                if (!z && Intrinsics.a(obj, function2)) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            SnapshotKt.h = arrayList;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.activity.result.ActivityResultCallback
    public void c(Object obj) {
        BTDeviceDetails bTDeviceDetails;
        int i = this.f;
        Object obj2 = null;
        Object obj3 = this.g;
        switch (i) {
            case 4:
                DevicesListFragment devicesListFragment = (DevicesListFragment) obj3;
                ActivityResult activityResult = (ActivityResult) obj;
                String str = DevicesListFragment.E0;
                int i2 = activityResult.f;
                Intent intent = activityResult.g;
                if (i2 == -1) {
                    String stringExtra = intent != null ? intent.getStringExtra("macAddress") : null;
                    Log.d(DevicesListFragment.E0, "device list tutorial completed " + intent + " ");
                    if (stringExtra == null || StringsKt.B(stringExtra)) {
                        return;
                    }
                    for (Object obj4 : devicesListFragment.t0) {
                        if (Intrinsics.a(((BTDeviceDetails) obj4).h, stringExtra)) {
                            obj2 = obj4;
                            bTDeviceDetails = (BTDeviceDetails) obj2;
                            if (bTDeviceDetails != null) {
                                devicesListFragment.y0(bTDeviceDetails);
                                return;
                            }
                            return;
                        }
                    }
                    bTDeviceDetails = (BTDeviceDetails) obj2;
                    if (bTDeviceDetails != null) {
                        devicesListFragment.y0(bTDeviceDetails);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                PairDevicePageFragment pairDevicePageFragment = (PairDevicePageFragment) obj3;
                String str2 = PairDevicePageFragment.z0;
                BluetoothUtils bluetoothUtils = pairDevicePageFragment.u0;
                if (bluetoothUtils == null) {
                    Intrinsics.f("mBluetoothUtils");
                    throw null;
                }
                Set setO0 = CollectionsKt.o0(bluetoothUtils.c());
                Collection collectionQ = CollectionsKt.q(CollectionsKt.o0(pairDevicePageFragment.w0));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Object obj5 : setO0) {
                    if (!collectionQ.contains(obj5)) {
                        linkedHashSet.add(obj5);
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    Log.d(str2, "No new devices were paired.");
                    return;
                }
                if (linkedHashSet.size() == 1) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) CollectionsKt.v(linkedHashSet);
                    BluetoothUtils bluetoothUtils2 = pairDevicePageFragment.u0;
                    if (bluetoothUtils2 == null) {
                        Intrinsics.f("mBluetoothUtils");
                        throw null;
                    }
                    ScanBudsEntity scanBudsEntityF = bluetoothUtils2.f(bluetoothDevice);
                    String name = bluetoothDevice.getName();
                    if (name == null) {
                        name = "Moto Buds";
                    }
                    String str3 = name;
                    Log.d(str2, e3.m("Newly paired device detected: ", str3, " [", bluetoothDevice.getAddress(), "]"));
                    String address = bluetoothDevice.getAddress();
                    address.getClass();
                    BTDeviceDetails bTDeviceDetails2 = new BTDeviceDetails(bluetoothDevice, str3, address, scanBudsEntityF.getModelId(), scanBudsEntityF.getColourCode(), null, 32, null);
                    Intent intent2 = new Intent(pairDevicePageFragment.d0(), (Class<?>) TutorialActivity.class);
                    intent2.putExtra("paired_device_details", bTDeviceDetails2);
                    intent2.setAction("action_launch_from_pairing");
                    pairDevicePageFragment.l0(intent2);
                }
                pairDevicePageFragment.b0().finish();
                return;
            default:
                SendBugFragment sendBugFragment = (SendBugFragment) obj3;
                ActivityResult activityResult2 = (ActivityResult) obj;
                String str4 = SendBugFragment.y0;
                activityResult2.getClass();
                if (activityResult2.f == 0) {
                    Toast.makeText(sendBugFragment.b0(), sendBugFragment.x(R.string.bug2go_busy_in_collecting_logs), 1).show();
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void d(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.g;
        CloudMessage cloudMessage = (CloudMessage) obj;
        if (cloudMessage != null) {
            MessagingAnalytics.b(cloudMessage.f);
            firebaseMessaging.e();
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void e(Task task) {
        ((ScheduledFuture) this.g).cancel(false);
    }

    @Override // androidx.compose.foundation.text2.input.CodepointTransformation
    public int f(int i, int i2) {
        if (i == ((SecureTextFieldController) this.g).a.b.f()) {
            return i2;
        }
        return 8226;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
        PostureState postureStateB;
        StateFlow stateFlow;
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 3:
                DashboardFragment dashboardFragment = (DashboardFragment) obj;
                String str = DashboardFragment.v0;
                view.getClass();
                FragmentActivity fragmentActivityO = dashboardFragment.e();
                BaseActivity baseActivity = fragmentActivityO instanceof BaseActivity ? (BaseActivity) fragmentActivityO : null;
                if (baseActivity == null || (stateFlow = baseActivity.H().j) == null || (postureStateB = (PostureState) stateFlow.getValue()) == null) {
                    MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
                    postureStateB = ParkerPostureRepository.b();
                }
                dashboardFragment.z0(postureStateB);
                break;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                SupportedBudsFragment supportedBudsFragment = (SupportedBudsFragment) obj;
                view.getClass();
                int i2 = windowInsetsCompat.e(7).d;
                int dimensionPixelSize = supportedBudsFragment.w().getDimensionPixelSize(R.dimen.margin_32dp);
                ViewDataBinding viewDataBinding = supportedBudsFragment.l0;
                viewDataBinding.getClass();
                RecyclerView recyclerView = ((FragmentSupportedBudsBinding) viewDataBinding).z;
                ViewDataBinding viewDataBinding2 = supportedBudsFragment.l0;
                viewDataBinding2.getClass();
                int paddingStart = ((FragmentSupportedBudsBinding) viewDataBinding2).z.getPaddingStart();
                ViewDataBinding viewDataBinding3 = supportedBudsFragment.l0;
                viewDataBinding3.getClass();
                int paddingTop = ((FragmentSupportedBudsBinding) viewDataBinding3).z.getPaddingTop();
                ViewDataBinding viewDataBinding4 = supportedBudsFragment.l0;
                viewDataBinding4.getClass();
                recyclerView.setPaddingRelative(paddingStart, paddingTop, ((FragmentSupportedBudsBinding) viewDataBinding4).z.getPaddingEnd(), dimensionPixelSize + i2);
                break;
            default:
                view.getClass();
                Insets insetsE = windowInsetsCompat.e(2);
                insetsE.getClass();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = insetsE.d + ((int) (16.0f * Resources.getSystem().getDisplayMetrics().density));
                view.setLayoutParams(marginLayoutParams);
                ((TutorialContainerFragment) obj).u0();
                break;
        }
        return windowInsetsCompat;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
    public SupportSQLiteOpenHelper h(SupportSQLiteOpenHelper.Configuration configuration) {
        SupportSQLiteOpenHelper.Configuration.Builder builder = new SupportSQLiteOpenHelper.Configuration.Builder((Context) this.g);
        builder.b = configuration.b;
        SupportSQLiteOpenHelper.Callback callback = configuration.c;
        callback.getClass();
        builder.c = callback;
        builder.d = true;
        builder.e = true;
        return new FrameworkSQLiteOpenHelperFactory().h(builder.a());
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object l() {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 16:
                return ((ClientHealthMetricsStore) obj).d();
            case 17:
                return Integer.valueOf(((EventStore) obj).m());
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                ((Uploader) obj).i.a();
                return null;
            default:
                WorkInitializer workInitializer = (WorkInitializer) obj;
                Iterator it = workInitializer.b.k0().iterator();
                while (it.hasNext()) {
                    workInitializer.c.a((TransportContext) it.next(), 1);
                }
                return null;
        }
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 5:
                EqualizerFragment equalizerFragment = (EqualizerFragment) obj;
                if (menuItem.getItemId() != R.id.reset) {
                    return false;
                }
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "EQ reset clicked");
                equalizerFragment.s0(BudsActivityViewModel.DialogType.m);
                return true;
            case 6:
            default:
                HomeActivity homeActivity = (HomeActivity) obj;
                String str = HomeActivity.c0;
                if (menuItem.getItemId() != R.id.menu_about) {
                    return false;
                }
                boolean z2 = Logger.a;
                Log.d(Logger.Companion.a(), "about clicked");
                homeActivity.startActivity(new Intent(homeActivity, (Class<?>) AboutAppActivity.class));
                return true;
            case 7:
                GestureControlsFragment gestureControlsFragment = (GestureControlsFragment) obj;
                if (menuItem.getItemId() != R.id.reset) {
                    return false;
                }
                boolean z3 = Logger.a;
                Log.d(Logger.Companion.a(), "Gesture reset triggered");
                gestureControlsFragment.s0(BudsActivityViewModel.DialogType.n);
                return true;
        }
    }
}
