package p1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j extends ReplacementSpan {

    /* renamed from: w, reason: collision with root package name */
    public static final a f4115w = new a(null);

    /* renamed from: x, reason: collision with root package name */
    public static final int f4116x = 8;

    /* renamed from: m, reason: collision with root package name */
    private final float f4117m;

    /* renamed from: n, reason: collision with root package name */
    private final int f4118n;

    /* renamed from: o, reason: collision with root package name */
    private final float f4119o;

    /* renamed from: p, reason: collision with root package name */
    private final int f4120p;

    /* renamed from: q, reason: collision with root package name */
    private final float f4121q;

    /* renamed from: r, reason: collision with root package name */
    private final int f4122r;

    /* renamed from: s, reason: collision with root package name */
    private Paint.FontMetricsInt f4123s;

    /* renamed from: t, reason: collision with root package name */
    private int f4124t;

    /* renamed from: u, reason: collision with root package name */
    private int f4125u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4126v;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f4123s;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        v3.n.o("fontMetrics");
        return null;
    }

    public final int b() {
        if (!this.f4126v) {
            s1.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f4125u;
    }

    public final int c() {
        return this.f4122r;
    }

    public final int d() {
        if (!this.f4126v) {
            s1.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f4124t;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i5, int i6, Paint.FontMetricsInt fontMetricsInt) {
        float f5;
        int iA;
        this.f4126v = true;
        float textSize = paint.getTextSize();
        this.f4123s = paint.getFontMetricsInt();
        if (!(a().descent > a().ascent)) {
            s1.a.a("Invalid fontMetrics: line height can not be negative.");
        }
        int i7 = this.f4118n;
        if (i7 == 0) {
            f5 = this.f4117m * this.f4121q;
        } else {
            if (i7 != 1) {
                s1.a.b("Unsupported unit.");
                throw new i3.f();
            }
            f5 = this.f4117m * textSize;
        }
        this.f4124t = k.a(f5);
        int i8 = this.f4120p;
        if (i8 == 0) {
            iA = k.a(this.f4119o * this.f4121q);
        } else {
            if (i8 != 1) {
                s1.a.b("Unsupported unit.");
                throw new i3.f();
            }
            iA = k.a(this.f4119o * textSize);
        }
        this.f4125u = iA;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            switch (this.f4122r) {
                case 0:
                    if (fontMetricsInt.ascent > (-b())) {
                        fontMetricsInt.ascent = -b();
                        break;
                    }
                    break;
                case 1:
                case 4:
                    if (fontMetricsInt.ascent + b() > fontMetricsInt.descent) {
                        fontMetricsInt.descent = fontMetricsInt.ascent + b();
                        break;
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - b();
                        break;
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < b()) {
                        int iB = fontMetricsInt.ascent - ((b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iB;
                        fontMetricsInt.descent = iB + b();
                        break;
                    }
                    break;
                default:
                    s1.a.a("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return d();
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i5, int i6, float f5, int i7, int i8, int i9, Paint paint) {
    }
}
