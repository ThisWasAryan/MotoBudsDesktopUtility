package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.HeadersData$headersStarts$1", f = "HttpHeadersMap.kt", l = {264}, m = "invokeSuspend", v = 1)
final class HeadersData$headersStarts$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {
    public Iterator h;
    public int[] i;
    public int j;
    public int k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ HeadersData n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadersData$headersStarts$1(HeadersData headersData, Continuation continuation) {
        super(2, continuation);
        this.n = headersData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HeadersData$headersStarts$1 headersData$headersStarts$1 = new HeadersData$headersStarts$1(this.n, continuation);
        headersData$headersStarts$1.m = obj;
        return headersData$headersStarts$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HeadersData$headersStarts$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0034 -> B:12:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0045 -> B:18:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.m
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r10.l
            io.ktor.http.cio.HeadersData r3 = r10.n
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L24
            if (r2 != r5) goto L1d
            int r2 = r10.k
            int r6 = r10.j
            int[] r7 = r10.i
            java.util.Iterator r8 = r10.h
            kotlin.ResultKt.b(r11)
            r11 = r8
            goto L5e
        L1d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            r10 = 0
            return r10
        L24:
            kotlin.ResultKt.b(r11)
            java.util.ArrayList r11 = r3.a
            java.util.Iterator r11 = r11.iterator()
            r2 = r4
        L2e:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L65
            java.lang.Object r6 = r11.next()
            int[] r6 = (int[]) r6
            r7 = r6
            r6 = r2
            r2 = r4
        L3d:
            int r8 = r7.length
            if (r2 >= r8) goto L63
            int r8 = r3.a(r6)
            r9 = -1
            if (r8 == r9) goto L5e
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r6)
            r10.m = r0
            r10.h = r11
            r10.i = r7
            r10.j = r6
            r10.k = r2
            r10.l = r5
            r0.a(r3, r10)
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            return r1
        L5e:
            int r2 = r2 + 6
            int r6 = r6 + 6
            goto L3d
        L63:
            r2 = r6
            goto L2e
        L65:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HeadersData$headersStarts$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
