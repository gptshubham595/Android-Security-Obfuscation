package s0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p0.s1;
import p0.x0;
import s0.b;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i0 implements d {
    private boolean A;
    private int B;
    private boolean C;

    /* renamed from: b, reason: collision with root package name */
    private final long f4809b;

    /* renamed from: c, reason: collision with root package name */
    private final p0.r0 f4810c;

    /* renamed from: d, reason: collision with root package name */
    private final r0.a f4811d;

    /* renamed from: e, reason: collision with root package name */
    private final RenderNode f4812e;

    /* renamed from: f, reason: collision with root package name */
    private long f4813f;

    /* renamed from: g, reason: collision with root package name */
    private Paint f4814g;

    /* renamed from: h, reason: collision with root package name */
    private Matrix f4815h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4816i;

    /* renamed from: j, reason: collision with root package name */
    private float f4817j;

    /* renamed from: k, reason: collision with root package name */
    private int f4818k;

    /* renamed from: l, reason: collision with root package name */
    private p0.y0 f4819l;

    /* renamed from: m, reason: collision with root package name */
    private long f4820m;

    /* renamed from: n, reason: collision with root package name */
    private float f4821n;

    /* renamed from: o, reason: collision with root package name */
    private float f4822o;

    /* renamed from: p, reason: collision with root package name */
    private float f4823p;

    /* renamed from: q, reason: collision with root package name */
    private float f4824q;

    /* renamed from: r, reason: collision with root package name */
    private float f4825r;

    /* renamed from: s, reason: collision with root package name */
    private long f4826s;

    /* renamed from: t, reason: collision with root package name */
    private long f4827t;

    /* renamed from: u, reason: collision with root package name */
    private float f4828u;

    /* renamed from: v, reason: collision with root package name */
    private float f4829v;

    /* renamed from: w, reason: collision with root package name */
    private float f4830w;

    /* renamed from: x, reason: collision with root package name */
    private float f4831x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f4832y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f4833z;

    public i0(long j5, p0.r0 r0Var, r0.a aVar) {
        this.f4809b = j5;
        this.f4810c = r0Var;
        this.f4811d = aVar;
        RenderNode renderNodeA = g.a("graphicsLayer");
        this.f4812e = renderNodeA;
        this.f4813f = o0.k.f3837b.b();
        renderNodeA.setClipToBounds(false);
        b.a aVar2 = b.f4747a;
        S(renderNodeA, aVar2.a());
        this.f4817j = 1.0f;
        this.f4818k = androidx.compose.ui.graphics.c.f254a.B();
        this.f4820m = o0.f.f3816b.b();
        this.f4821n = 1.0f;
        this.f4822o = 1.0f;
        x0.a aVar3 = p0.x0.f4075b;
        this.f4826s = aVar3.a();
        this.f4827t = aVar3.a();
        this.f4831x = 8.0f;
        this.B = aVar2.a();
        this.C = true;
    }

    private final void R() {
        boolean z4 = false;
        boolean z5 = T() && !this.f4816i;
        if (T() && this.f4816i) {
            z4 = true;
        }
        if (z5 != this.f4833z) {
            this.f4833z = z5;
            this.f4812e.setClipToBounds(z5);
        }
        if (z4 != this.A) {
            this.A = z4;
            this.f4812e.setClipToOutline(z4);
        }
    }

    private final void S(RenderNode renderNode, int i5) {
        b.a aVar = b.f4747a;
        if (b.e(i5, aVar.c())) {
            renderNode.setUseCompositingLayer(true, this.f4814g);
            renderNode.setHasOverlappingRendering(true);
        } else if (b.e(i5, aVar.b())) {
            renderNode.setUseCompositingLayer(false, this.f4814g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f4814g);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint U() {
        Paint paint = this.f4814g;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f4814g = paint2;
        return paint2;
    }

    private final boolean V() {
        if (b.e(H(), b.f4747a.c()) || W()) {
            return true;
        }
        w();
        return false;
    }

    private final boolean W() {
        if (!androidx.compose.ui.graphics.c.E(s(), androidx.compose.ui.graphics.c.f254a.B())) {
            return true;
        }
        m();
        return false;
    }

    private final void X() {
        if (V()) {
            S(this.f4812e, b.f4747a.c());
        } else {
            S(this.f4812e, H());
        }
    }

    @Override // s0.d
    public float A() {
        return this.f4822o;
    }

    @Override // s0.d
    public void B(float f5) {
        this.f4828u = f5;
        this.f4812e.setRotationX(f5);
    }

    @Override // s0.d
    public void C(s1 s1Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            u0.f4866a.a(this.f4812e, s1Var);
        }
    }

    @Override // s0.d
    public float D() {
        return this.f4830w;
    }

    @Override // s0.d
    public void E(Outline outline, long j5) {
        this.f4812e.setOutline(outline);
        this.f4816i = outline != null;
        R();
    }

    @Override // s0.d
    public void F(p0.q0 q0Var) {
        p0.e0.c(q0Var).drawRenderNode(this.f4812e);
    }

    @Override // s0.d
    public void G() {
        this.f4812e.discardDisplayList();
    }

    @Override // s0.d
    public int H() {
        return this.B;
    }

    @Override // s0.d
    public void I(int i5) {
        this.B = i5;
        X();
    }

    @Override // s0.d
    public Matrix J() {
        Matrix matrix = this.f4815h;
        if (matrix == null) {
            matrix = new Matrix();
            this.f4815h = matrix;
        }
        this.f4812e.getMatrix(matrix);
        return matrix;
    }

    @Override // s0.d
    public void K(int i5, int i6, long j5) {
        this.f4812e.setPosition(i5, i6, ((int) (j5 >> 32)) + i5, ((int) (4294967295L & j5)) + i6);
        this.f4813f = y1.r.c(j5);
    }

    @Override // s0.d
    public float M() {
        return this.f4825r;
    }

    @Override // s0.d
    public boolean N() {
        return this.f4812e.hasDisplayList();
    }

    @Override // s0.d
    public void O(y1.d dVar, y1.s sVar, c cVar, u3.l lVar) {
        RecordingCanvas recordingCanvasBeginRecording = this.f4812e.beginRecording();
        try {
            p0.r0 r0Var = this.f4810c;
            Canvas canvasO = r0Var.a().o();
            r0Var.a().p(recordingCanvasBeginRecording);
            p0.d0 d0VarA = r0Var.a();
            r0.d dVarA0 = this.f4811d.a0();
            dVarA0.b(dVar);
            dVarA0.a(sVar);
            dVarA0.s(cVar);
            dVarA0.q(this.f4813f);
            dVarA0.o(d0VarA);
            lVar.i(this.f4811d);
            r0Var.a().p(canvasO);
            this.f4812e.endRecording();
            v(false);
        } catch (Throwable th) {
            this.f4812e.endRecording();
            throw th;
        }
    }

    @Override // s0.d
    public void P(long j5) {
        this.f4820m = j5;
        if ((9223372034707292159L & j5) == 9205357640488583168L) {
            this.f4812e.resetPivot();
        } else {
            this.f4812e.setPivotX(Float.intBitsToFloat((int) (j5 >> 32)));
            this.f4812e.setPivotY(Float.intBitsToFloat((int) (j5 & 4294967295L)));
        }
    }

    @Override // s0.d
    public long Q() {
        return this.f4826s;
    }

    public boolean T() {
        return this.f4832y;
    }

    @Override // s0.d
    public void a(float f5) {
        this.f4817j = f5;
        this.f4812e.setAlpha(f5);
    }

    @Override // s0.d
    public void b(int i5) {
        this.f4818k = i5;
        U().setBlendMode(androidx.compose.ui.graphics.a.a(i5));
        X();
    }

    @Override // s0.d
    public void c(p0.y0 y0Var) {
        this.f4819l = y0Var;
        U().setColorFilter(null);
        X();
    }

    @Override // s0.d
    public float d() {
        return this.f4817j;
    }

    @Override // s0.d
    public void e(float f5) {
        this.f4829v = f5;
        this.f4812e.setRotationY(f5);
    }

    @Override // s0.d
    public float f() {
        return this.f4821n;
    }

    @Override // s0.d
    public void g(float f5) {
        this.f4825r = f5;
        this.f4812e.setElevation(f5);
    }

    @Override // s0.d
    public float h() {
        return this.f4824q;
    }

    @Override // s0.d
    public void i(float f5) {
        this.f4830w = f5;
        this.f4812e.setRotationZ(f5);
    }

    @Override // s0.d
    public void j(float f5) {
        this.f4824q = f5;
        this.f4812e.setTranslationY(f5);
    }

    @Override // s0.d
    public void k(long j5) {
        this.f4826s = j5;
        this.f4812e.setAmbientShadowColor(p0.z0.i(j5));
    }

    @Override // s0.d
    public void l(float f5) {
        this.f4821n = f5;
        this.f4812e.setScaleX(f5);
    }

    @Override // s0.d
    public p0.y0 m() {
        return this.f4819l;
    }

    @Override // s0.d
    public float n() {
        return this.f4831x;
    }

    @Override // s0.d
    public float o() {
        return this.f4823p;
    }

    @Override // s0.d
    public void p(boolean z4) {
        this.f4832y = z4;
        R();
    }

    @Override // s0.d
    public float q() {
        return this.f4828u;
    }

    @Override // s0.d
    public void r(float f5) {
        this.f4823p = f5;
        this.f4812e.setTranslationX(f5);
    }

    @Override // s0.d
    public int s() {
        return this.f4818k;
    }

    @Override // s0.d
    public void t(long j5) {
        this.f4827t = j5;
        this.f4812e.setSpotShadowColor(p0.z0.i(j5));
    }

    @Override // s0.d
    public void u(float f5) {
        this.f4822o = f5;
        this.f4812e.setScaleY(f5);
    }

    @Override // s0.d
    public void v(boolean z4) {
        this.C = z4;
    }

    @Override // s0.d
    public s1 w() {
        return null;
    }

    @Override // s0.d
    public float x() {
        return this.f4829v;
    }

    @Override // s0.d
    public void y(float f5) {
        this.f4831x = f5;
        this.f4812e.setCameraDistance(f5);
    }

    @Override // s0.d
    public long z() {
        return this.f4827t;
    }

    public /* synthetic */ i0(long j5, p0.r0 r0Var, r0.a aVar, int i5, v3.h hVar) {
        this(j5, (i5 & 2) != 0 ? new p0.r0() : r0Var, (i5 & 4) != 0 ? new r0.a() : aVar);
    }
}
