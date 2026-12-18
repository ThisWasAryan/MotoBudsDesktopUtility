package com.motorola.motobuds.dolby.dolbyprovider.v8;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class DolbyProviderContract extends com.motorola.motobuds.dolby.dolbyprovider.v7.DolbyProviderContract {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class DolbyProfileSettings extends com.motorola.motobuds.dolby.dolbyprovider.v7.DolbyProviderContract.DolbyProfileSettings {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class DolbyState extends com.motorola.motobuds.dolby.dolbyprovider.v7.DolbyProviderContract.DolbyState {
        static {
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/8/ht_dev_supported");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class TwsApp {
        static {
            Uri.parse("content://com.dolby.daxservice.dolbyprovider/8/tws_mode_active");
        }
    }
}
