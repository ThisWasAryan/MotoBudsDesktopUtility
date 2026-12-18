package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.snapshots.ObserverHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", f = "SnapshotFlow.kt", l = {144, 148, 170}, m = "invokeSuspend")
@SourceDebugExtension
final class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 extends SuspendLambda implements Function2<FlowCollector<Object>, Continuation<? super Unit>, Object> {
    public MutableScatterSet j;
    public Function1 k;
    public Channel l;
    public ObserverHandle m;
    public Object n;
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ Function0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.q = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 snapshotStateKt__SnapshotFlowKt$snapshotFlow$1 = new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(this.q, continuation);
        snapshotStateKt__SnapshotFlowKt$snapshotFlow$1.p = obj;
        return snapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        return CoroutineSingletons.f;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8 A[Catch: all -> 0x002c, TryCatch #4 {all -> 0x002c, blocks: (B:8:0x0022, B:29:0x00ac, B:32:0x00c2, B:34:0x00c7, B:37:0x00d5, B:39:0x00ea, B:41:0x00f8, B:43:0x0102, B:58:0x0137, B:61:0x0146, B:65:0x015c, B:67:0x0165, B:78:0x018d, B:79:0x0190, B:47:0x0113, B:53:0x0128, B:15:0x0043, B:18:0x0058, B:21:0x007f, B:25:0x0092, B:86:0x01a0, B:87:0x01a3, B:62:0x0151, B:64:0x0159, B:76:0x0189, B:77:0x018c, B:63:0x0155, B:22:0x0087, B:24:0x008f, B:84:0x019c, B:85:0x019f, B:23:0x008b), top: B:97:0x000c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0102 A[Catch: all -> 0x002c, TryCatch #4 {all -> 0x002c, blocks: (B:8:0x0022, B:29:0x00ac, B:32:0x00c2, B:34:0x00c7, B:37:0x00d5, B:39:0x00ea, B:41:0x00f8, B:43:0x0102, B:58:0x0137, B:61:0x0146, B:65:0x015c, B:67:0x0165, B:78:0x018d, B:79:0x0190, B:47:0x0113, B:53:0x0128, B:15:0x0043, B:18:0x0058, B:21:0x007f, B:25:0x0092, B:86:0x01a0, B:87:0x01a3, B:62:0x0151, B:64:0x0159, B:76:0x0189, B:77:0x018c, B:63:0x0155, B:22:0x0087, B:24:0x008f, B:84:0x019c, B:85:0x019f, B:23:0x008b), top: B:97:0x000c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0111  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x017b -> B:71:0x017c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:41:0x00f8
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
