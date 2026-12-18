package com.motorola.motobuds.common;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import coil3.ImageLoader;
import coil3.SingletonImageLoader;
import coil3.request.ImageRequest;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieTask;
import com.motorola.buds.core.BudsCore;
import com.motorola.motobuds.R;
import defpackage.e3;
import defpackage.h1;
import defpackage.y5;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/common/AssetManagerUtil;", "", "MODEL", "ProductType", "IMAGE", "ANIMATION", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AssetManagerUtil {
    public static final AssetManagerUtil a = new AssetManagerUtil();
    public static final String b;
    public static final String c;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.motobuds.common.AssetManagerUtil$ANIMATION[], still in use, count: 1, list:
  (r0v1 com.motorola.motobuds.common.AssetManagerUtil$ANIMATION[]) from 0x004e: INVOKE (r0v1 com.motorola.motobuds.common.AssetManagerUtil$ANIMATION[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:79)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/AssetManagerUtil$ANIMATION;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class ANIMATION {
        GESTURE_LEFT("gesture_left"),
        GESTURE_RIGHT("gesture_right"),
        GESTURE_BOTH("gesture_both"),
        BUDS_PAIRED("buds_paired"),
        AUDIO_SHARE("listen_audio_share"),
        AUDIO_SHARE_DARK("listen_audio_share_dark");

        public static final /* synthetic */ EnumEntries n;
        public final String f;

        static {
            n = EnumEntriesKt.a(animationArr);
        }

        public ANIMATION(String str) {
            super(str, i);
            this.f = str;
        }

        public static ANIMATION valueOf(String str) {
            return (ANIMATION) Enum.valueOf(ANIMATION.class, str);
        }

        public static ANIMATION[] values() {
            return (ANIMATION[]) m.clone();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.motobuds.common.AssetManagerUtil$IMAGE[], still in use, count: 1, list:
  (r0v1 com.motorola.motobuds.common.AssetManagerUtil$IMAGE[]) from 0x0078: INVOKE (r0v1 com.motorola.motobuds.common.AssetManagerUtil$IMAGE[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:121)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/AssetManagerUtil$IMAGE;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class IMAGE {
        BUDS_COMBINED("buds"),
        CASE_CLOSED("case"),
        /* JADX INFO: Fake field, exist only in values array */
        CASE_OPEN("case_open"),
        CASE_OPEN_BUDS("case_open_buds"),
        LEFT_BUD("left"),
        /* JADX INFO: Fake field, exist only in values array */
        RIGHT_BUD("right"),
        CASE_OPEN_TOP("top"),
        /* JADX INFO: Fake field, exist only in values array */
        CASE_WIDGET("widget_case"),
        BOTH_GESTURE_INDICATION("both_gesture_indication"),
        /* JADX INFO: Fake field, exist only in values array */
        CASE_PAIRING("case_pair");

        public static final /* synthetic */ EnumEntries n;
        public final String f;

        static {
            n = EnumEntriesKt.a(imageArr);
        }

        public IMAGE(String str) {
            super(str, i);
            this.f = str;
        }

        public static IMAGE valueOf(String str) {
            return (IMAGE) Enum.valueOf(IMAGE.class, str);
        }

        public static IMAGE[] values() {
            return (IMAGE[]) m.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/common/AssetManagerUtil$MODEL;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class MODEL {
        public static final MODEL e;
        public static final MODEL f;
        public static final MODEL[] g;
        public static final List h;
        public final String a;
        public final String b;
        public final ProductType c;
        public final boolean d;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/common/AssetManagerUtil$MODEL$Companion;", "", "", "Lcom/motorola/motobuds/common/AssetManagerUtil$MODEL;", "_values", "[Lcom/motorola/motobuds/common/AssetManagerUtil$MODEL;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final class Companion {

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            public static final /* synthetic */ class WhenMappings {
                static {
                    int[] iArr = new int[ProductType.values().length];
                    try {
                        iArr[0] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        ProductType productType = ProductType.f;
                        iArr[1] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                }
            }

            public static MODEL a(MODEL model) {
                model.getClass();
                int iOrdinal = model.c.ordinal();
                if (iOrdinal == 0) {
                    return MODEL.f;
                }
                if (iOrdinal == 1) {
                    return MODEL.e;
                }
                y5.d();
                return null;
            }

            public static MODEL b(String str, int i, String str2) {
                MODEL model;
                MODEL model2 = MODEL.e;
                ProductType productType = ProductType.g;
                if ((i & 4) != 0) {
                    str2 = "";
                }
                str.getClass();
                str2.getClass();
                if (str.length() == 0) {
                    return MODEL.e;
                }
                MODEL[] modelArr = MODEL.g;
                int length = modelArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        model = null;
                        break;
                    }
                    model = modelArr[i2];
                    if (StringsKt.w(model.b, str, true)) {
                        break;
                    }
                    i2++;
                }
                if (model != null) {
                    return model;
                }
                if (str2.length() == 0) {
                    str2 = "DYNAMIC_".concat(str);
                }
                String upperCase = str2.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                return new MODEL(upperCase, str, productType, false);
            }
        }

        static {
            ProductType productType = ProductType.g;
            MODEL model = new MODEL("DEFAULT_TWS", "default", productType, true);
            e = model;
            ProductType productType2 = ProductType.f;
            MODEL model2 = new MODEL("DEFAULT_OWS", "default", productType2, true);
            f = model2;
            MODEL[] modelArr = {model, model2, new MODEL("FLUTE", "XT2441-1", productType, false), new MODEL("GUITAR", "XT2443-1", productType, false), new MODEL("OBOE", "XT2545-1", productType2, false), new MODEL("BASS", "XT2641-1", productType, false), new MODEL("UKE", "XT2643-1", productType, false), new MODEL("VIOLIN", "XT2645-1", productType, false), new MODEL("UKE_LITE", "XT2643-2", productType, false)};
            g = modelArr;
            h = ArraysKt.V(modelArr);
        }

        public MODEL(String str, String str2, ProductType productType, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = productType;
            this.d = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MODEL)) {
                return false;
            }
            return StringsKt.w(this.b, ((MODEL) obj).b, true);
        }

        public final int hashCode() {
            String lowerCase = this.b.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return lowerCase.hashCode();
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getA() {
            return this.a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/AssetManagerUtil$ProductType;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class ProductType {
        public static final ProductType f;
        public static final ProductType g;
        public static final /* synthetic */ ProductType[] h;
        public static final /* synthetic */ EnumEntries i;

        static {
            ProductType productType = new ProductType("OWS", 0);
            f = productType;
            ProductType productType2 = new ProductType("TWS", 1);
            g = productType2;
            ProductType[] productTypeArr = {productType, productType2};
            h = productTypeArr;
            i = EnumEntriesKt.a(productTypeArr);
        }

        public static ProductType valueOf(String str) {
            return (ProductType) Enum.valueOf(ProductType.class, str);
        }

        public static ProductType[] values() {
            return (ProductType[]) h.clone();
        }
    }

    static {
        BudsCore.Companion.a();
        b = "https://d2xbblc68nqw6k.cloudfront.net/";
        boolean z = Logger.a;
        c = Logger.Companion.a();
    }

    public static StateListDrawable a(Context context, int i) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawableB = ResourcesCompat.b(context.getResources(), R.drawable.card_border, null);
        Drawable drawableMutate = drawableB != null ? drawableB.mutate() : null;
        LayerDrawable layerDrawable = drawableMutate instanceof LayerDrawable ? (LayerDrawable) drawableMutate : null;
        Drawable drawable = layerDrawable != null ? layerDrawable.getDrawable(0) : null;
        GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
        if (gradientDrawable != null) {
            Set set = Utils.a;
            gradientDrawable.setStroke(Utils.b(context, 2.0f), i);
        }
        stateListDrawable.addState(new int[]{android.R.attr.state_selected}, layerDrawable);
        stateListDrawable.addState(new int[]{android.R.attr.state_focused}, layerDrawable);
        stateListDrawable.addState(new int[0], new ColorDrawable(0));
        return stateListDrawable;
    }

    public static boolean b(AssetManager assetManager, String str) throws IOException {
        String str2 = File.separator;
        str2.getClass();
        List listN = StringsKt.N(str, new String[]{str2}, 6);
        String str3 = (String) CollectionsKt.E(listN);
        String[] list = assetManager.list(CollectionsKt.D(listN.subList(0, listN.size() - 1), str2, null, null, null, 62));
        if (list == null) {
            list = new String[0];
        }
        for (String str4 : list) {
            if (StringsKt.w(str4, str3, true)) {
                return true;
            }
        }
        return false;
    }

    public static String c(MODEL model, int i, ANIMATION animation) {
        model.getClass();
        String str = model.b;
        animation.getClass();
        String str2 = animation.f;
        if (!model.d) {
            String str3 = File.separator;
            return "buds-assets" + str3 + str + str3 + i + str3 + str2 + ".json";
        }
        String str4 = File.separator;
        String lowerCase = model.c.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return "buds-assets" + str4 + str + str4 + lowerCase + str4 + str2 + ".json";
    }

    public static String d(MODEL model, int i, ANIMATION animation) {
        model.getClass();
        animation.getClass();
        if (model.d) {
            return null;
        }
        return b + "buds-assets/" + model.b + "/" + i + "/" + animation.f + ".json";
    }

    public static File e(Context context, MODEL model, int i) {
        context.getClass();
        File cacheDir = context.getCacheDir();
        String str = File.separator;
        return new File(cacheDir, "buds-assets" + str + model.b + str + i);
    }

    public static String f(Context context, MODEL model, int i) {
        ArrayList arrayList;
        IMAGE image = IMAGE.BUDS_COMBINED;
        context.getClass();
        File fileE = e(context, model, i);
        File file = new File(fileE, "top.webp");
        String absolutePath = file.getAbsolutePath();
        File[] fileArrListFiles = fileE.listFiles();
        if (fileArrListFiles != null) {
            arrayList = new ArrayList(fileArrListFiles.length);
            for (File file2 : fileArrListFiles) {
                arrayList.add(file2.getName());
            }
        } else {
            arrayList = null;
        }
        Log.d(c, "Looking for: " + absolutePath + ", dir contents: " + arrayList);
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public static Drawable g(AssetManager assetManager, String str) {
        try {
            InputStream inputStreamOpen = assetManager.open(str);
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpen, null);
                CloseableKt.a(inputStreamOpen, null);
                return drawableCreateFromStream;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.a(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.e(c, "Error loading drawable from asset: ".concat(str), e);
            return null;
        }
    }

    public static String h(MODEL model, int i, IMAGE image) {
        model.getClass();
        String str = model.b;
        image.getClass();
        String str2 = image.f;
        if (!model.d) {
            String str3 = File.separator;
            return "buds-assets" + str3 + str + str3 + i + str3 + str2 + ".webp";
        }
        String str4 = File.separator;
        String lowerCase = model.c.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return "buds-assets" + str4 + str + str4 + lowerCase + str4 + str2 + ".webp";
    }

    public static String i(MODEL model, int i, IMAGE image) {
        model.getClass();
        image.getClass();
        if (model.d) {
            return null;
        }
        return b + "buds-assets/" + model.b + "/" + i + "/" + image.f + ".webp";
    }

    public static String j(Context context, String str, String str2, boolean z) {
        MODEL modelB;
        Integer numD0;
        if (str == null || str.length() == 0) {
            modelB = MODEL.e;
        } else {
            MODEL model = MODEL.e;
            modelB = MODEL.Companion.b(str, 6, null);
        }
        int iIntValue = 0;
        if (str2 != null && str2.length() != 0 && (numD0 = StringsKt.d0(str2)) != null) {
            iIntValue = numD0.intValue();
        }
        modelB.getClass();
        String str3 = z ? "dark.svg" : "light.svg";
        File file = new File(e(context, modelB, iIntValue), str3);
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            absolutePath.getClass();
            return absolutePath;
        }
        StringBuilder sbQ = e3.q("buds-assets/", iIntValue, modelB.b, "/", "/");
        sbQ.append(str3);
        String string = sbQ.toString();
        AssetManager assets = context.getAssets();
        assets.getClass();
        if (b(assets, string)) {
            return "file:///android_asset/".concat(string);
        }
        return b + string;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060 A[Catch: all -> 0x005d, TryCatch #1 {all -> 0x005d, blocks: (B:4:0x0005, B:6:0x0028, B:8:0x0032, B:14:0x003b, B:17:0x0060, B:18:0x0087, B:20:0x008d, B:21:0x00bc, B:22:0x00c4, B:24:0x00ca, B:25:0x00ff, B:26:0x010f, B:28:0x0115), top: B:37:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x008d A[Catch: all -> 0x005d, LOOP:0: B:18:0x0087->B:20:0x008d, LOOP_END, TryCatch #1 {all -> 0x005d, blocks: (B:4:0x0005, B:6:0x0028, B:8:0x0032, B:14:0x003b, B:17:0x0060, B:18:0x0087, B:20:0x008d, B:21:0x00bc, B:22:0x00c4, B:24:0x00ca, B:25:0x00ff, B:26:0x010f, B:28:0x0115), top: B:37:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00ca A[Catch: all -> 0x005d, LOOP:1: B:22:0x00c4->B:24:0x00ca, LOOP_END, TryCatch #1 {all -> 0x005d, blocks: (B:4:0x0005, B:6:0x0028, B:8:0x0032, B:14:0x003b, B:17:0x0060, B:18:0x0087, B:20:0x008d, B:21:0x00bc, B:22:0x00c4, B:24:0x00ca, B:25:0x00ff, B:26:0x010f, B:28:0x0115), top: B:37:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0115 A[Catch: all -> 0x005d, LOOP:2: B:26:0x010f->B:28:0x0115, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x005d, blocks: (B:4:0x0005, B:6:0x0028, B:8:0x0032, B:14:0x003b, B:17:0x0060, B:18:0x0087, B:20:0x008d, B:21:0x00bc, B:22:0x00c4, B:24:0x00ca, B:25:0x00ff, B:26:0x010f, B:28:0x0115), top: B:37:0x0005 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0060, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x008d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x00ca, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x0115, please report this as an issue */
    public final synchronized void k(Context context, MODEL model, int i) {
        ImageLoader imageLoaderA;
        Iterator it;
        Iterator it2;
        try {
            context.getClass();
            model.getClass();
            String str = File.separator;
            try {
                String[] list = context.getAssets().list("buds-assets" + str + model.b + str + i);
                if (list == null) {
                    Log.d(c, "preloadAssets for : model:" + model.b + " color:" + i);
                    imageLoaderA = SingletonImageLoader.a(context);
                    it = ((AbstractList) IMAGE.n).iterator();
                    while (it.hasNext()) {
                        String strI = i(model, i, (IMAGE) it.next());
                        Log.d(c, "preloadAssetsIfRequired: load image : " + strI);
                        ImageRequest.Builder builder = new ImageRequest.Builder(context);
                        builder.c = strI;
                        imageLoaderA.a(builder.a());
                    }
                    it2 = ((AbstractList) ANIMATION.n).iterator();
                    while (it2.hasNext()) {
                        String strD = d(model, i, (ANIMATION) it2.next());
                        Log.d(c, "preloadAssetsIfRequired: load Animation : " + strD);
                        LottieTask lottieTaskF = LottieCompositionFactory.f(context, strD);
                        lottieTaskF.b(new h1(0));
                        lottieTaskF.a(new h1(1));
                    }
                    for (String str2 : CollectionsKt.H("light.svg", "dark.svg")) {
                        String str3 = b + "buds-assets/" + model.b + "/" + i + "/" + str2;
                        Log.d(c, "preloadAssetsIfRequired: load svg : " + str3);
                        ImageRequest.Builder builder2 = new ImageRequest.Builder(context);
                        builder2.c = str3;
                        imageLoaderA.a(builder2.a());
                    }
                } else if (!(list.length == 0)) {
                    Log.d(c, "preloadAssetsIfRequired: model:" + model.b + " color:" + i + "; assets already preloaded ");
                } else {
                    Log.d(c, "preloadAssets for : model:" + model.b + " color:" + i);
                    imageLoaderA = SingletonImageLoader.a(context);
                    it = ((AbstractList) IMAGE.n).iterator();
                    while (it.hasNext()) {
                        String strI2 = i(model, i, (IMAGE) it.next());
                        Log.d(c, "preloadAssetsIfRequired: load image : " + strI2);
                        ImageRequest.Builder builder3 = new ImageRequest.Builder(context);
                        builder3.c = strI2;
                        imageLoaderA.a(builder3.a());
                    }
                    it2 = ((AbstractList) ANIMATION.n).iterator();
                    while (it2.hasNext()) {
                        String strD2 = d(model, i, (ANIMATION) it2.next());
                        Log.d(c, "preloadAssetsIfRequired: load Animation : " + strD2);
                        LottieTask lottieTaskF2 = LottieCompositionFactory.f(context, strD2);
                        lottieTaskF2.b(new h1(0));
                        lottieTaskF2.a(new h1(1));
                    }
                    while (r1.hasNext()) {
                        String str4 = b + "buds-assets/" + model.b + "/" + i + "/" + str2;
                        Log.d(c, "preloadAssetsIfRequired: load svg : " + str4);
                        ImageRequest.Builder builder4 = new ImageRequest.Builder(context);
                        builder4.c = str4;
                        imageLoaderA.a(builder4.a());
                    }
                }
            } catch (IOException unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
