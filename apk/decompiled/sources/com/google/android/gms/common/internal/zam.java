package com.google.android.gms.common.internal;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zam extends com.google.android.gms.internal.base.zaa implements IInterface {
    public final IObjectWrapper d(ObjectWrapper objectWrapper, zax zaxVar) {
        Parcel parcelC = c();
        com.google.android.gms.internal.base.zac.b(parcelC, objectWrapper);
        parcelC.writeInt(1);
        zaxVar.writeToParcel(parcelC, 0);
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.k.transact(2, parcelC, parcelObtain, 0);
                parcelObtain.readException();
                parcelC.recycle();
                IObjectWrapper iObjectWrapperD = IObjectWrapper.Stub.d(parcelObtain.readStrongBinder());
                parcelObtain.recycle();
                return iObjectWrapperD;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } catch (Throwable th) {
            parcelC.recycle();
            throw th;
        }
    }
}
