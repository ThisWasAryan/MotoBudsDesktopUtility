package io.ktor.util.cio;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import io.ktor.utils.io.ByteReadChannel;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
@DebugMetadata(c = "io.ktor.util.cio.ReadersJvmKt", f = "ReadersJvm.kt", l = {DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER}, m = "pass", v = 1)
@SourceDebugExtension
final class ReadersJvmKt$pass$1 extends ContinuationImpl {
    public ByteReadChannel i;
    public ByteBuffer j;
    public Function1 k;
    public int l;
    public /* synthetic */ Object m;
    public int n;

    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x0047 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0045 -> B:14:0x0048). Please report as a decompilation issue!!! */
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
            r6.m = r7
            int r0 = r6.n
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r6.n = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L27
            if (r0 != r3) goto L21
            int r0 = r6.l
            kotlin.jvm.functions.Function1 r2 = r6.k
            java.nio.ByteBuffer r4 = r6.j
            io.ktor.utils.io.ByteReadChannel r5 = r6.i
            kotlin.ResultKt.b(r7)
            r7 = r4
            r4 = r2
            r2 = r5
            goto L48
        L21:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r2
        L27:
            kotlin.ResultKt.b(r7)
            r7 = 0
            r0 = r7
            r7 = r2
            r4 = r7
        L2e:
            boolean r5 = r2.f()
            if (r5 != 0) goto L4f
            r7.clear()
            r6.i = r2
            r6.j = r7
            r6.k = r4
            r6.l = r0
            r6.n = r3
            java.lang.Object r5 = io.ktor.utils.io.ByteReadChannelOperations_jvmKt.a(r2, r7, r6)
            if (r5 != r1) goto L48
            return r1
        L48:
            r7.flip()
            r4.i(r7)
            goto L2e
        L4f:
            java.lang.Throwable r6 = r2.c()
            if (r6 != 0) goto L58
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L58:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.cio.ReadersJvmKt$pass$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
