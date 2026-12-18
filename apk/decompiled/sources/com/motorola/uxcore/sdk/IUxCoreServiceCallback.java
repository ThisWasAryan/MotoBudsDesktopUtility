package com.motorola.uxcore.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.gson.Gson;
import com.motorola.uxcore.sdk.model.ClientResultType;
import com.motorola.uxcore.sdk.model.ResultResponse;
import com.motorola.uxcore.sdk.result.CommandResult;
import com.motorola.uxcore.sdk.result.DisplayResult;
import com.motorola.uxcore.sdk.result.StatusResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public interface IUxCoreServiceCallback extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements IUxCoreServiceCallback {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class _Parcel {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements IUxCoreServiceCallback {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements IUxCoreServiceCallback {
            public IBinder k;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.k;
            }
        }

        /* JADX WARN: Code duplicated, block: B:48:0x010c  */
        /* JADX WARN: Instruction removed from duplicated block: B:48:0x010c, please report this as an issue */
        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            ResultResponseParcelable resultResponseParcelable;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.motorola.uxcore.sdk.IUxCoreServiceCallback");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.motorola.uxcore.sdk.IUxCoreServiceCallback");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            long j = parcel.readLong();
            parcel.readInt();
            ResultResponseParcelable.Companion companion = ResultResponseParcelable.INSTANCE;
            if (parcel.readInt() != 0) {
                companion.getClass();
                resultResponseParcelable = new ResultResponseParcelable(parcel);
            } else {
                resultResponseParcelable = null;
            }
            String string = parcel.readString();
            resultResponseParcelable.getClass();
            string.getClass();
            Log.d("AI_M_M", "mIUxCoreServiceCallback onResult. statusMessage: " + string + " response: " + resultResponseParcelable.asString());
            ResultResponse resultResponse = new ResultResponse(resultResponseParcelable.getSessionId(), resultResponseParcelable.getJobId(), resultResponseParcelable.getResultType(), resultResponseParcelable.getResult(), string);
            String resultType = resultResponseParcelable.getResultType();
            int iHashCode = resultType.hashCode();
            MotoAiManager motoAiManager = ((MotoAiManager$mIUxCoreServiceCallback$1) this).k;
            if (iHashCode != -1905220446) {
                if (iHashCode != -1839152142) {
                    if (iHashCode == 1668377387 && resultType.equals("COMMAND")) {
                        IMotoAiCallback iMotoAiCallback = motoAiManager.c;
                        if (iMotoAiCallback == null) {
                            Intrinsics.f("mIMotoAiCallback");
                            throw null;
                        }
                        String str = motoAiManager.d;
                        if (str == null) {
                            Intrinsics.f("mSessionId");
                            throw null;
                        }
                        Pair pair = new Pair(str, Long.valueOf(j));
                        ClientResultType clientResultType = ClientResultType.COMMAND;
                        String strG = new Gson().g(resultResponse);
                        strG.getClass();
                        iMotoAiCallback.a(pair, clientResultType, new CommandResult(strG));
                    } else {
                        Log.e("AI_M_M", "Unexpected result: " + resultResponseParcelable.getResultType());
                    }
                } else if (resultType.equals("STATUS")) {
                    IMotoAiCallback iMotoAiCallback2 = motoAiManager.c;
                    if (iMotoAiCallback2 == null) {
                        Intrinsics.f("mIMotoAiCallback");
                        throw null;
                    }
                    String str2 = motoAiManager.d;
                    if (str2 == null) {
                        Intrinsics.f("mSessionId");
                        throw null;
                    }
                    Pair pair2 = new Pair(str2, Long.valueOf(j));
                    ClientResultType clientResultType2 = ClientResultType.STATUS;
                    String strG2 = new Gson().g(resultResponse);
                    strG2.getClass();
                    iMotoAiCallback2.a(pair2, clientResultType2, new StatusResult(strG2));
                } else {
                    Log.e("AI_M_M", "Unexpected result: " + resultResponseParcelable.getResultType());
                }
            } else if (resultType.equals("DISPLAY")) {
                IMotoAiCallback iMotoAiCallback3 = motoAiManager.c;
                if (iMotoAiCallback3 == null) {
                    Intrinsics.f("mIMotoAiCallback");
                    throw null;
                }
                String str3 = motoAiManager.d;
                if (str3 == null) {
                    Intrinsics.f("mSessionId");
                    throw null;
                }
                Pair pair3 = new Pair(str3, Long.valueOf(j));
                ClientResultType clientResultType3 = ClientResultType.DISPLAY;
                String strG3 = new Gson().g(resultResponse);
                strG3.getClass();
                iMotoAiCallback3.a(pair3, clientResultType3, new DisplayResult(strG3, null, 2, null));
            } else {
                Log.e("AI_M_M", "Unexpected result: " + resultResponseParcelable.getResultType());
            }
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
