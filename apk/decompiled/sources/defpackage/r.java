package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.material.ripple.RippleHostView;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.core.content.ContextCompat;
import androidx.core.util.Consumer;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.window.layout.WindowLayoutInfo;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.LottieTask;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.util.concurrent.ClosingFuture;
import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.ScanningDeviceAdapter;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.ActivityPairingBinding;
import com.motorola.motobuds.databinding.FragmentAddNewDeviceBinding;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.activity.PairingActivity;
import com.motorola.motobuds.ui.fragment.AddNewDeviceFragment;
import com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$showAvailableDevices$1$1;
import com.motorola.motobuds.ui.fragment.GestureMenuFragment;
import com.motorola.motobuds.ui.fragment.GestureNodFragment;
import com.motorola.motobuds.ui.fragment.SetUpFragment;
import com.motorola.motobuds.ui.fragment.SupportedBudsFragment;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ r(Map.Entry entry, Event event) {
        this.f = 9;
        this.g = entry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i = this.f;
        int i2 = 0;
        Object obj = this.g;
        switch (i) {
            case 0:
                AddNewDeviceFragment addNewDeviceFragment = (AddNewDeviceFragment) obj;
                int i3 = AddNewDeviceFragment$showAvailableDevices$1$1.g;
                if (addNewDeviceFragment.D() && addNewDeviceFragment.u0 && !addNewDeviceFragment.v0) {
                    ViewDataBinding viewDataBinding = addNewDeviceFragment.l0;
                    viewDataBinding.getClass();
                    RecyclerView.Adapter adapter = ((FragmentAddNewDeviceBinding) viewDataBinding).C.getAdapter();
                    ScanningDeviceAdapter scanningDeviceAdapter = adapter instanceof ScanningDeviceAdapter ? (ScanningDeviceAdapter) adapter : null;
                    if (scanningDeviceAdapter == null || (arrayList = scanningDeviceAdapter.c) == null || !(!arrayList.isEmpty())) {
                        addNewDeviceFragment.u0 = false;
                        addNewDeviceFragment.y0();
                        return;
                    }
                    ViewDataBinding viewDataBinding2 = addNewDeviceFragment.l0;
                    viewDataBinding2.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding2).F.setVisibility(8);
                    addNewDeviceFragment.u0();
                    ViewDataBinding viewDataBinding3 = addNewDeviceFragment.l0;
                    viewDataBinding3.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding3).H.setVisibility(0);
                    ViewDataBinding viewDataBinding4 = addNewDeviceFragment.l0;
                    viewDataBinding4.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding4).H.setText(addNewDeviceFragment.w().getString(R.string.available_devices_text));
                    scanningDeviceAdapter.e = false;
                    scanningDeviceAdapter.h();
                    ViewDataBinding viewDataBinding5 = addNewDeviceFragment.l0;
                    viewDataBinding5.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding5).I.setVisibility(0);
                    ViewDataBinding viewDataBinding6 = addNewDeviceFragment.l0;
                    viewDataBinding6.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding6).z.setVisibility(0);
                    return;
                }
                return;
            case 1:
                AndroidComposeView androidComposeView = (AndroidComposeView) obj;
                androidComposeView.x0 = false;
                MotionEvent motionEvent = androidComposeView.r0;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    androidComposeView.L(motionEvent);
                    return;
                } else {
                    j.m("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            case 2:
                String str = BudsDetailedInfoActivity.t0;
                ((g3) obj).invoke();
                return;
            case 3:
                String str2 = BudsDetailedInfoActivity.t0;
                ((g3) obj).invoke();
                return;
            case 4:
                String str3 = BudsDetailedInfoActivity.t0;
                ((j3) obj).invoke();
                return;
            case 5:
                String str4 = BudsDetailedInfoActivity.t0;
                ((j3) obj).invoke();
                return;
            case 6:
                ((CarouselLayoutManager) obj).b1();
                return;
            case 7:
                Closeable closeable = (Closeable) obj;
                Logger logger = ClosingFuture.a;
                try {
                    closeable.close();
                    return;
                } catch (IOException | RuntimeException e) {
                    ClosingFuture.a.log(Level.WARNING, "thrown by close()", e);
                    return;
                }
            case 8:
                ComponentDialog.c((ComponentDialog) obj);
                return;
            case 9:
                ((EventHandler) ((Map.Entry) obj).getKey()).a();
                return;
            case 10:
                ((Consumer) obj).accept(new WindowLayoutInfo(EmptyList.f));
                return;
            case 11:
                ArrayList arrayList2 = ((FragmentManager) obj).n;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ((FragmentManager.OnBackStackChangedListener) obj2).getClass();
                }
                return;
            case 12:
                GestureMenuFragment gestureMenuFragment = (GestureMenuFragment) obj;
                if (gestureMenuFragment.D()) {
                    final FragmentActivity fragmentActivityB0 = gestureMenuFragment.b0();
                    final Window window = fragmentActivityB0.getWindow();
                    final CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) fragmentActivityB0.findViewById(R.id.mb_collapsible_tbl);
                    final View viewFindViewById = fragmentActivityB0.findViewById(R.id.mb_parent_cl);
                    final View viewFindViewById2 = fragmentActivityB0.findViewById(R.id.moto_buds_appbar);
                    final int statusBarColor = window.getStatusBarColor();
                    final int navigationBarColor = window.getNavigationBarColor();
                    final Drawable contentScrim = collapsingToolbarLayout != null ? collapsingToolbarLayout.getContentScrim() : null;
                    final Drawable statusBarScrim = collapsingToolbarLayout != null ? collapsingToolbarLayout.getStatusBarScrim() : null;
                    final Drawable background = viewFindViewById != null ? viewFindViewById.getBackground() : null;
                    final Drawable background2 = viewFindViewById2 != null ? viewFindViewById2.getBackground() : null;
                    final Drawable background3 = collapsingToolbarLayout != null ? collapsingToolbarLayout.getBackground() : null;
                    gestureMenuFragment.A().getF().a(new DefaultLifecycleObserver() { // from class: com.motorola.motobuds.ui.fragment.GestureMenuFragment$onViewCreated$1$1
                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public final void F(LifecycleOwner lifecycleOwner) {
                            if (fragmentActivityB0.isChangingConfigurations()) {
                                return;
                            }
                            int i4 = statusBarColor;
                            Window window2 = window;
                            window2.setStatusBarColor(i4);
                            window2.setNavigationBarColor(navigationBarColor);
                            CollapsingToolbarLayout collapsingToolbarLayout2 = collapsingToolbarLayout;
                            if (collapsingToolbarLayout2 != null) {
                                collapsingToolbarLayout2.setContentScrim(contentScrim);
                            }
                            if (collapsingToolbarLayout2 != null) {
                                collapsingToolbarLayout2.setStatusBarScrim(statusBarScrim);
                            }
                            View view = viewFindViewById;
                            if (view != null) {
                                view.setBackground(background);
                            }
                            View view2 = viewFindViewById2;
                            if (view2 != null) {
                                view2.setBackground(background2);
                            }
                            if (collapsingToolbarLayout2 != null) {
                                collapsingToolbarLayout2.setBackground(background3);
                            }
                        }
                    });
                    int iC = ContextCompat.c(gestureMenuFragment.d0(), R.color.dynamic_surface);
                    ColorDrawable colorDrawable = new ColorDrawable(iC);
                    if (viewFindViewById != null) {
                        viewFindViewById.setBackgroundColor(iC);
                    }
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setBackgroundColor(iC);
                    }
                    if (collapsingToolbarLayout != null) {
                        collapsingToolbarLayout.setBackgroundColor(iC);
                    }
                    if (collapsingToolbarLayout != null) {
                        collapsingToolbarLayout.setContentScrim(colorDrawable);
                    }
                    if (collapsingToolbarLayout != null) {
                        collapsingToolbarLayout.setStatusBarScrim(colorDrawable);
                    }
                    window.setStatusBarColor(iC);
                    window.setNavigationBarColor(iC);
                    return;
                }
                return;
            case 13:
                ((GestureNodFragment) obj).u0();
                return;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                String str5 = HomeActivity.c0;
                ((HomeActivity) obj).R();
                return;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                Job job = (Job) obj;
                if (job != null) {
                    job.i(null);
                    return;
                }
                return;
            case 16:
                LottieTask lottieTask = (LottieTask) obj;
                LottieResult lottieResult = lottieTask.d;
                if (lottieResult == null) {
                    return;
                }
                Object obj3 = lottieResult.a;
                if (obj3 != null) {
                    synchronized (lottieTask) {
                        ArrayList arrayList3 = new ArrayList(lottieTask.a);
                        int size2 = arrayList3.size();
                        while (i2 < size2) {
                            Object obj4 = arrayList3.get(i2);
                            i2++;
                            ((LottieListener) obj4).onResult(obj3);
                        }
                    }
                    return;
                }
                Throwable th = lottieResult.b;
                synchronized (lottieTask) {
                    ArrayList arrayList4 = new ArrayList(lottieTask.b);
                    if (arrayList4.isEmpty()) {
                        com.airbnb.lottie.utils.Logger.c("Lottie encountered an error but no failure listener was added:", th);
                        return;
                    }
                    int size3 = arrayList4.size();
                    while (i2 < size3) {
                        Object obj5 = arrayList4.get(i2);
                        i2++;
                        ((LottieListener) obj5).onResult(th);
                    }
                    return;
                }
            case 17:
                PairingActivity pairingActivity = (PairingActivity) obj;
                ActivityPairingBinding activityPairingBinding = pairingActivity.S;
                if (activityPairingBinding != null) {
                    activityPairingBinding.z.C.e(Intrinsics.a(pairingActivity.M().h.d(), Boolean.TRUE), false, true);
                    return;
                } else {
                    Intrinsics.f("binding");
                    throw null;
                }
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) obj;
                LifecycleRegistry lifecycleRegistry = processLifecycleOwner.k;
                if (processLifecycleOwner.g == 0) {
                    processLifecycleOwner.h = true;
                    lifecycleRegistry.f(Lifecycle.Event.ON_PAUSE);
                }
                if (processLifecycleOwner.f == 0 && processLifecycleOwner.h) {
                    lifecycleRegistry.f(Lifecycle.Event.ON_STOP);
                    processLifecycleOwner.i = true;
                    return;
                }
                return;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                RippleHostView.setRippleState$lambda$2((RippleHostView) obj);
                return;
            case 20:
                ((SetUpFragment) obj).u0();
                return;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                ((SupportedBudsFragment) obj).u0();
                return;
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                ((TextInputLayout) obj).i.requestLayout();
                return;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                ((Toolbar) obj).p();
                return;
            case 24:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                Set set = Utils.a;
                bottomSheetBehavior.e(3);
                bottomSheetBehavior.O = true;
                return;
            default:
                WorkInitializer workInitializer = (WorkInitializer) obj;
                workInitializer.d.c(new f(21, workInitializer));
                return;
        }
    }

    public /* synthetic */ r(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }
}
