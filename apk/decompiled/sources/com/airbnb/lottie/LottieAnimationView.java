package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import defpackage.d9;
import defpackage.e8;
import defpackage.e9;
import defpackage.f8;
import defpackage.h1;
import defpackage.j;
import defpackage.l;
import defpackage.y3;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final h1 w = new h1(2);
    public final LottieListener i;
    public final LottieListener j;
    public LottieListener k;
    public int l;
    public final LottieDrawable m;
    public String n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final HashSet s;
    public final HashSet t;
    public LottieTask u;
    public LottieComposition v;

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 extends LottieValueCallback<Object> {
        @Override // com.airbnb.lottie.value.LottieValueCallback
        public final Object a(LottieFrameInfo lottieFrameInfo) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public String f;
        public int g;
        public float h;
        public boolean i;
        public String j;
        public int k;
        public int l;

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f = parcel.readString();
                savedState.h = parcel.readFloat();
                savedState.i = parcel.readInt() == 1;
                savedState.j = parcel.readString();
                savedState.k = parcel.readInt();
                savedState.l = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f);
            parcel.writeFloat(this.h);
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeString(this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class UserActionTaken {
        public static final UserActionTaken f;
        public static final UserActionTaken g;
        public static final UserActionTaken h;
        public static final UserActionTaken i;
        public static final UserActionTaken j;
        public static final UserActionTaken k;
        public static final /* synthetic */ UserActionTaken[] l;

        static {
            UserActionTaken userActionTaken = new UserActionTaken("SET_ANIMATION", 0);
            f = userActionTaken;
            UserActionTaken userActionTaken2 = new UserActionTaken("SET_PROGRESS", 1);
            g = userActionTaken2;
            UserActionTaken userActionTaken3 = new UserActionTaken("SET_REPEAT_MODE", 2);
            h = userActionTaken3;
            UserActionTaken userActionTaken4 = new UserActionTaken("SET_REPEAT_COUNT", 3);
            i = userActionTaken4;
            UserActionTaken userActionTaken5 = new UserActionTaken("SET_IMAGE_ASSETS", 4);
            j = userActionTaken5;
            UserActionTaken userActionTaken6 = new UserActionTaken("PLAY_OPTION", 5);
            k = userActionTaken6;
            l = new UserActionTaken[]{userActionTaken, userActionTaken2, userActionTaken3, userActionTaken4, userActionTaken5, userActionTaken6};
        }

        public static UserActionTaken valueOf(String str) {
            return (UserActionTaken) Enum.valueOf(UserActionTaken.class, str);
        }

        public static UserActionTaken[] values() {
            return (UserActionTaken[]) l.clone();
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.i = new d9(this, 0);
        this.j = new LottieListener<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                int i = lottieAnimationView.l;
                if (i != 0) {
                    lottieAnimationView.setImageResource(i);
                }
                LottieListener lottieListener = lottieAnimationView.k;
                if (lottieListener == null) {
                    lottieListener = LottieAnimationView.w;
                }
                lottieListener.onResult(th);
            }
        };
        this.l = 0;
        this.m = new LottieDrawable();
        this.p = false;
        this.q = false;
        this.r = true;
        this.s = new HashSet();
        this.t = new HashSet();
        d(null, com.motorola.motobuds.R.attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(LottieTask<LottieComposition> lottieTask) {
        this.s.add(UserActionTaken.f);
        this.v = null;
        this.m.d();
        c();
        lottieTask.b(this.i);
        lottieTask.a(this.j);
        this.u = lottieTask;
    }

    public final void c() {
        LottieTask lottieTask = this.u;
        if (lottieTask != null) {
            LottieListener lottieListener = this.i;
            synchronized (lottieTask) {
                lottieTask.a.remove(lottieListener);
            }
            LottieTask lottieTask2 = this.u;
            LottieListener lottieListener2 = this.j;
            synchronized (lottieTask2) {
                lottieTask2.b.remove(lottieListener2);
            }
        }
    }

    public final void d(AttributeSet attributeSet, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.a, i, 0);
        this.r = typedArrayObtainStyledAttributes.getBoolean(1, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(6);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(16);
        if (zHasValue && zHasValue2) {
            j.x("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            return;
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(11, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(6);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(16)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(5, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            this.q = true;
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(9, false);
        LottieDrawable lottieDrawable = this.m;
        if (z) {
            lottieDrawable.g.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(14, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(13, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(15, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(2, true));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(8));
        setProgress(typedArrayObtainStyledAttributes.getFloat(10, 0.0f));
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        if (lottieDrawable.s != z2) {
            lottieDrawable.s = z2;
            if (lottieDrawable.f != null) {
                lottieDrawable.c();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            lottieDrawable.a(new KeyPath("**"), LottieProperty.F, new LottieValueCallback(new SimpleColorFilter(ContextCompat.d(getContext(), typedArrayObtainStyledAttributes.getResourceId(3, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            int i2 = typedArrayObtainStyledAttributes.getInt(12, 0);
            if (i2 >= RenderMode.values().length) {
                i2 = 0;
            }
            setRenderMode(RenderMode.values()[i2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(7, false));
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        ThreadLocal threadLocal = Utils.a;
        lottieDrawable.h = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    public final void e() {
        this.s.add(UserActionTaken.k);
        this.m.i();
    }

    public boolean getClipToCompositionBounds() {
        return this.m.u;
    }

    @Nullable
    public LottieComposition getComposition() {
        return this.v;
    }

    public long getDuration() {
        LottieComposition lottieComposition = this.v;
        if (lottieComposition != null) {
            return (long) lottieComposition.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.m.g.k;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.m.n;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.m.t;
    }

    public float getMaxFrame() {
        return this.m.g.d();
    }

    public float getMinFrame() {
        return this.m.g.f();
    }

    @Nullable
    public PerformanceTracker getPerformanceTracker() {
        LottieComposition lottieComposition = this.m.f;
        if (lottieComposition != null) {
            return lottieComposition.a;
        }
        return null;
    }

    @FloatRange
    public float getProgress() {
        return this.m.g.c();
    }

    public RenderMode getRenderMode() {
        return this.m.B ? RenderMode.h : RenderMode.g;
    }

    public int getRepeatCount() {
        return this.m.g.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.m.g.getRepeatMode();
    }

    public float getSpeed() {
        return this.m.g.h;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof LottieDrawable) {
            boolean z = ((LottieDrawable) drawable).B;
            RenderMode renderMode = RenderMode.h;
            if ((z ? renderMode : RenderMode.g) == renderMode) {
                this.m.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.m;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.q) {
            return;
        }
        this.m.i();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.n = savedState.f;
        HashSet hashSet = this.s;
        UserActionTaken userActionTaken = UserActionTaken.f;
        if (!hashSet.contains(userActionTaken) && !TextUtils.isEmpty(this.n)) {
            setAnimation(this.n);
        }
        this.o = savedState.g;
        if (!hashSet.contains(userActionTaken) && (i = this.o) != 0) {
            setAnimation(i);
        }
        if (!hashSet.contains(UserActionTaken.g)) {
            setProgress(savedState.h);
        }
        if (!hashSet.contains(UserActionTaken.k) && savedState.i) {
            e();
        }
        if (!hashSet.contains(UserActionTaken.j)) {
            setImageAssetsFolder(savedState.j);
        }
        if (!hashSet.contains(UserActionTaken.h)) {
            setRepeatMode(savedState.k);
        }
        if (hashSet.contains(UserActionTaken.i)) {
            return;
        }
        setRepeatCount(savedState.l);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f = this.n;
        savedState.g = this.o;
        LottieDrawable lottieDrawable = this.m;
        LottieValueAnimator lottieValueAnimator = lottieDrawable.g;
        LottieValueAnimator lottieValueAnimator2 = lottieDrawable.g;
        savedState.h = lottieValueAnimator.c();
        if (lottieDrawable.isVisible()) {
            z = lottieValueAnimator2.p;
        } else {
            LottieDrawable.OnVisibleAction onVisibleAction = lottieDrawable.k;
            z = onVisibleAction == LottieDrawable.OnVisibleAction.g || onVisibleAction == LottieDrawable.OnVisibleAction.h;
        }
        savedState.i = z;
        savedState.j = lottieDrawable.n;
        savedState.k = lottieValueAnimator2.getRepeatMode();
        savedState.l = lottieValueAnimator2.getRepeatCount();
        return savedState;
    }

    public void setAnimation(@RawRes final int i) {
        LottieTask<LottieComposition> lottieTaskA;
        this.o = i;
        final String str = null;
        this.n = null;
        if (isInEditMode()) {
            lottieTaskA = new LottieTask<>(new f8(i, 1, this), true);
        } else if (this.r) {
            Context context = getContext();
            final String strI = LottieCompositionFactory.i(context, i);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            lottieTaskA = LottieCompositionFactory.a(strI, new Callable() { // from class: g9
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    HashMap map = LottieCompositionFactory.a;
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        context2 = applicationContext;
                    }
                    return LottieCompositionFactory.e(i, context2, strI);
                }
            });
        } else {
            Context context2 = getContext();
            HashMap map = LottieCompositionFactory.a;
            final WeakReference weakReference2 = new WeakReference(context2);
            final Context applicationContext2 = context2.getApplicationContext();
            lottieTaskA = LottieCompositionFactory.a(null, new Callable() { // from class: g9
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    HashMap map2 = LottieCompositionFactory.a;
                    Context context3 = (Context) weakReference2.get();
                    if (context3 == null) {
                        context3 = applicationContext2;
                    }
                    return LottieCompositionFactory.e(i, context3, str);
                }
            });
        }
        setCompositionTask(lottieTaskA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setCompositionTask(LottieCompositionFactory.a(null, new e8(1, new ByteArrayInputStream(str.getBytes()))));
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.r ? LottieCompositionFactory.f(getContext(), str) : LottieCompositionFactory.a(null, new a(getContext(), str, null)));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.m.z = z;
    }

    public void setCacheComposition(boolean z) {
        this.r = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        LottieDrawable lottieDrawable = this.m;
        if (z != lottieDrawable.u) {
            lottieDrawable.u = z;
            CompositionLayer compositionLayer = lottieDrawable.v;
            if (compositionLayer != null) {
                compositionLayer.H = z;
            }
            lottieDrawable.invalidateSelf();
        }
    }

    public void setComposition(@NonNull LottieComposition lottieComposition) {
        LottieDrawable lottieDrawable = this.m;
        lottieDrawable.setCallback(this);
        this.v = lottieComposition;
        boolean z = true;
        this.p = true;
        ArrayList arrayList = lottieDrawable.l;
        LottieValueAnimator lottieValueAnimator = lottieDrawable.g;
        if (lottieDrawable.f == lottieComposition) {
            z = false;
        } else {
            lottieDrawable.O = true;
            lottieDrawable.d();
            lottieDrawable.f = lottieComposition;
            lottieDrawable.c();
            boolean z2 = lottieValueAnimator.o == null;
            lottieValueAnimator.o = lottieComposition;
            if (z2) {
                lottieValueAnimator.k((int) Math.max(lottieValueAnimator.m, lottieComposition.k), (int) Math.min(lottieValueAnimator.n, lottieComposition.l));
            } else {
                lottieValueAnimator.k((int) lottieComposition.k, (int) lottieComposition.l);
            }
            float f = lottieValueAnimator.k;
            lottieValueAnimator.k = 0.0f;
            lottieValueAnimator.j((int) f);
            lottieValueAnimator.b();
            lottieDrawable.r(lottieValueAnimator.getAnimatedFraction());
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                LottieDrawable.LazyCompositionTask lazyCompositionTask = (LottieDrawable.LazyCompositionTask) it.next();
                if (lazyCompositionTask != null) {
                    lazyCompositionTask.run();
                }
                it.remove();
            }
            arrayList.clear();
            lottieComposition.a.a = lottieDrawable.x;
            lottieDrawable.e();
            Drawable.Callback callback = lottieDrawable.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(lottieDrawable);
            }
        }
        this.p = false;
        if (getDrawable() != lottieDrawable || z) {
            if (!z) {
                boolean z3 = lottieValueAnimator != null ? lottieValueAnimator.p : false;
                setImageDrawable(null);
                setImageDrawable(lottieDrawable);
                if (z3) {
                    lottieDrawable.k();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.t.iterator();
            while (it2.hasNext()) {
                ((LottieOnCompositionLoadedListener) it2.next()).a();
            }
        }
    }

    public void setFailureListener(@Nullable LottieListener<Throwable> lottieListener) {
        this.k = lottieListener;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.l = i;
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        this.m.q = fontAssetDelegate;
    }

    public void setFrame(int i) {
        this.m.l(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.m.i = z;
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        LottieDrawable lottieDrawable = this.m;
        lottieDrawable.o = imageAssetDelegate;
        ImageAssetManager imageAssetManager = lottieDrawable.m;
        if (imageAssetManager != null) {
            imageAssetManager.c = imageAssetDelegate;
        }
    }

    public void setImageAssetsFolder(String str) {
        this.m.n = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        c();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        c();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        c();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.m.t = z;
    }

    public void setMaxFrame(int i) {
        this.m.m(i);
    }

    public void setMaxProgress(@FloatRange float f) {
        LottieDrawable lottieDrawable = this.m;
        LottieComposition lottieComposition = lottieDrawable.f;
        if (lottieComposition == null) {
            lottieDrawable.l.add(new c(lottieDrawable, f, 0));
        } else {
            lottieDrawable.m((int) MiscUtils.d(lottieComposition.k, lottieComposition.l, f));
        }
    }

    public void setMinAndMaxFrame(String str) {
        this.m.o(str);
    }

    public void setMinFrame(int i) {
        this.m.p(i);
    }

    public void setMinProgress(float f) {
        LottieDrawable lottieDrawable = this.m;
        LottieComposition lottieComposition = lottieDrawable.f;
        if (lottieComposition == null) {
            lottieDrawable.l.add(new c(lottieDrawable, f, 1));
        } else {
            lottieDrawable.p((int) MiscUtils.d(lottieComposition.k, lottieComposition.l, f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z) {
        LottieDrawable lottieDrawable = this.m;
        if (lottieDrawable.y == z) {
            return;
        }
        lottieDrawable.y = z;
        CompositionLayer compositionLayer = lottieDrawable.v;
        if (compositionLayer != null) {
            compositionLayer.r(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        LottieDrawable lottieDrawable = this.m;
        lottieDrawable.x = z;
        LottieComposition lottieComposition = lottieDrawable.f;
        if (lottieComposition != null) {
            lottieComposition.a.a = z;
        }
    }

    public void setProgress(@FloatRange float f) {
        this.s.add(UserActionTaken.g);
        this.m.r(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        LottieDrawable lottieDrawable = this.m;
        lottieDrawable.A = renderMode;
        lottieDrawable.e();
    }

    public void setRepeatCount(int i) {
        this.s.add(UserActionTaken.i);
        this.m.g.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.s.add(UserActionTaken.h);
        this.m.g.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.m.j = z;
    }

    public void setSpeed(float f) {
        this.m.g.h = f;
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.m.r = textDelegate;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019  */
    /* JADX WARN: Code duplicated, block: B:18:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        LottieValueAnimator lottieValueAnimator;
        LottieDrawable lottieDrawable2;
        boolean z = this.p;
        if (!z && drawable == (lottieDrawable2 = this.m)) {
            LottieValueAnimator lottieValueAnimator2 = lottieDrawable2.g;
            if (lottieValueAnimator2 == null ? false : lottieValueAnimator2.p) {
                this.q = false;
                lottieDrawable2.h();
            } else if (!z) {
                lottieDrawable = (LottieDrawable) drawable;
                lottieValueAnimator = lottieDrawable.g;
                if (lottieValueAnimator != null ? lottieValueAnimator.p : false) {
                    lottieDrawable.h();
                }
            }
        } else if (!z && (drawable instanceof LottieDrawable)) {
            lottieDrawable = (LottieDrawable) drawable;
            lottieValueAnimator = lottieDrawable.g;
            if (lottieValueAnimator != null ? lottieValueAnimator.p : false) {
                lottieDrawable.h();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.m.n(str);
    }

    public void setMinFrame(String str) {
        this.m.q(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new d9(this, 0);
        this.j = new LottieListener<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                int i = lottieAnimationView.l;
                if (i != 0) {
                    lottieAnimationView.setImageResource(i);
                }
                LottieListener lottieListener = lottieAnimationView.k;
                if (lottieListener == null) {
                    lottieListener = LottieAnimationView.w;
                }
                lottieListener.onResult(th);
            }
        };
        this.l = 0;
        this.m = new LottieDrawable();
        this.p = false;
        this.q = false;
        this.r = true;
        this.s = new HashSet();
        this.t = new HashSet();
        d(attributeSet, com.motorola.motobuds.R.attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new d9(this, 0);
        this.j = new LottieListener<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                int i2 = lottieAnimationView.l;
                if (i2 != 0) {
                    lottieAnimationView.setImageResource(i2);
                }
                LottieListener lottieListener = lottieAnimationView.k;
                if (lottieListener == null) {
                    lottieListener = LottieAnimationView.w;
                }
                lottieListener.onResult(th);
            }
        };
        this.l = 0;
        this.m = new LottieDrawable();
        this.p = false;
        this.q = false;
        this.r = true;
        this.s = new HashSet();
        this.t = new HashSet();
        d(attributeSet, i);
    }

    public void setAnimation(String str) {
        LottieTask<LottieComposition> lottieTaskA;
        this.n = str;
        this.o = 0;
        if (isInEditMode()) {
            lottieTaskA = new LottieTask<>(new y3(this, 1, str), true);
        } else if (this.r) {
            Context context = getContext();
            HashMap map = LottieCompositionFactory.a;
            String strJ = l.j("asset_", str);
            lottieTaskA = LottieCompositionFactory.a(strJ, new e9(context.getApplicationContext(), str, strJ));
        } else {
            Context context2 = getContext();
            HashMap map2 = LottieCompositionFactory.a;
            lottieTaskA = LottieCompositionFactory.a(null, new e9(context2.getApplicationContext(), str, (String) null));
        }
        setCompositionTask(lottieTaskA);
    }
}
