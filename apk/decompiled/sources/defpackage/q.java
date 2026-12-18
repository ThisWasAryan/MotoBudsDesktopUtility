package defpackage;

import android.app.job.JobParameters;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.b;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.SpecialEffectsController;
import androidx.lifecycle.DispatchQueue;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.TransactionExecutor;
import androidx.viewpager2.widget.ViewPager2;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.sidecar.SidecarWindowBackend;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.greedy.TimeLimiter;
import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.utils.CancelWorkRunnable;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.ImageDownload;
import com.motorola.motobuds.MotoBudsBLEScanner;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.ScanningDeviceAdapter;
import com.motorola.motobuds.audioshare.AudioShareClient;
import com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.databinding.FragmentAddNewDeviceBinding;
import com.motorola.motobuds.interfaces.BudConnectionStateListener;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.fragment.AddNewDeviceFragment;
import com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$showAvailableDevices$1$1;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.fragment.DevicesListFragment;
import com.motorola.motobuds.ui.fragment.SoundsFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ q(int i, Object obj, Object obj2, boolean z) {
        this.f = i;
        this.h = obj;
        this.g = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0278  */
    /* JADX WARN: Code duplicated, block: B:123:0x027c  */
    @Override // java.lang.Runnable
    public final void run() throws DispatchException {
        Timer timer;
        switch (this.f) {
            case 0:
                AddNewDeviceFragment addNewDeviceFragment = (AddNewDeviceFragment) this.g;
                List<BTDeviceDetails> list = (List) this.h;
                String str = AddNewDeviceFragment.G0;
                if (addNewDeviceFragment.D()) {
                    ViewDataBinding viewDataBinding = addNewDeviceFragment.l0;
                    viewDataBinding.getClass();
                    RecyclerView.Adapter adapter = ((FragmentAddNewDeviceBinding) viewDataBinding).C.getAdapter();
                    ScanningDeviceAdapter scanningDeviceAdapter = adapter instanceof ScanningDeviceAdapter ? (ScanningDeviceAdapter) adapter : null;
                    if (scanningDeviceAdapter != null) {
                        scanningDeviceAdapter.e = true;
                    }
                    if (scanningDeviceAdapter != null) {
                        scanningDeviceAdapter.h();
                    }
                    if (scanningDeviceAdapter != null) {
                        ArrayList arrayListM0 = CollectionsKt.m0(scanningDeviceAdapter.c);
                        Iterator it = arrayListM0.iterator();
                        while (it.hasNext()) {
                            BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) it.next();
                            if (!list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (Intrinsics.a(((BTDeviceDetails) it2.next()).h, bTDeviceDetails.h)) {
                                            if (!addNewDeviceFragment.x0(bTDeviceDetails.f)) {
                                            }
                                            break;
                                        }
                                    }
                                }
                            }
                            int iIndexOf = arrayListM0.indexOf(bTDeviceDetails);
                            it.remove();
                            scanningDeviceAdapter.c = arrayListM0;
                            scanningDeviceAdapter.l(iIndexOf);
                        }
                        for (BTDeviceDetails bTDeviceDetails2 : list) {
                            if (!arrayListM0.isEmpty()) {
                                int size = arrayListM0.size();
                                int i = 0;
                                while (true) {
                                    if (i < size) {
                                        Object obj = arrayListM0.get(i);
                                        i++;
                                        if (Intrinsics.a(((BTDeviceDetails) obj).h, bTDeviceDetails2.h)) {
                                        }
                                    }
                                }
                            }
                            if (!addNewDeviceFragment.x0(bTDeviceDetails2.f)) {
                                arrayListM0.add(bTDeviceDetails2);
                                scanningDeviceAdapter.c = arrayListM0;
                                scanningDeviceAdapter.k(arrayListM0.size() - 1);
                            }
                        }
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!addNewDeviceFragment.x0(((BTDeviceDetails) obj2).f)) {
                            arrayList.add(obj2);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    ViewDataBinding viewDataBinding2 = addNewDeviceFragment.l0;
                    viewDataBinding2.getClass();
                    if (((FragmentAddNewDeviceBinding) viewDataBinding2).I.getVisibility() != 8) {
                        ViewDataBinding viewDataBinding3 = addNewDeviceFragment.l0;
                        viewDataBinding3.getClass();
                        if (((FragmentAddNewDeviceBinding) viewDataBinding3).z.getVisibility() == 8) {
                            timer = addNewDeviceFragment.x0;
                            if (timer != null) {
                                timer.cancel();
                            }
                            addNewDeviceFragment.x0 = null;
                            Timer timer2 = new Timer();
                            timer2.schedule(new AddNewDeviceFragment$showAvailableDevices$1$1(addNewDeviceFragment), addNewDeviceFragment.t0);
                            addNewDeviceFragment.x0 = timer2;
                        }
                    } else {
                        timer = addNewDeviceFragment.x0;
                        if (timer != null) {
                            timer.cancel();
                        }
                        addNewDeviceFragment.x0 = null;
                        Timer timer3 = new Timer();
                        timer3.schedule(new AddNewDeviceFragment$showAvailableDevices$1$1(addNewDeviceFragment), addNewDeviceFragment.t0);
                        addNewDeviceFragment.x0 = timer3;
                    }
                    ViewDataBinding viewDataBinding4 = addNewDeviceFragment.l0;
                    viewDataBinding4.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding4).C.setAdapter(new ScanningDeviceAdapter(new ArrayList(arrayList), addNewDeviceFragment));
                    ViewDataBinding viewDataBinding5 = addNewDeviceFragment.l0;
                    viewDataBinding5.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding5).G.A.setVisibility(8);
                    ViewDataBinding viewDataBinding6 = addNewDeviceFragment.l0;
                    viewDataBinding6.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding6).F.setVisibility(0);
                    addNewDeviceFragment.u0();
                    ViewDataBinding viewDataBinding7 = addNewDeviceFragment.l0;
                    viewDataBinding7.getClass();
                    LottieAnimationView lottieAnimationView = ((FragmentAddNewDeviceBinding) viewDataBinding7).F;
                    lottieAnimationView.getClass();
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) lottieAnimationView.findViewById(R.id.scanning_animation);
                    if ((lottieAnimationView.getContext().getResources().getConfiguration().uiMode & 48) == 32) {
                        lottieAnimationView2.setAnimation(R.raw.scanning_dark);
                    } else {
                        lottieAnimationView2.setAnimation(R.raw.scanning_light);
                    }
                    lottieAnimationView2.e();
                    ViewDataBinding viewDataBinding8 = addNewDeviceFragment.l0;
                    viewDataBinding8.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding8).C.setVisibility(0);
                    addNewDeviceFragment.u0 = true;
                    return;
                }
                return;
            case 1:
                ((AudioShareClient) this.g).a = (AudioShareClient.Listener) this.h;
                return;
            case 2:
                final ViewPager2 viewPager2 = (ViewPager2) this.g;
                final u0 u0Var = (u0) this.h;
                int i2 = AudioSharerFragment.x0;
                if (viewPager2.getWidth() > 0) {
                    u0Var.invoke();
                    return;
                } else {
                    viewPager2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$updatePagerMaxHeight$1$1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            ViewPager2 viewPager3 = viewPager2;
                            if (viewPager3.getWidth() > 0) {
                                viewPager3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                u0Var.invoke();
                            }
                        }
                    });
                    return;
                }
            case 3:
                WorkManagerImpl workManagerImpl = (WorkManagerImpl) this.g;
                String string = ((UUID) this.h).toString();
                string.getClass();
                CancelWorkRunnable.a(workManagerImpl, string);
                return;
            case 4:
                ComponentActivity componentActivity = (ComponentActivity) this.g;
                OnBackPressedDispatcher onBackPressedDispatcher = (OnBackPressedDispatcher) this.h;
                int i3 = ComponentActivity.y;
                componentActivity.f.a(new b(onBackPressedDispatcher, componentActivity));
                return;
            case 5:
                List list2 = (List) this.h;
                ConstraintTracker constraintTracker = (ConstraintTracker) this.g;
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    ((ConstraintListener) it3.next()).a(constraintTracker.e);
                }
                return;
            case 6:
                ((DefaultSpecialEffectsController) this.g).a((SpecialEffectsController.Operation) this.h);
                return;
            case 7:
                DevicesListFragment devicesListFragment = (DevicesListFragment) this.g;
                Configuration configuration = (Configuration) this.h;
                String str2 = DevicesListFragment.E0;
                if (!devicesListFragment.D() || devicesListFragment.l0 == null) {
                    return;
                }
                devicesListFragment.A0(configuration);
                devicesListFragment.B0();
                return;
            case 8:
                ((DispatchQueue) this.g).getClass();
                throw null;
            case 9:
                CancellableContinuationImpl cancellableContinuationImpl = (CancellableContinuationImpl) this.g;
                HandlerContext handlerContext = (HandlerContext) this.h;
                int i4 = HandlerContext.l;
                cancellableContinuationImpl.D(handlerContext, Unit.a);
                return;
            case 10:
                ImageDownload imageDownload = (ImageDownload) this.g;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.h;
                try {
                    taskCompletionSource.b(imageDownload.a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.a(e);
                    return;
                }
            case 11:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.g;
                JobParameters jobParameters = (JobParameters) this.h;
                int i5 = JobInfoSchedulerService.f;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 12:
                MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner = (MotoBudsAudioShareBLEScanner) this.g;
                ArrayList arrayList2 = (ArrayList) this.h;
                Iterator it4 = motoBudsAudioShareBLEScanner.h.iterator();
                while (it4.hasNext()) {
                    ((MotoBudsAudioShareBLEScanner.MotoBudsAudioShareBLEScannerInterface) it4.next()).g(arrayList2);
                }
                return;
            case 13:
                ((MotoBudsBLEScanner) this.g).f.remove((MotoBudsBLEScanner.BLEScannerCallback) this.h);
                return;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                ((MotoBudsBLEScanner) this.h).f.add((AddNewDeviceFragment) this.g);
                return;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                z zVar = (z) this.g;
                MotoBudsConnectivityManager motoBudsConnectivityManager = (MotoBudsConnectivityManager) this.h;
                zVar.invoke(motoBudsConnectivityManager.l, motoBudsConnectivityManager.m);
                return;
            case 16:
                MotoBudsConnectivityManager motoBudsConnectivityManager2 = (MotoBudsConnectivityManager) this.g;
                Function1 function1 = (Function1) this.h;
                for (BudConnectionStateListener budConnectionStateListener : motoBudsConnectivityManager2.w) {
                    budConnectionStateListener.getClass();
                    function1.i(budConnectionStateListener);
                }
                return;
            case 17:
                Processor processor = (Processor) this.g;
                WorkGenerationalId workGenerationalId = (WorkGenerationalId) this.h;
                synchronized (processor.k) {
                    try {
                        ArrayList arrayList3 = processor.j;
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj3 = arrayList3.get(i6);
                            i6++;
                            ((ExecutionListener) obj3).b(workGenerationalId, false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                ((ResourcesCompat.FontCallback) this.g).c((Typeface) this.h);
                return;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                ((SidecarWindowBackend.WindowLayoutChangeCallbackWrapper) this.g).c.accept((WindowLayoutInfo) this.h);
                return;
            case 20:
                SoundsFragment soundsFragment = (SoundsFragment) this.g;
                String str3 = (String) this.h;
                String str4 = SoundsFragment.y0;
                soundsFragment.D0(str3);
                soundsFragment.v0();
                return;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                ((TimeLimiter) this.g).b.a((StartStopToken) this.h, 3);
                return;
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                Runnable runnable = (Runnable) this.g;
                TransactionExecutor transactionExecutor = (TransactionExecutor) this.h;
                try {
                    runnable.run();
                    return;
                } finally {
                    transactionExecutor.a();
                }
            default:
                TransparentActivity transparentActivity = (TransparentActivity) this.g;
                EditText editText = (EditText) this.h;
                int i7 = TransparentActivity.d0;
                if (transparentActivity.isFinishing() || transparentActivity.isDestroyed() || !editText.isAttachedToWindow() || !editText.requestFocus()) {
                    return;
                }
                Object systemService = transparentActivity.getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(editText, 1);
                }
                new WindowInsetsControllerCompat(transparentActivity.getWindow(), editText).f();
                return;
        }
    }

    public /* synthetic */ q(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }
}
