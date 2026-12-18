package com.google.firebase;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import defpackage.wa;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class FirebaseExceptionMapper implements StatusExceptionMapper {
    @Override // com.google.android.gms.common.api.internal.StatusExceptionMapper
    public final Exception a(Status status) {
        String strE;
        String strE2;
        int i = status.f;
        int i2 = status.f;
        String str = status.g;
        if (i == 8) {
            if (str == null) {
                switch (i2) {
                    case -1:
                        strE2 = "SUCCESS_CACHE";
                        break;
                    case 0:
                        strE2 = "SUCCESS";
                        break;
                    case 1:
                    case 9:
                    case 11:
                    case 12:
                    default:
                        strE2 = wa.e(i2, "unknown status code: ");
                        break;
                    case 2:
                        strE2 = "SERVICE_VERSION_UPDATE_REQUIRED";
                        break;
                    case 3:
                        strE2 = "SERVICE_DISABLED";
                        break;
                    case 4:
                        strE2 = "SIGN_IN_REQUIRED";
                        break;
                    case 5:
                        strE2 = "INVALID_ACCOUNT";
                        break;
                    case 6:
                        strE2 = "RESOLUTION_REQUIRED";
                        break;
                    case 7:
                        strE2 = "NETWORK_ERROR";
                        break;
                    case 8:
                        strE2 = "INTERNAL_ERROR";
                        break;
                    case 10:
                        strE2 = "DEVELOPER_ERROR";
                        break;
                    case 13:
                        strE2 = "ERROR";
                        break;
                    case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                        strE2 = "INTERRUPTED";
                        break;
                    case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                        strE2 = "TIMEOUT";
                        break;
                    case 16:
                        strE2 = "CANCELED";
                        break;
                    case 17:
                        strE2 = "API_NOT_CONNECTED";
                        break;
                    case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                        strE2 = "DEAD_CLIENT";
                        break;
                    case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                        strE2 = "REMOTE_EXCEPTION";
                        break;
                    case 20:
                        strE2 = "CONNECTION_SUSPENDED_DURING_CALL";
                        break;
                    case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                        strE2 = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                        break;
                    case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                        strE2 = "RECONNECTION_TIMED_OUT";
                        break;
                }
            } else {
                strE2 = str;
            }
            return new FirebaseException(strE2);
        }
        if (str == null) {
            switch (i2) {
                case -1:
                    strE = "SUCCESS_CACHE";
                    break;
                case 0:
                    strE = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strE = wa.e(i2, "unknown status code: ");
                    break;
                case 2:
                    strE = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strE = "SERVICE_DISABLED";
                    break;
                case 4:
                    strE = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strE = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strE = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strE = "NETWORK_ERROR";
                    break;
                case 8:
                    strE = "INTERNAL_ERROR";
                    break;
                case 10:
                    strE = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strE = "ERROR";
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    strE = "INTERRUPTED";
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    strE = "TIMEOUT";
                    break;
                case 16:
                    strE = "CANCELED";
                    break;
                case 17:
                    strE = "API_NOT_CONNECTED";
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    strE = "DEAD_CLIENT";
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    strE = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strE = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    strE = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    strE = "RECONNECTION_TIMED_OUT";
                    break;
            }
        } else {
            strE = str;
        }
        return new FirebaseApiNotAvailableException(strE);
    }
}
