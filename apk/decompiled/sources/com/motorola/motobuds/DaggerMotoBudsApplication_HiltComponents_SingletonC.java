package com.motorola.motobuds;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.gson.Gson;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.analytics.AndroidFirmwareAnalyticsDeviceClient;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.dao.AudioShareDao;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.motobuds.adapters.BondedDevicesAdapter;
import com.motorola.motobuds.appfunctions.TwsBudsInterface;
import com.motorola.motobuds.appfunctions.TwsBudsInterfaceImpl;
import com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions;
import com.motorola.motobuds.audioshare.AudioShareCleanupWorker;
import com.motorola.motobuds.audioshare.AudioShareCleanupWorker_AssistedFactory;
import com.motorola.motobuds.audioshare.AudioShareRepository;
import com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner;
import com.motorola.motobuds.cloudcmf.DailyFeatureSyncWorker;
import com.motorola.motobuds.cloudcmf.DailyFeatureSyncWorker_AssistedFactory;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.GestureNodBackgroundWorker;
import com.motorola.motobuds.common.GestureNodBackgroundWorker_AssistedFactory;
import com.motorola.motobuds.common.GlobalDialogEventBus;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.di.AppModule;
import com.motorola.motobuds.di.DatabaseModule;
import com.motorola.motobuds.di.FragmentModule;
import com.motorola.motobuds.dolby.DolbyHeadTrackingReceiver;
import com.motorola.motobuds.dolby.DolbyUtil;
import com.motorola.motobuds.dolby.HeadTrackingStateReceiver;
import com.motorola.motobuds.dolby.MotorolaWidgetReceiver;
import com.motorola.motobuds.dolby.dolbytuningprovider.DolbyTuningController;
import com.motorola.motobuds.event.EQEventBus;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.FeaturesConfigManager;
import com.motorola.motobuds.iotsdk.SCBottomSheetFragment;
import com.motorola.motobuds.leaudio.LeAudioManager;
import com.motorola.motobuds.leaudio.LeaRepairingService;
import com.motorola.motobuds.metrics.BudsStats;
import com.motorola.motobuds.moto.ai.MotoAICheckService;
import com.motorola.motobuds.moto.ai.MotoAiEventController;
import com.motorola.motobuds.moto.ai.MotoAiSdkManager;
import com.motorola.motobuds.moto.ai.MotoAiTriggerWorker;
import com.motorola.motobuds.moto.ai.MotoAiTriggerWorker_AssistedFactory;
import com.motorola.motobuds.moto.ai.QiraOobeManager;
import com.motorola.motobuds.odf.ODFLogger;
import com.motorola.motobuds.odf.ODFManager;
import com.motorola.motobuds.player.AppMediaPlayer;
import com.motorola.motobuds.receivers.BTStateReceiver;
import com.motorola.motobuds.repository.GestureRepositoryImpl;
import com.motorola.motobuds.service.AmbientSoundService;
import com.motorola.motobuds.ui.activity.AboutAppActivity;
import com.motorola.motobuds.ui.activity.AboutSliceActivity;
import com.motorola.motobuds.ui.activity.BluetoothOffActivity;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import com.motorola.motobuds.ui.activity.PairingActivity;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.activity.TutorialActivity;
import com.motorola.motobuds.ui.fragment.AddNewDeviceFragment;
import com.motorola.motobuds.ui.fragment.AmbientSoundFragment;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment;
import com.motorola.motobuds.ui.fragment.CaseRecordingFragment;
import com.motorola.motobuds.ui.fragment.DashboardFragment;
import com.motorola.motobuds.ui.fragment.DevicePairedSetUpFragment;
import com.motorola.motobuds.ui.fragment.DevicesListFragment;
import com.motorola.motobuds.ui.fragment.EqualizerFragment;
import com.motorola.motobuds.ui.fragment.FindMyDeviceFragment;
import com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment;
import com.motorola.motobuds.ui.fragment.GestureControlsFragment;
import com.motorola.motobuds.ui.fragment.GestureFragment;
import com.motorola.motobuds.ui.fragment.GestureSettingsDialog;
import com.motorola.motobuds.ui.fragment.MoreFragment;
import com.motorola.motobuds.ui.fragment.OobOtaFragment;
import com.motorola.motobuds.ui.fragment.PairDevicePageFragment;
import com.motorola.motobuds.ui.fragment.QiraOobeFragment;
import com.motorola.motobuds.ui.fragment.SendBugFragment;
import com.motorola.motobuds.ui.fragment.SetUpFragment;
import com.motorola.motobuds.ui.fragment.SoundsFragment;
import com.motorola.motobuds.ui.fragment.TutorialContainerFragment;
import com.motorola.motobuds.ui.fragment.UpdateDetectionBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.UserAppRatingBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.OwsGestureTutorialFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment;
import com.motorola.motobuds.viewmodel.AboutActivityViewModel;
import com.motorola.motobuds.viewmodel.AddNewDeviceViewModel;
import com.motorola.motobuds.viewmodel.AudioShareViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;
import com.motorola.motobuds.viewmodel.FindMyBudsViewModel;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import com.motorola.motobuds.viewmodel.GestureNodControlsViewModel;
import com.motorola.motobuds.viewmodel.GestureTutorialsViewModel;
import com.motorola.motobuds.viewmodel.HomeActivityViewModel;
import com.motorola.motobuds.viewmodel.SendBugViewModel;
import com.motorola.motobuds.viewmodel.SupportedBudsViewModel;
import com.motorola.motobuds.widget.BudsResizeWidgetProvider;
import com.motorola.motobuds.widget.CLIWidgetViewProvider;
import com.motorola.motobuds.widget.HomeWidgetViewProvider;
import com.motorola.motobuds.widget.WidgetPreviewActivity;
import com.motorola.motobuds.widget.WidgetUpdateHandler;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.RetainedLifecycleImpl;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@DaggerGenerated
public final class DaggerMotoBudsApplication_HiltComponents_SingletonC {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ActivityCBuilder implements MotoBudsApplication_HiltComponents.ActivityC.Builder {
        public final SingletonCImpl a;
        public final ActivityRetainedCImpl b;
        public Activity c;

        public ActivityCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.a = singletonCImpl;
            this.b = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public final ActivityComponentBuilder a(Activity activity) {
            activity.getClass();
            this.c = activity;
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public final ActivityComponent build() {
            Preconditions.a(this.c, Activity.class);
            return new ActivityCImpl(this.a, this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ActivityCImpl extends MotoBudsApplication_HiltComponents.ActivityC {
        public final SingletonCImpl a;
        public final ActivityRetainedCImpl b;
        public final ActivityCImpl c = this;

        public ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.a = singletonCImpl;
            this.b = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.ActivityEntryPoint
        public final DefaultViewModelFactories.InternalFactoryFactory a() {
            ImmutableMap.Builder builderA = ImmutableMap.a();
            Boolean bool = Boolean.TRUE;
            builderA.b("com.motorola.motobuds.viewmodel.AboutActivityViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.AddNewDeviceViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.AudioShareViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.BudsActivityViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.EqualizerViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.FindMyBudsViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.GestureControlsViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.GestureNodControlsViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.GestureTutorialsViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.HomeActivityViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.SendBugViewModel", bool);
            builderA.b("com.motorola.motobuds.viewmodel.SupportedBudsViewModel", bool);
            return new DefaultViewModelFactories.InternalFactoryFactory(new LazyClassKeyMap(builderA.a(true)), new ViewModelCBuilder(this.a, this.b));
        }

        @Override // com.motorola.motobuds.ui.activity.AboutSliceActivity_GeneratedInjector
        public final void b(AboutSliceActivity aboutSliceActivity) {
            aboutSliceActivity.M = this.a.f();
        }

        @Override // com.motorola.motobuds.ui.activity.AboutAppActivity_GeneratedInjector
        public final void c(AboutAppActivity aboutAppActivity) {
            SingletonCImpl singletonCImpl = this.a;
            aboutAppActivity.O = singletonCImpl.f();
            aboutAppActivity.P = (BluetoothUtils) singletonCImpl.i.get();
        }

        @Override // com.motorola.motobuds.widget.WidgetPreviewActivity_GeneratedInjector
        public final void d(WidgetPreviewActivity widgetPreviewActivity) {
            SingletonCImpl singletonCImpl = this.a;
            widgetPreviewActivity.D = (HomeWidgetViewProvider) singletonCImpl.y.get();
            widgetPreviewActivity.E = (BudsFeatureManager) singletonCImpl.f.get();
        }

        @Override // com.motorola.motobuds.ui.activity.TransparentActivity_GeneratedInjector
        public final void e(TransparentActivity transparentActivity) {
            transparentActivity.J = (MotoBudsConnectivityManager) this.a.v.get();
        }

        @Override // com.motorola.motobuds.ui.activity.PairingActivity_GeneratedInjector
        public final void f(PairingActivity pairingActivity) {
            pairingActivity.J = (MotoBudsConnectivityManager) this.a.v.get();
        }

        @Override // com.motorola.motobuds.ui.activity.TutorialActivity_GeneratedInjector
        public final void g(TutorialActivity tutorialActivity) {
            tutorialActivity.J = (MotoBudsConnectivityManager) this.a.v.get();
        }

        @Override // com.motorola.motobuds.ui.activity.LandingPageActivity_GeneratedInjector
        public final void h(LandingPageActivity landingPageActivity) {
            SingletonCImpl singletonCImpl = this.a;
            landingPageActivity.J = (MotoBudsConnectivityManager) singletonCImpl.v.get();
            landingPageActivity.T = singletonCImpl.f();
            landingPageActivity.U = (PermissionUtils) singletonCImpl.E.get();
        }

        @Override // com.motorola.motobuds.ui.activity.BluetoothOffActivity_GeneratedInjector
        public final void i(BluetoothOffActivity bluetoothOffActivity) {
            SingletonCImpl singletonCImpl = this.a;
            bluetoothOffActivity.J = (MotoBudsConnectivityManager) singletonCImpl.v.get();
            singletonCImpl.f();
        }

        @Override // com.motorola.motobuds.ui.activity.HomeActivity_GeneratedInjector
        public final void j(HomeActivity homeActivity) {
            SingletonCImpl singletonCImpl = this.a;
            homeActivity.J = (MotoBudsConnectivityManager) singletonCImpl.v.get();
            homeActivity.T = singletonCImpl.f();
            homeActivity.W = (OkHttpClient) singletonCImpl.D.get();
        }

        @Override // com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity_GeneratedInjector
        public final void k(BudsDetailedInfoActivity budsDetailedInfoActivity) {
            SingletonCImpl singletonCImpl = this.a;
            budsDetailedInfoActivity.J = (MotoBudsConnectivityManager) singletonCImpl.v.get();
            budsDetailedInfoActivity.Z = (ODFLogger) singletonCImpl.A.get();
            budsDetailedInfoActivity.a0 = (ODFManager) singletonCImpl.B.get();
            budsDetailedInfoActivity.b0 = (FirmwareController) this.b.d.get();
            budsDetailedInfoActivity.c0 = singletonCImpl.f();
            budsDetailedInfoActivity.d0 = (BudsFeatureManager) singletonCImpl.f.get();
            budsDetailedInfoActivity.m0 = (QiraOobeManager) singletonCImpl.C.get();
        }

        @Override // dagger.hilt.android.internal.managers.FragmentComponentManager.FragmentComponentBuilderEntryPoint
        public final FragmentComponentBuilder l() {
            return new FragmentCBuilder(this.a, this.b, this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ActivityRetainedCBuilder implements MotoBudsApplication_HiltComponents.ActivityRetainedC.Builder {
        public final SingletonCImpl a;
        public SavedStateHandleHolder b;

        public ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
            this.a = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public final ActivityRetainedComponentBuilder a(SavedStateHandleHolder savedStateHandleHolder) {
            this.b = savedStateHandleHolder;
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public final ActivityRetainedComponent build() {
            Preconditions.a(this.b, SavedStateHandleHolder.class);
            return new ActivityRetainedCImpl(this.a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ActivityRetainedCImpl extends MotoBudsApplication_HiltComponents.ActivityRetainedC {
        public final SingletonCImpl a;
        public final ActivityRetainedCImpl b = this;
        public final Provider c = DoubleCheck.a(new SwitchingProvider(0));
        public final Provider d = DoubleCheck.a(new SwitchingProvider(1));

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class SwitchingProvider<T> implements Provider<T> {
            public final int a;

            public SwitchingProvider(int i) {
                this.a = i;
            }

            @Override // javax.inject.Provider
            public final Object get() {
                int i = this.a;
                if (i == 0) {
                    return new RetainedLifecycleImpl();
                }
                if (i == 1) {
                    return BudsCore.Companion.a().a;
                }
                throw new AssertionError(i);
            }
        }

        public ActivityRetainedCImpl(SingletonCImpl singletonCImpl) {
            this.a = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedLifecycleEntryPoint
        public final ActivityRetainedLifecycle a() {
            return (ActivityRetainedLifecycle) this.c.get();
        }

        @Override // dagger.hilt.android.internal.managers.ActivityComponentManager.ActivityComponentBuilderEntryPoint
        public final ActivityComponentBuilder b() {
            return new ActivityCBuilder(this.a, this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public AppModule a;
        public DatabaseModule b;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class FragmentCBuilder implements MotoBudsApplication_HiltComponents.FragmentC.Builder {
        public final SingletonCImpl a;
        public final ActivityRetainedCImpl b;
        public final ActivityCImpl c;
        public Fragment d;

        public FragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.a = singletonCImpl;
            this.b = activityRetainedCImpl;
            this.c = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public final FragmentComponentBuilder a(Fragment fragment) {
            fragment.getClass();
            this.d = fragment;
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public final FragmentComponent build() {
            Preconditions.a(this.d, Fragment.class);
            return new FragmentCImpl(this.a, this.b, this.c, new FragmentModule(), this.d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class FragmentCImpl extends MotoBudsApplication_HiltComponents.FragmentC {
        public final Fragment a;
        public final SingletonCImpl b;
        public final ActivityRetainedCImpl c;
        public final ActivityCImpl d;

        public FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentModule fragmentModule, Fragment fragment) {
            this.b = singletonCImpl;
            this.c = activityRetainedCImpl;
            this.d = activityCImpl;
            this.a = fragment;
        }

        @Override // com.motorola.motobuds.ui.fragment.OobOtaFragment_GeneratedInjector
        public final void A(OobOtaFragment oobOtaFragment) {
            oobOtaFragment.s0 = this.b.f();
        }

        @Override // com.motorola.motobuds.ui.fragment.GestureFragment_GeneratedInjector
        public final void B(GestureFragment gestureFragment) {
            gestureFragment.u0 = (BudsFeatureManager) this.b.f.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.gesturetutorial.OwsGestureTutorialFragment_GeneratedInjector
        public final void C(OwsGestureTutorialFragment owsGestureTutorialFragment) {
            owsGestureTutorialFragment.t0 = this.b.f();
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.FragmentEntryPoint
        public final DefaultViewModelFactories.InternalFactoryFactory a() {
            return this.d.a();
        }

        @Override // com.motorola.motobuds.ui.fragment.TutorialContainerFragment_GeneratedInjector
        public final void b(TutorialContainerFragment tutorialContainerFragment) {
            tutorialContainerFragment.s0 = this.b.f();
        }

        @Override // com.motorola.motobuds.ui.fragment.GestureControlsFragment_GeneratedInjector
        public final void c(GestureControlsFragment gestureControlsFragment) {
            SingletonCImpl singletonCImpl = this.b;
            gestureControlsFragment.t0 = singletonCImpl.f();
            gestureControlsFragment.u0 = (BudsFeatureManager) singletonCImpl.f.get();
            gestureControlsFragment.v0 = singletonCImpl.q();
        }

        @Override // com.motorola.motobuds.ui.fragment.SendBugFragment_GeneratedInjector
        public final void d(SendBugFragment sendBugFragment) {
            sendBugFragment.w0 = (BluetoothUtils) this.b.i.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.DevicesListFragment_GeneratedInjector
        public final void e(DevicesListFragment devicesListFragment) {
            SingletonCImpl singletonCImpl = this.b;
            devicesListFragment.v0 = singletonCImpl.f();
            MotoBudsPreferencesManager motoBudsPreferencesManagerF = singletonCImpl.f();
            Fragment fragment = this.a;
            fragment.getClass();
            devicesListFragment.w0 = new BondedDevicesAdapter(fragment, motoBudsPreferencesManagerF);
            devicesListFragment.x0 = (BluetoothUtils) singletonCImpl.i.get();
            devicesListFragment.y0 = (MotoBudsConnectivityManager) singletonCImpl.v.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.SoundsFragment_GeneratedInjector
        public final void f(SoundsFragment soundsFragment) {
            SingletonCImpl singletonCImpl = this.b;
            soundsFragment.t0 = (DeviceClientImpl) singletonCImpl.j.get();
            soundsFragment.u0 = singletonCImpl.f();
            soundsFragment.v0 = (DolbyUtil) singletonCImpl.k.get();
            soundsFragment.w0 = (BudsFeatureManager) singletonCImpl.f.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.GestureSettingsDialog_GeneratedInjector
        public final void g(GestureSettingsDialog gestureSettingsDialog) {
            SingletonCImpl singletonCImpl = this.b;
            gestureSettingsDialog.J0 = (BudsFeatureManager) singletonCImpl.f.get();
            gestureSettingsDialog.K0 = singletonCImpl.q();
        }

        @Override // com.motorola.motobuds.ui.fragment.QiraOobeFragment_GeneratedInjector
        public final void h(QiraOobeFragment qiraOobeFragment) {
            SingletonCImpl singletonCImpl = this.b;
            qiraOobeFragment.q0 = singletonCImpl.f();
            qiraOobeFragment.r0 = (QiraOobeManager) singletonCImpl.C.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.DevicePairedSetUpFragment_GeneratedInjector
        public final void i(DevicePairedSetUpFragment devicePairedSetUpFragment) {
            devicePairedSetUpFragment.s0 = this.b.f();
        }

        @Override // com.motorola.motobuds.ui.fragment.SetUpFragment_GeneratedInjector
        public final void j(SetUpFragment setUpFragment) {
            this.b.f();
            setUpFragment.getClass();
        }

        @Override // com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment_GeneratedInjector
        public final void k(TwsGestureTutorialFragment twsGestureTutorialFragment) {
            SingletonCImpl singletonCImpl = this.b;
            twsGestureTutorialFragment.t0 = singletonCImpl.f();
            twsGestureTutorialFragment.u0 = (BudsFeatureManager) singletonCImpl.f.get();
        }

        @Override // com.motorola.motobuds.iotsdk.SCBottomSheetFragment_GeneratedInjector
        public final void l(SCBottomSheetFragment sCBottomSheetFragment) {
            sCBottomSheetFragment.E0 = this.b.f();
        }

        @Override // com.motorola.motobuds.ui.fragment.AudioSharerFragment_GeneratedInjector
        public final void m(AudioSharerFragment audioSharerFragment) {
            audioSharerFragment.t0 = this.b.f();
        }

        @Override // com.motorola.motobuds.ui.fragment.FindMyDeviceFragment_GeneratedInjector
        public final void n(FindMyDeviceFragment findMyDeviceFragment) {
            SingletonCImpl singletonCImpl = this.b;
            findMyDeviceFragment.s0 = singletonCImpl.f();
            findMyDeviceFragment.t0 = (BudsStats) singletonCImpl.l.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment_GeneratedInjector
        public final void o(FirmwareUpdateFragment firmwareUpdateFragment) {
            SingletonCImpl singletonCImpl = this.b;
            firmwareUpdateFragment.w0 = singletonCImpl.f();
            firmwareUpdateFragment.x0 = (BluetoothUtils) singletonCImpl.i.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.MoreFragment_GeneratedInjector
        public final void p(MoreFragment moreFragment) {
            moreFragment.r0 = (BudsFeatureManager) this.b.f.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.UserAppRatingBottomSheetFragment_GeneratedInjector
        public final void q(UserAppRatingBottomSheetFragment userAppRatingBottomSheetFragment) {
            SingletonCImpl singletonCImpl = this.b;
            userAppRatingBottomSheetFragment.F0 = (ODFManager) singletonCImpl.B.get();
            userAppRatingBottomSheetFragment.G0 = (ODFLogger) singletonCImpl.A.get();
            userAppRatingBottomSheetFragment.H0 = singletonCImpl.f();
            userAppRatingBottomSheetFragment.I0 = (BudsStats) singletonCImpl.l.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.AmbientSoundFragment_GeneratedInjector
        public final void r(AmbientSoundFragment ambientSoundFragment) {
            ambientSoundFragment.t0 = this.b.f();
        }

        @Override // com.motorola.motobuds.ui.fragment.DashboardFragment_GeneratedInjector
        public final void s(DashboardFragment dashboardFragment) {
            dashboardFragment.r0 = (BudsFeatureManager) this.b.f.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.EqualizerFragment_GeneratedInjector
        public final void t(EqualizerFragment equalizerFragment) {
            equalizerFragment.v0 = (EQEventBus) this.b.G.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.AddNewDeviceFragment_GeneratedInjector
        public final void u(AddNewDeviceFragment addNewDeviceFragment) {
            SingletonCImpl singletonCImpl = this.b;
            addNewDeviceFragment.z0 = (MotoBudsBLEScanner) singletonCImpl.F.get();
            addNewDeviceFragment.A0 = (BudsStats) singletonCImpl.l.get();
            addNewDeviceFragment.B0 = singletonCImpl.f();
            addNewDeviceFragment.C0 = (BudsFeatureManager) singletonCImpl.f.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.CaseRecordingFragment_GeneratedInjector
        public final void v(CaseRecordingFragment caseRecordingFragment) {
            caseRecordingFragment.getClass();
        }

        @Override // com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment_GeneratedInjector
        public final void w(TutorialBottomSheetFragment tutorialBottomSheetFragment) {
            SingletonCImpl singletonCImpl = this.b;
            tutorialBottomSheetFragment.F0 = (DeviceClientImpl) singletonCImpl.j.get();
            tutorialBottomSheetFragment.G0 = (BudsFeatureManager) singletonCImpl.f.get();
            tutorialBottomSheetFragment.H0 = singletonCImpl.f();
            tutorialBottomSheetFragment.J0 = (BudsStats) singletonCImpl.l.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.PairDevicePageFragment_GeneratedInjector
        public final void x(PairDevicePageFragment pairDevicePageFragment) {
            SingletonCImpl singletonCImpl = this.b;
            pairDevicePageFragment.u0 = (BluetoothUtils) singletonCImpl.i.get();
            pairDevicePageFragment.v0 = (BudsFeatureManager) singletonCImpl.f.get();
        }

        @Override // com.motorola.motobuds.ui.fragment.BudsDetailFragment_GeneratedInjector
        public final void y(BudsDetailFragment budsDetailFragment) {
            SingletonCImpl singletonCImpl = this.b;
            budsDetailFragment.v0 = singletonCImpl.f();
            budsDetailFragment.w0 = (FirmwareController) this.c.d.get();
            budsDetailFragment.x0 = (BudsFeatureManager) singletonCImpl.f.get();
            budsDetailFragment.y0 = singletonCImpl.q();
        }

        @Override // com.motorola.motobuds.ui.fragment.UpdateDetectionBottomSheetFragment_GeneratedInjector
        public final void z(UpdateDetectionBottomSheetFragment updateDetectionBottomSheetFragment) {
            updateDetectionBottomSheetFragment.F0 = this.b.f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ServiceCBuilder implements MotoBudsApplication_HiltComponents.ServiceC.Builder {
        public final SingletonCImpl a;
        public Service b;

        public ServiceCBuilder(SingletonCImpl singletonCImpl) {
            this.a = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public final ServiceComponentBuilder a(Service service) {
            service.getClass();
            this.b = service;
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public final ServiceComponent build() {
            Preconditions.a(this.b, Service.class);
            return new ServiceCImpl(this.a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ServiceCImpl extends MotoBudsApplication_HiltComponents.ServiceC {
        public final SingletonCImpl a;

        public ServiceCImpl(SingletonCImpl singletonCImpl) {
            this.a = singletonCImpl;
        }

        @Override // com.motorola.motobuds.service.AmbientSoundService_GeneratedInjector
        public final void a(AmbientSoundService ambientSoundService) {
            SingletonCImpl singletonCImpl = this.a;
            ambientSoundService.p = singletonCImpl.f();
            ambientSoundService.q = (MotoBudsConnectivityManager) singletonCImpl.v.get();
            ambientSoundService.r = (BudsFeatureManager) singletonCImpl.f.get();
        }

        @Override // com.motorola.motobuds.moto.ai.MotoAICheckService_GeneratedInjector
        public final void b(MotoAICheckService motoAICheckService) {
            SingletonCImpl singletonCImpl = this.a;
            motoAICheckService.i = singletonCImpl.f();
            motoAICheckService.j = (MotoAiSdkManager) singletonCImpl.s.get();
        }

        @Override // com.motorola.motobuds.MotoBudBindCompanionService_GeneratedInjector
        public final void c(MotoBudBindCompanionService motoBudBindCompanionService) {
            SingletonCImpl singletonCImpl = this.a;
            motoBudBindCompanionService.i = (BudsListenManager) singletonCImpl.u.get();
            motoBudBindCompanionService.j = (PermissionUtils) singletonCImpl.E.get();
            motoBudBindCompanionService.k = (BluetoothUtils) singletonCImpl.i.get();
            motoBudBindCompanionService.l = (DeviceClientImpl) singletonCImpl.j.get();
            motoBudBindCompanionService.m = singletonCImpl.f();
            motoBudBindCompanionService.n = (BudsStats) singletonCImpl.l.get();
            motoBudBindCompanionService.o = (BudsFeatureManager) singletonCImpl.f.get();
            motoBudBindCompanionService.p = (AndroidFirmwareAnalyticsDeviceClient) singletonCImpl.M.get();
            motoBudBindCompanionService.s = (MotoBudsConnectivityManager) singletonCImpl.v.get();
            MotoAiEventController motoAiEventController = new MotoAiEventController((BudsFeatureManager) singletonCImpl.f.get());
            motoAiEventController.b = singletonCImpl.f();
            motoAiEventController.c = (DeviceClientImpl) singletonCImpl.j.get();
            motoAiEventController.e = (MotoAiSdkManager) singletonCImpl.s.get();
            motoBudBindCompanionService.t = motoAiEventController;
            motoBudBindCompanionService.u = singletonCImpl.q();
        }

        @Override // com.motorola.motobuds.leaudio.LeaRepairingService_GeneratedInjector
        public final void d(LeaRepairingService leaRepairingService) {
            SingletonCImpl singletonCImpl = this.a;
            leaRepairingService.i = (LeAudioManager) singletonCImpl.H.get();
            leaRepairingService.j = (BluetoothUtils) singletonCImpl.i.get();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SingletonCImpl extends MotoBudsApplication_HiltComponents.SingletonC {
        public final ApplicationContextModule a;
        public final DatabaseModule b;
        public final AppModule c;
        public final SingletonCImpl d = this;
        public final Provider e = DoubleCheck.a(new SwitchingProvider(this, 5));
        public final Provider f = DoubleCheck.a(new SwitchingProvider(this, 4));
        public final Provider g = DoubleCheck.a(new SwitchingProvider(this, 7));
        public final Provider h = DoubleCheck.a(new SwitchingProvider(this, 6));
        public final Provider i = DoubleCheck.a(new SwitchingProvider(this, 3));
        public final Provider j = DoubleCheck.a(new SwitchingProvider(this, 2));
        public final Provider k = DoubleCheck.a(new SwitchingProvider(this, 9));
        public final Provider l = DoubleCheck.a(new SwitchingProvider(this, 8));
        public final Provider m = DoubleCheck.a(new SwitchingProvider(this, 10));
        public final Provider n = DoubleCheck.a(new SwitchingProvider(this, 1));
        public final Provider o = DoubleCheck.a(new SwitchingProvider(this, 0));
        public final Provider p = SingleCheck.a(new SwitchingProvider(this, 11));
        public final Provider q = SingleCheck.a(new SwitchingProvider(this, 12));
        public final Provider r = SingleCheck.a(new SwitchingProvider(this, 13));
        public final Provider s = DoubleCheck.a(new SwitchingProvider(this, 15));
        public final Provider t = SingleCheck.a(new SwitchingProvider(this, 14));
        public final Provider u = DoubleCheck.a(new SwitchingProvider(this, 16));
        public final Provider v = DoubleCheck.a(new SwitchingProvider(this, 17));
        public final Provider w = DoubleCheck.a(new SwitchingProvider(this, 18));
        public final Provider x = DoubleCheck.a(new SwitchingProvider(this, 20));
        public final Provider y = DoubleCheck.a(new SwitchingProvider(this, 21));
        public final Provider z = DoubleCheck.a(new SwitchingProvider(this, 19));
        public final Provider A = DoubleCheck.a(new SwitchingProvider(this, 22));
        public final Provider B = DoubleCheck.a(new SwitchingProvider(this, 23));
        public final Provider C = DoubleCheck.a(new SwitchingProvider(this, 24));
        public final Provider D = DoubleCheck.a(new SwitchingProvider(this, 25));
        public final Provider E = DoubleCheck.a(new SwitchingProvider(this, 26));
        public final Provider F = DoubleCheck.a(new SwitchingProvider(this, 27));
        public final Provider G = DoubleCheck.a(new SwitchingProvider(this, 28));
        public final Provider H = DoubleCheck.a(new SwitchingProvider(this, 29));
        public final Provider I = DoubleCheck.a(new SwitchingProvider(this, 30));
        public final Provider J = DoubleCheck.a(new SwitchingProvider(this, 32));
        public final Provider K = DoubleCheck.a(new SwitchingProvider(this, 31));
        public final Provider L = DoubleCheck.a(new SwitchingProvider(this, 33));
        public final Provider M = DoubleCheck.a(new SwitchingProvider(this, 34));

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class SwitchingProvider<T> implements Provider<T> {
            public final SingletonCImpl a;
            public final int b;

            /* JADX INFO: renamed from: com.motorola.motobuds.DaggerMotoBudsApplication_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            class AnonymousClass1 implements AudioShareCleanupWorker_AssistedFactory {
                @Override // androidx.hilt.work.WorkerAssistedFactory
                public final ListenableWorker a(Context context, WorkerParameters workerParameters) {
                    return new AudioShareCleanupWorker(context, workerParameters);
                }
            }

            public SwitchingProvider(SingletonCImpl singletonCImpl, int i) {
                this.a = singletonCImpl;
                this.b = i;
            }

            @Override // javax.inject.Provider
            public final Object get() {
                SingletonCImpl singletonCImpl = this.a;
                int i = this.b;
                switch (i) {
                    case 0:
                        return new DeviceStateAppFunctions(singletonCImpl.a.a, (TwsBudsInterface) singletonCImpl.n.get());
                    case 1:
                        return new TwsBudsInterfaceImpl((DeviceClientImpl) singletonCImpl.j.get(), (BluetoothUtils) singletonCImpl.i.get(), (BudsStats) singletonCImpl.l.get(), singletonCImpl.f(), (BudsFeatureManager) singletonCImpl.f.get(), (BudsCore) singletonCImpl.g.get(), (CoroutineScope) singletonCImpl.m.get(), singletonCImpl.a.a);
                    case 2:
                        DeviceClientImpl deviceClientImpl = new DeviceClientImpl(singletonCImpl.a.a);
                        deviceClientImpl.b = (BluetoothUtils) singletonCImpl.i.get();
                        deviceClientImpl.c = (BudsDatabaseManager) singletonCImpl.h.get();
                        deviceClientImpl.d = singletonCImpl.f();
                        deviceClientImpl.e = (FeaturesConfigManager) singletonCImpl.e.get();
                        return deviceClientImpl;
                    case 3:
                        BluetoothUtils bluetoothUtils = new BluetoothUtils(singletonCImpl.a.a);
                        bluetoothUtils.b = (BudsFeatureManager) singletonCImpl.f.get();
                        bluetoothUtils.f = (BudsDatabaseManager) singletonCImpl.h.get();
                        return bluetoothUtils;
                    case 4:
                        return new BudsFeatureManager(singletonCImpl.a.a, (FeaturesConfigManager) singletonCImpl.e.get());
                    case 5:
                        return new FeaturesConfigManager(singletonCImpl.a.a);
                    case 6:
                        DatabaseModule databaseModule = singletonCImpl.b;
                        BudsCore budsCore = (BudsCore) singletonCImpl.g.get();
                        databaseModule.getClass();
                        budsCore.getClass();
                        return budsCore.e;
                    case 7:
                        DatabaseModule databaseModule2 = singletonCImpl.b;
                        Context context = singletonCImpl.a.a;
                        databaseModule2.getClass();
                        try {
                            return BudsCore.Companion.a();
                        } catch (Exception unused) {
                            String absolutePath = context.getCacheDir().getAbsolutePath();
                            absolutePath.getClass();
                            return BudsCore.Companion.b(context, absolutePath);
                        }
                    case 8:
                        BudsStats budsStats = new BudsStats(singletonCImpl.a.a, (BudsFeatureManager) singletonCImpl.f.get());
                        budsStats.c = (BudsDatabaseManager) singletonCImpl.h.get();
                        budsStats.d = (DeviceClientImpl) singletonCImpl.j.get();
                        budsStats.e = singletonCImpl.f();
                        budsStats.f = (DolbyUtil) singletonCImpl.k.get();
                        return budsStats;
                    case 9:
                        Context context2 = singletonCImpl.a.a;
                        DolbyUtil dolbyUtil = new DolbyUtil();
                        dolbyUtil.a = (DeviceClientImpl) singletonCImpl.j.get();
                        return dolbyUtil;
                    case 10:
                        DefaultScheduler defaultScheduler = Dispatchers.a;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
                        Preconditions.b(defaultIoScheduler);
                        return CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c((JobSupport) SupervisorKt.b(), defaultIoScheduler));
                    case 11:
                        return new AnonymousClass1();
                    case 12:
                        return new DailyFeatureSyncWorker_AssistedFactory() { // from class: com.motorola.motobuds.DaggerMotoBudsApplication_HiltComponents_SingletonC.SingletonCImpl.SwitchingProvider.2
                            @Override // androidx.hilt.work.WorkerAssistedFactory
                            public final ListenableWorker a(Context context3, WorkerParameters workerParameters) {
                                return new DailyFeatureSyncWorker(context3, workerParameters, (BudsFeatureManager) SwitchingProvider.this.a.f.get());
                            }
                        };
                    case 13:
                        return new GestureNodBackgroundWorker_AssistedFactory() { // from class: com.motorola.motobuds.DaggerMotoBudsApplication_HiltComponents_SingletonC.SingletonCImpl.SwitchingProvider.3
                            @Override // androidx.hilt.work.WorkerAssistedFactory
                            public final ListenableWorker a(Context context3, WorkerParameters workerParameters) {
                                SingletonCImpl singletonCImpl2 = SwitchingProvider.this.a;
                                return new GestureNodBackgroundWorker(context3, workerParameters, (DeviceClientImpl) singletonCImpl2.j.get(), (BudsDatabaseManager) singletonCImpl2.h.get());
                            }
                        };
                    case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                        return new MotoAiTriggerWorker_AssistedFactory() { // from class: com.motorola.motobuds.DaggerMotoBudsApplication_HiltComponents_SingletonC.SingletonCImpl.SwitchingProvider.4
                            @Override // androidx.hilt.work.WorkerAssistedFactory
                            public final ListenableWorker a(Context context3, WorkerParameters workerParameters) {
                                SingletonCImpl singletonCImpl2 = SwitchingProvider.this.a;
                                return new MotoAiTriggerWorker(context3, workerParameters, (MotoAiSdkManager) singletonCImpl2.s.get(), singletonCImpl2.f());
                            }
                        };
                    case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                        MotoAiSdkManager motoAiSdkManager = new MotoAiSdkManager(singletonCImpl.a.a);
                        motoAiSdkManager.c = singletonCImpl.f();
                        return motoAiSdkManager;
                    case 16:
                        Context context3 = singletonCImpl.a.a;
                        BudsListenManager budsListenManager = new BudsListenManager();
                        budsListenManager.a = (DeviceClientImpl) singletonCImpl.j.get();
                        budsListenManager.b = singletonCImpl.f();
                        budsListenManager.c = (BudsDatabaseManager) singletonCImpl.h.get();
                        budsListenManager.d = (BluetoothUtils) singletonCImpl.i.get();
                        return budsListenManager;
                    case 17:
                        MotoBudsConnectivityManager motoBudsConnectivityManager = new MotoBudsConnectivityManager(singletonCImpl.a.a);
                        motoBudsConnectivityManager.b = (BudsDatabaseManager) singletonCImpl.h.get();
                        motoBudsConnectivityManager.c = singletonCImpl.f();
                        motoBudsConnectivityManager.d = (BluetoothUtils) singletonCImpl.i.get();
                        motoBudsConnectivityManager.e = (DeviceClientImpl) singletonCImpl.j.get();
                        motoBudsConnectivityManager.f = (BudsListenManager) singletonCImpl.u.get();
                        motoBudsConnectivityManager.g = (BudsFeatureManager) singletonCImpl.f.get();
                        return motoBudsConnectivityManager;
                    case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                        DolbyTuningController dolbyTuningController = new DolbyTuningController(singletonCImpl.a.a);
                        dolbyTuningController.b = singletonCImpl.f();
                        return dolbyTuningController;
                    case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                        WidgetUpdateHandler widgetUpdateHandler = new WidgetUpdateHandler(singletonCImpl.a.a);
                        widgetUpdateHandler.d = (CLIWidgetViewProvider) singletonCImpl.x.get();
                        widgetUpdateHandler.e = (HomeWidgetViewProvider) singletonCImpl.y.get();
                        widgetUpdateHandler.f = (DeviceClientImpl) singletonCImpl.j.get();
                        widgetUpdateHandler.g = (BluetoothUtils) singletonCImpl.i.get();
                        widgetUpdateHandler.h = singletonCImpl.f();
                        widgetUpdateHandler.i = (BudsStats) singletonCImpl.l.get();
                        widgetUpdateHandler.j = (BudsDatabaseManager) singletonCImpl.h.get();
                        widgetUpdateHandler.k = (MotoBudsConnectivityManager) singletonCImpl.v.get();
                        return widgetUpdateHandler;
                    case 20:
                        AppModule appModule = singletonCImpl.c;
                        Context context4 = singletonCImpl.a.a;
                        appModule.getClass();
                        CLIWidgetViewProvider cLIWidgetViewProvider = new CLIWidgetViewProvider(context4);
                        cLIWidgetViewProvider.b = singletonCImpl.f();
                        cLIWidgetViewProvider.c = (BudsDatabaseManager) singletonCImpl.h.get();
                        cLIWidgetViewProvider.d = (BluetoothUtils) singletonCImpl.i.get();
                        return cLIWidgetViewProvider;
                    case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                        AppModule appModule2 = singletonCImpl.c;
                        Context context5 = singletonCImpl.a.a;
                        appModule2.getClass();
                        HomeWidgetViewProvider homeWidgetViewProvider = new HomeWidgetViewProvider(context5);
                        homeWidgetViewProvider.b = singletonCImpl.f();
                        homeWidgetViewProvider.c = (BudsDatabaseManager) singletonCImpl.h.get();
                        homeWidgetViewProvider.d = (BluetoothUtils) singletonCImpl.i.get();
                        return homeWidgetViewProvider;
                    case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                        return new ODFLogger(singletonCImpl.a.a);
                    case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                        return new ODFManager(singletonCImpl.a.a);
                    case 24:
                        return new QiraOobeManager(singletonCImpl.a.a, singletonCImpl.f());
                    case 25:
                        singletonCImpl.c.getClass();
                        return new OkHttpClient(new OkHttpClient.Builder());
                    case 26:
                        AppModule appModule3 = singletonCImpl.c;
                        Context context6 = singletonCImpl.a.a;
                        appModule3.getClass();
                        return new PermissionUtils(context6);
                    case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                        return new MotoBudsBLEScanner(singletonCImpl.a.a, (BudsFeatureManager) singletonCImpl.f.get());
                    case 28:
                        singletonCImpl.c.getClass();
                        return new EQEventBus();
                    case 29:
                        Context context7 = singletonCImpl.a.a;
                        return new LeAudioManager();
                    case 30:
                        MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner = new MotoBudsAudioShareBLEScanner(singletonCImpl.a.a, (BudsFeatureManager) singletonCImpl.f.get());
                        motoBudsAudioShareBLEScanner.c = (BluetoothUtils) singletonCImpl.i.get();
                        return motoBudsAudioShareBLEScanner;
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        AudioShareDao audioShareDao = (AudioShareDao) singletonCImpl.J.get();
                        audioShareDao.getClass();
                        return new AudioShareRepository(audioShareDao);
                    case 32:
                        DatabaseModule databaseModule3 = singletonCImpl.b;
                        BudsCore budsCore2 = (BudsCore) singletonCImpl.g.get();
                        databaseModule3.getClass();
                        budsCore2.getClass();
                        AudioShareDao audioShareDaoY = budsCore2.g.y();
                        Preconditions.b(audioShareDaoY);
                        return audioShareDaoY;
                    case 33:
                        return new GlobalDialogEventBus();
                    case 34:
                        AppModule appModule4 = singletonCImpl.c;
                        Context context8 = singletonCImpl.a.a;
                        appModule4.getClass();
                        return new AndroidFirmwareAnalyticsDeviceClient(context8);
                    default:
                        throw new AssertionError(i);
                }
            }
        }

        public SingletonCImpl(AppModule appModule, ApplicationContextModule applicationContextModule, DatabaseModule databaseModule) {
            this.a = applicationContextModule;
            this.b = databaseModule;
            this.c = appModule;
        }

        @Override // com.motorola.motobuds.di.Bug2GoProviderModule, com.motorola.motobuds.dolby.dolbytuningprovider.DolbyContentProvider.DolbyProviderEntryPoint
        public final BudsFeatureManager a() {
            return (BudsFeatureManager) this.f.get();
        }

        @Override // dagger.hilt.android.internal.managers.ServiceComponentManager.ServiceComponentBuilderEntryPoint
        public final ServiceComponentBuilder b() {
            return new ServiceCBuilder(this.d);
        }

        @Override // com.motorola.motobuds.receivers.BTStateReceiver_GeneratedInjector
        public final void c(BTStateReceiver bTStateReceiver) {
            bTStateReceiver.c = (BluetoothUtils) this.i.get();
            bTStateReceiver.d = (DolbyTuningController) this.w.get();
            bTStateReceiver.e = (MotoBudsConnectivityManager) this.v.get();
            bTStateReceiver.f = f();
        }

        @Override // com.motorola.motobuds.dolby.MotorolaWidgetReceiver_GeneratedInjector
        public final void d(MotorolaWidgetReceiver motorolaWidgetReceiver) {
            motorolaWidgetReceiver.c = (DeviceClientImpl) this.j.get();
            motorolaWidgetReceiver.d = (BluetoothUtils) this.i.get();
            f();
            motorolaWidgetReceiver.e = (DolbyUtil) this.k.get();
            motorolaWidgetReceiver.f = (MotoBudsConnectivityManager) this.v.get();
        }

        @Override // com.motorola.motobuds.dolby.HeadTrackingStateReceiver_GeneratedInjector
        public final void e(HeadTrackingStateReceiver headTrackingStateReceiver) {
            headTrackingStateReceiver.c = (DeviceClientImpl) this.j.get();
            headTrackingStateReceiver.d = (BluetoothUtils) this.i.get();
            f();
            headTrackingStateReceiver.e = (DolbyUtil) this.k.get();
            headTrackingStateReceiver.f = (MotoBudsConnectivityManager) this.v.get();
        }

        @Override // com.motorola.motobuds.di.Bug2GoProviderModule
        public final MotoBudsPreferencesManager f() {
            ApplicationContextModule applicationContextModule = this.a;
            MotoBudsPreferencesManager motoBudsPreferencesManager = new MotoBudsPreferencesManager(applicationContextModule.a);
            Context context = applicationContextModule.a;
            this.c.getClass();
            SharedPreferences sharedPreferences = context.getSharedPreferences("settings_pref", 0);
            sharedPreferences.getClass();
            motoBudsPreferencesManager.b = sharedPreferences;
            return motoBudsPreferencesManager;
        }

        @Override // com.motorola.motobuds.di.Bug2GoProviderModule
        public final BudsDatabaseManager g() {
            return (BudsDatabaseManager) this.h.get();
        }

        @Override // com.motorola.motobuds.provider.MotoBudsProviderEntryPoint
        public final BudsFeatureManager h() {
            return (BudsFeatureManager) this.f.get();
        }

        @Override // com.motorola.motobuds.provider.MotoBudsProviderEntryPoint
        public final DeviceClientImpl i() {
            return (DeviceClientImpl) this.j.get();
        }

        @Override // com.motorola.motobuds.di.Bug2GoProviderModule
        public final DeviceClientImpl j() {
            return (DeviceClientImpl) this.j.get();
        }

        @Override // com.motorola.motobuds.dolby.DolbyHeadTrackingReceiver_GeneratedInjector
        public final void k(DolbyHeadTrackingReceiver dolbyHeadTrackingReceiver) {
            dolbyHeadTrackingReceiver.c = (DeviceClientImpl) this.j.get();
            dolbyHeadTrackingReceiver.d = (BluetoothUtils) this.i.get();
            f();
            dolbyHeadTrackingReceiver.e = (DolbyUtil) this.k.get();
            dolbyHeadTrackingReceiver.f = (MotoBudsConnectivityManager) this.v.get();
        }

        @Override // com.motorola.motobuds.widget.BudsResizeWidgetProvider_GeneratedInjector
        public final void l(BudsResizeWidgetProvider budsResizeWidgetProvider) {
            budsResizeWidgetProvider.getClass();
            budsResizeWidgetProvider.c = (WidgetUpdateHandler) this.z.get();
            f();
        }

        @Override // com.motorola.motobuds.provider.MotoBudsProviderEntryPoint
        public final BluetoothUtils m() {
            return (BluetoothUtils) this.i.get();
        }

        @Override // com.motorola.motobuds.MotoBudsApplication_GeneratedInjector
        public final void n(MotoBudsApplication motoBudsApplication) {
            motoBudsApplication.h = (DeviceStateAppFunctions) this.o.get();
            motoBudsApplication.i = new HiltWorkerFactory(ImmutableMap.l(this.p, this.q, this.r, this.t));
            motoBudsApplication.j = (BudsFeatureManager) this.f.get();
            motoBudsApplication.k = f();
        }

        @Override // dagger.hilt.android.flags.FragmentGetContextFix.FragmentGetContextFixEntryPoint
        public final Set o() {
            return ImmutableSet.r();
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedComponentBuilderEntryPoint
        public final ActivityRetainedComponentBuilder p() {
            return new ActivityRetainedCBuilder(this.d);
        }

        public final GestureRepositoryImpl q() {
            return new GestureRepositoryImpl(this.a.a, (DeviceClientImpl) this.j.get(), f(), (BudsFeatureManager) this.f.get());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ViewCBuilder implements MotoBudsApplication_HiltComponents.ViewC.Builder {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ViewCImpl extends MotoBudsApplication_HiltComponents.ViewC {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ViewModelCBuilder implements MotoBudsApplication_HiltComponents.ViewModelC.Builder {
        public final SingletonCImpl a;
        public final ActivityRetainedCImpl b;
        public SavedStateHandle c;
        public RetainedLifecycleImpl d;

        public ViewModelCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.a = singletonCImpl;
            this.b = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public final ViewModelComponentBuilder a(RetainedLifecycleImpl retainedLifecycleImpl) {
            this.d = retainedLifecycleImpl;
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public final ViewModelComponentBuilder b(SavedStateHandle savedStateHandle) {
            this.c = savedStateHandle;
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public final ViewModelComponent build() {
            Preconditions.a(this.c, SavedStateHandle.class);
            Preconditions.a(this.d, ViewModelLifecycle.class);
            return new ViewModelCImpl(this.a, this.b, this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ViewModelCImpl extends MotoBudsApplication_HiltComponents.ViewModelC {
        public final SavedStateHandle a;
        public final SingletonCImpl b;
        public final ActivityRetainedCImpl c;
        public final Provider d;
        public final Provider e;
        public final Provider f;
        public final Provider g;
        public final Provider h;
        public final Provider i;
        public final Provider j;
        public final Provider k;
        public final Provider l;
        public final Provider m;
        public final Provider n;
        public final Provider o;
        public final Provider p;
        public final Provider q;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class SwitchingProvider<T> implements Provider<T> {
            public final SingletonCImpl a;
            public final ActivityRetainedCImpl b;
            public final ViewModelCImpl c;
            public final int d;

            public SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ViewModelCImpl viewModelCImpl, int i) {
                this.a = singletonCImpl;
                this.b = activityRetainedCImpl;
                this.c = viewModelCImpl;
                this.d = i;
            }

            @Override // javax.inject.Provider
            public final Object get() {
                ViewModelCImpl viewModelCImpl = this.c;
                SingletonCImpl singletonCImpl = this.a;
                int i = this.d;
                switch (i) {
                    case 0:
                        BudsDatabaseManager budsDatabaseManager = (BudsDatabaseManager) singletonCImpl.h.get();
                        budsDatabaseManager.getClass();
                        AboutActivityViewModel aboutActivityViewModel = new AboutActivityViewModel();
                        aboutActivityViewModel.g = budsDatabaseManager;
                        aboutActivityViewModel.h = new MutableLiveData();
                        aboutActivityViewModel.i = new MutableLiveData();
                        aboutActivityViewModel.j = new MutableLiveData();
                        aboutActivityViewModel.k = new Gson();
                        return aboutActivityViewModel;
                    case 1:
                        return new AddNewDeviceViewModel(viewModelCImpl.a);
                    case 2:
                        AudioShareViewModel audioShareViewModel = new AudioShareViewModel(singletonCImpl.a.a, (MotoBudsAudioShareBLEScanner) singletonCImpl.I.get(), (AudioShareRepository) singletonCImpl.K.get());
                        SingletonCImpl singletonCImpl2 = viewModelCImpl.b;
                        audioShareViewModel.x = (BluetoothUtils) singletonCImpl2.i.get();
                        audioShareViewModel.y = (BudsStats) singletonCImpl2.l.get();
                        return audioShareViewModel;
                    case 3:
                        return new BudsActivityViewModel((GlobalDialogEventBus) singletonCImpl.L.get());
                    case 4:
                        BudsDetailedInfoViewModel budsDetailedInfoViewModel = new BudsDetailedInfoViewModel(singletonCImpl.a.a, (EQEventBus) singletonCImpl.G.get(), singletonCImpl.q(), (BudsFeatureManager) singletonCImpl.f.get());
                        SingletonCImpl singletonCImpl3 = viewModelCImpl.b;
                        budsDetailedInfoViewModel.l = (BudsDatabaseManager) singletonCImpl3.h.get();
                        budsDetailedInfoViewModel.m = singletonCImpl3.f();
                        budsDetailedInfoViewModel.n = (DeviceClientImpl) singletonCImpl3.j.get();
                        budsDetailedInfoViewModel.o = (BluetoothUtils) singletonCImpl3.i.get();
                        budsDetailedInfoViewModel.p = (ODFManager) singletonCImpl3.B.get();
                        budsDetailedInfoViewModel.q = (BudsListenManager) singletonCImpl3.u.get();
                        budsDetailedInfoViewModel.r = (BudsStats) singletonCImpl3.l.get();
                        budsDetailedInfoViewModel.s = (MotoBudsConnectivityManager) singletonCImpl3.v.get();
                        budsDetailedInfoViewModel.t = (FirmwareController) viewModelCImpl.c.d.get();
                        return budsDetailedInfoViewModel;
                    case 5:
                        EqualizerViewModel equalizerViewModel = new EqualizerViewModel((BudsDatabaseManager) singletonCImpl.h.get());
                        SingletonCImpl singletonCImpl4 = viewModelCImpl.b;
                        equalizerViewModel.i = (DeviceClientImpl) singletonCImpl4.j.get();
                        equalizerViewModel.j = singletonCImpl4.f();
                        return equalizerViewModel;
                    case 6:
                        FindMyBudsViewModel findMyBudsViewModel = new FindMyBudsViewModel();
                        SingletonCImpl singletonCImpl5 = viewModelCImpl.b;
                        findMyBudsViewModel.g = (DeviceClientImpl) singletonCImpl5.j.get();
                        findMyBudsViewModel.h = (BudsStats) singletonCImpl5.l.get();
                        return findMyBudsViewModel;
                    case 7:
                        FirmwareUpdateViewModel firmwareUpdateViewModel = new FirmwareUpdateViewModel((FirmwareController) this.b.d.get());
                        firmwareUpdateViewModel.h = (BudsDatabaseManager) viewModelCImpl.b.h.get();
                        return firmwareUpdateViewModel;
                    case 8:
                        GestureControlsViewModel gestureControlsViewModel = new GestureControlsViewModel(singletonCImpl.q(), (BudsStats) singletonCImpl.l.get(), (BudsFeatureManager) singletonCImpl.f.get());
                        gestureControlsViewModel.w = (BudsDatabaseManager) viewModelCImpl.b.h.get();
                        return gestureControlsViewModel;
                    case 9:
                        AppModule appModule = singletonCImpl.c;
                        Context context = singletonCImpl.a.a;
                        appModule.getClass();
                        GestureNodControlsViewModel gestureNodControlsViewModel = new GestureNodControlsViewModel(context, (DeviceClientImpl) singletonCImpl.j.get(), (BudsDatabaseManager) singletonCImpl.h.get());
                        return gestureNodControlsViewModel;
                    case 10:
                        SingletonCImpl singletonCImpl6 = viewModelCImpl.b;
                        Context context2 = singletonCImpl6.a.a;
                        CoroutineScope coroutineScope = (CoroutineScope) singletonCImpl6.m.get();
                        DefaultScheduler defaultScheduler = Dispatchers.a;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
                        Preconditions.b(defaultIoScheduler);
                        GestureTutorialsViewModel gestureTutorialsViewModel = new GestureTutorialsViewModel(new AppMediaPlayer(context2, coroutineScope, defaultIoScheduler), (BudsFeatureManager) singletonCImpl.f.get());
                        gestureTutorialsViewModel.i = (DeviceClientImpl) viewModelCImpl.b.j.get();
                        return gestureTutorialsViewModel;
                    case 11:
                        HomeActivityViewModel homeActivityViewModel = new HomeActivityViewModel();
                        homeActivityViewModel.g = (BudsDatabaseManager) viewModelCImpl.b.h.get();
                        return homeActivityViewModel;
                    case 12:
                        SendBugViewModel sendBugViewModel = new SendBugViewModel();
                        SingletonCImpl singletonCImpl7 = viewModelCImpl.b;
                        sendBugViewModel.g = (DeviceClientImpl) singletonCImpl7.j.get();
                        sendBugViewModel.h = (BudsDatabaseManager) singletonCImpl7.h.get();
                        return sendBugViewModel;
                    case 13:
                        return new SupportedBudsViewModel((BudsFeatureManager) singletonCImpl.f.get());
                    default:
                        throw new AssertionError(i);
                }
            }
        }

        public ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandle) {
            this.b = singletonCImpl;
            this.c = activityRetainedCImpl;
            this.a = savedStateHandle;
            this.d = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 0);
            this.e = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 1);
            this.f = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 2);
            this.g = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 3);
            this.h = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 4);
            this.i = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 5);
            this.j = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 6);
            this.k = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 7);
            this.l = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 8);
            this.m = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 9);
            this.n = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 10);
            this.o = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 11);
            this.p = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 12);
            this.q = new SwitchingProvider(singletonCImpl, activityRetainedCImpl, this, 13);
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        public final LazyClassKeyMap a() {
            ImmutableMap.Builder builderA = ImmutableMap.a();
            builderA.b("com.motorola.motobuds.viewmodel.AboutActivityViewModel", this.d);
            builderA.b("com.motorola.motobuds.viewmodel.AddNewDeviceViewModel", this.e);
            builderA.b("com.motorola.motobuds.viewmodel.AudioShareViewModel", this.f);
            builderA.b("com.motorola.motobuds.viewmodel.BudsActivityViewModel", this.g);
            builderA.b("com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel", this.h);
            builderA.b("com.motorola.motobuds.viewmodel.EqualizerViewModel", this.i);
            builderA.b("com.motorola.motobuds.viewmodel.FindMyBudsViewModel", this.j);
            builderA.b("com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel", this.k);
            builderA.b("com.motorola.motobuds.viewmodel.GestureControlsViewModel", this.l);
            builderA.b("com.motorola.motobuds.viewmodel.GestureNodControlsViewModel", this.m);
            builderA.b("com.motorola.motobuds.viewmodel.GestureTutorialsViewModel", this.n);
            builderA.b("com.motorola.motobuds.viewmodel.HomeActivityViewModel", this.o);
            builderA.b("com.motorola.motobuds.viewmodel.SendBugViewModel", this.p);
            builderA.b("com.motorola.motobuds.viewmodel.SupportedBudsViewModel", this.q);
            return new LazyClassKeyMap(builderA.a(true));
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        public final Map b() {
            return ImmutableMap.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ViewWithFragmentCBuilder implements MotoBudsApplication_HiltComponents.ViewWithFragmentC.Builder {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ViewWithFragmentCImpl extends MotoBudsApplication_HiltComponents.ViewWithFragmentC {
    }
}
