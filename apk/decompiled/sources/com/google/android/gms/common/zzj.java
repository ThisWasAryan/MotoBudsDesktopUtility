package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import defpackage.j;
import defpackage.yb;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzj extends com.google.android.gms.common.internal.zzz {
    public final int l;

    public zzj(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        if (bArr.length == 25) {
            this.l = Arrays.hashCode(bArr);
        } else {
            yb.g();
            throw null;
        }
    }

    public static byte[] d(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            j.i(e);
            return null;
        }
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final IObjectWrapper b() {
        return new ObjectWrapper(g());
    }

    public final boolean equals(Object obj) {
        IObjectWrapper iObjectWrapperB;
        if (obj != null && (obj instanceof com.google.android.gms.common.internal.zzaa)) {
            try {
                com.google.android.gms.common.internal.zzaa zzaaVar = (com.google.android.gms.common.internal.zzaa) obj;
                if (zzaaVar.f() == this.l && (iObjectWrapperB = zzaaVar.b()) != null) {
                    return Arrays.equals(g(), (byte[]) ObjectWrapper.g(iObjectWrapperB));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final int f() {
        return this.l;
    }

    public abstract byte[] g();

    public final int hashCode() {
        return this.l;
    }
}
