package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidClipboardManager;", "Landroidx/compose/ui/platform/ClipboardManager;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AndroidClipboardManager implements ClipboardManager {
    public final android.content.ClipboardManager a;

    public AndroidClipboardManager(Context context) {
        Object systemService = context.getSystemService("clipboard");
        systemService.getClass();
        this.a = (android.content.ClipboardManager) systemService;
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public final boolean a() {
        ClipDescription primaryClipDescription = this.a.getPrimaryClipDescription();
        if (primaryClipDescription != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    @Override // androidx.compose.ui.platform.ClipboardManager
    public final void b(AnnotatedString annotatedString) {
        List list = annotatedString.g;
        EmptyList emptyList = EmptyList.f;
        List list2 = list == null ? emptyList : list;
        CharSequence charSequence = annotatedString.f;
        if (!list2.isEmpty()) {
            SpannableString spannableString = new SpannableString(charSequence);
            EncodeHelper encodeHelper = new EncodeHelper();
            encodeHelper.a = Parcel.obtain();
            if (list == null) {
                list = emptyList;
            }
            int size = list.size();
            int i = 0;
            while (i < size) {
                AnnotatedString.Range range = (AnnotatedString.Range) list.get(i);
                SpanStyle spanStyle = (SpanStyle) range.a;
                int i2 = range.b;
                int i3 = range.c;
                encodeHelper.a.recycle();
                encodeHelper.a = Parcel.obtain();
                TextForegroundStyle textForegroundStyle = spanStyle.a;
                long j = spanStyle.l;
                long j2 = spanStyle.letterSpacing;
                long j3 = spanStyle.fontSize;
                int i4 = i;
                long a = textForegroundStyle.getA();
                List list3 = list;
                int i5 = size;
                long j4 = Color.g;
                if (!Color.c(a, j4)) {
                    encodeHelper.a((byte) 1);
                    encodeHelper.a.writeLong(spanStyle.a.getA());
                }
                long j5 = TextUnit.c;
                byte b = 2;
                if (!TextUnit.a(j3, j5)) {
                    encodeHelper.a((byte) 2);
                    encodeHelper.c(j3);
                }
                FontWeight fontWeight = spanStyle.fontWeight;
                if (fontWeight != null) {
                    encodeHelper.a((byte) 3);
                    encodeHelper.a.writeInt(fontWeight.f);
                }
                FontStyle fontStyle = spanStyle.fontStyle;
                if (fontStyle != null) {
                    int i6 = fontStyle.a;
                    encodeHelper.a((byte) 4);
                    encodeHelper.a((i6 != 0 && i6 == 1) ? (byte) 1 : (byte) 0);
                }
                FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                if (fontSynthesis != null) {
                    int i7 = fontSynthesis.a;
                    encodeHelper.a((byte) 5);
                    if (i7 == 0) {
                        b = 0;
                    } else if (i7 == 1) {
                        b = 1;
                    } else if (i7 != 2) {
                        b = 3;
                        if (i7 != 3) {
                            b = 0;
                        }
                    }
                    encodeHelper.a(b);
                }
                String str = spanStyle.fontFeatureSettings;
                if (str != null) {
                    encodeHelper.a((byte) 6);
                    encodeHelper.a.writeString(str);
                }
                if (!TextUnit.a(j2, j5)) {
                    encodeHelper.a((byte) 7);
                    encodeHelper.c(j2);
                }
                BaselineShift baselineShift = spanStyle.baselineShift;
                if (baselineShift != null) {
                    float f = baselineShift.a;
                    encodeHelper.a((byte) 8);
                    encodeHelper.b(f);
                }
                TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
                if (textGeometricTransform != null) {
                    encodeHelper.a((byte) 9);
                    encodeHelper.b(textGeometricTransform.a);
                    encodeHelper.b(textGeometricTransform.b);
                }
                if (!Color.c(j, j4)) {
                    encodeHelper.a((byte) 10);
                    encodeHelper.a.writeLong(j);
                }
                TextDecoration textDecoration = spanStyle.background;
                if (textDecoration != null) {
                    encodeHelper.a((byte) 11);
                    encodeHelper.a.writeInt(textDecoration.a);
                }
                Shadow shadow = spanStyle.shadow;
                if (shadow != null) {
                    encodeHelper.a((byte) 12);
                    encodeHelper.a.writeLong(shadow.a);
                    long j6 = shadow.b;
                    encodeHelper.b(Offset.d(j6));
                    encodeHelper.b(Offset.e(j6));
                    encodeHelper.b(shadow.c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(encodeHelper.a.marshall(), 0)), i2, i3, 33);
                i = i4 + 1;
                list = list3;
                size = i5;
            }
            charSequence = spannableString;
        }
        this.a.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0118  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.ui.graphics.Shadow, androidx.compose.ui.text.font.FontStyle, androidx.compose.ui.text.font.FontSynthesis, androidx.compose.ui.text.font.FontWeight, androidx.compose.ui.text.style.BaselineShift, androidx.compose.ui.text.style.TextDecoration, androidx.compose.ui.text.style.TextGeometricTransform, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // androidx.compose.ui.platform.ClipboardManager
    public final AnnotatedString getText() {
        byte b;
        ?? r18;
        ?? r19;
        ClipData primaryClip = this.a.getPrimaryClip();
        ?? r1 = 0;
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            byte b2 = 0;
            ClipData.Item itemAt = primaryClip.getItemAt(0);
            CharSequence text = itemAt != null ? itemAt.getText() : null;
            if (text != null) {
                if (!(text instanceof Spanned)) {
                    return new AnnotatedString(6, text.toString(), null);
                }
                Spanned spanned = (Spanned) text;
                Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, text.length(), Annotation.class);
                ArrayList arrayList = new ArrayList();
                annotationArr.getClass();
                byte b3 = 1;
                int length = annotationArr.length - 1;
                byte b4 = 4;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        Annotation annotation = annotationArr[i];
                        if (Intrinsics.a(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                            int spanStart = spanned.getSpanStart(annotation);
                            int spanEnd = spanned.getSpanEnd(annotation);
                            DecodeHelper decodeHelper = new DecodeHelper(annotation.getValue());
                            b = b2;
                            long j = Color.g;
                            long j2 = TextUnit.c;
                            MutableSpanStyle mutableSpanStyle = new MutableSpanStyle();
                            mutableSpanStyle.a = j;
                            mutableSpanStyle.b = j2;
                            mutableSpanStyle.c = r1;
                            mutableSpanStyle.d = r1;
                            mutableSpanStyle.e = r1;
                            mutableSpanStyle.f = r1;
                            mutableSpanStyle.g = j2;
                            mutableSpanStyle.h = r1;
                            mutableSpanStyle.i = r1;
                            mutableSpanStyle.j = j;
                            mutableSpanStyle.k = r1;
                            mutableSpanStyle.l = r1;
                            while (true) {
                                Parcel parcel = decodeHelper.a;
                                if (parcel.dataAvail() > b3) {
                                    byte b5 = parcel.readByte();
                                    if (b5 != b3) {
                                        r18 = r1;
                                        byte b6 = 2;
                                        if (b5 == 2) {
                                            if (parcel.dataAvail() < 5) {
                                                break;
                                            }
                                            mutableSpanStyle.b = decodeHelper.a();
                                            r1 = r18;
                                        } else if (b5 == 3) {
                                            if (parcel.dataAvail() < b4) {
                                                break;
                                            }
                                            mutableSpanStyle.c = new FontWeight(parcel.readInt());
                                            r1 = r18;
                                        } else if (b5 == b4) {
                                            if (parcel.dataAvail() < b3) {
                                                break;
                                            }
                                            byte b7 = parcel.readByte();
                                            mutableSpanStyle.d = new FontStyle((b7 != 0 && b7 == b3) ? b3 : b);
                                            r1 = r18;
                                        } else if (b5 != 5) {
                                            if (b5 == 6) {
                                                mutableSpanStyle.f = parcel.readString();
                                            } else if (b5 == 7) {
                                                if (parcel.dataAvail() < 5) {
                                                    break;
                                                }
                                                mutableSpanStyle.g = decodeHelper.a();
                                            } else if (b5 == 8) {
                                                if (parcel.dataAvail() < b4) {
                                                    break;
                                                }
                                                mutableSpanStyle.h = new BaselineShift(parcel.readFloat());
                                            } else if (b5 == 9) {
                                                if (parcel.dataAvail() < 8) {
                                                    break;
                                                }
                                                mutableSpanStyle.i = new TextGeometricTransform(parcel.readFloat(), parcel.readFloat());
                                            } else if (b5 == 10) {
                                                if (parcel.dataAvail() < 8) {
                                                    break;
                                                }
                                                long j3 = parcel.readLong();
                                                int i2 = Color.h;
                                                mutableSpanStyle.j = j3;
                                            } else if (b5 == 11) {
                                                if (parcel.dataAvail() < b4) {
                                                    break;
                                                }
                                                int i3 = parcel.readInt();
                                                byte b8 = (i3 & 2) != 0 ? b3 : b;
                                                byte b9 = (i3 & 1) != 0 ? b3 : b;
                                                TextDecoration textDecoration = TextDecoration.d;
                                                TextDecoration textDecoration2 = TextDecoration.c;
                                                if (b8 != 0 && b9 != 0) {
                                                    List listH = CollectionsKt.H(textDecoration, textDecoration2);
                                                    Integer numValueOf = Integer.valueOf(b);
                                                    int size = listH.size();
                                                    for (int i4 = b; i4 < size; i4++) {
                                                        numValueOf = Integer.valueOf(((TextDecoration) listH.get(i4)).a | numValueOf.intValue());
                                                    }
                                                    textDecoration = new TextDecoration(numValueOf.intValue());
                                                } else if (b8 == 0) {
                                                    textDecoration = b9 != 0 ? textDecoration2 : TextDecoration.b;
                                                }
                                                mutableSpanStyle.k = textDecoration;
                                            } else if (b5 == 12) {
                                                if (parcel.dataAvail() < 20) {
                                                    break;
                                                }
                                                long j4 = parcel.readLong();
                                                int i5 = Color.h;
                                                mutableSpanStyle.l = new Shadow(j4, OffsetKt.a(parcel.readFloat(), parcel.readFloat()), parcel.readFloat());
                                            }
                                            r1 = r18;
                                        } else {
                                            if (parcel.dataAvail() < b3) {
                                                break;
                                            }
                                            byte b10 = parcel.readByte();
                                            if (b10 == 0) {
                                                b6 = b;
                                            } else if (b10 == b3) {
                                                b6 = b3;
                                            } else if (b10 == 3) {
                                                b6 = 3;
                                            } else if (b10 != 2) {
                                                b6 = b;
                                            }
                                            mutableSpanStyle.e = new FontSynthesis(b6);
                                            r1 = r18;
                                        }
                                    } else if (parcel.dataAvail() >= 8) {
                                        long j5 = parcel.readLong();
                                        int i6 = Color.h;
                                        mutableSpanStyle.a = j5;
                                    }
                                }
                                r18 = r1;
                                break;
                            }
                            arrayList.add(new AnnotatedString.Range(spanStart, spanEnd, new SpanStyle(mutableSpanStyle.a, mutableSpanStyle.b, mutableSpanStyle.c, mutableSpanStyle.d, mutableSpanStyle.e, (FontFamily) null, mutableSpanStyle.f, mutableSpanStyle.g, mutableSpanStyle.h, mutableSpanStyle.i, (LocaleList) null, mutableSpanStyle.j, mutableSpanStyle.k, mutableSpanStyle.l, 49152)));
                            r19 = r18;
                        } else {
                            r19 = r1;
                            b = b2;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                        b2 = b;
                        spanned = spanned;
                        annotationArr = annotationArr;
                        r1 = r19;
                        text = text;
                        b3 = 1;
                        b4 = 4;
                    }
                } else {
                    text = text;
                }
                return new AnnotatedString(4, text.toString(), arrayList);
            }
        }
        return null;
    }
}
