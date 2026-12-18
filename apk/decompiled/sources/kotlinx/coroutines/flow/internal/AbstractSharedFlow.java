package kotlinx.coroutines.flow.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "S", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class AbstractSharedFlow<S extends AbstractSharedFlowSlot<?>> {
    public AbstractSharedFlowSlot[] f;
    public int g;
    public int h;
    public SubscriptionCountStateFlow i;

    public final AbstractSharedFlowSlot g() {
        AbstractSharedFlowSlot abstractSharedFlowSlotH;
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        synchronized (this) {
            try {
                AbstractSharedFlowSlot[] abstractSharedFlowSlotArrI = this.f;
                if (abstractSharedFlowSlotArrI == null) {
                    abstractSharedFlowSlotArrI = i();
                    this.f = abstractSharedFlowSlotArrI;
                } else if (this.g >= abstractSharedFlowSlotArrI.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractSharedFlowSlotArrI, abstractSharedFlowSlotArrI.length * 2);
                    this.f = (AbstractSharedFlowSlot[]) objArrCopyOf;
                    abstractSharedFlowSlotArrI = (AbstractSharedFlowSlot[]) objArrCopyOf;
                }
                int i = this.h;
                do {
                    abstractSharedFlowSlotH = abstractSharedFlowSlotArrI[i];
                    if (abstractSharedFlowSlotH == null) {
                        abstractSharedFlowSlotH = h();
                        abstractSharedFlowSlotArrI[i] = abstractSharedFlowSlotH;
                    }
                    i++;
                    if (i >= abstractSharedFlowSlotArrI.length) {
                        i = 0;
                    }
                } while (!abstractSharedFlowSlotH.a(this));
                this.h = i;
                this.g++;
                subscriptionCountStateFlow = this.i;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (subscriptionCountStateFlow != null) {
            subscriptionCountStateFlow.z(1);
        }
        return abstractSharedFlowSlotH;
    }

    public abstract AbstractSharedFlowSlot h();

    public abstract AbstractSharedFlowSlot[] i();

    public final void j(AbstractSharedFlowSlot abstractSharedFlowSlot) {
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        int i;
        Continuation[] continuationArrB;
        synchronized (this) {
            try {
                int i2 = this.g - 1;
                this.g = i2;
                subscriptionCountStateFlow = this.i;
                if (i2 == 0) {
                    this.h = 0;
                }
                abstractSharedFlowSlot.getClass();
                continuationArrB = abstractSharedFlowSlot.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                continuation.resumeWith(Unit.a);
            }
        }
        if (subscriptionCountStateFlow != null) {
            subscriptionCountStateFlow.z(-1);
        }
    }

    public final StateFlow k() {
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        synchronized (this) {
            subscriptionCountStateFlow = this.i;
            if (subscriptionCountStateFlow == null) {
                int i = this.g;
                subscriptionCountStateFlow = new SubscriptionCountStateFlow(1, Integer.MAX_VALUE, BufferOverflow.g);
                subscriptionCountStateFlow.f(Integer.valueOf(i));
                this.i = subscriptionCountStateFlow;
            }
        }
        return subscriptionCountStateFlow;
    }
}
