package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/room/TransactionScope;"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1", f = "InvalidationTracker.kt", l = {318, 319}, m = "invokeSuspend")
@SourceDebugExtension
final class TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1 extends SuspendLambda implements Function2<TransactionScope<Unit>, Continuation<? super Unit>, Object> {
    public ObservedTableStates.ObserveOp[] j;
    public TriggerBasedInvalidationTracker k;
    public Transactor l;
    public int m;
    public int n;
    public int o;
    public int p;
    public final /* synthetic */ ObservedTableStates.ObserveOp[] q;
    public final /* synthetic */ TriggerBasedInvalidationTracker r;
    public final /* synthetic */ Transactor s;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[ObservedTableStates.ObserveOp.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ObservedTableStates.ObserveOp observeOp = ObservedTableStates.ObserveOp.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ObservedTableStates.ObserveOp observeOp2 = ObservedTableStates.ObserveOp.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(ObservedTableStates.ObserveOp[] observeOpArr, TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, Transactor transactor, Continuation continuation) {
        super(2, continuation);
        this.q = observeOpArr;
        this.r = triggerBasedInvalidationTracker;
        this.s = transactor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(this.q, this.r, this.s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1) create((TransactionScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0072 -> B:26:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r11.p
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto Ld
            if (r1 != r3) goto L1d
        Ld:
            int r1 = r11.o
            int r5 = r11.n
            int r6 = r11.m
            androidx.room.Transactor r7 = r11.l
            androidx.room.TriggerBasedInvalidationTracker r8 = r11.k
            androidx.room.ObservedTableStates$ObserveOp[] r9 = r11.j
            kotlin.ResultKt.b(r12)
            goto L57
        L1d:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            return r2
        L23:
            kotlin.ResultKt.b(r12)
            androidx.room.ObservedTableStates$ObserveOp[] r12 = r11.q
            int r1 = r12.length
            r5 = 0
            androidx.room.TriggerBasedInvalidationTracker r6 = r11.r
            androidx.room.Transactor r7 = r11.s
            r9 = r12
            r12 = r5
            r8 = r6
        L31:
            if (r5 >= r1) goto L75
            r6 = r9[r5]
            int r10 = r12 + 1
            int r6 = r6.ordinal()
            if (r6 == 0) goto L72
            if (r6 == r4) goto L5d
            if (r6 != r3) goto L59
            r11.j = r9
            r11.k = r8
            r11.l = r7
            r11.m = r10
            r11.n = r5
            r11.o = r1
            r11.p = r3
            java.lang.Object r12 = androidx.room.TriggerBasedInvalidationTracker.c(r8, r7, r12, r11)
            if (r12 != r0) goto L56
            goto L71
        L56:
            r6 = r10
        L57:
            r12 = r6
            goto L73
        L59:
            defpackage.y5.d()
            return r2
        L5d:
            r11.j = r9
            r11.k = r8
            r11.l = r7
            r11.m = r10
            r11.n = r5
            r11.o = r1
            r11.p = r4
            java.lang.Object r12 = androidx.room.TriggerBasedInvalidationTracker.b(r8, r7, r12, r11)
            if (r12 != r0) goto L56
        L71:
            return r0
        L72:
            r12 = r10
        L73:
            int r5 = r5 + r4
            goto L31
        L75:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
