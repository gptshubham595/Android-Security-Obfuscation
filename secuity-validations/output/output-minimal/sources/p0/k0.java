package p0;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import p0.w1;
import p0.x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k0 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4027a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f4028b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f4029c;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4027a = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f4028b = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f4029c = iArr3;
        }
    }

    public static final k1 a() {
        return new androidx.compose.ui.graphics.b();
    }

    public static final k1 b(Paint paint) {
        return new androidx.compose.ui.graphics.b(paint);
    }

    public static final float c(Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    public static final long d(Paint paint) {
        return z0.b(paint.getColor());
    }

    public static final int e(Paint paint) {
        return !paint.isFilterBitmap() ? b1.f4001a.b() : b1.f4001a.a();
    }

    public static final int f(Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i5 = strokeCap == null ? -1 : a.f4028b[strokeCap.ordinal()];
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? w1.f4071a.a() : w1.f4071a.c() : w1.f4071a.b() : w1.f4071a.a();
    }

    public static final int g(Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i5 = strokeJoin == null ? -1 : a.f4029c[strokeJoin.ordinal()];
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? x1.f4090a.b() : x1.f4090a.c() : x1.f4090a.a() : x1.f4090a.b();
    }

    public static final float h(Paint paint) {
        return paint.getStrokeMiter();
    }

    public static final float i(Paint paint) {
        return paint.getStrokeWidth();
    }

    public static final Paint j() {
        return new Paint(7);
    }

    public static final void k(Paint paint, float f5) {
        paint.setAlpha((int) Math.rint(f5 * 255.0f));
    }

    public static final void l(Paint paint, int i5) {
        if (Build.VERSION.SDK_INT >= 29) {
            b2.f4006a.a(paint, i5);
        } else {
            paint.setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.a.b(i5)));
        }
    }

    public static final void m(Paint paint, long j5) {
        paint.setColor(z0.i(j5));
    }

    public static final void n(Paint paint, y0 y0Var) {
        paint.setColorFilter(null);
    }

    public static final void o(Paint paint, int i5) {
        paint.setFilterBitmap(!b1.d(i5, b1.f4001a.b()));
    }

    public static final void p(Paint paint, n1 n1Var) {
        e.b.a(n1Var);
        paint.setPathEffect(null);
    }

    public static final void q(Paint paint, Shader shader) {
        paint.setShader(shader);
    }

    public static final void r(Paint paint, int i5) {
        w1.a aVar = w1.f4071a;
        paint.setStrokeCap(w1.e(i5, aVar.c()) ? Paint.Cap.SQUARE : w1.e(i5, aVar.b()) ? Paint.Cap.ROUND : w1.e(i5, aVar.a()) ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    public static final void s(Paint paint, int i5) {
        x1.a aVar = x1.f4090a;
        paint.setStrokeJoin(x1.e(i5, aVar.b()) ? Paint.Join.MITER : x1.e(i5, aVar.a()) ? Paint.Join.BEVEL : x1.e(i5, aVar.c()) ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public static final void t(Paint paint, float f5) {
        paint.setStrokeMiter(f5);
    }

    public static final void u(Paint paint, float f5) {
        paint.setStrokeWidth(f5);
    }

    public static final void v(Paint paint, int i5) {
        paint.setStyle(l1.d(i5, l1.f4033a.b()) ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
