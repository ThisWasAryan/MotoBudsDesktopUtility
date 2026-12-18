package com.motorola.cn.cta.ctadialog;

import com.motorola.motobuds.R;
import defpackage.l;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PermissionUtils {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(l.h(R.string.permission_read_write_clipboard, map, l.h(R.string.permission_connect_to_nearby_devices, map, l.h(R.string.permission_turn_on_nfc, map, l.h(R.string.permission_turn_on_bluetooth, map, l.h(R.string.permission_turn_on_off_wifi, map, l.h(R.string.permission_read_phone_imei_wlan_bt_mac, map, l.h(R.string.permission_read_phone_wlan_bt_mac, map, l.h(R.string.permission_read_phone_imei_bt_mac, map, l.h(R.string.permission_read_phone_imei_wlan_mac, map, l.h(R.string.permission_read_phone_bt_mac, map, l.h(R.string.permission_read_phone_wlan_mac, map, l.h(R.string.permission_read_phone_imei, map, l.h(R.string.permission_collect_read_biometric_id_info, map, l.h(R.string.permission_access_physical_activity, map, l.h(R.string.permission_use_sensors, map, l.h(R.string.permission_access_account_details, map, l.h(R.string.permission_background_screen_capture_recording, map, l.h(R.string.permission_access_calendar, map, l.h(R.string.permission_get_phone_number, map, l.h(R.string.permission_manage_all_files, map, l.h(R.string.permission_access_photo_video_files, map, l.h(R.string.permission_access_music_audio_files, map, l.h(R.string.permission_start_recording_call, map, l.h(R.string.permission_start_recording_audio, map, l.h(R.string.permission_open_camera, map, l.h(R.string.permission_receive_sms_mms, map, l.h(R.string.permission_send_mms, map, l.h(R.string.permission_write_delete_sms_mms, map, l.h(R.string.permission_read_sms_mms, map, l.h(R.string.permission_send_sms, map, l.h(R.string.permission_write_delete_call_log, map, l.h(R.string.permission_read_call_log, map, l.h(R.string.permission_write_delete_contact, map, l.h(R.string.permission_read_contact, map, l.h(R.string.permission_make_calls, map, l.h(R.string.permission_access_location, map, l.h(R.string.permission_access_network, map, 1001, 1002), 1003), 1004), 1005), 1006), 1007), 1008), 1009), 1010), 1011), 1012), 1013), 1014), 1015), 1016), 1017), 1018), 1019), 1020), 1021), 1022), 1023), 1024), 1025), 1026), 1027), 1028), 1029), 1030), 1031), 1032), 1033), 1034), 1035), 1036), 1037), 1038), Integer.valueOf(R.string.permission_read_app_list));
    }

    public static Integer a(int i) {
        if (i > 1000 && i < 2000) {
            Integer numValueOf = Integer.valueOf(i);
            HashMap map = a;
            if (map.containsKey(numValueOf)) {
                return (Integer) map.get(Integer.valueOf(i));
            }
        }
        return -1;
    }
}
