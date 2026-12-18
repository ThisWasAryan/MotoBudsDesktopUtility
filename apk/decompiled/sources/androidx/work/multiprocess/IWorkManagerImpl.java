package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface IWorkManagerImpl extends IInterface {
    public static final String i = "androidx$work$multiprocess$IWorkManagerImpl".replace('$', '.');

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements IWorkManagerImpl {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }
    }

    void D1();

    void H();

    void K3();

    void L();

    void Q1();

    void T2();

    void Y();

    void g2();

    void l0();

    void q2();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements IWorkManagerImpl {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements IWorkManagerImpl {
            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return null;
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = IWorkManagerImpl.i;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.createByteArray();
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    l0();
                    return true;
                case 2:
                    parcel.readString();
                    parcel.createByteArray();
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    Q1();
                    return true;
                case 3:
                    parcel.createByteArray();
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    T2();
                    return true;
                case 4:
                    parcel.readString();
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    K3();
                    return true;
                case 5:
                    parcel.readString();
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    L();
                    return true;
                case 6:
                    parcel.readString();
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    H();
                    return true;
                case 7:
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    g2();
                    return true;
                case 8:
                    parcel.createByteArray();
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    D1();
                    return true;
                case 9:
                    parcel.createByteArray();
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    Y();
                    return true;
                case 10:
                    parcel.createByteArray();
                    IWorkManagerImplCallback.Stub.c(parcel.readStrongBinder());
                    q2();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
