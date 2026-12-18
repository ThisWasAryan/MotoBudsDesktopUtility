package com.moto.smartconnect.iot.provider;

import android.content.UriMatcher;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class UriMatcherWarpper extends UriMatcher {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ResultCode {
        public static final ResultCode f;
        public static final ResultCode g;
        public static final /* synthetic */ ResultCode[] h;

        static {
            ResultCode resultCode = new ResultCode("NO_MATCH", 0);
            f = resultCode;
            ResultCode resultCode2 = new ResultCode("ALL_COLUMNS", 1);
            ResultCode resultCode3 = new ResultCode("ASSETS_IMAGE", 2);
            g = resultCode3;
            h = new ResultCode[]{resultCode, resultCode2, resultCode3};
        }

        public static ResultCode valueOf(String str) {
            return (ResultCode) Enum.valueOf(ResultCode.class, str);
        }

        public static ResultCode[] values() {
            return (ResultCode[]) h.clone();
        }
    }
}
