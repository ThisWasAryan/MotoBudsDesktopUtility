package androidx.compose.ui.text.font;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.caches.LruCache;
import androidx.compose.ui.text.platform.SynchronizedObject;
import defpackage.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/font/FontFamilyResolverImpl;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FontFamilyResolverImpl implements FontFamily.Resolver {
    public final AndroidFontLoader a;
    public final AndroidFontResolveInterceptor b;
    public final TypefaceRequestCache c;
    public final FontListFontFamilyTypefaceAdapter d;
    public final PlatformFontFamilyTypefaceAdapter e;
    public final Function1 f;

    public FontFamilyResolverImpl(AndroidFontLoader androidFontLoader, AndroidFontResolveInterceptor androidFontResolveInterceptor) {
        TypefaceRequestCache typefaceRequestCache = FontFamilyResolverKt.a;
        FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter = new FontListFontFamilyTypefaceAdapter(FontFamilyResolverKt.b);
        PlatformFontFamilyTypefaceAdapter platformFontFamilyTypefaceAdapter = new PlatformFontFamilyTypefaceAdapter();
        this.a = androidFontLoader;
        this.b = androidFontResolveInterceptor;
        this.c = typefaceRequestCache;
        this.d = fontListFontFamilyTypefaceAdapter;
        this.e = platformFontFamilyTypefaceAdapter;
        this.f = new FontFamilyResolverImpl$createDefaultTypeface$1(this);
    }

    @Override // androidx.compose.ui.text.font.FontFamily.Resolver
    public final TypefaceResult a(FontFamily fontFamily, FontWeight fontWeight, int i, int i2) {
        AndroidFontResolveInterceptor androidFontResolveInterceptor = this.b;
        androidFontResolveInterceptor.getClass();
        int i3 = androidFontResolveInterceptor.a;
        FontWeight fontWeight2 = (i3 == 0 || i3 == Integer.MAX_VALUE) ? fontWeight : new FontWeight(RangesKt.c(fontWeight.f + i3, 1, 1000));
        this.a.getClass();
        return b(new TypefaceRequest(fontFamily, fontWeight2, i, i2, null));
    }

    public final TypefaceResult b(final TypefaceRequest typefaceRequest) {
        final TypefaceRequestCache typefaceRequestCache = this.c;
        Function1<Function1<? super TypefaceResult, ? extends Unit>, TypefaceResult> function1 = new Function1<Function1<? super TypefaceResult, ? extends Unit>, TypefaceResult>() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$resolve$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:232:0x03fa A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:233:0x03fb  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Pair pair;
                Object async;
                Object objB;
                AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult;
                Object failure;
                TypefaceResult.Immutable immutable;
                android.graphics.Typeface typefaceA;
                Function1 function2 = (Function1) obj;
                FontFamilyResolverImpl fontFamilyResolverImpl = this.g;
                FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter = fontFamilyResolverImpl.d;
                TypefaceRequest typefaceRequest2 = typefaceRequest;
                AndroidFontLoader androidFontLoader = fontFamilyResolverImpl.a;
                Function1 function3 = fontFamilyResolverImpl.f;
                fontListFontFamilyTypefaceAdapter.getClass();
                FontFamily fontFamily = typefaceRequest2.a;
                if (fontFamily instanceof FontListFontFamily) {
                    ArrayList arrayList = ((FontListFontFamily) fontFamily).i;
                    FontWeight fontWeight = typefaceRequest2.b;
                    int i = typefaceRequest2.c;
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Object obj2 = arrayList.get(i2);
                        Font font = (Font) obj2;
                        if (Intrinsics.a(font.getB(), fontWeight) && font.d() == i) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                        int size2 = arrayList.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            Object obj3 = arrayList.get(i3);
                            if (((Font) obj3).d() == i) {
                                arrayList3.add(obj3);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            arrayList = arrayList3;
                        }
                        int iCompareTo = fontWeight.compareTo(FontWeight.g);
                        int i4 = fontWeight.f;
                        if (iCompareTo < 0) {
                            int size3 = arrayList.size();
                            FontWeight fontWeight2 = null;
                            FontWeight fontWeight3 = null;
                            for (int i5 = 0; i5 < size3; i5++) {
                                FontWeight b = ((Font) arrayList.get(i5)).getB();
                                int i6 = b.f;
                                if (Intrinsics.b(i6, i4) >= 0) {
                                    if (Intrinsics.b(i6, i4) <= 0) {
                                        fontWeight2 = b;
                                        fontWeight3 = fontWeight2;
                                        break;
                                    }
                                    if (fontWeight3 == null || Intrinsics.b(i6, fontWeight3.f) < 0) {
                                        fontWeight3 = b;
                                    }
                                } else if (fontWeight2 == null || Intrinsics.b(i6, fontWeight2.f) > 0) {
                                    fontWeight2 = b;
                                }
                            }
                            if (fontWeight2 == null) {
                                fontWeight2 = fontWeight3;
                            }
                            arrayList2 = new ArrayList(arrayList.size());
                            int size4 = arrayList.size();
                            for (int i7 = 0; i7 < size4; i7++) {
                                Object obj4 = arrayList.get(i7);
                                if (Intrinsics.a(((Font) obj4).getB(), fontWeight2)) {
                                    arrayList2.add(obj4);
                                }
                            }
                        } else {
                            FontWeight fontWeight4 = FontWeight.h;
                            if (fontWeight.compareTo(fontWeight4) > 0) {
                                int size5 = arrayList.size();
                                FontWeight fontWeight5 = null;
                                FontWeight fontWeight6 = null;
                                for (int i8 = 0; i8 < size5; i8++) {
                                    FontWeight b2 = ((Font) arrayList.get(i8)).getB();
                                    int i9 = b2.f;
                                    if (Intrinsics.b(i9, i4) >= 0) {
                                        if (Intrinsics.b(i9, i4) <= 0) {
                                            fontWeight5 = b2;
                                            fontWeight6 = fontWeight5;
                                            break;
                                        }
                                        if (fontWeight6 == null || Intrinsics.b(i9, fontWeight6.f) < 0) {
                                            fontWeight6 = b2;
                                        }
                                    } else if (fontWeight5 == null || Intrinsics.b(i9, fontWeight5.f) > 0) {
                                        fontWeight5 = b2;
                                    }
                                }
                                if (fontWeight6 != null) {
                                    fontWeight5 = fontWeight6;
                                }
                                arrayList2 = new ArrayList(arrayList.size());
                                int size6 = arrayList.size();
                                for (int i10 = 0; i10 < size6; i10++) {
                                    Object obj5 = arrayList.get(i10);
                                    if (Intrinsics.a(((Font) obj5).getB(), fontWeight5)) {
                                        arrayList2.add(obj5);
                                    }
                                }
                            } else {
                                int size7 = arrayList.size();
                                FontWeight fontWeight7 = null;
                                FontWeight fontWeight8 = null;
                                for (int i11 = 0; i11 < size7; i11++) {
                                    FontWeight b3 = ((Font) arrayList.get(i11)).getB();
                                    if (Intrinsics.b(b3.f, fontWeight4.f) <= 0) {
                                        int i12 = b3.f;
                                        if (Intrinsics.b(i12, i4) >= 0) {
                                            if (Intrinsics.b(i12, i4) <= 0) {
                                                fontWeight7 = b3;
                                                fontWeight8 = fontWeight7;
                                                break;
                                            }
                                            if (fontWeight8 == null || Intrinsics.b(i12, fontWeight8.f) < 0) {
                                                fontWeight8 = b3;
                                            }
                                        } else if (fontWeight7 == null || Intrinsics.b(i12, fontWeight7.f) > 0) {
                                            fontWeight7 = b3;
                                        }
                                    }
                                }
                                if (fontWeight8 != null) {
                                    fontWeight7 = fontWeight8;
                                }
                                ArrayList arrayList4 = new ArrayList(arrayList.size());
                                int size8 = arrayList.size();
                                for (int i13 = 0; i13 < size8; i13++) {
                                    Object obj6 = arrayList.get(i13);
                                    if (Intrinsics.a(((Font) obj6).getB(), fontWeight7)) {
                                        arrayList4.add(obj6);
                                    }
                                }
                                if (arrayList4.isEmpty()) {
                                    FontWeight fontWeight9 = FontWeight.h;
                                    int size9 = arrayList.size();
                                    FontWeight fontWeight10 = null;
                                    FontWeight fontWeight11 = null;
                                    for (int i14 = 0; i14 < size9; i14++) {
                                        FontWeight b4 = ((Font) arrayList.get(i14)).getB();
                                        if (fontWeight9 == null || Intrinsics.b(b4.f, fontWeight9.f) >= 0) {
                                            int i15 = b4.f;
                                            if (Intrinsics.b(i15, i4) >= 0) {
                                                if (Intrinsics.b(i15, i4) <= 0) {
                                                    fontWeight10 = b4;
                                                    fontWeight11 = fontWeight10;
                                                    break;
                                                }
                                                if (fontWeight11 == null || Intrinsics.b(i15, fontWeight11.f) < 0) {
                                                    fontWeight11 = b4;
                                                }
                                            } else if (fontWeight10 == null || Intrinsics.b(i15, fontWeight10.f) > 0) {
                                                fontWeight10 = b4;
                                            }
                                        }
                                    }
                                    if (fontWeight11 != null) {
                                        fontWeight10 = fontWeight11;
                                    }
                                    arrayList2 = new ArrayList(arrayList.size());
                                    int size10 = arrayList.size();
                                    for (int i16 = 0; i16 < size10; i16++) {
                                        Object obj7 = arrayList.get(i16);
                                        if (Intrinsics.a(((Font) obj7).getB(), fontWeight10)) {
                                            arrayList2.add(obj7);
                                        }
                                    }
                                } else {
                                    arrayList2 = arrayList4;
                                }
                            }
                        }
                    }
                    AsyncTypefaceCache asyncTypefaceCache = fontListFontFamilyTypefaceAdapter.a;
                    int size11 = arrayList2.size();
                    ArrayList arrayListN = null;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= size11) {
                            pair = new Pair(arrayListN, ((FontFamilyResolverImpl$createDefaultTypeface$1) function3).i(typefaceRequest2));
                        } else {
                            Font font2 = (Font) arrayList2.get(i17);
                            int iC = font2.c();
                            if (iC == 0) {
                                synchronized (asyncTypefaceCache.c) {
                                    try {
                                        androidFontLoader.getClass();
                                        AsyncTypefaceCache.Key key = new AsyncTypefaceCache.Key(font2, null);
                                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.a.a(key);
                                        if (asyncTypefaceResult2 == null) {
                                            asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.b.a(key);
                                        }
                                        if (asyncTypefaceResult2 != null) {
                                            objB = asyncTypefaceResult2.a;
                                        } else {
                                            try {
                                                objB = androidFontLoader.b(font2);
                                                AsyncTypefaceCache.a(asyncTypefaceCache, font2, androidFontLoader, objB);
                                            } catch (Exception e) {
                                                throw new IllegalStateException("Unable to load font " + font2, e);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (objB != null) {
                                    pair = new Pair(arrayListN, FontSynthesis_androidKt.a(typefaceRequest2.d, objB, font2, typefaceRequest2.b, typefaceRequest2.c));
                                } else {
                                    j.k(font2, "Unable to load font ");
                                    async = null;
                                }
                            } else if (iC == 1) {
                                synchronized (asyncTypefaceCache.c) {
                                    try {
                                        androidFontLoader.getClass();
                                        AsyncTypefaceCache.Key key2 = new AsyncTypefaceCache.Key(font2, null);
                                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult3 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.a.a(key2);
                                        if (asyncTypefaceResult3 == null) {
                                            asyncTypefaceResult3 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.b.a(key2);
                                        }
                                        if (asyncTypefaceResult3 != null) {
                                            failure = asyncTypefaceResult3.a;
                                        } else {
                                            try {
                                                failure = androidFontLoader.b(font2);
                                            } catch (Throwable th2) {
                                                failure = new Result.Failure(th2);
                                            }
                                            if (failure instanceof Result.Failure) {
                                                failure = null;
                                            }
                                            AsyncTypefaceCache.a(asyncTypefaceCache, font2, androidFontLoader, failure);
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                                if (failure != null) {
                                    pair = new Pair(arrayListN, FontSynthesis_androidKt.a(typefaceRequest2.d, failure, font2, typefaceRequest2.b, typefaceRequest2.c));
                                } else {
                                    i17++;
                                }
                            } else if (iC == 2) {
                                asyncTypefaceCache.getClass();
                                androidFontLoader.getClass();
                                AsyncTypefaceCache.Key key3 = new AsyncTypefaceCache.Key(font2, null);
                                synchronized (asyncTypefaceCache.c) {
                                    asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.a.a(key3);
                                    if (asyncTypefaceResult == null) {
                                        asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.b.a(key3);
                                    }
                                }
                                if (asyncTypefaceResult != null) {
                                    Object obj8 = asyncTypefaceResult.a;
                                    if (obj8 != null) {
                                        pair = new Pair(arrayListN, FontSynthesis_androidKt.a(typefaceRequest2.d, obj8, font2, typefaceRequest2.b, typefaceRequest2.c));
                                    }
                                } else if (arrayListN == null) {
                                    arrayListN = CollectionsKt.N(font2);
                                } else {
                                    arrayListN.add(font2);
                                }
                                i17++;
                            } else {
                                j.k(font2, "Unknown font type ");
                                async = null;
                            }
                        }
                        List list = (List) pair.f;
                        Object obj9 = pair.g;
                        if (list == null) {
                            async = new TypefaceResult.Immutable(obj9, true);
                        } else {
                            AsyncFontListLoader asyncFontListLoader = new AsyncFontListLoader(list, obj9, typefaceRequest2, fontListFontFamilyTypefaceAdapter.a, function2, androidFontLoader);
                            BuildersKt.c(fontListFontFamilyTypefaceAdapter.b, null, CoroutineStart.i, new FontListFontFamilyTypefaceAdapter$resolve$1(asyncFontListLoader, null), 1);
                            async = new TypefaceResult.Async(asyncFontListLoader);
                        }
                    }
                } else {
                    async = null;
                }
                if (async != null) {
                    return async;
                }
                fontFamilyResolverImpl.e.getClass();
                FontFamily fontFamily2 = typefaceRequest2.a;
                int i18 = typefaceRequest2.c;
                FontWeight fontWeight12 = typefaceRequest2.b;
                if (!(fontFamily2 == null ? true : fontFamily2 instanceof DefaultFontFamily)) {
                    if (fontFamily2 instanceof GenericFontFamily) {
                        typefaceA = PlatformTypefacesApi28.a(((GenericFontFamily) fontFamily2).h, fontWeight12, i18);
                    } else {
                        if (fontFamily2 instanceof LoadedFontFamily) {
                            throw null;
                        }
                        immutable = null;
                    }
                    if (immutable != null) {
                        return immutable;
                    }
                    j.m("Could not load font");
                    return null;
                }
                typefaceA = PlatformTypefacesApi28.a(null, fontWeight12, i18);
                immutable = new TypefaceResult.Immutable(typefaceA, true);
                if (immutable != null) {
                    return immutable;
                }
                j.m("Could not load font");
                return null;
            }
        };
        synchronized (typefaceRequestCache.a) {
            TypefaceResult typefaceResult = (TypefaceResult) typefaceRequestCache.b.a(typefaceRequest);
            if (typefaceResult != null) {
                if (typefaceResult.getG()) {
                    return typefaceResult;
                }
            }
            try {
                TypefaceResult typefaceResult2 = (TypefaceResult) function1.i(new Function1<TypefaceResult, Unit>() { // from class: androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        TypefaceResult typefaceResult3 = (TypefaceResult) obj;
                        TypefaceRequestCache typefaceRequestCache2 = typefaceRequestCache;
                        SynchronizedObject synchronizedObject = typefaceRequestCache2.a;
                        TypefaceRequest typefaceRequest2 = typefaceRequest;
                        synchronized (synchronizedObject) {
                            try {
                                boolean g = typefaceResult3.getG();
                                LruCache lruCache = typefaceRequestCache2.b;
                                if (g) {
                                    lruCache.b(typefaceRequest2, typefaceResult3);
                                } else {
                                    lruCache.c(typefaceRequest2);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return Unit.a;
                    }
                });
                synchronized (typefaceRequestCache.a) {
                    if (typefaceRequestCache.b.a(typefaceRequest) == null && typefaceResult2.getG()) {
                        typefaceRequestCache.b.b(typefaceRequest, typefaceResult2);
                    }
                }
                return typefaceResult2;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }
}
