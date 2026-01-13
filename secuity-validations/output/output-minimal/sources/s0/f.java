package s0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import p0.s1;
import p0.x0;
import s0.b;
import y1.q;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f implements d {
    private static boolean G;
    private float A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;

    /* renamed from: b, reason: collision with root package name */
    private final long f4784b;

    /* renamed from: c, reason: collision with root package name */
    private final p0.r0 f4785c;

    /* renamed from: d, reason: collision with root package name */
    private final r0.a f4786d;

    /* renamed from: e, reason: collision with root package name */
    private final RenderNode f4787e;

    /* renamed from: f, reason: collision with root package name */
    private long f4788f;

    /* renamed from: g, reason: collision with root package name */
    private Paint f4789g;

    /* renamed from: h, reason: collision with root package name */
    private Matrix f4790h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4791i;

    /* renamed from: j, reason: collision with root package name */
    private long f4792j;

    /* renamed from: k, reason: collision with root package name */
    private int f4793k;

    /* renamed from: l, reason: collision with root package name */
    private int f4794l;

    /* renamed from: m, reason: collision with root package name */
    private p0.y0 f4795m;

    /* renamed from: n, reason: collision with root package name */
    private float f4796n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4797o;

    /* renamed from: p, reason: collision with root package name */
    private long f4798p;

    /* renamed from: q, reason: collision with root package name */
    private float f4799q;

    /* renamed from: r, reason: collision with root package name */
    private float f4800r;

    /* renamed from: s, reason: collision with root package name */
    private float f4801s;

    /* renamed from: t, reason: collision with root package name */
    private float f4802t;

    /* renamed from: u, reason: collision with root package name */
    private float f4803u;

    /* renamed from: v, reason: collision with root package name */
    private long f4804v;

    /* renamed from: w, reason: collision with root package name */
    private long f4805w;

    /* renamed from: x, reason: collision with root package name */
    private float f4806x;

    /* renamed from: y, reason: collision with root package name */
    private float f4807y;

    /* renamed from: z, reason: collision with root package name */
    private float f4808z;
    public static final a F = new a(null);
    private static final AtomicBoolean H = new AtomicBoolean(true);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public f(View view, long j5, p0.r0 r0Var, r0.a aVar) {
        this.f4784b = j5;
        this.f4785c = r0Var;
        this.f4786d = aVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.f4787e = renderNodeCreate;
        q.a aVar2 = y1.q.f6141b;
        this.f4788f = aVar2.a();
        this.f4792j = aVar2.a();
        if (H.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            Y(renderNodeCreate);
            T();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        if (G) {
            throw new NoClassDefFoundError();
        }
        renderNodeCreate.setClipToBounds(false);
        b.a aVar3 = b.f4747a;
        S(aVar3.a());
        this.f4793k = aVar3.a();
        this.f4794l = androidx.compose.ui.graphics.c.f254a.B();
        this.f4796n = 1.0f;
        this.f4798p = o0.f.f3816b.b();
        this.f4799q = 1.0f;
        this.f4800r = 1.0f;
        x0.a aVar4 = p0.x0.f4075b;
        this.f4804v = aVar4.a();
        this.f4805w = aVar4.a();
        this.A = 8.0f;
        this.E = true;
    }

    private final void R() {
        boolean z4 = false;
        boolean z5 = U() && !this.f4791i;
        if (U() && this.f4791i) {
            z4 = true;
        }
        if (z5 != this.C) {
            this.C = z5;
            this.f4787e.setClipToBounds(z5);
        }
        if (z4 != this.D) {
            this.D = z4;
            this.f4787e.setClipToOutline(z4);
        }
    }

    private final void S(int i5) {
        RenderNode renderNode = this.f4787e;
        b.a aVar = b.f4747a;
        if (b.e(i5, aVar.c())) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f4789g);
            renderNode.setHasOverlappingRendering(true);
        } else if (b.e(i5, aVar.b())) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f4789g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f4789g);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint V() {
        Paint paint = this.f4789g;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f4789g = paint2;
        return paint2;
    }

    private final boolean W() {
        if (b.e(H(), b.f4747a.c()) || !androidx.compose.ui.graphics.c.E(s(), androidx.compose.ui.graphics.c.f254a.B())) {
            return true;
        }
        m();
        return false;
    }

    private final void X() {
        if (W()) {
            S(b.f4747a.c());
        } else {
            S(H());
        }
    }

    private final void Y(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            t0 t0Var = t0.f4865a;
            t0Var.c(renderNode, t0Var.a(renderNode));
            t0Var.d(renderNode, t0Var.b(renderNode));
        }
    }

    @Override // s0.d
    public float A() {
        return this.f4800r;
    }

    @Override // s0.d
    public void B(float f5) {
        this.f4806x = f5;
        this.f4787e.setRotationX(f5);
    }

    @Override // s0.d
    public float D() {
        return this.f4808z;
    }

    @Override // s0.d
    public void E(Outline outline, long j5) {
        this.f4792j = j5;
        this.f4787e.setOutline(outline);
        this.f4791i = outline != null;
        R();
    }

    @Override // s0.d
    public void F(p0.q0 q0Var) {
        DisplayListCanvas displayListCanvasC = p0.e0.c(q0Var);
        v3.n.c(displayListCanvasC, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasC.drawRenderNode(this.f4787e);
    }

    @Override // s0.d
    public void G() {
        T();
    }

    @Override // s0.d
    public int H() {
        return this.f4793k;
    }

    @Override // s0.d
    public void I(int i5) {
        this.f4793k = i5;
        X();
    }

    @Override // s0.d
    public Matrix J() {
        Matrix matrix = this.f4790h;
        if (matrix == null) {
            matrix = new Matrix();
            this.f4790h = matrix;
        }
        this.f4787e.getMatrix(matrix);
        return matrix;
    }

    @Override // s0.d
    public void K(int i5, int i6, long j5) {
        int i7 = (int) (j5 >> 32);
        int i8 = (int) (4294967295L & j5);
        this.f4787e.setLeftTopRightBottom(i5, i6, i5 + i7, i6 + i8);
        if (y1.q.e(this.f4788f, j5)) {
            return;
        }
        if (this.f4797o) {
            this.f4787e.setPivotX(i7 / 2.0f);
            this.f4787e.setPivotY(i8 / 2.0f);
        }
        this.f4788f = j5;
    }

    @Override // s0.d
    public float M() {
        return this.f4803u;
    }

    @Override // s0.d
    public boolean N() {
        return this.f4787e.isValid();
    }

    @Override // s0.d
    public void O(y1.d dVar, y1.s sVar, c cVar, u3.l lVar) {
        Canvas canvasStart = this.f4787e.start(Math.max((int) (this.f4788f >> 32), (int) (this.f4792j >> 32)), Math.max((int) (this.f4788f & 4294967295L), (int) (this.f4792j & 4294967295L)));
        try {
            p0.r0 r0Var = this.f4785c;
            Canvas canvasO = r0Var.a().o();
            r0Var.a().p(canvasStart);
            p0.d0 d0VarA = r0Var.a();
            r0.a aVar = this.f4786d;
            long jC = y1.r.c(this.f4788f);
            y1.d density = aVar.a0().getDensity();
            y1.s layoutDirection = aVar.a0().getLayoutDirection();
            p0.q0 q0VarN = aVar.a0().n();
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
                r0Var.a().p(canvasO);
                this.f4787e.end(canvasStart);
                v(false);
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
        } catch (Throwable th2) {
            this.f4787e.end(canvasStart);
            throw th2;
        }
    }

    @Override // s0.d
    public void P(long j5) {
        this.f4798p = j5;
        if ((9223372034707292159L & j5) == 9205357640488583168L) {
            this.f4797o = true;
            this.f4787e.setPivotX(((int) (this.f4788f >> 32)) / 2.0f);
            this.f4787e.setPivotY(((int) (4294967295L & this.f4788f)) / 2.0f);
        } else {
            this.f4797o = false;
            this.f4787e.setPivotX(Float.intBitsToFloat((int) (j5 >> 32)));
            this.f4787e.setPivotY(Float.intBitsToFloat((int) (j5 & 4294967295L)));
        }
    }

    @Override // s0.d
    public long Q() {
        return this.f4804v;
    }

    public final void T() {
        s0.f4864a.a(this.f4787e);
    }

    public boolean U() {
        return this.B;
    }

    @Override // s0.d
    public void a(float f5) {
        this.f4796n = f5;
        this.f4787e.setAlpha(f5);
    }

    @Override // s0.d
    public void b(int i5) {
        if (androidx.compose.ui.graphics.c.E(this.f4794l, i5)) {
            return;
        }
        this.f4794l = i5;
        V().setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.a.b(i5)));
        X();
    }

    @Override // s0.d
    public void c(p0.y0 y0Var) {
        this.f4795m = y0Var;
        X();
    }

    @Override // s0.d
    public float d() {
        return this.f4796n;
    }

    @Override // s0.d
    public void e(float f5) {
        this.f4807y = f5;
        this.f4787e.setRotationY(f5);
    }

    @Override // s0.d
    public float f() {
        return this.f4799q;
    }

    @Override // s0.d
    public void g(float f5) {
        this.f4803u = f5;
        this.f4787e.setElevation(f5);
    }

    @Override // s0.d
    public float h() {
        return this.f4802t;
    }

    @Override // s0.d
    public void i(float f5) {
        this.f4808z = f5;
        this.f4787e.setRotation(f5);
    }

    @Override // s0.d
    public void j(float f5) {
        this.f4802t = f5;
        this.f4787e.setTranslationY(f5);
    }

    @Override // s0.d
    public void k(long j5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4804v = j5;
            t0.f4865a.c(this.f4787e, p0.z0.i(j5));
        }
    }

    @Override // s0.d
    public void l(float f5) {
        this.f4799q = f5;
        this.f4787e.setScaleX(f5);
    }

    @Override // s0.d
    public p0.y0 m() {
        return this.f4795m;
    }

    @Override // s0.d
    public float n() {
        return this.A;
    }

    @Override // s0.d
    public float o() {
        return this.f4801s;
    }

    @Override // s0.d
    public void p(boolean z4) {
        this.B = z4;
        R();
    }

    @Override // s0.d
    public float q() {
        return this.f4806x;
    }

    @Override // s0.d
    public void r(float f5) {
        this.f4801s = f5;
        this.f4787e.setTranslationX(f5);
    }

    @Override // s0.d
    public int s() {
        return this.f4794l;
    }

    @Override // s0.d
    public void t(long j5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4805w = j5;
            t0.f4865a.d(this.f4787e, p0.z0.i(j5));
        }
    }

    @Override // s0.d
    public void u(float f5) {
        this.f4800r = f5;
        this.f4787e.setScaleY(f5);
    }

    @Override // s0.d
    public void v(boolean z4) {
        this.E = z4;
    }

    @Override // s0.d
    public s1 w() {
        return null;
    }

    @Override // s0.d
    public float x() {
        return this.f4807y;
    }

    @Override // s0.d
    public void y(float f5) {
        this.A = f5;
        this.f4787e.setCameraDistance(-f5);
    }

    @Override // s0.d
    public long z() {
        return this.f4805w;
    }

    public /* synthetic */ f(View view, long j5, p0.r0 r0Var, r0.a aVar, int i5, v3.h hVar) {
        this(view, j5, (i5 & 4) != 0 ? new p0.r0() : r0Var, (i5 & 8) != 0 ? new r0.a() : aVar);
    }

    @Override // s0.d
    public void C(s1 s1Var) {
    }
}
