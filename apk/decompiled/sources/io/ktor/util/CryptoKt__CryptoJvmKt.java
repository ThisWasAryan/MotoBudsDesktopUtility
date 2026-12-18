package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 5, mv = {2, 3, 0}, xi = WindowInsetsSides.e, xs = "io/ktor/util/CryptoKt")
final /* synthetic */ class CryptoKt__CryptoJvmKt {
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005d -> B:23:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(java.lang.CharSequence r8, int r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            boolean r0 = r10 instanceof io.ktor.util.CryptoKt__CryptoJvmKt$generateNonceLong$1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.util.CryptoKt__CryptoJvmKt$generateNonceLong$1 r0 = (io.ktor.util.CryptoKt__CryptoJvmKt$generateNonceLong$1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            io.ktor.util.CryptoKt__CryptoJvmKt$generateNonceLong$1 r0 = new io.ktor.util.CryptoKt__CryptoJvmKt$generateNonceLong$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.m
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.n
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L30
            int r8 = r0.l
            int r9 = r0.k
            java.lang.StringBuilder r2 = r0.j
            java.lang.StringBuilder r5 = r0.i
            kotlin.ResultKt.b(r10)
            goto L60
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            r8 = 0
            return r8
        L37:
            kotlin.ResultKt.b(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            if (r8 == 0) goto L44
            r10.append(r8)
        L44:
            r2 = r10
            r5 = r2
            r8 = r4
        L47:
            int r10 = r2.length()
            if (r9 <= r10) goto L73
            kotlinx.coroutines.channels.BufferedChannel r10 = io.ktor.util.NonceKt.g
            r0.i = r5
            r0.j = r2
            r0.k = r9
            r0.l = r8
            r0.n = r3
            java.lang.Object r10 = r10.n(r0)
            if (r10 != r1) goto L60
            return r1
        L60:
            java.lang.String r10 = (java.lang.String) r10
            int r6 = r2.length()
            int r6 = r9 - r6
            int r7 = r10.length()
            if (r6 <= r7) goto L6f
            r6 = r7
        L6f:
            r2.append(r10, r4, r6)
            goto L47
        L73:
            java.lang.String r8 = r5.toString()
            java.lang.String r8 = r8.substring(r4, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.CryptoKt__CryptoJvmKt.a(java.lang.CharSequence, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
