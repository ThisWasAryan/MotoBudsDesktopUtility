package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.content.MultipartKt", f = "Multipart.kt", l = {203, 208}, m = "readAllParts", v = 1)
final class MultipartKt$readAllParts$1 extends ContinuationImpl {
    public MultiPartData i;
    public ArrayList j;
    public /* synthetic */ Object k;
    public int l;

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0044 -> B:18:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            r6.k = r7
            int r0 = r6.l
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r6.l = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L50
            r4 = 2
            if (r0 == r3) goto L23
            if (r0 != r4) goto L1d
            java.util.ArrayList r0 = r6.j
            io.ktor.http.content.MultiPartData r2 = r6.i
            kotlin.ResultKt.b(r7)
            goto L47
        L1d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r2
        L23:
            io.ktor.http.content.MultiPartData r0 = r6.i
            kotlin.ResultKt.b(r7)
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7
            if (r7 != 0) goto L2f
            kotlin.collections.EmptyList r6 = kotlin.collections.EmptyList.f
            return r6
        L2f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r7)
            r5 = r2
            r2 = r0
            r0 = r5
        L3a:
            r6.i = r2
            r6.j = r0
            r6.l = r4
            java.lang.Object r7 = r2.a(r6)
            if (r7 != r1) goto L47
            return r1
        L47:
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7
            if (r7 != 0) goto L4c
            return r0
        L4c:
            r0.add(r7)
            goto L3a
        L50:
            kotlin.ResultKt.b(r7)
            r6.i = r2
            r6.l = r3
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.content.MultipartKt$readAllParts$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
