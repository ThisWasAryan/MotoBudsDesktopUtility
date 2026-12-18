package com.motorola.budslib.kmp.handshake;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/handshake/ModelMetadata;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class ModelMetadata {
    public final String a;
    public final byte[] b;

    public ModelMetadata(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ModelMetadata.class != obj.getClass()) {
            return false;
        }
        ModelMetadata modelMetadata = (ModelMetadata) obj;
        return this.a.equals(modelMetadata.a) && Arrays.equals(this.b, modelMetadata.b);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.b) + (this.a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return e3.m("ModelMetadata(modelId=", this.a, ", antiSpoofingPublicKey=", Arrays.toString(this.b), ", modelName=null)");
    }
}
