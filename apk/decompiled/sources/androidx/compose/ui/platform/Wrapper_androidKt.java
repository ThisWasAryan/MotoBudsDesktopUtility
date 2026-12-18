package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.node.UiApplier;
import com.motorola.motobuds.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class Wrapper_androidKt {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    public static final Composition a(AbstractComposeView abstractComposeView, CompositionContext compositionContext, ComposableLambdaImpl composableLambdaImpl) {
        AndroidComposeView androidComposeView;
        CompositionImpl compositionImpl;
        WrappedComposition wrappedComposition;
        if (GlobalSnapshotManager.a.compareAndSet(false, true)) {
            final BufferedChannel bufferedChannelA = ChannelKt.a(1, 6, null);
            BuildersKt.c(CoroutineScopeKt.a((CoroutineContext) AndroidUiDispatcher.r.getValue()), null, null, new GlobalSnapshotManager$ensureStarted$1(bufferedChannelA, null), 3);
            Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    boolean zCompareAndSet = GlobalSnapshotManager.b.compareAndSet(false, true);
                    Unit unit = Unit.a;
                    if (zCompareAndSet) {
                        bufferedChannelA.t(unit);
                    }
                    return unit;
                }
            };
            synchronized (SnapshotKt.c) {
                SnapshotKt.i = CollectionsKt.O(function1, SnapshotKt.i);
            }
            SnapshotKt.a();
        }
        if (abstractComposeView.getChildCount() > 0) {
            View childAt = abstractComposeView.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
            if (androidComposeView == null) {
                androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), compositionContext.getU());
                abstractComposeView.addView(androidComposeView.getView(), a);
            }
            Function1 function2 = InspectableValueKt.a;
            compositionImpl = new CompositionImpl(compositionContext, new UiApplier(androidComposeView.getRoot()));
            Object tag = androidComposeView.getView().getTag(R.id.wrapped_composition_tag);
            wrappedComposition = tag instanceof WrappedComposition ? (WrappedComposition) tag : null;
            if (wrappedComposition == null) {
                wrappedComposition = new WrappedComposition(androidComposeView, compositionImpl);
                androidComposeView.getView().setTag(R.id.wrapped_composition_tag, wrappedComposition);
            }
            wrappedComposition.m(composableLambdaImpl);
            return wrappedComposition;
        }
        abstractComposeView.removeAllViews();
        androidComposeView = null;
        if (androidComposeView == null) {
            androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), compositionContext.getU());
            abstractComposeView.addView(androidComposeView.getView(), a);
        }
        Function1 function3 = InspectableValueKt.a;
        compositionImpl = new CompositionImpl(compositionContext, new UiApplier(androidComposeView.getRoot()));
        Object tag2 = androidComposeView.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof WrappedComposition) {
        }
        if (wrappedComposition == null) {
            wrappedComposition = new WrappedComposition(androidComposeView, compositionImpl);
            androidComposeView.getView().setTag(R.id.wrapped_composition_tag, wrappedComposition);
        }
        wrappedComposition.m(composableLambdaImpl);
        return wrappedComposition;
    }
}
