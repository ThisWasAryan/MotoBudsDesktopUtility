package com.motorola.motobuds;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.tabs.TabLayout;
import com.motorola.motobuds.databinding.ActivityAboutAppBindingImpl;
import com.motorola.motobuds.databinding.ActivityAboutBindingImpl;
import com.motorola.motobuds.databinding.ActivityBluetoothOffBindingImpl;
import com.motorola.motobuds.databinding.ActivityBudsDetailedInfoBindingImpl;
import com.motorola.motobuds.databinding.ActivityHomeBindingImpl;
import com.motorola.motobuds.databinding.ActivityLandingPageBindingImpl;
import com.motorola.motobuds.databinding.ActivityPairingBindingImpl;
import com.motorola.motobuds.databinding.ActivityTutorialBindingImpl;
import com.motorola.motobuds.databinding.CaseOpenLayoutBinding;
import com.motorola.motobuds.databinding.CaseOpenLayoutBindingImpl;
import com.motorola.motobuds.databinding.CommonLayoutToolbarBinding;
import com.motorola.motobuds.databinding.CommonLayoutToolbarBindingImpl;
import com.motorola.motobuds.databinding.CommonLayoutToolbarBindingSw600dpImpl;
import com.motorola.motobuds.databinding.CustomDialogViewBindingImpl;
import com.motorola.motobuds.databinding.CustomPreferenceBindingImpl;
import com.motorola.motobuds.databinding.CustomSwitchPreferenceBindingImpl;
import com.motorola.motobuds.databinding.CustomToastLayoutBindingImpl;
import com.motorola.motobuds.databinding.DashboardItemsBindingImpl;
import com.motorola.motobuds.databinding.DialogAiGestureBindingImpl;
import com.motorola.motobuds.databinding.DialogAiGestureBindingSw600dpImpl;
import com.motorola.motobuds.databinding.DialogGestureSettingsBindingImpl;
import com.motorola.motobuds.databinding.DialogHiResSwitchBindingImpl;
import com.motorola.motobuds.databinding.DialogInfoBindingImpl;
import com.motorola.motobuds.databinding.DialogLogProgressBindingImpl;
import com.motorola.motobuds.databinding.DialogLongTapBindingImpl;
import com.motorola.motobuds.databinding.DialogNodgestureSettingsBindingImpl;
import com.motorola.motobuds.databinding.DialogRebootBudBinding;
import com.motorola.motobuds.databinding.DialogRebootBudBindingImpl;
import com.motorola.motobuds.databinding.DialogRemoveDeviceConfirmationBindingImpl;
import com.motorola.motobuds.databinding.DialogRemovingProgressBindingImpl;
import com.motorola.motobuds.databinding.DialogStandardAdaptiveBindingImpl;
import com.motorola.motobuds.databinding.DialogSwitchingProfileBindingImpl;
import com.motorola.motobuds.databinding.DialogUserNoticeGenericBindingImpl;
import com.motorola.motobuds.databinding.DialogWarningDualConnectionBindingImpl;
import com.motorola.motobuds.databinding.FragmentAddNewDeviceBindingImpl;
import com.motorola.motobuds.databinding.FragmentBothBudsTapControlsBindingImpl;
import com.motorola.motobuds.databinding.FragmentBudsDetailsBindingImpl;
import com.motorola.motobuds.databinding.FragmentCaseRecordingBindingImpl;
import com.motorola.motobuds.databinding.FragmentDangerDetectionBindingImpl;
import com.motorola.motobuds.databinding.FragmentDashboardBindingImpl;
import com.motorola.motobuds.databinding.FragmentDevicePairedSetUpBindingImpl;
import com.motorola.motobuds.databinding.FragmentDevicesListBindingImpl;
import com.motorola.motobuds.databinding.FragmentEqualizerBindingImpl;
import com.motorola.motobuds.databinding.FragmentFindMyDeviceBindingImpl;
import com.motorola.motobuds.databinding.FragmentFindMyEarbudsBindingImpl;
import com.motorola.motobuds.databinding.FragmentFirmwareUpdateBindingImpl;
import com.motorola.motobuds.databinding.FragmentFitTestBindingImpl;
import com.motorola.motobuds.databinding.FragmentForceOtaBindingImpl;
import com.motorola.motobuds.databinding.FragmentGestureBindingImpl;
import com.motorola.motobuds.databinding.FragmentGestureControlsBindingImpl;
import com.motorola.motobuds.databinding.FragmentGestureMenuBindingImpl;
import com.motorola.motobuds.databinding.FragmentGestureNodBindingImpl;
import com.motorola.motobuds.databinding.FragmentGestureTutorialBindingImpl;
import com.motorola.motobuds.databinding.FragmentNodGestureTutorialBindingImpl;
import com.motorola.motobuds.databinding.FragmentOboeTutorialMainBindingImpl;
import com.motorola.motobuds.databinding.FragmentOboeTutorialStartBindingImpl;
import com.motorola.motobuds.databinding.FragmentOobOtaBindingImpl;
import com.motorola.motobuds.databinding.FragmentOpenSourceBindingImpl;
import com.motorola.motobuds.databinding.FragmentOthersBindingImpl;
import com.motorola.motobuds.databinding.FragmentPairDevicePageBindingImpl;
import com.motorola.motobuds.databinding.FragmentScBottomSheetBindingImpl;
import com.motorola.motobuds.databinding.FragmentSendBugBindingImpl;
import com.motorola.motobuds.databinding.FragmentSetUpBindingImpl;
import com.motorola.motobuds.databinding.FragmentSoundBindingImpl;
import com.motorola.motobuds.databinding.FragmentSupportedBudsBindingImpl;
import com.motorola.motobuds.databinding.FragmentSupportedBudsBottomSheetBindingImpl;
import com.motorola.motobuds.databinding.FragmentTutorialBottomSheetBindingImpl;
import com.motorola.motobuds.databinding.FragmentTutorialContainerBindingImpl;
import com.motorola.motobuds.databinding.FragmentUpdateDetectionBottomSheetBindingImpl;
import com.motorola.motobuds.databinding.FragmentUserAppRatingBottomSheetBindingImpl;
import com.motorola.motobuds.databinding.GeqViewBindingImpl;
import com.motorola.motobuds.databinding.LandingPageLayoutBindingImpl;
import com.motorola.motobuds.databinding.LandingPageLayoutBindingSw600dpImpl;
import com.motorola.motobuds.databinding.LandingPageLayoutBindingSw600dpLandImpl;
import com.motorola.motobuds.databinding.LayoutAncBindingImpl;
import com.motorola.motobuds.databinding.LayoutAppPermissionBindingImpl;
import com.motorola.motobuds.databinding.LayoutAppPermissionBindingSw600dpImpl;
import com.motorola.motobuds.databinding.LayoutBatteryInfoBindingImpl;
import com.motorola.motobuds.databinding.LayoutBudsGestureBinding;
import com.motorola.motobuds.databinding.LayoutBudsGestureBindingImpl;
import com.motorola.motobuds.databinding.LayoutCdmPermissionBannerBindingImpl;
import com.motorola.motobuds.databinding.LayoutConnectSuccessBinding;
import com.motorola.motobuds.databinding.LayoutConnectSuccessBindingImpl;
import com.motorola.motobuds.databinding.LayoutConnectedDeviceSectionBindingImpl;
import com.motorola.motobuds.databinding.LayoutConnectingDeviceProgressBinding;
import com.motorola.motobuds.databinding.LayoutConnectingDeviceProgressBindingImpl;
import com.motorola.motobuds.databinding.LayoutCustomDialogBindingImpl;
import com.motorola.motobuds.databinding.LayoutDeviceDetailsItemBindingImpl;
import com.motorola.motobuds.databinding.LayoutEarbudConnectionStatusBindingImpl;
import com.motorola.motobuds.databinding.LayoutFailedToConnectBinding;
import com.motorola.motobuds.databinding.LayoutFailedToConnectBindingImpl;
import com.motorola.motobuds.databinding.LayoutFirmwareAvailableBinding;
import com.motorola.motobuds.databinding.LayoutFirmwareAvailableBindingImpl;
import com.motorola.motobuds.databinding.LayoutFirmwareAvailableInfoBindingImpl;
import com.motorola.motobuds.databinding.LayoutFirmwareCheckBinding;
import com.motorola.motobuds.databinding.LayoutFirmwareCheckBindingImpl;
import com.motorola.motobuds.databinding.LayoutFirmwareFailBinding;
import com.motorola.motobuds.databinding.LayoutFirmwareFailBindingImpl;
import com.motorola.motobuds.databinding.LayoutFirmwareInstallingBinding;
import com.motorola.motobuds.databinding.LayoutFirmwareInstallingBindingImpl;
import com.motorola.motobuds.databinding.LayoutHomeToolbarBinding;
import com.motorola.motobuds.databinding.LayoutHomeToolbarBindingImpl;
import com.motorola.motobuds.databinding.LayoutLiveTranslationBannerBindingImpl;
import com.motorola.motobuds.databinding.LayoutMaterialToolbarBindingImpl;
import com.motorola.motobuds.databinding.LayoutNoFirmwareBinding;
import com.motorola.motobuds.databinding.LayoutNoFirmwareBindingImpl;
import com.motorola.motobuds.databinding.LayoutPageSliderBindingImpl;
import com.motorola.motobuds.databinding.LayoutPairDeviceBindingImpl;
import com.motorola.motobuds.databinding.LayoutScanDeviceBinding;
import com.motorola.motobuds.databinding.LayoutScanDeviceBindingImpl;
import com.motorola.motobuds.databinding.LayoutScanDeviceDetailsItemBindingImpl;
import com.motorola.motobuds.databinding.LayoutScanFailBinding;
import com.motorola.motobuds.databinding.LayoutScanFailBindingImpl;
import com.motorola.motobuds.databinding.LayoutSoundGestureOthersBindingImpl;
import com.motorola.motobuds.databinding.LayoutSwitchCardViewBindingImpl;
import com.motorola.motobuds.databinding.LayoutWearingInstructionBinding;
import com.motorola.motobuds.databinding.LayoutWearingInstructionBindingImpl;
import com.motorola.motobuds.databinding.LayoutWelcomeScreenBinding;
import com.motorola.motobuds.databinding.LayoutWelcomeScreenBindingImpl;
import com.motorola.motobuds.databinding.MediumAdaptiveHearingSelectedBindingImpl;
import com.motorola.motobuds.databinding.MediumAncOffSelectedBindingImpl;
import com.motorola.motobuds.databinding.MediumAncTransparencySelectedBindingImpl;
import com.motorola.motobuds.databinding.MediumNoiseCancellationSelectedBindingImpl;
import com.motorola.motobuds.databinding.MotoEqualizerPresetsBindingImpl;
import com.motorola.motobuds.databinding.NpsSurveyLayoutBindingImpl;
import com.motorola.motobuds.databinding.NpsSurveyLayoutBindingSw600dpImpl;
import com.motorola.motobuds.databinding.UserConsentLayoutBindingImpl;
import com.motorola.motobuds.databinding.UserConsentLayoutBindingSw600dpImpl;
import com.motorola.motobuds.databinding.UserNoticeScreenLayoutBindingImpl;
import com.motorola.motobuds.databinding.UserNoticeScreenLayoutBindingSw600dpImpl;
import com.motorola.motobuds.databinding.WidgetCliAncSelectBindingImpl;
import com.motorola.motobuds.databinding.WidgetCliBatteryBindingImpl;
import com.motorola.motobuds.databinding.WidgetCliDisconnectBindingImpl;
import com.motorola.motobuds.databinding.WidgetCliDivBindingImpl;
import com.motorola.motobuds.databinding.WidgetCliNameConnectBindingImpl;
import com.motorola.motobuds.databinding.WidgetCliStatusConnectBindingImpl;
import com.motorola.motobuds.databinding.WidgetNameIconLevelOrStatusBindingImpl;
import com.motorola.motobuds.databinding.WidgetNameIconLevelOrStatusOboeLargeBindingImpl;
import com.motorola.motobuds.databinding.WidgetNameIconLevelOrStatusOboeMediumBindingImpl;
import com.motorola.motobuds.databinding.WidgetNameIconLevelOrStatusOboeSmallBindingImpl;
import com.motorola.motobuds.databinding.WidgetNameIconLevelOrStatusOboeWideBindingImpl;
import com.motorola.motobuds.databinding.WidgetNameIconLevelOrStatusPreviewBindingImpl;
import com.motorola.motobuds.databinding.WidgetOboeCliBatteryBindingImpl;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.layouts.CurveView;
import com.motorola.motobuds.layouts.CustomSwitchCardView;
import com.motorola.motobuds.layouts.MarqueeMaterialButton;
import com.motorola.motobuds.layouts.MarqueeTextView;
import com.motorola.motobuds.layouts.MotoBudsAnimationView;
import com.motorola.motobuds.layouts.MotoBudsButton;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.layouts.SquareMaterialCardView;
import com.motorola.motobuds.layouts.WebpAnimationView;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import defpackage.y5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    public static final SparseIntArray a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class InnerBrLookup {
        static {
            SparseArray sparseArray = new SparseArray(29);
            sparseArray.put(0, "_all");
            sparseArray.put(1, "aboutViewModel");
            sparseArray.put(2, "btDeviceDetails");
            sparseArray.put(3, "budsColorCode");
            sparseArray.put(4, "budsDetailedInfoViewModel");
            sparseArray.put(5, "budsFeatureViewModel");
            sparseArray.put(6, "budsGestureTutorialsViewModel");
            sparseArray.put(7, "budsGestureViewModel");
            sparseArray.put(8, "budsModelId");
            sparseArray.put(9, "budsNodGestureViewModel");
            sparseArray.put(10, "budsTutorialsViewModel");
            sparseArray.put(11, "caseBatteryTextColor");
            sparseArray.put(12, "deviceDetails");
            sparseArray.put(13, "equalizerViewModel");
            sparseArray.put(14, "firmwareUpdateViewModel");
            sparseArray.put(15, "homeActivityViewModel");
            sparseArray.put(16, "indexUnit");
            sparseArray.put(17, "interactionListener");
            sparseArray.put(18, "isActive");
            sparseArray.put(19, "isCaseBatteryActive");
            sparseArray.put(20, "isLatestFwAvailable");
            sparseArray.put(21, "isLeftBatteryActive");
            sparseArray.put(22, "isMotoAIVisible");
            sparseArray.put(23, "isRightBatteryActive");
            sparseArray.put(24, "isUIEnabled");
            sparseArray.put(25, "leftBatteryTextColor");
            sparseArray.put(26, "rightBatteryTextColor");
            sparseArray.put(27, "toggleUnit");
            sparseArray.put(28, "uiState");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class InnerLayoutIdLookup {
        static {
            HashMap map = new HashMap(126);
            wa.j(R.layout.activity_about, map, "layout/activity_about_0", R.layout.activity_about_app, "layout/activity_about_app_0");
            wa.j(R.layout.activity_bluetooth_off, map, "layout/activity_bluetooth_off_0", R.layout.activity_buds_detailed_info, "layout/activity_buds_detailed_info_0");
            wa.j(R.layout.activity_home, map, "layout/activity_home_0", R.layout.activity_landing_page, "layout/activity_landing_page_0");
            wa.j(R.layout.activity_pairing, map, "layout/activity_pairing_0", R.layout.activity_tutorial, "layout/activity_tutorial_0");
            map.put("layout/case_open_layout_0", Integer.valueOf(R.layout.case_open_layout));
            Integer numValueOf = Integer.valueOf(R.layout.common_layout_toolbar);
            map.put("layout/common_layout_toolbar_0", numValueOf);
            map.put("layout-sw600dp/common_layout_toolbar_0", numValueOf);
            map.put("layout/custom_dialog_view_0", Integer.valueOf(R.layout.custom_dialog_view));
            wa.j(R.layout.custom_preference, map, "layout/custom_preference_0", R.layout.custom_switch_preference, "layout/custom_switch_preference_0");
            wa.j(R.layout.custom_toast_layout, map, "layout/custom_toast_layout_0", R.layout.dashboard_items, "layout/dashboard_items_0");
            Integer numValueOf2 = Integer.valueOf(R.layout.dialog_ai_gesture);
            map.put("layout/dialog_ai_gesture_0", numValueOf2);
            map.put("layout-sw600dp/dialog_ai_gesture_0", numValueOf2);
            map.put("layout/dialog_gesture_settings_0", Integer.valueOf(R.layout.dialog_gesture_settings));
            map.put("layout/dialog_hi_res_switch_0", Integer.valueOf(R.layout.dialog_hi_res_switch));
            wa.j(R.layout.dialog_info, map, "layout/dialog_info_0", R.layout.dialog_log_progress, "layout/dialog_log_progress_0");
            wa.j(R.layout.dialog_long_tap, map, "layout/dialog_long_tap_0", R.layout.dialog_nodgesture_settings, "layout/dialog_nodgesture_settings_0");
            wa.j(R.layout.dialog_reboot_bud, map, "layout/dialog_reboot_bud_0", R.layout.dialog_remove_device_confirmation, "layout/dialog_remove_device_confirmation_0");
            wa.j(R.layout.dialog_removing_progress, map, "layout/dialog_removing_progress_0", R.layout.dialog_standard_adaptive, "layout/dialog_standard_adaptive_0");
            wa.j(R.layout.dialog_switching_profile, map, "layout/dialog_switching_profile_0", R.layout.dialog_user_notice_generic, "layout/dialog_user_notice_generic_0");
            wa.j(R.layout.dialog_warning_dual_connection, map, "layout/dialog_warning_dual_connection_0", R.layout.fragment_add_new_device, "layout/fragment_add_new_device_0");
            wa.j(R.layout.fragment_both_buds_tap_controls, map, "layout/fragment_both_buds_tap_controls_0", R.layout.fragment_buds_details, "layout/fragment_buds_details_0");
            wa.j(R.layout.fragment_case_recording, map, "layout/fragment_case_recording_0", R.layout.fragment_danger_detection, "layout/fragment_danger_detection_0");
            wa.j(R.layout.fragment_dashboard, map, "layout/fragment_dashboard_0", R.layout.fragment_device_paired_set_up, "layout/fragment_device_paired_set_up_0");
            wa.j(R.layout.fragment_devices_list, map, "layout/fragment_devices_list_0", R.layout.fragment_equalizer, "layout/fragment_equalizer_0");
            wa.j(R.layout.fragment_find_my_device, map, "layout/fragment_find_my_device_0", R.layout.fragment_find_my_earbuds, "layout/fragment_find_my_earbuds_0");
            wa.j(R.layout.fragment_firmware_update, map, "layout/fragment_firmware_update_0", R.layout.fragment_fit_test, "layout/fragment_fit_test_0");
            wa.j(R.layout.fragment_force_ota, map, "layout/fragment_force_ota_0", R.layout.fragment_gesture, "layout/fragment_gesture_0");
            wa.j(R.layout.fragment_gesture_controls, map, "layout/fragment_gesture_controls_0", R.layout.fragment_gesture_menu, "layout/fragment_gesture_menu_0");
            wa.j(R.layout.fragment_gesture_nod, map, "layout/fragment_gesture_nod_0", R.layout.fragment_gesture_tutorial, "layout/fragment_gesture_tutorial_0");
            wa.j(R.layout.fragment_nod_gesture_tutorial, map, "layout/fragment_nod_gesture_tutorial_0", R.layout.fragment_oboe_tutorial_main, "layout/fragment_oboe_tutorial_main_0");
            wa.j(R.layout.fragment_oboe_tutorial_start, map, "layout/fragment_oboe_tutorial_start_0", R.layout.fragment_oob_ota, "layout/fragment_oob_ota_0");
            wa.j(R.layout.fragment_open_source, map, "layout/fragment_open_source_0", R.layout.fragment_others, "layout/fragment_others_0");
            wa.j(R.layout.fragment_pair_device_page, map, "layout/fragment_pair_device_page_0", R.layout.fragment_sc_bottom_sheet, "layout/fragment_sc_bottom_sheet_0");
            wa.j(R.layout.fragment_send_bug, map, "layout/fragment_send_bug_0", R.layout.fragment_set_up, "layout/fragment_set_up_0");
            wa.j(R.layout.fragment_sound, map, "layout/fragment_sound_0", R.layout.fragment_supported_buds, "layout/fragment_supported_buds_0");
            wa.j(R.layout.fragment_supported_buds_bottom_sheet, map, "layout/fragment_supported_buds_bottom_sheet_0", R.layout.fragment_tutorial_bottom_sheet, "layout/fragment_tutorial_bottom_sheet_0");
            wa.j(R.layout.fragment_tutorial_container, map, "layout/fragment_tutorial_container_0", R.layout.fragment_update_detection_bottom_sheet, "layout/fragment_update_detection_bottom_sheet_0");
            wa.j(R.layout.fragment_user_app_rating_bottom_sheet, map, "layout/fragment_user_app_rating_bottom_sheet_0", R.layout.geq_view, "layout/geq_view_0");
            Integer numValueOf3 = Integer.valueOf(R.layout.landing_page_layout);
            map.put("layout-sw600dp-land/landing_page_layout_0", numValueOf3);
            map.put("layout/landing_page_layout_0", numValueOf3);
            map.put("layout-sw600dp/landing_page_layout_0", numValueOf3);
            map.put("layout/layout_anc_0", Integer.valueOf(R.layout.layout_anc));
            Integer numValueOf4 = Integer.valueOf(R.layout.layout_app_permission);
            map.put("layout-sw600dp/layout_app_permission_0", numValueOf4);
            map.put("layout/layout_app_permission_0", numValueOf4);
            map.put("layout/layout_battery_info_0", Integer.valueOf(R.layout.layout_battery_info));
            wa.j(R.layout.layout_buds_gesture, map, "layout/layout_buds_gesture_0", R.layout.layout_cdm_permission_banner, "layout/layout_cdm_permission_banner_0");
            wa.j(R.layout.layout_connect_success, map, "layout/layout_connect_success_0", R.layout.layout_connected_device_section, "layout/layout_connected_device_section_0");
            wa.j(R.layout.layout_connecting_device_progress, map, "layout/layout_connecting_device_progress_0", R.layout.layout_custom_dialog, "layout/layout_custom_dialog_0");
            wa.j(R.layout.layout_device_details_item, map, "layout/layout_device_details_item_0", R.layout.layout_earbud_connection_status, "layout/layout_earbud_connection_status_0");
            wa.j(R.layout.layout_failed_to_connect, map, "layout/layout_failed_to_connect_0", R.layout.layout_firmware_available, "layout/layout_firmware_available_0");
            wa.j(R.layout.layout_firmware_available_info, map, "layout/layout_firmware_available_info_0", R.layout.layout_firmware_check, "layout/layout_firmware_check_0");
            wa.j(R.layout.layout_firmware_fail, map, "layout/layout_firmware_fail_0", R.layout.layout_firmware_installing, "layout/layout_firmware_installing_0");
            wa.j(R.layout.layout_home_toolbar, map, "layout/layout_home_toolbar_0", R.layout.layout_live_translation_banner, "layout/layout_live_translation_banner_0");
            wa.j(R.layout.layout_material_toolbar, map, "layout/layout_material_toolbar_0", R.layout.layout_no_firmware, "layout/layout_no_firmware_0");
            wa.j(R.layout.layout_page_slider, map, "layout/layout_page_slider_0", R.layout.layout_pair_device, "layout/layout_pair_device_0");
            wa.j(R.layout.layout_scan_device, map, "layout/layout_scan_device_0", R.layout.layout_scan_device_details_item, "layout/layout_scan_device_details_item_0");
            wa.j(R.layout.layout_scan_fail, map, "layout/layout_scan_fail_0", R.layout.layout_sound_gesture_others, "layout/layout_sound_gesture_others_0");
            wa.j(R.layout.layout_switch_card_view, map, "layout/layout_switch_card_view_0", R.layout.layout_wearing_instruction, "layout/layout_wearing_instruction_0");
            wa.j(R.layout.layout_welcome_screen, map, "layout/layout_welcome_screen_0", R.layout.medium_adaptive_hearing_selected, "layout/medium_adaptive_hearing_selected_0");
            wa.j(R.layout.medium_anc_off_selected, map, "layout/medium_anc_off_selected_0", R.layout.medium_anc_transparency_selected, "layout/medium_anc_transparency_selected_0");
            wa.j(R.layout.medium_noise_cancellation_selected, map, "layout/medium_noise_cancellation_selected_0", R.layout.moto_equalizer_presets, "layout/moto_equalizer_presets_0");
            Integer numValueOf5 = Integer.valueOf(R.layout.nps_survey_layout);
            map.put("layout-sw600dp/nps_survey_layout_0", numValueOf5);
            map.put("layout/nps_survey_layout_0", numValueOf5);
            Integer numValueOf6 = Integer.valueOf(R.layout.user_consent_layout);
            map.put("layout-sw600dp/user_consent_layout_0", numValueOf6);
            map.put("layout/user_consent_layout_0", numValueOf6);
            Integer numValueOf7 = Integer.valueOf(R.layout.user_notice_screen_layout);
            map.put("layout/user_notice_screen_layout_0", numValueOf7);
            map.put("layout-sw600dp/user_notice_screen_layout_0", numValueOf7);
            map.put("layout/widget_cli_anc_select_0", Integer.valueOf(R.layout.widget_cli_anc_select));
            wa.j(R.layout.widget_cli_battery, map, "layout/widget_cli_battery_0", R.layout.widget_cli_disconnect, "layout/widget_cli_disconnect_0");
            wa.j(R.layout.widget_cli_div, map, "layout/widget_cli_div_0", R.layout.widget_cli_name_connect, "layout/widget_cli_name_connect_0");
            wa.j(R.layout.widget_cli_status_connect, map, "layout/widget_cli_status_connect_0", R.layout.widget_name_icon_level_or_status, "layout/widget_name_icon_level_or_status_0");
            wa.j(R.layout.widget_name_icon_level_or_status_oboe_large, map, "layout/widget_name_icon_level_or_status_oboe_large_0", R.layout.widget_name_icon_level_or_status_oboe_medium, "layout/widget_name_icon_level_or_status_oboe_medium_0");
            wa.j(R.layout.widget_name_icon_level_or_status_oboe_small, map, "layout/widget_name_icon_level_or_status_oboe_small_0", R.layout.widget_name_icon_level_or_status_oboe_wide, "layout/widget_name_icon_level_or_status_oboe_wide_0");
            wa.j(R.layout.widget_name_icon_level_or_status_preview, map, "layout/widget_name_icon_level_or_status_preview_0", R.layout.widget_oboe_cli_battery, "layout/widget_oboe_cli_battery_0");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(118);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_about, 1);
        sparseIntArray.put(R.layout.activity_about_app, 2);
        sparseIntArray.put(R.layout.activity_bluetooth_off, 3);
        sparseIntArray.put(R.layout.activity_buds_detailed_info, 4);
        sparseIntArray.put(R.layout.activity_home, 5);
        sparseIntArray.put(R.layout.activity_landing_page, 6);
        sparseIntArray.put(R.layout.activity_pairing, 7);
        sparseIntArray.put(R.layout.activity_tutorial, 8);
        sparseIntArray.put(R.layout.case_open_layout, 9);
        sparseIntArray.put(R.layout.common_layout_toolbar, 10);
        sparseIntArray.put(R.layout.custom_dialog_view, 11);
        sparseIntArray.put(R.layout.custom_preference, 12);
        sparseIntArray.put(R.layout.custom_switch_preference, 13);
        sparseIntArray.put(R.layout.custom_toast_layout, 14);
        sparseIntArray.put(R.layout.dashboard_items, 15);
        sparseIntArray.put(R.layout.dialog_ai_gesture, 16);
        sparseIntArray.put(R.layout.dialog_gesture_settings, 17);
        sparseIntArray.put(R.layout.dialog_hi_res_switch, 18);
        sparseIntArray.put(R.layout.dialog_info, 19);
        sparseIntArray.put(R.layout.dialog_log_progress, 20);
        sparseIntArray.put(R.layout.dialog_long_tap, 21);
        sparseIntArray.put(R.layout.dialog_nodgesture_settings, 22);
        sparseIntArray.put(R.layout.dialog_reboot_bud, 23);
        sparseIntArray.put(R.layout.dialog_remove_device_confirmation, 24);
        sparseIntArray.put(R.layout.dialog_removing_progress, 25);
        sparseIntArray.put(R.layout.dialog_standard_adaptive, 26);
        sparseIntArray.put(R.layout.dialog_switching_profile, 27);
        sparseIntArray.put(R.layout.dialog_user_notice_generic, 28);
        sparseIntArray.put(R.layout.dialog_warning_dual_connection, 29);
        sparseIntArray.put(R.layout.fragment_add_new_device, 30);
        sparseIntArray.put(R.layout.fragment_both_buds_tap_controls, 31);
        sparseIntArray.put(R.layout.fragment_buds_details, 32);
        sparseIntArray.put(R.layout.fragment_case_recording, 33);
        sparseIntArray.put(R.layout.fragment_danger_detection, 34);
        sparseIntArray.put(R.layout.fragment_dashboard, 35);
        sparseIntArray.put(R.layout.fragment_device_paired_set_up, 36);
        sparseIntArray.put(R.layout.fragment_devices_list, 37);
        sparseIntArray.put(R.layout.fragment_equalizer, 38);
        sparseIntArray.put(R.layout.fragment_find_my_device, 39);
        sparseIntArray.put(R.layout.fragment_find_my_earbuds, 40);
        sparseIntArray.put(R.layout.fragment_firmware_update, 41);
        sparseIntArray.put(R.layout.fragment_fit_test, 42);
        sparseIntArray.put(R.layout.fragment_force_ota, 43);
        sparseIntArray.put(R.layout.fragment_gesture, 44);
        sparseIntArray.put(R.layout.fragment_gesture_controls, 45);
        sparseIntArray.put(R.layout.fragment_gesture_menu, 46);
        sparseIntArray.put(R.layout.fragment_gesture_nod, 47);
        sparseIntArray.put(R.layout.fragment_gesture_tutorial, 48);
        sparseIntArray.put(R.layout.fragment_nod_gesture_tutorial, 49);
        sparseIntArray.put(R.layout.fragment_oboe_tutorial_main, 50);
        sparseIntArray.put(R.layout.fragment_oboe_tutorial_start, 51);
        sparseIntArray.put(R.layout.fragment_oob_ota, 52);
        sparseIntArray.put(R.layout.fragment_open_source, 53);
        sparseIntArray.put(R.layout.fragment_others, 54);
        sparseIntArray.put(R.layout.fragment_pair_device_page, 55);
        sparseIntArray.put(R.layout.fragment_sc_bottom_sheet, 56);
        sparseIntArray.put(R.layout.fragment_send_bug, 57);
        sparseIntArray.put(R.layout.fragment_set_up, 58);
        sparseIntArray.put(R.layout.fragment_sound, 59);
        sparseIntArray.put(R.layout.fragment_supported_buds, 60);
        sparseIntArray.put(R.layout.fragment_supported_buds_bottom_sheet, 61);
        sparseIntArray.put(R.layout.fragment_tutorial_bottom_sheet, 62);
        sparseIntArray.put(R.layout.fragment_tutorial_container, 63);
        sparseIntArray.put(R.layout.fragment_update_detection_bottom_sheet, 64);
        sparseIntArray.put(R.layout.fragment_user_app_rating_bottom_sheet, 65);
        sparseIntArray.put(R.layout.geq_view, 66);
        sparseIntArray.put(R.layout.landing_page_layout, 67);
        sparseIntArray.put(R.layout.layout_anc, 68);
        sparseIntArray.put(R.layout.layout_app_permission, 69);
        sparseIntArray.put(R.layout.layout_battery_info, 70);
        sparseIntArray.put(R.layout.layout_buds_gesture, 71);
        sparseIntArray.put(R.layout.layout_cdm_permission_banner, 72);
        sparseIntArray.put(R.layout.layout_connect_success, 73);
        sparseIntArray.put(R.layout.layout_connected_device_section, 74);
        sparseIntArray.put(R.layout.layout_connecting_device_progress, 75);
        sparseIntArray.put(R.layout.layout_custom_dialog, 76);
        sparseIntArray.put(R.layout.layout_device_details_item, 77);
        sparseIntArray.put(R.layout.layout_earbud_connection_status, 78);
        sparseIntArray.put(R.layout.layout_failed_to_connect, 79);
        sparseIntArray.put(R.layout.layout_firmware_available, 80);
        sparseIntArray.put(R.layout.layout_firmware_available_info, 81);
        sparseIntArray.put(R.layout.layout_firmware_check, 82);
        sparseIntArray.put(R.layout.layout_firmware_fail, 83);
        sparseIntArray.put(R.layout.layout_firmware_installing, 84);
        sparseIntArray.put(R.layout.layout_home_toolbar, 85);
        sparseIntArray.put(R.layout.layout_live_translation_banner, 86);
        sparseIntArray.put(R.layout.layout_material_toolbar, 87);
        sparseIntArray.put(R.layout.layout_no_firmware, 88);
        sparseIntArray.put(R.layout.layout_page_slider, 89);
        sparseIntArray.put(R.layout.layout_pair_device, 90);
        sparseIntArray.put(R.layout.layout_scan_device, 91);
        sparseIntArray.put(R.layout.layout_scan_device_details_item, 92);
        sparseIntArray.put(R.layout.layout_scan_fail, 93);
        sparseIntArray.put(R.layout.layout_sound_gesture_others, 94);
        sparseIntArray.put(R.layout.layout_switch_card_view, 95);
        sparseIntArray.put(R.layout.layout_wearing_instruction, 96);
        sparseIntArray.put(R.layout.layout_welcome_screen, 97);
        sparseIntArray.put(R.layout.medium_adaptive_hearing_selected, 98);
        sparseIntArray.put(R.layout.medium_anc_off_selected, 99);
        sparseIntArray.put(R.layout.medium_anc_transparency_selected, 100);
        sparseIntArray.put(R.layout.medium_noise_cancellation_selected, 101);
        sparseIntArray.put(R.layout.moto_equalizer_presets, 102);
        sparseIntArray.put(R.layout.nps_survey_layout, 103);
        sparseIntArray.put(R.layout.user_consent_layout, 104);
        sparseIntArray.put(R.layout.user_notice_screen_layout, 105);
        sparseIntArray.put(R.layout.widget_cli_anc_select, 106);
        sparseIntArray.put(R.layout.widget_cli_battery, 107);
        sparseIntArray.put(R.layout.widget_cli_disconnect, 108);
        sparseIntArray.put(R.layout.widget_cli_div, 109);
        sparseIntArray.put(R.layout.widget_cli_name_connect, 110);
        sparseIntArray.put(R.layout.widget_cli_status_connect, 111);
        sparseIntArray.put(R.layout.widget_name_icon_level_or_status, 112);
        sparseIntArray.put(R.layout.widget_name_icon_level_or_status_oboe_large, 113);
        sparseIntArray.put(R.layout.widget_name_icon_level_or_status_oboe_medium, 114);
        sparseIntArray.put(R.layout.widget_name_icon_level_or_status_oboe_small, 115);
        sparseIntArray.put(R.layout.widget_name_icon_level_or_status_oboe_wide, 116);
        sparseIntArray.put(R.layout.widget_name_icon_level_or_status_preview, 117);
        sparseIntArray.put(R.layout.widget_oboe_cli_battery, 118);
    }

    public static ViewDataBinding d(DataBindingComponent dataBindingComponent, View view, int i, Object obj) {
        switch (i) {
            case 1:
                if (!"layout/activity_about_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for activity_about is invalid. Received: "));
                    return null;
                }
                Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 34, null, ActivityAboutBindingImpl.L);
                LinearLayout linearLayout = (LinearLayout) objArrP[10];
                TextView textView = (TextView) objArrP[5];
                TextView textView2 = (TextView) objArrP[6];
                TextView textView3 = (TextView) objArrP[4];
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrP[0];
                MaterialToolbar materialToolbar = (MaterialToolbar) objArrP[9];
                TextView textView4 = (TextView) objArrP[2];
                AppBarLayout appBarLayout = (AppBarLayout) objArrP[7];
                TextView textView5 = (TextView) objArrP[1];
                TextView textView6 = (TextView) objArrP[3];
                ActivityAboutBindingImpl activityAboutBindingImpl = new ActivityAboutBindingImpl(dataBindingComponent, view, linearLayout, textView, textView2, textView3, coordinatorLayout, materialToolbar, textView4, appBarLayout, textView5, textView6);
                activityAboutBindingImpl.K = -1L;
                activityAboutBindingImpl.A.setTag(null);
                activityAboutBindingImpl.B.setTag(null);
                activityAboutBindingImpl.C.setTag(null);
                activityAboutBindingImpl.D.setTag(null);
                activityAboutBindingImpl.F.setTag(null);
                activityAboutBindingImpl.H.setTag(null);
                activityAboutBindingImpl.I.setTag(null);
                view.setTag(R.id.dataBinding, activityAboutBindingImpl);
                activityAboutBindingImpl.n();
                return activityAboutBindingImpl;
            case 2:
                if ("layout/activity_about_app_0".equals(obj)) {
                    return new ActivityAboutAppBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for activity_about_app is invalid. Received: "));
                return null;
            case 3:
                if ("layout/activity_bluetooth_off_0".equals(obj)) {
                    return new ActivityBluetoothOffBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for activity_bluetooth_off is invalid. Received: "));
                return null;
            case 4:
                if ("layout/activity_buds_detailed_info_0".equals(obj)) {
                    return new ActivityBudsDetailedInfoBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for activity_buds_detailed_info is invalid. Received: "));
                return null;
            case 5:
                if ("layout/activity_home_0".equals(obj)) {
                    return new ActivityHomeBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for activity_home is invalid. Received: "));
                return null;
            case 6:
                if ("layout/activity_landing_page_0".equals(obj)) {
                    return new ActivityLandingPageBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for activity_landing_page is invalid. Received: "));
                return null;
            case 7:
                if (!"layout/activity_pairing_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for activity_pairing is invalid. Received: "));
                    return null;
                }
                Object[] objArrP2 = ViewDataBinding.p(dataBindingComponent, view, 3, ActivityPairingBindingImpl.C, ActivityPairingBindingImpl.D);
                LayoutHomeToolbarBinding layoutHomeToolbarBinding = (LayoutHomeToolbarBinding) objArrP2[1];
                ActivityPairingBindingImpl activityPairingBindingImpl = new ActivityPairingBindingImpl(dataBindingComponent, view, layoutHomeToolbarBinding, (CoordinatorLayout) objArrP2[0]);
                activityPairingBindingImpl.B = -1L;
                LayoutHomeToolbarBinding layoutHomeToolbarBinding2 = activityPairingBindingImpl.z;
                if (layoutHomeToolbarBinding2 != null) {
                    layoutHomeToolbarBinding2.p = activityPairingBindingImpl;
                }
                activityPairingBindingImpl.A.setTag(null);
                view.setTag(R.id.dataBinding, activityPairingBindingImpl);
                activityPairingBindingImpl.n();
                return activityPairingBindingImpl;
            case 8:
                if ("layout/activity_tutorial_0".equals(obj)) {
                    return new ActivityTutorialBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for activity_tutorial is invalid. Received: "));
                return null;
            case 9:
                if ("layout/case_open_layout_0".equals(obj)) {
                    return new CaseOpenLayoutBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for case_open_layout is invalid. Received: "));
                return null;
            case 10:
                if ("layout/common_layout_toolbar_0".equals(obj)) {
                    Object[] objArrP3 = ViewDataBinding.p(dataBindingComponent, view, 3, null, CommonLayoutToolbarBindingImpl.D);
                    CommonLayoutToolbarBindingImpl commonLayoutToolbarBindingImpl = new CommonLayoutToolbarBindingImpl(dataBindingComponent, view, (CollapsingToolbarLayout) objArrP3[1], (MaterialToolbar) objArrP3[2], (AppBarLayout) objArrP3[0]);
                    commonLayoutToolbarBindingImpl.C = -1L;
                    commonLayoutToolbarBindingImpl.B.setTag(null);
                    view.setTag(R.id.dataBinding, commonLayoutToolbarBindingImpl);
                    commonLayoutToolbarBindingImpl.n();
                    return commonLayoutToolbarBindingImpl;
                }
                if (!"layout-sw600dp/common_layout_toolbar_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for common_layout_toolbar is invalid. Received: "));
                    return null;
                }
                Object[] objArrP4 = ViewDataBinding.p(dataBindingComponent, view, 3, null, CommonLayoutToolbarBindingSw600dpImpl.D);
                CommonLayoutToolbarBindingSw600dpImpl commonLayoutToolbarBindingSw600dpImpl = new CommonLayoutToolbarBindingSw600dpImpl(dataBindingComponent, view, (CollapsingToolbarLayout) objArrP4[1], (MaterialToolbar) objArrP4[2], (AppBarLayout) objArrP4[0]);
                commonLayoutToolbarBindingSw600dpImpl.C = -1L;
                commonLayoutToolbarBindingSw600dpImpl.B.setTag(null);
                view.setTag(R.id.dataBinding, commonLayoutToolbarBindingSw600dpImpl);
                commonLayoutToolbarBindingSw600dpImpl.n();
                return commonLayoutToolbarBindingSw600dpImpl;
            case 11:
                if ("layout/custom_dialog_view_0".equals(obj)) {
                    return new CustomDialogViewBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for custom_dialog_view is invalid. Received: "));
                return null;
            case 12:
                if (!"layout/custom_preference_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for custom_preference is invalid. Received: "));
                    return null;
                }
                Object[] objArrP5 = ViewDataBinding.p(dataBindingComponent, view, 7, null, CustomPreferenceBindingImpl.G);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrP5[0];
                CardView cardView = (CardView) objArrP5[3];
                AppCompatTextView appCompatTextView = (AppCompatTextView) objArrP5[4];
                CustomPreferenceBindingImpl customPreferenceBindingImpl = new CustomPreferenceBindingImpl(dataBindingComponent, view, constraintLayout, cardView, appCompatTextView, (AppCompatTextView) objArrP5[5], (AppCompatTextView) objArrP5[1]);
                customPreferenceBindingImpl.F = -1L;
                customPreferenceBindingImpl.z.setTag(null);
                view.setTag(R.id.dataBinding, customPreferenceBindingImpl);
                customPreferenceBindingImpl.n();
                return customPreferenceBindingImpl;
            case 13:
                if (!"layout/custom_switch_preference_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for custom_switch_preference is invalid. Received: "));
                    return null;
                }
                Object[] objArrP6 = ViewDataBinding.p(dataBindingComponent, view, 4, null, CustomSwitchPreferenceBindingImpl.F);
                CustomSwitchPreferenceBindingImpl customSwitchPreferenceBindingImpl = new CustomSwitchPreferenceBindingImpl(dataBindingComponent, view, (ConstraintLayout) objArrP6[0], (AppCompatTextView) objArrP6[2], (MaterialSwitch) objArrP6[3], (AppCompatTextView) objArrP6[1]);
                customSwitchPreferenceBindingImpl.E = -1L;
                customSwitchPreferenceBindingImpl.z.setTag(null);
                view.setTag(R.id.dataBinding, customSwitchPreferenceBindingImpl);
                customSwitchPreferenceBindingImpl.n();
                return customSwitchPreferenceBindingImpl;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                if ("layout/custom_toast_layout_0".equals(obj)) {
                    return new CustomToastLayoutBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for custom_toast_layout is invalid. Received: "));
                return null;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                if ("layout/dashboard_items_0".equals(obj)) {
                    return new DashboardItemsBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for dashboard_items is invalid. Received: "));
                return null;
            case 16:
                if (!"layout/dialog_ai_gesture_0".equals(obj)) {
                    if ("layout-sw600dp/dialog_ai_gesture_0".equals(obj)) {
                        return new DialogAiGestureBindingSw600dpImpl(dataBindingComponent, view);
                    }
                    j.x(e3.h(obj, "The tag for dialog_ai_gesture is invalid. Received: "));
                    return null;
                }
                Object[] objArrP7 = ViewDataBinding.p(dataBindingComponent, view, 20, null, DialogAiGestureBindingImpl.D);
                MaterialButton materialButton = (MaterialButton) objArrP7[18];
                MaterialButton materialButton2 = (MaterialButton) objArrP7[19];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrP7[7];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrP7[12];
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrP7[15];
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrP7[9];
                MaterialCardView materialCardView = (MaterialCardView) objArrP7[0];
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrP7[1];
                RadioButton radioButton = (RadioButton) objArrP7[8];
                RadioButton radioButton2 = (RadioButton) objArrP7[13];
                RadioButton radioButton3 = (RadioButton) objArrP7[16];
                RadioButton radioButton4 = (RadioButton) objArrP7[10];
                TextView textView7 = (TextView) objArrP7[2];
                DialogAiGestureBindingImpl dialogAiGestureBindingImpl = new DialogAiGestureBindingImpl(dataBindingComponent, view, materialButton, materialButton2, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, materialCardView, appCompatImageView, radioButton, radioButton2, radioButton3, radioButton4, textView7, (TextView) objArrP7[14], (TextView) objArrP7[17], (TextView) objArrP7[11]);
                dialogAiGestureBindingImpl.C = -1L;
                dialogAiGestureBindingImpl.z.setTag(null);
                dialogAiGestureBindingImpl.A.setTag(null);
                dialogAiGestureBindingImpl.B.setTag(null);
                view.setTag(R.id.dataBinding, dialogAiGestureBindingImpl);
                dialogAiGestureBindingImpl.n();
                return dialogAiGestureBindingImpl;
            case 17:
                if ("layout/dialog_gesture_settings_0".equals(obj)) {
                    return new DialogGestureSettingsBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for dialog_gesture_settings is invalid. Received: "));
                return null;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                if ("layout/dialog_hi_res_switch_0".equals(obj)) {
                    return new DialogHiResSwitchBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for dialog_hi_res_switch is invalid. Received: "));
                return null;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                if ("layout/dialog_info_0".equals(obj)) {
                    return new DialogInfoBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for dialog_info is invalid. Received: "));
                return null;
            case 20:
                if (!"layout/dialog_log_progress_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for dialog_log_progress is invalid. Received: "));
                    return null;
                }
                Object[] objArrP8 = ViewDataBinding.p(dataBindingComponent, view, 3, null, DialogLogProgressBindingImpl.D);
                MaterialCardView materialCardView2 = (MaterialCardView) objArrP8[0];
                LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) objArrP8[2];
                DialogLogProgressBindingImpl dialogLogProgressBindingImpl = new DialogLogProgressBindingImpl(dataBindingComponent, view, materialCardView2, linearProgressIndicator);
                dialogLogProgressBindingImpl.C = -1L;
                dialogLogProgressBindingImpl.z.setTag(null);
                view.setTag(R.id.dataBinding, dialogLogProgressBindingImpl);
                dialogLogProgressBindingImpl.n();
                return dialogLogProgressBindingImpl;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                if ("layout/dialog_long_tap_0".equals(obj)) {
                    return new DialogLongTapBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for dialog_long_tap is invalid. Received: "));
                return null;
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                if ("layout/dialog_nodgesture_settings_0".equals(obj)) {
                    return new DialogNodgestureSettingsBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for dialog_nodgesture_settings is invalid. Received: "));
                return null;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                if (!"layout/dialog_reboot_bud_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for dialog_reboot_bud is invalid. Received: "));
                    return null;
                }
                Object[] objArrP9 = ViewDataBinding.p(dataBindingComponent, view, 2, null, DialogRebootBudBindingImpl.B);
                MaterialCardView materialCardView3 = (MaterialCardView) objArrP9[0];
                DialogRebootBudBindingImpl dialogRebootBudBindingImpl = new DialogRebootBudBindingImpl(dataBindingComponent, view, materialCardView3);
                dialogRebootBudBindingImpl.A = -1L;
                dialogRebootBudBindingImpl.z.setTag(null);
                view.setTag(R.id.dataBinding, dialogRebootBudBindingImpl);
                dialogRebootBudBindingImpl.n();
                return dialogRebootBudBindingImpl;
            case 24:
                if (!"layout/dialog_remove_device_confirmation_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for dialog_remove_device_confirmation is invalid. Received: "));
                    return null;
                }
                Object[] objArrP10 = ViewDataBinding.p(dataBindingComponent, view, 6, null, DialogRemoveDeviceConfirmationBindingImpl.A);
                DialogRemoveDeviceConfirmationBindingImpl dialogRemoveDeviceConfirmationBindingImpl = new DialogRemoveDeviceConfirmationBindingImpl(dataBindingComponent, view, 0);
                dialogRemoveDeviceConfirmationBindingImpl.z = -1L;
                ((NestedScrollView) objArrP10[0]).setTag(null);
                view.setTag(R.id.dataBinding, dialogRemoveDeviceConfirmationBindingImpl);
                dialogRemoveDeviceConfirmationBindingImpl.n();
                return dialogRemoveDeviceConfirmationBindingImpl;
            case 25:
                if (!"layout/dialog_removing_progress_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for dialog_removing_progress is invalid. Received: "));
                    return null;
                }
                Object[] objArrP11 = ViewDataBinding.p(dataBindingComponent, view, 3, null, DialogRemovingProgressBindingImpl.A);
                DialogRemovingProgressBindingImpl dialogRemovingProgressBindingImpl = new DialogRemovingProgressBindingImpl(dataBindingComponent, view, 0);
                dialogRemovingProgressBindingImpl.z = -1L;
                ((LinearLayout) objArrP11[0]).setTag(null);
                view.setTag(R.id.dataBinding, dialogRemovingProgressBindingImpl);
                dialogRemovingProgressBindingImpl.n();
                return dialogRemovingProgressBindingImpl;
            case 26:
                if (!"layout/dialog_standard_adaptive_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for dialog_standard_adaptive is invalid. Received: "));
                    return null;
                }
                Object[] objArrP12 = ViewDataBinding.p(dataBindingComponent, view, 6, null, DialogStandardAdaptiveBindingImpl.A);
                DialogStandardAdaptiveBindingImpl dialogStandardAdaptiveBindingImpl = new DialogStandardAdaptiveBindingImpl(dataBindingComponent, view, 0);
                dialogStandardAdaptiveBindingImpl.z = -1L;
                ((CardView) objArrP12[0]).setTag(null);
                view.setTag(R.id.dataBinding, dialogStandardAdaptiveBindingImpl);
                dialogStandardAdaptiveBindingImpl.n();
                return dialogStandardAdaptiveBindingImpl;
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                if (!"layout/dialog_switching_profile_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for dialog_switching_profile is invalid. Received: "));
                    return null;
                }
                Object[] objArrP13 = ViewDataBinding.p(dataBindingComponent, view, 9, DialogSwitchingProfileBindingImpl.B, DialogSwitchingProfileBindingImpl.C);
                DialogSwitchingProfileBindingImpl dialogSwitchingProfileBindingImpl = new DialogSwitchingProfileBindingImpl(dataBindingComponent, view, (DialogRebootBudBinding) objArrP13[2]);
                dialogSwitchingProfileBindingImpl.A = -1L;
                ((NestedScrollView) objArrP13[0]).setTag(null);
                ((LinearLayout) objArrP13[1]).setTag(null);
                DialogRebootBudBinding dialogRebootBudBinding = dialogSwitchingProfileBindingImpl.z;
                if (dialogRebootBudBinding != null) {
                    dialogRebootBudBinding.p = dialogSwitchingProfileBindingImpl;
                }
                view.setTag(R.id.dataBinding, dialogSwitchingProfileBindingImpl);
                dialogSwitchingProfileBindingImpl.n();
                return dialogSwitchingProfileBindingImpl;
            case 28:
                if (!"layout/dialog_user_notice_generic_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for dialog_user_notice_generic is invalid. Received: "));
                    return null;
                }
                Object[] objArrP14 = ViewDataBinding.p(dataBindingComponent, view, 3, null, DialogUserNoticeGenericBindingImpl.C);
                MaterialButton materialButton3 = (MaterialButton) objArrP14[2];
                DialogUserNoticeGenericBindingImpl dialogUserNoticeGenericBindingImpl = new DialogUserNoticeGenericBindingImpl(dataBindingComponent, view, materialButton3);
                dialogUserNoticeGenericBindingImpl.B = -1L;
                ((LinearLayout) objArrP14[0]).setTag(null);
                view.setTag(R.id.dataBinding, dialogUserNoticeGenericBindingImpl);
                dialogUserNoticeGenericBindingImpl.n();
                return dialogUserNoticeGenericBindingImpl;
            case 29:
                if (!"layout/dialog_warning_dual_connection_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for dialog_warning_dual_connection is invalid. Received: "));
                    return null;
                }
                Object[] objArrP15 = ViewDataBinding.p(dataBindingComponent, view, 5, null, DialogWarningDualConnectionBindingImpl.F);
                DialogWarningDualConnectionBindingImpl dialogWarningDualConnectionBindingImpl = new DialogWarningDualConnectionBindingImpl(dataBindingComponent, view, (MaterialButton) objArrP15[4], (MaterialButton) objArrP15[3], (AppCompatTextView) objArrP15[2], (AppCompatTextView) objArrP15[1]);
                dialogWarningDualConnectionBindingImpl.E = -1L;
                ((CardView) objArrP15[0]).setTag(null);
                view.setTag(R.id.dataBinding, dialogWarningDualConnectionBindingImpl);
                dialogWarningDualConnectionBindingImpl.n();
                return dialogWarningDualConnectionBindingImpl;
            case 30:
                if (!"layout/fragment_add_new_device_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_add_new_device is invalid. Received: "));
                    return null;
                }
                Object[] objArrP16 = ViewDataBinding.p(dataBindingComponent, view, 10, FragmentAddNewDeviceBindingImpl.K, FragmentAddNewDeviceBindingImpl.L);
                FragmentAddNewDeviceBindingImpl fragmentAddNewDeviceBindingImpl = new FragmentAddNewDeviceBindingImpl(dataBindingComponent, view, (MaterialButton) objArrP16[9], (LayoutFailedToConnectBinding) objArrP16[3], (LayoutConnectingDeviceProgressBinding) objArrP16[4], (RecyclerView) objArrP16[7], (ConstraintLayout) objArrP16[0], (LayoutScanFailBinding) objArrP16[2], (LottieAnimationView) objArrP16[6], (LayoutScanDeviceBinding) objArrP16[1], (AppCompatTextView) objArrP16[5], (MaterialButton) objArrP16[8]);
                fragmentAddNewDeviceBindingImpl.J = -1L;
                LayoutFailedToConnectBinding layoutFailedToConnectBinding = fragmentAddNewDeviceBindingImpl.A;
                if (layoutFailedToConnectBinding != null) {
                    layoutFailedToConnectBinding.p = fragmentAddNewDeviceBindingImpl;
                }
                LayoutConnectingDeviceProgressBinding layoutConnectingDeviceProgressBinding = fragmentAddNewDeviceBindingImpl.B;
                if (layoutConnectingDeviceProgressBinding != null) {
                    layoutConnectingDeviceProgressBinding.p = fragmentAddNewDeviceBindingImpl;
                }
                fragmentAddNewDeviceBindingImpl.D.setTag(null);
                LayoutScanFailBinding layoutScanFailBinding = fragmentAddNewDeviceBindingImpl.E;
                if (layoutScanFailBinding != null) {
                    layoutScanFailBinding.p = fragmentAddNewDeviceBindingImpl;
                }
                LayoutScanDeviceBinding layoutScanDeviceBinding = fragmentAddNewDeviceBindingImpl.G;
                if (layoutScanDeviceBinding != null) {
                    layoutScanDeviceBinding.p = fragmentAddNewDeviceBindingImpl;
                }
                view.setTag(R.id.dataBinding, fragmentAddNewDeviceBindingImpl);
                fragmentAddNewDeviceBindingImpl.n();
                return fragmentAddNewDeviceBindingImpl;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                if (!"layout/fragment_both_buds_tap_controls_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_both_buds_tap_controls is invalid. Received: "));
                    return null;
                }
                Object[] objArrP17 = ViewDataBinding.p(dataBindingComponent, view, 2, null, FragmentBothBudsTapControlsBindingImpl.A);
                FragmentBothBudsTapControlsBindingImpl fragmentBothBudsTapControlsBindingImpl = new FragmentBothBudsTapControlsBindingImpl(dataBindingComponent, view, 0);
                fragmentBothBudsTapControlsBindingImpl.z = -1L;
                ((NestedScrollView) objArrP17[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentBothBudsTapControlsBindingImpl);
                fragmentBothBudsTapControlsBindingImpl.n();
                return fragmentBothBudsTapControlsBindingImpl;
            case 32:
                if ("layout/fragment_buds_details_0".equals(obj)) {
                    return new FragmentBudsDetailsBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_buds_details is invalid. Received: "));
                return null;
            case 33:
                if (!"layout/fragment_case_recording_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_case_recording is invalid. Received: "));
                    return null;
                }
                Object[] objArrP18 = ViewDataBinding.p(dataBindingComponent, view, 5, null, FragmentCaseRecordingBindingImpl.C);
                FragmentCaseRecordingBindingImpl fragmentCaseRecordingBindingImpl = new FragmentCaseRecordingBindingImpl(dataBindingComponent, view, (MaterialCardView) objArrP18[3], (MaterialSwitch) objArrP18[4]);
                fragmentCaseRecordingBindingImpl.B = -1L;
                ((ConstraintLayout) objArrP18[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentCaseRecordingBindingImpl);
                fragmentCaseRecordingBindingImpl.n();
                return fragmentCaseRecordingBindingImpl;
            case 34:
                if (!"layout/fragment_danger_detection_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_danger_detection is invalid. Received: "));
                    return null;
                }
                Object[] objArrP19 = ViewDataBinding.p(dataBindingComponent, view, 3, null, FragmentDangerDetectionBindingImpl.C);
                FragmentDangerDetectionBindingImpl fragmentDangerDetectionBindingImpl = new FragmentDangerDetectionBindingImpl(dataBindingComponent, view, (MaterialCardView) objArrP19[1], (MaterialSwitch) objArrP19[2]);
                fragmentDangerDetectionBindingImpl.B = -1L;
                ((NestedScrollView) objArrP19[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentDangerDetectionBindingImpl);
                fragmentDangerDetectionBindingImpl.n();
                return fragmentDangerDetectionBindingImpl;
            case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                if (!"layout/fragment_dashboard_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_dashboard is invalid. Received: "));
                    return null;
                }
                Object[] objArrP20 = ViewDataBinding.p(dataBindingComponent, view, 23, null, FragmentDashboardBindingImpl.V);
                MaterialButton materialButton4 = (MaterialButton) objArrP20[22];
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrP20[1];
                MaterialButton materialButton5 = (MaterialButton) objArrP20[10];
                SquareMaterialCardView squareMaterialCardView = (SquareMaterialCardView) objArrP20[12];
                SquareMaterialCardView squareMaterialCardView2 = (SquareMaterialCardView) objArrP20[14];
                SquareMaterialCardView squareMaterialCardView3 = (SquareMaterialCardView) objArrP20[16];
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrP20[0];
                MotoBudsImageView motoBudsImageView = (MotoBudsImageView) objArrP20[13];
                MotoBudsImageView motoBudsImageView2 = (MotoBudsImageView) objArrP20[15];
                MotoBudsImageView motoBudsImageView3 = (MotoBudsImageView) objArrP20[17];
                MotoBudsImageView motoBudsImageView4 = (MotoBudsImageView) objArrP20[9];
                LinearLayout linearLayout2 = (LinearLayout) objArrP20[8];
                LinearLayout linearLayout3 = (LinearLayout) objArrP20[7];
                LinearLayout linearLayout4 = (LinearLayout) objArrP20[11];
                LinearLayout linearLayout5 = (LinearLayout) objArrP20[19];
                LinearLayout linearLayout6 = (LinearLayout) objArrP20[3];
                FragmentDashboardBindingImpl fragmentDashboardBindingImpl = new FragmentDashboardBindingImpl(dataBindingComponent, view, materialButton4, appCompatImageView2, materialButton5, squareMaterialCardView, squareMaterialCardView2, squareMaterialCardView3, constraintLayout6, motoBudsImageView, motoBudsImageView2, motoBudsImageView3, motoBudsImageView4, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, (AutoScaleTextView) objArrP20[21], (AppCompatTextView) objArrP20[6], (AppCompatTextView) objArrP20[5], (AutoScaleTextView) objArrP20[20], (View) objArrP20[18]);
                fragmentDashboardBindingImpl.U = -1L;
                fragmentDashboardBindingImpl.F.setTag(null);
                view.setTag(R.id.dataBinding, fragmentDashboardBindingImpl);
                fragmentDashboardBindingImpl.n();
                return fragmentDashboardBindingImpl;
            case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                if (!"layout/fragment_device_paired_set_up_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_device_paired_set_up is invalid. Received: "));
                    return null;
                }
                Object[] objArrP21 = ViewDataBinding.p(dataBindingComponent, view, 4, FragmentDevicePairedSetUpBindingImpl.D, null);
                FragmentDevicePairedSetUpBindingImpl fragmentDevicePairedSetUpBindingImpl = new FragmentDevicePairedSetUpBindingImpl(dataBindingComponent, view, (LayoutConnectSuccessBinding) objArrP21[1], (LayoutWearingInstructionBinding) objArrP21[2], (LayoutWelcomeScreenBinding) objArrP21[3]);
                fragmentDevicePairedSetUpBindingImpl.C = -1L;
                LayoutConnectSuccessBinding layoutConnectSuccessBinding = fragmentDevicePairedSetUpBindingImpl.z;
                if (layoutConnectSuccessBinding != null) {
                    layoutConnectSuccessBinding.p = fragmentDevicePairedSetUpBindingImpl;
                }
                ((ConstraintLayout) objArrP21[0]).setTag(null);
                LayoutWearingInstructionBinding layoutWearingInstructionBinding = fragmentDevicePairedSetUpBindingImpl.A;
                if (layoutWearingInstructionBinding != null) {
                    layoutWearingInstructionBinding.p = fragmentDevicePairedSetUpBindingImpl;
                }
                LayoutWelcomeScreenBinding layoutWelcomeScreenBinding = fragmentDevicePairedSetUpBindingImpl.B;
                if (layoutWelcomeScreenBinding != null) {
                    layoutWelcomeScreenBinding.p = fragmentDevicePairedSetUpBindingImpl;
                }
                view.setTag(R.id.dataBinding, fragmentDevicePairedSetUpBindingImpl);
                fragmentDevicePairedSetUpBindingImpl.n();
                return fragmentDevicePairedSetUpBindingImpl;
            case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                if (!"layout/fragment_devices_list_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_devices_list is invalid. Received: "));
                    return null;
                }
                Object[] objArrP22 = ViewDataBinding.p(dataBindingComponent, view, 2, null, FragmentDevicesListBindingImpl.B);
                FragmentDevicesListBindingImpl fragmentDevicesListBindingImpl = new FragmentDevicesListBindingImpl(dataBindingComponent, view, (RecyclerView) objArrP22[1]);
                fragmentDevicesListBindingImpl.A = -1L;
                ((ConstraintLayout) objArrP22[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentDevicesListBindingImpl);
                fragmentDevicesListBindingImpl.n();
                return fragmentDevicesListBindingImpl;
            case 38:
                if ("layout/fragment_equalizer_0".equals(obj)) {
                    return new FragmentEqualizerBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_equalizer is invalid. Received: "));
                return null;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                if (!"layout/fragment_find_my_device_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_find_my_device is invalid. Received: "));
                    return null;
                }
                Object[] objArrP23 = ViewDataBinding.p(dataBindingComponent, view, 4, null, FragmentFindMyDeviceBindingImpl.E);
                FragmentFindMyDeviceBindingImpl fragmentFindMyDeviceBindingImpl = new FragmentFindMyDeviceBindingImpl(dataBindingComponent, view, (MaterialCardView) objArrP23[1], (Button) objArrP23[3], (MaterialSwitch) objArrP23[2]);
                fragmentFindMyDeviceBindingImpl.D = -1L;
                ((ConstraintLayout) objArrP23[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentFindMyDeviceBindingImpl);
                fragmentFindMyDeviceBindingImpl.n();
                return fragmentFindMyDeviceBindingImpl;
            case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                if ("layout/fragment_find_my_earbuds_0".equals(obj)) {
                    return new FragmentFindMyEarbudsBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_find_my_earbuds is invalid. Received: "));
                return null;
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                if (!"layout/fragment_firmware_update_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_firmware_update is invalid. Received: "));
                    return null;
                }
                Object[] objArrP24 = ViewDataBinding.p(dataBindingComponent, view, 18, FragmentFirmwareUpdateBindingImpl.Q, FragmentFirmwareUpdateBindingImpl.R);
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrP24[12];
                MarqueeMaterialButton marqueeMaterialButton = (MarqueeMaterialButton) objArrP24[13];
                LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrP24[11];
                MarqueeMaterialButton marqueeMaterialButton2 = (MarqueeMaterialButton) objArrP24[15];
                LayoutFirmwareAvailableBinding layoutFirmwareAvailableBinding = (LayoutFirmwareAvailableBinding) objArrP24[4];
                LayoutFirmwareCheckBinding layoutFirmwareCheckBinding = (LayoutFirmwareCheckBinding) objArrP24[3];
                LayoutFirmwareFailBinding layoutFirmwareFailBinding = (LayoutFirmwareFailBinding) objArrP24[6];
                LayoutFirmwareInstallingBinding layoutFirmwareInstallingBinding = (LayoutFirmwareInstallingBinding) objArrP24[5];
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrP24[0];
                TextView textView8 = (TextView) objArrP24[9];
                TextView textView9 = (TextView) objArrP24[10];
                LayoutNoFirmwareBinding layoutNoFirmwareBinding = (LayoutNoFirmwareBinding) objArrP24[2];
                FragmentFirmwareUpdateBindingImpl fragmentFirmwareUpdateBindingImpl = new FragmentFirmwareUpdateBindingImpl(dataBindingComponent, view, constraintLayout7, marqueeMaterialButton, lottieAnimationView, marqueeMaterialButton2, layoutFirmwareAvailableBinding, layoutFirmwareCheckBinding, layoutFirmwareFailBinding, layoutFirmwareInstallingBinding, constraintLayout8, textView8, textView9, layoutNoFirmwareBinding, (MaterialButton) objArrP24[16], (ConstraintLayout) objArrP24[1], (MarqueeMaterialButton) objArrP24[14]);
                fragmentFirmwareUpdateBindingImpl.P = -1L;
                LayoutFirmwareAvailableBinding layoutFirmwareAvailableBinding2 = fragmentFirmwareUpdateBindingImpl.D;
                if (layoutFirmwareAvailableBinding2 != null) {
                    layoutFirmwareAvailableBinding2.p = fragmentFirmwareUpdateBindingImpl;
                }
                LayoutFirmwareCheckBinding layoutFirmwareCheckBinding2 = fragmentFirmwareUpdateBindingImpl.E;
                if (layoutFirmwareCheckBinding2 != null) {
                    layoutFirmwareCheckBinding2.p = fragmentFirmwareUpdateBindingImpl;
                }
                LayoutFirmwareFailBinding layoutFirmwareFailBinding2 = fragmentFirmwareUpdateBindingImpl.F;
                if (layoutFirmwareFailBinding2 != null) {
                    layoutFirmwareFailBinding2.p = fragmentFirmwareUpdateBindingImpl;
                }
                LayoutFirmwareInstallingBinding layoutFirmwareInstallingBinding2 = fragmentFirmwareUpdateBindingImpl.G;
                if (layoutFirmwareInstallingBinding2 != null) {
                    layoutFirmwareInstallingBinding2.p = fragmentFirmwareUpdateBindingImpl;
                }
                fragmentFirmwareUpdateBindingImpl.H.setTag(null);
                LayoutNoFirmwareBinding layoutNoFirmwareBinding2 = fragmentFirmwareUpdateBindingImpl.K;
                if (layoutNoFirmwareBinding2 != null) {
                    layoutNoFirmwareBinding2.p = fragmentFirmwareUpdateBindingImpl;
                }
                fragmentFirmwareUpdateBindingImpl.M.setTag(null);
                view.setTag(R.id.dataBinding, fragmentFirmwareUpdateBindingImpl);
                fragmentFirmwareUpdateBindingImpl.n();
                return fragmentFirmwareUpdateBindingImpl;
            case 42:
                if (!"layout/fragment_fit_test_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_fit_test is invalid. Received: "));
                    return null;
                }
                Object[] objArrP25 = ViewDataBinding.p(dataBindingComponent, view, 13, null, FragmentFitTestBindingImpl.J);
                MaterialButton materialButton6 = (MaterialButton) objArrP25[12];
                AutoScaleTextView autoScaleTextView = (AutoScaleTextView) objArrP25[8];
                MotoBudsImageView motoBudsImageView5 = (MotoBudsImageView) objArrP25[1];
                ImageView imageView = (ImageView) objArrP25[2];
                FragmentFitTestBindingImpl fragmentFitTestBindingImpl = new FragmentFitTestBindingImpl(dataBindingComponent, view, materialButton6, autoScaleTextView, motoBudsImageView5, imageView, (MotoBudsImageView) objArrP25[3], (ImageView) objArrP25[4], (MaterialButton) objArrP25[11], (MaterialButton) objArrP25[10]);
                fragmentFitTestBindingImpl.I = -1L;
                fragmentFitTestBindingImpl.B.setTag(null);
                fragmentFitTestBindingImpl.C.setTag(null);
                ((ConstraintLayout) objArrP25[0]).setTag(null);
                fragmentFitTestBindingImpl.D.setTag(null);
                fragmentFitTestBindingImpl.E.setTag(null);
                view.setTag(R.id.dataBinding, fragmentFitTestBindingImpl);
                fragmentFitTestBindingImpl.n();
                return fragmentFitTestBindingImpl;
            case 43:
                if (!"layout/fragment_force_ota_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_force_ota is invalid. Received: "));
                    return null;
                }
                Object[] objArrP26 = ViewDataBinding.p(dataBindingComponent, view, 8, null, FragmentForceOtaBindingImpl.D);
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrP26[1];
                MaterialButton materialButton7 = (MaterialButton) objArrP26[7];
                FragmentForceOtaBindingImpl fragmentForceOtaBindingImpl = new FragmentForceOtaBindingImpl(dataBindingComponent, view, appCompatTextView2, materialButton7);
                fragmentForceOtaBindingImpl.C = -1L;
                fragmentForceOtaBindingImpl.z.setTag(null);
                ((NestedScrollView) objArrP26[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentForceOtaBindingImpl);
                fragmentForceOtaBindingImpl.n();
                return fragmentForceOtaBindingImpl;
            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                if (!"layout/fragment_gesture_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_gesture is invalid. Received: "));
                    return null;
                }
                Object[] objArrP27 = ViewDataBinding.p(dataBindingComponent, view, 4, FragmentGestureBindingImpl.E, FragmentGestureBindingImpl.F);
                FragmentGestureBindingImpl fragmentGestureBindingImpl = new FragmentGestureBindingImpl(dataBindingComponent, view, (ConstraintLayout) objArrP27[0], (LayoutBudsGestureBinding) objArrP27[1], (TabLayout) objArrP27[2], (ViewPager2) objArrP27[3]);
                fragmentGestureBindingImpl.D = -1L;
                fragmentGestureBindingImpl.z.setTag(null);
                LayoutBudsGestureBinding layoutBudsGestureBinding = fragmentGestureBindingImpl.A;
                if (layoutBudsGestureBinding != null) {
                    layoutBudsGestureBinding.p = fragmentGestureBindingImpl;
                }
                view.setTag(R.id.dataBinding, fragmentGestureBindingImpl);
                fragmentGestureBindingImpl.n();
                return fragmentGestureBindingImpl;
            case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                if (!"layout/fragment_gesture_controls_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_gesture_controls is invalid. Received: "));
                    return null;
                }
                Object[] objArrP28 = ViewDataBinding.p(dataBindingComponent, view, 7, null, FragmentGestureControlsBindingImpl.G);
                FragmentGestureControlsBindingImpl fragmentGestureControlsBindingImpl = new FragmentGestureControlsBindingImpl(dataBindingComponent, view, (CustomSwitchCardView) objArrP28[5], (CustomSwitchCardView) objArrP28[2], (CustomSwitchCardView) objArrP28[6], (CustomSwitchCardView) objArrP28[4], (CustomSwitchCardView) objArrP28[1], (CustomSwitchCardView) objArrP28[3]);
                fragmentGestureControlsBindingImpl.F = -1L;
                ((NestedScrollView) objArrP28[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentGestureControlsBindingImpl);
                fragmentGestureControlsBindingImpl.n();
                return fragmentGestureControlsBindingImpl;
            case 46:
                if (!"layout/fragment_gesture_menu_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_gesture_menu is invalid. Received: "));
                    return null;
                }
                Object[] objArrP29 = ViewDataBinding.p(dataBindingComponent, view, 3, null, FragmentGestureMenuBindingImpl.C);
                FragmentGestureMenuBindingImpl fragmentGestureMenuBindingImpl = new FragmentGestureMenuBindingImpl(dataBindingComponent, view, (LinearLayoutCompat) objArrP29[2], (LinearLayoutCompat) objArrP29[1]);
                fragmentGestureMenuBindingImpl.B = -1L;
                ((NestedScrollView) objArrP29[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentGestureMenuBindingImpl);
                fragmentGestureMenuBindingImpl.n();
                return fragmentGestureMenuBindingImpl;
            case 47:
                if (!"layout/fragment_gesture_nod_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_gesture_nod is invalid. Received: "));
                    return null;
                }
                Object[] objArrP30 = ViewDataBinding.p(dataBindingComponent, view, 7, null, FragmentGestureNodBindingImpl.F);
                CustomSwitchCardView customSwitchCardView = (CustomSwitchCardView) objArrP30[6];
                CustomSwitchCardView customSwitchCardView2 = (CustomSwitchCardView) objArrP30[5];
                CustomSwitchCardView customSwitchCardView3 = (CustomSwitchCardView) objArrP30[4];
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) objArrP30[2];
                LinearLayout linearLayout7 = (LinearLayout) objArrP30[1];
                FragmentGestureNodBindingImpl fragmentGestureNodBindingImpl = new FragmentGestureNodBindingImpl(dataBindingComponent, view, customSwitchCardView, customSwitchCardView2, customSwitchCardView3, lottieAnimationView2, linearLayout7);
                fragmentGestureNodBindingImpl.E = -1L;
                ((NestedScrollView) objArrP30[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentGestureNodBindingImpl);
                fragmentGestureNodBindingImpl.n();
                return fragmentGestureNodBindingImpl;
            case WindowInsetsSides.e /* 48 */:
                if (!"layout/fragment_gesture_tutorial_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_gesture_tutorial is invalid. Received: "));
                    return null;
                }
                Object[] objArrP31 = ViewDataBinding.p(dataBindingComponent, view, 14, null, FragmentGestureTutorialBindingImpl.N);
                MotoBudsAnimationView motoBudsAnimationView = (MotoBudsAnimationView) objArrP31[1];
                MaterialButton materialButton8 = (MaterialButton) objArrP31[12];
                MaterialButton materialButton9 = (MaterialButton) objArrP31[13];
                MaterialButton materialButton10 = (MaterialButton) objArrP31[11];
                NestedScrollView nestedScrollView = (NestedScrollView) objArrP31[6];
                NestedScrollView nestedScrollView2 = (NestedScrollView) objArrP31[2];
                FragmentGestureTutorialBindingImpl fragmentGestureTutorialBindingImpl = new FragmentGestureTutorialBindingImpl(dataBindingComponent, view, motoBudsAnimationView, materialButton8, materialButton9, materialButton10, nestedScrollView, nestedScrollView2, (LottieAnimationView) objArrP31[7], (LinearLayout) objArrP31[3], (TextView) objArrP31[4], (TextView) objArrP31[9], (TextView) objArrP31[8], (ViewPager) objArrP31[5]);
                fragmentGestureTutorialBindingImpl.M = -1L;
                fragmentGestureTutorialBindingImpl.z.setTag(null);
                ((ConstraintLayout) objArrP31[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentGestureTutorialBindingImpl);
                fragmentGestureTutorialBindingImpl.n();
                return fragmentGestureTutorialBindingImpl;
            case 49:
                if (!"layout/fragment_nod_gesture_tutorial_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_nod_gesture_tutorial is invalid. Received: "));
                    return null;
                }
                Object[] objArrP32 = ViewDataBinding.p(dataBindingComponent, view, 14, null, FragmentNodGestureTutorialBindingImpl.N);
                MaterialButton materialButton11 = (MaterialButton) objArrP32[12];
                MaterialButton materialButton12 = (MaterialButton) objArrP32[11];
                ImageView imageView2 = (ImageView) objArrP32[9];
                FragmentNodGestureTutorialBindingImpl fragmentNodGestureTutorialBindingImpl = new FragmentNodGestureTutorialBindingImpl(dataBindingComponent, view, materialButton11, materialButton12, imageView2, (NestedScrollView) objArrP32[1], (TextView) objArrP32[8], (MaterialButton) objArrP32[13], (FrameLayout) objArrP32[2], (LinearLayout) objArrP32[7], (LottieAnimationView) objArrP32[4], (ConstraintLayout) objArrP32[0], (WebpAnimationView) objArrP32[3], (TextView) objArrP32[6], (TextView) objArrP32[5]);
                fragmentNodGestureTutorialBindingImpl.M = -1L;
                fragmentNodGestureTutorialBindingImpl.I.setTag(null);
                view.setTag(R.id.dataBinding, fragmentNodGestureTutorialBindingImpl);
                fragmentNodGestureTutorialBindingImpl.n();
                return fragmentNodGestureTutorialBindingImpl;
            case 50:
                if (!"layout/fragment_oboe_tutorial_main_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_oboe_tutorial_main is invalid. Received: "));
                    return null;
                }
                Object[] objArrP33 = ViewDataBinding.p(dataBindingComponent, view, 21, null, FragmentOboeTutorialMainBindingImpl.R);
                LottieAnimationView lottieAnimationView3 = (LottieAnimationView) objArrP33[11];
                MaterialButton materialButton13 = (MaterialButton) objArrP33[19];
                MaterialButton materialButton14 = (MaterialButton) objArrP33[20];
                MaterialButton materialButton15 = (MaterialButton) objArrP33[18];
                NestedScrollView nestedScrollView3 = (NestedScrollView) objArrP33[14];
                NestedScrollView nestedScrollView4 = (NestedScrollView) objArrP33[3];
                LottieAnimationView lottieAnimationView4 = (LottieAnimationView) objArrP33[15];
                MotoBudsImageView motoBudsImageView6 = (MotoBudsImageView) objArrP33[1];
                ImageView imageView3 = (ImageView) objArrP33[10];
                MotoBudsImageView motoBudsImageView7 = (MotoBudsImageView) objArrP33[2];
                LinearLayout linearLayout8 = (LinearLayout) objArrP33[4];
                FragmentOboeTutorialMainBindingImpl fragmentOboeTutorialMainBindingImpl = new FragmentOboeTutorialMainBindingImpl(dataBindingComponent, view, lottieAnimationView3, materialButton13, materialButton14, materialButton15, nestedScrollView3, nestedScrollView4, lottieAnimationView4, motoBudsImageView6, imageView3, motoBudsImageView7, linearLayout8, (RelativeLayout) objArrP33[9], (TextView) objArrP33[8], (TextView) objArrP33[12], (TextView) objArrP33[17], (TextView) objArrP33[16]);
                fragmentOboeTutorialMainBindingImpl.Q = -1L;
                fragmentOboeTutorialMainBindingImpl.G.setTag(null);
                fragmentOboeTutorialMainBindingImpl.I.setTag(null);
                ((LinearLayout) objArrP33[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentOboeTutorialMainBindingImpl);
                fragmentOboeTutorialMainBindingImpl.n();
                return fragmentOboeTutorialMainBindingImpl;
            default:
                return null;
        }
    }

    public static ViewDataBinding e(DataBindingComponent dataBindingComponent, View view, int i, Object obj) {
        switch (i) {
            case 51:
                if ("layout/fragment_oboe_tutorial_start_0".equals(obj)) {
                    return new FragmentOboeTutorialStartBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_oboe_tutorial_start is invalid. Received: "));
                return null;
            case 52:
                if ("layout/fragment_oob_ota_0".equals(obj)) {
                    return new FragmentOobOtaBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_oob_ota is invalid. Received: "));
                return null;
            case 53:
                if ("layout/fragment_open_source_0".equals(obj)) {
                    return new FragmentOpenSourceBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_open_source is invalid. Received: "));
                return null;
            case 54:
                if ("layout/fragment_others_0".equals(obj)) {
                    return new FragmentOthersBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_others is invalid. Received: "));
                return null;
            case 55:
                if ("layout/fragment_pair_device_page_0".equals(obj)) {
                    return new FragmentPairDevicePageBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_pair_device_page is invalid. Received: "));
                return null;
            case 56:
                if ("layout/fragment_sc_bottom_sheet_0".equals(obj)) {
                    return new FragmentScBottomSheetBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_sc_bottom_sheet is invalid. Received: "));
                return null;
            case 57:
                if ("layout/fragment_send_bug_0".equals(obj)) {
                    return new FragmentSendBugBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_send_bug is invalid. Received: "));
                return null;
            case 58:
                if ("layout/fragment_set_up_0".equals(obj)) {
                    return new FragmentSetUpBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_set_up is invalid. Received: "));
                return null;
            case 59:
                if ("layout/fragment_sound_0".equals(obj)) {
                    return new FragmentSoundBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_sound is invalid. Received: "));
                return null;
            case 60:
                if (!"layout/fragment_supported_buds_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_supported_buds is invalid. Received: "));
                    return null;
                }
                Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 3, null, FragmentSupportedBudsBindingImpl.C);
                RecyclerView recyclerView = (RecyclerView) objArrP[2];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrP[0];
                FragmentSupportedBudsBindingImpl fragmentSupportedBudsBindingImpl = new FragmentSupportedBudsBindingImpl(dataBindingComponent, view, recyclerView, constraintLayout);
                fragmentSupportedBudsBindingImpl.B = -1L;
                fragmentSupportedBudsBindingImpl.A.setTag(null);
                view.setTag(R.id.dataBinding, fragmentSupportedBudsBindingImpl);
                fragmentSupportedBudsBindingImpl.n();
                return fragmentSupportedBudsBindingImpl;
            case 61:
                if (!"layout/fragment_supported_buds_bottom_sheet_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_supported_buds_bottom_sheet is invalid. Received: "));
                    return null;
                }
                Object[] objArrP2 = ViewDataBinding.p(dataBindingComponent, view, 5, null, FragmentSupportedBudsBottomSheetBindingImpl.C);
                ImageView imageView = (ImageView) objArrP2[2];
                RecyclerView recyclerView2 = (RecyclerView) objArrP2[4];
                FragmentSupportedBudsBottomSheetBindingImpl fragmentSupportedBudsBottomSheetBindingImpl = new FragmentSupportedBudsBottomSheetBindingImpl(dataBindingComponent, view, imageView, recyclerView2);
                fragmentSupportedBudsBottomSheetBindingImpl.B = -1L;
                ((ScrollView) objArrP2[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentSupportedBudsBottomSheetBindingImpl);
                fragmentSupportedBudsBottomSheetBindingImpl.n();
                return fragmentSupportedBudsBottomSheetBindingImpl;
            case 62:
                if ("layout/fragment_tutorial_bottom_sheet_0".equals(obj)) {
                    return new FragmentTutorialBottomSheetBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for fragment_tutorial_bottom_sheet is invalid. Received: "));
                return null;
            case 63:
                if (!"layout/fragment_tutorial_container_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_tutorial_container is invalid. Received: "));
                    return null;
                }
                Object[] objArrP3 = ViewDataBinding.p(dataBindingComponent, view, 10, null, FragmentTutorialContainerBindingImpl.D);
                MaterialCardView materialCardView = (MaterialCardView) objArrP3[5];
                MarqueeMaterialButton marqueeMaterialButton = (MarqueeMaterialButton) objArrP3[9];
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrP3[2];
                FragmentTutorialContainerBindingImpl fragmentTutorialContainerBindingImpl = new FragmentTutorialContainerBindingImpl(dataBindingComponent, view, materialCardView, marqueeMaterialButton, linearLayoutCompat);
                fragmentTutorialContainerBindingImpl.C = -1L;
                ((ConstraintLayout) objArrP3[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentTutorialContainerBindingImpl);
                fragmentTutorialContainerBindingImpl.n();
                return fragmentTutorialContainerBindingImpl;
            case 64:
                if (!"layout/fragment_update_detection_bottom_sheet_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_update_detection_bottom_sheet is invalid. Received: "));
                    return null;
                }
                Object[] objArrP4 = ViewDataBinding.p(dataBindingComponent, view, 12, null, FragmentUpdateDetectionBottomSheetBindingImpl.F);
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrP4[6];
                MotoBudsButton motoBudsButton = (MotoBudsButton) objArrP4[10];
                MotoBudsButton motoBudsButton2 = (MotoBudsButton) objArrP4[11];
                AutoScaleTextView autoScaleTextView = (AutoScaleTextView) objArrP4[8];
                TextView textView = (TextView) objArrP4[7];
                FragmentUpdateDetectionBottomSheetBindingImpl fragmentUpdateDetectionBottomSheetBindingImpl = new FragmentUpdateDetectionBottomSheetBindingImpl(dataBindingComponent, view, appCompatImageView, motoBudsButton, motoBudsButton2, autoScaleTextView, textView);
                fragmentUpdateDetectionBottomSheetBindingImpl.E = -1L;
                ((ConstraintLayout) objArrP4[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentUpdateDetectionBottomSheetBindingImpl);
                fragmentUpdateDetectionBottomSheetBindingImpl.n();
                return fragmentUpdateDetectionBottomSheetBindingImpl;
            case 65:
                if (!"layout/fragment_user_app_rating_bottom_sheet_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for fragment_user_app_rating_bottom_sheet is invalid. Received: "));
                    return null;
                }
                Object[] objArrP5 = ViewDataBinding.p(dataBindingComponent, view, 7, null, FragmentUserAppRatingBottomSheetBindingImpl.C);
                MotoBudsButton motoBudsButton3 = (MotoBudsButton) objArrP5[5];
                MotoBudsButton motoBudsButton4 = (MotoBudsButton) objArrP5[6];
                FragmentUserAppRatingBottomSheetBindingImpl fragmentUserAppRatingBottomSheetBindingImpl = new FragmentUserAppRatingBottomSheetBindingImpl(dataBindingComponent, view, motoBudsButton3, motoBudsButton4);
                fragmentUserAppRatingBottomSheetBindingImpl.B = -1L;
                ((ConstraintLayout) objArrP5[0]).setTag(null);
                view.setTag(R.id.dataBinding, fragmentUserAppRatingBottomSheetBindingImpl);
                fragmentUserAppRatingBottomSheetBindingImpl.n();
                return fragmentUserAppRatingBottomSheetBindingImpl;
            case 66:
                if (!"layout/geq_view_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for geq_view is invalid. Received: "));
                    return null;
                }
                Object[] objArrP6 = ViewDataBinding.p(dataBindingComponent, view, 9, null, GeqViewBindingImpl.J);
                CurveView curveView = (CurveView) objArrP6[1];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrP6[0];
                TextView textView2 = (TextView) objArrP6[7];
                TextView textView3 = (TextView) objArrP6[4];
                TextView textView4 = (TextView) objArrP6[2];
                TextView textView5 = (TextView) objArrP6[5];
                TextView textView6 = (TextView) objArrP6[8];
                GeqViewBindingImpl geqViewBindingImpl = new GeqViewBindingImpl(dataBindingComponent, view, curveView, constraintLayout2, textView2, textView3, textView4, textView5, textView6, (RecyclerView) objArrP6[6]);
                geqViewBindingImpl.I = -1L;
                geqViewBindingImpl.A.setTag(null);
                view.setTag(R.id.dataBinding, geqViewBindingImpl);
                geqViewBindingImpl.n();
                return geqViewBindingImpl;
            case 67:
                if ("layout-sw600dp-land/landing_page_layout_0".equals(obj)) {
                    Object[] objArrP7 = ViewDataBinding.p(dataBindingComponent, view, 15, null, LandingPageLayoutBindingSw600dpLandImpl.M);
                    View view2 = (View) objArrP7[10];
                    NestedScrollView nestedScrollView = (NestedScrollView) objArrP7[4];
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrP7[0];
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrP7[1];
                    View view3 = (View) objArrP7[3];
                    AppCompatTextView appCompatTextView = (AppCompatTextView) objArrP7[8];
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrP7[7];
                    View view4 = (View) objArrP7[2];
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrP7[6];
                    MaterialCardView materialCardView2 = (MaterialCardView) objArrP7[9];
                    LandingPageLayoutBindingSw600dpLandImpl landingPageLayoutBindingSw600dpLandImpl = new LandingPageLayoutBindingSw600dpLandImpl(dataBindingComponent, view, view2, nestedScrollView, constraintLayout3, appCompatImageView2, view3, appCompatTextView, appCompatTextView2, view4, appCompatImageView3, materialCardView2, (MarqueeTextView) objArrP7[12], (ConstraintLayout) objArrP7[5]);
                    landingPageLayoutBindingSw600dpLandImpl.L = -1L;
                    landingPageLayoutBindingSw600dpLandImpl.B.setTag(null);
                    view.setTag(R.id.dataBinding, landingPageLayoutBindingSw600dpLandImpl);
                    landingPageLayoutBindingSw600dpLandImpl.n();
                    return landingPageLayoutBindingSw600dpLandImpl;
                }
                if ("layout/landing_page_layout_0".equals(obj)) {
                    Object[] objArrP8 = ViewDataBinding.p(dataBindingComponent, view, 15, null, LandingPageLayoutBindingImpl.M);
                    View view5 = (View) objArrP8[10];
                    NestedScrollView nestedScrollView2 = (NestedScrollView) objArrP8[4];
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrP8[0];
                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrP8[1];
                    View view6 = (View) objArrP8[3];
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrP8[8];
                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrP8[7];
                    View view7 = (View) objArrP8[2];
                    AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrP8[6];
                    MaterialCardView materialCardView3 = (MaterialCardView) objArrP8[9];
                    LandingPageLayoutBindingImpl landingPageLayoutBindingImpl = new LandingPageLayoutBindingImpl(dataBindingComponent, view, view5, nestedScrollView2, constraintLayout4, appCompatImageView4, view6, appCompatTextView3, appCompatTextView4, view7, appCompatImageView5, materialCardView3, (MarqueeTextView) objArrP8[12], (ConstraintLayout) objArrP8[5]);
                    landingPageLayoutBindingImpl.L = -1L;
                    landingPageLayoutBindingImpl.B.setTag(null);
                    view.setTag(R.id.dataBinding, landingPageLayoutBindingImpl);
                    landingPageLayoutBindingImpl.n();
                    return landingPageLayoutBindingImpl;
                }
                if (!"layout-sw600dp/landing_page_layout_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for landing_page_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrP9 = ViewDataBinding.p(dataBindingComponent, view, 15, null, LandingPageLayoutBindingSw600dpImpl.M);
                View view8 = (View) objArrP9[10];
                NestedScrollView nestedScrollView3 = (NestedScrollView) objArrP9[4];
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrP9[0];
                AppCompatImageView appCompatImageView6 = (AppCompatImageView) objArrP9[1];
                View view9 = (View) objArrP9[3];
                AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrP9[8];
                AppCompatTextView appCompatTextView6 = (AppCompatTextView) objArrP9[7];
                View view10 = (View) objArrP9[2];
                AppCompatImageView appCompatImageView7 = (AppCompatImageView) objArrP9[6];
                MaterialCardView materialCardView4 = (MaterialCardView) objArrP9[9];
                LandingPageLayoutBindingSw600dpImpl landingPageLayoutBindingSw600dpImpl = new LandingPageLayoutBindingSw600dpImpl(dataBindingComponent, view, view8, nestedScrollView3, constraintLayout5, appCompatImageView6, view9, appCompatTextView5, appCompatTextView6, view10, appCompatImageView7, materialCardView4, (MarqueeTextView) objArrP9[12], (ConstraintLayout) objArrP9[5]);
                landingPageLayoutBindingSw600dpImpl.L = -1L;
                landingPageLayoutBindingSw600dpImpl.B.setTag(null);
                view.setTag(R.id.dataBinding, landingPageLayoutBindingSw600dpImpl);
                landingPageLayoutBindingSw600dpImpl.n();
                return landingPageLayoutBindingSw600dpImpl;
            case 68:
                if ("layout/layout_anc_0".equals(obj)) {
                    return new LayoutAncBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for layout_anc is invalid. Received: "));
                return null;
            case 69:
                if ("layout-sw600dp/layout_app_permission_0".equals(obj)) {
                    Object[] objArrP10 = ViewDataBinding.p(dataBindingComponent, view, 17, LayoutAppPermissionBindingSw600dpImpl.R, LayoutAppPermissionBindingSw600dpImpl.S);
                    LayoutAppPermissionBindingSw600dpImpl layoutAppPermissionBindingSw600dpImpl = new LayoutAppPermissionBindingSw600dpImpl(dataBindingComponent, view, (MaterialButton) objArrP10[16], (MaterialCardView) objArrP10[9], (AppCompatImageView) objArrP10[11], (LinearLayout) objArrP10[15], (ConstraintLayout) objArrP10[10], (ConstraintLayout) objArrP10[13], (LinearLayout) objArrP10[4], (ConstraintLayout) objArrP10[1], (LinearLayoutCompat) objArrP10[8], (ConstraintLayout) objArrP10[0], (NestedScrollView) objArrP10[7], (MaterialCardView) objArrP10[12], (AppCompatImageView) objArrP10[14], (TextView) objArrP10[6], (TextView) objArrP10[5], (CommonLayoutToolbarBinding) objArrP10[2], (ImageView) objArrP10[3]);
                    layoutAppPermissionBindingSw600dpImpl.Q = -1L;
                    layoutAppPermissionBindingSw600dpImpl.G.setTag(null);
                    layoutAppPermissionBindingSw600dpImpl.I.setTag(null);
                    CommonLayoutToolbarBinding commonLayoutToolbarBinding = layoutAppPermissionBindingSw600dpImpl.O;
                    if (commonLayoutToolbarBinding != null) {
                        commonLayoutToolbarBinding.p = layoutAppPermissionBindingSw600dpImpl;
                    }
                    view.setTag(R.id.dataBinding, layoutAppPermissionBindingSw600dpImpl);
                    layoutAppPermissionBindingSw600dpImpl.n();
                    return layoutAppPermissionBindingSw600dpImpl;
                }
                if (!"layout/layout_app_permission_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_app_permission is invalid. Received: "));
                    return null;
                }
                Object[] objArrP11 = ViewDataBinding.p(dataBindingComponent, view, 17, LayoutAppPermissionBindingImpl.R, LayoutAppPermissionBindingImpl.S);
                LayoutAppPermissionBindingImpl layoutAppPermissionBindingImpl = new LayoutAppPermissionBindingImpl(dataBindingComponent, view, (MaterialButton) objArrP11[16], (MaterialCardView) objArrP11[9], (AppCompatImageView) objArrP11[11], (LinearLayout) objArrP11[15], (ConstraintLayout) objArrP11[10], (ConstraintLayout) objArrP11[13], (LinearLayout) objArrP11[4], (ConstraintLayout) objArrP11[1], (LinearLayoutCompat) objArrP11[8], (ConstraintLayout) objArrP11[0], (NestedScrollView) objArrP11[7], (MaterialCardView) objArrP11[12], (AppCompatImageView) objArrP11[14], (TextView) objArrP11[6], (TextView) objArrP11[5], (CommonLayoutToolbarBinding) objArrP11[2], (ImageView) objArrP11[3]);
                layoutAppPermissionBindingImpl.Q = -1L;
                layoutAppPermissionBindingImpl.G.setTag(null);
                layoutAppPermissionBindingImpl.I.setTag(null);
                CommonLayoutToolbarBinding commonLayoutToolbarBinding2 = layoutAppPermissionBindingImpl.O;
                if (commonLayoutToolbarBinding2 != null) {
                    commonLayoutToolbarBinding2.p = layoutAppPermissionBindingImpl;
                }
                view.setTag(R.id.dataBinding, layoutAppPermissionBindingImpl);
                layoutAppPermissionBindingImpl.n();
                return layoutAppPermissionBindingImpl;
            case 70:
                if (!"layout/layout_battery_info_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_battery_info is invalid. Received: "));
                    return null;
                }
                Object[] objArrP12 = ViewDataBinding.p(dataBindingComponent, view, 9, LayoutBatteryInfoBindingImpl.I, LayoutBatteryInfoBindingImpl.J);
                AutoScaleTextView autoScaleTextView2 = (AutoScaleTextView) objArrP12[4];
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrP12[0];
                CaseOpenLayoutBinding caseOpenLayoutBinding = (CaseOpenLayoutBinding) objArrP12[1];
                LayoutBatteryInfoBindingImpl layoutBatteryInfoBindingImpl = new LayoutBatteryInfoBindingImpl(dataBindingComponent, view, autoScaleTextView2, constraintLayout6, caseOpenLayoutBinding);
                layoutBatteryInfoBindingImpl.H = -1L;
                layoutBatteryInfoBindingImpl.A.setTag(null);
                CaseOpenLayoutBinding caseOpenLayoutBinding2 = layoutBatteryInfoBindingImpl.B;
                if (caseOpenLayoutBinding2 != null) {
                    caseOpenLayoutBinding2.p = layoutBatteryInfoBindingImpl;
                }
                view.setTag(R.id.dataBinding, layoutBatteryInfoBindingImpl);
                layoutBatteryInfoBindingImpl.n();
                return layoutBatteryInfoBindingImpl;
            case 71:
                if (!"layout/layout_buds_gesture_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_buds_gesture is invalid. Received: "));
                    return null;
                }
                Object[] objArrP13 = ViewDataBinding.p(dataBindingComponent, view, 2, null, LayoutBudsGestureBindingImpl.B);
                LayoutBudsGestureBindingImpl layoutBudsGestureBindingImpl = new LayoutBudsGestureBindingImpl(dataBindingComponent, view, (MotoBudsAnimationView) objArrP13[1]);
                layoutBudsGestureBindingImpl.A = -1L;
                ((ConstraintLayout) objArrP13[0]).setTag(null);
                view.setTag(R.id.dataBinding, layoutBudsGestureBindingImpl);
                layoutBudsGestureBindingImpl.n();
                return layoutBudsGestureBindingImpl;
            case 72:
                if (!"layout/layout_cdm_permission_banner_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_cdm_permission_banner is invalid. Received: "));
                    return null;
                }
                Object[] objArrP14 = ViewDataBinding.p(dataBindingComponent, view, 6, null, LayoutCdmPermissionBannerBindingImpl.B);
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrP14[0];
                LayoutCdmPermissionBannerBindingImpl layoutCdmPermissionBannerBindingImpl = new LayoutCdmPermissionBannerBindingImpl(dataBindingComponent, view, constraintLayout7);
                layoutCdmPermissionBannerBindingImpl.A = -1L;
                layoutCdmPermissionBannerBindingImpl.z.setTag(null);
                view.setTag(R.id.dataBinding, layoutCdmPermissionBannerBindingImpl);
                layoutCdmPermissionBannerBindingImpl.n();
                return layoutCdmPermissionBannerBindingImpl;
            case 73:
                if (!"layout/layout_connect_success_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_connect_success is invalid. Received: "));
                    return null;
                }
                Object[] objArrP15 = ViewDataBinding.p(dataBindingComponent, view, 7, null, LayoutConnectSuccessBindingImpl.G);
                MotoBudsAnimationView motoBudsAnimationView = (MotoBudsAnimationView) objArrP15[1];
                AutoScaleTextView autoScaleTextView3 = (AutoScaleTextView) objArrP15[4];
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrP15[2];
                LayoutConnectSuccessBindingImpl layoutConnectSuccessBindingImpl = new LayoutConnectSuccessBindingImpl(dataBindingComponent, view, motoBudsAnimationView, autoScaleTextView3, constraintLayout8, (MarqueeMaterialButton) objArrP15[6]);
                layoutConnectSuccessBindingImpl.F = -1L;
                layoutConnectSuccessBindingImpl.z.setTag(null);
                ((NestedScrollView) objArrP15[0]).setTag(null);
                view.setTag(R.id.dataBinding, layoutConnectSuccessBindingImpl);
                layoutConnectSuccessBindingImpl.n();
                return layoutConnectSuccessBindingImpl;
            case 74:
                if ("layout/layout_connected_device_section_0".equals(obj)) {
                    return new LayoutConnectedDeviceSectionBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for layout_connected_device_section is invalid. Received: "));
                return null;
            case 75:
                if (!"layout/layout_connecting_device_progress_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_connecting_device_progress is invalid. Received: "));
                    return null;
                }
                Object[] objArrP16 = ViewDataBinding.p(dataBindingComponent, view, 5, null, LayoutConnectingDeviceProgressBindingImpl.C);
                MotoBudsImageView motoBudsImageView = (MotoBudsImageView) objArrP16[2];
                ConstraintLayout constraintLayout9 = (ConstraintLayout) objArrP16[0];
                LayoutConnectingDeviceProgressBindingImpl layoutConnectingDeviceProgressBindingImpl = new LayoutConnectingDeviceProgressBindingImpl(dataBindingComponent, view, motoBudsImageView, constraintLayout9);
                layoutConnectingDeviceProgressBindingImpl.B = -1L;
                layoutConnectingDeviceProgressBindingImpl.A.setTag(null);
                view.setTag(R.id.dataBinding, layoutConnectingDeviceProgressBindingImpl);
                layoutConnectingDeviceProgressBindingImpl.n();
                return layoutConnectingDeviceProgressBindingImpl;
            case 76:
                if (!"layout/layout_custom_dialog_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_custom_dialog is invalid. Received: "));
                    return null;
                }
                Object[] objArrP17 = ViewDataBinding.p(dataBindingComponent, view, 4, null, LayoutCustomDialogBindingImpl.B);
                LayoutCustomDialogBindingImpl layoutCustomDialogBindingImpl = new LayoutCustomDialogBindingImpl(dataBindingComponent, view, 0);
                layoutCustomDialogBindingImpl.A = -1L;
                ((NestedScrollView) objArrP17[0]).setTag(null);
                view.setTag(R.id.dataBinding, layoutCustomDialogBindingImpl);
                layoutCustomDialogBindingImpl.n();
                return layoutCustomDialogBindingImpl;
            case 77:
                if ("layout/layout_device_details_item_0".equals(obj)) {
                    return new LayoutDeviceDetailsItemBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for layout_device_details_item is invalid. Received: "));
                return null;
            case 78:
                if (!"layout/layout_earbud_connection_status_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_earbud_connection_status is invalid. Received: "));
                    return null;
                }
                Object[] objArrP18 = ViewDataBinding.p(dataBindingComponent, view, 7, null, LayoutEarbudConnectionStatusBindingImpl.B);
                LayoutEarbudConnectionStatusBindingImpl layoutEarbudConnectionStatusBindingImpl = new LayoutEarbudConnectionStatusBindingImpl(dataBindingComponent, view, (TextView) objArrP18[1]);
                layoutEarbudConnectionStatusBindingImpl.A = -1L;
                ((ConstraintLayout) objArrP18[0]).setTag(null);
                layoutEarbudConnectionStatusBindingImpl.z.setTag(null);
                view.setTag(R.id.dataBinding, layoutEarbudConnectionStatusBindingImpl);
                layoutEarbudConnectionStatusBindingImpl.n();
                return layoutEarbudConnectionStatusBindingImpl;
            case 79:
                if (!"layout/layout_failed_to_connect_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_failed_to_connect is invalid. Received: "));
                    return null;
                }
                Object[] objArrP19 = ViewDataBinding.p(dataBindingComponent, view, 4, null, LayoutFailedToConnectBindingImpl.D);
                MaterialButton materialButton = (MaterialButton) objArrP19[2];
                MaterialButton materialButton2 = (MaterialButton) objArrP19[3];
                ConstraintLayout constraintLayout10 = (ConstraintLayout) objArrP19[0];
                LayoutFailedToConnectBindingImpl layoutFailedToConnectBindingImpl = new LayoutFailedToConnectBindingImpl(dataBindingComponent, view, materialButton, materialButton2, constraintLayout10);
                layoutFailedToConnectBindingImpl.C = -1L;
                layoutFailedToConnectBindingImpl.B.setTag(null);
                view.setTag(R.id.dataBinding, layoutFailedToConnectBindingImpl);
                layoutFailedToConnectBindingImpl.n();
                return layoutFailedToConnectBindingImpl;
            case 80:
                if (!"layout/layout_firmware_available_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_firmware_available is invalid. Received: "));
                    return null;
                }
                Object[] objArrP20 = ViewDataBinding.p(dataBindingComponent, view, 11, null, LayoutFirmwareAvailableBindingImpl.F);
                TextView textView7 = (TextView) objArrP20[3];
                TextView textView8 = (TextView) objArrP20[1];
                TextView textView9 = (TextView) objArrP20[8];
                TextView textView10 = (TextView) objArrP20[6];
                LayoutFirmwareAvailableBindingImpl layoutFirmwareAvailableBindingImpl = new LayoutFirmwareAvailableBindingImpl(dataBindingComponent, view, textView7, textView8, textView9, textView10);
                layoutFirmwareAvailableBindingImpl.E = -1L;
                ((ConstraintLayout) objArrP20[0]).setTag(null);
                layoutFirmwareAvailableBindingImpl.A.setTag(null);
                view.setTag(R.id.dataBinding, layoutFirmwareAvailableBindingImpl);
                layoutFirmwareAvailableBindingImpl.n();
                return layoutFirmwareAvailableBindingImpl;
            case 81:
                if (!"layout/layout_firmware_available_info_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_firmware_available_info is invalid. Received: "));
                    return null;
                }
                Object[] objArrP21 = ViewDataBinding.p(dataBindingComponent, view, 6, null, LayoutFirmwareAvailableInfoBindingImpl.C);
                CardView cardView = (CardView) objArrP21[0];
                AppCompatTextView appCompatTextView7 = (AppCompatTextView) objArrP21[1];
                LayoutFirmwareAvailableInfoBindingImpl layoutFirmwareAvailableInfoBindingImpl = new LayoutFirmwareAvailableInfoBindingImpl(dataBindingComponent, view, cardView, appCompatTextView7);
                layoutFirmwareAvailableInfoBindingImpl.B = -1L;
                layoutFirmwareAvailableInfoBindingImpl.z.setTag(null);
                layoutFirmwareAvailableInfoBindingImpl.A.setTag(null);
                view.setTag(R.id.dataBinding, layoutFirmwareAvailableInfoBindingImpl);
                layoutFirmwareAvailableInfoBindingImpl.n();
                return layoutFirmwareAvailableInfoBindingImpl;
            case 82:
                if (!"layout/layout_firmware_check_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_firmware_check is invalid. Received: "));
                    return null;
                }
                Object[] objArrP22 = ViewDataBinding.p(dataBindingComponent, view, 5, null, LayoutFirmwareCheckBindingImpl.C);
                TextView textView11 = (TextView) objArrP22[1];
                LayoutFirmwareCheckBindingImpl layoutFirmwareCheckBindingImpl = new LayoutFirmwareCheckBindingImpl(dataBindingComponent, view, textView11);
                layoutFirmwareCheckBindingImpl.B = -1L;
                layoutFirmwareCheckBindingImpl.z.setTag(null);
                ((ConstraintLayout) objArrP22[0]).setTag(null);
                view.setTag(R.id.dataBinding, layoutFirmwareCheckBindingImpl);
                layoutFirmwareCheckBindingImpl.n();
                return layoutFirmwareCheckBindingImpl;
            case 83:
                if (!"layout/layout_firmware_fail_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_firmware_fail is invalid. Received: "));
                    return null;
                }
                Object[] objArrP23 = ViewDataBinding.p(dataBindingComponent, view, 9, null, LayoutFirmwareFailBindingImpl.C);
                TextView textView12 = (TextView) objArrP23[1];
                TextView textView13 = (TextView) objArrP23[6];
                LayoutFirmwareFailBindingImpl layoutFirmwareFailBindingImpl = new LayoutFirmwareFailBindingImpl(dataBindingComponent, view, textView12, textView13);
                layoutFirmwareFailBindingImpl.B = -1L;
                layoutFirmwareFailBindingImpl.z.setTag(null);
                ((ConstraintLayout) objArrP23[0]).setTag(null);
                view.setTag(R.id.dataBinding, layoutFirmwareFailBindingImpl);
                layoutFirmwareFailBindingImpl.n();
                return layoutFirmwareFailBindingImpl;
            case 84:
                if (!"layout/layout_firmware_installing_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_firmware_installing is invalid. Received: "));
                    return null;
                }
                Object[] objArrP24 = ViewDataBinding.p(dataBindingComponent, view, 14, null, LayoutFirmwareInstallingBindingImpl.I);
                TextView textView14 = (TextView) objArrP24[3];
                TextView textView15 = (TextView) objArrP24[8];
                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) objArrP24[7];
                TextView textView16 = (TextView) objArrP24[1];
                TextView textView17 = (TextView) objArrP24[11];
                TextView textView18 = (TextView) objArrP24[9];
                FrameLayout frameLayout = (FrameLayout) objArrP24[6];
                LayoutFirmwareInstallingBindingImpl layoutFirmwareInstallingBindingImpl = new LayoutFirmwareInstallingBindingImpl(dataBindingComponent, view, textView14, textView15, circularProgressIndicator, textView16, textView17, textView18, frameLayout);
                layoutFirmwareInstallingBindingImpl.H = -1L;
                ((ConstraintLayout) objArrP24[0]).setTag(null);
                layoutFirmwareInstallingBindingImpl.C.setTag(null);
                view.setTag(R.id.dataBinding, layoutFirmwareInstallingBindingImpl);
                layoutFirmwareInstallingBindingImpl.n();
                return layoutFirmwareInstallingBindingImpl;
            case 85:
                if (!"layout/layout_home_toolbar_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_home_toolbar is invalid. Received: "));
                    return null;
                }
                Object[] objArrP25 = ViewDataBinding.p(dataBindingComponent, view, 4, null, LayoutHomeToolbarBindingImpl.E);
                LayoutHomeToolbarBindingImpl layoutHomeToolbarBindingImpl = new LayoutHomeToolbarBindingImpl(dataBindingComponent, view, (CollapsingToolbarLayout) objArrP25[1], (MaterialToolbar) objArrP25[2], (AppCompatImageView) objArrP25[3], (AppBarLayout) objArrP25[0]);
                layoutHomeToolbarBindingImpl.D = -1L;
                layoutHomeToolbarBindingImpl.C.setTag(null);
                view.setTag(R.id.dataBinding, layoutHomeToolbarBindingImpl);
                layoutHomeToolbarBindingImpl.n();
                return layoutHomeToolbarBindingImpl;
            case 86:
                if (!"layout/layout_live_translation_banner_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_live_translation_banner is invalid. Received: "));
                    return null;
                }
                Object[] objArrP26 = ViewDataBinding.p(dataBindingComponent, view, 5, null, LayoutLiveTranslationBannerBindingImpl.B);
                ConstraintLayout constraintLayout11 = (ConstraintLayout) objArrP26[0];
                LayoutLiveTranslationBannerBindingImpl layoutLiveTranslationBannerBindingImpl = new LayoutLiveTranslationBannerBindingImpl(dataBindingComponent, view, constraintLayout11);
                layoutLiveTranslationBannerBindingImpl.A = -1L;
                layoutLiveTranslationBannerBindingImpl.z.setTag(null);
                view.setTag(R.id.dataBinding, layoutLiveTranslationBannerBindingImpl);
                layoutLiveTranslationBannerBindingImpl.n();
                return layoutLiveTranslationBannerBindingImpl;
            case 87:
                if (!"layout/layout_material_toolbar_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_material_toolbar is invalid. Received: "));
                    return null;
                }
                Object[] objArrP27 = ViewDataBinding.p(dataBindingComponent, view, 7, null, LayoutMaterialToolbarBindingImpl.H);
                LayoutMaterialToolbarBindingImpl layoutMaterialToolbarBindingImpl = new LayoutMaterialToolbarBindingImpl(dataBindingComponent, view, (LinearLayout) objArrP27[4], (AutoScaleTextView) objArrP27[2], (CollapsingToolbarLayout) objArrP27[1], (MaterialToolbar) objArrP27[3], (AppCompatImageView) objArrP27[6], (AppBarLayout) objArrP27[0], (AppCompatImageView) objArrP27[5]);
                layoutMaterialToolbarBindingImpl.G = -1L;
                layoutMaterialToolbarBindingImpl.E.setTag(null);
                view.setTag(R.id.dataBinding, layoutMaterialToolbarBindingImpl);
                layoutMaterialToolbarBindingImpl.n();
                return layoutMaterialToolbarBindingImpl;
            case 88:
                if (!"layout/layout_no_firmware_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_no_firmware is invalid. Received: "));
                    return null;
                }
                Object[] objArrP28 = ViewDataBinding.p(dataBindingComponent, view, 6, null, LayoutNoFirmwareBindingImpl.D);
                TextView textView19 = (TextView) objArrP28[1];
                TextView textView20 = (TextView) objArrP28[2];
                LayoutNoFirmwareBindingImpl layoutNoFirmwareBindingImpl = new LayoutNoFirmwareBindingImpl(dataBindingComponent, view, textView19, textView20);
                layoutNoFirmwareBindingImpl.C = -1L;
                layoutNoFirmwareBindingImpl.z.setTag(null);
                layoutNoFirmwareBindingImpl.A.setTag(null);
                ((ConstraintLayout) objArrP28[0]).setTag(null);
                view.setTag(R.id.dataBinding, layoutNoFirmwareBindingImpl);
                layoutNoFirmwareBindingImpl.n();
                return layoutNoFirmwareBindingImpl;
            case 89:
                if (!"layout/layout_page_slider_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_page_slider is invalid. Received: "));
                    return null;
                }
                Object[] objArrP29 = ViewDataBinding.p(dataBindingComponent, view, 4, null, LayoutPageSliderBindingImpl.B);
                LayoutPageSliderBindingImpl layoutPageSliderBindingImpl = new LayoutPageSliderBindingImpl(dataBindingComponent, view, 0);
                layoutPageSliderBindingImpl.A = -1L;
                ((LinearLayout) objArrP29[0]).setTag(null);
                view.setTag(R.id.dataBinding, layoutPageSliderBindingImpl);
                layoutPageSliderBindingImpl.n();
                return layoutPageSliderBindingImpl;
            case 90:
                if (!"layout/layout_pair_device_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_pair_device is invalid. Received: "));
                    return null;
                }
                Object[] objArrP30 = ViewDataBinding.p(dataBindingComponent, view, 11, null, LayoutPairDeviceBindingImpl.B);
                LayoutPairDeviceBindingImpl layoutPairDeviceBindingImpl = new LayoutPairDeviceBindingImpl(dataBindingComponent, view, 0);
                layoutPairDeviceBindingImpl.A = -1L;
                ((ConstraintLayout) objArrP30[0]).setTag(null);
                view.setTag(R.id.dataBinding, layoutPairDeviceBindingImpl);
                layoutPairDeviceBindingImpl.n();
                return layoutPairDeviceBindingImpl;
            case 91:
                if (!"layout/layout_scan_device_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_scan_device is invalid. Received: "));
                    return null;
                }
                Object[] objArrP31 = ViewDataBinding.p(dataBindingComponent, view, 7, null, LayoutScanDeviceBindingImpl.I);
                LayoutScanDeviceBindingImpl layoutScanDeviceBindingImpl = new LayoutScanDeviceBindingImpl(dataBindingComponent, view, (MaterialButton) objArrP31[6], (ConstraintLayout) objArrP31[0], (ConstraintLayout) objArrP31[2], (ScrollView) objArrP31[1], (LottieAnimationView) objArrP31[3], (AppCompatTextView) objArrP31[5], (AppCompatTextView) objArrP31[4]);
                layoutScanDeviceBindingImpl.H = -1L;
                layoutScanDeviceBindingImpl.A.setTag(null);
                view.setTag(R.id.dataBinding, layoutScanDeviceBindingImpl);
                layoutScanDeviceBindingImpl.n();
                return layoutScanDeviceBindingImpl;
            case 92:
                if ("layout/layout_scan_device_details_item_0".equals(obj)) {
                    return new LayoutScanDeviceDetailsItemBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for layout_scan_device_details_item is invalid. Received: "));
                return null;
            case 93:
                if (!"layout/layout_scan_fail_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_scan_fail is invalid. Received: "));
                    return null;
                }
                Object[] objArrP32 = ViewDataBinding.p(dataBindingComponent, view, 8, null, LayoutScanFailBindingImpl.J);
                LayoutScanFailBindingImpl layoutScanFailBindingImpl = new LayoutScanFailBindingImpl(dataBindingComponent, view, (ConstraintLayout) objArrP32[0], (LottieAnimationView) objArrP32[3], (ConstraintLayout) objArrP32[2], (ScrollView) objArrP32[1], (MarqueeMaterialButton) objArrP32[7], (FrameLayout) objArrP32[6], (AutoScaleTextView) objArrP32[5], (AutoScaleTextView) objArrP32[4]);
                layoutScanFailBindingImpl.I = -1L;
                layoutScanFailBindingImpl.z.setTag(null);
                view.setTag(R.id.dataBinding, layoutScanFailBindingImpl);
                layoutScanFailBindingImpl.n();
                return layoutScanFailBindingImpl;
            case 94:
                if ("layout/layout_sound_gesture_others_0".equals(obj)) {
                    return new LayoutSoundGestureOthersBindingImpl(dataBindingComponent, view);
                }
                j.x(e3.h(obj, "The tag for layout_sound_gesture_others is invalid. Received: "));
                return null;
            case 95:
                if (!"layout/layout_switch_card_view_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_switch_card_view is invalid. Received: "));
                    return null;
                }
                Object[] objArrP33 = ViewDataBinding.p(dataBindingComponent, view, 9, null, LayoutSwitchCardViewBindingImpl.H);
                LayoutSwitchCardViewBindingImpl layoutSwitchCardViewBindingImpl = new LayoutSwitchCardViewBindingImpl(dataBindingComponent, view, (MaterialSwitch) objArrP33[5], (TextView) objArrP33[7], (TextView) objArrP33[8], (TextView) objArrP33[3], (TextView) objArrP33[2], (TextView) objArrP33[6]);
                layoutSwitchCardViewBindingImpl.G = -1L;
                ((CardView) objArrP33[0]).setTag(null);
                view.setTag(R.id.dataBinding, layoutSwitchCardViewBindingImpl);
                layoutSwitchCardViewBindingImpl.n();
                return layoutSwitchCardViewBindingImpl;
            case 96:
                if (!"layout/layout_wearing_instruction_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_wearing_instruction is invalid. Received: "));
                    return null;
                }
                Object[] objArrP34 = ViewDataBinding.p(dataBindingComponent, view, 6, null, LayoutWearingInstructionBindingImpl.B);
                LayoutWearingInstructionBindingImpl layoutWearingInstructionBindingImpl = new LayoutWearingInstructionBindingImpl(dataBindingComponent, view, (ConstraintLayout) objArrP34[0]);
                layoutWearingInstructionBindingImpl.A = -1L;
                layoutWearingInstructionBindingImpl.z.setTag(null);
                view.setTag(R.id.dataBinding, layoutWearingInstructionBindingImpl);
                layoutWearingInstructionBindingImpl.n();
                return layoutWearingInstructionBindingImpl;
            case 97:
                if (!"layout/layout_welcome_screen_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for layout_welcome_screen is invalid. Received: "));
                    return null;
                }
                Object[] objArrP35 = ViewDataBinding.p(dataBindingComponent, view, 11, null, LayoutWelcomeScreenBindingImpl.L);
                LayoutWelcomeScreenBindingImpl layoutWelcomeScreenBindingImpl = new LayoutWelcomeScreenBindingImpl(dataBindingComponent, view, (ConstraintLayout) objArrP35[3], (ConstraintLayout) objArrP35[7], (DotsIndicator) objArrP35[4], (ImageButton) objArrP35[6], (ImageButton) objArrP35[5], (ImageButton) objArrP35[9], (ImageButton) objArrP35[10], (ImageView) objArrP35[1], (DotsIndicator) objArrP35[8], (ViewPager2) objArrP35[2], (FrameLayout) objArrP35[0]);
                layoutWelcomeScreenBindingImpl.K = -1L;
                layoutWelcomeScreenBindingImpl.J.setTag(null);
                view.setTag(R.id.dataBinding, layoutWelcomeScreenBindingImpl);
                layoutWelcomeScreenBindingImpl.n();
                return layoutWelcomeScreenBindingImpl;
            case 98:
                if (!"layout/medium_adaptive_hearing_selected_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for medium_adaptive_hearing_selected is invalid. Received: "));
                    return null;
                }
                Object[] objArrP36 = ViewDataBinding.p(dataBindingComponent, view, 2, null, MediumAdaptiveHearingSelectedBindingImpl.A);
                MediumAdaptiveHearingSelectedBindingImpl mediumAdaptiveHearingSelectedBindingImpl = new MediumAdaptiveHearingSelectedBindingImpl(dataBindingComponent, view, 0);
                mediumAdaptiveHearingSelectedBindingImpl.z = -1L;
                ((LinearLayout) objArrP36[0]).setTag(null);
                view.setTag(R.id.dataBinding, mediumAdaptiveHearingSelectedBindingImpl);
                mediumAdaptiveHearingSelectedBindingImpl.n();
                return mediumAdaptiveHearingSelectedBindingImpl;
            case 99:
                if (!"layout/medium_anc_off_selected_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for medium_anc_off_selected is invalid. Received: "));
                    return null;
                }
                Object[] objArrP37 = ViewDataBinding.p(dataBindingComponent, view, 2, null, MediumAncOffSelectedBindingImpl.A);
                MediumAncOffSelectedBindingImpl mediumAncOffSelectedBindingImpl = new MediumAncOffSelectedBindingImpl(dataBindingComponent, view, 0);
                mediumAncOffSelectedBindingImpl.z = -1L;
                ((LinearLayout) objArrP37[0]).setTag(null);
                view.setTag(R.id.dataBinding, mediumAncOffSelectedBindingImpl);
                mediumAncOffSelectedBindingImpl.n();
                return mediumAncOffSelectedBindingImpl;
            case 100:
                if (!"layout/medium_anc_transparency_selected_0".equals(obj)) {
                    j.x(e3.h(obj, "The tag for medium_anc_transparency_selected is invalid. Received: "));
                    return null;
                }
                Object[] objArrP38 = ViewDataBinding.p(dataBindingComponent, view, 2, null, MediumAncTransparencySelectedBindingImpl.A);
                MediumAncTransparencySelectedBindingImpl mediumAncTransparencySelectedBindingImpl = new MediumAncTransparencySelectedBindingImpl(dataBindingComponent, view, 0);
                mediumAncTransparencySelectedBindingImpl.z = -1L;
                ((LinearLayout) objArrP38[0]).setTag(null);
                view.setTag(R.id.dataBinding, mediumAncTransparencySelectedBindingImpl);
                mediumAncTransparencySelectedBindingImpl.n();
                return mediumAncTransparencySelectedBindingImpl;
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public final List a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.DataBinderMapper
    public final ViewDataBinding b(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = a.get(i);
        if (i2 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i3 = (i2 - 1) / 50;
                if (i3 == 0) {
                    return d(dataBindingComponent, view, i2, tag);
                }
                if (i3 == 1) {
                    return e(dataBindingComponent, view, i2, tag);
                }
                if (i3 == 2) {
                    switch (i2) {
                        case 101:
                            if (!"layout/medium_noise_cancellation_selected_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for medium_noise_cancellation_selected is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 2, null, MediumNoiseCancellationSelectedBindingImpl.A);
                            MediumNoiseCancellationSelectedBindingImpl mediumNoiseCancellationSelectedBindingImpl = new MediumNoiseCancellationSelectedBindingImpl(dataBindingComponent, view, 0);
                            mediumNoiseCancellationSelectedBindingImpl.z = -1L;
                            ((LinearLayout) objArrP[0]).setTag(null);
                            view.setTag(R.id.dataBinding, mediumNoiseCancellationSelectedBindingImpl);
                            mediumNoiseCancellationSelectedBindingImpl.n();
                            return mediumNoiseCancellationSelectedBindingImpl;
                        case 102:
                            if ("layout/moto_equalizer_presets_0".equals(tag)) {
                                return new MotoEqualizerPresetsBindingImpl(dataBindingComponent, view);
                            }
                            j.x(e3.h(tag, "The tag for moto_equalizer_presets is invalid. Received: "));
                            return null;
                        case 103:
                            if ("layout-sw600dp/nps_survey_layout_0".equals(tag)) {
                                Object[] objArrP2 = ViewDataBinding.p(dataBindingComponent, view, 17, NpsSurveyLayoutBindingSw600dpImpl.Q, NpsSurveyLayoutBindingSw600dpImpl.R);
                                CardView cardView = (CardView) objArrP2[9];
                                LinearLayout linearLayout = (LinearLayout) objArrP2[14];
                                EditText editText = (EditText) objArrP2[11];
                                LinearLayout linearLayout2 = (LinearLayout) objArrP2[12];
                                NpsSurveyLayoutBindingSw600dpImpl npsSurveyLayoutBindingSw600dpImpl = new NpsSurveyLayoutBindingSw600dpImpl(dataBindingComponent, view, cardView, linearLayout, editText, linearLayout2, (TextView) objArrP2[10], (LinearLayout) objArrP2[4], (ConstraintLayout) objArrP2[1], (LinearLayoutCompat) objArrP2[8], (ConstraintLayout) objArrP2[0], (NestedScrollView) objArrP2[7], (MaterialButton) objArrP2[16], (CommonLayoutToolbarBinding) objArrP2[2], (ImageView) objArrP2[3], (AppCompatTextView) objArrP2[6], (TextView) objArrP2[5], (MaterialButton) objArrP2[15]);
                                npsSurveyLayoutBindingSw600dpImpl.P = -1L;
                                npsSurveyLayoutBindingSw600dpImpl.F.setTag(null);
                                npsSurveyLayoutBindingSw600dpImpl.H.setTag(null);
                                CommonLayoutToolbarBinding commonLayoutToolbarBinding = npsSurveyLayoutBindingSw600dpImpl.K;
                                if (commonLayoutToolbarBinding != null) {
                                    commonLayoutToolbarBinding.p = npsSurveyLayoutBindingSw600dpImpl;
                                }
                                view.setTag(R.id.dataBinding, npsSurveyLayoutBindingSw600dpImpl);
                                npsSurveyLayoutBindingSw600dpImpl.n();
                                return npsSurveyLayoutBindingSw600dpImpl;
                            }
                            if (!"layout/nps_survey_layout_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for nps_survey_layout is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP3 = ViewDataBinding.p(dataBindingComponent, view, 17, NpsSurveyLayoutBindingImpl.Q, NpsSurveyLayoutBindingImpl.R);
                            CardView cardView2 = (CardView) objArrP3[9];
                            LinearLayout linearLayout3 = (LinearLayout) objArrP3[14];
                            EditText editText2 = (EditText) objArrP3[11];
                            LinearLayout linearLayout4 = (LinearLayout) objArrP3[12];
                            NpsSurveyLayoutBindingImpl npsSurveyLayoutBindingImpl = new NpsSurveyLayoutBindingImpl(dataBindingComponent, view, cardView2, linearLayout3, editText2, linearLayout4, (TextView) objArrP3[10], (LinearLayout) objArrP3[4], (ConstraintLayout) objArrP3[1], (LinearLayoutCompat) objArrP3[8], (ConstraintLayout) objArrP3[0], (NestedScrollView) objArrP3[7], (MaterialButton) objArrP3[16], (CommonLayoutToolbarBinding) objArrP3[2], (ImageView) objArrP3[3], (AppCompatTextView) objArrP3[6], (TextView) objArrP3[5], (MaterialButton) objArrP3[15]);
                            npsSurveyLayoutBindingImpl.P = -1L;
                            npsSurveyLayoutBindingImpl.F.setTag(null);
                            npsSurveyLayoutBindingImpl.H.setTag(null);
                            CommonLayoutToolbarBinding commonLayoutToolbarBinding2 = npsSurveyLayoutBindingImpl.K;
                            if (commonLayoutToolbarBinding2 != null) {
                                commonLayoutToolbarBinding2.p = npsSurveyLayoutBindingImpl;
                            }
                            view.setTag(R.id.dataBinding, npsSurveyLayoutBindingImpl);
                            npsSurveyLayoutBindingImpl.n();
                            return npsSurveyLayoutBindingImpl;
                        case 104:
                            if ("layout-sw600dp/user_consent_layout_0".equals(tag)) {
                                Object[] objArrP4 = ViewDataBinding.p(dataBindingComponent, view, 14, UserConsentLayoutBindingSw600dpImpl.N, UserConsentLayoutBindingSw600dpImpl.O);
                                MaterialButton materialButton = (MaterialButton) objArrP4[2];
                                MaterialButton materialButton2 = (MaterialButton) objArrP4[13];
                                CommonLayoutToolbarBinding commonLayoutToolbarBinding3 = (CommonLayoutToolbarBinding) objArrP4[3];
                                ImageView imageView = (ImageView) objArrP4[4];
                                TextView textView = (TextView) objArrP4[6];
                                LinearLayout linearLayout5 = (LinearLayout) objArrP4[5];
                                ImageView imageView2 = (ImageView) objArrP4[10];
                                ConstraintLayout constraintLayout = (ConstraintLayout) objArrP4[1];
                                LinearLayout linearLayout6 = (LinearLayout) objArrP4[12];
                                LinearLayout linearLayout7 = (LinearLayout) objArrP4[9];
                                TextView textView2 = (TextView) objArrP4[11];
                                UserConsentLayoutBindingSw600dpImpl userConsentLayoutBindingSw600dpImpl = new UserConsentLayoutBindingSw600dpImpl(dataBindingComponent, view, materialButton, materialButton2, commonLayoutToolbarBinding3, imageView, textView, linearLayout5, imageView2, constraintLayout, linearLayout6, linearLayout7, textView2, (TextView) objArrP4[7], (ConstraintLayout) objArrP4[0]);
                                userConsentLayoutBindingSw600dpImpl.M = -1L;
                                userConsentLayoutBindingSw600dpImpl.z.setTag(null);
                                CommonLayoutToolbarBinding commonLayoutToolbarBinding4 = userConsentLayoutBindingSw600dpImpl.B;
                                if (commonLayoutToolbarBinding4 != null) {
                                    commonLayoutToolbarBinding4.p = userConsentLayoutBindingSw600dpImpl;
                                }
                                userConsentLayoutBindingSw600dpImpl.G.setTag(null);
                                userConsentLayoutBindingSw600dpImpl.L.setTag(null);
                                view.setTag(R.id.dataBinding, userConsentLayoutBindingSw600dpImpl);
                                userConsentLayoutBindingSw600dpImpl.n();
                                return userConsentLayoutBindingSw600dpImpl;
                            }
                            if (!"layout/user_consent_layout_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for user_consent_layout is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP5 = ViewDataBinding.p(dataBindingComponent, view, 14, UserConsentLayoutBindingImpl.N, UserConsentLayoutBindingImpl.O);
                            MaterialButton materialButton3 = (MaterialButton) objArrP5[2];
                            MaterialButton materialButton4 = (MaterialButton) objArrP5[13];
                            CommonLayoutToolbarBinding commonLayoutToolbarBinding5 = (CommonLayoutToolbarBinding) objArrP5[3];
                            ImageView imageView3 = (ImageView) objArrP5[4];
                            TextView textView3 = (TextView) objArrP5[6];
                            LinearLayout linearLayout8 = (LinearLayout) objArrP5[5];
                            ImageView imageView4 = (ImageView) objArrP5[10];
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrP5[1];
                            LinearLayout linearLayout9 = (LinearLayout) objArrP5[12];
                            LinearLayout linearLayout10 = (LinearLayout) objArrP5[9];
                            TextView textView4 = (TextView) objArrP5[11];
                            UserConsentLayoutBindingImpl userConsentLayoutBindingImpl = new UserConsentLayoutBindingImpl(dataBindingComponent, view, materialButton3, materialButton4, commonLayoutToolbarBinding5, imageView3, textView3, linearLayout8, imageView4, constraintLayout2, linearLayout9, linearLayout10, textView4, (TextView) objArrP5[7], (ConstraintLayout) objArrP5[0]);
                            userConsentLayoutBindingImpl.M = -1L;
                            userConsentLayoutBindingImpl.z.setTag(null);
                            CommonLayoutToolbarBinding commonLayoutToolbarBinding6 = userConsentLayoutBindingImpl.B;
                            if (commonLayoutToolbarBinding6 != null) {
                                commonLayoutToolbarBinding6.p = userConsentLayoutBindingImpl;
                            }
                            userConsentLayoutBindingImpl.G.setTag(null);
                            userConsentLayoutBindingImpl.L.setTag(null);
                            view.setTag(R.id.dataBinding, userConsentLayoutBindingImpl);
                            userConsentLayoutBindingImpl.n();
                            return userConsentLayoutBindingImpl;
                        case 105:
                            if ("layout/user_notice_screen_layout_0".equals(tag)) {
                                Object[] objArrP6 = ViewDataBinding.p(dataBindingComponent, view, 20, UserNoticeScreenLayoutBindingImpl.U, UserNoticeScreenLayoutBindingImpl.V);
                                UserNoticeScreenLayoutBindingImpl userNoticeScreenLayoutBindingImpl = new UserNoticeScreenLayoutBindingImpl(dataBindingComponent, view, (MaterialButton) objArrP6[2], (LinearLayout) objArrP6[18], (TextView) objArrP6[14], (AppCompatCheckBox) objArrP6[15], (LinearLayout) objArrP6[5], (AppCompatCheckBox) objArrP6[17], (LinearLayout) objArrP6[16], (ConstraintLayout) objArrP6[1], (LinearLayoutCompat) objArrP6[9], (ConstraintLayout) objArrP6[0], (AppCompatCheckBox) objArrP6[13], (NestedScrollView) objArrP6[8], (CommonLayoutToolbarBinding) objArrP6[3], (ImageView) objArrP6[4], (TextView) objArrP6[12], (MaterialButton) objArrP6[19], (TextView) objArrP6[7], (AppCompatCheckBox) objArrP6[11], (TextView) objArrP6[10], (TextView) objArrP6[6]);
                                userNoticeScreenLayoutBindingImpl.T = -1L;
                                userNoticeScreenLayoutBindingImpl.z.setTag(null);
                                userNoticeScreenLayoutBindingImpl.G.setTag(null);
                                userNoticeScreenLayoutBindingImpl.I.setTag(null);
                                CommonLayoutToolbarBinding commonLayoutToolbarBinding7 = userNoticeScreenLayoutBindingImpl.L;
                                if (commonLayoutToolbarBinding7 != null) {
                                    commonLayoutToolbarBinding7.p = userNoticeScreenLayoutBindingImpl;
                                }
                                view.setTag(R.id.dataBinding, userNoticeScreenLayoutBindingImpl);
                                userNoticeScreenLayoutBindingImpl.n();
                                return userNoticeScreenLayoutBindingImpl;
                            }
                            if (!"layout-sw600dp/user_notice_screen_layout_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for user_notice_screen_layout is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP7 = ViewDataBinding.p(dataBindingComponent, view, 20, UserNoticeScreenLayoutBindingSw600dpImpl.U, UserNoticeScreenLayoutBindingSw600dpImpl.V);
                            UserNoticeScreenLayoutBindingSw600dpImpl userNoticeScreenLayoutBindingSw600dpImpl = new UserNoticeScreenLayoutBindingSw600dpImpl(dataBindingComponent, view, (MaterialButton) objArrP7[2], (LinearLayout) objArrP7[18], (TextView) objArrP7[14], (AppCompatCheckBox) objArrP7[15], (LinearLayout) objArrP7[5], (AppCompatCheckBox) objArrP7[17], (LinearLayout) objArrP7[16], (ConstraintLayout) objArrP7[1], (LinearLayoutCompat) objArrP7[9], (ConstraintLayout) objArrP7[0], (AppCompatCheckBox) objArrP7[13], (NestedScrollView) objArrP7[8], (CommonLayoutToolbarBinding) objArrP7[3], (ImageView) objArrP7[4], (TextView) objArrP7[12], (MaterialButton) objArrP7[19], (TextView) objArrP7[7], (AppCompatCheckBox) objArrP7[11], (TextView) objArrP7[10], (TextView) objArrP7[6]);
                            userNoticeScreenLayoutBindingSw600dpImpl.T = -1L;
                            userNoticeScreenLayoutBindingSw600dpImpl.z.setTag(null);
                            userNoticeScreenLayoutBindingSw600dpImpl.G.setTag(null);
                            userNoticeScreenLayoutBindingSw600dpImpl.I.setTag(null);
                            CommonLayoutToolbarBinding commonLayoutToolbarBinding8 = userNoticeScreenLayoutBindingSw600dpImpl.L;
                            if (commonLayoutToolbarBinding8 != null) {
                                commonLayoutToolbarBinding8.p = userNoticeScreenLayoutBindingSw600dpImpl;
                            }
                            view.setTag(R.id.dataBinding, userNoticeScreenLayoutBindingSw600dpImpl);
                            userNoticeScreenLayoutBindingSw600dpImpl.n();
                            return userNoticeScreenLayoutBindingSw600dpImpl;
                        case 106:
                            if (!"layout/widget_cli_anc_select_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_cli_anc_select is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP8 = ViewDataBinding.p(dataBindingComponent, view, 12, null, WidgetCliAncSelectBindingImpl.A);
                            WidgetCliAncSelectBindingImpl widgetCliAncSelectBindingImpl = new WidgetCliAncSelectBindingImpl(dataBindingComponent, view, 0);
                            widgetCliAncSelectBindingImpl.z = -1L;
                            ((LinearLayout) objArrP8[0]).setTag(null);
                            view.setTag(R.id.dataBinding, widgetCliAncSelectBindingImpl);
                            widgetCliAncSelectBindingImpl.n();
                            return widgetCliAncSelectBindingImpl;
                        case 107:
                            if (!"layout/widget_cli_battery_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_cli_battery is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP9 = ViewDataBinding.p(dataBindingComponent, view, 13, null, WidgetCliBatteryBindingImpl.B);
                            LinearLayout linearLayout11 = (LinearLayout) objArrP9[0];
                            WidgetCliBatteryBindingImpl widgetCliBatteryBindingImpl = new WidgetCliBatteryBindingImpl(dataBindingComponent, view, linearLayout11);
                            widgetCliBatteryBindingImpl.A = -1L;
                            widgetCliBatteryBindingImpl.z.setTag(null);
                            view.setTag(R.id.dataBinding, widgetCliBatteryBindingImpl);
                            widgetCliBatteryBindingImpl.n();
                            return widgetCliBatteryBindingImpl;
                        case 108:
                            if (!"layout/widget_cli_disconnect_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_cli_disconnect is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP10 = ViewDataBinding.p(dataBindingComponent, view, 3, null, WidgetCliDisconnectBindingImpl.B);
                            WidgetCliDisconnectBindingImpl widgetCliDisconnectBindingImpl = new WidgetCliDisconnectBindingImpl(dataBindingComponent, view, (RelativeLayout) objArrP10[0]);
                            widgetCliDisconnectBindingImpl.A = -1L;
                            widgetCliDisconnectBindingImpl.z.setTag(null);
                            view.setTag(R.id.dataBinding, widgetCliDisconnectBindingImpl);
                            widgetCliDisconnectBindingImpl.n();
                            return widgetCliDisconnectBindingImpl;
                        case 109:
                            if (!"layout/widget_cli_div_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_cli_div is invalid. Received: "));
                                return null;
                            }
                            WidgetCliDivBindingImpl widgetCliDivBindingImpl = new WidgetCliDivBindingImpl(dataBindingComponent, view, (LinearLayout) ViewDataBinding.p(dataBindingComponent, view, 1, null, null)[0]);
                            widgetCliDivBindingImpl.A = -1L;
                            widgetCliDivBindingImpl.z.setTag(null);
                            view.setTag(R.id.dataBinding, widgetCliDivBindingImpl);
                            widgetCliDivBindingImpl.n();
                            return widgetCliDivBindingImpl;
                        case 110:
                            if (!"layout/widget_cli_name_connect_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_cli_name_connect is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP11 = ViewDataBinding.p(dataBindingComponent, view, 2, null, WidgetCliNameConnectBindingImpl.A);
                            WidgetCliNameConnectBindingImpl widgetCliNameConnectBindingImpl = new WidgetCliNameConnectBindingImpl(dataBindingComponent, view, 0);
                            widgetCliNameConnectBindingImpl.z = -1L;
                            ((RelativeLayout) objArrP11[0]).setTag(null);
                            view.setTag(R.id.dataBinding, widgetCliNameConnectBindingImpl);
                            widgetCliNameConnectBindingImpl.n();
                            return widgetCliNameConnectBindingImpl;
                        case 111:
                            if (!"layout/widget_cli_status_connect_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_cli_status_connect is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP12 = ViewDataBinding.p(dataBindingComponent, view, 4, null, WidgetCliStatusConnectBindingImpl.A);
                            WidgetCliStatusConnectBindingImpl widgetCliStatusConnectBindingImpl = new WidgetCliStatusConnectBindingImpl(dataBindingComponent, view, 0);
                            widgetCliStatusConnectBindingImpl.z = -1L;
                            ((RelativeLayout) objArrP12[0]).setTag(null);
                            view.setTag(R.id.dataBinding, widgetCliStatusConnectBindingImpl);
                            widgetCliStatusConnectBindingImpl.n();
                            return widgetCliStatusConnectBindingImpl;
                        case 112:
                            if (!"layout/widget_name_icon_level_or_status_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_name_icon_level_or_status is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP13 = ViewDataBinding.p(dataBindingComponent, view, 4, null, WidgetNameIconLevelOrStatusBindingImpl.A);
                            WidgetNameIconLevelOrStatusBindingImpl widgetNameIconLevelOrStatusBindingImpl = new WidgetNameIconLevelOrStatusBindingImpl(dataBindingComponent, view, 0);
                            widgetNameIconLevelOrStatusBindingImpl.z = -1L;
                            ((RelativeLayout) objArrP13[0]).setTag(null);
                            view.setTag(R.id.dataBinding, widgetNameIconLevelOrStatusBindingImpl);
                            widgetNameIconLevelOrStatusBindingImpl.n();
                            return widgetNameIconLevelOrStatusBindingImpl;
                        case 113:
                            if (!"layout/widget_name_icon_level_or_status_oboe_large_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_name_icon_level_or_status_oboe_large is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP14 = ViewDataBinding.p(dataBindingComponent, view, 12, null, WidgetNameIconLevelOrStatusOboeLargeBindingImpl.A);
                            WidgetNameIconLevelOrStatusOboeLargeBindingImpl widgetNameIconLevelOrStatusOboeLargeBindingImpl = new WidgetNameIconLevelOrStatusOboeLargeBindingImpl(dataBindingComponent, view, 0);
                            widgetNameIconLevelOrStatusOboeLargeBindingImpl.z = -1L;
                            ((RelativeLayout) objArrP14[0]).setTag(null);
                            view.setTag(R.id.dataBinding, widgetNameIconLevelOrStatusOboeLargeBindingImpl);
                            widgetNameIconLevelOrStatusOboeLargeBindingImpl.n();
                            return widgetNameIconLevelOrStatusOboeLargeBindingImpl;
                        case 114:
                            if (!"layout/widget_name_icon_level_or_status_oboe_medium_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_name_icon_level_or_status_oboe_medium is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP15 = ViewDataBinding.p(dataBindingComponent, view, 11, null, WidgetNameIconLevelOrStatusOboeMediumBindingImpl.A);
                            WidgetNameIconLevelOrStatusOboeMediumBindingImpl widgetNameIconLevelOrStatusOboeMediumBindingImpl = new WidgetNameIconLevelOrStatusOboeMediumBindingImpl(dataBindingComponent, view, 0);
                            widgetNameIconLevelOrStatusOboeMediumBindingImpl.z = -1L;
                            ((RelativeLayout) objArrP15[0]).setTag(null);
                            view.setTag(R.id.dataBinding, widgetNameIconLevelOrStatusOboeMediumBindingImpl);
                            widgetNameIconLevelOrStatusOboeMediumBindingImpl.n();
                            return widgetNameIconLevelOrStatusOboeMediumBindingImpl;
                        case 115:
                            if (!"layout/widget_name_icon_level_or_status_oboe_small_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_name_icon_level_or_status_oboe_small is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP16 = ViewDataBinding.p(dataBindingComponent, view, 3, null, WidgetNameIconLevelOrStatusOboeSmallBindingImpl.A);
                            WidgetNameIconLevelOrStatusOboeSmallBindingImpl widgetNameIconLevelOrStatusOboeSmallBindingImpl = new WidgetNameIconLevelOrStatusOboeSmallBindingImpl(dataBindingComponent, view, 0);
                            widgetNameIconLevelOrStatusOboeSmallBindingImpl.z = -1L;
                            ((RelativeLayout) objArrP16[0]).setTag(null);
                            view.setTag(R.id.dataBinding, widgetNameIconLevelOrStatusOboeSmallBindingImpl);
                            widgetNameIconLevelOrStatusOboeSmallBindingImpl.n();
                            return widgetNameIconLevelOrStatusOboeSmallBindingImpl;
                        case 116:
                            if (!"layout/widget_name_icon_level_or_status_oboe_wide_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_name_icon_level_or_status_oboe_wide is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP17 = ViewDataBinding.p(dataBindingComponent, view, 6, null, WidgetNameIconLevelOrStatusOboeWideBindingImpl.A);
                            WidgetNameIconLevelOrStatusOboeWideBindingImpl widgetNameIconLevelOrStatusOboeWideBindingImpl = new WidgetNameIconLevelOrStatusOboeWideBindingImpl(dataBindingComponent, view, 0);
                            widgetNameIconLevelOrStatusOboeWideBindingImpl.z = -1L;
                            ((RelativeLayout) objArrP17[0]).setTag(null);
                            view.setTag(R.id.dataBinding, widgetNameIconLevelOrStatusOboeWideBindingImpl);
                            widgetNameIconLevelOrStatusOboeWideBindingImpl.n();
                            return widgetNameIconLevelOrStatusOboeWideBindingImpl;
                        case 117:
                            if (!"layout/widget_name_icon_level_or_status_preview_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_name_icon_level_or_status_preview is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP18 = ViewDataBinding.p(dataBindingComponent, view, 13, null, WidgetNameIconLevelOrStatusPreviewBindingImpl.A);
                            WidgetNameIconLevelOrStatusPreviewBindingImpl widgetNameIconLevelOrStatusPreviewBindingImpl = new WidgetNameIconLevelOrStatusPreviewBindingImpl(dataBindingComponent, view, 0);
                            widgetNameIconLevelOrStatusPreviewBindingImpl.z = -1L;
                            ((RelativeLayout) objArrP18[0]).setTag(null);
                            view.setTag(R.id.dataBinding, widgetNameIconLevelOrStatusPreviewBindingImpl);
                            widgetNameIconLevelOrStatusPreviewBindingImpl.n();
                            return widgetNameIconLevelOrStatusPreviewBindingImpl;
                        case 118:
                            if (!"layout/widget_oboe_cli_battery_0".equals(tag)) {
                                j.x(e3.h(tag, "The tag for widget_oboe_cli_battery is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrP19 = ViewDataBinding.p(dataBindingComponent, view, 13, null, WidgetOboeCliBatteryBindingImpl.B);
                            LinearLayout linearLayout12 = (LinearLayout) objArrP19[0];
                            WidgetOboeCliBatteryBindingImpl widgetOboeCliBatteryBindingImpl = new WidgetOboeCliBatteryBindingImpl(dataBindingComponent, view, linearLayout12);
                            widgetOboeCliBatteryBindingImpl.A = -1L;
                            widgetOboeCliBatteryBindingImpl.z.setTag(null);
                            view.setTag(R.id.dataBinding, widgetOboeCliBatteryBindingImpl);
                            widgetOboeCliBatteryBindingImpl.n();
                            return widgetOboeCliBatteryBindingImpl;
                    }
                }
            } else {
                y5.u("view must have a tag");
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public final ViewDataBinding c(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr.length != 0 && a.get(i) > 0 && viewArr[0].getTag() == null) {
            y5.u("view must have a tag");
        }
        return null;
    }
}
