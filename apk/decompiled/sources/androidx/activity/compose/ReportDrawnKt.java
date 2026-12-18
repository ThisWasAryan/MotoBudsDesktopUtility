package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.FullyDrawnReporter;
import androidx.activity.FullyDrawnReporterOwner;
import androidx.activity.ViewTreeFullyDrawnReporterOwner;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ReportDrawnKt {
    public static final void a(final int i, Composer composer) {
        final FullyDrawnReporter fullyDrawnReporterE;
        ComposerImpl composerImplO = composer.o(-2047119994);
        if ((i & 3) == 2 && composerImplO.r()) {
            composerImplO.v();
        } else {
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = LocalFullyDrawnReporterOwner.a;
            composerImplO.e(540186968);
            FullyDrawnReporterOwner fullyDrawnReporterOwnerA = (FullyDrawnReporterOwner) composerImplO.w(LocalFullyDrawnReporterOwner.a);
            composerImplO.e(1606493384);
            if (fullyDrawnReporterOwnerA == null) {
                fullyDrawnReporterOwnerA = ViewTreeFullyDrawnReporterOwner.a((View) composerImplO.w(AndroidCompositionLocals_androidKt.f));
            }
            composerImplO.G();
            if (fullyDrawnReporterOwnerA == null) {
                Object baseContext = (Context) composerImplO.w(AndroidCompositionLocals_androidKt.b);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    } else if (baseContext instanceof FullyDrawnReporterOwner) {
                        break;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                fullyDrawnReporterOwnerA = (FullyDrawnReporterOwner) baseContext;
            }
            composerImplO.G();
            if (fullyDrawnReporterOwnerA == null || (fullyDrawnReporterE = fullyDrawnReporterOwnerA.e()) == null) {
                RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(i) { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1
                        public final /* synthetic */ Function0 g = ReportDrawnKt$ReportDrawn$1.g;

                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            ReportDrawnKt.a(7, (Composer) obj);
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            composerImplO.e(-537074000);
            boolean zI = composerImplO.I(fullyDrawnReporterE);
            ReportDrawnKt$ReportDrawn$1 reportDrawnKt$ReportDrawn$1 = ReportDrawnKt$ReportDrawn$1.g;
            boolean zI2 = zI | composerImplO.I(reportDrawnKt$ReportDrawn$1);
            Object objF = composerImplO.f();
            if (zI2 || objF == Composer.Companion.a) {
                objF = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$1
                    public final /* synthetic */ Function0 h = ReportDrawnKt$ReportDrawn$1.g;

                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        boolean z;
                        FullyDrawnReporter fullyDrawnReporter = fullyDrawnReporterE;
                        synchronized (fullyDrawnReporter.c) {
                            z = fullyDrawnReporter.f;
                        }
                        if (z) {
                            return new ReportDrawnKt$ReportDrawnWhen$1$1$invoke$$inlined$onDispose$1();
                        }
                        final ReportDrawnComposition reportDrawnComposition = new ReportDrawnComposition(fullyDrawnReporter);
                        return new DisposableEffectResult() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$1$invoke$$inlined$onDispose$2
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void b() {
                                boolean z2;
                                ReportDrawnComposition reportDrawnComposition2 = reportDrawnComposition;
                                reportDrawnComposition2.h.c(ReportDrawnKt$ReportDrawn$1.g);
                                FullyDrawnReporter fullyDrawnReporter2 = reportDrawnComposition2.f;
                                synchronized (fullyDrawnReporter2.c) {
                                    z2 = fullyDrawnReporter2.f;
                                }
                                if (!z2) {
                                    fullyDrawnReporter2.b();
                                }
                                SnapshotStateObserver snapshotStateObserver = reportDrawnComposition2.h;
                                snapshotStateObserver.b();
                                f fVar = snapshotStateObserver.g;
                                if (fVar != null) {
                                    fVar.b();
                                }
                            }
                        };
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            EffectsKt.a(fullyDrawnReporterE, reportDrawnKt$ReportDrawn$1, (Function1) objF, composerImplO);
        }
        RecomposeScopeImpl recomposeScopeImplV2 = composerImplO.V();
        if (recomposeScopeImplV2 != null) {
            recomposeScopeImplV2.d = new Function2<Composer, Integer, Unit>(i) { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$2
                public final /* synthetic */ Function0 g = ReportDrawnKt$ReportDrawn$1.g;

                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ReportDrawnKt.a(7, (Composer) obj);
                    return Unit.a;
                }
            };
        }
    }
}
