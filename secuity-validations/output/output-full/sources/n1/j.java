package n1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final int f2336a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2337b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2338c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2339d;

    public j(int i4, float f4, float f5, float f6) {
        this.f2336a = i4;
        this.f2337b = f4;
        this.f2338c = f5;
        this.f2339d = f6;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f2339d, this.f2337b, this.f2338c, this.f2336a);
    }
}
