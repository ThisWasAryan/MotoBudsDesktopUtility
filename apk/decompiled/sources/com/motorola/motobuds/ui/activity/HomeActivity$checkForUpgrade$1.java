package com.motorola.motobuds.ui.activity;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.common.UpdateType;
import defpackage.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1", f = "HomeActivity.kt", l = {245}, m = "invokeSuspend", v = 2)
final class HomeActivity$checkForUpgrade$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ HomeActivity k;
    public final /* synthetic */ long l;

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1$1", f = "HomeActivity.kt", l = {258, 274, 292, 300, 343}, m = "invokeSuspend", v = 2)
    @SourceDebugExtension
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public List j;
        public List k;
        public HomeActivity l;
        public Iterator m;
        public UpdateType n;
        public UpdateType o;
        public Object p;
        public Object q;
        public long r;
        public long s;
        public int t;
        public int u;
        public /* synthetic */ Object v;
        public final /* synthetic */ HomeActivity w;
        public final /* synthetic */ long x;

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/motorola/motobuds/common/UpdateType;", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1$1$1", f = "HomeActivity.kt", l = {251}, m = "invokeSuspend", v = 2)
        final class C00881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends UpdateType, ? extends Result<? extends Long>>>, Object> {
            public UpdateType j;
            public int k;
            public final /* synthetic */ HomeActivity l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00881(HomeActivity homeActivity, Continuation continuation) {
                super(2, continuation);
                this.l = homeActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00881(this.l, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00881) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object obj2;
                UpdateType updateType;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.k;
                if (i == 0) {
                    ResultKt.b(obj);
                    UpdateType updateType2 = UpdateType.f;
                    this.j = updateType2;
                    this.k = 1;
                    Object objM = this.l.M("https://sams.lenovomm.com/ams/api/appinfo4thirdparty?pn=com.motorola.motobuds&cid=3b9aca643b9aca65", "APP", this);
                    if (objM == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj2 = objM;
                    updateType = updateType2;
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    updateType = this.j;
                    ResultKt.b(obj);
                    obj2 = ((Result) obj).f;
                }
                return new Pair(updateType, new Result(obj2));
            }
        }

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/motorola/motobuds/common/UpdateType;", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1$1$2", f = "HomeActivity.kt", l = {263}, m = "invokeSuspend", v = 2)
        final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends UpdateType, ? extends Result<? extends Long>>>, Object> {
            public UpdateType j;
            public int k;
            public final /* synthetic */ HomeActivity l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(HomeActivity homeActivity, Continuation continuation) {
                super(2, continuation);
                this.l = homeActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.l, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object obj2;
                UpdateType updateType;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.k;
                if (i == 0) {
                    ResultKt.b(obj);
                    UpdateType updateType2 = UpdateType.g;
                    this.j = updateType2;
                    this.k = 1;
                    Object objM = this.l.M("https://sams.lenovomm.com/ams/api/appinfo4thirdparty?pn=com.motorola.iotservice&cid=3b9aca643b9aca65", "IOT", this);
                    if (objM == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj2 = objM;
                    updateType = updateType2;
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    updateType = this.j;
                    ResultKt.b(obj);
                    obj2 = ((Result) obj).f;
                }
                return new Pair(updateType, new Result(obj2));
            }
        }

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/motorola/motobuds/common/UpdateType;", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1$1$3", f = "HomeActivity.kt", l = {280}, m = "invokeSuspend", v = 2)
        final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends UpdateType, ? extends Result<? extends Long>>>, Object> {
            public UpdateType j;
            public int k;
            public final /* synthetic */ HomeActivity l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(HomeActivity homeActivity, Continuation continuation) {
                super(2, continuation);
                this.l = homeActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.l, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object obj2;
                UpdateType updateType;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.k;
                if (i == 0) {
                    ResultKt.b(obj);
                    UpdateType updateType2 = UpdateType.h;
                    this.j = updateType2;
                    this.k = 1;
                    Object objM = this.l.M("https://sams.lenovomm.com/ams/api/appinfo4thirdparty?pn=com.motorola.wireless&cid=3b9aca643b9aca65", "MFP", this);
                    if (objM == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj2 = objM;
                    updateType = updateType2;
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    updateType = this.j;
                    ResultKt.b(obj);
                    obj2 = ((Result) obj).f;
                }
                return new Pair(updateType, new Result(obj2));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HomeActivity homeActivity, long j, Continuation continuation) {
            super(2, continuation);
            this.w = homeActivity;
            this.x = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.w, this.x, continuation);
            anonymousClass1.v = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:50:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:58:0x02ae  */
        /* JADX WARN: Code duplicated, block: B:61:0x02b8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0249 -> B:53:0x024d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x02ae -> B:59:0x02b2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0355 -> B:79:0x0358). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 961
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$checkForUpgrade$1(HomeActivity homeActivity, long j, Continuation continuation) {
        super(2, continuation);
        this.k = homeActivity;
        this.l = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeActivity$checkForUpgrade$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivity$checkForUpgrade$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.k, this.l, null);
            this.j = 1;
            if (SupervisorKt.c(anonymousClass1, this) == coroutineSingletons) {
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
