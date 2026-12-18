package com.motorola.motobuds.data;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/CodecStatusInfo;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final /* data */ class CodecStatusInfo {
    public final CodecConfigInfo a;
    public final List b;
    public final List c;
    public final List d;

    public CodecStatusInfo(CodecConfigInfo codecConfigInfo, List list, List list2, List list3) {
        this.a = codecConfigInfo;
        this.b = list;
        this.c = list2;
        this.d = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CodecStatusInfo)) {
            return false;
        }
        CodecStatusInfo codecStatusInfo = (CodecStatusInfo) obj;
        return Intrinsics.a(this.a, codecStatusInfo.a) && this.b.equals(codecStatusInfo.b) && this.c.equals(codecStatusInfo.c) && this.d.equals(codecStatusInfo.d);
    }

    public final int hashCode() {
        CodecConfigInfo codecConfigInfo = this.a;
        return this.d.hashCode() + l.f(this.c, l.f(this.b, (codecConfigInfo == null ? 0 : codecConfigInfo.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "CodecStatusInfo(current=" + this.a + ", local=" + this.b + ", selectable=" + this.c + ", remote=" + this.d + ")";
    }
}
