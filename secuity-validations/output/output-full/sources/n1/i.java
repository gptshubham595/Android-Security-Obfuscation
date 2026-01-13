package n1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends ReplacementSpan {

    /* renamed from: d, reason: collision with root package name */
    public Paint.FontMetricsInt f2332d;

    /* renamed from: e, reason: collision with root package name */
    public int f2333e;

    /* renamed from: f, reason: collision with root package name */
    public int f2334f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2335g;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f2332d;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        p3.g.i("fontMetrics");
        throw null;
    }

    public final int b() {
        if (!this.f2335g) {
            q1.a.b("PlaceholderSpan is not laid out yet.");
        }
        return this.f2334f;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        this.f2335g = true;
        paint.getTextSize();
        this.f2332d = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            q1.a.a("Invalid fontMetrics: line height can not be negative.");
        }
        this.f2333e = (int) Math.ceil(0.0f);
        this.f2334f = (int) Math.ceil(0.0f);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            if (fontMetricsInt.ascent > (-b())) {
                fontMetricsInt.ascent = -b();
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        if (!this.f2335g) {
            q1.a.b("PlaceholderSpan is not laid out yet.");
        }
        return this.f2333e;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f4, int i6, int i7, int i8, Paint paint) {
    }
}
