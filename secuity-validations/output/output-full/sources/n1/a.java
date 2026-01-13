package n1;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends MetricAffectingSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2312d;

    /* renamed from: e, reason: collision with root package name */
    public final float f2313e;

    public /* synthetic */ a(float f4, int i4) {
        this.f2312d = i4;
        this.f2313e = f4;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f2312d) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f2313e);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f2313e);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f2312d) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f2313e);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f2313e);
                break;
        }
    }
}
