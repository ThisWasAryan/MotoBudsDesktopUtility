package androidx.compose.material3;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutIdParentData;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.EmojiSupportMatch;
import androidx.compose.ui.text.ParagraphStyle;
import androidx.compose.ui.text.ParagraphStyleKt;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.SpanStyleKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextDrawStyleKt;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import defpackage.e3;
import defpackage.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldImplKt {
    public static final long a = ConstraintsKt.a(0, 0, 0, 0);
    public static final float b = 16.0f;
    public static final float c = 12.0f;
    public static final float d = 4.0f;
    public static final float e = 2.0f;
    public static final float f = 24.0f;
    public static final float g = 16.0f;
    public static final float h = 16.0f;
    public static final Modifier i = SizeKt.a(Modifier.Companion.f, 48.0f, 48.0f);

    public static final void a(final TextFieldType textFieldType, final String str, final Function2 function2, final VisualTransformation visualTransformation, final Function2 function3, final Function2 function4, final Function2 function5, final Function2 function6, final Function2 function7, final Function2 function8, final Function2 function9, final boolean z, final boolean z2, final boolean z3, final InteractionSource interactionSource, final PaddingValues paddingValues, final TextFieldColors textFieldColors, final Function2 function10, Composer composer, final int i2, final int i3) {
        TextFieldType textFieldType2;
        int i4;
        Function2 function11;
        int i5;
        InputPhase inputPhase;
        long j;
        ComposerImpl composerImpl;
        ComposerImpl composerImplO = composer.o(-947035500);
        if ((i2 & 6) == 0) {
            textFieldType2 = textFieldType;
            i4 = (composerImplO.I(textFieldType2) ? 4 : 2) | i2;
        } else {
            textFieldType2 = textFieldType;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImplO.I(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function11 = function2;
            i4 |= composerImplO.k(function11) ? 256 : 128;
        } else {
            function11 = function2;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerImplO.I(visualTransformation) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerImplO.k(function3) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= composerImplO.k(function4) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= composerImplO.k(function5) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= composerImplO.k(function6) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= composerImplO.k(function7) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= composerImplO.k(function8) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (composerImplO.k(function9) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerImplO.c(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerImplO.c(z2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerImplO.c(z3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= composerImplO.I(interactionSource) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= composerImplO.I(paddingValues) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= composerImplO.I(textFieldColors) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= composerImplO.k(function10) ? 8388608 : 4194304;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 4793491) == 4793490 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            composerImplO.e(-646389284);
            boolean z4 = ((i4 & 112) == 32) | ((i4 & 7168) == 2048);
            Object objF = composerImplO.f();
            if (z4 || objF == Composer.Companion.a) {
                objF = visualTransformation.f(new AnnotatedString(6, str, null));
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            final String str2 = ((TransformedText) objF).a.f;
            if (((Boolean) FocusInteractionKt.a(interactionSource, composerImplO, (i5 >> 12) & 14).getF()).booleanValue()) {
                inputPhase = InputPhase.f;
            } else {
                inputPhase = str2.length() == 0 ? InputPhase.g : InputPhase.h;
            }
            TextFieldImplKt$CommonDecorationBox$labelColor$1 textFieldImplKt$CommonDecorationBox$labelColor$1 = new TextFieldImplKt$CommonDecorationBox$labelColor$1(interactionSource, textFieldColors, z2, z3);
            Typography typographyB = MaterialTheme.b(composerImplO);
            final TextStyle textStyle = typographyB.j;
            final TextStyle textStyle2 = typographyB.l;
            long jB = textStyle.b();
            long j2 = Color.g;
            final boolean z5 = (Color.c(jB, j2) && !Color.c(textStyle2.b(), j2)) || (!Color.c(textStyle.b(), j2) && Color.c(textStyle2.b(), j2));
            composerImplO.e(-646388325);
            long jB2 = MaterialTheme.b(composerImplO).l.b();
            composerImplO.e(-646388264);
            if (z5) {
                j = jB2 != j2 ? jB2 : ((Color) textFieldImplKt$CommonDecorationBox$labelColor$1.g(inputPhase, composerImplO, 0)).a;
            } else {
                j = jB2;
            }
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(-646388132);
            long jB3 = MaterialTheme.b(composerImplO).j.b();
            composerImplO.e(-646388071);
            long j3 = (z5 && jB3 == j2) ? ((Color) textFieldImplKt$CommonDecorationBox$labelColor$1.g(inputPhase, composerImplO, 0)).a : jB3;
            composerImplO.T(false);
            composerImplO.T(false);
            InputPhase inputPhase2 = inputPhase;
            composerImpl = composerImplO;
            final TextFieldType textFieldType3 = textFieldType2;
            final Function2 function12 = function11;
            TextFieldTransitionScope.a.a(inputPhase2, j, j3, textFieldImplKt$CommonDecorationBox$labelColor$1, function3 != null, ComposableLambdaKt.b(composerImpl, 1290853831, new Function7<Float, Color, Color, Float, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3

                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                public /* synthetic */ class WhenMappings {
                    static {
                        int[] iArr = new int[TextFieldType.values().length];
                        try {
                            iArr[0] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[1] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(7);
                }

                @Override // kotlin.jvm.functions.Function7
                public final Object e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Serializable serializable) {
                    int i6;
                    ComposableLambdaImpl composableLambdaImplB;
                    float f2;
                    ComposableLambdaImpl composableLambdaImplB2;
                    ComposableLambdaImpl composableLambdaImplB3;
                    ComposableLambdaImpl composableLambdaImplB4;
                    final float fFloatValue = ((Number) obj).floatValue();
                    final long j4 = ((Color) obj2).a;
                    final long j5 = ((Color) obj3).a;
                    final float fFloatValue2 = ((Number) obj4).floatValue();
                    final float fFloatValue3 = ((Number) obj5).floatValue();
                    Composer composer2 = (Composer) obj6;
                    int iIntValue = ((Number) serializable).intValue();
                    if ((iIntValue & 6) == 0) {
                        i6 = (composer2.g(fFloatValue) ? 4 : 2) | iIntValue;
                    } else {
                        i6 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i6 |= composer2.i(j4) ? 32 : 16;
                    }
                    if ((iIntValue & 384) == 0) {
                        i6 |= composer2.i(j5) ? 256 : 128;
                    }
                    if ((iIntValue & 3072) == 0) {
                        i6 |= composer2.g(fFloatValue2) ? 2048 : 1024;
                    }
                    if ((iIntValue & 24576) == 0) {
                        i6 |= composer2.g(fFloatValue3) ? 16384 : 8192;
                    }
                    int i7 = i6;
                    if ((74899 & i7) == 74898 && composer2.r()) {
                        composer2.v();
                    } else {
                        final Function2 function13 = function3;
                        if (function13 != null) {
                            final boolean z6 = z5;
                            composableLambdaImplB = ComposableLambdaKt.b(composer2, -382297919, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj7, Object obj8) {
                                    PlatformSpanStyle platformSpanStyle;
                                    PlatformParagraphStyle platformParagraphStyle;
                                    Composer composer3 = (Composer) obj7;
                                    if ((((Number) obj8).intValue() & 3) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        TextStyle textStyle3 = MaterialTheme.b(composer3).j;
                                        TextStyle textStyle4 = MaterialTheme.b(composer3).l;
                                        SpanStyle spanStyle = textStyle3.a;
                                        SpanStyle spanStyle2 = textStyle4.a;
                                        int i8 = SpanStyleKt.e;
                                        TextForegroundStyle textForegroundStyle = spanStyle.a;
                                        TextForegroundStyle textForegroundStyle2 = spanStyle2.a;
                                        float f3 = fFloatValue;
                                        TextForegroundStyle textForegroundStyleA = TextDrawStyleKt.a(textForegroundStyle, textForegroundStyle2, f3);
                                        FontFamily fontFamily = (FontFamily) SpanStyleKt.b(f3, spanStyle.fontFamily, spanStyle2.fontFamily);
                                        long jC = SpanStyleKt.c(spanStyle.fontSize, spanStyle2.fontSize, f3);
                                        FontWeight fontWeight = spanStyle.fontWeight;
                                        if (fontWeight == null) {
                                            fontWeight = FontWeight.j;
                                        }
                                        FontWeight fontWeight2 = spanStyle2.fontWeight;
                                        if (fontWeight2 == null) {
                                            fontWeight2 = FontWeight.j;
                                        }
                                        FontWeight fontWeight3 = new FontWeight(RangesKt.c(MathHelpersKt.b(f3, fontWeight.f, fontWeight2.f), 1, 1000));
                                        FontStyle fontStyle = (FontStyle) SpanStyleKt.b(f3, spanStyle.fontStyle, spanStyle2.fontStyle);
                                        FontSynthesis fontSynthesis = (FontSynthesis) SpanStyleKt.b(f3, spanStyle.fontSynthesis, spanStyle2.fontSynthesis);
                                        String str3 = (String) SpanStyleKt.b(f3, spanStyle.fontFeatureSettings, spanStyle2.fontFeatureSettings);
                                        long jC2 = SpanStyleKt.c(spanStyle.letterSpacing, spanStyle2.letterSpacing, f3);
                                        BaselineShift baselineShift = spanStyle.baselineShift;
                                        float f4 = baselineShift != null ? baselineShift.a : 0.0f;
                                        BaselineShift baselineShift2 = spanStyle2.baselineShift;
                                        float fA = MathHelpersKt.a(f4, baselineShift2 != null ? baselineShift2.a : 0.0f, f3);
                                        TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
                                        TextGeometricTransform textGeometricTransform2 = TextGeometricTransform.c;
                                        if (textGeometricTransform == null) {
                                            textGeometricTransform = textGeometricTransform2;
                                        }
                                        TextGeometricTransform textGeometricTransform3 = spanStyle2.textGeometricTransform;
                                        if (textGeometricTransform3 != null) {
                                            textGeometricTransform2 = textGeometricTransform3;
                                        }
                                        TextGeometricTransform textGeometricTransform4 = new TextGeometricTransform(MathHelpersKt.a(textGeometricTransform.a, textGeometricTransform2.a, f3), MathHelpersKt.a(textGeometricTransform.b, textGeometricTransform2.b, f3));
                                        LocaleList localeList = (LocaleList) SpanStyleKt.b(f3, spanStyle.localeList, spanStyle2.localeList);
                                        long jF = ColorKt.f(spanStyle.l, spanStyle2.l, f3);
                                        TextDecoration textDecoration = (TextDecoration) SpanStyleKt.b(f3, spanStyle.background, spanStyle2.background);
                                        Shadow shadow = spanStyle.shadow;
                                        if (shadow == null) {
                                            shadow = new Shadow();
                                        }
                                        Shadow shadow2 = spanStyle2.shadow;
                                        if (shadow2 == null) {
                                            shadow2 = new Shadow();
                                        }
                                        long jF2 = ColorKt.f(shadow.a, shadow2.a, f3);
                                        long j6 = shadow.b;
                                        long j7 = shadow2.b;
                                        Shadow shadow3 = new Shadow(jF2, OffsetKt.a(MathHelpersKt.a(Offset.d(j6), Offset.d(j7), f3), MathHelpersKt.a(Offset.e(j6), Offset.e(j7), f3)), MathHelpersKt.a(shadow.c, shadow2.c, f3));
                                        PlatformSpanStyle platformSpanStyle2 = spanStyle.platformStyle;
                                        PlatformSpanStyle platformSpanStyle3 = spanStyle2.platformStyle;
                                        if (platformSpanStyle2 == null && platformSpanStyle3 == null) {
                                            platformSpanStyle = null;
                                        } else {
                                            if (platformSpanStyle2 == null) {
                                                platformSpanStyle2 = PlatformSpanStyle.a;
                                            }
                                            platformSpanStyle = platformSpanStyle2;
                                        }
                                        SpanStyle spanStyle3 = new SpanStyle(textForegroundStyleA, jC, fontWeight3, fontStyle, fontSynthesis, fontFamily, str3, jC2, new BaselineShift(fA), textGeometricTransform4, localeList, jF, textDecoration, shadow3, platformSpanStyle, (DrawStyle) SpanStyleKt.b(f3, spanStyle.drawStyle, spanStyle2.drawStyle));
                                        ParagraphStyle paragraphStyle = textStyle3.b;
                                        ParagraphStyle paragraphStyle2 = textStyle4.b;
                                        int i9 = ParagraphStyleKt.b;
                                        int i10 = ((TextAlign) SpanStyleKt.b(f3, new TextAlign(paragraphStyle.a), new TextAlign(paragraphStyle2.a))).a;
                                        int i11 = ((TextDirection) SpanStyleKt.b(f3, new TextDirection(paragraphStyle.b), new TextDirection(paragraphStyle2.b))).a;
                                        long jC3 = SpanStyleKt.c(paragraphStyle.c, paragraphStyle2.c, f3);
                                        TextIndent textIndent = paragraphStyle.d;
                                        if (textIndent == null) {
                                            textIndent = TextIndent.c;
                                        }
                                        TextIndent textIndent2 = paragraphStyle2.d;
                                        if (textIndent2 == null) {
                                            textIndent2 = TextIndent.c;
                                        }
                                        TextIndent textIndent3 = new TextIndent(SpanStyleKt.c(textIndent.a, textIndent2.a, f3), SpanStyleKt.c(textIndent.b, textIndent2.b, f3));
                                        PlatformParagraphStyle platformParagraphStyle2 = paragraphStyle.e;
                                        PlatformParagraphStyle platformParagraphStyle3 = paragraphStyle2.e;
                                        if (platformParagraphStyle2 == null && platformParagraphStyle3 == null) {
                                            platformParagraphStyle = null;
                                        } else {
                                            PlatformParagraphStyle platformParagraphStyle4 = PlatformParagraphStyle.b;
                                            if (platformParagraphStyle2 == null) {
                                                platformParagraphStyle2 = platformParagraphStyle4;
                                            }
                                            boolean z7 = platformParagraphStyle2.a;
                                            if (platformParagraphStyle3 == null) {
                                                platformParagraphStyle3 = platformParagraphStyle4;
                                            }
                                            boolean z8 = platformParagraphStyle3.a;
                                            if (z7 != z8) {
                                                ((EmojiSupportMatch) SpanStyleKt.b(f3, new EmojiSupportMatch(), new EmojiSupportMatch())).getClass();
                                                platformParagraphStyle2 = new PlatformParagraphStyle(((Boolean) SpanStyleKt.b(f3, Boolean.valueOf(z7), Boolean.valueOf(z8))).booleanValue());
                                            }
                                            platformParagraphStyle = platformParagraphStyle2;
                                        }
                                        TextStyle textStyle5 = new TextStyle(spanStyle3, new ParagraphStyle(i10, i11, jC3, textIndent3, platformParagraphStyle, (LineHeightStyle) SpanStyleKt.b(f3, paragraphStyle.f, paragraphStyle2.f), ((LineBreak) SpanStyleKt.b(f3, new LineBreak(paragraphStyle.g), new LineBreak(paragraphStyle2.g))).a, ((Hyphens) SpanStyleKt.b(f3, new Hyphens(paragraphStyle.h), new Hyphens(paragraphStyle2.h))).a, (TextMotion) SpanStyleKt.b(f3, paragraphStyle.i, paragraphStyle2.i)));
                                        if (z6) {
                                            textStyle5 = TextStyle.a(textStyle5, j4, 0L, null, null, 0L, 0L, null, 16777214);
                                        }
                                        TextFieldImplKt.b(j5, textStyle5, function13, composer3, 0, 0);
                                    }
                                    return Unit.a;
                                }
                            });
                        } else {
                            composableLambdaImplB = null;
                        }
                        textFieldColors.getClass();
                        composer2.e(653850713);
                        InteractionSource interactionSource2 = interactionSource;
                        MutableState mutableStateA = FocusInteractionKt.a(interactionSource2, composer2, 0);
                        boolean z7 = z3;
                        boolean z8 = z2;
                        if (z8 && !z7) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ = SnapshotStateKt.j(new Color(0L), composer2);
                        composer2.G();
                        final long j6 = ((Color) mutableStateJ.getF()).a;
                        final Function2 function14 = function4;
                        ComposableLambdaImpl composableLambdaImplB5 = (function14 == null || str2.length() != 0 || fFloatValue2 <= 0.0f) ? null : ComposableLambdaKt.b(composer2, -524658155, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final Object g(Object obj7, Object obj8, Object obj9) {
                                Modifier modifier = (Modifier) obj7;
                                Composer composer3 = (Composer) obj8;
                                int iIntValue2 = ((Number) obj9).intValue();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= composer3.I(modifier) ? 4 : 2;
                                }
                                if ((iIntValue2 & 19) == 18 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    Modifier modifierA = AlphaKt.a(modifier, fFloatValue2);
                                    composer3.e(733328855);
                                    MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer3);
                                    composer3.e(-1323940314);
                                    int p = composer3.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                    ComposeUiNode.b.getClass();
                                    Function0 function0 = ComposeUiNode.Companion.b;
                                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                                    if (composer3.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function0);
                                    } else {
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                    Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                    Function2 function15 = ComposeUiNode.Companion.j;
                                    if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                        e3.t(p, composer3, p, function15);
                                    }
                                    l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                    TextFieldImplKt.b(j6, MaterialTheme.b(composer3).j, function14, composer3, 0, 0);
                                    e3.v(composer3);
                                }
                                return Unit.a;
                            }
                        });
                        composer2.e(129569364);
                        MutableState mutableStateA2 = FocusInteractionKt.a(interactionSource2, composer2, 0);
                        if (z8 && !z7) {
                            ((Boolean) mutableStateA2.getF()).getClass();
                        }
                        MutableState mutableStateJ2 = SnapshotStateKt.j(new Color(0L), composer2);
                        composer2.G();
                        final long j7 = ((Color) mutableStateJ2.getF()).a;
                        final Function2 function15 = function7;
                        if (function15 == null || fFloatValue3 <= 0.0f) {
                            f2 = fFloatValue3;
                            composableLambdaImplB2 = null;
                        } else {
                            final TextStyle textStyle3 = textStyle;
                            Function2<Composer, Integer, Unit> function16 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj7, Object obj8) {
                                    Composer composer3 = (Composer) obj7;
                                    if ((((Number) obj8).intValue() & 3) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        Modifier modifierA = AlphaKt.a(Modifier.Companion.f, fFloatValue3);
                                        composer3.e(733328855);
                                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer3);
                                        composer3.e(-1323940314);
                                        int p = composer3.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function0 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                                        if (composer3.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function0);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        Function2 function17 = ComposeUiNode.Companion.j;
                                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer3, p, function17);
                                        }
                                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                        TextFieldImplKt.b(j7, textStyle3, function15, composer3, 0, 0);
                                        e3.v(composer3);
                                    }
                                    return Unit.a;
                                }
                            };
                            f2 = fFloatValue3;
                            composableLambdaImplB2 = ComposableLambdaKt.b(composer2, 1824482619, function16);
                        }
                        composer2.e(1575329427);
                        MutableState mutableStateA3 = FocusInteractionKt.a(interactionSource2, composer2, 0);
                        if (z8 && !z7) {
                            ((Boolean) mutableStateA3.getF()).getClass();
                        }
                        MutableState mutableStateJ3 = SnapshotStateKt.j(new Color(0L), composer2);
                        composer2.G();
                        final long j8 = ((Color) mutableStateJ3.getF()).a;
                        final Function2 function17 = function8;
                        if (function17 == null || f2 <= 0.0f) {
                            composableLambdaImplB3 = null;
                        } else {
                            final TextStyle textStyle4 = textStyle;
                            final float f3 = f2;
                            composableLambdaImplB3 = ComposableLambdaKt.b(composer2, 907456412, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj7, Object obj8) {
                                    Composer composer3 = (Composer) obj7;
                                    if ((((Number) obj8).intValue() & 3) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        Modifier modifierA = AlphaKt.a(Modifier.Companion.f, f3);
                                        composer3.e(733328855);
                                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer3);
                                        composer3.e(-1323940314);
                                        int p = composer3.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function0 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                                        if (composer3.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function0);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        Function2 function18 = ComposeUiNode.Companion.j;
                                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer3, p, function18);
                                        }
                                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                        TextFieldImplKt.b(j8, textStyle4, function17, composer3, 0, 0);
                                        e3.v(composer3);
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                        composer2.e(925127045);
                        MutableState mutableStateA4 = FocusInteractionKt.a(interactionSource2, composer2, 0);
                        if (z8 && !z7) {
                            ((Boolean) mutableStateA4.getF()).getClass();
                        }
                        MutableState mutableStateJ4 = SnapshotStateKt.j(new Color(0L), composer2);
                        composer2.G();
                        final long j9 = ((Color) mutableStateJ4.getF()).a;
                        final Function2 function18 = function5;
                        ComposableLambdaImpl composableLambdaImplB6 = function18 != null ? ComposableLambdaKt.b(composer2, 90769583, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj7, Object obj8) {
                                Composer composer3 = (Composer) obj7;
                                if ((((Number) obj8).intValue() & 3) == 2 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    TextFieldImplKt.b(j9, null, function18, composer3, 0, 2);
                                }
                                return Unit.a;
                            }
                        }) : null;
                        composer2.e(-109504137);
                        MutableState mutableStateA5 = FocusInteractionKt.a(interactionSource2, composer2, 0);
                        if (z8 && !z7) {
                            ((Boolean) mutableStateA5.getF()).getClass();
                        }
                        MutableState mutableStateJ5 = SnapshotStateKt.j(new Color(0L), composer2);
                        composer2.G();
                        final long j10 = ((Color) mutableStateJ5.getF()).a;
                        final Function2 function19 = function6;
                        ComposableLambdaImpl composableLambdaImplB7 = function19 != null ? ComposableLambdaKt.b(composer2, 2077796155, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj7, Object obj8) {
                                Composer composer3 = (Composer) obj7;
                                if ((((Number) obj8).intValue() & 3) == 2 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    TextFieldImplKt.b(j10, null, function19, composer3, 0, 2);
                                }
                                return Unit.a;
                            }
                        }) : null;
                        composer2.e(1464709698);
                        MutableState mutableStateA6 = FocusInteractionKt.a(interactionSource2, composer2, 0);
                        if (z8 && !z7) {
                            ((Boolean) mutableStateA6.getF()).getClass();
                        }
                        MutableState mutableStateJ6 = SnapshotStateKt.j(new Color(0L), composer2);
                        composer2.G();
                        final long j11 = ((Color) mutableStateJ6.getF()).a;
                        final Function2 function20 = function9;
                        if (function20 != null) {
                            final TextStyle textStyle5 = textStyle2;
                            composableLambdaImplB4 = ComposableLambdaKt.b(composer2, -1531019900, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$decoratedSupporting$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj7, Object obj8) {
                                    Composer composer3 = (Composer) obj7;
                                    if ((((Number) obj8).intValue() & 3) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        TextFieldImplKt.b(j11, textStyle5, function20, composer3, 0, 0);
                                    }
                                    return Unit.a;
                                }
                            });
                        } else {
                            composableLambdaImplB4 = null;
                        }
                        int iOrdinal = textFieldType3.ordinal();
                        final Function2 function21 = function10;
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                composer2.e(404045277);
                                composer2.G();
                            } else {
                                composer2.e(404043576);
                                composer2.e(404043645);
                                Object objF2 = composer2.f();
                                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                                if (objF2 == composer$Companion$Empty$1) {
                                    objF2 = SnapshotStateKt.e(new Size(Size.b), StructuralEqualityPolicy.a);
                                    composer2.C(objF2);
                                }
                                final MutableState mutableState = (MutableState) objF2;
                                composer2.G();
                                final PaddingValues paddingValues2 = paddingValues;
                                ComposableLambdaImpl composableLambdaImplB8 = ComposableLambdaKt.b(composer2, 1902535592, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj7, Object obj8) {
                                        Composer composer3 = (Composer) obj7;
                                        if ((((Number) obj8).intValue() & 3) == 2 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            Modifier modifierB = LayoutIdKt.b(Modifier.Companion.f, "Container");
                                            final long j12 = ((Size) mutableState.getF()).a;
                                            final PaddingValues paddingValues3 = paddingValues2;
                                            Modifier modifierD = DrawModifierKt.d(modifierB, new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$outlineCutout$1

                                                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                                public /* synthetic */ class WhenMappings {
                                                    public static final /* synthetic */ int[] a;

                                                    static {
                                                        int[] iArr = new int[LayoutDirection.values().length];
                                                        try {
                                                            iArr[1] = 1;
                                                        } catch (NoSuchFieldError unused) {
                                                        }
                                                        a = iArr;
                                                    }
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj9) {
                                                    float fD;
                                                    ContentDrawScope contentDrawScope = (ContentDrawScope) obj9;
                                                    long j13 = j12;
                                                    float fD2 = Size.d(j13);
                                                    if (fD2 > 0.0f) {
                                                        float fG0 = contentDrawScope.G0(4.0f);
                                                        float fG1 = contentDrawScope.G0(paddingValues3.b(contentDrawScope.getLayoutDirection())) - fG0;
                                                        float fD3 = (fG0 * 2.0f) + fD2 + fG1;
                                                        LayoutDirection layoutDirection = contentDrawScope.getLayoutDirection();
                                                        int[] iArr = WhenMappings.a;
                                                        if (iArr[layoutDirection.ordinal()] == 1) {
                                                            fD = Size.d(contentDrawScope.t()) - fD3;
                                                        } else {
                                                            fD = fG1 < 0.0f ? 0.0f : fG1;
                                                        }
                                                        float f4 = fD;
                                                        if (iArr[contentDrawScope.getLayoutDirection().ordinal()] == 1) {
                                                            fD3 = Size.d(contentDrawScope.t()) - (fG1 >= 0.0f ? fG1 : 0.0f);
                                                        }
                                                        float fB = Size.b(j13);
                                                        float f5 = (-fB) / 2.0f;
                                                        float f6 = fB / 2.0f;
                                                        CanvasDrawScope$drawContext$1 g2 = contentDrawScope.getG();
                                                        long jB4 = g2.b();
                                                        g2.a().i();
                                                        g2.a.a(f4, f5, fD3, f6, 0);
                                                        contentDrawScope.v1();
                                                        g2.a().r();
                                                        g2.f(jB4);
                                                    } else {
                                                        contentDrawScope.v1();
                                                    }
                                                    return Unit.a;
                                                }
                                            });
                                            composer3.e(733328855);
                                            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, true, composer3);
                                            composer3.e(-1323940314);
                                            int p = composer3.getP();
                                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                            ComposeUiNode.b.getClass();
                                            Function0 function0 = ComposeUiNode.Companion.b;
                                            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierD);
                                            if (composer3.s() == null) {
                                                ComposablesKt.b();
                                                throw null;
                                            }
                                            composer3.q();
                                            if (composer3.getO()) {
                                                composer3.t(function0);
                                            } else {
                                                composer3.A();
                                            }
                                            Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                            Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                            Function2 function22 = ComposeUiNode.Companion.j;
                                            if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                                e3.t(p, composer3, p, function22);
                                            }
                                            e3.w(composer3, composableLambdaImplC, composer3, 0, 2058660585);
                                            function21.invoke(composer3, 0);
                                            composer3.G();
                                            composer3.H();
                                            composer3.G();
                                            composer3.G();
                                        }
                                        return Unit.a;
                                    }
                                });
                                composer2.e(404044653);
                                boolean z9 = (i7 & 14) == 4;
                                Object objF3 = composer2.f();
                                if (z9 || objF3 == composer$Companion$Empty$1) {
                                    objF3 = new Function1<Size, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj7) {
                                            long j12 = ((Size) obj7).a;
                                            float fD = Size.d(j12);
                                            float f4 = fFloatValue;
                                            float f5 = fD * f4;
                                            float fB = Size.b(j12) * f4;
                                            MutableState mutableState2 = mutableState;
                                            if (Size.d(((Size) mutableState2.getF()).a) != f5 || Size.b(((Size) mutableState2.getF()).a) != fB) {
                                                mutableState2.setValue(new Size(androidx.compose.ui.geometry.SizeKt.a(f5, fB)));
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    composer2.C(objF3);
                                }
                                composer2.G();
                                ComposableLambdaImpl composableLambdaImpl = composableLambdaImplB3;
                                ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImplB;
                                ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImplB5;
                                OutlinedTextFieldKt.b(function12, composableLambdaImpl3, composableLambdaImpl2, composableLambdaImplB6, composableLambdaImplB7, composableLambdaImplB2, composableLambdaImpl, z, fFloatValue, (Function1) objF3, composableLambdaImplB8, composableLambdaImplB4, paddingValues, composer2, ((i7 << 27) & 1879048192) | 6);
                                composer2.G();
                            }
                        } else {
                            composer2.e(404042583);
                            Function2 function22 = function12;
                            TextFieldKt.a(function22, composableLambdaImplB, composableLambdaImplB5, composableLambdaImplB6, composableLambdaImplB7, composableLambdaImplB2, composableLambdaImplB3, z, fFloatValue, ComposableLambdaKt.b(composer2, -2124779163, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$3$containerWithId$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj7, Object obj8) {
                                    Composer composer3 = (Composer) obj7;
                                    if ((((Number) obj8).intValue() & 3) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        Modifier modifierB = LayoutIdKt.b(Modifier.Companion.f, "Container");
                                        composer3.e(733328855);
                                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, true, composer3);
                                        composer3.e(-1323940314);
                                        int p = composer3.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function0 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierB);
                                        if (composer3.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function0);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        Function2 function23 = ComposeUiNode.Companion.j;
                                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer3, p, function23);
                                        }
                                        e3.w(composer3, composableLambdaImplC, composer3, 0, 2058660585);
                                        function21.invoke(composer3, 0);
                                        composer3.G();
                                        composer3.H();
                                        composer3.G();
                                        composer3.G();
                                    }
                                    return Unit.a;
                                }
                            }), composableLambdaImplB4, paddingValues, composer2, (1879048192 & (i7 << 27)) | 6);
                            composer2.G();
                        }
                    }
                    return Unit.a;
                }
            }), composerImpl, 1769472);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$CommonDecorationBox$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i2 | 1);
                    int iA2 = RecomposeScopeImplKt.a(i3);
                    TextFieldImplKt.a(textFieldType, str, function2, visualTransformation, function3, function4, function5, function6, function7, function8, function9, z, z2, z3, interactionSource, paddingValues, textFieldColors, function10, (Composer) obj, iA, iA2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final long j, TextStyle textStyle, final Function2 function2, Composer composer, final int i2, final int i3) {
        int i4;
        long j2;
        final Function2 function3;
        final TextStyle textStyle2;
        ComposerImpl composerImplO = composer.o(-1520066345);
        int i5 = (composerImplO.i(j) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
        } else {
            i4 = i5 | (composerImplO.I(textStyle) ? 32 : 16);
        }
        int i7 = i4 | (composerImplO.k(function2) ? 256 : 128);
        if ((i7 & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
            j2 = j;
            function3 = function2;
            textStyle2 = textStyle;
        } else {
            if (i6 != 0) {
                textStyle = null;
            }
            TextStyle textStyle3 = textStyle;
            ComposableLambdaImpl composableLambdaImplB = ComposableLambdaKt.b(composerImplO, 1449369305, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$Decoration$contentWithColor$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        CompositionLocalKt.a(ContentColorKt.a.b(new Color(j)), function2, composer2, 0);
                    }
                    return Unit.a;
                }
            });
            if (textStyle3 != null) {
                composerImplO.e(1830467586);
                j2 = j;
                ProvideContentColorTextStyleKt.a(j2, textStyle3, function2, composerImplO, i7 & 1022);
                function3 = function2;
                composerImplO.T(false);
            } else {
                j2 = j;
                function3 = function2;
                composerImplO.e(1830467667);
                composableLambdaImplB.invoke(composerImplO, 6);
                composerImplO.T(false);
            }
            textStyle2 = textStyle3;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final long j3 = j2;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(j3, textStyle2, function3, i2, i3) { // from class: androidx.compose.material3.TextFieldImplKt$Decoration$1
                public final /* synthetic */ long g;
                public final /* synthetic */ TextStyle h;
                public final /* synthetic */ Function2 i;
                public final /* synthetic */ int j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.j = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1);
                    int i8 = this.j;
                    TextFieldImplKt.b(this.g, this.h, this.i, (Composer) obj, iA, i8);
                    return Unit.a;
                }
            };
        }
    }

    public static final Modifier c(Modifier modifier, boolean z, final String str) {
        return z ? SemanticsModifierKt.b(modifier, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TextFieldImplKt$defaultErrorSemantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                ((SemanticsPropertyReceiver) obj).b(SemanticsProperties.D, str);
                return Unit.a;
            }
        }) : modifier;
    }

    public static final Object d(IntrinsicMeasurable intrinsicMeasurable) {
        Object v = intrinsicMeasurable.getV();
        LayoutIdParentData layoutIdParentData = v instanceof LayoutIdParentData ? (LayoutIdParentData) v : null;
        if (layoutIdParentData != null) {
            return layoutIdParentData.getS();
        }
        return null;
    }
}
