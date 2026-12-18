package androidx.compose.foundation.text.selection;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidSelectionHandles_androidKt {
    public static final void a(final OffsetProvider offsetProvider, final HandleReferencePoint handleReferencePoint, ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        final ComposableLambdaImpl composableLambdaImpl2;
        ComposerImpl composerImplO = composer.o(345017889);
        if ((i & 14) == 0) {
            i2 = (composerImplO.I(offsetProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImplO.I(handleReferencePoint) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && composerImplO.r()) {
            composerImplO.v();
            composableLambdaImpl2 = composableLambdaImpl;
        } else {
            int i3 = i2 << 3;
            composerImplO.e(511388516);
            boolean zI = composerImplO.I(handleReferencePoint) | composerImplO.I(offsetProvider);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new HandlePositionProvider(handleReferencePoint, offsetProvider);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            composableLambdaImpl2 = composableLambdaImpl;
            AndroidPopup_androidKt.a((HandlePositionProvider) objF, null, new PopupProperties(15, false), composableLambdaImpl2, composerImplO, (i3 & 7168) | 384, 2);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$HandlePopup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    AndroidSelectionHandles_androidKt.a(offsetProvider, handleReferencePoint, composableLambdaImpl2, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0091  */
    /* JADX WARN: Code duplicated, block: B:61:0x0095  */
    public static final void b(final OffsetProvider offsetProvider, final boolean z, final ResolvedTextDirection resolvedTextDirection, final boolean z2, final Modifier modifier, Composer composer, final int i) {
        int i2;
        final boolean z3;
        HandleReferencePoint handleReferencePoint;
        ComposerImpl composerImplO = composer.o(-626955031);
        if ((i & 14) == 0) {
            i2 = (composerImplO.I(offsetProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImplO.c(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImplO.I(resolvedTextDirection) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImplO.c(z2) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerImplO.I(modifier) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((46811 & i3) == 9362 && composerImplO.r()) {
            composerImplO.v();
        } else {
            boolean z4 = false;
            ResolvedTextDirection resolvedTextDirection2 = ResolvedTextDirection.g;
            ResolvedTextDirection resolvedTextDirection3 = ResolvedTextDirection.f;
            if (!z) {
                if ((resolvedTextDirection != resolvedTextDirection3 || z2) && (resolvedTextDirection != resolvedTextDirection2 || !z2)) {
                    z3 = true;
                }
                if (z3) {
                    handleReferencePoint = HandleReferencePoint.g;
                } else {
                    handleReferencePoint = HandleReferencePoint.f;
                }
                HandleReferencePoint handleReferencePoint2 = handleReferencePoint;
                final ViewConfiguration viewConfiguration = (ViewConfiguration) composerImplO.w(CompositionLocalsKt.p);
                a(offsetProvider, handleReferencePoint2, ComposableLambdaKt.b(composerImplO, 1868300064, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 11) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            ProvidedValue providedValueB = CompositionLocalsKt.p.b(viewConfiguration);
                            final OffsetProvider offsetProvider2 = offsetProvider;
                            final boolean z5 = z;
                            final Modifier modifier2 = modifier;
                            final boolean z6 = z3;
                            CompositionLocalKt.a(providedValueB, ComposableLambdaKt.b(composer2, -1338858912, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1.1

                                /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1$1$2, reason: invalid class name */
                                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                final class AnonymousClass2 extends Lambda implements Function0<Boolean> {
                                    public final /* synthetic */ OffsetProvider g;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass2(OffsetProvider offsetProvider) {
                                        super(0);
                                        this.g = offsetProvider;
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Boolean.valueOf(OffsetKt.c(this.g.b()));
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    Composer composer3 = (Composer) obj3;
                                    if ((((Number) obj4).intValue() & 11) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        final boolean z7 = z5;
                                        final OffsetProvider offsetProvider3 = offsetProvider2;
                                        final boolean z8 = z6;
                                        AndroidSelectionHandles_androidKt.c(SemanticsModifierKt.b(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.SelectionHandle.1.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj5) {
                                                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj5;
                                                long jB = offsetProvider3.b();
                                                semanticsPropertyReceiver.b(SelectionHandlesKt.a, new SelectionHandleInfo(z7 ? Handle.g : Handle.h, jB, z8 ? SelectionHandleAnchor.f : SelectionHandleAnchor.h, OffsetKt.c(jB)));
                                                return Unit.a;
                                            }
                                        }), new AnonymousClass2(offsetProvider3), z8, composer3, 0);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 56);
                        }
                        return Unit.a;
                    }
                }), composerImplO, (i3 & 14) | 384);
            } else if ((resolvedTextDirection == resolvedTextDirection3 && !z2) || (resolvedTextDirection == resolvedTextDirection2 && z2)) {
                z4 = true;
            }
            z3 = z4;
            if (z3) {
                handleReferencePoint = HandleReferencePoint.g;
            } else {
                handleReferencePoint = HandleReferencePoint.f;
            }
            HandleReferencePoint handleReferencePoint3 = handleReferencePoint;
            final ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImplO.w(CompositionLocalsKt.p);
            a(offsetProvider, handleReferencePoint3, ComposableLambdaKt.b(composerImplO, 1868300064, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 11) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        ProvidedValue providedValueB = CompositionLocalsKt.p.b(viewConfiguration2);
                        final OffsetProvider offsetProvider2 = offsetProvider;
                        final boolean z5 = z;
                        final Modifier modifier2 = modifier;
                        final boolean z6 = z3;
                        CompositionLocalKt.a(providedValueB, ComposableLambdaKt.b(composer2, -1338858912, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1.1

                            /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass2 extends Lambda implements Function0<Boolean> {
                                public final /* synthetic */ OffsetProvider g;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass2(OffsetProvider offsetProvider) {
                                    super(0);
                                    this.g = offsetProvider;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(OffsetKt.c(this.g.b()));
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                Composer composer3 = (Composer) obj3;
                                if ((((Number) obj4).intValue() & 11) == 2 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    final boolean z7 = z5;
                                    final OffsetProvider offsetProvider3 = offsetProvider2;
                                    final boolean z8 = z6;
                                    AndroidSelectionHandles_androidKt.c(SemanticsModifierKt.b(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.SelectionHandle.1.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj5) {
                                            SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj5;
                                            long jB = offsetProvider3.b();
                                            semanticsPropertyReceiver.b(SelectionHandlesKt.a, new SelectionHandleInfo(z7 ? Handle.g : Handle.h, jB, z8 ? SelectionHandleAnchor.f : SelectionHandleAnchor.h, OffsetKt.c(jB)));
                                            return Unit.a;
                                        }
                                    }), new AnonymousClass2(offsetProvider3), z8, composer3, 0);
                                }
                                return Unit.a;
                            }
                        }), composer2, 56);
                    }
                    return Unit.a;
                }
            }), composerImplO, (i3 & 14) | 384);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    AndroidSelectionHandles_androidKt.b(offsetProvider, z, resolvedTextDirection, z2, modifier, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final Modifier modifier, final Function0 function0, final boolean z, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(2111672474);
        if ((((composerImplO.I(modifier) ? 4 : 2) | i | (composerImplO.k(function0) ? 32 : 16) | (composerImplO.c(z) ? 256 : 128)) & 731) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else {
            SemanticsPropertyKey semanticsPropertyKey = SelectionHandlesKt.a;
            SpacerKt.a(composerImplO, ComposedModifierKt.a(SizeKt.l(modifier, 25.0f, 25.0f), InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    Modifier modifier2 = (Modifier) obj;
                    Composer composer2 = (Composer) obj2;
                    ((Number) obj3).intValue();
                    composer2.e(-196777734);
                    final long j = ((TextSelectionColors) composer2.w(TextSelectionColorsKt.a)).a;
                    composer2.e(-433018279);
                    boolean zI = composer2.i(j);
                    final Function0 function1 = function0;
                    boolean zK = zI | composer2.k(function1);
                    final boolean z2 = z;
                    boolean zC = zK | composer2.c(z2);
                    Object objF = composer2.f();
                    if (zC || objF == Composer.Companion.a) {
                        objF = new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj4) {
                                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj4;
                                final ImageBitmap imageBitmapD = AndroidSelectionHandles_androidKt.d(cacheDrawScope, Size.d(cacheDrawScope.f.t()) / 2.0f);
                                final BlendModeColorFilter blendModeColorFilterA = ColorFilter.Companion.a(j, 5);
                                final Function0 function2 = function1;
                                final boolean z3 = z2;
                                return cacheDrawScope.b(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj5) {
                                        ContentDrawScope contentDrawScope = (ContentDrawScope) obj5;
                                        contentDrawScope.v1();
                                        if (((Boolean) ((AndroidSelectionHandles_androidKt$SelectionHandle$1.AnonymousClass1.AnonymousClass2) function2).invoke()).booleanValue()) {
                                            boolean z4 = z3;
                                            ImageBitmap imageBitmap = imageBitmapD;
                                            BlendModeColorFilter blendModeColorFilter = blendModeColorFilterA;
                                            if (z4) {
                                                long jH1 = contentDrawScope.h1();
                                                CanvasDrawScope$drawContext$1 g = contentDrawScope.getG();
                                                long jB = g.b();
                                                g.a().i();
                                                g.a.d(-1.0f, 1.0f, jH1);
                                                DrawScope.j1(contentDrawScope, imageBitmap, blendModeColorFilter);
                                                g.a().r();
                                                g.f(jB);
                                            } else {
                                                DrawScope.j1(contentDrawScope, imageBitmap, blendModeColorFilter);
                                            }
                                        }
                                        return Unit.a;
                                    }
                                });
                            }
                        };
                        composer2.C(objF);
                    }
                    composer2.G();
                    Modifier modifierC = DrawModifierKt.c(modifier2, (Function1) objF);
                    composer2.G();
                    return modifierC;
                }
            }));
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(i, modifier, function0, z) { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandleIcon$1
                public final /* synthetic */ Modifier g;
                public final /* synthetic */ Function0 h;
                public final /* synthetic */ boolean i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.g = modifier;
                    this.h = function0;
                    this.i = z;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1);
                    AndroidSelectionHandles_androidKt.c(this.g, this.h, this.i, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public static final ImageBitmap d(CacheDrawScope cacheDrawScope, float f) {
        int iCeil = ((int) Math.ceil(f)) * 2;
        AndroidImageBitmap androidImageBitmapA = HandleImageCache.a;
        AndroidCanvas androidCanvasA = HandleImageCache.b;
        CanvasDrawScope canvasDrawScope = HandleImageCache.c;
        if (androidImageBitmapA != null) {
            Bitmap bitmap = androidImageBitmapA.a;
            if (androidCanvasA == null || iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                androidImageBitmapA = ImageBitmapKt.a(iCeil, iCeil, 1);
                HandleImageCache.a = androidImageBitmapA;
                androidCanvasA = CanvasKt.a(androidImageBitmapA);
                HandleImageCache.b = androidCanvasA;
            }
        } else {
            androidImageBitmapA = ImageBitmapKt.a(iCeil, iCeil, 1);
            HandleImageCache.a = androidImageBitmapA;
            androidCanvasA = CanvasKt.a(androidImageBitmapA);
            HandleImageCache.b = androidCanvasA;
        }
        AndroidImageBitmap androidImageBitmap = androidImageBitmapA;
        AndroidCanvas androidCanvas = androidCanvasA;
        Bitmap bitmap2 = androidImageBitmap.a;
        if (canvasDrawScope == null) {
            canvasDrawScope = new CanvasDrawScope();
            HandleImageCache.c = canvasDrawScope;
        }
        CanvasDrawScope canvasDrawScope2 = canvasDrawScope;
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope2.f;
        LayoutDirection layoutDirection = cacheDrawScope.f.getLayoutDirection();
        long jA = androidx.compose.ui.geometry.SizeKt.a(bitmap2.getWidth(), bitmap2.getHeight());
        Density density = drawParams.a;
        LayoutDirection layoutDirection2 = drawParams.b;
        Canvas canvas = drawParams.c;
        long j = drawParams.d;
        drawParams.a = cacheDrawScope;
        drawParams.b = layoutDirection;
        drawParams.c = androidCanvas;
        drawParams.d = jA;
        androidCanvas.i();
        DrawScope.H(canvasDrawScope2, Color.b, 0L, canvasDrawScope2.t(), 0.0f, null, 58);
        DrawScope.H(canvasDrawScope2, ColorKt.c(4278190080L), Offset.b, androidx.compose.ui.geometry.SizeKt.a(f, f), 0.0f, null, 120);
        DrawScope.I0(canvasDrawScope2, ColorKt.c(4278190080L), f, OffsetKt.a(f, f), null, 0, 120);
        androidCanvas.r();
        drawParams.a = density;
        drawParams.b = layoutDirection2;
        drawParams.c = canvas;
        drawParams.d = j;
        return androidImageBitmap;
    }
}
