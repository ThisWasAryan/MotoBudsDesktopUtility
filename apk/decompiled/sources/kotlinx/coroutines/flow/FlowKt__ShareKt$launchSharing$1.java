package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {210, 214, 215, 221}, m = "invokeSuspend", v = 1)
final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ SharingStarted k;
    public final /* synthetic */ Flow l;
    public final /* synthetic */ MutableSharedFlow m;
    public final /* synthetic */ Float n;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend", v = 1)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {
        public /* synthetic */ int j;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.j = ((Number) obj).intValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.j;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            return Boolean.valueOf(i > 0);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlinx/coroutines/flow/SharingCommand;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {223}, m = "invokeSuspend", v = 1)
    final class AnonymousClass2 extends SuspendLambda implements Function2<SharingCommand, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ Object k;
        public final /* synthetic */ Flow l;
        public final /* synthetic */ MutableSharedFlow m;
        public final /* synthetic */ Float n;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2$WhenMappings */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
        public static final /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[SharingCommand.values().length];
                try {
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    SharingCommand sharingCommand = SharingCommand.f;
                    iArr[1] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    SharingCommand sharingCommand2 = SharingCommand.f;
                    iArr[2] = 3;
                } catch (NoSuchFieldError unused3) {
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Flow flow, MutableSharedFlow mutableSharedFlow, Float f, Continuation continuation) {
            super(2, continuation);
            this.l = flow;
            this.m = mutableSharedFlow;
            this.n = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.l, this.m, this.n, continuation);
            anonymousClass2.k = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((SharingCommand) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SharingCommand sharingCommand = (SharingCommand) this.k;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                int iOrdinal = sharingCommand.ordinal();
                MutableSharedFlow mutableSharedFlow = this.m;
                if (iOrdinal == 0) {
                    this.k = null;
                    this.j = 1;
                    if (this.l.b(mutableSharedFlow, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        y5.d();
                        return null;
                    }
                    Symbol symbol = SharedFlowKt.a;
                    Float f = this.n;
                    if (f == symbol) {
                        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                    }
                    ((StateFlowImpl) mutableSharedFlow).f(f);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ShareKt$launchSharing$1(SharingStarted sharingStarted, Flow flow, MutableSharedFlow mutableSharedFlow, Float f, Continuation continuation) {
        super(2, continuation);
        this.k = sharingStarted;
        this.l = flow;
        this.m = mutableSharedFlow;
        this.n = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FlowKt__ShareKt$launchSharing$1(this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlowKt__ShareKt$launchSharing$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        if (r7.b(r9, r17) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (r7.b(r9, r17) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.g(r2, r5, r17) == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.j
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 1
            kotlinx.coroutines.flow.Flow r7 = r0.l
            r8 = 2
            kotlinx.coroutines.flow.MutableSharedFlow r9 = r0.m
            if (r2 == 0) goto L28
            if (r2 == r6) goto L24
            if (r2 == r8) goto L20
            if (r2 == r5) goto L24
            if (r2 != r4) goto L1a
            goto L24
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r0)
            return r3
        L20:
            kotlin.ResultKt.b(r18)
            goto L53
        L24:
            kotlin.ResultKt.b(r18)
            goto L98
        L28:
            kotlin.ResultKt.b(r18)
            kotlinx.coroutines.flow.SharingStarted r2 = kotlinx.coroutines.flow.SharingStarted.Companion.a
            kotlinx.coroutines.flow.SharingStarted r10 = r0.k
            if (r10 != r2) goto L3a
            r0.j = r6
            java.lang.Object r0 = r7.b(r9, r0)
            if (r0 != r1) goto L98
            goto L97
        L3a:
            kotlinx.coroutines.flow.SharingStarted r2 = kotlinx.coroutines.flow.SharingStarted.Companion.b
            if (r10 != r2) goto L5c
            r2 = r9
            kotlinx.coroutines.flow.internal.AbstractSharedFlow r2 = (kotlinx.coroutines.flow.internal.AbstractSharedFlow) r2
            kotlinx.coroutines.flow.StateFlow r2 = r2.k()
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1 r4 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1
            r4.<init>(r8, r3)
            r0.j = r8
            java.lang.Object r2 = kotlinx.coroutines.flow.FlowKt.p(r2, r4, r0)
            if (r2 != r1) goto L53
            goto L97
        L53:
            r0.j = r5
            java.lang.Object r0 = r7.b(r9, r0)
            if (r0 != r1) goto L98
            goto L97
        L5c:
            r2 = r9
            kotlinx.coroutines.flow.internal.AbstractSharedFlow r2 = (kotlinx.coroutines.flow.internal.AbstractSharedFlow) r2
            kotlinx.coroutines.flow.StateFlow r13 = r2.k()
            kotlinx.coroutines.flow.StartedWhileSubscribed r10 = (kotlinx.coroutines.flow.StartedWhileSubscribed) r10
            kotlinx.coroutines.flow.StartedWhileSubscribed$command$1 r12 = new kotlinx.coroutines.flow.StartedWhileSubscribed$command$1
            r12.<init>(r10, r3)
            int r2 = kotlinx.coroutines.flow.FlowKt__MergeKt.a
            kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest r11 = new kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest
            r15 = -2
            kotlinx.coroutines.channels.BufferOverflow r16 = kotlinx.coroutines.channels.BufferOverflow.f
            kotlin.coroutines.EmptyCoroutineContext r14 = kotlin.coroutines.EmptyCoroutineContext.f
            r11.<init>(r12, r13, r14, r15, r16)
            kotlinx.coroutines.flow.StartedWhileSubscribed$command$2 r2 = new kotlinx.coroutines.flow.StartedWhileSubscribed$command$2
            r2.<init>(r8, r3)
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1 r5 = new kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1
            r5.<init>(r2, r11)
            kotlinx.coroutines.flow.Flow r2 = kotlinx.coroutines.flow.FlowKt.k(r5)
            kotlinx.coroutines.flow.Flow r2 = kotlinx.coroutines.flow.FlowKt.k(r2)
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2 r5 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2
            java.lang.Float r6 = r0.n
            r5.<init>(r7, r9, r6, r3)
            r0.j = r4
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.g(r2, r5, r0)
            if (r0 != r1) goto L98
        L97:
            return r1
        L98:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
