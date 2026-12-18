package kotlin.uuid;

import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/uuid/UuidKt")
@SourceDebugExtension
class UuidKt__UuidKt extends UuidKt__UuidJVMKt {
    public static final void b(String str, int i, String str2) {
        str.getClass();
        StringBuilder sbQ = e3.q("Expected ", i, str2, " at index ", ", but was '");
        sbQ.append(str.charAt(i));
        sbQ.append('\'');
        throw new IllegalArgumentException(sbQ.toString());
    }
}
