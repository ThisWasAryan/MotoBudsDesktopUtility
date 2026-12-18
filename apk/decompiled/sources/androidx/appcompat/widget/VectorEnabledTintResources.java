package androidx.appcompat.widget;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.ResourcesCompat;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class VectorEnabledTintResources extends ResourcesWrapper {
    public static final /* synthetic */ int a = 0;

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final XmlResourceParser getAnimation(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final boolean getBoolean(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final int getColor(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final ColorStateList getColorStateList(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final Configuration getConfiguration() {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final float getDimension(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final int getDimensionPixelOffset(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final int getDimensionPixelSize(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final DisplayMetrics getDisplayMetrics() {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final Drawable getDrawable(int i, Resources.Theme theme) {
        return ResourcesCompat.b(null, i, theme);
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final Drawable getDrawableForDensity(int i, int i2, Resources.Theme theme) {
        return ResourcesCompat.c(null, i, i2, theme);
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final float getFraction(int i, int i2, int i3) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final int getIdentifier(String str, String str2, String str3) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final int[] getIntArray(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final int getInteger(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final XmlResourceParser getLayout(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final Movie getMovie(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final String getQuantityString(int i, int i2, Object[] objArr) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final CharSequence getQuantityText(int i, int i2) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final String getResourceEntryName(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final String getResourceName(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final String getResourcePackageName(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final String getResourceTypeName(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final String getString(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final String[] getStringArray(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final CharSequence getText(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final CharSequence[] getTextArray(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final XmlResourceParser getXml(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final TypedArray obtainTypedArray(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final InputStream openRawResource(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final AssetFileDescriptor openRawResourceFd(int i) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final String getQuantityString(int i, int i2) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final String getString(int i, Object[] objArr) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final CharSequence getText(int i, CharSequence charSequence) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final InputStream openRawResource(int i, TypedValue typedValue) {
        throw null;
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public final Drawable getDrawable(int i) {
        throw null;
    }
}
