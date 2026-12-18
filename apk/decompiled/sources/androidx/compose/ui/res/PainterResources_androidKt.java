package androidx.compose.ui.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt$ShaderBrush$1;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.graphics.vector.compat.AndroidVectorParser;
import androidx.compose.ui.graphics.vector.compat.AndroidVectorResources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.j;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PainterResources_androidKt {
    /* JADX WARN: Code duplicated, block: B:117:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:125:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:128:0x0345  */
    /* JADX WARN: Code duplicated, block: B:129:0x034a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0364 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0366  */
    /* JADX WARN: Code duplicated, block: B:138:0x036e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0385 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x0387  */
    /* JADX WARN: Code duplicated, block: B:148:0x038f  */
    /* JADX WARN: Code duplicated, block: B:151:0x039f  */
    /* JADX WARN: Code duplicated, block: B:152:0x03a2  */
    public static final Painter a(int i, Composer composer) throws XmlPullParserException, IOException {
        Painter bitmapPainter;
        long jB;
        int i2;
        int i3;
        int i4;
        int i5;
        ComplexColorCompat complexColorCompatC;
        int i6;
        Shader shader;
        Brush solidColor;
        Brush brush;
        Shader shader2;
        Brush solidColor2;
        Brush brush2;
        int i7;
        composer.e(473971343);
        CompositionLocal compositionLocal = AndroidCompositionLocals_androidKt.b;
        Context context = (Context) composer.w(compositionLocal);
        composer.w(AndroidCompositionLocals_androidKt.a);
        Resources resources = ((Context) composer.w(compositionLocal)).getResources();
        composer.e(-492369756);
        Object objF = composer.f();
        Object obj = Composer.Companion.a;
        if (objF == obj) {
            objF = new TypedValue();
            composer.C(objF);
        }
        composer.G();
        TypedValue typedValue = (TypedValue) objF;
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !StringsKt.v(".xml", charSequence)) {
            composer.e(-738265172);
            Object objValueOf = Integer.valueOf(i);
            Object theme = context.getTheme();
            composer.e(1618982084);
            boolean zI = composer.I(theme) | composer.I(objValueOf) | composer.I(charSequence);
            Object objF2 = composer.f();
            if (zI || objF2 == obj) {
                try {
                    Drawable drawable = resources.getDrawable(i, null);
                    drawable.getClass();
                    objF2 = new AndroidImageBitmap(((BitmapDrawable) drawable).getBitmap());
                    composer.C(objF2);
                } catch (Exception e) {
                    throw new ResourceResolutionException("Error attempting to load resource: " + ((Object) charSequence), e);
                }
            }
            composer.G();
            bitmapPainter = new BitmapPainter((ImageBitmap) objF2);
            composer.G();
        } else {
            composer.e(-738265327);
            Resources.Theme theme2 = context.getTheme();
            int i8 = typedValue.changingConfigurations;
            composer.e(21855625);
            ImageVectorCache imageVectorCache = (ImageVectorCache) composer.w(AndroidCompositionLocals_androidKt.c);
            ImageVectorCache.Key key = new ImageVectorCache.Key(i, theme2);
            WeakReference weakReference = (WeakReference) imageVectorCache.a.get(key);
            ImageVectorCache.ImageVectorEntry imageVectorEntry = weakReference != null ? (ImageVectorCache.ImageVectorEntry) weakReference.get() : null;
            if (imageVectorEntry == null) {
                XmlResourceParser xml = resources.getXml(i);
                int next = xml.next();
                while (next != 2 && next != 1) {
                    next = xml.next();
                }
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!Intrinsics.a(xml.getName(), "vector")) {
                    j.x("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                    return null;
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                AndroidVectorParser androidVectorParser = new AndroidVectorParser(xml);
                TypedArray typedArrayE = TypedArrayUtils.e(resources, theme2, attributeSetAsAttributeSet, AndroidVectorResources.a);
                androidVectorParser.b(typedArrayE.getChangingConfigurations());
                boolean z = !TypedArrayUtils.d(xml, "autoMirrored") ? false : typedArrayE.getBoolean(5, false);
                androidVectorParser.b(typedArrayE.getChangingConfigurations());
                float fA = androidVectorParser.a(typedArrayE, "viewportWidth", 7, 0.0f);
                float fA2 = androidVectorParser.a(typedArrayE, "viewportHeight", 8, 0.0f);
                if (fA <= 0.0f) {
                    throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
                }
                if (fA2 <= 0.0f) {
                    throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
                }
                float dimension = typedArrayE.getDimension(3, 0.0f);
                androidVectorParser.b(typedArrayE.getChangingConfigurations());
                float dimension2 = typedArrayE.getDimension(2, 0.0f);
                androidVectorParser.b(typedArrayE.getChangingConfigurations());
                if (typedArrayE.hasValue(1)) {
                    TypedValue typedValue2 = new TypedValue();
                    typedArrayE.getValue(1, typedValue2);
                    if (typedValue2.type == 2) {
                        jB = Color.g;
                    } else {
                        ColorStateList colorStateListB = TypedArrayUtils.b(typedArrayE, xml, theme2);
                        androidVectorParser.b(typedArrayE.getChangingConfigurations());
                        jB = colorStateListB != null ? ColorKt.b(colorStateListB.getDefaultColor()) : Color.g;
                    }
                } else {
                    jB = Color.g;
                }
                long j = jB;
                int i9 = typedArrayE.getInt(6, -1);
                androidVectorParser.b(typedArrayE.getChangingConfigurations());
                if (i9 == -1) {
                    i2 = 5;
                } else if (i9 == 3) {
                    i2 = 3;
                } else if (i9 == 5) {
                    i2 = 5;
                } else if (i9 != 9) {
                    switch (i9) {
                        case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                            i2 = 13;
                            break;
                        case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                            i2 = 14;
                            break;
                        case 16:
                            i2 = 12;
                            break;
                        default:
                            i2 = 5;
                            break;
                    }
                } else {
                    i2 = 9;
                }
                float f = dimension / resources.getDisplayMetrics().density;
                float f2 = dimension2 / resources.getDisplayMetrics().density;
                typedArrayE.recycle();
                ImageVector.Builder builder = new ImageVector.Builder(null, f, f2, fA, fA2, j, i2, z, 1);
                int i10 = 0;
                for (int i11 = 3; xml.getEventType() != 1 && (xml.getDepth() >= 1 || xml.getEventType() != i11); i11 = 3) {
                    XmlPullParser xmlPullParser = androidVectorParser.a;
                    int eventType = xmlPullParser.getEventType();
                    if (eventType != 2) {
                        if (eventType == i11 && "group".equals(xmlPullParser.getName())) {
                            int i12 = i10 + 1;
                            for (int i13 = 0; i13 < i12; i13++) {
                                builder.e();
                            }
                            i10 = 0;
                        }
                        xml.next();
                        xml = xml;
                    } else {
                        String name = xmlPullParser.getName();
                        if (name != null) {
                            int iHashCode = name.hashCode();
                            if (iHashCode == -1649314686) {
                                xml = xml;
                                if (name.equals("clip-path")) {
                                    TypedArray typedArrayE2 = TypedArrayUtils.e(resources, theme2, attributeSetAsAttributeSet, AndroidVectorResources.d);
                                    androidVectorParser.b(typedArrayE2.getChangingConfigurations());
                                    String string = typedArrayE2.getString(0);
                                    androidVectorParser.b(typedArrayE2.getChangingConfigurations());
                                    String str = string == null ? "" : string;
                                    String string2 = typedArrayE2.getString(1);
                                    androidVectorParser.b(typedArrayE2.getChangingConfigurations());
                                    List listA = VectorKt.a(string2);
                                    typedArrayE2.recycle();
                                    builder.a(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, listA);
                                    i10++;
                                }
                                xml.next();
                                xml = xml;
                            } else if (iHashCode != 3433509) {
                                if (iHashCode == 98629247 && name.equals("group")) {
                                    TypedArray typedArrayE3 = TypedArrayUtils.e(resources, theme2, attributeSetAsAttributeSet, AndroidVectorResources.b);
                                    androidVectorParser.b(typedArrayE3.getChangingConfigurations());
                                    float fA3 = androidVectorParser.a(typedArrayE3, "rotation", 5, 0.0f);
                                    float f3 = typedArrayE3.getFloat(1, 0.0f);
                                    androidVectorParser.b(typedArrayE3.getChangingConfigurations());
                                    float f4 = typedArrayE3.getFloat(2, 0.0f);
                                    androidVectorParser.b(typedArrayE3.getChangingConfigurations());
                                    float fA4 = androidVectorParser.a(typedArrayE3, "scaleX", 3, 1.0f);
                                    float fA5 = androidVectorParser.a(typedArrayE3, "scaleY", 4, 1.0f);
                                    float fA6 = androidVectorParser.a(typedArrayE3, "translateX", 6, 0.0f);
                                    float fA7 = androidVectorParser.a(typedArrayE3, "translateY", 7, 0.0f);
                                    String string3 = typedArrayE3.getString(0);
                                    androidVectorParser.b(typedArrayE3.getChangingConfigurations());
                                    String str2 = string3 == null ? "" : string3;
                                    typedArrayE3.recycle();
                                    int i14 = VectorKt.a;
                                    builder.a(str2, fA3, f3, f4, fA4, fA5, fA6, fA7, EmptyList.f);
                                }
                            } else if (name.equals("path")) {
                                TypedArray typedArrayE4 = TypedArrayUtils.e(resources, theme2, attributeSetAsAttributeSet, AndroidVectorResources.c);
                                androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                    j.x("No path data available");
                                    return null;
                                }
                                String string4 = typedArrayE4.getString(0);
                                androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                String str3 = string4 == null ? "" : string4;
                                String string5 = typedArrayE4.getString(2);
                                androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                List listA2 = VectorKt.a(string5);
                                ComplexColorCompat complexColorCompatC2 = TypedArrayUtils.c(typedArrayE4, xmlPullParser, theme2, "fillColor", 1);
                                androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                float fA8 = androidVectorParser.a(typedArrayE4, "fillAlpha", 12, 1.0f);
                                int i15 = !TypedArrayUtils.d(xmlPullParser, "strokeLineCap") ? -1 : typedArrayE4.getInt(8, -1);
                                androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                if (i15 != 0) {
                                    if (i15 == 1) {
                                        i3 = 1;
                                    } else if (i15 == 2) {
                                        i3 = 2;
                                    }
                                    if (TypedArrayUtils.d(xmlPullParser, "strokeLineJoin")) {
                                        i4 = typedArrayE4.getInt(9, -1);
                                    } else {
                                        i4 = -1;
                                    }
                                    androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                    if (i4 != 0) {
                                        i5 = 0;
                                    } else if (i4 != 1) {
                                        i5 = 2;
                                    } else {
                                        i5 = 1;
                                    }
                                    float fA9 = androidVectorParser.a(typedArrayE4, "strokeMiterLimit", 10, 1.0f);
                                    complexColorCompatC = TypedArrayUtils.c(typedArrayE4, xmlPullParser, theme2, "strokeColor", 3);
                                    androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                    xml = xml;
                                    float fA10 = androidVectorParser.a(typedArrayE4, "strokeAlpha", 11, 1.0f);
                                    float fA11 = androidVectorParser.a(typedArrayE4, "strokeWidth", 4, 1.0f);
                                    float fA12 = androidVectorParser.a(typedArrayE4, "trimPathEnd", 6, 1.0f);
                                    float fA13 = androidVectorParser.a(typedArrayE4, "trimPathOffset", 7, 0.0f);
                                    float fA14 = androidVectorParser.a(typedArrayE4, "trimPathStart", 5, 0.0f);
                                    if (TypedArrayUtils.d(xmlPullParser, "fillType")) {
                                        i6 = typedArrayE4.getInt(13, 0);
                                    } else {
                                        i6 = 0;
                                    }
                                    androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                    typedArrayE4.recycle();
                                    shader = complexColorCompatC2.a;
                                    if (shader != null && complexColorCompatC2.c == 0) {
                                        brush = null;
                                    } else {
                                        if (shader != null) {
                                            solidColor = new BrushKt$ShaderBrush$1(shader);
                                        } else {
                                            solidColor = new SolidColor(ColorKt.b(complexColorCompatC2.c));
                                        }
                                        brush = solidColor;
                                    }
                                    shader2 = complexColorCompatC.a;
                                    if (shader2 != null && complexColorCompatC.c == 0) {
                                        brush2 = null;
                                    } else {
                                        if (shader2 != null) {
                                            solidColor2 = new BrushKt$ShaderBrush$1(shader2);
                                        } else {
                                            solidColor2 = new SolidColor(ColorKt.b(complexColorCompatC.c));
                                        }
                                        brush2 = solidColor2;
                                    }
                                    if (i6 == 0) {
                                        i7 = 0;
                                    } else {
                                        i7 = 1;
                                    }
                                    builder.b(fA8, fA10, fA11, fA9, fA14, fA12, fA13, i7, i3, i5, brush, brush2, str3, listA2);
                                }
                                i3 = 0;
                                if (TypedArrayUtils.d(xmlPullParser, "strokeLineJoin")) {
                                    i4 = -1;
                                } else {
                                    i4 = typedArrayE4.getInt(9, -1);
                                }
                                androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                if (i4 != 0) {
                                    i5 = 0;
                                } else if (i4 != 1) {
                                    i5 = 2;
                                } else {
                                    i5 = 1;
                                }
                                float fA15 = androidVectorParser.a(typedArrayE4, "strokeMiterLimit", 10, 1.0f);
                                complexColorCompatC = TypedArrayUtils.c(typedArrayE4, xmlPullParser, theme2, "strokeColor", 3);
                                androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                xml = xml;
                                float fA16 = androidVectorParser.a(typedArrayE4, "strokeAlpha", 11, 1.0f);
                                float fA17 = androidVectorParser.a(typedArrayE4, "strokeWidth", 4, 1.0f);
                                float fA18 = androidVectorParser.a(typedArrayE4, "trimPathEnd", 6, 1.0f);
                                float fA19 = androidVectorParser.a(typedArrayE4, "trimPathOffset", 7, 0.0f);
                                float fA110 = androidVectorParser.a(typedArrayE4, "trimPathStart", 5, 0.0f);
                                if (TypedArrayUtils.d(xmlPullParser, "fillType")) {
                                    i6 = 0;
                                } else {
                                    i6 = typedArrayE4.getInt(13, 0);
                                }
                                androidVectorParser.b(typedArrayE4.getChangingConfigurations());
                                typedArrayE4.recycle();
                                shader = complexColorCompatC2.a;
                                if (shader != null) {
                                    if (shader != null) {
                                        solidColor = new BrushKt$ShaderBrush$1(shader);
                                    } else {
                                        solidColor = new SolidColor(ColorKt.b(complexColorCompatC2.c));
                                    }
                                    brush = solidColor;
                                } else {
                                    brush = null;
                                }
                                shader2 = complexColorCompatC.a;
                                if (shader2 != null) {
                                    if (shader2 != null) {
                                        solidColor2 = new BrushKt$ShaderBrush$1(shader2);
                                    } else {
                                        solidColor2 = new SolidColor(ColorKt.b(complexColorCompatC.c));
                                    }
                                    brush2 = solidColor2;
                                } else {
                                    brush2 = null;
                                }
                                if (i6 == 0) {
                                    i7 = 0;
                                } else {
                                    i7 = 1;
                                }
                                builder.b(fA8, fA16, fA17, fA15, fA110, fA18, fA19, i7, i3, i5, brush, brush2, str3, listA2);
                            }
                            xml.next();
                            xml = xml;
                        }
                    }
                    xml.next();
                    xml = xml;
                }
                imageVectorEntry = new ImageVectorCache.ImageVectorEntry(builder.d(), i8);
                imageVectorCache.a.put(key, new WeakReference(imageVectorEntry));
            }
            ImageVector imageVector = imageVectorEntry.a;
            composer.G();
            bitmapPainter = VectorPainterKt.c(imageVector, composer);
            composer.G();
        }
        composer.G();
        return bitmapPainter;
    }
}
