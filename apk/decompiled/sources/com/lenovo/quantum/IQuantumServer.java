package com.lenovo.quantum;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.lenovo.quantum.core.apibridge.dataV1.AndroidInputData;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface IQuantumServer extends IInterface {
    public static final String DESCRIPTOR = "com.lenovo.quantum.IQuantumServer";

    void abortJob(long j);

    void registerCallback(IQuantumCallback iQuantumCallback);

    long sendCommand(String str, AndroidInputData androidInputData);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements IQuantumServer {
        static final int TRANSACTION_abortJob = 2;
        static final int TRANSACTION_registerCallback = 3;
        static final int TRANSACTION_sendCommand = 1;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements IQuantumServer {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.lenovo.quantum.IQuantumServer
            public void abortJob(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IQuantumServer.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IQuantumServer.DESCRIPTOR;
            }

            @Override // com.lenovo.quantum.IQuantumServer
            public void registerCallback(IQuantumCallback iQuantumCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IQuantumServer.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iQuantumCallback);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.lenovo.quantum.IQuantumServer
            public long sendCommand(String str, AndroidInputData androidInputData) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IQuantumServer.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (androidInputData != null) {
                        parcelObtain.writeInt(1);
                        androidInputData.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IQuantumServer.DESCRIPTOR);
        }

        public static IQuantumServer asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IQuantumServer.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IQuantumServer)) ? new Proxy(iBinder) : (IQuantumServer) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IQuantumServer.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IQuantumServer.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                long jSendCommand = sendCommand(parcel.readString(), parcel.readInt() != 0 ? AndroidInputData.INSTANCE.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeLong(jSendCommand);
            } else if (i == 2) {
                abortJob(parcel.readLong());
                parcel2.writeNoException();
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                registerCallback(IQuantumCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
