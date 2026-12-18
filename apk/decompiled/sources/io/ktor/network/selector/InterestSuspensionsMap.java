package io.ktor.network.selector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\tR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0005R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0005R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lio/ktor/network/selector/InterestSuspensionsMap;", "", "Lkotlinx/coroutines/CancellableContinuation;", "", "readHandlerReference", "Lkotlinx/coroutines/CancellableContinuation;", "writeHandlerReference", "connectHandlerReference", "acceptHandlerReference", "Companion", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class InterestSuspensionsMap {
    public static final AtomicReferenceFieldUpdater[] a;

    @Nullable
    private volatile CancellableContinuation<? super Unit> acceptHandlerReference;

    @Nullable
    private volatile CancellableContinuation<? super Unit> connectHandlerReference;

    @Nullable
    private volatile CancellableContinuation<? super Unit> readHandlerReference;

    @Nullable
    private volatile CancellableContinuation<? super Unit> writeHandlerReference;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/network/selector/InterestSuspensionsMap$Companion;", "", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[SelectInterest.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                SelectInterest.Companion companion = SelectInterest.g;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                SelectInterest.Companion companion2 = SelectInterest.g;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                SelectInterest.Companion companion3 = SelectInterest.g;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        CallableReference callableReference;
        SelectInterest.g.getClass();
        SelectInterest[] selectInterestArr = SelectInterest.h;
        ArrayList arrayList = new ArrayList(selectInterestArr.length);
        for (SelectInterest selectInterest : selectInterestArr) {
            int iOrdinal = selectInterest.ordinal();
            if (iOrdinal == 0) {
                callableReference = InterestSuspensionsMap$Companion$updaters$1$property$1.n;
            } else if (iOrdinal == 1) {
                callableReference = InterestSuspensionsMap$Companion$updaters$1$property$2.n;
            } else if (iOrdinal == 2) {
                callableReference = InterestSuspensionsMap$Companion$updaters$1$property$3.n;
            } else {
                if (iOrdinal != 3) {
                    y5.d();
                    return;
                }
                callableReference = InterestSuspensionsMap$Companion$updaters$1$property$4.n;
            }
            arrayList.add(AtomicReferenceFieldUpdater.newUpdater(InterestSuspensionsMap.class, CancellableContinuation.class, callableReference.i));
        }
        a = (AtomicReferenceFieldUpdater[]) arrayList.toArray(new AtomicReferenceFieldUpdater[0]);
    }

    public final String toString() {
        return "R " + this.readHandlerReference + " W " + this.writeHandlerReference + " C " + this.connectHandlerReference + " A " + this.acceptHandlerReference;
    }
}
