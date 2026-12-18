package defpackage;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.motorola.motobuds.R;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i1 implements Function3 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ i1(MutexImpl mutexImpl, MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner) {
        this.f = 4;
        this.g = mutexImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, final Object obj3) {
        String strA;
        int i = this.f;
        Unit unit = Unit.a;
        Object obj4 = this.g;
        switch (i) {
            case 0:
                MutableState mutableState = (MutableState) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                if ((iIntValue & 17) == 16 && composer.r()) {
                    composer.v();
                } else {
                    composer.e(693286680);
                    MeasurePolicy measurePolicyA = RowKt.a(Arrangement.e, Alignment.Companion.i, composer);
                    composer.e(-1323940314);
                    int p = composer.getP();
                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
                    ComposeUiNode.b.getClass();
                    Function0 function0 = ComposeUiNode.Companion.b;
                    Modifier.Companion companion = Modifier.Companion.f;
                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(companion);
                    if (composer.s() == null) {
                        ComposablesKt.b();
                        throw null;
                    }
                    composer.q();
                    if (composer.getO()) {
                        composer.t(function0);
                    } else {
                        composer.A();
                    }
                    Updater.a(composer, measurePolicyA, ComposeUiNode.Companion.g);
                    Updater.a(composer, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                    Function2 function2 = ComposeUiNode.Companion.j;
                    if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                        e3.t(p, composer, p, function2);
                    }
                    l.w(0, composableLambdaImplC, new SkippableUpdater(composer), composer, 2058660585);
                    IconKt.a(PainterResources_androidKt.a(((Number) mutableState.getF()).intValue() == 2 ? R.drawable.play_icon : R.drawable.pause_icon, composer), null, PaddingKt.j(SizeKt.k(companion, 18.0f), 0.0f, 0.0f, 6.0f, 0.0f, 11), MaterialTheme.a(composer).p, composer, 432);
                    int iIntValue2 = ((Number) mutableState.getF()).intValue();
                    if (iIntValue2 == 0) {
                        composer.e(-225812284);
                        strA = StringResources_androidKt.a(R.string.stop_joining, composer);
                        composer.G();
                    } else if (iIntValue2 == 1) {
                        composer.e(-225808637);
                        strA = StringResources_androidKt.a(R.string.stop_listen, composer);
                        composer.G();
                    } else if (iIntValue2 != 2) {
                        composer.e(1589934239);
                        composer.G();
                        strA = "";
                    } else {
                        composer.e(-225815993);
                        strA = StringResources_androidKt.a(R.string.start_receiving, composer);
                        composer.G();
                    }
                    TextKt.b(strA, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.b(composer).m, composer, 0, 0, 65534);
                    e3.v(composer);
                }
                return unit;
            case 1:
                final BufferedChannel bufferedChannel = (BufferedChannel) obj4;
                final SelectInstance selectInstance = (SelectInstance) obj;
                AtomicLongFieldUpdater atomicLongFieldUpdater = BufferedChannel.i;
                return new Function3() { // from class: v3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object g(Object obj5, Object obj6, Object obj7) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = BufferedChannel.i;
                        Symbol symbol = BufferedChannelKt.l;
                        Object obj8 = obj3;
                        if (obj8 != symbol) {
                            OnUndeliveredElementKt.a(bufferedChannel.g, obj8, selectInstance.getF());
                        }
                        return Unit.a;
                    }
                };
            case 2:
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = CancellableContinuationImpl.k;
                ((Function1) obj4).i((Throwable) obj);
                return unit;
            case 3:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = SemaphoreAndMutexImpl.h;
                ((SemaphoreAndMutexImpl) obj4).c();
                return unit;
            default:
                MutexImpl mutexImpl = (MutexImpl) obj4;
                MutexImpl.m.set(mutexImpl, null);
                mutexImpl.d(null);
                return unit;
        }
    }

    public /* synthetic */ i1(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }
}
