package s0;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class w0 extends View {

    /* renamed from: w, reason: collision with root package name */
    public static final b f4868w = new b(null);

    /* renamed from: x, reason: collision with root package name */
    private static final ViewOutlineProvider f4869x = new a();

    /* renamed from: m, reason: collision with root package name */
    private final View f4870m;

    /* renamed from: n, reason: collision with root package name */
    private final p0.r0 f4871n;

    /* renamed from: o, reason: collision with root package name */
    private final r0.a f4872o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4873p;

    /* renamed from: q, reason: collision with root package name */
    private Outline f4874q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f4875r;

    /* renamed from: s, reason: collision with root package name */
    private y1.d f4876s;

    /* renamed from: t, reason: collision with root package name */
    private y1.s f4877t;

    /* renamed from: u, reason: collision with root package name */
    private u3.l f4878u;

    /* renamed from: v, reason: collision with root package name */
    private c f4879v;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Outline outline2;
            if (!(view instanceof w0) || (outline2 = ((w0) view).f4874q) == null) {
                return;
            }
            outline.set(outline2);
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

    public w0(View view, p0.r0 r0Var, r0.a aVar) {
        super(view.getContext());
        this.f4870m = view;
        this.f4871n = r0Var;
        this.f4872o = aVar;
        setOutlineProvider(f4869x);
        this.f4875r = true;
        this.f4876s = r0.e.a();
        this.f4877t = y1.s.f6144m;
        this.f4878u = d.f4780a.a();
        setWillNotDraw(false);
        setClipBounds(null);
    }

    public final void b(y1.d dVar, y1.s sVar, c cVar, u3.l lVar) {
        this.f4876s = dVar;
        this.f4877t = sVar;
        this.f4878u = lVar;
        this.f4879v = cVar;
    }

    public final boolean c(Outline outline) {
        this.f4874q = outline;
        return o0.f4862a.a(this);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        p0.r0 r0Var = this.f4871n;
        Canvas canvasO = r0Var.a().o();
        r0Var.a().p(canvas);
        p0.d0 d0VarA = r0Var.a();
        r0.a aVar = this.f4872o;
        y1.d dVar = this.f4876s;
        y1.s sVar = this.f4877t;
        float width = getWidth();
        float height = getHeight();
        long jD = o0.k.d((Float.floatToRawIntBits(height) & 4294967295L) | (Float.floatToRawIntBits(width) << 32));
        c cVar = this.f4879v;
        u3.l lVar = this.f4878u;
        y1.d density = aVar.a0().getDensity();
        y1.s layoutDirection = aVar.a0().getLayoutDirection();
        p0.q0 q0VarN = aVar.a0().n();
        long jM = aVar.a0().m();
        c cVarR = aVar.a0().r();
        r0.d dVarA0 = aVar.a0();
        dVarA0.b(dVar);
        dVarA0.a(sVar);
        dVarA0.o(d0VarA);
        dVarA0.q(jD);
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
            this.f4873p = false;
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
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f4875r;
    }

    public final p0.r0 getCanvasHolder() {
        return this.f4871n;
    }

    public final View getOwnerView() {
        return this.f4870m;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f4875r;
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.f4873p) {
            return;
        }
        this.f4873p = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z4) {
        if (this.f4875r != z4) {
            this.f4875r = z4;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z4) {
        this.f4873p = z4;
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
    }
}
