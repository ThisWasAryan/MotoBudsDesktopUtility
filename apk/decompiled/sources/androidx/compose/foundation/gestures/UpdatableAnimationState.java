package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UpdatableAnimationState {
    public static final AnimationVector1D f = new AnimationVector1D(0.0f);
    public final VectorizedAnimationSpec a;
    public long b = Long.MIN_VALUE;
    public AnimationVector1D c = f;
    public boolean d;
    public float e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState$Companion;", "", "", "VisibilityThreshold", "F", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public UpdatableAnimationState(AnimationSpec animationSpec) {
        this.a = animationSpec.a(VectorConvertersKt.a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[Catch: all -> 0x00ed, PHI: r0 r1 r2 r4 r13
  0x0082: PHI (r0v9 kotlin.jvm.functions.Function1) = (r0v2 kotlin.jvm.functions.Function1), (r0v10 kotlin.jvm.functions.Function1) binds: [B:30:0x0079, B:38:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r1v12 androidx.compose.foundation.gestures.UpdatableAnimationState) = 
  (r1v8 androidx.compose.foundation.gestures.UpdatableAnimationState)
  (r1v13 androidx.compose.foundation.gestures.UpdatableAnimationState)
 binds: [B:30:0x0079, B:38:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r2v7 kotlin.jvm.functions.Function0) = (r2v3 kotlin.jvm.functions.Function0), (r2v8 kotlin.jvm.functions.Function0) binds: [B:30:0x0079, B:38:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r4v7 float) = (r4v2 float), (r4v8 float) binds: [B:30:0x0079, B:38:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r13v2 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
  (r13v0 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
  (r13v3 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
 binds: [B:30:0x0079, B:38:0x00b3] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x00ed, blocks: (B:37:0x00ae, B:31:0x0082, B:34:0x0090, B:39:0x00b5, B:42:0x00c0), top: B:61:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090 A[Catch: all -> 0x00ed, TryCatch #2 {all -> 0x00ed, blocks: (B:37:0x00ae, B:31:0x0082, B:34:0x0090, B:39:0x00b5, B:42:0x00c0), top: B:61:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 A[Catch: all -> 0x00ed, PHI: r0 r1 r2 r13
  0x00b5: PHI (r0v4 kotlin.jvm.functions.Function1) = (r0v9 kotlin.jvm.functions.Function1), (r0v10 kotlin.jvm.functions.Function1) binds: [B:33:0x008f, B:38:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x00b5: PHI (r1v11 androidx.compose.foundation.gestures.UpdatableAnimationState) = 
  (r1v12 androidx.compose.foundation.gestures.UpdatableAnimationState)
  (r1v13 androidx.compose.foundation.gestures.UpdatableAnimationState)
 binds: [B:33:0x008f, B:38:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x00b5: PHI (r2v5 kotlin.jvm.functions.Function0) = (r2v7 kotlin.jvm.functions.Function0), (r2v8 kotlin.jvm.functions.Function0) binds: [B:33:0x008f, B:38:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x00b5: PHI (r13v1 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
  (r13v2 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
  (r13v3 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
 binds: [B:33:0x008f, B:38:0x00b3] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x00ed, blocks: (B:37:0x00ae, B:31:0x0082, B:34:0x0090, B:39:0x00b5, B:42:0x00c0), top: B:61:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[Catch: all -> 0x00ed, TRY_LEAVE, TryCatch #2 {all -> 0x00ed, blocks: (B:37:0x00ae, B:31:0x0082, B:34:0x0090, B:39:0x00b5, B:42:0x00c0), top: B:61:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae A[EXC_TOP_SPLITTER, PHI: r0 r1 r2 r4 r13
  0x00ae: PHI (r0v10 kotlin.jvm.functions.Function1) = (r0v9 kotlin.jvm.functions.Function1), (r0v17 kotlin.jvm.functions.Function1) binds: [B:35:0x00ab, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00ae: PHI (r1v13 androidx.compose.foundation.gestures.UpdatableAnimationState) = 
  (r1v12 androidx.compose.foundation.gestures.UpdatableAnimationState)
  (r1v17 androidx.compose.foundation.gestures.UpdatableAnimationState)
 binds: [B:35:0x00ab, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00ae: PHI (r2v8 kotlin.jvm.functions.Function0) = (r2v7 kotlin.jvm.functions.Function0), (r2v13 kotlin.jvm.functions.Function0) binds: [B:35:0x00ab, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00ae: PHI (r4v8 float) = (r4v7 float), (r4v10 float) binds: [B:35:0x00ab, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00ae: PHI (r13v3 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
  (r13v2 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
  (r13v6 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
 binds: [B:35:0x00ab, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ab -> B:61:0x00ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(kotlin.jvm.functions.Function1 r17, kotlin.jvm.functions.Function0 r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.UpdatableAnimationState.a(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
