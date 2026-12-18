package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.BudsEntity;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.metrics.MetricsManager$checkAndFlush$1", f = "MetricsManager.kt", l = {409, 414, 420, 426, 431, 435, 439, 450, 453, 454, 463, 469, 593, 488, 493, 501, 517, 606, 522, 526, 527}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class MetricsManager$checkAndFlush$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int A;
    public final /* synthetic */ MetricsManager B;
    public final /* synthetic */ Object C;
    public long j;
    public long k;
    public long l;
    public List m;
    public List n;
    public List o;
    public Map p;
    public Object q;
    public Object r;
    public Object s;
    public Iterator t;
    public Object u;
    public BudsEntity v;
    public int w;
    public int x;
    public int y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsManager$checkAndFlush$1(MetricsManager metricsManager, Object obj, Continuation continuation) {
        super(2, continuation);
        this.B = metricsManager;
        this.C = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MetricsManager$checkAndFlush$1(this.B, this.C, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MetricsManager$checkAndFlush$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x073b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0750  */
    /* JADX WARN: Code duplicated, block: B:108:0x0760  */
    /* JADX WARN: Code duplicated, block: B:110:0x076d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0781  */
    /* JADX WARN: Code duplicated, block: B:114:0x0785  */
    /* JADX WARN: Code duplicated, block: B:117:0x0796  */
    /* JADX WARN: Code duplicated, block: B:120:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:375:0x0f60  */
    /* JADX WARN: Code duplicated, block: B:422:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0540  */
    /* JADX WARN: Code duplicated, block: B:56:0x0548  */
    /* JADX WARN: Code duplicated, block: B:59:0x055a A[PHI: r0 r5 r15 r19
  0x055a: PHI (r0v12 java.lang.Object) = (r0v9 java.lang.Object), (r0v25 java.lang.Object) binds: [B:57:0x0557, B:47:0x0506] A[DONT_GENERATE, DONT_INLINE]
  0x055a: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:57:0x0557, B:47:0x0506] A[DONT_GENERATE, DONT_INLINE]
  0x055a: PHI (r15v4 java.lang.String) = (r10v0 java.lang.String), (r15v5 java.lang.String) binds: [B:57:0x0557, B:47:0x0506] A[DONT_GENERATE, DONT_INLINE]
  0x055a: PHI (r19v3 kotlin.Unit) = (r12v0 kotlin.Unit), (r19v4 kotlin.Unit) binds: [B:57:0x0557, B:47:0x0506] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x056c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0583  */
    /* JADX WARN: Code duplicated, block: B:66:0x058b  */
    /* JADX WARN: Code duplicated, block: B:69:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:76:0x060a  */
    /* JADX WARN: Code duplicated, block: B:79:0x065c  */
    /* JADX WARN: Code duplicated, block: B:83:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:86:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0702  */
    /* JADX WARN: Code duplicated, block: B:90:0x0711  */
    /* JADX WARN: Code duplicated, block: B:91:0x0717  */
    /* JADX WARN: Code duplicated, block: B:94:0x071d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0732  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:201:0x0a6a -> B:206:0x0aca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:205:0x0ac4 -> B:206:0x0aca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:338:0x0e4f -> B:340:0x0e53). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x06d4 -> B:84:0x06e3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r40) {
        /*
            Method dump skipped, instruction units count: 4014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.buds.core.metrics.MetricsManager$checkAndFlush$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
