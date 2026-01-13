package s0;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import p0.s1;
import p0.x0;
import s0.b;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j0 implements d {
    public static final b K = new b(null);
    private static final boolean L = !v0.f4867a.a();
    private static final Canvas M = new a();
    private float A;
    private float B;
    private float C;
    private float D;
    private long E;
    private long F;
    private float G;
    private float H;
    private float I;
    private final boolean J;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.compose.ui.graphics.layer.view.a f4834b;

    /* renamed from: c, reason: collision with root package name */
    private final long f4835c;

    /* renamed from: d, reason: collision with root package name */
    private final p0.r0 f4836d;

    /* renamed from: e, reason: collision with root package name */
    private final w0 f4837e;

    /* renamed from: f, reason: collision with root package name */
    private final Resources f4838f;

    /* renamed from: g, reason: collision with root package name */
    private final Rect f4839g;

    /* renamed from: h, reason: collision with root package name */
    private Paint f4840h;

    /* renamed from: i, reason: collision with root package name */
    private final Picture f4841i;

    /* renamed from: j, reason: collision with root package name */
    private final r0.a f4842j;

    /* renamed from: k, reason: collision with root package name */
    private final p0.r0 f4843k;

    /* renamed from: l, reason: collision with root package name */
    private int f4844l;

    /* renamed from: m, reason: collision with root package name */
    private int f4845m;

    /* renamed from: n, reason: collision with root package name */
    private long f4846n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4847o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4848p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f4849q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f4850r;

    /* renamed from: s, reason: collision with root package name */
    private final long f4851s;

    /* renamed from: t, reason: collision with root package name */
    private int f4852t;

    /* renamed from: u, reason: collision with root package name */
    private p0.y0 f4853u;

    /* renamed from: v, reason: collision with root package name */
    private int f4854v;

    /* renamed from: w, reason: collision with root package name */
    private float f4855w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f4856x;

    /* renamed from: y, reason: collision with root package name */
    private long f4857y;

    /* renamed from: z, reason: collision with root package name */
    private float f4858z;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends Canvas {
        a() {
        }

        @Override // android.graphics.Canvas
        public boolean isHardwareAccelerated() {
            return true;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        private b() {
        }
    }

    public j0(androidx.compose.ui.graphics.layer.view.a aVar, long j5, p0.r0 r0Var, r0.a aVar2) {
        this.f4834b = aVar;
        this.f4835c = j5;
        this.f4836d = r0Var;
        w0 w0Var = new w0(aVar, r0Var, aVar2);
        this.f4837e = w0Var;
        this.f4838f = aVar.getResources();
        this.f4839g = new Rect();
        boolean z4 = L;
        this.f4841i = z4 ? new Picture() : null;
        this.f4842j = z4 ? new r0.a() : null;
        this.f4843k = z4 ? new p0.r0() : null;
        aVar.addView(w0Var);
        w0Var.setClipBounds(null);
        this.f4846n = y1.q.f6141b.a();
        this.f4848p = true;
        this.f4851s = View.generateViewId();
        this.f4852t = androidx.compose.ui.graphics.c.f254a.B();
        this.f4854v = s0.b.f4747a.a();
        this.f4855w = 1.0f;
        this.f4857y = o0.f.f3816b.c();
        this.f4858z = 1.0f;
        this.A = 1.0f;
        x0.a aVar3 = p0.x0.f4075b;
        this.E = aVar3.a();
        this.F = aVar3.a();
        this.J = z4;
    }

    private final void R(int i5) {
        w0 w0Var = this.f4837e;
        b.a aVar = s0.b.f4747a;
        boolean z4 = true;
        if (s0.b.e(i5, aVar.c())) {
            this.f4837e.setLayerType(2, this.f4840h);
        } else if (s0.b.e(i5, aVar.b())) {
            this.f4837e.setLayerType(0, this.f4840h);
            z4 = false;
        } else {
            this.f4837e.setLayerType(0, this.f4840h);
        }
        w0Var.setCanUseCompositingLayer$ui_graphics_release(z4);
    }

    private final Paint T() {
        Paint paint = this.f4840h;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f4840h = paint2;
        return paint2;
    }

    private final void U() {
        try {
            p0.r0 r0Var = this.f4836d;
            Canvas canvas = M;
            Canvas canvasO = r0Var.a().o();
            r0Var.a().p(canvas);
            p0.d0 d0VarA = r0Var.a();
            androidx.compose.ui.graphics.layer.view.a aVar = this.f4834b;
            w0 w0Var = this.f4837e;
            aVar.a(d0VarA, w0Var, w0Var.getDrawingTime());
            r0Var.a().p(canvasO);
        } catch (ClassCastException unused) {
        }
    }

    private final boolean V() {
        return s0.b.e(H(), s0.b.f4747a.c()) || W();
    }

    private final boolean W() {
        if (!androidx.compose.ui.graphics.c.E(s(), androidx.compose.ui.graphics.c.f254a.B())) {
            return true;
        }
        m();
        return false;
    }

    private final void X() {
        Rect rect;
        if (this.f4847o) {
            w0 w0Var = this.f4837e;
            if (!S() || this.f4849q) {
                rect = null;
            } else {
                rect = this.f4839g;
                rect.left = 0;
                rect.top = 0;
                rect.right = this.f4837e.getWidth();
                rect.bottom = this.f4837e.getHeight();
            }
            w0Var.setClipBounds(rect);
        }
    }

    private final void Y() {
        if (V()) {
            R(s0.b.f4747a.c());
        } else {
            R(H());
        }
    }

    @Override // s0.d
    public float A() {
        return this.A;
    }

    @Override // s0.d
    public void B(float f5) {
        this.G = f5;
        this.f4837e.setRotationX(f5);
    }

    @Override // s0.d
    public void C(s1 s1Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            c1.f4779a.a(this.f4837e, s1Var);
        }
    }

    @Override // s0.d
    public float D() {
        return this.I;
    }

    @Override // s0.d
    public void E(Outline outline, long j5) {
        boolean zC = this.f4837e.c(outline);
        if (S() && outline != null) {
            this.f4837e.setClipToOutline(true);
            if (this.f4850r) {
                this.f4850r = false;
                this.f4847o = true;
            }
        }
        this.f4849q = outline != null;
        if (zC) {
            return;
        }
        this.f4837e.invalidate();
        U();
    }

    @Override // s0.d
    public void F(p0.q0 q0Var) {
        X();
        Canvas canvasC = p0.e0.c(q0Var);
        if (canvasC.isHardwareAccelerated()) {
            androidx.compose.ui.graphics.layer.view.a aVar = this.f4834b;
            w0 w0Var = this.f4837e;
            aVar.a(q0Var, w0Var, w0Var.getDrawingTime());
        } else {
            Picture picture = this.f4841i;
            if (picture != null) {
                canvasC.drawPicture(picture);
            }
        }
    }

    @Override // s0.d
    public void G() {
        this.f4834b.removeViewInLayout(this.f4837e);
    }

    @Override // s0.d
    public int H() {
        return this.f4854v;
    }

    @Override // s0.d
    public void I(int i5) {
        this.f4854v = i5;
        Y();
    }

    @Override // s0.d
    public Matrix J() {
        return this.f4837e.getMatrix();
    }

    @Override // s0.d
    public void K(int i5, int i6, long j5) {
        if (y1.q.e(this.f4846n, j5)) {
            int i7 = this.f4844l;
            if (i7 != i5) {
                this.f4837e.offsetLeftAndRight(i5 - i7);
            }
            int i8 = this.f4845m;
            if (i8 != i6) {
                this.f4837e.offsetTopAndBottom(i6 - i8);
            }
        } else {
            if (S()) {
                this.f4847o = true;
            }
            int i9 = (int) (j5 >> 32);
            int i10 = (int) (4294967295L & j5);
            this.f4837e.layout(i5, i6, i5 + i9, i6 + i10);
            this.f4846n = j5;
            if (this.f4856x) {
                this.f4837e.setPivotX(i9 / 2.0f);
                this.f4837e.setPivotY(i10 / 2.0f);
            }
        }
        this.f4844l = i5;
        this.f4845m = i6;
    }

    @Override // s0.d
    public boolean L() {
        return this.J;
    }

    @Override // s0.d
    public float M() {
        return this.D;
    }

    @Override // s0.d
    public void O(y1.d dVar, y1.s sVar, c cVar, u3.l lVar) {
        p0.r0 r0Var;
        Canvas canvas;
        if (this.f4837e.getParent() == null) {
            this.f4834b.addView(this.f4837e);
        }
        this.f4837e.b(dVar, sVar, cVar, lVar);
        if (this.f4837e.isAttachedToWindow()) {
            this.f4837e.setVisibility(4);
            this.f4837e.setVisibility(0);
            U();
            Picture picture = this.f4841i;
            if (picture != null) {
                long j5 = this.f4846n;
                Canvas canvasBeginRecording = picture.beginRecording((int) (j5 >> 32), (int) (j5 & 4294967295L));
                try {
                    p0.r0 r0Var2 = this.f4843k;
                    if (r0Var2 != null) {
                        Canvas canvasO = r0Var2.a().o();
                        r0Var2.a().p(canvasBeginRecording);
                        p0.d0 d0VarA = r0Var2.a();
                        r0.a aVar = this.f4842j;
                        if (aVar != null) {
                            long jC = y1.r.c(this.f4846n);
                            y1.d density = aVar.a0().getDensity();
                            y1.s layoutDirection = aVar.a0().getLayoutDirection();
                            p0.q0 q0VarN = aVar.a0().n();
                            r0Var = r0Var2;
                            canvas = canvasO;
                            long jM = aVar.a0().m();
                            c cVarR = aVar.a0().r();
                            r0.d dVarA0 = aVar.a0();
                            dVarA0.b(dVar);
                            dVarA0.a(sVar);
                            dVarA0.o(d0VarA);
                            dVarA0.q(jC);
                            dVarA0.s(cVar);
                            d0VarA.i();
                            try {
                                lVar.i(aVar);
                                d0VarA.h();
                                r0.d dVarA02 = aVar.a0();
                                dVarA02.b(density);
                                dVarA02.a(layoutDirection);
                                dVarA02.o(q0VarN);
                                dVarA02.q(jM);
                                dVarA02.s(cVarR);
                            } catch (Throwable th) {
                                d0VarA.h();
                                r0.d dVarA03 = aVar.a0();
                                dVarA03.b(density);
                                dVarA03.a(layoutDirection);
                                dVarA03.o(q0VarN);
                                dVarA03.q(jM);
                                dVarA03.s(cVarR);
                                throw th;
                            }
                        } else {
                            r0Var = r0Var2;
                            canvas = canvasO;
                        }
                        r0Var.a().p(canvas);
                        i3.x xVar = i3.x.f2830a;
                    }
                    picture.endRecording();
                } catch (Throwable th2) {
                    picture.endRecording();
                    throw th2;
                }
            }
        }
    }

    @Override // s0.d
    public void P(long j5) {
        this.f4857y = j5;
        if ((9223372034707292159L & j5) != 9205357640488583168L) {
            this.f4856x = false;
            this.f4837e.setPivotX(Float.intBitsToFloat((int) (j5 >> 32)));
            this.f4837e.setPivotY(Float.intBitsToFloat((int) (j5 & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                a1.f4746a.a(this.f4837e);
                return;
            }
            this.f4856x = true;
            this.f4837e.setPivotX(((int) (this.f4846n >> 32)) / 2.0f);
            this.f4837e.setPivotY(((int) (4294967295L & this.f4846n)) / 2.0f);
        }
    }

    @Override // s0.d
    public long Q() {
        return this.E;
    }

    public boolean S() {
        return this.f4850r || this.f4837e.getClipToOutline();
    }

    @Override // s0.d
    public void a(float f5) {
        this.f4855w = f5;
        this.f4837e.setAlpha(f5);
    }

    @Override // s0.d
    public void b(int i5) {
        this.f4852t = i5;
        T().setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.a.b(i5)));
        Y();
    }

    @Override // s0.d
    public void c(p0.y0 y0Var) {
        this.f4853u = y0Var;
        T().setColorFilter(null);
        Y();
    }

    @Override // s0.d
    public float d() {
        return this.f4855w;
    }

    @Override // s0.d
    public void e(float f5) {
        this.H = f5;
        this.f4837e.setRotationY(f5);
    }

    @Override // s0.d
    public float f() {
        return this.f4858z;
    }

    @Override // s0.d
    public void g(float f5) {
        this.D = f5;
        this.f4837e.setElevation(f5);
    }

    @Override // s0.d
    public float h() {
        return this.C;
    }

    @Override // s0.d
    public void i(float f5) {
        this.I = f5;
        this.f4837e.setRotation(f5);
    }

    @Override // s0.d
    public void j(float f5) {
        this.C = f5;
        this.f4837e.setTranslationY(f5);
    }

    @Override // s0.d
    public void k(long j5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.E = j5;
            a1.f4746a.b(this.f4837e, p0.z0.i(j5));
        }
    }

    @Override // s0.d
    public void l(float f5) {
        this.f4858z = f5;
        this.f4837e.setScaleX(f5);
    }

    @Override // s0.d
    public p0.y0 m() {
        return this.f4853u;
    }

    @Override // s0.d
    public float n() {
        return this.f4837e.getCameraDistance() / this.f4838f.getDisplayMetrics().densityDpi;
    }

    @Override // s0.d
    public float o() {
        return this.B;
    }

    @Override // s0.d
    public void p(boolean z4) {
        boolean z5 = false;
        this.f4850r = z4 && !this.f4849q;
        this.f4847o = true;
        w0 w0Var = this.f4837e;
        if (z4 && this.f4849q) {
            z5 = true;
        }
        w0Var.setClipToOutline(z5);
    }

    @Override // s0.d
    public float q() {
        return this.G;
    }

    @Override // s0.d
    public void r(float f5) {
        this.B = f5;
        this.f4837e.setTranslationX(f5);
    }

    @Override // s0.d
    public int s() {
        return this.f4852t;
    }

    @Override // s0.d
    public void t(long j5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.F = j5;
            a1.f4746a.c(this.f4837e, p0.z0.i(j5));
        }
    }

    @Override // s0.d
    public void u(float f5) {
        this.A = f5;
        this.f4837e.setScaleY(f5);
    }

    @Override // s0.d
    public void v(boolean z4) {
        this.f4848p = z4;
    }

    @Override // s0.d
    public s1 w() {
        return null;
    }

    @Override // s0.d
    public float x() {
        return this.H;
    }

    @Override // s0.d
    public void y(float f5) {
        this.f4837e.setCameraDistance(f5 * this.f4838f.getDisplayMetrics().densityDpi);
    }

    @Override // s0.d
    public long z() {
        return this.F;
    }

    public /* synthetic */ j0(androidx.compose.ui.graphics.layer.view.a aVar, long j5, p0.r0 r0Var, r0.a aVar2, int i5, v3.h hVar) {
        this(aVar, j5, (i5 & 4) != 0 ? new p0.r0() : r0Var, (i5 & 8) != 0 ? new r0.a() : aVar2);
    }
}
