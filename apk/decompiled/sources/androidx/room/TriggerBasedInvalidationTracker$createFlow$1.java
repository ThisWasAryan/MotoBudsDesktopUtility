package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", ""}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", f = "InvalidationTracker.kt", l = {239, 239, 243}, m = "invokeSuspend")
final class TriggerBasedInvalidationTracker$createFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super Set<? extends String>>, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ TriggerBasedInvalidationTracker l;
    public final /* synthetic */ int[] m;
    public final /* synthetic */ String[] n;

    /* JADX INFO: renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", f = "InvalidationTracker.kt", l = {239}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ TriggerBasedInvalidationTracker k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, Continuation continuation) {
            super(2, continuation);
            this.k = triggerBasedInvalidationTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                this.j = 1;
                if (this.k.f(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    final class AnonymousClass2<T> implements FlowCollector {
        public final /* synthetic */ Ref.ObjectRef f;
        public final /* synthetic */ FlowCollector g;
        public final /* synthetic */ String[] h;
        public final /* synthetic */ int[] i;

        public AnonymousClass2(Ref.ObjectRef objectRef, FlowCollector flowCollector, String[] strArr, int[] iArr) {
            this.f = objectRef;
            this.g = flowCollector;
            this.h = strArr;
            this.i = iArr;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0019  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
        
            if (r10.emit(r0, r3) == r4) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
        
            if (r10.emit(r0, r3) == r4) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x009b, code lost:
        
            return r4;
         */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(int[] r17, kotlin.coroutines.Continuation r18) {
            /*
                r16 = this;
                r0 = r16
                r1 = r17
                r2 = r18
                boolean r3 = r2 instanceof androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
                if (r3 == 0) goto L19
                r3 = r2
                androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = (androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1) r3
                int r4 = r3.l
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = r4 & r5
                if (r6 == 0) goto L19
                int r4 = r4 - r5
                r3.l = r4
                goto L1e
            L19:
                androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
                r3.<init>(r0, r2)
            L1e:
                java.lang.Object r2 = r3.j
                kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                int r5 = r3.l
                r6 = 0
                kotlin.jvm.internal.Ref$ObjectRef r7 = r0.f
                r8 = 2
                r9 = 1
                if (r5 == 0) goto L3c
                if (r5 == r9) goto L36
                if (r5 != r8) goto L30
                goto L36
            L30:
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j.m(r0)
                return r6
            L36:
                int[] r0 = r3.i
                kotlin.ResultKt.b(r2)
                goto L9d
            L3c:
                kotlin.ResultKt.b(r2)
                java.lang.Object r2 = r7.f
                java.lang.String[] r5 = r0.h
                kotlinx.coroutines.flow.FlowCollector r10 = r0.g
                if (r2 != 0) goto L56
                java.util.Set r0 = kotlin.collections.ArraysKt.Z(r5)
                r3.i = r1
                r3.l = r9
                java.lang.Object r0 = r10.emit(r0, r3)
                if (r0 != r4) goto L9c
                goto L9b
            L56:
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                int r9 = r5.length
                r11 = 0
                r12 = r11
            L5e:
                if (r11 >= r9) goto L87
                r13 = r5[r11]
                int r14 = r12 + 1
                java.lang.Object r15 = r7.f
                if (r15 == 0) goto L7f
                int[] r15 = (int[]) r15
                r18 = r6
                int[] r6 = r0.i
                r6 = r6[r12]
                r12 = r15[r6]
                r6 = r1[r6]
                if (r12 == r6) goto L79
                r2.add(r13)
            L79:
                int r11 = r11 + 1
                r6 = r18
                r12 = r14
                goto L5e
            L7f:
                r18 = r6
                java.lang.String r0 = "Required value was null."
                defpackage.j.m(r0)
                return r18
            L87:
                boolean r0 = r2.isEmpty()
                if (r0 != 0) goto L9c
                java.util.Set r0 = kotlin.collections.CollectionsKt.o0(r2)
                r3.i = r1
                r3.l = r8
                java.lang.Object r0 = r10.emit(r0, r3)
                if (r0 != r4) goto L9c
            L9b:
                return r4
            L9c:
                r0 = r1
            L9d:
                r7.f = r0
                kotlin.Unit r0 = kotlin.Unit.a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$createFlow$1.AnonymousClass2.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$createFlow$1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, int[] iArr, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.l = triggerBasedInvalidationTracker;
        this.m = iArr;
        this.n = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TriggerBasedInvalidationTracker$createFlow$1 triggerBasedInvalidationTracker$createFlow$1 = new TriggerBasedInvalidationTracker$createFlow$1(this.l, this.m, this.n, continuation);
        triggerBasedInvalidationTracker$createFlow$1.k = obj;
        return triggerBasedInvalidationTracker$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((TriggerBasedInvalidationTracker$createFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        return CoroutineSingletons.f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (kotlinx.coroutines.BuildersKt.f((kotlin.coroutines.CoroutineContext) r11, r6, r10) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r10.j
            r2 = 0
            int[] r3 = r10.m
            r4 = 3
            r5 = 2
            r6 = 1
            androidx.room.TriggerBasedInvalidationTracker r7 = r10.l
            if (r1 == 0) goto L35
            if (r1 == r6) goto L2d
            if (r1 == r5) goto L25
            if (r1 == r4) goto L1a
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            return r2
        L1a:
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Throwable -> L23
            kotlin.KotlinNothingValueException r10 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L23
            r10.<init>()     // Catch: java.lang.Throwable -> L23
            throw r10     // Catch: java.lang.Throwable -> L23
        L23:
            r10 = move-exception
            goto L7e
        L25:
            java.lang.Object r1 = r10.k
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.b(r11)
            goto L67
        L2d:
            java.lang.Object r1 = r10.k
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.b(r11)
            goto L55
        L35:
            kotlin.ResultKt.b(r11)
            java.lang.Object r11 = r10.k
            kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
            androidx.room.ObservedTableStates r1 = r7.h
            boolean r1 = r1.a(r3)
            if (r1 == 0) goto L68
            androidx.room.RoomDatabase r1 = r7.a
            r10.k = r11
            r10.j = r6
            r6 = 0
            kotlin.coroutines.CoroutineContext r1 = androidx.room.util.DBUtil.b(r1, r6, r10)
            if (r1 != r0) goto L52
            goto L66
        L52:
            r9 = r1
            r1 = r11
            r11 = r9
        L55:
            kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1 r6 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1
            r6.<init>(r7, r2)
            r10.k = r1
            r10.j = r5
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.f(r11, r6, r10)
            if (r11 != r0) goto L67
        L66:
            return r0
        L67:
            r11 = r1
        L68:
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L23
            r1.<init>()     // Catch: java.lang.Throwable -> L23
            androidx.room.ObservedTableVersions r5 = r7.i     // Catch: java.lang.Throwable -> L23
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2 r6 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2     // Catch: java.lang.Throwable -> L23
            java.lang.String[] r8 = r10.n     // Catch: java.lang.Throwable -> L23
            r6.<init>(r1, r11, r8, r3)     // Catch: java.lang.Throwable -> L23
            r10.k = r2     // Catch: java.lang.Throwable -> L23
            r10.j = r4     // Catch: java.lang.Throwable -> L23
            r5.a(r6, r10)     // Catch: java.lang.Throwable -> L23
            return r0
        L7e:
            androidx.room.ObservedTableStates r11 = r7.h
            r11.b(r3)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$createFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
