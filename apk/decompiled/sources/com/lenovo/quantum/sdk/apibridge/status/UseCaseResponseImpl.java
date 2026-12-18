package com.lenovo.quantum.sdk.apibridge.status;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001a\u0010\u0013\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponseImpl;", "", "<init>", "()V", "", "USER_APPROVAL_NEEDED", "Ljava/lang/String;", "getUSER_APPROVAL_NEEDED", "()Ljava/lang/String;", "UPDATE_PROGRESS", "getUPDATE_PROGRESS", "IN_PROGRESS", "getIN_PROGRESS", "COMPLETE", "getCOMPLETE", "USER_CANCELED", "getUSER_CANCELED", "FAILED", "getFAILED", "USAGE_COMPLETE", "getUSAGE_COMPLETE", "ApprovalType", "LocalModelAvailability", "Failure", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public class UseCaseResponseImpl {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponseImpl$ApprovalType;", "", "<init>", "()V", "", "PERMISSION_REQUEST", "Ljava/lang/String;", "getPERMISSION_REQUEST", "()Ljava/lang/String;", "INTERNAL_PERMISSION_REQUEST", "getINTERNAL_PERMISSION_REQUEST", "ACTION_APPROVAL_REQUEST", "getACTION_APPROVAL_REQUEST", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static class ApprovalType {
        @NotNull
        public final String getACTION_APPROVAL_REQUEST() {
            return "action_approval_request";
        }

        @NotNull
        public final String getINTERNAL_PERMISSION_REQUEST() {
            return "internal_permission_request";
        }

        @NotNull
        public final String getPERMISSION_REQUEST() {
            return "permission_request";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponseImpl$LocalModelAvailability;", "", "<init>", "()V", "", "NOT_SUPPORTED", "Ljava/lang/String;", "getNOT_SUPPORTED", "()Ljava/lang/String;", "NOT_DOWNLOADED", "getNOT_DOWNLOADED", "DOWNLOADING", "getDOWNLOADING", "AVAILABLE", "getAVAILABLE", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static class LocalModelAvailability {
        @NotNull
        public final String getAVAILABLE() {
            return "available";
        }

        @NotNull
        public final String getDOWNLOADING() {
            return "downloading";
        }

        @NotNull
        public final String getNOT_DOWNLOADED() {
            return "not_downloaded";
        }

        @NotNull
        public final String getNOT_SUPPORTED() {
            return "not_supported";
        }
    }

    @NotNull
    public final String getCOMPLETE() {
        return "complete";
    }

    @NotNull
    public final String getFAILED() {
        return "failed";
    }

    @NotNull
    public final String getIN_PROGRESS() {
        return "in_progress";
    }

    @NotNull
    public final String getUPDATE_PROGRESS() {
        return "update_progress";
    }

    @NotNull
    public final String getUSAGE_COMPLETE() {
        return "usage_information_ready";
    }

    @NotNull
    public final String getUSER_APPROVAL_NEEDED() {
        return "user_approval_needed";
    }

    @NotNull
    public final String getUSER_CANCELED() {
        return "user_canceled";
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b*\b\u0016\u0018\u00002\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001a\u0010\u0013\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001a\u0010\u001d\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001a\u0010\u001f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u001a\u0010#\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u001a\u0010%\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u001a\u0010'\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u001a\u0010)\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u001a\u0010+\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\b¨\u0006."}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponseImpl$Failure;", "", "<init>", "()V", "", "NOT_AVAILABLE", "Ljava/lang/String;", "getNOT_AVAILABLE", "()Ljava/lang/String;", "INTERNET", "getINTERNET", "AUTHENTICATION", "getAUTHENTICATION", "INPUT", "getINPUT", "OUTPUT", "getOUTPUT", "LIMIT", "getLIMIT", "INPUT_CONTENT_SAFETY", "getINPUT_CONTENT_SAFETY", "OUTPUT_CONTENT_SAFETY", "getOUTPUT_CONTENT_SAFETY", "NOT_ENOUGH_SPACE", "getNOT_ENOUGH_SPACE", "LANGUAGE_NOT_AVAILABLE", "getLANGUAGE_NOT_AVAILABLE", "INPUT_TEXT_SMALL", "getINPUT_TEXT_SMALL", "INPUT_TEXT_BIG", "getINPUT_TEXT_BIG", "ACCOUNT_FORBIDDEN", "getACCOUNT_FORBIDDEN", "QUOTA_LIMIT", "getQUOTA_LIMIT", "SERVER_ERROR", "getSERVER_ERROR", "MAX_DOWNLOADING_TIME", "getMAX_DOWNLOADING_TIME", "UNKNOWN_ERROR", "getUNKNOWN_ERROR", "MODEL_INTEGRITY", "getMODEL_INTEGRITY", "LOCAL_LLM_MODEL_NOT_READY", "getLOCAL_LLM_MODEL_NOT_READY", "Safety", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static class Failure {
        @NotNull
        public final String getACCOUNT_FORBIDDEN() {
            return "account_forbidden";
        }

        @NotNull
        public final String getAUTHENTICATION() {
            return "failed_authentication";
        }

        @NotNull
        public final String getINPUT() {
            return "failed_input_invalid";
        }

        @NotNull
        public final String getINPUT_CONTENT_SAFETY() {
            return "failed_input_safety";
        }

        @NotNull
        public final String getINPUT_TEXT_BIG() {
            return "input_text_big";
        }

        @NotNull
        public final String getINPUT_TEXT_SMALL() {
            return "input_text_small";
        }

        @NotNull
        public final String getINTERNET() {
            return "failed_connectivity";
        }

        @NotNull
        public final String getLANGUAGE_NOT_AVAILABLE() {
            return "language_not_available";
        }

        @NotNull
        public final String getLIMIT() {
            return "failed_limit";
        }

        @NotNull
        public final String getLOCAL_LLM_MODEL_NOT_READY() {
            return "local_llm_model_not_ready";
        }

        @NotNull
        public final String getMAX_DOWNLOADING_TIME() {
            return "max_downloading_time";
        }

        @NotNull
        public final String getMODEL_INTEGRITY() {
            return "model_integrity";
        }

        @NotNull
        public final String getNOT_AVAILABLE() {
            return "not_available";
        }

        @NotNull
        public final String getNOT_ENOUGH_SPACE() {
            return "not_enough_space";
        }

        @NotNull
        public final String getOUTPUT() {
            return "failed_output_invalid";
        }

        @NotNull
        public final String getOUTPUT_CONTENT_SAFETY() {
            return "failed_output_safety";
        }

        @NotNull
        public final String getQUOTA_LIMIT() {
            return "quota_used_up";
        }

        @NotNull
        public final String getSERVER_ERROR() {
            return "server_error";
        }

        @NotNull
        public final String getUNKNOWN_ERROR() {
            return "unknown_error";
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u001a\u0010\u0010\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u001a\u0010\u0014\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0016\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001a\u0010 \u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b¨\u0006\""}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponseImpl$Failure$Safety;", "", "<init>", "()V", "", "HARMFUL", "Ljava/lang/String;", "getHARMFUL", "()Ljava/lang/String;", "getHARMFUL$annotations", "SELF_HARM", "getSELF_HARM", "SENSITIVE", "getSENSITIVE", "SEXUALLY_EXPLICIT", "getSEXUALLY_EXPLICIT", "HATE", "getHATE", "HARASSMENT", "getHARASSMENT", "DANGEROUS", "getDANGEROUS", "TOXIC", "getTOXIC", "CHILDREN", "getCHILDREN", "VIOLENCE", "getVIOLENCE", "VULGAR", "getVULGAR", "CELEBRITY", "getCELEBRITY", "OTHER", "getOTHER", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
        public static class Safety {
            @NotNull
            public final String getCELEBRITY() {
                return "celebrity";
            }

            @NotNull
            public final String getCHILDREN() {
                return "children";
            }

            @NotNull
            public final String getDANGEROUS() {
                return "dangerous";
            }

            @NotNull
            public final String getHARASSMENT() {
                return "harassment";
            }

            @NotNull
            public final String getHARMFUL() {
                return "harmful";
            }

            @NotNull
            public final String getHATE() {
                return "hate";
            }

            @NotNull
            public final String getOTHER() {
                return "other";
            }

            @NotNull
            public final String getSELF_HARM() {
                return "self_harm";
            }

            @NotNull
            public final String getSENSITIVE() {
                return "sensitive";
            }

            @NotNull
            public final String getSEXUALLY_EXPLICIT() {
                return "sexually_explicit";
            }

            @NotNull
            public final String getTOXIC() {
                return "toxic";
            }

            @NotNull
            public final String getVIOLENCE() {
                return "violence";
            }

            @NotNull
            public final String getVULGAR() {
                return "vulgar";
            }

            @Deprecated
            public static /* synthetic */ void getHARMFUL$annotations() {
            }
        }
    }
}
