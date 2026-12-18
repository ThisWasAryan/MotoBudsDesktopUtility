package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1", f = "Deprecated.kt", l = {667, 363, 363}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class ChannelsKt__DeprecatedKt$map$1 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {
    public Function2 j;
    public ReceiveChannel k;
    public ChannelIterator l;
    public ProducerScope m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public /* synthetic */ Object s;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__DeprecatedKt$map$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e A[Catch: all -> 0x00cd, PHI: r3 r8 r9 r10 r11 r12 r13
  0x006e: PHI (r3v5 java.lang.Object) = (r3v2 java.lang.Object), (r3v10 java.lang.Object) binds: [B:22:0x0066, B:34:0x00ca] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r8v3 int) = (r8v1 int), (r8v4 int) binds: [B:22:0x0066, B:34:0x00ca] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r9v3 int) = (r9v1 int), (r9v4 int) binds: [B:22:0x0066, B:34:0x00ca] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r10v3 int) = (r10v1 int), (r10v4 int) binds: [B:22:0x0066, B:34:0x00ca] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r11v5 kotlinx.coroutines.channels.ChannelIterator) = (r11v2 kotlinx.coroutines.channels.ChannelIterator), (r11v6 kotlinx.coroutines.channels.ChannelIterator) binds: [B:22:0x0066, B:34:0x00ca] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r12v4 kotlinx.coroutines.channels.ReceiveChannel) = (r12v1 kotlinx.coroutines.channels.ReceiveChannel), (r12v6 kotlinx.coroutines.channels.ReceiveChannel) binds: [B:22:0x0066, B:34:0x00ca] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r13v4 kotlin.jvm.functions.Function2) = (r13v0 kotlin.jvm.functions.Function2), (r13v6 kotlin.jvm.functions.Function2) binds: [B:22:0x0066, B:34:0x00ca] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x00cd, blocks: (B:33:0x00b6, B:23:0x006e, B:25:0x0076), top: B:50:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0076 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #2 {all -> 0x00cd, blocks: (B:33:0x00b6, B:23:0x006e, B:25:0x0076), top: B:50:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00b4 -> B:50:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
