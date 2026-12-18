package com.motorola.metrics.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequenceScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.metrics.common.MetricUploadUtilsKt$chunkByByteLimit$1", f = "MetricUploadUtils.kt", l = {59, 60, 65, 78}, m = "invokeSuspend", v = 2)
final class MetricUploadUtilsKt$chunkByByteLimit$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super List<Object>>, Continuation<? super Unit>, Object> {
    public List h;
    public Ref.LongRef i;
    public Iterator j;
    public Object k;
    public long l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ List o;
    public final /* synthetic */ Function1 p;
    public final /* synthetic */ long q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricUploadUtilsKt$chunkByByteLimit$1(List list, Function1 function1, long j, Continuation continuation) {
        super(2, continuation);
        this.o = list;
        this.p = function1;
        this.q = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MetricUploadUtilsKt$chunkByByteLimit$1 metricUploadUtilsKt$chunkByByteLimit$1 = new MetricUploadUtilsKt$chunkByByteLimit$1(this.o, this.p, this.q, continuation);
        metricUploadUtilsKt$chunkByByteLimit$1.n = obj;
        return metricUploadUtilsKt$chunkByByteLimit$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MetricUploadUtilsKt$chunkByByteLimit$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List arrayList;
        Ref.LongRef longRef;
        Iterator it;
        List list;
        Ref.LongRef longRef2;
        Iterator it2;
        Object obj2;
        long j;
        SequenceScope sequenceScope = (SequenceScope) this.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.m;
        int i2 = 2;
        int i3 = 1;
        if (i != 0) {
            if (i == 1) {
                j = this.l;
                obj2 = this.k;
                it2 = this.j;
                longRef2 = this.i;
                list = this.h;
                ResultKt.b(obj);
            } else {
                if (i != 2) {
                    if (i == 3) {
                        long j2 = this.l;
                        Object obj3 = this.k;
                        it = this.j;
                        longRef = this.i;
                        arrayList = this.h;
                        ResultKt.b(obj);
                        arrayList.add(obj3);
                        longRef.f = j2;
                    } else {
                        if (i != 4) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.b(obj);
                    }
                    return Unit.a;
                }
                it = this.j;
                longRef = this.i;
                arrayList = this.h;
                ResultKt.b(obj);
            }
            List listG = CollectionsKt.G(obj2);
            this.n = sequenceScope;
            this.h = list;
            this.i = longRef2;
            this.j = it2;
            this.k = null;
            this.l = j;
            this.m = i2;
            sequenceScope.a(listG, this);
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f;
            return coroutineSingletons;
        }
        ResultKt.b(obj);
        arrayList = new ArrayList();
        longRef = new Ref.LongRef();
        it = this.o.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            long jIntValue = ((Number) this.p.i(next)).intValue();
            long j3 = this.q;
            if (jIntValue > j3) {
                if (!arrayList.isEmpty()) {
                    List listK0 = CollectionsKt.k0(arrayList);
                    arrayList.clear();
                    longRef.f = 0L;
                    this.n = sequenceScope;
                    this.h = arrayList;
                    this.i = longRef;
                    this.j = it;
                    this.k = next;
                    this.l = jIntValue;
                    this.m = i3;
                    sequenceScope.a(listK0, this);
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.f;
                    return coroutineSingletons;
                }
                obj2 = next;
                it2 = it;
                longRef2 = longRef;
                list = arrayList;
                j = jIntValue;
                List listG2 = CollectionsKt.G(obj2);
                this.n = sequenceScope;
                this.h = list;
                this.i = longRef2;
                this.j = it2;
                this.k = null;
                this.l = j;
                this.m = i2;
                sequenceScope.a(listG2, this);
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.f;
                return coroutineSingletons;
            }
            if (longRef.f + jIntValue > j3) {
                List listK1 = CollectionsKt.k0(arrayList);
                arrayList.clear();
                longRef.f = 0L;
                this.n = sequenceScope;
                this.h = arrayList;
                this.i = longRef;
                this.j = it;
                this.k = next;
                this.l = jIntValue;
                this.m = 3;
                sequenceScope.a(listK1, this);
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.f;
                return coroutineSingletons;
            }
            arrayList.add(next);
            longRef.f += jIntValue;
            i2 = 2;
            i3 = 1;
        }
        if (!arrayList.isEmpty()) {
            List listK2 = CollectionsKt.k0(arrayList);
            arrayList.clear();
            longRef.f = 0L;
            this.n = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
            this.m = 4;
            sequenceScope.a(listK2, this);
            CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.f;
            return coroutineSingletons;
        }
        return Unit.a;
    }
}
