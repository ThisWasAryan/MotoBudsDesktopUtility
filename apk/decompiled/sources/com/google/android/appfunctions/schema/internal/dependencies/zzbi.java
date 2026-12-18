package com.google.android.appfunctions.schema.internal.dependencies;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbi {
    public static final byte[] a;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        ByteBuffer.wrap(bArr);
        zzv zzvVar = new zzv();
        try {
            int i = zzvVar.a;
            if (i > 0) {
                zzvVar.a = i;
            } else {
                zzvVar.a = 0;
            }
        } catch (zzbk e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(int i, int i2, int i3, byte[] bArr) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }
}
