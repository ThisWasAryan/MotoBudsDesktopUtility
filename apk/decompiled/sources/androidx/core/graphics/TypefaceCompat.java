package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import androidx.annotation.RestrictTo;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.provider.FontsContractCompat;
import defpackage.q;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class TypefaceCompat {
    public static final TypefaceCompatApi29Impl a;
    public static final LruCache b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public static class ResourcesCallbackAdapter extends FontsContractCompat.FontRequestCallback {
        public ResourcesCompat.FontCallback a;
    }

    static {
        TypefaceCompatApi29Impl typefaceCompatApi29Impl = new TypefaceCompatApi29Impl();
        new ConcurrentHashMap();
        a = typefaceCompatApi29Impl;
        b = new LruCache(16);
    }

    public static Typeface a(Context context, FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        a.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(fontInfo.a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(fontInfo.c).setSlant(fontInfo.d ? 1 : 0).setTtcIndex(fontInfo.b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(TypefaceCompatApi29Impl.a(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    public static Typeface b(Context context, FontResourcesParserCompat.FamilyResourceEntry familyResourceEntry, Resources resources, int i, String str, int i2, int i3, ResourcesCompat.FontCallback fontCallback, boolean z) {
        Typeface typefaceB;
        int i4 = 18;
        Typeface typefaceBuild = null;
        if (familyResourceEntry instanceof FontResourcesParserCompat.ProviderResourceEntry) {
            FontResourcesParserCompat.ProviderResourceEntry providerResourceEntry = (FontResourcesParserCompat.ProviderResourceEntry) familyResourceEntry;
            String str2 = providerResourceEntry.d;
            if (str2 != null && !str2.isEmpty()) {
                Typeface typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                    typefaceBuild = typefaceCreate;
                }
            }
            if (typefaceBuild != null) {
                if (fontCallback != null) {
                    new Handler(Looper.getMainLooper()).post(new q(fontCallback, i4, typefaceBuild));
                }
                return typefaceBuild;
            }
            boolean z2 = !z ? fontCallback != null : providerResourceEntry.c != 0;
            int i5 = z ? providerResourceEntry.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            ResourcesCallbackAdapter resourcesCallbackAdapter = new ResourcesCallbackAdapter();
            resourcesCallbackAdapter.a = fontCallback;
            typefaceB = FontsContractCompat.b(context, providerResourceEntry.a, i3, z2, i5, handler, resourcesCallbackAdapter);
        } else {
            FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry = (FontResourcesParserCompat.FontFamilyFilesResourceEntry) familyResourceEntry;
            a.getClass();
            try {
                FontFamily.Builder builder = null;
                for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.a) {
                    try {
                        Font fontBuild = new Font.Builder(resources, fontFileResourceEntry.e).setWeight(fontFileResourceEntry.a).setSlant(fontFileResourceEntry.b ? 1 : 0).setTtcIndex(fontFileResourceEntry.d).setFontVariationSettings(fontFileResourceEntry.c).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (IOException unused) {
                    }
                }
                if (builder != null) {
                    FontFamily fontFamilyBuild = builder.build();
                    try {
                        typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(TypefaceCompatApi29Impl.a(fontFamilyBuild, i3).getStyle()).build();
                    } catch (Exception unused2) {
                    }
                }
            } catch (Exception unused3) {
            }
            if (fontCallback != null) {
                if (typefaceBuild != null) {
                    new Handler(Looper.getMainLooper()).post(new q(fontCallback, i4, typefaceBuild));
                } else {
                    fontCallback.a(-3);
                }
            }
            typefaceB = typefaceBuild;
        }
        if (typefaceB != null) {
            b.d(d(resources, i, str, i2, i3), typefaceB);
        }
        return typefaceB;
    }

    public static Typeface c(Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceBuild;
        a.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            b.d(d(resources, i, str, i2, i3), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static String d(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
