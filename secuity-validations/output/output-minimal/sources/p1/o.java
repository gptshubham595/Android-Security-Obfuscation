package p1;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o extends MetricAffectingSpan {

    /* renamed from: m, reason: collision with root package name */
    private final Typeface f4134m;

    public o(Typeface typeface) {
        this.f4134m = typeface;
    }

    private final void a(Paint paint) {
        paint.setTypeface(this.f4134m);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }
}
