package com.motorola.uxcore.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public interface IUxCoreService extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class _Parcel {
    }

    boolean H1(String str);

    boolean L2(String str, MotoAiManager$mIUxCoreServiceCallback$1 motoAiManager$mIUxCoreServiceCallback$1);

    void z(QueryRequestParcelable queryRequestParcelable);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements IUxCoreService {
        public static final /* synthetic */ int k = 0;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements IUxCoreService {
            public IBinder k;

            @Override // com.motorola.uxcore.sdk.IUxCoreService
            public final boolean H1(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.uxcore.sdk.IUxCoreService");
                    parcelObtain.writeString(str);
                    this.k.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.motorola.uxcore.sdk.IUxCoreService
            public final boolean L2(String str, MotoAiManager$mIUxCoreServiceCallback$1 motoAiManager$mIUxCoreServiceCallback$1) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.uxcore.sdk.IUxCoreService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(motoAiManager$mIUxCoreServiceCallback$1);
                    this.k.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.k;
            }

            @Override // com.motorola.uxcore.sdk.IUxCoreService
            public final void z(QueryRequestParcelable queryRequestParcelable) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.uxcore.sdk.IUxCoreService");
                    parcelObtain.writeInt(1);
                    queryRequestParcelable.writeToParcel(parcelObtain, 0);
                    this.k.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.motorola.uxcore.sdk.IUxCoreService");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.motorola.uxcore.sdk.IUxCoreService");
                return true;
            }
            IUxCoreServiceCallback iUxCoreServiceCallback = null;
            QueryRequestParcelable queryRequestParcelable = null;
            if (i != 1) {
                if (i == 2) {
                    boolean zH1 = H1(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zH1 ? 1 : 0);
                    return true;
                }
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                QueryRequestParcelable.Companion companion = QueryRequestParcelable.INSTANCE;
                if (parcel.readInt() != 0) {
                    companion.getClass();
                    queryRequestParcelable = new QueryRequestParcelable(parcel);
                }
                z(queryRequestParcelable);
                parcel2.writeNoException();
                return true;
            }
            String string = parcel.readString();
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.motorola.uxcore.sdk.IUxCoreServiceCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IUxCoreServiceCallback)) {
                    IUxCoreServiceCallback.Stub.Proxy proxy = new IUxCoreServiceCallback.Stub.Proxy();
                    proxy.k = strongBinder;
                    iUxCoreServiceCallback = proxy;
                } else {
                    iUxCoreServiceCallback = (IUxCoreServiceCallback) iInterfaceQueryLocalInterface;
                }
            }
            boolean zL2 = L2(string, (MotoAiManager$mIUxCoreServiceCallback$1) iUxCoreServiceCallback);
            parcel2.writeNoException();
            parcel2.writeInt(zL2 ? 1 : 0);
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements IUxCoreService {
        @Override // com.motorola.uxcore.sdk.IUxCoreService
        public final boolean H1(String str) {
            return false;
        }

        @Override // com.motorola.uxcore.sdk.IUxCoreService
        public final boolean L2(String str, MotoAiManager$mIUxCoreServiceCallback$1 motoAiManager$mIUxCoreServiceCallback$1) {
            return false;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.motorola.uxcore.sdk.IUxCoreService
        public final void z(QueryRequestParcelable queryRequestParcelable) {
        }
    }
}
