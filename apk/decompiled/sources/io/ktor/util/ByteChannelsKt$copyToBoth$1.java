package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.io.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.util.ByteChannelsKt$copyToBoth$1", f = "ByteChannels.kt", l = {64, 66, 67, 81, 82, 81, 82, 81, 82}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class ByteChannelsKt$copyToBoth$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object j;
    public ByteWriteChannel k;
    public ByteWriteChannel l;
    public ByteReadChannel m;
    public Source n;
    public int o;
    public int p;
    public final /* synthetic */ ByteReadChannel q;
    public final /* synthetic */ ByteWriteChannel r;
    public final /* synthetic */ ByteChannel s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannelsKt$copyToBoth$1(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteChannel byteChannel, Continuation continuation) {
        super(2, continuation);
        this.q = byteReadChannel;
        this.r = byteWriteChannel;
        this.s = byteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ByteChannelsKt$copyToBoth$1(this.q, this.r, this.s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ByteChannelsKt$copyToBoth$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:40|94|41) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:35|36|96|37|(3:40|94|41)) */
    /* JADX WARN: Code duplicated, block: B:28:0x0077 A[Catch: all -> 0x006b, TryCatch #5 {all -> 0x006b, blocks: (B:49:0x00ec, B:26:0x0071, B:28:0x0077, B:30:0x007d, B:32:0x0083, B:35:0x009a, B:54:0x00f3, B:55:0x00f6, B:56:0x00f7, B:64:0x011b, B:21:0x0067, B:36:0x009d, B:48:0x00e3, B:52:0x00f1), top: B:93:0x000b, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f7 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #5 {all -> 0x006b, blocks: (B:49:0x00ec, B:26:0x0071, B:28:0x0077, B:30:0x007d, B:32:0x0083, B:35:0x009a, B:54:0x00f3, B:55:0x00f6, B:56:0x00f7, B:64:0x011b, B:21:0x0067, B:36:0x009d, B:48:0x00e3, B:52:0x00f1), top: B:93:0x000b, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b A[Catch: all -> 0x006b, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x006b, blocks: (B:49:0x00ec, B:26:0x0071, B:28:0x0077, B:30:0x007d, B:32:0x0083, B:35:0x009a, B:54:0x00f3, B:55:0x00f6, B:56:0x00f7, B:64:0x011b, B:21:0x0067, B:36:0x009d, B:48:0x00e3, B:52:0x00f1), top: B:93:0x000b, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0166  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d8, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.g(r6, r7, r11) == r0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dc, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00dd, code lost:
    
        r7 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00df, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e0, code lost:
    
        r1 = r2;
        r6 = r3;
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0118, code lost:
    
        if (r3.h(r11) == r0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013d, code lost:
    
        if (r3.h(r11) == r0) goto L80;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00d8 -> B:49:0x00ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00e3 -> B:49:0x00ec). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.ByteChannelsKt$copyToBoth$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
