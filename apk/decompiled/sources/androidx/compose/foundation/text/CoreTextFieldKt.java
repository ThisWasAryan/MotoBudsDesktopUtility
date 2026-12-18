package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import defpackage.l;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002¨\u0006\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "writeable", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CoreTextFieldKt {
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v15 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void a(final androidx.compose.ui.text.input.TextFieldValue r53, final kotlin.jvm.functions.Function1 r54, final androidx.compose.ui.Modifier r55, final androidx.compose.ui.text.TextStyle r56, final androidx.compose.ui.text.input.VisualTransformation r57, final kotlin.jvm.functions.Function1 r58, final androidx.compose.foundation.interaction.MutableInteractionSource r59, final androidx.compose.ui.graphics.Brush r60, final boolean r61, final int r62, final int r63, final androidx.compose.ui.text.input.ImeOptions r64, final androidx.compose.foundation.text.KeyboardActions r65, final boolean r66, final boolean r67, final kotlin.jvm.functions.Function3 r68, androidx.compose.runtime.Composer r69, final int r70, final int r71) {
        /*
            Method dump skipped, instruction units count: 1782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.CoreTextFieldKt.a(androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, boolean, int, int, androidx.compose.ui.text.input.ImeOptions, androidx.compose.foundation.text.KeyboardActions, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void b(final Modifier modifier, final TextFieldSelectionManager textFieldSelectionManager, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(-20551815);
        composerImplO.e(733328855);
        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, true, composerImplO);
        composerImplO.e(-1323940314);
        int i2 = composerImplO.P;
        PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
        ComposeUiNode.b.getClass();
        Function0 function0 = ComposeUiNode.Companion.b;
        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifier);
        composerImplO.q();
        if (composerImplO.O) {
            composerImplO.t(function0);
        } else {
            composerImplO.A();
        }
        Updater.a(composerImplO, measurePolicyC, ComposeUiNode.Companion.g);
        Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
        Function2 function2 = ComposeUiNode.Companion.j;
        if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i2))) {
            l.v(i2, composerImplO, i2, function2);
        }
        l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
        composerImplO.e(-1985516685);
        composableLambdaImpl.invoke(composerImplO, 6);
        l.z(composerImplO, false, false, true, false);
        composerImplO.T(false);
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(textFieldSelectionManager, composableLambdaImpl, i) { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextFieldRootBox$2
                public final /* synthetic */ TextFieldSelectionManager h;
                public final /* synthetic */ ComposableLambdaImpl i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(449);
                    CoreTextFieldKt.b(this.g, this.h, this.i, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final TextFieldSelectionManager textFieldSelectionManager, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(-1436003720);
        TextFieldState textFieldState = textFieldSelectionManager.d;
        if (textFieldState != null && ((Boolean) textFieldState.o.getF()).booleanValue()) {
            TextFieldState textFieldState2 = textFieldSelectionManager.d;
            AnnotatedString annotatedString = textFieldState2 != null ? textFieldState2.a.a : null;
            if (annotatedString != null && annotatedString.f.length() > 0) {
                composerImplO.e(1157296644);
                boolean zI = composerImplO.I(textFieldSelectionManager);
                Object objF = composerImplO.f();
                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                if (zI || objF == composer$Companion$Empty$1) {
                    objF = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$cursorDragObserver$1
                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void a(long j) {
                            TextLayoutResultProxy textLayoutResultProxyD;
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            long jA = SelectionHandlesKt.a(textFieldSelectionManager2.h(true));
                            TextFieldState textFieldState3 = textFieldSelectionManager2.d;
                            if (textFieldState3 == null || (textLayoutResultProxyD = textFieldState3.d()) == null) {
                                return;
                            }
                            long jE = textLayoutResultProxyD.e(jA);
                            textFieldSelectionManager2.l = jE;
                            textFieldSelectionManager2.p.setValue(new Offset(jE));
                            textFieldSelectionManager2.n = Offset.b;
                            textFieldSelectionManager2.o.setValue(Handle.f);
                            textFieldSelectionManager2.n(false);
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void b() {
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            textFieldSelectionManager2.o.setValue(null);
                            textFieldSelectionManager2.p.setValue(null);
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void c() {
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            textFieldSelectionManager2.o.setValue(null);
                            textFieldSelectionManager2.p.setValue(null);
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void e(long j) {
                            TextLayoutResultProxy textLayoutResultProxyD;
                            HapticFeedback hapticFeedback;
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            textFieldSelectionManager2.n = Offset.g(textFieldSelectionManager2.n, j);
                            TextFieldState textFieldState3 = textFieldSelectionManager2.d;
                            if (textFieldState3 == null || (textLayoutResultProxyD = textFieldState3.d()) == null) {
                                return;
                            }
                            textFieldSelectionManager2.p.setValue(new Offset(Offset.g(textFieldSelectionManager2.l, textFieldSelectionManager2.n)));
                            OffsetMapping offsetMapping = textFieldSelectionManager2.b;
                            Offset offsetG = textFieldSelectionManager2.g();
                            offsetG.getClass();
                            int iA = offsetMapping.a(textLayoutResultProxyD.b(offsetG.a, true));
                            long jA = TextRangeKt.a(iA, iA);
                            if (TextRange.b(jA, textFieldSelectionManager2.i().b)) {
                                return;
                            }
                            TextFieldState textFieldState4 = textFieldSelectionManager2.d;
                            if ((textFieldState4 == null || ((Boolean) textFieldState4.q.getF()).booleanValue()) && (hapticFeedback = textFieldSelectionManager2.i) != null) {
                                hapticFeedback.a();
                            }
                            textFieldSelectionManager2.c.i(TextFieldSelectionManager.c(textFieldSelectionManager2.i().a, jA));
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void d() {
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void onCancel() {
                        }
                    };
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                TextDragObserver textDragObserver = (TextDragObserver) objF;
                Density density = (Density) composerImplO.w(CompositionLocalsKt.e);
                OffsetMapping offsetMapping = textFieldSelectionManager.b;
                long j = textFieldSelectionManager.i().b;
                int i2 = TextRange.c;
                int iB = offsetMapping.b((int) (j >> 32));
                TextFieldState textFieldState3 = textFieldSelectionManager.d;
                TextLayoutResultProxy textLayoutResultProxyD = textFieldState3 != null ? textFieldState3.d() : null;
                textLayoutResultProxyD.getClass();
                TextLayoutResult textLayoutResult = textLayoutResultProxyD.a;
                Rect rectC = textLayoutResult.c(RangesKt.c(iB, 0, textLayoutResult.a.a.f.length()));
                final long jA = OffsetKt.a((density.G0(TextFieldCursorKt.b) / 2.0f) + rectC.a, rectC.d);
                Modifier modifierA = SuspendingPointerInputFilterKt.a(Modifier.Companion.f, textDragObserver, new CoreTextFieldKt$TextFieldCursorHandle$1(textDragObserver, textFieldSelectionManager, null));
                composerImplO.e(-272875135);
                boolean zI2 = composerImplO.i(jA);
                Object objF2 = composerImplO.f();
                if (zI2 || objF2 == composer$Companion$Empty$1) {
                    objF2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            ((SemanticsPropertyReceiver) obj).b(SelectionHandlesKt.a, new SelectionHandleInfo(Handle.f, jA, SelectionHandleAnchor.g, true));
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                AndroidCursorHandle_androidKt.a(jA, SemanticsModifierKt.b(modifierA, false, (Function1) objF2), composerImplO, 384);
            }
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(i) { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(9);
                    CoreTextFieldKt.c(this.g, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(final TextFieldSelectionManager textFieldSelectionManager, final boolean z, Composer composer, final int i) {
        TextLayoutResultProxy textLayoutResultProxyD;
        ComposerImpl composerImplO = composer.o(626339208);
        if (z) {
            TextFieldState textFieldState = textFieldSelectionManager.d;
            TextLayoutResult textLayoutResult = null;
            if (textFieldState != null && (textLayoutResultProxyD = textFieldState.d()) != null) {
                TextLayoutResult textLayoutResult2 = textLayoutResultProxyD.a;
                TextFieldState textFieldState2 = textFieldSelectionManager.d;
                if (!(textFieldState2 != null ? textFieldState2.p : true)) {
                    textLayoutResult = textLayoutResult2;
                }
            }
            if (textLayoutResult != null) {
                if (!TextRange.c(textFieldSelectionManager.i().b)) {
                    int iB = textFieldSelectionManager.b.b((int) (textFieldSelectionManager.i().b >> 32));
                    int iB2 = textFieldSelectionManager.b.b((int) (textFieldSelectionManager.i().b & 4294967295L));
                    ResolvedTextDirection resolvedTextDirectionA = textLayoutResult.a(iB);
                    ResolvedTextDirection resolvedTextDirectionA2 = textLayoutResult.a(Math.max(iB2 - 1, 0));
                    composerImplO.e(-498386751);
                    TextFieldState textFieldState3 = textFieldSelectionManager.d;
                    if (textFieldState3 != null && ((Boolean) textFieldState3.m.getF()).booleanValue()) {
                        TextFieldSelectionManagerKt.a(true, resolvedTextDirectionA, textFieldSelectionManager, composerImplO, 518);
                    }
                    composerImplO.T(false);
                    TextFieldState textFieldState4 = textFieldSelectionManager.d;
                    if (textFieldState4 != null && ((Boolean) textFieldState4.n.getF()).booleanValue()) {
                        TextFieldSelectionManagerKt.a(false, resolvedTextDirectionA2, textFieldSelectionManager, composerImplO, 518);
                    }
                }
                TextFieldState textFieldState5 = textFieldSelectionManager.d;
                if (textFieldState5 != null) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = textFieldState5.l;
                    if (!Intrinsics.a(textFieldSelectionManager.r.a.f, textFieldSelectionManager.i().a.f)) {
                        parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                    }
                    if (textFieldState5.b()) {
                        if (((Boolean) parcelableSnapshotMutableState.getF()).booleanValue()) {
                            textFieldSelectionManager.m();
                        } else {
                            textFieldSelectionManager.j();
                        }
                    }
                }
            }
        } else {
            textFieldSelectionManager.j();
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$SelectionToolbarAndHandles$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    CoreTextFieldKt.d(textFieldSelectionManager, z, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void e(TextFieldState textFieldState) {
        TextInputSession textInputSession = textFieldState.e;
        if (textInputSession != null) {
            EditProcessor editProcessor = textFieldState.d;
            ((TextFieldState$onValueChange$1) textFieldState.t).i(TextFieldValue.a(editProcessor.a, null, 0L, 3));
            TextInputService textInputService = textInputSession.a;
            AtomicReference atomicReference = textInputService.b;
            while (!atomicReference.compareAndSet(textInputSession, null)) {
                if (atomicReference.get() != textInputSession) {
                }
            }
            textInputService.a.f();
        }
        textFieldState.e = null;
    }

    public static final void f(TextFieldState textFieldState, TextFieldValue textFieldValue, OffsetMapping offsetMapping) {
        Snapshot snapshotA = Snapshot.Companion.a();
        try {
            Snapshot snapshotJ = snapshotA.j();
            try {
                TextLayoutResultProxy textLayoutResultProxyD = textFieldState.d();
                if (textLayoutResultProxyD == null) {
                    Snapshot.p(snapshotJ);
                    snapshotA.c();
                    return;
                }
                TextInputSession textInputSession = textFieldState.e;
                if (textInputSession == null) {
                    Snapshot.p(snapshotJ);
                    snapshotA.c();
                    return;
                }
                LayoutCoordinates layoutCoordinatesC = textFieldState.c();
                if (layoutCoordinatesC == null) {
                    Snapshot.p(snapshotJ);
                    snapshotA.c();
                } else {
                    TextFieldDelegate.Companion.a(textFieldValue, textFieldState.a, textLayoutResultProxyD.a, layoutCoordinatesC, textInputSession, textFieldState.b(), offsetMapping);
                    Snapshot.p(snapshotJ);
                    snapshotA.c();
                }
            } catch (Throwable th) {
                Snapshot.p(snapshotJ);
                throw th;
            }
        } catch (Throwable th2) {
            snapshotA.c();
            throw th2;
        }
    }
}
