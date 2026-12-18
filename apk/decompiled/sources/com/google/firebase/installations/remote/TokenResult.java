package com.google.firebase.installations.remote;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class TokenResult {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @AutoValue.Builder
    public static abstract class Builder {
        public abstract TokenResult a();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ResponseCode {
        public static final ResponseCode f;
        public static final ResponseCode g;
        public static final ResponseCode h;
        public static final /* synthetic */ ResponseCode[] i;

        static {
            ResponseCode responseCode = new ResponseCode("OK", 0);
            f = responseCode;
            ResponseCode responseCode2 = new ResponseCode("BAD_CONFIG", 1);
            g = responseCode2;
            ResponseCode responseCode3 = new ResponseCode("AUTH_ERROR", 2);
            h = responseCode3;
            i = new ResponseCode[]{responseCode, responseCode2, responseCode3};
        }

        public static ResponseCode valueOf(String str) {
            return (ResponseCode) Enum.valueOf(ResponseCode.class, str);
        }

        public static ResponseCode[] values() {
            return (ResponseCode[]) i.clone();
        }
    }

    public static Builder a() {
        AutoValue_TokenResult.Builder builder = new AutoValue_TokenResult.Builder();
        builder.b = 0L;
        return builder;
    }

    public abstract ResponseCode b();

    public abstract String c();

    public abstract long d();
}
