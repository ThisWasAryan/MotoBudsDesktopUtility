package androidx.databinding;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/databinding/ViewDataBindingKtx;", "", "StateFlowListener", "databindingKtx"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class ViewDataBindingKtx {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"Landroidx/databinding/ViewDataBindingKtx$StateFlowListener;", "Landroidx/databinding/ObservableReference;", "Lkotlinx/coroutines/flow/Flow;", "", "databindingKtx"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class StateFlowListener implements ObservableReference<Flow<? extends Object>> {
        public WeakReference f;
        public Job g;

        @Override // androidx.databinding.ObservableReference
        public final void b(LifecycleOwner lifecycleOwner) {
            WeakReference weakReference = this.f;
            if ((weakReference != null ? (LifecycleOwner) weakReference.get() : null) == lifecycleOwner) {
                return;
            }
            Job job = this.g;
            if (job != null) {
                job.i(null);
            }
            if (lifecycleOwner == null) {
                this.f = null;
            } else {
                this.f = new WeakReference(lifecycleOwner);
                throw null;
            }
        }

        @Override // androidx.databinding.ObservableReference
        public final void c(Object obj) {
            Job job = this.g;
            if (job != null) {
                job.i(null);
            }
            this.g = null;
        }

        @Override // androidx.databinding.ObservableReference
        public final void d(Object obj) {
            LifecycleOwner lifecycleOwner;
            Flow flow = (Flow) obj;
            WeakReference weakReference = this.f;
            if (weakReference == null || (lifecycleOwner = (LifecycleOwner) weakReference.get()) == null || flow == null) {
                return;
            }
            Job job = this.g;
            if (job != null) {
                job.i(null);
            }
            this.g = BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwner), null, null, new ViewDataBindingKtx$StateFlowListener$startCollection$1(lifecycleOwner, flow, this, null), 3);
        }
    }
}
