package com.motorola.motobuds;

import com.motorola.motobuds.di.Bug2GoProviderModule;
import com.motorola.motobuds.dolby.DolbyHeadTrackingReceiver_GeneratedInjector;
import com.motorola.motobuds.dolby.HeadTrackingStateReceiver_GeneratedInjector;
import com.motorola.motobuds.dolby.MotorolaWidgetReceiver_GeneratedInjector;
import com.motorola.motobuds.dolby.dolbytuningprovider.DolbyContentProvider;
import com.motorola.motobuds.iotsdk.SCBottomSheetFragment_GeneratedInjector;
import com.motorola.motobuds.leaudio.LeaRepairingService_GeneratedInjector;
import com.motorola.motobuds.metrics.MetricsJobService_GeneratedInjector;
import com.motorola.motobuds.moto.ai.MotoAICheckService_GeneratedInjector;
import com.motorola.motobuds.provider.MotoBudsProviderEntryPoint;
import com.motorola.motobuds.receivers.BTStateReceiver_GeneratedInjector;
import com.motorola.motobuds.receivers.PackageReplacedReceiver_GeneratedInjector;
import com.motorola.motobuds.receivers.SliceBroadcastReceiver_GeneratedInjector;
import com.motorola.motobuds.service.AmbientSoundService_GeneratedInjector;
import com.motorola.motobuds.ui.activity.AboutAppActivity_GeneratedInjector;
import com.motorola.motobuds.ui.activity.AboutSliceActivity_GeneratedInjector;
import com.motorola.motobuds.ui.activity.BluetoothOffActivity_GeneratedInjector;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity_GeneratedInjector;
import com.motorola.motobuds.ui.activity.HomeActivity_GeneratedInjector;
import com.motorola.motobuds.ui.activity.LandingPageActivity_GeneratedInjector;
import com.motorola.motobuds.ui.activity.PairingActivity_GeneratedInjector;
import com.motorola.motobuds.ui.activity.TransparentActivity_GeneratedInjector;
import com.motorola.motobuds.ui.activity.TutorialActivity_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.AddNewDeviceFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.AmbientSoundFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.CaseRecordingFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.DangerDetectionFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.DashboardFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.DevicePairedSetUpFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.DevicesListFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.EqualizerFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.FindMyBudsFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.FindMyDeviceFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.FitTestFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.ForceOtaFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.GestureControlsFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.GestureFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.GestureNodBottomSheetFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.GestureNodFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.GestureSettingsDialog_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.MoreFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.OobOtaFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.PairDevicePageFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.QiraOobeFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.SendBugFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.SetUpFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.SoundsFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.SupportedBudsFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.TutorialContainerFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.UpdateDetectionBottomSheetFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.UserAppRatingBottomSheetFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.gesturetutorial.OwsGestureTutorialFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment_GeneratedInjector;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment_GeneratedInjector;
import com.motorola.motobuds.widget.BudsResizeWidgetProvider_GeneratedInjector;
import com.motorola.motobuds.widget.WidgetPreviewActivity_GeneratedInjector;
import dagger.Component;
import dagger.Module;
import dagger.Subcomponent;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.components.ViewComponent;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.components.ViewWithFragmentComponent;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.android.scopes.ActivityRetainedScoped;
import dagger.hilt.android.scopes.ActivityScoped;
import dagger.hilt.android.scopes.FragmentScoped;
import dagger.hilt.android.scopes.ServiceScoped;
import dagger.hilt.android.scopes.ViewModelScoped;
import dagger.hilt.android.scopes.ViewScoped;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedComponent;
import dagger.hilt.migration.DisableInstallInCheck;
import jakarta.inject.Singleton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class MotoBudsApplication_HiltComponents {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ActivityScoped
    @Subcomponent
    public static abstract class ActivityC implements AboutAppActivity_GeneratedInjector, AboutSliceActivity_GeneratedInjector, BluetoothOffActivity_GeneratedInjector, BudsDetailedInfoActivity_GeneratedInjector, HomeActivity_GeneratedInjector, LandingPageActivity_GeneratedInjector, PairingActivity_GeneratedInjector, TransparentActivity_GeneratedInjector, TutorialActivity_GeneratedInjector, WidgetPreviewActivity_GeneratedInjector, ActivityComponent, DefaultViewModelFactories.ActivityEntryPoint, HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint, FragmentComponentManager.FragmentComponentBuilderEntryPoint, ViewComponentManager.ViewComponentBuilderEntryPoint, GeneratedComponent {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Subcomponent.Builder
        public interface Builder extends ActivityComponentBuilder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @DisableInstallInCheck
    @Module
    public interface ActivityCBuilderModule {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ActivityRetainedScoped
    @Subcomponent
    public static abstract class ActivityRetainedC implements ActivityRetainedComponent, ActivityComponentManager.ActivityComponentBuilderEntryPoint, HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint, GeneratedComponent {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Subcomponent.Builder
        public interface Builder extends ActivityRetainedComponentBuilder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @DisableInstallInCheck
    @Module
    public interface ActivityRetainedCBuilderModule {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @FragmentScoped
    @Subcomponent
    public static abstract class FragmentC implements SCBottomSheetFragment_GeneratedInjector, AddNewDeviceFragment_GeneratedInjector, AmbientSoundFragment_GeneratedInjector, AudioSharerFragment_GeneratedInjector, BudsDetailFragment_GeneratedInjector, CaseRecordingFragment_GeneratedInjector, DangerDetectionFragment_GeneratedInjector, DashboardFragment_GeneratedInjector, DevicePairedSetUpFragment_GeneratedInjector, DevicesListFragment_GeneratedInjector, EqualizerFragment_GeneratedInjector, FindMyBudsFragment_GeneratedInjector, FindMyDeviceFragment_GeneratedInjector, FirmwareUpdateFragment_GeneratedInjector, FitTestFragment_GeneratedInjector, ForceOtaFragment_GeneratedInjector, GestureControlsFragment_GeneratedInjector, GestureFragment_GeneratedInjector, GestureNodBottomSheetFragment_GeneratedInjector, GestureNodFragment_GeneratedInjector, GestureSettingsDialog_GeneratedInjector, MoreFragment_GeneratedInjector, OobOtaFragment_GeneratedInjector, PairDevicePageFragment_GeneratedInjector, QiraOobeFragment_GeneratedInjector, SendBugFragment_GeneratedInjector, SetUpFragment_GeneratedInjector, SoundsFragment_GeneratedInjector, SupportedBudsBottomSheetFragment_GeneratedInjector, SupportedBudsFragment_GeneratedInjector, TutorialContainerFragment_GeneratedInjector, UpdateDetectionBottomSheetFragment_GeneratedInjector, UserAppRatingBottomSheetFragment_GeneratedInjector, OwsGestureTutorialFragment_GeneratedInjector, TutorialBottomSheetFragment_GeneratedInjector, TwsGestureTutorialFragment_GeneratedInjector, FragmentComponent, DefaultViewModelFactories.FragmentEntryPoint, ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint, GeneratedComponent {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Subcomponent.Builder
        public interface Builder extends FragmentComponentBuilder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @DisableInstallInCheck
    @Module
    public interface FragmentCBuilderModule {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ServiceScoped
    @Subcomponent
    public static abstract class ServiceC implements MotoBudBindCompanionService_GeneratedInjector, LeaRepairingService_GeneratedInjector, MetricsJobService_GeneratedInjector, MotoAICheckService_GeneratedInjector, AmbientSoundService_GeneratedInjector, ServiceComponent, GeneratedComponent {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Subcomponent.Builder
        public interface Builder extends ServiceComponentBuilder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @DisableInstallInCheck
    @Module
    public interface ServiceCBuilderModule {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Singleton
    @Component
    @javax.inject.Singleton
    public static abstract class SingletonC implements MotoBudsApplication_GeneratedInjector, Bug2GoProviderModule, DolbyHeadTrackingReceiver_GeneratedInjector, HeadTrackingStateReceiver_GeneratedInjector, MotorolaWidgetReceiver_GeneratedInjector, DolbyContentProvider.DolbyProviderEntryPoint, MotoBudsProviderEntryPoint, BTStateReceiver_GeneratedInjector, PackageReplacedReceiver_GeneratedInjector, SliceBroadcastReceiver_GeneratedInjector, BudsResizeWidgetProvider_GeneratedInjector, FragmentGetContextFix.FragmentGetContextFixEntryPoint, HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint, ServiceComponentManager.ServiceComponentBuilderEntryPoint, SingletonComponent, GeneratedComponent {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ViewScoped
    @Subcomponent
    public static abstract class ViewC implements ViewComponent, GeneratedComponent {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Subcomponent.Builder
        public interface Builder extends ViewComponentBuilder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @DisableInstallInCheck
    @Module
    public interface ViewCBuilderModule {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ViewModelScoped
    @Subcomponent
    public static abstract class ViewModelC implements ViewModelComponent, HiltViewModelFactory.ViewModelFactoriesEntryPoint, GeneratedComponent {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Subcomponent.Builder
        public interface Builder extends ViewModelComponentBuilder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @DisableInstallInCheck
    @Module
    public interface ViewModelCBuilderModule {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ViewScoped
    @Subcomponent
    public static abstract class ViewWithFragmentC implements ViewWithFragmentComponent, GeneratedComponent {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Subcomponent.Builder
        public interface Builder extends ViewWithFragmentComponentBuilder {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @DisableInstallInCheck
    @Module
    public interface ViewWithFragmentCBuilderModule {
    }
}
