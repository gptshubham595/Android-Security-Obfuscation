package p1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    private final int f4127a;

    /* renamed from: b, reason: collision with root package name */
    private final float f4128b;

    /* renamed from: c, reason: collision with root package name */
    private final float f4129c;

    /* renamed from: d, reason: collision with root package name */
    private final float f4130d;

    public l(int i5, float f5, float f6, float f7) {
        this.f4127a = i5;
        this.f4128b = f5;
        this.f4129c = f6;
        this.f4130d = f7;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f4130d, this.f4128b, this.f4129c, this.f4127a);
    }
}
