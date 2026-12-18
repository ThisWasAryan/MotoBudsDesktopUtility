package com.google.android.appfunctions.schema.internal.dependencies;

import com.google.android.appfunctions.schema.internal.dependencies.zzb;
import com.google.android.appfunctions.schema.internal.dependencies.zzc;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzc<MessageType extends zzc<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> implements zzce {
    protected transient int memoizedHashCode;

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzce
    public final zzt b() {
        try {
            int iE = ((zzax) this).e(null);
            zzt zztVar = zzt.g;
            byte[] bArr = new byte[iE];
            boolean z = zzac.b;
            zzz zzzVar = new zzz(iE, bArr);
            zzax zzaxVar = (zzax) this;
            zzcs zzcsVarA = zzco.c.a(zzaxVar.getClass());
            Object obj = zzzVar.a;
            zzcsVarA.c(zzaxVar, obj != null ? (zzad) obj : new zzad(zzzVar));
            int i = zzzVar.e;
            if (iE - i > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (iE - i >= 0) {
                return new zzr(bArr);
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public int d() {
        throw new UnsupportedOperationException();
    }

    public int e(zzcs zzcsVar) {
        int iD = d();
        if (iD != -1) {
            return iD;
        }
        int iA = zzcsVar.a(this);
        f(iA);
        return iA;
    }

    public void f(int i) {
        throw new UnsupportedOperationException();
    }
}
